package com.ss.android.ugc.aweme.account.loginguide;

import X.C0VW5;
import X.C0VWJ;
import X.C0VWM;
import X.C0VWO;
import X.C0VWT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AwemeAccountStrategyServiceImpl implements AwemeAccountStrategyService {
    public static volatile AwemeAccountStrategyServiceImpl LIZJ;
    public final String LIZIZ = "AccountLoginGuidePlatformization";

    public static AwemeAccountStrategyServiceImpl LJII() {
        if (LIZJ == null) {
            synchronized (AwemeAccountStrategyServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new AwemeAccountStrategyServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    public final JSONObject LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C0VW5.LIZ("common_login", scene);
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    public final void LJ(C0VWO param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow,param is ");
        sb.append(param);
        AccountLog.LIZJ(str, StringBuilderCache.release(sb));
        C0VWT c0vwtLIZ = C0VWJ.LIZ(param);
        if (c0vwtLIZ != null) {
            c0vwtLIZ.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    public final C0VWM LIZJ(C0VWO param) {
        C0VWM c0vwm;
        Intrinsics.checkNotNullParameter(param, "param");
        C0VWT c0vwtLIZ = C0VWJ.LIZ(param);
        if (c0vwtLIZ == null || (c0vwm = c0vwtLIZ.shouldShow()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loginMethod is ");
            sb.append(param.LIZ);
            sb.append(",scene is ");
            sb.append(param.LIZIZ);
            sb.append(",controller is null");
            c0vwm = new C0VWM(StringBuilderCache.release(sb), 12);
        }
        String str = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shouldShowBySync,loginMethod is ");
        sb2.append(param.LIZ);
        sb2.append(",scene is ");
        sb2.append(param.LIZIZ);
        sb2.append(",result is ");
        sb2.append(c0vwm);
        AccountLog.LIZJ(str, StringBuilderCache.release(sb2));
        return c0vwm;
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    public final void LIZIZ(C0VWO param, String type) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(type, "type");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerCondition,param is ");
        sb.append(param);
        sb.append(",type is ");
        sb.append(type);
        AccountLog.LIZJ(str, StringBuilderCache.release(sb));
        C0VWT c0vwtLIZ = C0VWJ.LIZ(param);
        if (c0vwtLIZ != null) {
            c0vwtLIZ.LIZJ(type);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    public final void LIZLLL(C0VWO param, String type) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(type, "type");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConditionTime,param is ");
        sb.append(param);
        sb.append(",type is ");
        sb.append(type);
        AccountLog.LIZJ(str, StringBuilderCache.release(sb));
        C0VWT c0vwtLIZ = C0VWJ.LIZ(param);
        if (c0vwtLIZ != null) {
            c0vwtLIZ.LIZ(type);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    public final void LJI(C0VWO param, String type) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(type, "type");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetCondition,param is ");
        sb.append(param);
        sb.append(",type is ");
        sb.append(type);
        AccountLog.LIZJ(str, StringBuilderCache.release(sb));
        C0VWT c0vwtLIZ = C0VWJ.LIZ(param);
        if (c0vwtLIZ != null) {
            c0vwtLIZ.LIZIZ(type);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    @Override // com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(X.C0VWO r6, kotlin.coroutines.Continuation<? super X.C0VWM> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$shouldShowByAsync$1
            if (r0 == 0) goto L78
            r4 = r7
            com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$shouldShowByAsync$1 r4 = (com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$shouldShowByAsync$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L78
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2f
            if (r0 != r1) goto L7e
            java.lang.Object r6 = r4.L$1
            X.0VWO r6 = (X.C0VWO) r6
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl r0 = (com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl) r0
            kotlin.ResultKt.throwOnFailure(r2)
        L2a:
            X.0VWM r0 = r0.LIZJ(r6)
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r2)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r1
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r2.<init>(r0, r1)
            r2.initCancellability()
            java.lang.String r0 = X.C0VW5.LIZ
            if (r0 == 0) goto L68
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result.m1866constructorimpl(r0)
            r2.resumeWith(r0)
        L50:
            java.lang.Object r1 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L5d
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L5d:
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L65
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L65:
            if (r1 != r3) goto L76
            return r3
        L68:
            X.0VVr r1 = new X.0VVr
            r1.<init>()
            com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$waitDataReady$2$1 r0 = new com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$waitDataReady$2$1
            r0.<init>()
            r1.LIZ(r0)
            goto L50
        L76:
            r0 = r5
            goto L2a
        L78:
            com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$shouldShowByAsync$1 r4 = new com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl$shouldShowByAsync$1
            r4.<init>(r5, r7)
            goto L12
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.loginguide.AwemeAccountStrategyServiceImpl.LJFF(X.0VWO, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
