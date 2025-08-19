package com.bytedance.unisus.uniservice.base_bundle;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class UnisusBaseBundleBizPair {
    public final String type;
    public final String versionStr;

    private Object[] getObjects() {
        return new Object[]{this.type, this.versionStr};
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.versionStr;
    }

    public final UnisusBaseBundleBizPair copy(String str, String str2) {
        return new UnisusBaseBundleBizPair(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnisusBaseBundleBizPair) {
            return CheckNpe.checkEqual(((UnisusBaseBundleBizPair) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UnisusBaseBundleBizPair:%s,%s", getObjects());
    }

    public UnisusBaseBundleBizPair(String str, String str2) {
        this.type = str;
        this.versionStr = str2;
    }
}
