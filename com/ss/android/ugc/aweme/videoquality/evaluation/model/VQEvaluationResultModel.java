package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import X.C1785190wRm;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.Objects;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationResultModel implements Serializable {
    public final String failInfoPath;
    public final String finishTagPath;
    public final String successInfoPath;

    public final Object[] LIZ() {
        return new Object[]{this.successInfoPath, this.failInfoPath, this.finishTagPath};
    }

    public final VQEvaluationResultModel copy(String successInfoPath, String failInfoPath, String finishTagPath) {
        Intrinsics.checkNotNullParameter(successInfoPath, "successInfoPath");
        Intrinsics.checkNotNullParameter(failInfoPath, "failInfoPath");
        Intrinsics.checkNotNullParameter(finishTagPath, "finishTagPath");
        return new VQEvaluationResultModel(successInfoPath, failInfoPath, finishTagPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VQEvaluationResultModel) {
            return CheckNpe.checkEqual(((VQEvaluationResultModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VQEvaluationResultModel:%s,%s,%s", LIZ());
    }

    public final String getFailInfoPath() {
        return this.failInfoPath;
    }

    public final String getFinishTagPath() {
        return this.finishTagPath;
    }

    public final String getSuccessInfoPath() {
        return this.successInfoPath;
    }

    public VQEvaluationResultModel() {
        this("", "", "");
    }

    public final void doClear() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.finishTagPath));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.failInfoPath));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.successInfoPath));
    }

    public final void doSuc(String sucInfo) throws IOException {
        Intrinsics.checkNotNullParameter(sucInfo, "sucInfo");
        File fileLIZ = C1785190wRm.LIZ(this.successInfoPath);
        if (fileLIZ != null) {
            FilesKt__FileReadWriteKt.writeText$default(fileLIZ, sucInfo, null, 2, null);
        }
        C1785190wRm.LIZ(this.finishTagPath);
    }

    public VQEvaluationResultModel(String successInfoPath, String failInfoPath, String finishTagPath) {
        Intrinsics.checkNotNullParameter(successInfoPath, "successInfoPath");
        Intrinsics.checkNotNullParameter(failInfoPath, "failInfoPath");
        Intrinsics.checkNotNullParameter(finishTagPath, "finishTagPath");
        this.successInfoPath = successInfoPath;
        this.failInfoPath = failInfoPath;
        this.finishTagPath = finishTagPath;
    }
}
