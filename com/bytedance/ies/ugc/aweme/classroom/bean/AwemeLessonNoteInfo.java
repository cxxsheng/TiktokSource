package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AwemeLessonNoteInfo implements Serializable {

    @SerializedName("forecasts")
    public final List<NoteForecast> forecasts;

    @SerializedName("num_notes")
    public final int numAllNotes;

    @SerializedName("num_user_notes")
    public final int numMyNotes;

    @SerializedName("video_group_id")
    public final String videoGroupId;

    public final AwemeLessonNoteInfo copy(String str, List<NoteForecast> list, int i, int i2) {
        return new AwemeLessonNoteInfo(str, list, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeLessonNoteInfo)) {
            return false;
        }
        AwemeLessonNoteInfo awemeLessonNoteInfo = (AwemeLessonNoteInfo) obj;
        return Intrinsics.areEqual(this.videoGroupId, awemeLessonNoteInfo.videoGroupId) && Intrinsics.areEqual(this.forecasts, awemeLessonNoteInfo.forecasts) && this.numAllNotes == awemeLessonNoteInfo.numAllNotes && this.numMyNotes == awemeLessonNoteInfo.numMyNotes;
    }

    public int hashCode() {
        String str = this.videoGroupId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NoteForecast> list = this.forecasts;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.numAllNotes) * 31) + this.numMyNotes;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeLessonNoteInfo(videoGroupId=");
        sb.append(this.videoGroupId);
        sb.append(", forecasts=");
        sb.append(this.forecasts);
        sb.append(", numAllNotes=");
        sb.append(this.numAllNotes);
        sb.append(", numMyNotes=");
        sb.append(this.numMyNotes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NoteForecast> getForecasts() {
        return this.forecasts;
    }

    public final int getNumAllNotes() {
        return this.numAllNotes;
    }

    public final int getNumMyNotes() {
        return this.numMyNotes;
    }

    public final String getVideoGroupId() {
        return this.videoGroupId;
    }

    public AwemeLessonNoteInfo() {
        this("", null, 0, 0);
    }

    public AwemeLessonNoteInfo(String str, List<NoteForecast> list, int i, int i2) {
        this.videoGroupId = str;
        this.forecasts = list;
        this.numAllNotes = i;
        this.numMyNotes = i2;
    }
}
