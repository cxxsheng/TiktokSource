package com.tt.miniapp.guide.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GuidePopupInfo {
    public GuideVersion version = GuideVersion.AWARD;
    public String mainTitle = "";
    public String subTitle = "";
    public String leftButton = "";
    public String rightButton = "";
    public String leftButtonDaKey = "";
    public String rightButtonDaKey = "";
    public String imageUrl = "";
    public String conditionName = "";
    public String guideType = "";
    public String awardType = "";
    public String jumpSchema = "";
    public String extra = "";

    /* loaded from: classes36.dex */
    public enum GuideVersion {
        AWARD
    }

    public final String getAwardType() {
        return this.awardType;
    }

    public final String getConditionName() {
        return this.conditionName;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getGuideType() {
        return this.guideType;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getLeftButton() {
        return this.leftButton;
    }

    public final String getLeftButtonDaKey() {
        return this.leftButtonDaKey;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final String getRightButton() {
        return this.rightButton;
    }

    public final String getRightButtonDaKey() {
        return this.rightButtonDaKey;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final GuideVersion getVersion() {
        return this.version;
    }

    public final void setAwardType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awardType = str;
    }

    public final void setConditionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conditionName = str;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setGuideType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guideType = str;
    }

    public final void setImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setJumpSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpSchema = str;
    }

    public final void setLeftButton(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.leftButton = str;
    }

    public final void setLeftButtonDaKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.leftButtonDaKey = str;
    }

    public final void setMainTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mainTitle = str;
    }

    public final void setRightButton(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rightButton = str;
    }

    public final void setRightButtonDaKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rightButtonDaKey = str;
    }

    public final void setSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }

    public final void setVersion(GuideVersion guideVersion) {
        Intrinsics.checkNotNullParameter(guideVersion, "<set-?>");
        this.version = guideVersion;
    }
}
