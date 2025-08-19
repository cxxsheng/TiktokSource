package com.bytedance.kmp.aweme;

import X.C368110EOo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LogPbStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final RawMapStruct LIZJ;
    public final RawMapStruct LIZLLL;

    public static final class Companion {
        public final KSerializer<LogPbStructV2> serializer() {
            return C368110EOo.LIZ;
        }
    }

    public LogPbStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public LogPbStructV2(int i, String str, String str2, RawMapStruct rawMapStruct, RawMapStruct rawMapStruct2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368110EOo.LIZIZ);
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
            this.LIZJ = rawMapStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = rawMapStruct2;
        }
    }
}
