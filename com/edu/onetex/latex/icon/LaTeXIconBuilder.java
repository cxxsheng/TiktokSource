package com.edu.onetex.latex.icon;

import com.edu.onetex.latex.LaTeXParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LaTeXIconBuilder {
    public static final Companion Companion = new Companion();
    public final LaTeXParam latexParam;
    public long nIconBuilder;

    public static final class Companion {
        public final native long nBuild(long j);

        public final native long nParse(LaTeXParam laTeXParam);
    }

    public final LaTeXIcon build() {
        Companion companion = Companion;
        long jNParse = companion.nParse(this.latexParam);
        this.nIconBuilder = jNParse;
        long jNBuild = companion.nBuild(jNParse);
        if (jNBuild == 0) {
            return null;
        }
        return new LaTeXIcon(jNBuild, this.latexParam);
    }

    public LaTeXIconBuilder(LaTeXParam latexParam) {
        Intrinsics.checkNotNullParameter(latexParam, "latexParam");
        this.latexParam = latexParam;
    }
}
