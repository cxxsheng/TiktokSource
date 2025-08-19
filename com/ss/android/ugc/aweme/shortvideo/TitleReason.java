package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TitleReason implements Serializable {

    @SerializedName("check_status")
    public int checkStatus;

    @SerializedName("check_title_msg")
    public String checkTitleMsg;

    @SerializedName("is_pass")
    public boolean isPass;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isPass), this.checkTitleMsg, Integer.valueOf(this.checkStatus)};
    }

    public final TitleReason copy(boolean z, String checkTitleMsg, int i) {
        Intrinsics.checkNotNullParameter(checkTitleMsg, "checkTitleMsg");
        return new TitleReason(z, checkTitleMsg, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TitleReason) {
            return CheckNpe.checkEqual(((TitleReason) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TitleReason:%s,%s,%s", LIZ());
    }

    public final int getCheckStatus() {
        return this.checkStatus;
    }

    public final String getCheckTitleMsg() {
        return this.checkTitleMsg;
    }

    public final boolean isPass() {
        return this.isPass;
    }

    public TitleReason() {
        this(false, "", 1);
    }

    public final void setCheckStatus(int i) {
        this.checkStatus = i;
    }

    public final void setPass(boolean z) {
        this.isPass = z;
    }

    public final void setCheckTitleMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkTitleMsg = str;
    }

    public TitleReason(boolean z, String checkTitleMsg, int i) {
        Intrinsics.checkNotNullParameter(checkTitleMsg, "checkTitleMsg");
        this.isPass = z;
        this.checkTitleMsg = checkTitleMsg;
        this.checkStatus = i;
    }
}
