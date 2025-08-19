package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C13S7;
import X.C13S9;
import X.C2341908zm;
import X.C2342408zr;
import X.C2342508zs;
import X.C2342708zu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager$startCache$1", f = "LandscapeFeedCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$startCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $from;
    public final /* synthetic */ List<LandscapeFeedItem> $list;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCacheManager$startCache$1(List<LandscapeFeedItem> list, String str, Continuation<? super LandscapeFeedCacheManager$startCache$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.$from = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeFeedCacheManager$startCache$1(this.$list, this.$from, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Aweme aweme;
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<LandscapeFeedItem> listAsReversed = this.$list;
            if (((Boolean) LandscapeCacheHelper.LJFF.getValue()).booleanValue()) {
                listAsReversed = CollectionsKt__ReversedViewsKt.asReversed(listAsReversed);
            }
            List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(listAsReversed), AFLambdaS356S0000000_4.get$arr$(403)), ((Number) LandscapeCacheHelper.LIZLLL.getValue()).intValue()));
            if (list.isEmpty()) {
                C2341908zm.LIZIZ(new C2342508zs(new Exception("list size not enough")), this.$from);
                LandscapeFeedCache.LIZ();
            } else {
                Keva keva = LandscapeFeedCache.LIZ;
                String from = this.$from;
                Intrinsics.checkNotNullParameter(from, "from");
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Keva keva2 = LandscapeFeedCache.LIZ;
                    keva2.storeString("cache_list", GsonUtil.getGson().toJson(list));
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Aweme aweme2 = ((LandscapeFeedItem) it.next()).getAweme();
                        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                            aid = "";
                        }
                        arrayList.add(aid);
                    }
                    keva2.storeStringArray("cache_keys", (String[]) arrayList.toArray(new String[0]));
                    Keva keva3 = LandscapeFeedCache.LIZ;
                    keva3.storeInt("cache_count", list.size());
                    keva3.storeLong("cache_time_stamp", jCurrentTimeMillis);
                    C2341908zm.LIZIZ(new C2342708zu(list.size(), System.currentTimeMillis() - jCurrentTimeMillis, false), from);
                    CopyOnWriteArrayList<LandscapeFeedItem> copyOnWriteArrayList = LandscapeFeedCache.LIZJ;
                    copyOnWriteArrayList.clear();
                    copyOnWriteArrayList.addAll(list);
                    LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    C2342408zr c2342408zr = (C2342408zr) LandscapeCacheHelper.LJIIIIZZ.getValue();
                    if (c2342408zr.LIZ()) {
                        if (landscapeFeedItem == null) {
                            aweme = null;
                        } else {
                            aweme = landscapeFeedItem.getAweme();
                        }
                        C13S7.LJIIL(aweme, c2342408zr.LIZJ(), C13S9.LIZIZ, null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.ca.lan13", "trsatdis3", "java/lang/Throwable", ProfileManager.VERSION);
                    LandscapeFeedCache.LIZ();
                    C2341908zm.LIZIZ(new C2342508zs(th), from);
                    EnsureManager.ensureNotReachHere(th, "LandscapeFeedCache saveToDisk error");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
