package com.ss.android.excitingvideo.feed;

import X.C0LU0;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.excitingvideo.feed.FeedAdNGModelFactory$createModelList$2", f = "FeedAdNGModelFactory.kt", i = {0}, l = {82}, m = "invokeSuspend", n = {"cacheModelList"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class FeedAdNGModelFactory$createModelList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C0LU0>>, Object> {
    public final /* synthetic */ List<BaseAd> $adList;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdNGModelFactory$createModelList$2(List<BaseAd> list, Continuation<? super FeedAdNGModelFactory$createModelList$2> continuation) {
        super(2, continuation);
        this.$adList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedAdNGModelFactory$createModelList$2(this.$adList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C0LU0>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C0LU0>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C0LU0>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Collection collection;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Collection collection2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                collection = collection2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<BaseAd> list = this.$adList;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof VideoAd) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C0LU0((VideoAd) it.next()));
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedAdNGModelFactory$createModelList$2$1$1((C0LU0) it2.next(), null), 2, null));
            }
            this.L$0 = arrayList2;
            this.label = 1;
            collection = arrayList2;
            if (AwaitKt.joinAll(arrayList3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : collection) {
            if (((C0LU0) obj3).LIZIZ != null) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }
}
