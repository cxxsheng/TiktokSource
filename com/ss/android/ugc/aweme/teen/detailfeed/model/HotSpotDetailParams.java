package com.ss.android.ugc.aweme.teen.detailfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailParams implements Serializable {
    public MobParams extraMob;
    public TeenHotSpot hotSpot;

    public final HotSpotDetailParams copy(TeenHotSpot teenHotSpot, MobParams extraMob) {
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        return new HotSpotDetailParams(teenHotSpot, extraMob);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSpotDetailParams)) {
            return false;
        }
        HotSpotDetailParams hotSpotDetailParams = (HotSpotDetailParams) obj;
        return Intrinsics.areEqual(this.hotSpot, hotSpotDetailParams.hotSpot) && Intrinsics.areEqual(this.extraMob, hotSpotDetailParams.extraMob);
    }

    public int hashCode() {
        TeenHotSpot teenHotSpot = this.hotSpot;
        return ((teenHotSpot == null ? 0 : teenHotSpot.hashCode()) * 31) + this.extraMob.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotDetailParams(hotSpot=");
        sb.append(this.hotSpot);
        sb.append(", extraMob=");
        sb.append(this.extraMob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MobParams getExtraMob() {
        return this.extraMob;
    }

    public final TeenHotSpot getHotSpot() {
        return this.hotSpot;
    }

    public HotSpotDetailParams() {
        this(null, MobParamsKt.getEMPTY_MOB_PARAMS());
    }

    public final void setHotSpot(TeenHotSpot teenHotSpot) {
        this.hotSpot = teenHotSpot;
    }

    public final void setExtraMob(MobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "<set-?>");
        this.extraMob = mobParams;
    }

    public HotSpotDetailParams(TeenHotSpot teenHotSpot, MobParams extraMob) {
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        this.hotSpot = teenHotSpot;
        this.extraMob = extraMob;
    }
}
