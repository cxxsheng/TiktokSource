package com.bytedance.kmp.shopping.live.common;

import X.C0FGT;
import X.C958400awF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* loaded from: classes54.dex */
public final class ScatterManager {
    public final CoroutineScope LIZ;
    public final List<C0FGT> LIZIZ;
    public final HashMap<String, C0FGT> LIZJ;
    public final Mutex LIZLLL;

    @Serializable
    /* loaded from: classes17.dex */
    public static final class ScatterTimeConfig {
        public static final Companion Companion = new Companion();
        public final int LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;

        public static final class Companion {
            public final KSerializer<ScatterTimeConfig> serializer() {
                return C958400awF.LIZ;
            }
        }

        static {
            new ScatterTimeConfig();
        }

        public ScatterTimeConfig() {
            this.LIZIZ = 10;
            this.LIZLLL = 3;
        }

        public ScatterTimeConfig(int i, int i2, int i3, int i4, int i5) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C958400awF.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = 0;
            } else {
                this.LIZ = i2;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = 10;
            } else {
                this.LIZIZ = i3;
            }
            if ((i & 4) == 0) {
                this.LIZJ = 0;
            } else {
                this.LIZJ = i4;
            }
            if ((i & 8) == 0) {
                this.LIZLLL = 3;
            } else {
                this.LIZLLL = i5;
            }
        }
    }

    public ScatterManager(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = MutexKt.Mutex$default(false, 1, null);
    }

    public final void LIZ(String scene, long j, long j2, Function1 action) {
        long jNextDouble;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        if (j2 != 0 && j2 >= j && j2 >= 0 && j >= 0) {
            jNextDouble = (long) (j + ((j2 - j) * Random.Default.nextDouble()));
        } else {
            jNextDouble = 0;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new ScatterManager$postInner$1(this, scene, true, jNextDouble, action, null), 3, null);
    }
}
