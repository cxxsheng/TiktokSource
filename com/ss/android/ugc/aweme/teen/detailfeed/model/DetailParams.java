package com.ss.android.ugc.aweme.teen.detailfeed.model;

import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DetailParams implements Serializable {
    public String aid;
    public GrootParams grootParams;
    public MobParams mobParams;
    public int panelType;
    public boolean useOutModel;

    public final Object[] LIZ() {
        return new Object[]{this.aid, Integer.valueOf(this.panelType), Boolean.valueOf(this.useOutModel), this.mobParams, this.grootParams};
    }

    public final DetailParams copy(String aid, int i, boolean z, MobParams mobParams, GrootParams grootParams) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(grootParams, "grootParams");
        return new DetailParams(aid, i, z, mobParams, grootParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DetailParams) {
            return CheckNpe.checkEqual(((DetailParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DetailParams:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getAid() {
        return this.aid;
    }

    public final GrootParams getGrootParams() {
        return this.grootParams;
    }

    public final MobParams getMobParams() {
        return this.mobParams;
    }

    public final int getPanelType() {
        return this.panelType;
    }

    public final boolean getUseOutModel() {
        return this.useOutModel;
    }

    public DetailParams() {
        this("", 1, false, MobParamsKt.getEMPTY_MOB_PARAMS(), new GrootParams("", -1, ""));
    }

    public final void setPanelType(int i) {
        this.panelType = i;
    }

    public final void setUseOutModel(boolean z) {
        this.useOutModel = z;
    }

    public final void setAid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aid = str;
    }

    public final void setGrootParams(GrootParams grootParams) {
        Intrinsics.checkNotNullParameter(grootParams, "<set-?>");
        this.grootParams = grootParams;
    }

    public final void setMobParams(MobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "<set-?>");
        this.mobParams = mobParams;
    }

    public DetailParams(String aid, int i, boolean z, MobParams mobParams, GrootParams grootParams) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(grootParams, "grootParams");
        this.aid = aid;
        this.panelType = i;
        this.useOutModel = z;
        this.mobParams = mobParams;
        this.grootParams = grootParams;
    }
}
