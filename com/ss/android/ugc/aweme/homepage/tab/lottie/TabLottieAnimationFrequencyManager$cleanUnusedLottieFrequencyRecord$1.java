package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C8396039r;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieAnimationFrequencyManager$cleanUnusedLottieFrequencyRecord$1", f = "TabLottieCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TabLottieAnimationFrequencyManager$cleanUnusedLottieFrequencyRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, List<String>> $lottieRes;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TabLottieAnimationFrequencyManager$cleanUnusedLottieFrequencyRecord$1(Map<String, ? extends List<String>> map, Continuation<? super TabLottieAnimationFrequencyManager$cleanUnusedLottieFrequencyRecord$1> continuation) {
        super(2, continuation);
        this.$lottieRes = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLottieAnimationFrequencyManager$cleanUnusedLottieFrequencyRecord$1(this.$lottieRes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, List<String>> map = this.$lottieRes;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
            Map<String, ?> all = C8396039r.LIZ.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (!set.contains(entry.getKey())) {
                    Keva keva = C8396039r.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(entry.getKey());
                    sb.append("___count");
                    keva.erase(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(entry.getKey());
                    sb2.append("___last_show_time");
                    keva.erase(StringBuilderCache.release(sb2));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
