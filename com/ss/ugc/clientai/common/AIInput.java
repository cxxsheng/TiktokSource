package com.ss.ugc.clientai.common;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AIInput {
    public float[] LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final float[] LIZLLL;
    public final int LJ;

    public final int getChannel() {
        return this.LJ;
    }

    public final float[] getData() {
        return this.LIZLLL;
    }

    public final int getLabelChannel() {
        return this.LIZIZ;
    }

    public final float[] getLabels() {
        return this.LIZ;
    }

    public final String getName() {
        return this.LIZJ;
    }

    public int getChannelNumber() {
        return this.LIZLLL.length / this.LJ;
    }

    public AIInput(int i, String name, float[] data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZJ = name;
        this.LIZLLL = data;
        this.LJ = i;
        this.LIZIZ = 1;
    }
}
