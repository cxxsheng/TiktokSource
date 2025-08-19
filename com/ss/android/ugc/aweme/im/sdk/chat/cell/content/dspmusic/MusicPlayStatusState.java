package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicPlayStatusState extends C05I4 {
    public final Function0<Unit> pauseClickListener;
    public final Function0<Unit> playClickListener;
    public final PlaybackState playState;
    public final Function0<Unit> resumeClickListener;
    public final boolean show;

    public final MusicPlayStatusState copy(boolean z, PlaybackState playbackState, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        return new MusicPlayStatusState(z, playbackState, function0, function02, function03);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicPlayStatusState)) {
            return false;
        }
        MusicPlayStatusState musicPlayStatusState = (MusicPlayStatusState) obj;
        return this.show == musicPlayStatusState.show && this.playState == musicPlayStatusState.playState && Intrinsics.areEqual(this.pauseClickListener, musicPlayStatusState.pauseClickListener) && Intrinsics.areEqual(this.resumeClickListener, musicPlayStatusState.resumeClickListener) && Intrinsics.areEqual(this.playClickListener, musicPlayStatusState.playClickListener);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        PlaybackState playbackState = this.playState;
        int iHashCode = (i + (playbackState == null ? 0 : playbackState.hashCode())) * 31;
        Function0<Unit> function0 = this.pauseClickListener;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.resumeClickListener;
        int iHashCode3 = (iHashCode2 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function0<Unit> function03 = this.playClickListener;
        return iHashCode3 + (function03 != null ? function03.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicPlayStatusState(show=");
        sb.append(this.show);
        sb.append(", playState=");
        sb.append(this.playState);
        sb.append(", pauseClickListener=");
        sb.append(this.pauseClickListener);
        sb.append(", resumeClickListener=");
        sb.append(this.resumeClickListener);
        sb.append(", playClickListener=");
        sb.append(this.playClickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function0<Unit> getPauseClickListener() {
        return this.pauseClickListener;
    }

    public final Function0<Unit> getPlayClickListener() {
        return this.playClickListener;
    }

    public final PlaybackState getPlayState() {
        return this.playState;
    }

    public final Function0<Unit> getResumeClickListener() {
        return this.resumeClickListener;
    }

    public final boolean getShow() {
        return this.show;
    }

    public MusicPlayStatusState() {
        this(false, null, null, null, null);
    }

    public MusicPlayStatusState(boolean z, PlaybackState playbackState, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        this.show = z;
        this.playState = playbackState;
        this.pauseClickListener = function0;
        this.resumeClickListener = function02;
        this.playClickListener = function03;
    }
}
