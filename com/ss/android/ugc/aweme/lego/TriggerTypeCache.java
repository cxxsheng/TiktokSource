package com.ss.android.ugc.aweme.lego;

import com.ss.android.ugc.nimbleworker.experiment.NimbleWorkerExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TriggerTypeCache {
    public static final Companion Companion = new Companion();
    public static final Lazy<TriggerType[]> cache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(982));

    public static final TriggerType[] getCache() {
        return Companion.getCache();
    }

    @JvmStatic
    public static final TriggerType[] values() {
        return Companion.values();
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getCache$annotations() {
        }

        public final TriggerType[] getCache() {
            return TriggerTypeCache.cache$delegate.getValue();
        }

        @JvmStatic
        public final TriggerType[] values() {
            if (NimbleWorkerExperiment.enableEnumCache) {
                return getCache();
            }
            return TriggerType.values();
        }
    }
}
