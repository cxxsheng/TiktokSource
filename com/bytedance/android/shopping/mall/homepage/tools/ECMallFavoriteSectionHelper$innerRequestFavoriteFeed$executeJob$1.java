package com.bytedance.android.shopping.mall.homepage.tools;

import X.C587130Mtg;
import X.C588200MvP;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1", f = "ECMallFavoriteSectionHelper.kt", i = {}, l = {526}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1 extends SuspendLambda implements Function1<Continuation<? super C587130Mtg>, Object> {
    public final /* synthetic */ Map<String, Object> $insertParams;
    public final /* synthetic */ String $requestKey;
    public final /* synthetic */ int $tabId;
    public final /* synthetic */ boolean $useNativeDynamicParams;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ ECMallFavoriteSectionHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1(ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper, int i, boolean z, Map<String, Object> map, String str, Continuation<? super ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1> continuation) {
        super(1, continuation);
        this.this$0 = eCMallFavoriteSectionHelper;
        this.$tabId = i;
        this.$useNativeDynamicParams = z;
        this.$insertParams = map;
        this.$requestKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ECMallFavoriteSectionHelper$innerRequestFavoriteFeed$executeJob$1(this.this$0, this.$tabId, this.$useNativeDynamicParams, this.$insertParams, this.$requestKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C587130Mtg> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = this.this$0;
            int i2 = this.$tabId;
            boolean z = this.$useNativeDynamicParams;
            Map<String, Object> map = this.$insertParams;
            String str = this.$requestKey;
            this.L$0 = eCMallFavoriteSectionHelper;
            this.L$1 = map;
            this.L$2 = str;
            this.I$0 = i2;
            this.Z$0 = z;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            ECHybridDataEngine eCHybridDataEngine = eCMallFavoriteSectionHelper.LJIJJ;
            if (eCHybridDataEngine != null) {
                eCHybridDataEngine.LIZJ(new C588200MvP(safeContinuation, str), String.valueOf(i2), CollectionsKt__CollectionsJVMKt.listOf("favorite_feed"), map, z);
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
