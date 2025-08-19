package com.bytedance.android.sdk.bdticketguard;

import X.C813290Voa;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class AttestationResult implements Serializable {
    public final transient String a;

    @SerializedName("attestation_adapter")
    public final String attestationAdapter;
    public transient C813290Voa b;

    @SerializedName("ree_public_key")
    public final String reePublicKey;

    @SerializedName("tee_public_key")
    public final String teePublicKey;

    public final Object[] LIZ() {
        return new Object[]{this.teePublicKey, this.reePublicKey, this.attestationAdapter, this.a, this.b};
    }

    public final AttestationResult copy(String str, String str2, String str3, String str4, C813290Voa c813290Voa) {
        return new AttestationResult(str, str2, str3, str4, c813290Voa);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AttestationResult) {
            return CheckNpe.checkEqual(((AttestationResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AttestationResult:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getAttestationAdapter() {
        return this.attestationAdapter;
    }

    public final String getLogId() {
        return this.a;
    }

    public final C813290Voa getMonitorData() {
        return this.b;
    }

    public final String getReePublicKey() {
        return this.reePublicKey;
    }

    public final String getTeePublicKey() {
        return this.teePublicKey;
    }

    public AttestationResult() {
        this("", "", "", "", null);
    }

    public final void setMonitorData(C813290Voa c813290Voa) {
        this.b = c813290Voa;
    }

    public AttestationResult(String str, String str2, String str3, String str4, C813290Voa c813290Voa) {
        this.teePublicKey = str;
        this.reePublicKey = str2;
        this.attestationAdapter = str3;
        this.a = str4;
        this.b = c813290Voa;
    }
}
