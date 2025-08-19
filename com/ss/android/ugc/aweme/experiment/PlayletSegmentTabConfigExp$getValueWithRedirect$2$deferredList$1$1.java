package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfig;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfigExp$getValueWithRedirect$2$deferredList$1$1", f = "PlayletSegmentTabConfigExp.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletSegmentTabConfigExp$getValueWithRedirect$2$deferredList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PlayletSegmentTabConfig>, Object> {
    public final /* synthetic */ PlayletSegmentTabConfig $item;
    public final /* synthetic */ IAnnieXRedirectProcessor $processor;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletSegmentTabConfigExp$getValueWithRedirect$2$deferredList$1$1(PlayletSegmentTabConfig playletSegmentTabConfig, IAnnieXRedirectProcessor iAnnieXRedirectProcessor, Continuation<? super PlayletSegmentTabConfigExp$getValueWithRedirect$2$deferredList$1$1> continuation) {
        super(2, continuation);
        this.$item = playletSegmentTabConfig;
        this.$processor = iAnnieXRedirectProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletSegmentTabConfigExp$getValueWithRedirect$2$deferredList$1$1(this.$item, this.$processor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PlayletSegmentTabConfig> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            final PlayletSegmentTabConfig playletSegmentTabConfig = this.$item;
            IAnnieXRedirectProcessor iAnnieXRedirectProcessor = this.$processor;
            this.L$0 = playletSegmentTabConfig;
            this.L$1 = iAnnieXRedirectProcessor;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            PlayletSegmentTabConfig[] playletSegmentTabConfigArr = PlayletSegmentTabConfigExp.LIZ;
            String scheme = playletSegmentTabConfig.getScheme();
            if (scheme != null && StringsKt__StringsKt.contains$default((CharSequence) scheme, (CharSequence) "annie_redirect", false, 2, (Object) null) && iAnnieXRedirectProcessor != null) {
                String scheme2 = playletSegmentTabConfig.getScheme();
                if (scheme2 == null) {
                    scheme2 = "";
                }
                if (!iAnnieXRedirectProcessor.redirect(scheme2, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0LUU
                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onSuccess(String finalSchema) {
                        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                        Continuation<PlayletSegmentTabConfig> continuation = safeContinuation;
                        PlayletSegmentTabConfig playletSegmentTabConfig2 = new PlayletSegmentTabConfig();
                        PlayletSegmentTabConfig playletSegmentTabConfig3 = playletSegmentTabConfig;
                        playletSegmentTabConfig2.setEpisode(playletSegmentTabConfig3.isEpisode());
                        playletSegmentTabConfig2.setScheme(finalSchema);
                        playletSegmentTabConfig2.setTabName(playletSegmentTabConfig3.getTabName());
                        playletSegmentTabConfig2.setType(playletSegmentTabConfig3.getType());
                        Result.m1866constructorimpl(playletSegmentTabConfig2);
                        continuation.resumeWith(playletSegmentTabConfig2);
                    }

                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onFail(int i2, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Continuation<PlayletSegmentTabConfig> continuation = safeContinuation;
                        PlayletSegmentTabConfig playletSegmentTabConfig2 = playletSegmentTabConfig;
                        Result.m1866constructorimpl(playletSegmentTabConfig2);
                        continuation.resumeWith(playletSegmentTabConfig2);
                    }
                })) {
                    Result.m1866constructorimpl(playletSegmentTabConfig);
                    safeContinuation.resumeWith(playletSegmentTabConfig);
                }
            } else {
                Result.m1866constructorimpl(playletSegmentTabConfig);
                safeContinuation.resumeWith(playletSegmentTabConfig);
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
