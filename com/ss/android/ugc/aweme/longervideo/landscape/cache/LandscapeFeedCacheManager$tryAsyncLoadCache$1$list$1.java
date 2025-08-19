package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C2341908zm;
import X.C2342508zs;
import X.C2342708zu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1", f = "LandscapeFeedCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LandscapeFeedItem>>, Object> {
    public int label;

    public LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1(Continuation<? super LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeFeedCacheManager$tryAsyncLoadCache$1$list$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LandscapeFeedItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<LandscapeFeedItem>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LandscapeFeedItem>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva keva = LandscapeFeedCache.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                boolean z = false;
                if (LandscapeFeedCache.LIZIZ) {
                    LandscapeFeedCache.LIZIZ = false;
                    listEmptyList = LandscapeFeedCache.LIZJ(jCurrentTimeMillis);
                } else {
                    listEmptyList = CollectionsKt___CollectionsKt.toList(LandscapeFeedCache.LIZJ);
                    if (!listEmptyList.isEmpty()) {
                        String[] stringArray = LandscapeFeedCache.LIZ.getStringArray("cache_keys", new String[0]);
                        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                        List list = ArraysKt___ArraysKt.toList(stringArray);
                        if (listEmptyList.size() == list.size()) {
                            Iterator it = listEmptyList.iterator();
                            int i = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    if (!Intrinsics.areEqual(((LandscapeFeedItem) next).getId(), list.get(i))) {
                                        break;
                                    }
                                    i = i2;
                                } else {
                                    z = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (z) {
                        C2341908zm.LIZ(new C2342708zu(listEmptyList.size(), System.currentTimeMillis() - jCurrentTimeMillis, true));
                    } else {
                        listEmptyList = LandscapeFeedCache.LIZJ(jCurrentTimeMillis);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.ca.lan13", "lofelica", "java/lang/Throwable", ProfileManager.VERSION);
                C2341908zm.LIZ(new C2342508zs(th));
                EnsureManager.ensureNotReachHere(th, "LandscapeFeedCache loadFromDisk error");
                LandscapeFeedCache.LIZJ.clear();
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                ((LandscapeFeedItem) it2.next()).setFromCache(true);
            }
            return listEmptyList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
