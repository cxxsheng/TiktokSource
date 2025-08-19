package com.bytedance.ttcjpaysdk.code.skm.api.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CodeVerifyData {
    public final CodeScanData codeScanData;
    public final String codeUrl;
    public final String enterFrom;

    public final Object[] LIZ() {
        return new Object[]{this.codeUrl, this.enterFrom, this.codeScanData};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CodeVerifyData) {
            return CheckNpe.checkEqual(((CodeVerifyData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CodeVerifyData:%s,%s,%s", LIZ());
    }

    public final CodeScanData getCodeScanData() {
        return this.codeScanData;
    }

    public final String getCodeUrl() {
        return this.codeUrl;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public CodeVerifyData(String codeUrl, CodeScanData codeScanData) {
        Intrinsics.checkNotNullParameter(codeUrl, "codeUrl");
        Intrinsics.checkNotNullParameter(codeScanData, "codeScanData");
        this.codeUrl = codeUrl;
        this.enterFrom = "scan";
        this.codeScanData = codeScanData;
    }
}
