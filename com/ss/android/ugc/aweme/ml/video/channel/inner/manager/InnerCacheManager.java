package com.ss.android.ugc.aweme.ml.video.channel.inner.manager;

import X.C1AAB;
import X.C1B0M;
import X.C2181581AJl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes42.dex */
public final class InnerCacheManager {
    public static List<? extends Aweme> LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(445));
    public static boolean LIZJ;

    public static boolean LIZIZ(CacheType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C2181581AJl c2181581AJl = (C2181581AJl) ((Map) LIZIZ.getValue()).get(type);
        boolean z = false;
        if (c2181581AJl != null) {
            synchronized (c2181581AJl) {
                if (((LinkedList) c2181581AJl.LIZ.LIZIZ).size() > 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    public static Object LIZLLL(Aweme aweme, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new InnerCacheManager$preloadCache$2(aweme, null), continuation);
        if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCoroutineScope;
        }
        return Unit.INSTANCE;
    }

    public static void LIZJ(CacheType type, Aweme aweme) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2181581AJl c2181581AJl = (C2181581AJl) ((Map) LIZIZ.getValue()).get(type);
        if (c2181581AJl != null) {
            synchronized (c2181581AJl) {
                ((LinkedList) c2181581AJl.LIZ.LIZIZ).remove(aweme);
            }
        }
    }

    public static void LIZ(CacheType type, List list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "list");
        if (!MLChannelNewArchExp.LIZ()) {
            MLVideoChannelCacheManager.LIZ.getClass();
            MLVideoChannelCacheManager.LIZ(list);
        }
        C2181581AJl c2181581AJl = (C2181581AJl) ((Map) LIZIZ.getValue()).get(type);
        if (c2181581AJl != null) {
            synchronized (c2181581AJl) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c2181581AJl.LIZ.LIZ((Aweme) it.next());
                }
            }
        }
    }

    public static List LJ(CacheType type, Aweme aweme) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1AAB.LIZ[type.ordinal()];
        boolean zLJFF = true;
        if (i != 1) {
            if (i == 2) {
                zLJFF = PreloadSetting.LIZ().LJFF();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!PreloadSetting.LIZ().LJ() && !PreloadSetting.LIZ().LJII()) {
            zLJFF = false;
        }
        if (zLJFF) {
            C2181581AJl c2181581AJl = (C2181581AJl) ((Map) LIZIZ.getValue()).get(type);
            if (c2181581AJl != null) {
                synchronized (c2181581AJl) {
                    arrayList = new ArrayList();
                    if (aweme != null) {
                        arrayList.add(aweme);
                    }
                    C1B0M<Aweme> c1b0m = c2181581AJl.LIZ;
                    arrayList.addAll(CollectionsKt___CollectionsKt.take(c1b0m.LIZIZ, PreloadSetting.LIZ().LIZLLL()));
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (aweme != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(aweme);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
