package com.ss.android.ugc.aweme.bizmodule.diamond.cache;

import X.C993380bqf;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.helper.DiamondDebugToast;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.DiamondCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager$cache$1", f = "NearbyDiamondCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyDiamondCacheManager$cache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DiamondCache $data;
    public int label;
    public final /* synthetic */ NearbyDiamondCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyDiamondCacheManager$cache$1(DiamondCache diamondCache, NearbyDiamondCacheManager nearbyDiamondCacheManager, Continuation<? super NearbyDiamondCacheManager$cache$1> continuation) {
        super(2, continuation);
        this.$data = diamondCache;
        this.this$0 = nearbyDiamondCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyDiamondCacheManager$cache$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C993380bqf cacheGroup = this.$data.getCacheGroup();
            if (cacheGroup != null) {
                string = cacheGroup.toString();
            } else {
                string = null;
            }
            ((Keva) this.this$0.LIZIZ.getValue()).storeString(string, FormatExtensionKtKt.toJSONString(this.$data));
            Lazy lazy = DiamondDebugToast.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("缓存成功：");
            sb.append(string);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
