package com.ss.android.ugc.aweme.shortvideo.ui;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectTrackEvent implements Serializable {
    public final Map<String, String> eventMap;
    public final int type;

    public final EffectTrackEvent copy(Map<String, String> eventMap, int i) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        return new EffectTrackEvent(eventMap, i);
    }

    public final Map<String, String> getEventMap() {
        return this.eventMap;
    }

    public final int getType() {
        return this.type;
    }

    public String toString() {
        return this.eventMap.toString();
    }

    public int hashCode() {
        return (this.eventMap.hashCode() * 31) + this.type;
    }

    public final boolean needReportInEdit() {
        if ((this.type & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean needReportInPublish() {
        if ((this.type & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof EffectTrackEvent) {
            EffectTrackEvent effectTrackEvent = (EffectTrackEvent) obj;
            if (Intrinsics.areEqual(effectTrackEvent.eventMap, this.eventMap) && effectTrackEvent.type == this.type) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public EffectTrackEvent(Map<String, String> eventMap, int i) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        this.eventMap = eventMap;
        this.type = i;
    }
}
