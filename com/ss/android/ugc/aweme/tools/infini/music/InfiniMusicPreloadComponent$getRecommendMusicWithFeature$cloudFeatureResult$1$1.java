package com.ss.android.ugc.aweme.tools.infini.music;

import X.C428700Gkj;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseLocalCloudConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1", f = "InfiniMusicPreloadComponent.kt", i = {}, l = {1384}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ EditAutoLoadMusicUseLocalCloudConfig.Config $localCloudConfig;
    public int label;
    public final /* synthetic */ InfiniMusicPreloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1(EditAutoLoadMusicUseLocalCloudConfig.Config config, InfiniMusicPreloadComponent infiniMusicPreloadComponent, Continuation<? super InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1> continuation) {
        super(2, continuation);
        this.$localCloudConfig = config;
        this.this$0 = infiniMusicPreloadComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1(this.$localCloudConfig, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1$1", f = "InfiniMusicPreloadComponent.kt", i = {}, l = {1385}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public int label;
        public final /* synthetic */ InfiniMusicPreloadComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InfiniMusicPreloadComponent infiniMusicPreloadComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = infiniMusicPreloadComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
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
                InfiniMusicPreloadComponent infiniMusicPreloadComponent = this.this$0;
                this.label = 1;
                obj = infiniMusicPreloadComponent.z0(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C428700Gkj c428700Gkj = (C428700Gkj) obj;
            if (c428700Gkj == null || (str = c428700Gkj.LIZ) == null) {
                return "";
            }
            return str;
        }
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
            long maxWaitingTimeForCloudFeature = (long) (this.$localCloudConfig.getMaxWaitingTimeForCloudFeature() * 1000);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(maxWaitingTimeForCloudFeature, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj == null) {
            return "";
        }
        return obj;
    }
}
