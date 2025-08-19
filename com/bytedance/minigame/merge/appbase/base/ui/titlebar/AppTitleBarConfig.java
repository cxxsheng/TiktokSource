package com.bytedance.minigame.merge.appbase.base.ui.titlebar;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AppTitleBarConfig {
    public static final Companion Companion = new Companion();
    public String navigationStyle = "";
    public String navigationBarTitleText = "";
    public String navigationBarTextStyle = "white";
    public String navigationBarBackgroundColor = "#000000";
    public String transparentTitle = "none";

    public final String getNavigationBarBackgroundColor() {
        return this.navigationBarBackgroundColor;
    }

    public final String getNavigationBarTextStyle() {
        return this.navigationBarTextStyle;
    }

    public final String getNavigationBarTitleText() {
        return this.navigationBarTitleText;
    }

    public final String getNavigationStyle() {
        return this.navigationStyle;
    }

    public final String getTransparentTitle() {
        return this.transparentTitle;
    }

    public final void setNavigationBarBackgroundColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.navigationBarBackgroundColor = str;
    }

    public final void setNavigationBarTextStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.navigationBarTextStyle = str;
    }

    public final void setNavigationBarTitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.navigationBarTitleText = str;
    }

    public final void setNavigationStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.navigationStyle = str;
    }

    public final void setTransparentTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transparentTitle = str;
    }

    public static final class Companion {
        public final AppTitleBarConfig fromJSON(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            AppTitleBarConfig appTitleBarConfig = new AppTitleBarConfig();
            String strOptString = jsonObject.optString("navigationStyle");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"navigationStyle\")");
            appTitleBarConfig.setNavigationStyle(strOptString);
            String strOptString2 = jsonObject.optString("navigationBarTitleText");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"navigationBarTitleText\")");
            appTitleBarConfig.setNavigationBarTitleText(strOptString2);
            String strOptString3 = jsonObject.optString("navigationBarTextStyle", "white");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(\"na…STYLE_WHITE\n            )");
            appTitleBarConfig.setNavigationBarTextStyle(strOptString3);
            String strOptString4 = jsonObject.optString("navigationBarBackgroundColor", "#000000");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonObject.optString(\"na…GROUNDCOLOR\n            )");
            appTitleBarConfig.setNavigationBarBackgroundColor(strOptString4);
            String strOptString5 = jsonObject.optString("transparentTitle", "none");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "jsonObject.optString(\"tr…, TRANSPARENT_TITLE_NONE)");
            appTitleBarConfig.setTransparentTitle(strOptString5);
            return appTitleBarConfig;
        }
    }
}
