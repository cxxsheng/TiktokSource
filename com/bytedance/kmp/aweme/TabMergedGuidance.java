package com.bytedance.kmp.aweme;

import X.C367020EKj;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TabMergedGuidance {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Boolean LIZIZ;

    public static final class Companion {
        public final KSerializer<TabMergedGuidance> serializer() {
            return C367020EKj.LIZ;
        }
    }

    public TabMergedGuidance() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public TabMergedGuidance(int i, Boolean bool, Boolean bool2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367020EKj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
    }
}
