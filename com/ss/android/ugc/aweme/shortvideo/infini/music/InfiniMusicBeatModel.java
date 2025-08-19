package com.ss.android.ugc.aweme.shortvideo.infini.music;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMusicBeatModel implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("beat_mode_state")
    public final int beatModeState;

    @SerializedName("cancelable_toast_has_already_shown")
    public boolean cancelableToastHasAlreadyShown;

    @SerializedName("manual_apply_beats")
    public boolean manualApplyBeats;

    @SerializedName("slides_beat_info_list")
    public ArrayList<SlidesBeatInfo> slidesBeatInfoList;

    public static final class Companion {
    }

    @JvmStatic
    public static final boolean isBeatClickable(int i) {
        Companion.getClass();
        return i == 1 || i == 3;
    }

    public final InfiniMusicBeatModel copy(int i, ArrayList<SlidesBeatInfo> arrayList, boolean z, boolean z2) {
        return new InfiniMusicBeatModel(i, arrayList, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniMusicBeatModel)) {
            return false;
        }
        InfiniMusicBeatModel infiniMusicBeatModel = (InfiniMusicBeatModel) obj;
        return this.beatModeState == infiniMusicBeatModel.beatModeState && Intrinsics.areEqual(this.slidesBeatInfoList, infiniMusicBeatModel.slidesBeatInfoList) && this.cancelableToastHasAlreadyShown == infiniMusicBeatModel.cancelableToastHasAlreadyShown && this.manualApplyBeats == infiniMusicBeatModel.manualApplyBeats;
    }

    public int hashCode() {
        int i = this.beatModeState * 31;
        ArrayList<SlidesBeatInfo> arrayList = this.slidesBeatInfoList;
        return ((((i + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + (this.cancelableToastHasAlreadyShown ? 1231 : 1237)) * 31) + (this.manualApplyBeats ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniMusicBeatModel(beatModeState=");
        sb.append(this.beatModeState);
        sb.append(", slidesBeatInfoList=");
        sb.append(this.slidesBeatInfoList);
        sb.append(", cancelableToastHasAlreadyShown=");
        sb.append(this.cancelableToastHasAlreadyShown);
        sb.append(", manualApplyBeats=");
        sb.append(this.manualApplyBeats);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBeatModeState() {
        return this.beatModeState;
    }

    public final boolean getCancelableToastHasAlreadyShown() {
        return this.cancelableToastHasAlreadyShown;
    }

    public final boolean getManualApplyBeats() {
        return this.manualApplyBeats;
    }

    public final ArrayList<SlidesBeatInfo> getSlidesBeatInfoList() {
        return this.slidesBeatInfoList;
    }

    public InfiniMusicBeatModel() {
        this(0, null, false, false);
    }

    public final boolean isMusicBeatOpen() {
        if (this.beatModeState > 1) {
            return true;
        }
        return false;
    }

    public final boolean isUseMusicBeat() {
        if (this.beatModeState > 2) {
            return true;
        }
        return false;
    }

    public final void setCancelableToastHasAlreadyShown(boolean z) {
        this.cancelableToastHasAlreadyShown = z;
    }

    public final void setManualApplyBeats(boolean z) {
        this.manualApplyBeats = z;
    }

    public final void setSlidesBeatInfoList(ArrayList<SlidesBeatInfo> arrayList) {
        this.slidesBeatInfoList = arrayList;
    }

    public InfiniMusicBeatModel(int i, ArrayList<SlidesBeatInfo> arrayList, boolean z, boolean z2) {
        this.beatModeState = i;
        this.slidesBeatInfoList = arrayList;
        this.cancelableToastHasAlreadyShown = z;
        this.manualApplyBeats = z2;
    }
}
