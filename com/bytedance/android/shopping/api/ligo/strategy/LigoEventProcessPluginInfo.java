package com.bytedance.android.shopping.api.ligo.strategy;

import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.plugin.ILigoEventProcessPlugin;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LigoEventProcessPluginInfo {
    public final ILigoEventProcessPlugin LIZ;
    public final EventProcessRuleDsl LIZIZ;
    public volatile boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LigoEventProcessPluginInfo)) {
            return false;
        }
        LigoEventProcessPluginInfo ligoEventProcessPluginInfo = (LigoEventProcessPluginInfo) obj;
        return Intrinsics.areEqual(this.LIZ, ligoEventProcessPluginInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, ligoEventProcessPluginInfo.LIZIZ) && this.LIZJ == ligoEventProcessPluginInfo.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        EventProcessRuleDsl eventProcessRuleDsl = this.LIZIZ;
        return ((iHashCode + (eventProcessRuleDsl == null ? 0 : eventProcessRuleDsl.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LigoEventProcessPluginInfo(listener=");
        sb.append(this.LIZ);
        sb.append(", originRule=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.LIZJ;
    }

    public final ILigoEventProcessPlugin getListener() {
        return this.LIZ;
    }

    public final void setEnable(boolean z) {
        this.LIZJ = z;
    }

    public LigoEventProcessPluginInfo(ILigoEventProcessPlugin listener, EventProcessRuleDsl eventProcessRuleDsl, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        eventProcessRuleDsl = (i & 2) != 0 ? null : eventProcessRuleDsl;
        z = (i & 4) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = eventProcessRuleDsl;
        this.LIZJ = z;
    }
}
