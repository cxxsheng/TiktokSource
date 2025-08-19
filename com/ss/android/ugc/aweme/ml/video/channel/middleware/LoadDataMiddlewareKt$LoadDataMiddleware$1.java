package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C0M4N;
import X.C1701930uHU;
import X.C1B32;
import X.C1B33;
import X.C1B38;
import X.C1B3A;
import X.C1B3J;
import X.C1B3N;
import X.C1B3S;
import X.C21331418Td;
import X.C2203401B5j;
import X.InterfaceC2202121B0l;
import X.InterfaceC23656098p;
import X.InterfaceC934050aIy;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.PadMLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.repository.PadMLVideoChannelFeedRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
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
public final class LoadDataMiddlewareKt$LoadDataMiddleware$1 implements InterfaceC934050aIy<C1701930uHU, InterfaceC2202121B0l> {
    public final MLVideoChannelOutFlowRepository LIZ;
    public Job LIZIZ;
    public Job LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC934050aIy
    public final Class<InterfaceC2202121B0l> LIZ() {
        return InterfaceC2202121B0l.class;
    }

    public LoadDataMiddlewareKt$LoadDataMiddleware$1(MLVideoChannelType mLVideoChannelType) {
        MLVideoChannelOutFlowRepository padMLVideoChannelOutFlowRepository;
        int i = C1B33.LIZ[mLVideoChannelType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                padMLVideoChannelOutFlowRepository = new MLVideoChannelOutFlowRepository();
            } else {
                padMLVideoChannelOutFlowRepository = new PadMLVideoChannelFeedRepository(mLVideoChannelType);
            }
        } else {
            padMLVideoChannelOutFlowRepository = new PadMLVideoChannelOutFlowRepository(mLVideoChannelType);
        }
        this.LIZ = padMLVideoChannelOutFlowRepository;
        this.LIZLLL = true;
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
            if (this.LIZ.LJFF) {
                C21331418Td.LIZIZ("LoadDataMiddleware, first feed net must be refresh type");
                return Unit.INSTANCE;
            }
            Job job = this.LIZJ;
            if (job != null && job.isActive()) {
                objCoroutineScope = Unit.INSTANCE;
            } else {
                Job job2 = this.LIZIZ;
                if (job2 != null && job2.isActive()) {
                    c0m4n.Ej0(C1B32.LIZ, false);
                    objCoroutineScope = Unit.INSTANCE;
                } else {
                    C2203401B5j.LJIIL(6, "loadmore", null, false);
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(new LoadDataMiddlewareKt$LoadDataMiddleware$1$doLoadMore$2(this, c0m4n, null), continuation);
                    if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCoroutineScope = Unit.INSTANCE;
                    }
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
        if (Intrinsics.areEqual(cls, C1B3N.class)) {
            Intrinsics.checkNotNull(interfaceC2202121B0l, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadInserAction");
            Object objCoroutineScope2 = CoroutineScopeKt.coroutineScope(new LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2(this, (C1B3N) interfaceC2202121B0l, c0m4n, null), continuation);
            if (objCoroutineScope2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCoroutineScope2 = Unit.INSTANCE;
            }
            if (objCoroutineScope2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objCoroutineScope2;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1701930uHU r13, X.C0M4N r14, X.C1B38 r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            r12 = this;
            r3 = r16
            r8 = r13
            r10 = r14
            r9 = r15
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1
            if (r0 == 0) goto L76
            r5 = r3
            com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1 r5 = (com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L76
            int r2 = r2 - r1
            r5.label = r2
        L17:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 2
            r2 = 1
            r11 = 0
            if (r0 == 0) goto L42
            if (r0 == r2) goto L2e
            if (r0 != r3) goto L7c
            kotlin.ResultKt.throwOnFailure(r1)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            java.lang.Object r9 = r5.L$3
            X.1B38 r9 = (X.C1B38) r9
            java.lang.Object r10 = r5.L$2
            X.0M4N r10 = (X.C0M4N) r10
            java.lang.Object r8 = r5.L$1
            X.0uHU r8 = (X.C1701930uHU) r8
            java.lang.Object r7 = r5.L$0
            com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1 r7 = (com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1) r7
            kotlin.ResultKt.throwOnFailure(r1)
            goto L60
        L42:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2 r0 = new com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2
            r0.<init>(r12, r10, r11)
            r5.L$0 = r12
            r5.L$1 = r8
            r5.L$2 = r10
            r5.L$3 = r9
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto L5f
            return r4
        L5f:
            r7 = r12
        L60:
            com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3 r6 = new com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$3
            r6.<init>(r7, r8, r9, r10, r11)
            r5.L$0 = r11
            r5.L$1 = r11
            r5.L$2 = r11
            r5.L$3 = r11
            r5.label = r3
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r5)
            if (r0 != r4) goto L2b
            return r4
        L76:
            com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1 r5 = new com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$1
            r5.<init>(r12, r3)
            goto L17
        L7c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1.LIZJ(X.0uHU, X.0M4N, X.1B38, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
