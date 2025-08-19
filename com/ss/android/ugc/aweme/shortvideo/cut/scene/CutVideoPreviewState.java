package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutVideoPreviewState implements State {
    public final JediPairEvent<Integer, Integer> resetSurfaceSizeEvent;
    public final JediUnitEvent restartProgress;
    public final Boolean surfaceEnable;
    public final JediIntEvent updateBottomMarginEvent;
    public final JediUnitEvent updateVEDisplayEvent;

    public final CutVideoPreviewState copy(JediUnitEvent jediUnitEvent, Boolean bool, JediPairEvent<Integer, Integer> jediPairEvent, JediIntEvent jediIntEvent, JediUnitEvent jediUnitEvent2) {
        return new CutVideoPreviewState(jediUnitEvent, bool, jediPairEvent, jediIntEvent, jediUnitEvent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoPreviewState)) {
            return false;
        }
        CutVideoPreviewState cutVideoPreviewState = (CutVideoPreviewState) obj;
        return Intrinsics.areEqual(this.restartProgress, cutVideoPreviewState.restartProgress) && Intrinsics.areEqual(this.surfaceEnable, cutVideoPreviewState.surfaceEnable) && Intrinsics.areEqual(this.resetSurfaceSizeEvent, cutVideoPreviewState.resetSurfaceSizeEvent) && Intrinsics.areEqual(this.updateBottomMarginEvent, cutVideoPreviewState.updateBottomMarginEvent) && Intrinsics.areEqual(this.updateVEDisplayEvent, cutVideoPreviewState.updateVEDisplayEvent);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.restartProgress;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        Boolean bool = this.surfaceEnable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        JediPairEvent<Integer, Integer> jediPairEvent = this.resetSurfaceSizeEvent;
        int iHashCode3 = (iHashCode2 + (jediPairEvent == null ? 0 : jediPairEvent.hashCode())) * 31;
        JediIntEvent jediIntEvent = this.updateBottomMarginEvent;
        int iHashCode4 = (iHashCode3 + (jediIntEvent == null ? 0 : jediIntEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.updateVEDisplayEvent;
        return iHashCode4 + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoPreviewState(restartProgress=");
        sb.append(this.restartProgress);
        sb.append(", surfaceEnable=");
        sb.append(this.surfaceEnable);
        sb.append(", resetSurfaceSizeEvent=");
        sb.append(this.resetSurfaceSizeEvent);
        sb.append(", updateBottomMarginEvent=");
        sb.append(this.updateBottomMarginEvent);
        sb.append(", updateVEDisplayEvent=");
        sb.append(this.updateVEDisplayEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediPairEvent<Integer, Integer> getResetSurfaceSizeEvent() {
        return this.resetSurfaceSizeEvent;
    }

    public final JediUnitEvent getRestartProgress() {
        return this.restartProgress;
    }

    public final Boolean getSurfaceEnable() {
        return this.surfaceEnable;
    }

    public final JediIntEvent getUpdateBottomMarginEvent() {
        return this.updateBottomMarginEvent;
    }

    public final JediUnitEvent getUpdateVEDisplayEvent() {
        return this.updateVEDisplayEvent;
    }

    public CutVideoPreviewState() {
        this(null, null, null, null, null);
    }

    public CutVideoPreviewState(JediUnitEvent jediUnitEvent, Boolean bool, JediPairEvent<Integer, Integer> jediPairEvent, JediIntEvent jediIntEvent, JediUnitEvent jediUnitEvent2) {
        this.restartProgress = jediUnitEvent;
        this.surfaceEnable = bool;
        this.resetSurfaceSizeEvent = jediPairEvent;
        this.updateBottomMarginEvent = jediIntEvent;
        this.updateVEDisplayEvent = jediUnitEvent2;
    }
}
