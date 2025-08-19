package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutVideoEditState implements State {
    public final JediBooleanEvent changeStickPointSlideModeEvent;
    public final Boolean editEnable;
    public final Boolean isEditVideoLength;
    public final JediUnitEvent refreshFrameMapEvent;
    public final JediUnitEvent updatePlayBoundaryEvent;

    public final CutVideoEditState copy(JediUnitEvent jediUnitEvent, Boolean bool, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent2, Boolean bool2) {
        return new CutVideoEditState(jediUnitEvent, bool, jediBooleanEvent, jediUnitEvent2, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoEditState)) {
            return false;
        }
        CutVideoEditState cutVideoEditState = (CutVideoEditState) obj;
        return Intrinsics.areEqual(this.updatePlayBoundaryEvent, cutVideoEditState.updatePlayBoundaryEvent) && Intrinsics.areEqual(this.editEnable, cutVideoEditState.editEnable) && Intrinsics.areEqual(this.changeStickPointSlideModeEvent, cutVideoEditState.changeStickPointSlideModeEvent) && Intrinsics.areEqual(this.refreshFrameMapEvent, cutVideoEditState.refreshFrameMapEvent) && Intrinsics.areEqual(this.isEditVideoLength, cutVideoEditState.isEditVideoLength);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.updatePlayBoundaryEvent;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        Boolean bool = this.editEnable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.changeStickPointSlideModeEvent;
        int iHashCode3 = (iHashCode2 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.refreshFrameMapEvent;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        Boolean bool2 = this.isEditVideoLength;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoEditState(updatePlayBoundaryEvent=");
        sb.append(this.updatePlayBoundaryEvent);
        sb.append(", editEnable=");
        sb.append(this.editEnable);
        sb.append(", changeStickPointSlideModeEvent=");
        sb.append(this.changeStickPointSlideModeEvent);
        sb.append(", refreshFrameMapEvent=");
        sb.append(this.refreshFrameMapEvent);
        sb.append(", isEditVideoLength=");
        sb.append(this.isEditVideoLength);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getChangeStickPointSlideModeEvent() {
        return this.changeStickPointSlideModeEvent;
    }

    public final Boolean getEditEnable() {
        return this.editEnable;
    }

    public final JediUnitEvent getRefreshFrameMapEvent() {
        return this.refreshFrameMapEvent;
    }

    public final JediUnitEvent getUpdatePlayBoundaryEvent() {
        return this.updatePlayBoundaryEvent;
    }

    public final Boolean isEditVideoLength() {
        return this.isEditVideoLength;
    }

    public CutVideoEditState() {
        this(null, null, null, null, null);
    }

    public CutVideoEditState(JediUnitEvent jediUnitEvent, Boolean bool, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent2, Boolean bool2) {
        this.updatePlayBoundaryEvent = jediUnitEvent;
        this.editEnable = bool;
        this.changeStickPointSlideModeEvent = jediBooleanEvent;
        this.refreshFrameMapEvent = jediUnitEvent2;
        this.isEditVideoLength = bool2;
    }
}
