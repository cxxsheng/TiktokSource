package com.bytedance.kmp.aweme;

import X.C365520EEp;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FansStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;

    public static final class Companion {
        public final KSerializer<FansStructV2> serializer() {
            return C365520EEp.LIZ;
        }
    }

    public FansStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public FansStructV2(int i, Boolean bool, Boolean bool2, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365520EEp.LIZIZ);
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
            this.LIZLLL = bool2;
        }
    }
}
