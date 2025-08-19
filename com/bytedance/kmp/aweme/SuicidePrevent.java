package com.bytedance.kmp.aweme;

import X.C0ERJ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SuicidePrevent {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final RawMapStruct LIZLLL;
    public final RawMapStruct LJ;
    public final RawMapStruct LJFF;

    public static final class Companion {
        public final KSerializer<SuicidePrevent> serializer() {
            return C0ERJ.LIZ;
        }
    }

    public SuicidePrevent() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public SuicidePrevent(int i, String str, String str2, String str3, RawMapStruct rawMapStruct, RawMapStruct rawMapStruct2, RawMapStruct rawMapStruct3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERJ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = rawMapStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = rawMapStruct2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = rawMapStruct3;
        }
    }
}
