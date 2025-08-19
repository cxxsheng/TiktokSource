package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C0ERB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class BizConfig {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;

    public BizConfig() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BizConfig) {
            return CheckNpe.checkEqual(((BizConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BizConfig:%s,%s", LIZ());
    }

    public static final class Companion {
        public final KSerializer<BizConfig> serializer() {
            return C0ERB.LIZ;
        }
    }

    public BizConfig(int i) {
        this.LIZ = "default";
        this.LIZIZ = "default";
    }

    public BizConfig(int i, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ERB.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = "default";
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "default";
        } else {
            this.LIZIZ = str2;
        }
    }
}
