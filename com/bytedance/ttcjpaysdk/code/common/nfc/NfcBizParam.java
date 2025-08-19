package com.bytedance.ttcjpaysdk.code.common.nfc;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NfcBizParam {
    public final String bizId;
    public final INfcContext nfcContext;

    private Object[] getObjects() {
        return new Object[]{this.nfcContext, this.bizId};
    }

    public final NfcBizParam copy(INfcContext nfcContext, String bizId) {
        Intrinsics.checkNotNullParameter(nfcContext, "nfcContext");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        return new NfcBizParam(nfcContext, bizId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NfcBizParam) {
            return CheckNpe.checkEqual(((NfcBizParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NfcBizParam:%s,%s", getObjects());
    }

    public final String getBizId() {
        return this.bizId;
    }

    public final INfcContext getNfcContext() {
        return this.nfcContext;
    }

    public NfcBizParam(INfcContext nfcContext, String bizId) {
        Intrinsics.checkNotNullParameter(nfcContext, "nfcContext");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.nfcContext = nfcContext;
        this.bizId = bizId;
    }
}
