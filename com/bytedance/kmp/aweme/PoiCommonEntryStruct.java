package com.bytedance.kmp.aweme;

import X.C366760EJj;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiCommonEntryStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public static final class Companion {
        public final KSerializer<PoiCommonEntryStruct> serializer() {
            return C366760EJj.LIZ;
        }
    }

    public PoiCommonEntryStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public PoiCommonEntryStruct(int i, Integer num, Integer num2, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366760EJj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
    }
}
