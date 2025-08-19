package com.bytedance.kmp.aweme;

import X.C958190avu;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class ModuleDiffConf {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;

    public static final class Companion {
        public final KSerializer<ModuleDiffConf> serializer() {
            return C958190avu.LIZ;
        }
    }

    public ModuleDiffConf() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public ModuleDiffConf(int i, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958190avu.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num5;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num6;
        }
    }
}
