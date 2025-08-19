package com.ss.android.ugc.aweme.specialplus;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SpecialPlusConfig {

    @SerializedName("version")
    public int version;

    @SerializedName("valid_time")
    public SpecialPlusTimePeriod[] validTime = new SpecialPlusTimePeriod[0];

    @SerializedName("plus_icon")
    public SpecialPlusMedia plusIcon = new SpecialPlusMedia();

    @SerializedName("labels")
    public SpecialPlusLabels labels = new SpecialPlusLabels();

    @SerializedName("tips")
    public SpecialPlusTips tips = new SpecialPlusTips();

    @SerializedName("urls")
    public SpecialPlusUrls urls = new SpecialPlusUrls();

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene = 1;

    public final SpecialPlusLabels getLabels() {
        return this.labels;
    }

    public final SpecialPlusMedia getPlusIcon() {
        return this.plusIcon;
    }

    public final int getScene() {
        return this.scene;
    }

    public final SpecialPlusTips getTips() {
        return this.tips;
    }

    public final SpecialPlusUrls getUrls() {
        return this.urls;
    }

    public final SpecialPlusTimePeriod[] getValidTime() {
        return this.validTime;
    }

    public final int getVersion() {
        return this.version;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final void setLabels(SpecialPlusLabels specialPlusLabels) {
        Intrinsics.checkNotNullParameter(specialPlusLabels, "<set-?>");
        this.labels = specialPlusLabels;
    }

    public final void setPlusIcon(SpecialPlusMedia specialPlusMedia) {
        Intrinsics.checkNotNullParameter(specialPlusMedia, "<set-?>");
        this.plusIcon = specialPlusMedia;
    }

    public final void setTips(SpecialPlusTips specialPlusTips) {
        Intrinsics.checkNotNullParameter(specialPlusTips, "<set-?>");
        this.tips = specialPlusTips;
    }

    public final void setUrls(SpecialPlusUrls specialPlusUrls) {
        Intrinsics.checkNotNullParameter(specialPlusUrls, "<set-?>");
        this.urls = specialPlusUrls;
    }

    public final void setValidTime(SpecialPlusTimePeriod[] specialPlusTimePeriodArr) {
        Intrinsics.checkNotNullParameter(specialPlusTimePeriodArr, "<set-?>");
        this.validTime = specialPlusTimePeriodArr;
    }
}
