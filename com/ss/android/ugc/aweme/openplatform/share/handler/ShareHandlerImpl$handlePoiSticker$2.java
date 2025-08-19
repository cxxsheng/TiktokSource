package com.ss.android.ugc.aweme.openplatform.share.handler;

import X.C535900KtF;
import X.C543680LDv;
import X.C543710LDy;
import X.InterfaceC20784116Eq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handlePoiSticker$2", f = "ShareHandlerImpl.kt", i = {0, 0, 0}, l = {546}, m = "invokeSuspend", n = {"poiSticker", "poiRequestService", "startTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes5.dex */
public final class ShareHandlerImpl$handlePoiSticker$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ShareDataWrapService $wrap;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareHandlerImpl$handlePoiSticker$2(ShareDataWrapService shareDataWrapService, Continuation<? super ShareHandlerImpl$handlePoiSticker$2> continuation) {
        super(2, continuation);
        this.$wrap = shareDataWrapService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareHandlerImpl$handlePoiSticker$2(this.$wrap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        final C543680LDv c543680LDv;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        PoiStruct poiStruct = null;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                c543680LDv = (C543680LDv) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.ShareHandlerImpl$handlePoiSticker$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZ("SHARE_ShareHandlerImpl", "handlePoiAsync time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return Unit.INSTANCE;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            C543710LDy c543710LDy = this.$wrap.LIZIZ.LJJJI;
            if (c543710LDy != null && (c543680LDv = c543710LDy.LIZLLL) != null) {
                if (!c543680LDv.LIZ()) {
                    c543680LDv = null;
                }
                if (c543680LDv != null) {
                    try {
                        IPoiRequestApiService iPoiRequestApiServiceLJIIL = PoiRequestApiServiceImpl.LJIIL();
                        this.L$0 = c543680LDv;
                        this.L$1 = iPoiRequestApiServiceLJIIL;
                        this.L$2 = this;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                        String strLIZJ = c543680LDv.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        iPoiRequestApiServiceLJIIL.LJIIJ(strLIZJ, new InterfaceC20784116Eq() { // from class: X.0LE1
                            @Override // X.InterfaceC20784116Eq
                            public final void LIZIZ(PoiDetail poiDetail) {
                                Continuation<PoiDetail> continuation = safeContinuation;
                                Result.m1866constructorimpl(poiDetail);
                                continuation.resumeWith(poiDetail);
                            }

                            @Override // X.InterfaceC20784116Eq
                            public final void LIZ(Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("poi=");
                                sb.append(c543680LDv.LIZJ());
                                sb.append(" query detail fail");
                                C535900KtF.LIZJ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb), null);
                                Continuation<PoiDetail> continuation = safeContinuation;
                                Result.m1866constructorimpl(null);
                                continuation.resumeWith(null);
                            }
                        });
                        obj = safeContinuation.getOrThrow();
                        if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(this);
                        }
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.ShareHandlerImpl$handlePoiSticker$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZ("SHARE_ShareHandlerImpl", "handlePoiAsync time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return Unit.INSTANCE;
                    }
                }
            }
            C535900KtF.LIZ("SHARE_ShareHandlerImpl", "handlePoiAsync time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return Unit.INSTANCE;
        }
        PoiDetail poiDetail = (PoiDetail) obj;
        if (poiDetail != null) {
            poiStruct = poiDetail.poiStruct;
        }
        c543680LDv.LJIIJ = poiStruct;
        C535900KtF.LIZ("SHARE_ShareHandlerImpl", "handlePoiAsync time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return Unit.INSTANCE;
    }
}
