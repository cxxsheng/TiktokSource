package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model;

import X.C1F8P;
import X.C389500F8v;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubScribeManagerPageEnterParam {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public static final class Companion {
        public final KSerializer<SubScribeManagerPageEnterParam> serializer() {
            return C389500F8v.LIZ;
        }
    }

    public SubScribeManagerPageEnterParam(String str, long j) {
        this.LIZIZ = C1F8P.LIZ().LIZIZ();
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }

    public SubScribeManagerPageEnterParam(int i, String str, long j, int i2, int i3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C389500F8v.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.LIZIZ = C1F8P.LIZ().LIZIZ();
        } else {
            this.LIZIZ = j;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i3;
        }
    }
}
