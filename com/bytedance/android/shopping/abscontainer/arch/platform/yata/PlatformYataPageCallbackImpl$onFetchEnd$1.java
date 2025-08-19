package com.bytedance.android.shopping.abscontainer.arch.platform.yata;

import X.C02MT;
import X.C353200DmF;
import X.C355870DqY;
import X.C355940Dqf;
import X.C356100Dqv;
import X.C356580Drh;
import X.C356700Drt;
import X.C356730Drw;
import X.C356740Drx;
import X.C358600Dux;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.event.ability.uplink.response.UplinkFailedException;
import com.bytedance.android.shopping.abscontainer.arch.core.data.ResponseType;
import kotlin.Result;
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

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.arch.platform.yata.PlatformYataPageCallbackImpl$onFetchEnd$1", f = "PlatformYataPageCallbackImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class PlatformYataPageCallbackImpl$onFetchEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C353200DmF $handleResponseResult;
    public final /* synthetic */ C358600Dux $model;
    public final /* synthetic */ Object $result;
    public int label;
    public final /* synthetic */ PlatformYataPageCallbackImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformYataPageCallbackImpl$onFetchEnd$1(Object obj, C353200DmF c353200DmF, PlatformYataPageCallbackImpl platformYataPageCallbackImpl, C358600Dux c358600Dux, Continuation<? super PlatformYataPageCallbackImpl$onFetchEnd$1> continuation) {
        super(2, continuation);
        this.$result = obj;
        this.$handleResponseResult = c353200DmF;
        this.this$0 = platformYataPageCallbackImpl;
        this.$model = c358600Dux;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlatformYataPageCallbackImpl$onFetchEnd$1(this.$result, this.$handleResponseResult, this.this$0, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DownLinkDataResponse downLinkDataResponse;
        UplinkFailedException uplinkFailedException;
        DownLinkDataResponse response;
        C353200DmF c353200DmF;
        C356730Drw c356730Drw;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.$result;
            C02MT c02mtLIZ = null;
            if (Result.m1872isFailureimpl(obj2)) {
                obj2 = null;
            }
            if (obj2 instanceof DownLinkDataResponse) {
                downLinkDataResponse = (DownLinkDataResponse) obj2;
            } else {
                downLinkDataResponse = null;
            }
            if (downLinkDataResponse != null && Result.m1873isSuccessimpl(this.$result) && (c353200DmF = this.$handleResponseResult) != null && c353200DmF.LIZ) {
                C355940Dqf c355940Dqf = new C355940Dqf(C355870DqY.LIZ(downLinkDataResponse), downLinkDataResponse.getLogId(), ResponseType.UPLINK);
                C356580Drh<?, ?> c356580Drh = this.this$0.LIZ;
                C358600Dux model = this.$model;
                c356580Drh.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                c356580Drh.LJ.LIZLLL(c355940Dqf.LIZIZ);
                C356700Drt<STATE> c356700Drt = c356580Drh.LJIIIZ;
                c356700Drt.getClass();
                C356740Drx<C355940Dqf> c356740Drx = c356700Drt.LIZ.LIZ;
                if ((c356740Drx instanceof C356730Drw) && (c356730Drw = (C356730Drw) c356740Drx) != null) {
                    c356730Drw.LIZJ(c355940Dqf);
                }
                c356580Drh.LJFF.LJII(model, c355940Dqf);
            } else {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(this.$result);
                if (thM1869exceptionOrNullimpl instanceof UplinkFailedException) {
                    uplinkFailedException = (UplinkFailedException) thM1869exceptionOrNullimpl;
                } else {
                    uplinkFailedException = null;
                }
                if (uplinkFailedException != null) {
                    response = uplinkFailedException.getResponse();
                } else {
                    response = null;
                }
                if ((response instanceof DownLinkDataResponse) && response != null) {
                    c02mtLIZ = C355870DqY.LIZ(response);
                }
                if (downLinkDataResponse != null) {
                    downLinkDataResponse.getLogId();
                }
                C356100Dqv c356100Dqv = new C356100Dqv(c02mtLIZ, ResponseType.UPLINK);
                C356580Drh<?, ?> c356580Drh2 = this.this$0.LIZ;
                C358600Dux model2 = this.$model;
                c356580Drh2.getClass();
                Intrinsics.checkNotNullParameter(model2, "model");
                c356580Drh2.LJFF.LJFF(model2, c356100Dqv);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
