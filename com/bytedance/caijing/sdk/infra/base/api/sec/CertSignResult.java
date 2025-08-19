package com.bytedance.caijing.sdk.infra.base.api.sec;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CertSignResult {
    public final String encData;
    public final String q1Id;

    private Object[] getObjects() {
        return new Object[]{this.encData, this.q1Id};
    }

    public final CertSignResult copy(String encData, String q1Id) {
        Intrinsics.checkNotNullParameter(encData, "encData");
        Intrinsics.checkNotNullParameter(q1Id, "q1Id");
        return new CertSignResult(encData, q1Id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CertSignResult) {
            return CheckNpe.checkEqual(((CertSignResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CertSignResult:%s,%s", getObjects());
    }

    public final String getEncData() {
        return this.encData;
    }

    public final String getQ1Id() {
        return this.q1Id;
    }

    public CertSignResult(String encData, String q1Id) {
        Intrinsics.checkNotNullParameter(encData, "encData");
        Intrinsics.checkNotNullParameter(q1Id, "q1Id");
        this.encData = encData;
        this.q1Id = q1Id;
    }
}
