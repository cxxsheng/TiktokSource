package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C08D0;
import X.C090C;
import X.C097Y;
import X.C20201113uI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1", f = "LandscapeFeedCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C08D0>>, Object> {
    public final /* synthetic */ List<String> $keys;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1(List<String> list, Continuation<? super LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1> continuation) {
        super(2, continuation);
        this.$keys = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeFeedCacheManager$tryAsyncLoadCache$2$result$1(this.$keys, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C08D0>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C08D0>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C08D0>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? list;
        boolean z;
        List listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LandscapeFeedCacheManager landscapeFeedCacheManager = LandscapeFeedCacheManager.LIZ;
            List<String> list2 = this.$keys;
            landscapeFeedCacheManager.getClass();
            System.currentTimeMillis();
            if (list2.isEmpty()) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                try {
                    List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list2);
                    if (listFilterNotNull.isEmpty()) {
                        list = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                        Iterator it = listFilterNotNull.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C20201113uI((String) it.next(), 0, 0, 0, null, null));
                        }
                        safetyControlManager.getClass();
                        Iterable iterableLIZIZ = SafetyControlManager.LJ("landscape_mode", arrayList).LIZIZ();
                        if (iterableLIZIZ == null) {
                            iterableLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                        }
                        list = new ArrayList();
                        for (Object obj2 : iterableLIZIZ) {
                            C08D0 c08d0 = (C08D0) obj2;
                            boolean z2 = true;
                            if (c08d0.LIZJ().length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z || !c08d0.LIZIZ()) {
                                z2 = false;
                            }
                            if (z2) {
                                list.add(obj2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.ut.lan39", "chvisaf2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullParameter(list, "list");
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
                C097Y.LIZ(C090C.b, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, CoroutineStart.DEFAULT, new LandscapeCacheMonitorKt$mobVideoSafetyCheckResultAsync$$inlined$async$default$1(null, list));
                listEmptyList = list;
            }
            CopyOnWriteArrayList<C08D0> copyOnWriteArrayList = LandscapeFeedCacheManager.LJFF;
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(listEmptyList);
            return listEmptyList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
