package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutVideoStickerPointMusicState implements State {
    public final JediBooleanEvent dismissAnimateEvent;
    public final JediBooleanEvent musicDialogVisibleEvent;
    public final Boolean musicViewVisible;
    public final JediBooleanEvent showAnimateEvent;
    public final JediTripeEvent<Boolean, Integer, Boolean> startMusicEvent;

    public final CutVideoStickerPointMusicState copy(JediTripeEvent<Boolean, Integer, Boolean> jediTripeEvent, JediBooleanEvent jediBooleanEvent, JediBooleanEvent jediBooleanEvent2, JediBooleanEvent jediBooleanEvent3, Boolean bool) {
        return new CutVideoStickerPointMusicState(jediTripeEvent, jediBooleanEvent, jediBooleanEvent2, jediBooleanEvent3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoStickerPointMusicState)) {
            return false;
        }
        CutVideoStickerPointMusicState cutVideoStickerPointMusicState = (CutVideoStickerPointMusicState) obj;
        return Intrinsics.areEqual(this.startMusicEvent, cutVideoStickerPointMusicState.startMusicEvent) && Intrinsics.areEqual(this.showAnimateEvent, cutVideoStickerPointMusicState.showAnimateEvent) && Intrinsics.areEqual(this.dismissAnimateEvent, cutVideoStickerPointMusicState.dismissAnimateEvent) && Intrinsics.areEqual(this.musicDialogVisibleEvent, cutVideoStickerPointMusicState.musicDialogVisibleEvent) && Intrinsics.areEqual(this.musicViewVisible, cutVideoStickerPointMusicState.musicViewVisible);
    }

    public int hashCode() {
        JediTripeEvent<Boolean, Integer, Boolean> jediTripeEvent = this.startMusicEvent;
        int iHashCode = (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode()) * 31;
        JediBooleanEvent jediBooleanEvent = this.showAnimateEvent;
        int iHashCode2 = (iHashCode + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent2 = this.dismissAnimateEvent;
        int iHashCode3 = (iHashCode2 + (jediBooleanEvent2 == null ? 0 : jediBooleanEvent2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent3 = this.musicDialogVisibleEvent;
        int iHashCode4 = (iHashCode3 + (jediBooleanEvent3 == null ? 0 : jediBooleanEvent3.hashCode())) * 31;
        Boolean bool = this.musicViewVisible;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoStickerPointMusicState(startMusicEvent=");
        sb.append(this.startMusicEvent);
        sb.append(", showAnimateEvent=");
        sb.append(this.showAnimateEvent);
        sb.append(", dismissAnimateEvent=");
        sb.append(this.dismissAnimateEvent);
        sb.append(", musicDialogVisibleEvent=");
        sb.append(this.musicDialogVisibleEvent);
        sb.append(", musicViewVisible=");
        sb.append(this.musicViewVisible);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getDismissAnimateEvent() {
        return this.dismissAnimateEvent;
    }

    public final JediBooleanEvent getMusicDialogVisibleEvent() {
        return this.musicDialogVisibleEvent;
    }

    public final Boolean getMusicViewVisible() {
        return this.musicViewVisible;
    }

    public final JediBooleanEvent getShowAnimateEvent() {
        return this.showAnimateEvent;
    }

    public final JediTripeEvent<Boolean, Integer, Boolean> getStartMusicEvent() {
        return this.startMusicEvent;
    }

    public CutVideoStickerPointMusicState() {
        this(null, null, null, null, null);
    }

    public CutVideoStickerPointMusicState(JediTripeEvent<Boolean, Integer, Boolean> jediTripeEvent, JediBooleanEvent jediBooleanEvent, JediBooleanEvent jediBooleanEvent2, JediBooleanEvent jediBooleanEvent3, Boolean bool) {
        this.startMusicEvent = jediTripeEvent;
        this.showAnimateEvent = jediBooleanEvent;
        this.dismissAnimateEvent = jediBooleanEvent2;
        this.musicDialogVisibleEvent = jediBooleanEvent3;
        this.musicViewVisible = bool;
    }
}
