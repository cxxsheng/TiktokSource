package com.bytedance.kmp.aweme;

import X.C0EQ8;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CollectDiversionReport {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;

    public static final class Companion {
        public final KSerializer<CollectDiversionReport> serializer() {
            return C0EQ8.LIZ;
        }
    }

    public CollectDiversionReport() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public CollectDiversionReport(int i, Boolean bool, Integer num, Integer num2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQ8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
    }
}
