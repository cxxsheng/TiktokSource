package com.ss.android.ugc.aweme.bizmodule.diamond.cache;

import X.C990350blm;
import X.C993380bqf;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.diamond.cache.NearbyDiamondCacheManager$markCacheDirty$1", f = "NearbyDiamondCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyDiamondCacheManager$markCacheDirty$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CacheScene[] $cacheScene;
    public int label;
    public final /* synthetic */ NearbyDiamondCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyDiamondCacheManager$markCacheDirty$1(CacheScene[] cacheSceneArr, NearbyDiamondCacheManager nearbyDiamondCacheManager, Continuation<? super NearbyDiamondCacheManager$markCacheDirty$1> continuation) {
        super(2, continuation);
        this.$cacheScene = cacheSceneArr;
        this.this$0 = nearbyDiamondCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyDiamondCacheManager$markCacheDirty$1(this.$cacheScene, this.this$0, continuation);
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
            CacheScene[] cacheSceneArr = this.$cacheScene;
            NearbyDiamondCacheManager nearbyDiamondCacheManager = this.this$0;
            for (CacheScene cacheScene : cacheSceneArr) {
                C990350blm c990350blm = new C990350blm(cacheScene, CacheStrategy.STRICT);
                C993380bqf c993380bqf = new C993380bqf();
                c993380bqf.LIZIZ(c990350blm.LIZ);
                c993380bqf.LIZJ(c990350blm.LIZJ);
                ((Keva) nearbyDiamondCacheManager.LIZIZ.getValue()).storeString(c993380bqf.toString(), "");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
