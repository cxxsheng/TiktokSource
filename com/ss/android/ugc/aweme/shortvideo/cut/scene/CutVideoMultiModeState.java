package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CutVideoMultiModeState implements State {
    public final JediBooleanEvent dismissAnimateEvent;
    public final JediBooleanEvent showAnimateEvent;
    public final Integer value;

    public final CutVideoMultiModeState copy(Integer num, JediBooleanEvent jediBooleanEvent, JediBooleanEvent jediBooleanEvent2) {
        return new CutVideoMultiModeState(num, jediBooleanEvent, jediBooleanEvent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoMultiModeState)) {
            return false;
        }
        CutVideoMultiModeState cutVideoMultiModeState = (CutVideoMultiModeState) obj;
        return Intrinsics.areEqual(this.value, cutVideoMultiModeState.value) && Intrinsics.areEqual(this.showAnimateEvent, cutVideoMultiModeState.showAnimateEvent) && Intrinsics.areEqual(this.dismissAnimateEvent, cutVideoMultiModeState.dismissAnimateEvent);
    }

    public int hashCode() {
        Integer num = this.value;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        JediBooleanEvent jediBooleanEvent = this.showAnimateEvent;
        int iHashCode2 = (iHashCode + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent2 = this.dismissAnimateEvent;
        return iHashCode2 + (jediBooleanEvent2 != null ? jediBooleanEvent2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoMultiModeState(value=");
        sb.append(this.value);
        sb.append(", showAnimateEvent=");
        sb.append(this.showAnimateEvent);
        sb.append(", dismissAnimateEvent=");
        sb.append(this.dismissAnimateEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getDismissAnimateEvent() {
        return this.dismissAnimateEvent;
    }

    public final JediBooleanEvent getShowAnimateEvent() {
        return this.showAnimateEvent;
    }

    public final Integer getValue() {
        return this.value;
    }

    public CutVideoMultiModeState() {
        this(null, null, null);
    }

    public CutVideoMultiModeState(Integer num, JediBooleanEvent jediBooleanEvent, JediBooleanEvent jediBooleanEvent2) {
        this.value = num;
        this.showAnimateEvent = jediBooleanEvent;
        this.dismissAnimateEvent = jediBooleanEvent2;
    }
}
