package com.ss.android.ugc.aweme.flux.core.data;

import X.C1240920iHv;
import X.C791740Uuv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentIntent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$processIntentInner$4", f = "FluxDataCoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FluxDataCoreViewModel$processIntentInner$4 extends SuspendLambda implements Function2<C791740Uuv, Continuation<? super C791740Uuv>, Object> {
    public final /* synthetic */ IFluxIntent $intent;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FluxDataCoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxDataCoreViewModel$processIntentInner$4(FluxDataCoreViewModel fluxDataCoreViewModel, IFluxIntent iFluxIntent, Continuation<? super FluxDataCoreViewModel$processIntentInner$4> continuation) {
        super(2, continuation);
        this.this$0 = fluxDataCoreViewModel;
        this.$intent = iFluxIntent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FluxDataCoreViewModel$processIntentInner$4 fluxDataCoreViewModel$processIntentInner$4 = new FluxDataCoreViewModel$processIntentInner$4(this.this$0, this.$intent, continuation);
        fluxDataCoreViewModel$processIntentInner$4.L$0 = obj;
        return fluxDataCoreViewModel$processIntentInner$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C791740Uuv c791740Uuv, Continuation<? super C791740Uuv> continuation) {
        return ((BaseContinuationImpl) create(c791740Uuv, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        Aweme aweme;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C791740Uuv c791740Uuv = (C791740Uuv) this.L$0;
            FluxDataCoreViewModel fluxDataCoreViewModel = this.this$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("emit ViewHolderBind, aid = ");
            VideoItemParams videoItemParams = ((FluxComponentIntent.ViewHolderBind) this.$intent).getParams().LIZ;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C1240920iHv.LJ(fluxDataCoreViewModel.fl1(StringBuilderCache.release(sb)));
            return C791740Uuv.LIZ(c791740Uuv, null, ((FluxComponentIntent.ViewHolderBind) this.$intent).getParams(), false, 13);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
