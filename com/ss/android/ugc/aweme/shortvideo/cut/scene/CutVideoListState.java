package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutVideoListState implements State {
    public final JediBooleanEvent animateRecyclerViewEvent;
    public final Boolean cancelEnable;
    public final JediUnitEvent deleteSegEvent;
    public final JediBooleanEvent dismissSegAnimateEvent;
    public final JediBooleanEvent dismissSingleAnimateEvent;
    public final Boolean saveEnable;
    public final JediBooleanEvent showSegAnimateEvent;
    public final JediBooleanEvent showSingleAnimateEvent;
    public final Boolean singleVideoEditVisible;
    public final JediBooleanEvent updateSpeedCheckEvent;

    public final CutVideoListState copy(JediUnitEvent jediUnitEvent, JediBooleanEvent jediBooleanEvent, Boolean bool, Boolean bool2, JediBooleanEvent jediBooleanEvent2, JediBooleanEvent jediBooleanEvent3, JediBooleanEvent jediBooleanEvent4, JediBooleanEvent jediBooleanEvent5, Boolean bool3, JediBooleanEvent jediBooleanEvent6) {
        return new CutVideoListState(jediUnitEvent, jediBooleanEvent, bool, bool2, jediBooleanEvent2, jediBooleanEvent3, jediBooleanEvent4, jediBooleanEvent5, bool3, jediBooleanEvent6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoListState)) {
            return false;
        }
        CutVideoListState cutVideoListState = (CutVideoListState) obj;
        return Intrinsics.areEqual(this.deleteSegEvent, cutVideoListState.deleteSegEvent) && Intrinsics.areEqual(this.updateSpeedCheckEvent, cutVideoListState.updateSpeedCheckEvent) && Intrinsics.areEqual(this.saveEnable, cutVideoListState.saveEnable) && Intrinsics.areEqual(this.cancelEnable, cutVideoListState.cancelEnable) && Intrinsics.areEqual(this.showSegAnimateEvent, cutVideoListState.showSegAnimateEvent) && Intrinsics.areEqual(this.dismissSegAnimateEvent, cutVideoListState.dismissSegAnimateEvent) && Intrinsics.areEqual(this.showSingleAnimateEvent, cutVideoListState.showSingleAnimateEvent) && Intrinsics.areEqual(this.dismissSingleAnimateEvent, cutVideoListState.dismissSingleAnimateEvent) && Intrinsics.areEqual(this.singleVideoEditVisible, cutVideoListState.singleVideoEditVisible) && Intrinsics.areEqual(this.animateRecyclerViewEvent, cutVideoListState.animateRecyclerViewEvent);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.deleteSegEvent;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        JediBooleanEvent jediBooleanEvent = this.updateSpeedCheckEvent;
        int iHashCode2 = (iHashCode + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        Boolean bool = this.saveEnable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.cancelEnable;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent2 = this.showSegAnimateEvent;
        int iHashCode5 = (iHashCode4 + (jediBooleanEvent2 == null ? 0 : jediBooleanEvent2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent3 = this.dismissSegAnimateEvent;
        int iHashCode6 = (iHashCode5 + (jediBooleanEvent3 == null ? 0 : jediBooleanEvent3.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent4 = this.showSingleAnimateEvent;
        int iHashCode7 = (iHashCode6 + (jediBooleanEvent4 == null ? 0 : jediBooleanEvent4.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent5 = this.dismissSingleAnimateEvent;
        int iHashCode8 = (iHashCode7 + (jediBooleanEvent5 == null ? 0 : jediBooleanEvent5.hashCode())) * 31;
        Boolean bool3 = this.singleVideoEditVisible;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent6 = this.animateRecyclerViewEvent;
        return iHashCode9 + (jediBooleanEvent6 != null ? jediBooleanEvent6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoListState(deleteSegEvent=");
        sb.append(this.deleteSegEvent);
        sb.append(", updateSpeedCheckEvent=");
        sb.append(this.updateSpeedCheckEvent);
        sb.append(", saveEnable=");
        sb.append(this.saveEnable);
        sb.append(", cancelEnable=");
        sb.append(this.cancelEnable);
        sb.append(", showSegAnimateEvent=");
        sb.append(this.showSegAnimateEvent);
        sb.append(", dismissSegAnimateEvent=");
        sb.append(this.dismissSegAnimateEvent);
        sb.append(", showSingleAnimateEvent=");
        sb.append(this.showSingleAnimateEvent);
        sb.append(", dismissSingleAnimateEvent=");
        sb.append(this.dismissSingleAnimateEvent);
        sb.append(", singleVideoEditVisible=");
        sb.append(this.singleVideoEditVisible);
        sb.append(", animateRecyclerViewEvent=");
        sb.append(this.animateRecyclerViewEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getAnimateRecyclerViewEvent() {
        return this.animateRecyclerViewEvent;
    }

    public final Boolean getCancelEnable() {
        return this.cancelEnable;
    }

    public final JediUnitEvent getDeleteSegEvent() {
        return this.deleteSegEvent;
    }

    public final JediBooleanEvent getDismissSegAnimateEvent() {
        return this.dismissSegAnimateEvent;
    }

    public final JediBooleanEvent getDismissSingleAnimateEvent() {
        return this.dismissSingleAnimateEvent;
    }

    public final Boolean getSaveEnable() {
        return this.saveEnable;
    }

    public final JediBooleanEvent getShowSegAnimateEvent() {
        return this.showSegAnimateEvent;
    }

    public final JediBooleanEvent getShowSingleAnimateEvent() {
        return this.showSingleAnimateEvent;
    }

    public final Boolean getSingleVideoEditVisible() {
        return this.singleVideoEditVisible;
    }

    public final JediBooleanEvent getUpdateSpeedCheckEvent() {
        return this.updateSpeedCheckEvent;
    }

    public CutVideoListState() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public CutVideoListState(JediUnitEvent jediUnitEvent, JediBooleanEvent jediBooleanEvent, Boolean bool, Boolean bool2, JediBooleanEvent jediBooleanEvent2, JediBooleanEvent jediBooleanEvent3, JediBooleanEvent jediBooleanEvent4, JediBooleanEvent jediBooleanEvent5, Boolean bool3, JediBooleanEvent jediBooleanEvent6) {
        this.deleteSegEvent = jediUnitEvent;
        this.updateSpeedCheckEvent = jediBooleanEvent;
        this.saveEnable = bool;
        this.cancelEnable = bool2;
        this.showSegAnimateEvent = jediBooleanEvent2;
        this.dismissSegAnimateEvent = jediBooleanEvent3;
        this.showSingleAnimateEvent = jediBooleanEvent4;
        this.dismissSingleAnimateEvent = jediBooleanEvent5;
        this.singleVideoEditVisible = bool3;
        this.animateRecyclerViewEvent = jediBooleanEvent6;
    }
}
