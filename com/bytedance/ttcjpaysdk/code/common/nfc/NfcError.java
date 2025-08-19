package com.bytedance.ttcjpaysdk.code.common.nfc;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NfcError {
    public static final Companion Companion = new Companion(0);
    public final String errCode;
    public final String errMsg;

    private Object[] getObjects() {
        return new Object[]{this.errCode, this.errMsg};
    }

    public final NfcError copy(String errCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        return new NfcError(errCode, errMsg);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NfcError) {
            return CheckNpe.checkEqual(((NfcError) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NfcError:%s,%s", getObjects());
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public final NfcError success() {
            return new NfcError("000000", "");
        }
    }

    public final String getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final boolean isFail() {
        return !Intrinsics.areEqual(this.errCode, "000000");
    }

    public final boolean disAllowDegrade() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"400015", "400008", "400009", "500004"}).contains(this.errCode);
    }

    public NfcError(String errCode, String errMsg) {
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.errCode = errCode;
        this.errMsg = errMsg;
    }
}
