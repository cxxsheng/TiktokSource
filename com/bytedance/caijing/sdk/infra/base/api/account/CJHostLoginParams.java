package com.bytedance.caijing.sdk.infra.base.api.account;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CJHostLoginParams {
    public static final Companion Companion = new Companion();
    public String enterMethod;
    public LoginPageHeightCallback heightCallback;
    public Boolean isBGTransparent;
    public Boolean isForbidOutsideTouch;
    public Boolean isImmerseStatusBar;
    public Boolean isStatusBarDuckFontColor;
    public boolean keepCallback;
    public String loginDesc;
    public Boolean needOutlineShadow;
    public Boolean needThemeConfig;
    public final boolean onlyLogin;
    public LoginDialogOutSideClickListener outSideClickListener;
    public boolean showHalfPage;
    public String themeId;
    public String trackInfoJsonStr;
    public final String triggerFrom;

    public static final class Companion {
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final LoginPageHeightCallback getHeightCallback() {
        return this.heightCallback;
    }

    public final boolean getKeepCallback() {
        return this.keepCallback;
    }

    public final String getLoginDesc() {
        return this.loginDesc;
    }

    public final Boolean getNeedOutlineShadow() {
        return this.needOutlineShadow;
    }

    public final Boolean getNeedThemeConfig() {
        return this.needThemeConfig;
    }

    public final boolean getOnlyLogin() {
        return this.onlyLogin;
    }

    public final LoginDialogOutSideClickListener getOutSideClickListener() {
        return this.outSideClickListener;
    }

    public final boolean getShowHalfPage() {
        return this.showHalfPage;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public final String getTrackInfoJsonStr() {
        return this.trackInfoJsonStr;
    }

    public final String getTriggerFrom() {
        return this.triggerFrom;
    }

    public final Boolean isBGTransparent() {
        return this.isBGTransparent;
    }

    public final Boolean isForbidOutsideTouch() {
        return this.isForbidOutsideTouch;
    }

    public final Boolean isImmerseStatusBar() {
        return this.isImmerseStatusBar;
    }

    public final Boolean isStatusBarDuckFontColor() {
        return this.isStatusBarDuckFontColor;
    }

    public final void setBGTransparent(Boolean bool) {
        this.isBGTransparent = bool;
    }

    public final void setForbidOutsideTouch(Boolean bool) {
        this.isForbidOutsideTouch = bool;
    }

    public final void setHeightCallback(LoginPageHeightCallback loginPageHeightCallback) {
        this.heightCallback = loginPageHeightCallback;
    }

    public final void setImmerseStatusBar(Boolean bool) {
        this.isImmerseStatusBar = bool;
    }

    public final void setKeepCallback(boolean z) {
        this.keepCallback = z;
    }

    public final void setNeedOutlineShadow(Boolean bool) {
        this.needOutlineShadow = bool;
    }

    public final void setNeedThemeConfig(Boolean bool) {
        this.needThemeConfig = bool;
    }

    public final void setOutSideClickListener(LoginDialogOutSideClickListener loginDialogOutSideClickListener) {
        this.outSideClickListener = loginDialogOutSideClickListener;
    }

    public final void setShowHalfPage(boolean z) {
        this.showHalfPage = z;
    }

    public final void setStatusBarDuckFontColor(Boolean bool) {
        this.isStatusBarDuckFontColor = bool;
    }

    public final void setTrackInfoJsonStr(String str) {
        this.trackInfoJsonStr = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setLoginDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loginDesc = str;
    }

    public final void setThemeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.themeId = str;
    }

    public CJHostLoginParams(String triggerFrom, boolean z) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        this.triggerFrom = triggerFrom;
        this.onlyLogin = z;
        this.enterMethod = "";
        this.loginDesc = "";
        this.themeId = "";
    }
}
