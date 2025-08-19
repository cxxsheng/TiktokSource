package com.bytedance.kmp.aweme;

import X.C0EPJ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TipsTaskInfo {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;

    public static final class Companion {
        public final KSerializer<TipsTaskInfo> serializer() {
            return C0EPJ.LIZ;
        }
    }

    public TipsTaskInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public TipsTaskInfo(int i, Integer num, Integer num2, Boolean bool, Integer num3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPJ.LIZIZ);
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
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num3;
        }
    }
}
