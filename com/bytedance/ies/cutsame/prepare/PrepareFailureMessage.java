package com.bytedance.ies.cutsame.prepare;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PrepareFailureMessage {
    public final String failMessage;
    public final String inputPath;
    public final String outputPath;

    private Object[] getObjects() {
        return new Object[]{this.inputPath, this.outputPath, this.failMessage};
    }

    public final PrepareFailureMessage copy(String inputPath, String outputPath, String failMessage) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
        return new PrepareFailureMessage(inputPath, outputPath, failMessage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrepareFailureMessage) {
            return CheckNpe.checkEqual(((PrepareFailureMessage) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrepareFailureMessage:%s,%s,%s", getObjects());
    }

    public final String getFailMessage() {
        return this.failMessage;
    }

    public final String getInputPath() {
        return this.inputPath;
    }

    public final String getOutputPath() {
        return this.outputPath;
    }

    public PrepareFailureMessage() {
        this("", "", "");
    }

    public PrepareFailureMessage(String inputPath, String outputPath, String failMessage) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
        this.inputPath = inputPath;
        this.outputPath = outputPath;
        this.failMessage = failMessage;
    }
}
