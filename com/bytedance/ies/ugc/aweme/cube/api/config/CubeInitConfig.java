package com.bytedance.ies.ugc.aweme.cube.api.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CubeInitConfig {
    public String enterFrom;
    public String identifierId;

    private Object[] getObjects() {
        return new Object[]{this.enterFrom, this.identifierId};
    }

    public final CubeInitConfig copy(String str, String str2) {
        return new CubeInitConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CubeInitConfig) {
            return CheckNpe.checkEqual(((CubeInitConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CubeInitConfig:%s,%s", getObjects());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getIdentifierId() {
        return this.identifierId;
    }

    public CubeInitConfig() {
        this(null, null);
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setIdentifierId(String str) {
        this.identifierId = str;
    }

    public final List<String> different(CubeInitConfig cubeInitConfig) {
        ArrayList arrayList = new ArrayList();
        if (cubeInitConfig == null) {
            arrayList.add("CubeInitConfig");
            return arrayList;
        }
        if (!Intrinsics.areEqual(this.enterFrom, cubeInitConfig.enterFrom)) {
            arrayList.add("CubeInitConfig.enterFrom");
        }
        if (!Intrinsics.areEqual(this.identifierId, cubeInitConfig.identifierId)) {
            arrayList.add("CubeInitConfig.identifierId");
        }
        return arrayList;
    }

    public CubeInitConfig(String str, String str2) {
        this.enterFrom = str;
        this.identifierId = str2;
    }
}
