package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class SearchBackGestureOptimizeConfig {

    @SerializedName("anchor_performance_fix")
    public final boolean anchorPerformanceFix;

    @SerializedName("detail_back_anchor_enable")
    public final boolean detailBackAnchorEnable;

    @SerializedName("detail_back_gesture_enable")
    public final boolean detailBackGestureEnable;

    @SerializedName("dynamic_ambient_fix")
    public final boolean dynamicAmbientFix;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("gesture_forbid_interact_enable")
    public final boolean gestureForbidInteractEnable;

    @SerializedName("gesture_horizontal_angle")
    public final int gestureHorizontalAngle;

    @SerializedName("gesture_slide_threshold")
    public final float gestureSlideThreshold;

    @SerializedName("lynx_detail_back_gesture_enable")
    public final boolean lynxDetailBackGestureEnable;

    @SerializedName("result_gesture_enable")
    public final boolean resultGestureEnable;

    @SerializedName("slide_by_activity_duration")
    public final int slideByActivityDuration;

    @SerializedName("slide_by_activity_enable")
    public final boolean slideByActivityEnable;

    @SerializedName("slide_result_to_square_duration")
    public final int slideResultToSquareDuration;

    @SerializedName("slide_result_to_square_enable")
    public final boolean slideResultToSquareEnable;

    @SerializedName("slide_result_to_sug_duration")
    public final int slideResultToSugDuration;

    @SerializedName("slide_result_to_sug_enable")
    public final boolean slideResultToSugEnable;

    @SerializedName("slide_sug_to_result_duration")
    public final int slideSugToResultDuration;

    @SerializedName("slide_sug_to_result_enable")
    public final boolean slideSugToResultEnable;

    @SerializedName("slide_sug_to_square_duration")
    public final int slideSugToSquareDuration;

    @SerializedName("slide_sug_to_square_enable")
    public final boolean slideSugToSquareEnable;

    @SerializedName("square_gesture_enable")
    public final boolean squareGestureEnable;

    @SerializedName("sug_gesture_enable")
    public final boolean sugGestureEnable;

    @SerializedName("xiaomi_swipe_bug_fix")
    public final boolean xiaomiSwipeBugFix;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.gestureHorizontalAngle), Float.valueOf(this.gestureSlideThreshold), Boolean.valueOf(this.sugGestureEnable), Boolean.valueOf(this.squareGestureEnable), Boolean.valueOf(this.resultGestureEnable), Boolean.valueOf(this.detailBackGestureEnable), Boolean.valueOf(this.slideSugToSquareEnable), Integer.valueOf(this.slideSugToSquareDuration), Boolean.valueOf(this.slideSugToResultEnable), Integer.valueOf(this.slideSugToResultDuration), Boolean.valueOf(this.slideResultToSquareEnable), Integer.valueOf(this.slideResultToSquareDuration), Boolean.valueOf(this.slideResultToSugEnable), Integer.valueOf(this.slideResultToSugDuration), Boolean.valueOf(this.slideByActivityEnable), Integer.valueOf(this.slideByActivityDuration), Boolean.valueOf(this.detailBackAnchorEnable), Boolean.valueOf(this.gestureForbidInteractEnable), Boolean.valueOf(this.lynxDetailBackGestureEnable), Boolean.valueOf(this.anchorPerformanceFix), Boolean.valueOf(this.xiaomiSwipeBugFix), Boolean.valueOf(this.dynamicAmbientFix)};
    }

    public final SearchBackGestureOptimizeConfig copy(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        return new SearchBackGestureOptimizeConfig(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, z11, z12, z13, z14, z15, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchBackGestureOptimizeConfig) {
            return CheckNpe.checkEqual(((SearchBackGestureOptimizeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchBackGestureOptimizeConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAnchorPerformanceFix() {
        return this.anchorPerformanceFix;
    }

    public final boolean getDetailBackAnchorEnable() {
        return this.detailBackAnchorEnable;
    }

    public final boolean getDetailBackGestureEnable() {
        return this.detailBackGestureEnable;
    }

    public final boolean getDynamicAmbientFix() {
        return this.dynamicAmbientFix;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getGestureForbidInteractEnable() {
        return this.gestureForbidInteractEnable;
    }

    public final int getGestureHorizontalAngle() {
        return this.gestureHorizontalAngle;
    }

    public final float getGestureSlideThreshold() {
        return this.gestureSlideThreshold;
    }

    public final boolean getLynxDetailBackGestureEnable() {
        return this.lynxDetailBackGestureEnable;
    }

    public final boolean getResultGestureEnable() {
        return this.resultGestureEnable;
    }

    public final int getSlideByActivityDuration() {
        return this.slideByActivityDuration;
    }

    public final boolean getSlideByActivityEnable() {
        return this.slideByActivityEnable;
    }

    public final int getSlideResultToSquareDuration() {
        return this.slideResultToSquareDuration;
    }

    public final boolean getSlideResultToSquareEnable() {
        return this.slideResultToSquareEnable;
    }

    public final int getSlideResultToSugDuration() {
        return this.slideResultToSugDuration;
    }

    public final boolean getSlideResultToSugEnable() {
        return this.slideResultToSugEnable;
    }

    public final int getSlideSugToResultDuration() {
        return this.slideSugToResultDuration;
    }

    public final boolean getSlideSugToResultEnable() {
        return this.slideSugToResultEnable;
    }

    public final int getSlideSugToSquareDuration() {
        return this.slideSugToSquareDuration;
    }

    public final boolean getSlideSugToSquareEnable() {
        return this.slideSugToSquareEnable;
    }

    public final boolean getSquareGestureEnable() {
        return this.squareGestureEnable;
    }

    public final boolean getSugGestureEnable() {
        return this.sugGestureEnable;
    }

    public final boolean getXiaomiSwipeBugFix() {
        return this.xiaomiSwipeBugFix;
    }

    public SearchBackGestureOptimizeConfig() {
        this(false, 60, 0.4f, false, true, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z) {
        this(z, 60, 0.4f, false, true, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i) {
        this(z, i, 0.4f, false, true, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f) {
        this(z, i, f, false, true, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2) {
        this(z, i, f, z2, true, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3) {
        this(z, i, f, z2, z3, false, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4) {
        this(z, i, f, z2, z3, z4, false, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5) {
        this(z, i, f, z2, z3, z4, z5, false, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this(z, i, f, z2, z3, z4, z5, z6, 300, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, false, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, 300, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, false, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, 300, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, false, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, 300, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, false, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, 300, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11, boolean z12) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, z11, z12, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, true, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, z11, true, true, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11, boolean z12, boolean z13) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, z11, z12, z13, true, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11, boolean z12, boolean z13, boolean z14) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, z11, z12, z13, z14, true, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this(z, i, f, z2, z3, z4, z5, z6, i2, z7, i3, z8, i4, z9, i5, z10, i6, z11, z12, z13, z14, z15, true);
    }

    public SearchBackGestureOptimizeConfig(boolean z, int i, float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, boolean z8, int i4, boolean z9, int i5, boolean z10, int i6, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.enable = z;
        this.gestureHorizontalAngle = i;
        this.gestureSlideThreshold = f;
        this.sugGestureEnable = z2;
        this.squareGestureEnable = z3;
        this.resultGestureEnable = z4;
        this.detailBackGestureEnable = z5;
        this.slideSugToSquareEnable = z6;
        this.slideSugToSquareDuration = i2;
        this.slideSugToResultEnable = z7;
        this.slideSugToResultDuration = i3;
        this.slideResultToSquareEnable = z8;
        this.slideResultToSquareDuration = i4;
        this.slideResultToSugEnable = z9;
        this.slideResultToSugDuration = i5;
        this.slideByActivityEnable = z10;
        this.slideByActivityDuration = i6;
        this.detailBackAnchorEnable = z11;
        this.gestureForbidInteractEnable = z12;
        this.lynxDetailBackGestureEnable = z13;
        this.anchorPerformanceFix = z14;
        this.xiaomiSwipeBugFix = z15;
        this.dynamicAmbientFix = z16;
    }
}
