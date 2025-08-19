package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.ies.nle.editor_jni.NLEEventTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniTimeStampData implements Serializable {
    public transient HashMap<String, NLEEventTrace> a;

    @SerializedName("activity_create_end_time")
    public long activityCreateEndTime;

    @SerializedName("activity_create_start_time")
    public long activityCreateStartTime;

    @SerializedName("activity_first_resume_time")
    public long activityFirstResumeTime;

    @SerializedName("activity_last_resume_time")
    public long activityLastResumeTime;

    @SerializedName("before_fill_creation_data_time")
    public long beforeFillCreationDataTime;

    @SerializedName("choreographer_first_do_frame_time_")
    public long choreographerFirstDoFrameTime;

    @SerializedName("cover_first_render_time")
    public long coverFirstRenderTime;

    @SerializedName("go_next_end_time")
    public long goNextEndTime;

    @SerializedName("go_next_start_time")
    public long goNextStartTime;

    @SerializedName("intent_launch_activity_time")
    public long intentLaunchActivityTime;

    @SerializedName("is_used_first_frame_ultra_bmp")
    public boolean isUsedFirstFrameUltraBmp;

    @SerializedName("nle_first_render_time")
    public long nleFirstRenderTime;

    @SerializedName("nle_frame_top_n_render_time")
    public long nleTopNFrameRenderTime;

    @SerializedName("root_ui_create_finish_time")
    public long rootUiCreateFinishTime;

    @SerializedName("root_ui_create_start_time")
    public long rootUiCreateStartTime;

    @SerializedName("start_edit_activity_time")
    public long startEditActivityTime;

    @SerializedName("start_play_time")
    public long startPlayTime;

    @SerializedName("ui_first_render_time")
    public long uiFirstRenderTime;

    public final void recordUsedFirstFrameUltraBmp() {
        this.isUsedFirstFrameUltraBmp = true;
    }

    public final long getActivityCreateEndTime() {
        return this.activityCreateEndTime;
    }

    public final long getActivityCreateStartTime() {
        return this.activityCreateStartTime;
    }

    public final long getActivityFirstResumeTime() {
        return this.activityFirstResumeTime;
    }

    public final long getActivityLastResumeTime() {
        return this.activityLastResumeTime;
    }

    public final long getBeforeFillCreationDataTime() {
        return this.beforeFillCreationDataTime;
    }

    public final long getChoreographerFirstDoFrameTime() {
        return this.choreographerFirstDoFrameTime;
    }

    public final long getCoverFirstRenderTime() {
        return this.coverFirstRenderTime;
    }

    public final long getGoNextEndTime() {
        return this.goNextEndTime;
    }

    public final long getGoNextStartTime() {
        return this.goNextStartTime;
    }

    public final long getIntentLaunchActivityTime() {
        return this.intentLaunchActivityTime;
    }

    public final long getNleFirstRenderTime() {
        return this.nleFirstRenderTime;
    }

    public final long getNleTopNFrameRenderTime() {
        return this.nleTopNFrameRenderTime;
    }

    public final long getRootUiCreateFinishTime() {
        return this.rootUiCreateFinishTime;
    }

    public final long getRootUiCreateStartTime() {
        return this.rootUiCreateStartTime;
    }

    public final long getStartEditActivityTime() {
        return this.startEditActivityTime;
    }

    public final long getStartPlayTime() {
        return this.startPlayTime;
    }

    public final long getUiFirstRenderTime() {
        return this.uiFirstRenderTime;
    }

    public final HashMap<String, NLEEventTrace> getVeEvents() {
        return this.a;
    }

    public final boolean isUsedFirstFrameUltraBmp() {
        return this.isUsedFirstFrameUltraBmp;
    }

    public final long getActivityCreateTimeCost() {
        return this.activityCreateEndTime - this.activityCreateStartTime;
    }

    public final long getChoreographerFirstDoFrameDuration() {
        return this.choreographerFirstDoFrameTime - this.startEditActivityTime;
    }

    public final long getCoverFirstFrameDuration() {
        return this.coverFirstRenderTime - this.startEditActivityTime;
    }

    public final long getNLEFirstToNFrameRenderCost() {
        return this.nleTopNFrameRenderTime - this.nleFirstRenderTime;
    }

    public final long getNLERenderTimeCost() {
        return this.nleFirstRenderTime - this.activityCreateStartTime;
    }

    public final long getOriginalFirstFrameDuration() {
        return this.nleFirstRenderTime - this.startEditActivityTime;
    }

    public final long getOriginalUIFirstFrameDuration() {
        return this.uiFirstRenderTime - this.startEditActivityTime;
    }

    public final long getRootComponentCreateDuration() {
        return this.rootUiCreateFinishTime - this.startEditActivityTime;
    }

    public final long getRootComponentCreateTimeCost() {
        return this.rootUiCreateFinishTime - this.rootUiCreateStartTime;
    }

    public final long getStartActivityTimeCost() {
        return this.nleFirstRenderTime - this.intentLaunchActivityTime;
    }

    public final long getUIRenderTimeCost() {
        return this.uiFirstRenderTime - this.activityCreateStartTime;
    }

    public final void recordComponentCreateEnd() {
        this.rootUiCreateFinishTime = System.currentTimeMillis();
    }

    public final long getUserFirstFrameDuration() {
        long jCurrentTimeMillis = this.coverFirstRenderTime;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = this.nleFirstRenderTime;
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        return Math.min(jCurrentTimeMillis, jCurrentTimeMillis2) - this.startEditActivityTime;
    }

    public final long getUserFirstFrameTime() {
        long jCurrentTimeMillis = this.coverFirstRenderTime;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = this.nleFirstRenderTime;
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        return Math.min(jCurrentTimeMillis, jCurrentTimeMillis2);
    }

    public final void recordActivityResume() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.activityFirstResumeTime <= 0) {
            this.activityFirstResumeTime = jCurrentTimeMillis;
        }
        this.activityLastResumeTime = jCurrentTimeMillis;
    }

    public final void recordChoreographerFirstDoFrameTime(long j) {
        this.choreographerFirstDoFrameTime = j;
    }

    public final void recordCoverFirstFrame(long j) {
        this.coverFirstRenderTime = j;
    }

    public final void recordNLEFirstFrame(long j) {
        this.nleFirstRenderTime = j;
    }

    public final void recordNLETopNFrame(long j) {
        this.nleTopNFrameRenderTime = j;
    }

    public final void recordUICreateStart(long j) {
        this.rootUiCreateStartTime = j;
    }

    public final void recordUIFirstFrame(long j) {
        this.uiFirstRenderTime = j;
    }

    public final void setGoNextEndTime(long j) {
        this.goNextEndTime = j;
    }

    public final void setStartPlayTime(long j) {
        this.startPlayTime = j;
    }

    public final void recordVEEvent(HashMap<String, NLEEventTrace> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.a = events;
    }

    public final void recordActivityCreate(long j, long j2) {
        this.activityCreateStartTime = j;
        this.activityCreateEndTime = j2;
    }

    public final void recordGoNextTime(long j, long j2) {
        this.goNextStartTime = j;
        this.goNextEndTime = j2;
    }

    public final void recordLaunchTime(long j, long j2, long j3) {
        this.startEditActivityTime = j;
        this.beforeFillCreationDataTime = j2;
        this.intentLaunchActivityTime = j3;
    }
}
