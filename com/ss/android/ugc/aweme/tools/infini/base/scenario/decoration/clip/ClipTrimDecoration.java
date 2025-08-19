package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import X.C434050GtM;
import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipTrimDecoration implements IClipDecoration, Serializable {

    @SerializedName("slot_end_time")
    public final long endTimeInTrack;

    @SerializedName("time_clip_end")
    public final long resourceEndTime;

    @SerializedName("time_clip_start")
    public final long resourceStartTime;

    @SerializedName("slot_clip_speed")
    public final float speedInTrack;

    @SerializedName("slot_start_time")
    public final long startTimeInTrack;

    @SerializedName("trim_from")
    public final String trimFrom;

    public final long getEndTimeInTrack() {
        return this.endTimeInTrack;
    }

    public final long getResourceEndTime() {
        return this.resourceEndTime;
    }

    public final long getResourceStartTime() {
        return this.resourceStartTime;
    }

    public final float getSpeedInTrack() {
        return this.speedInTrack;
    }

    public final long getStartTimeInTrack() {
        return this.startTimeInTrack;
    }

    public final String getTrimFrom() {
        return this.trimFrom;
    }

    public final long getTrimDuration() {
        return this.endTimeInTrack - this.startTimeInTrack;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(C434050GtM.LIZ(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public ClipTrimDecoration() {
        this(1.0f, 0L, 0L, 0L, (long) (0 / 1.0f), null);
    }

    public final Pair<Long, Long> getPlayTimeInTrack() {
        return TuplesKt.to(Long.valueOf(this.startTimeInTrack), Long.valueOf(this.endTimeInTrack));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        ClipTrimDecorationApplyHooker clipTrimDecorationApplyHooker = (ClipTrimDecorationApplyHooker) ServiceManagerExt.getOrNull(ClipTrimDecorationApplyHooker.class);
        if (clipTrimDecorationApplyHooker != null) {
            clipTrimDecorationApplyHooker.LIZ(clip, this);
        }
        NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(clip);
        if (nLESegmentVideoLIZ != null) {
            nLESegmentVideoLIZ.setTimeClipStart(this.resourceStartTime * 1000);
            nLESegmentVideoLIZ.setTimeClipEnd(this.resourceEndTime * 1000);
            nLESegmentVideoLIZ.setAbsSpeed(this.speedInTrack);
        }
        clip.LJJIJLIJ(this.startTimeInTrack * 1000);
        clip.LJJIII(this.endTimeInTrack * 1000);
        clip.setExtra("trim_from", this.trimFrom);
    }

    public ClipTrimDecoration(float f, long j, long j2, long j3, long j4, String str) {
        this.speedInTrack = f;
        this.resourceStartTime = j;
        this.resourceEndTime = j2;
        this.startTimeInTrack = j3;
        this.endTimeInTrack = j4;
        this.trimFrom = str;
    }
}
