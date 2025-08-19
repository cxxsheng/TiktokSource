package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab;

import X.C0EQT;
import Y.AObjectS17S0000000_8;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* loaded from: classes54.dex */
public final class CommonSubscribeDemotionConfig {
    public static final Config LIZ = new Config(0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(34));

    @Serializable
    public static final class Config {
        public static final Companion Companion = new Companion();
        public int LIZ;
        public int LIZIZ;

        public Config() {
            this(0);
        }

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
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
            return CheckNpe.toStringFormat("CommonSubscribeDemotionConfig$Config:%s,%s", LIZ());
        }

        public static final class Companion {
            public final KSerializer<Config> serializer() {
                return C0EQT.LIZ;
            }
        }

        public Config(int i) {
            this.LIZ = 300;
            this.LIZIZ = -1;
        }

        public Config(int i, int i2, int i3) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQT.LIZIZ);
            }
            this.LIZ = (i & 1) == 0 ? 300 : i2;
            if ((i & 2) == 0) {
                this.LIZIZ = -1;
            } else {
                this.LIZIZ = i3;
            }
        }
    }
}
