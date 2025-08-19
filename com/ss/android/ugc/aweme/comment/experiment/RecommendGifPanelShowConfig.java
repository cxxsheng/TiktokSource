package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class RecommendGifPanelShowConfig implements Serializable {

    @SerializedName("auto_recommend_exit_times")
    public final int autoRecommendExitTimes;

    @SerializedName("auto_recommend_max_click_times_before_exit")
    public final int autoRecommendMaxClickTimesBeforeExit;

    @SerializedName("can_dismiss_recommend_gif_by_touch_comment_list_page")
    public final boolean canDismissRecommendGifByTouchCommentListPage;

    @SerializedName("crash_widget_manager_fix")
    public final boolean crashWidgetManagerFix;

    @SerializedName("gif_widget_scroll_conflict_fix")
    public final boolean gifWidgetScrollConflictFix;

    @SerializedName("input_search_exit_times")
    public final int inputSearchExitTimes;

    @SerializedName("input_search_max_click_times_before_exit")
    public final int inputSearchMaxClickTimesBeforeExit;

    @SerializedName("memory_leak_eventbus_fix")
    public final int memoryLeakEventBusFix;

    @SerializedName("recommend_gif_show_time")
    public final int recommendGifShowTime;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.recommendGifShowTime), Integer.valueOf(this.autoRecommendMaxClickTimesBeforeExit), Integer.valueOf(this.autoRecommendExitTimes), Integer.valueOf(this.inputSearchMaxClickTimesBeforeExit), Integer.valueOf(this.inputSearchExitTimes), Boolean.valueOf(this.canDismissRecommendGifByTouchCommentListPage), Boolean.valueOf(this.gifWidgetScrollConflictFix), Integer.valueOf(this.memoryLeakEventBusFix), Boolean.valueOf(this.crashWidgetManagerFix)};
    }

    public final RecommendGifPanelShowConfig copy(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, int i6, boolean z3) {
        return new RecommendGifPanelShowConfig(i, i2, i3, i4, i5, z, z2, i6, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecommendGifPanelShowConfig) {
            return CheckNpe.checkEqual(((RecommendGifPanelShowConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecommendGifPanelShowConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getAutoRecommendExitTimes() {
        return this.autoRecommendExitTimes;
    }

    public final int getAutoRecommendMaxClickTimesBeforeExit() {
        return this.autoRecommendMaxClickTimesBeforeExit;
    }

    public final boolean getCanDismissRecommendGifByTouchCommentListPage() {
        return this.canDismissRecommendGifByTouchCommentListPage;
    }

    public final boolean getCrashWidgetManagerFix() {
        return this.crashWidgetManagerFix;
    }

    public final boolean getGifWidgetScrollConflictFix() {
        return this.gifWidgetScrollConflictFix;
    }

    public final int getInputSearchExitTimes() {
        return this.inputSearchExitTimes;
    }

    public final int getInputSearchMaxClickTimesBeforeExit() {
        return this.inputSearchMaxClickTimesBeforeExit;
    }

    public final int getMemoryLeakEventBusFix() {
        return this.memoryLeakEventBusFix;
    }

    public final int getRecommendGifShowTime() {
        return this.recommendGifShowTime;
    }

    public RecommendGifPanelShowConfig() {
        this(8, 3, 5, 3, 5, true, true, 2, true);
    }

    public RecommendGifPanelShowConfig(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, int i6, boolean z3) {
        this.recommendGifShowTime = i;
        this.autoRecommendMaxClickTimesBeforeExit = i2;
        this.autoRecommendExitTimes = i3;
        this.inputSearchMaxClickTimesBeforeExit = i4;
        this.inputSearchExitTimes = i5;
        this.canDismissRecommendGifByTouchCommentListPage = z;
        this.gifWidgetScrollConflictFix = z2;
        this.memoryLeakEventBusFix = i6;
        this.crashWidgetManagerFix = z3;
    }
}
