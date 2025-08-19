package com.ss.ugc.clientai.train;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.clientai.common.AIInput;
import com.ss.ugc.clientai.common.AIModel;
import java.io.File;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TrainTaskInfo {
    public int LIZ;
    public final String LIZIZ;
    public List<String> LIZJ;
    public float LIZLLL;
    public int LJ;
    public final AIModel LJFF;
    public final AIInput LJI;
    public final File LJII;
    public final String LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrainTaskInfo) {
            return CheckNpe.checkEqual(((TrainTaskInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final String getGradientName() {
        return null;
    }

    public final String getWeightName() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrainTaskInfo:%s,%s,%s,%s", LIZ());
    }

    public final int getBatch() {
        return this.LIZ;
    }

    public final int getEpoch() {
        return this.LJ;
    }

    public final AIInput getInput() {
        return this.LJI;
    }

    public final float getLearningRate() {
        return this.LIZLLL;
    }

    public final String getLossName() {
        return this.LIZIZ;
    }

    public final AIModel getModel() {
        return this.LJFF;
    }

    public final String getOutLayer() {
        return this.LJIIIIZZ;
    }

    public final File getOutput() {
        return this.LJII;
    }

    public final List<String> getTrainLayers() {
        return this.LIZJ;
    }

    public TrainTaskInfo(AIModel model, AIInput input, File output, String outLayer) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(outLayer, "outLayer");
        this.LJFF = model;
        this.LJI = input;
        this.LJII = output;
        this.LJIIIIZZ = outLayer;
        this.LIZ = 8;
        this.LIZIZ = "bce";
        this.LIZLLL = 0.001f;
        this.LJ = 1;
    }
}
