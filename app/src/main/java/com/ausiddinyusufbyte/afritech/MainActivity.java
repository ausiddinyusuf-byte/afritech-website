package com.ausiddinyusufbyte.afritech;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public final class MainActivity extends Activity {
    private static final String WEBSITE_URL = "https://ausiddinyusuf-byte.github.io/afritech-website/";
    private static final String PRIVACY_URL = "https://ausiddinyusuf-byte.github.io/afritech-website/privacy.html";
    private static final String CONTACT_EMAIL = "ausiddinyusuf@gmail.com";
    private static final String PREFERENCES_NAME = "afritech_local_planner";
    private static final String PLANNER_KEY = "saved_posts";

    private static final int PAPER = Color.rgb(244, 242, 233);
    private static final int WHITE = Color.rgb(255, 254, 250);
    private static final int INK = Color.rgb(24, 37, 30);
    private static final int MUTED = Color.rgb(104, 116, 106);
    private static final int GREEN = Color.rgb(184, 240, 91);
    private static final int PALE_GREEN = Color.rgb(237, 244, 226);
    private static final String[] PLATFORMS = {"Instagram", "TikTok", "Facebook"};

    private LinearLayout screenContent;
    private LinearLayout bottomNavigation;
    private ScrollView screenScrollView;
    private int currentScreen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        currentScreen = savedInstanceState == null ? 0 : savedInstanceState.getInt("screen", 0);

        Window window = getWindow();
        window.setStatusBarColor(PAPER);
        window.setNavigationBarColor(PAPER);
        int systemUiFlags = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            systemUiFlags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        }
        window.getDecorView().setSystemUiVisibility(systemUiFlags);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(PAPER);
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(
                    insets.getSystemWindowInsetLeft(),
                    insets.getSystemWindowInsetTop(),
                    insets.getSystemWindowInsetRight(),
                    insets.getSystemWindowInsetBottom());
            return insets;
        });

        FrameLayout contentFrame = new FrameLayout(this);
        screenScrollView = new ScrollView(this);
        screenScrollView.setFillViewport(true);
        screenContent = new LinearLayout(this);
        screenContent.setOrientation(LinearLayout.VERTICAL);
        screenContent.setPadding(dp(22), dp(18), dp(22), dp(32));
        screenScrollView.addView(screenContent, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        contentFrame.addView(screenScrollView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
        root.addView(contentFrame, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        bottomNavigation = new LinearLayout(this);
        bottomNavigation.setGravity(Gravity.CENTER);
        bottomNavigation.setBackgroundColor(WHITE);
        bottomNavigation.setElevation(dp(8));
        root.addView(bottomNavigation, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(62)));

        setContentView(root);
        showScreen(currentScreen);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("screen", currentScreen);
        super.onSaveInstanceState(outState);
    }

    private void showScreen(int screen) {
        currentScreen = screen;
        screenContent.removeAllViews();
        screenContent.addView(createHeader());
        switch (screen) {
            case 1:
                showPlanner();
                break;
            case 2:
                showTips();
                break;
            case 3:
                showPortfolio();
                break;
            case 4:
                showConsultation();
                break;
            default:
                showHome();
                break;
        }
        screenScrollView.scrollTo(0, 0);
        renderNavigation();
    }

    private View createHeader() {
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(0, 0, 0, dp(27));

        TextView mark = text("a.", 17, INK);
        mark.setTypeface(Typeface.DEFAULT_BOLD);
        mark.setGravity(Gravity.CENTER);
        mark.setBackground(rounded(GREEN, dp(9)));
        header.addView(mark, new LinearLayout.LayoutParams(dp(32), dp(32)));

        TextView brand = text("afritech", 21, INK);
        brand.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        LinearLayout.LayoutParams brandParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        brandParams.leftMargin = dp(9);
        header.addView(brand, brandParams);

        TextView descriptor = text("SOCIAL, WITH INTENT.", 9, MUTED);
        descriptor.setTypeface(Typeface.DEFAULT_BOLD);
        descriptor.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        header.addView(descriptor, new LinearLayout.LayoutParams(0, dp(32), 1f));
        return header;
    }

    private void showHome() {
        addEyebrow("SOCIAL-FIRST. AFRICA-FOCUSED.");
        TextView title = text("Make your next\npost a good one.", 35, INK);
        title.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        title.setLetterSpacing(-0.04f);
        add(title, topMargin(11));
        add(text("Simple social planning tools from Afritech, made for people building something worth sharing.", 15, MUTED), topMargin(12));

        LinearLayout featureCard = card();
        featureCard.setBackground(rounded(INK, dp(12)));
        TextView featureTitle = text("A little more you.\nA lot more intention.", 23, WHITE);
        featureTitle.setTypeface(Typeface.DEFAULT_BOLD);
        featureCard.addView(featureTitle, matchWrap());
        TextView featureCopy = text("Plan your next post, pick up practical ideas, and keep your brand moving.", 13, Color.rgb(205, 218, 205));
        featureCard.addView(featureCopy, topMargin(9));
        Button plannerButton = button("Open my content planner");
        plannerButton.setOnClickListener(view -> showScreen(1));
        featureCard.addView(plannerButton, topMargin(15));
        add(featureCard, topMargin(22));

        addSectionTitle("A good place to start");
        addActionCard("Plan a post", "Keep content ideas organized on this device.", "OPEN PLANNER", () -> showScreen(1));
        addActionCard("Explore social tips", "Practical prompts for Instagram, TikTok, and Facebook.", "SEE TIPS", () -> showScreen(2));
        addActionCard("Talk to Afritech", "Tell us what you’re building and start a conversation.", "GET IN TOUCH", () -> showScreen(4));

        TextView note = text("Your saved planner ideas stay on this device.", 11, MUTED);
        note.setGravity(Gravity.CENTER);
        add(note, topMargin(17));
    }

    private void showPlanner() {
        addEyebrow("YOUR IDEAS, IN ONE PLACE");
        addSectionTitle("Plan a post");
        add(text("Save a simple content idea and come back to it when you’re ready to create.", 14, MUTED), topMargin(6));

        LinearLayout form = card();
        form.addView(label("Platform"));
        Spinner platform = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, PLATFORMS);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        platform.setAdapter(adapter);
        form.addView(platform, topMargin(4));

        form.addView(label("What would you like to post?"), topMargin(12));
        EditText ideaInput = input("A product, story, question, or behind-the-scenes moment");
        ideaInput.setMinLines(3);
        ideaInput.setGravity(Gravity.TOP | Gravity.START);
        form.addView(ideaInput, topMargin(5));

        Button saveButton = button("Save content idea");
        form.addView(saveButton, topMargin(14));
        add(form, topMargin(14));

        LinearLayout savedItems = new LinearLayout(this);
        savedItems.setOrientation(LinearLayout.VERTICAL);
        Runnable refreshSavedItems = () -> renderSavedItems(savedItems);
        saveButton.setOnClickListener(view -> {
            String idea = ideaInput.getText().toString().trim();
            if (idea.isEmpty()) {
                ideaInput.setError("Add an idea before saving.");
                ideaInput.requestFocus();
                return;
            }
            List<PostIdea> ideas = readIdeas();
            ideas.add(new PostIdea(PLATFORMS[platform.getSelectedItemPosition()], idea));
            if (!writeIdeas(ideas)) {
                toast("Couldn’t save the idea on this device. Please try again.");
                return;
            }
            ideaInput.setText("");
            refreshSavedItems.run();
            toast("Idea saved on this device.");
        });

        addSectionTitle("Your saved ideas");
        add(savedItems, topMargin(5));
        refreshSavedItems.run();
    }

    private void renderSavedItems(LinearLayout container) {
        container.removeAllViews();
        List<PostIdea> ideas = readIdeas();
        if (ideas.isEmpty()) {
            addTo(container, text("Nothing saved yet. Add the idea you can’t stop thinking about.", 13, MUTED), topMargin(3));
            return;
        }

        for (int index = ideas.size() - 1; index >= 0; index--) {
            final int itemIndex = index;
            PostIdea idea = ideas.get(index);
            LinearLayout item = card();
            item.addView(label(idea.platform.toUpperCase()));
            item.addView(text(idea.text, 15, INK), topMargin(6));
            Button delete = button("Remove idea");
            delete.setOnClickListener(view -> {
                List<PostIdea> updated = readIdeas();
                if (itemIndex >= updated.size()) {
                    toast("The planner changed. Please refresh the screen and try again.");
                    showScreen(1);
                    return;
                }
                updated.remove(itemIndex);
                if (!writeIdeas(updated)) {
                    toast("Couldn’t remove the idea. Please try again.");
                    return;
                }
                renderSavedItems(container);
            });
            item.addView(delete, topMargin(7));
            addTo(container, item, topMargin(10));
        }
    }

    private List<PostIdea> readIdeas() {
        SharedPreferences preferences = getSharedPreferences(PREFERENCES_NAME, MODE_PRIVATE);
        String saved = preferences.getString(PLANNER_KEY, "[]");
        List<PostIdea> ideas = new ArrayList<>();
        try {
            JSONArray entries = new JSONArray(saved);
            for (int index = 0; index < entries.length(); index++) {
                JSONObject entry = entries.getJSONObject(index);
                String platform = entry.getString("platform");
                String idea = entry.getString("idea");
                if (!isSupportedPlatform(platform) || idea.trim().isEmpty()) {
                    throw new JSONException("Saved planner idea is invalid.");
                }
                ideas.add(new PostIdea(platform, idea));
            }
        } catch (JSONException exception) {
            throw new IllegalStateException("Could not read saved Afritech planner ideas.", exception);
        }
        return ideas;
    }

    private boolean writeIdeas(List<PostIdea> ideas) {
        JSONArray entries = new JSONArray();
        for (PostIdea idea : ideas) {
            JSONObject entry = new JSONObject();
            try {
                entry.put("platform", idea.platform);
                entry.put("idea", idea.text);
            } catch (JSONException exception) {
                throw new IllegalStateException("Could not prepare a planner idea for saving.", exception);
            }
            entries.put(entry);
        }
        return getSharedPreferences(PREFERENCES_NAME, MODE_PRIVATE)
                .edit()
                .putString(PLANNER_KEY, entries.toString())
                .commit();
    }

    private boolean isSupportedPlatform(String platform) {
        for (String supportedPlatform : PLATFORMS) {
            if (supportedPlatform.equals(platform)) {
                return true;
            }
        }
        return false;
    }

    private void showTips() {
        addEyebrow("A FEW THOUGHTFUL PROMPTS");
        addSectionTitle("Good ideas for your socials");
        add(text("Evergreen creative prompts—not claims about a platform’s latest algorithm. Choose what fits your audience.", 13, MUTED), topMargin(6));

        addTip("INSTAGRAM", "01", "Show the process",
                "Share a quick behind-the-scenes look at how a product is made or a service comes together.");
        addTip("INSTAGRAM", "02", "Invite a real answer",
                "Ask a specific question your customers can answer from experience. Respond to the conversation.");
        addTip("INSTAGRAM", "03", "Make it easy to understand",
                "Give a carousel one useful takeaway per slide and finish with a clear next step.");
        addTip("TIKTOK", "01", "Start with the point",
                "Open with the problem, surprise, or useful moment—then use the rest of the video to deliver on it.");
        addTip("TIKTOK", "02", "Let people see a person",
                "Try a direct-to-camera introduction or a voice-over that explains the thinking behind your work.");
        addTip("TIKTOK", "03", "Use a repeatable series",
                "Turn a question you hear often into a short series people can recognize and return to.");
        addTip("FACEBOOK", "01", "Make it useful locally",
                "Share information your community can act on, such as opening times, event details, or practical updates.");
        addTip("FACEBOOK", "02", "Make the conversation easy",
                "Ask one clear question and reply thoughtfully so people have a reason to join in.");
        addTip("FACEBOOK", "03", "Invite people to share",
                "Post a customer story or community moment—with their permission—and make it easy to respond.");

        Button plannerButton = button("Save an idea in my planner");
        plannerButton.setOnClickListener(view -> showScreen(1));
        add(plannerButton, topMargin(15));
    }

    private void showPortfolio() {
        addEyebrow("MADE TO MAKE MOVES");
        addSectionTitle("Creative directions");
        add(text("These are illustrative ideas, not client work or performance claims.", 13, MUTED), topMargin(6));
        addPortfolioCard(
                "FOOD & CULTURE",
                "Good food.\nGood mood.",
                "A warm, people-first brand story built around the everyday rituals that bring people together.",
                Color.rgb(184, 93, 60));
        addPortfolioCard(
                "LIFESTYLE",
                "Rooted in\ngood things.",
                "A fresh visual direction connecting a lifestyle brand to the people, place, and ideas behind it.",
                Color.rgb(95, 130, 76));

        Button consultationButton = button("Discuss a project with Afritech");
        consultationButton.setOnClickListener(view -> showScreen(4));
        add(consultationButton, topMargin(9));
    }

    private void showConsultation() {
        addEyebrow("YOUR NEXT CHAPTER STARTS HERE");
        addSectionTitle("Let’s talk about what you’re building.");
        add(text("Share a little about your business. We’ll prepare an email draft for you to review and send.", 14, MUTED), topMargin(7));

        LinearLayout form = card();
        form.addView(label("Your name"));
        EditText nameInput = input("Name");
        form.addView(nameInput, topMargin(4));

        form.addView(label("Business name"), topMargin(13));
        EditText businessInput = input("Business or brand");
        form.addView(businessInput, topMargin(4));

        form.addView(label("What would you like help with?"), topMargin(13));
        EditText goalsInput = input("Tell us about your goals or the challenge you’re working on.");
        goalsInput.setMinLines(4);
        goalsInput.setGravity(Gravity.TOP | Gravity.START);
        form.addView(goalsInput, topMargin(4));

        Button emailButton = button("Prepare consultation email");
        form.addView(emailButton, topMargin(14));
        emailButton.setOnClickListener(view -> {
            String name = nameInput.getText().toString().trim();
            String business = businessInput.getText().toString().trim();
            String goals = goalsInput.getText().toString().trim();
            if (name.isEmpty()) {
                nameInput.setError("Add your name so we know who’s reaching out.");
                nameInput.requestFocus();
                return;
            }
            if (goals.isEmpty()) {
                goalsInput.setError("Tell us a little about what you’re looking for.");
                goalsInput.requestFocus();
                return;
            }

            String body = "Hi Afritech,\n\n"
                    + "My name is " + name + ".\n"
                    + (business.isEmpty() ? "" : "My business is " + business + ".\n")
                    + "\n" + goals + "\n\n"
                    + "Looking forward to talking,\n" + name;
            Uri email = Uri.parse("mailto:" + CONTACT_EMAIL
                    + "?subject=" + Uri.encode("Afritech consultation request")
                    + "&body=" + Uri.encode(body));
            try {
                startActivity(new Intent(Intent.ACTION_SENDTO, email));
            } catch (ActivityNotFoundException exception) {
                toast("No email app is set up. Email " + CONTACT_EMAIL + " to get in touch.");
            }
        });
        add(form, topMargin(17));

        TextView websiteLink = text("Visit afritech online  ↗", 13, INK);
        websiteLink.setTypeface(Typeface.DEFAULT_BOLD);
        websiteLink.setPadding(0, dp(19), 0, dp(12));
        websiteLink.setOnClickListener(view -> openWebsite());
        add(websiteLink);

        TextView privacyLink = text("Privacy policy", 12, MUTED);
        privacyLink.setPadding(0, dp(9), 0, dp(12));
        privacyLink.setOnClickListener(view -> openLink(PRIVACY_URL));
        add(privacyLink);
    }

    private void renderNavigation() {
        bottomNavigation.removeAllViews();
        String[] labels = {"Home", "Plan", "Tips", "Work", "Contact"};
        int[] screens = {0, 1, 2, 3, 4};
        for (int index = 0; index < labels.length; index++) {
            final int selectedScreen = screens[index];
            TextView item = text(labels[index], 11, currentScreen == selectedScreen ? INK : MUTED);
            item.setGravity(Gravity.CENTER);
            item.setTypeface(Typeface.create(
                    "sans-serif",
                    currentScreen == selectedScreen ? Typeface.BOLD : Typeface.NORMAL));
            item.setContentDescription(labels[index]);
            item.setOnClickListener(view -> {
                if (currentScreen != selectedScreen) {
                    showScreen(selectedScreen);
                }
            });
            bottomNavigation.addView(item, new LinearLayout.LayoutParams(0, dp(52), 1f));
        }
    }

    private void addTip(String platform, String number, String title, String description) {
        LinearLayout tip = card();
        LinearLayout heading = new LinearLayout(this);
        heading.setGravity(Gravity.CENTER_VERTICAL);
        TextView tag = text(platform, 9, INK);
        tag.setTypeface(Typeface.DEFAULT_BOLD);
        tag.setPadding(dp(8), dp(5), dp(8), dp(5));
        tag.setBackground(rounded(PALE_GREEN, dp(20)));
        heading.addView(tag, wrap());
        TextView count = text(number, 10, MUTED);
        count.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        heading.addView(count, new LinearLayout.LayoutParams(0, dp(24), 1f));
        tip.addView(heading, matchWrap());
        TextView titleView = text(title, 17, INK);
        titleView.setTypeface(Typeface.DEFAULT_BOLD);
        tip.addView(titleView, topMargin(12));
        tip.addView(text(description, 13, MUTED), topMargin(5));
        add(tip, topMargin(11));
    }

    private void addPortfolioCard(String category, String headline, String description, int backgroundColor) {
        LinearLayout sample = card();
        TextView artwork = text(category + "\n\n" + headline, 23, WHITE);
        artwork.setTypeface(Typeface.DEFAULT_BOLD);
        artwork.setPadding(dp(22), dp(24), dp(22), dp(24));
        artwork.setMinHeight(dp(170));
        artwork.setGravity(Gravity.BOTTOM | Gravity.LEFT);
        artwork.setBackground(rounded(backgroundColor, dp(9)));
        sample.addView(artwork, matchWrap());
        TextView conceptLabel = text("ILLUSTRATIVE CREATIVE CONCEPT", 9, MUTED);
        conceptLabel.setTypeface(Typeface.DEFAULT_BOLD);
        sample.addView(conceptLabel, topMargin(13));
        sample.addView(text(description, 13, INK), topMargin(6));
        add(sample, topMargin(15));
    }

    private void addActionCard(String title, String description, String action, Runnable onClick) {
        LinearLayout row = card();
        LinearLayout copy = new LinearLayout(this);
        copy.setOrientation(LinearLayout.VERTICAL);
        TextView heading = text(title, 16, INK);
        heading.setTypeface(Typeface.DEFAULT_BOLD);
        copy.addView(heading);
        copy.addView(text(description, 12, MUTED), topMargin(5));
        row.addView(copy, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        TextView actionView = text(action + "  →", 9, INK);
        actionView.setTypeface(Typeface.DEFAULT_BOLD);
        actionView.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        row.addView(actionView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
        row.setClickable(true);
        row.setFocusable(true);
        row.setOnClickListener(view -> onClick.run());
        add(row, topMargin(9));
    }

    private void addEyebrow(String value) {
        TextView eyebrow = text("●  " + value, 10, Color.rgb(80, 129, 47));
        eyebrow.setTypeface(Typeface.DEFAULT_BOLD);
        add(eyebrow, topMargin(3));
    }

    private void addSectionTitle(String value) {
        TextView heading = text(value, 24, INK);
        heading.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        heading.setLetterSpacing(-0.025f);
        add(heading, topMargin(14));
    }

    private LinearLayout card() {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(17), dp(17), dp(17), dp(17));
        panel.setBackground(rounded(WHITE, dp(11)));
        panel.setElevation(dp(1));
        return panel;
    }

    private TextView label(String value) {
        TextView result = text(value, 12, INK);
        result.setTypeface(Typeface.DEFAULT_BOLD);
        return result;
    }

    private EditText input(String hint) {
        EditText field = new EditText(this);
        field.setSingleLine(false);
        field.setHint(hint);
        field.setTextColor(INK);
        field.setHintTextColor(MUTED);
        field.setTextSize(14);
        field.setPadding(dp(11), dp(9), dp(11), dp(9));
        field.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
                | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        field.setBackground(rounded(PAPER, dp(7)));
        return field;
    }

    private Button button(String caption) {
        Button result = new Button(this);
        result.setText(caption);
        result.setTextColor(INK);
        result.setTextSize(12);
        result.setTypeface(Typeface.DEFAULT_BOLD);
        result.setAllCaps(false);
        result.setPadding(dp(10), dp(5), dp(10), dp(5));
        result.setBackground(rounded(GREEN, dp(24)));
        return result;
    }

    private TextView text(String value, int size, int color) {
        TextView result = new TextView(this);
        result.setText(value);
        result.setTextSize(size);
        result.setTextColor(color);
        result.setLineSpacing(dp(3), 1f);
        return result;
    }

    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable background = new GradientDrawable();
        background.setColor(color);
        background.setCornerRadius(radius);
        return background;
    }

    private void add(View view) {
        screenContent.addView(view);
    }

    private void add(View view, LinearLayout.LayoutParams params) {
        screenContent.addView(view, params);
    }

    private void addTo(LinearLayout parent, View view, LinearLayout.LayoutParams params) {
        parent.addView(view, params);
    }

    private LinearLayout.LayoutParams topMargin(int margin) {
        LinearLayout.LayoutParams params = matchWrap();
        params.topMargin = dp(margin);
        return params;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private LinearLayout.LayoutParams wrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void openWebsite() {
        openLink(WEBSITE_URL);
    }

    private void openLink(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException exception) {
            toast("Couldn’t open a browser. Visit " + url);
        }
    }

    @Override
    public void onBackPressed() {
        if (currentScreen != 0) {
            showScreen(0);
            return;
        }
        super.onBackPressed();
    }

    private static final class PostIdea {
        private final String platform;
        private final String text;

        private PostIdea(String platform, String text) {
            this.platform = platform;
            this.text = text;
        }
    }
}
