package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware;

import X.C0M4N;
import X.C1701930uHU;
import X.C1B32;
import X.C1B38;
import X.C1B3A;
import X.C1B3J;
import X.C1B3S;
import X.InterfaceC2202121B0l;
import X.InterfaceC23656098p;
import X.InterfaceC934050aIy;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.repository.PadMLVideoChannelHistoryRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public final class PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 implements InterfaceC934050aIy<C1701930uHU, InterfaceC2202121B0l> {
    public final PadMLVideoChannelHistoryRepository LIZ;
    public Job LIZIZ;

    @Override // X.InterfaceC934050aIy
    public final Class<InterfaceC2202121B0l> LIZ() {
        return InterfaceC2202121B0l.class;
    }

    public final boolean LIZLLL() {
        Job job = this.LIZIZ;
        if (job == null || !job.isActive()) {
            return false;
        }
        return true;
    }

    public PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1(MLVideoChannelType mLVideoChannelType) {
        this.LIZ = new PadMLVideoChannelHistoryRepository(mLVideoChannelType);
    }

    @Override // X.InterfaceC934050aIy
    public final Object LIZIZ(C0M4N c0m4n, Object obj, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        List<C2Model> list;
        Object objCoroutineScope;
        C1701930uHU c1701930uHU = (C1701930uHU) obj;
        InterfaceC2202121B0l interfaceC2202121B0l = (InterfaceC2202121B0l) interfaceC23656098p;
        Class<?> cls = interfaceC2202121B0l.getClass();
        C1B3A c1b3a = null;
        C1B38 c1b38 = null;
        if (Intrinsics.areEqual(cls, C1B38.class)) {
            if (interfaceC2202121B0l instanceof C1B38) {
                c1b38 = (C1B38) interfaceC2202121B0l;
            }
            Object objLIZJ = LIZJ(c1701930uHU, c0m4n, c1b38, continuation);
            if (objLIZJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objLIZJ;
        }
        if (Intrinsics.areEqual(cls, C1B3J.class)) {
            if (LIZLLL()) {
                c0m4n.Ej0(C1B32.LIZ, false);
                objCoroutineScope = Unit.INSTANCE;
            } else {
                objCoroutineScope = CoroutineScopeKt.coroutineScope(new PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doLoadMore$2(this, c0m4n, null), continuation);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
            }
            if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objCoroutineScope;
            }
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(cls, C1B3A.class)) {
            if (interfaceC2202121B0l instanceof C1B3A) {
                c1b3a = (C1B3A) interfaceC2202121B0l;
            }
            if (c1b3a == null || (list = c1b3a.LIZ) == null) {
                list = c1701930uHU.LIZJ;
            }
            c0m4n.wM(new C1B3S(list, ProcessType.GRID_CHANGE));
            Unit unit = Unit.INSTANCE;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            return unit;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1701930uHU r12, X.C0M4N r13, X.C1B38 r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r11 = this;
            r7 = r12
            r9 = r13
            r8 = r14
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$1
            if (r0 == 0) goto L89
            r3 = r15
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$1 r3 = (com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L89
            int r2 = r2 - r1
            r3.label = r2
        L15:
            java.lang.Object r1 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 2
            r5 = 1
            r10 = 0
            if (r0 == 0) goto L40
            if (r0 == r5) goto L2c
            if (r0 != r4) goto L8f
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            java.lang.Object r8 = r3.L$3
            X.1B38 r8 = (X.C1B38) r8
            java.lang.Object r9 = r3.L$2
            X.0M4N r9 = (X.C0M4N) r9
            java.lang.Object r7 = r3.L$1
            X.0uHU r7 = (X.C1701930uHU) r7
            java.lang.Object r6 = r3.L$0
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1 r6 = (com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1) r6
            kotlin.ResultKt.throwOnFailure(r1)
            goto L73
        L40:
            kotlin.ResultKt.throwOnFailure(r1)
            X.1B3l r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshOptSetting.LIZ()
            java.lang.Boolean r1 = r0.LIZ()
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L70
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2 r0 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$2
            r0.<init>(r11, r10)
            r3.L$0 = r11
            r3.L$1 = r7
            r3.L$2 = r9
            r3.L$3 = r8
            r3.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r3)
            if (r0 != r2) goto L72
            return r2
        L70:
            r6 = r11
            goto L73
        L72:
            r6 = r11
        L73:
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3 r5 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$3
            r5.<init>(r6, r7, r8, r9, r10)
            r3.L$0 = r10
            r3.L$1 = r10
            r3.L$2 = r10
            r3.L$3 = r10
            r3.label = r4
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r5, r3)
            if (r0 != r2) goto L29
            return r2
        L89:
            com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$1 r3 = new com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1$doRefresh$1
            r3.<init>(r11, r15)
            goto L15
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.middleware.PadHistoryPageLoadDataMiddlewareKt$PadHistoryPageLoadDataMiddleware$1.LIZJ(X.0uHU, X.0M4N, X.1B38, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
