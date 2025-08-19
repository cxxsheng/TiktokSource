package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab;

import X.C367890ENs;
import Y.AObjectS17S0000000_8;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* loaded from: classes54.dex */
public final class CommonSubscribeOptimizeConfig {
    public static final Config LIZ = new Config(0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS17S0000000_8(37));

    @Serializable
    public static final class Config {
        public static final Companion Companion = new Companion();
        public boolean LIZ;
        public int LIZIZ;

        public Config() {
            this(0);
        }

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("CommonSubscribeOptimizeConfig$Config:%s,%s", LIZ());
        }

        public static final class Companion {
            public final KSerializer<Config> serializer() {
                return C367890ENs.LIZ;
            }
        }

        public Config(int i) {
            this.LIZ = false;
            this.LIZIZ = 0;
        }

        public Config(int i, boolean z, int i2) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C367890ENs.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = false;
            } else {
                this.LIZ = z;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = 0;
            } else {
                this.LIZIZ = i2;
            }
        }
    }
}
