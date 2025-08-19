package com.bytedance.kmp.aweme;

import X.C366440EId;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommentAttitudeStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final String LIZIZ;
    public final RawMapStruct LIZJ;
    public final RawMapStruct LIZLLL;

    public static final class Companion {
        public final KSerializer<CommentAttitudeStruct> serializer() {
            return C366440EId.LIZ;
        }
    }

    public CommentAttitudeStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public CommentAttitudeStruct(int i, Boolean bool, String str, RawMapStruct rawMapStruct, RawMapStruct rawMapStruct2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366440EId.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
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
