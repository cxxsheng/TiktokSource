package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CutVideoState implements State {
    public final JediUnitEvent nextEvent;
    public final JediUnitEvent quitEvent;

    public final CutVideoState copy(JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        return new CutVideoState(jediUnitEvent, jediUnitEvent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutVideoState)) {
            return false;
        }
        CutVideoState cutVideoState = (CutVideoState) obj;
        return Intrinsics.areEqual(this.quitEvent, cutVideoState.quitEvent) && Intrinsics.areEqual(this.nextEvent, cutVideoState.nextEvent);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.quitEvent;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        JediUnitEvent jediUnitEvent2 = this.nextEvent;
        return iHashCode + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CutVideoState(quitEvent=");
        sb.append(this.quitEvent);
        sb.append(", nextEvent=");
        sb.append(this.nextEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getNextEvent() {
        return this.nextEvent;
    }

    public final JediUnitEvent getQuitEvent() {
        return this.quitEvent;
    }

    public CutVideoState() {
        this(null, null);
    }

    public CutVideoState(JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        this.quitEvent = jediUnitEvent;
        this.nextEvent = jediUnitEvent2;
    }
}
