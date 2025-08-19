package com.bytedance.bdp.app.miniapp.se.cloud;

import X.C1C5L;
import X.C2228891C5k;
import X.C409930FvY;
import X.C487420IxF;
import X.C487430IxG;
import X.C487450IxI;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsAwemeCloudRequester;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS36S1110000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AwemeCloudRequester extends AbsAwemeCloudRequester {
    public static final LinkedBlockingQueue<C1C5L> LIZJ;
    public static volatile AwemeCloudConstant$RefreshStatus LIZLLL;
    public static final Lazy<Boolean> LJ;
    public final Lazy LIZIZ;

    static {
        new C487430IxG();
        LIZJ = new LinkedBlockingQueue<>();
        LIZLLL = AwemeCloudConstant$RefreshStatus.Idle;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(164));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCloudRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 52));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource r18, X.C1C5L r19) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester.LJI(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource, X.1C5L):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r5 == (-108)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester r5, com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType r6, com.bytedance.bdp.appbase.netapi.base.ErrorInfo r7) {
        /*
            r5.getClass()
            java.lang.Throwable r1 = r7.tr
            if (r1 == 0) goto L24
            com.bytedance.bdp.appbase.network.BdpRequestHelper r0 = com.bytedance.bdp.appbase.network.BdpRequestHelper.INSTANCE
            int r5 = r0.buildNativeErrorCode(r1)
        Ld:
            r0 = -104(0xffffffffffffff98, float:NaN)
            r4 = 8
            r3 = 0
            if (r5 != r0) goto L27
            com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType r2 = com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType.RequestTimeout
            com.bytedance.bdp.appbase.network.BdpRequestHelper r0 = com.bytedance.bdp.appbase.network.BdpRequestHelper.INSTANCE
            java.lang.String r1 = r0.buildNativeErrorMsg(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            X.C487430IxG.LIZ(r2, r1, r0, r3, r4)
            return
        L24:
            int r5 = r7.errCode
            goto Ld
        L27:
            switch(r5) {
                case -107: goto L2e;
                case -106: goto L2e;
                case -105: goto L3e;
                case -104: goto L3e;
                case -103: goto L2e;
                case -102: goto L2e;
                case -101: goto L2e;
                default: goto L2a;
            }
        L2a:
            r0 = -108(0xffffffffffffff94, float:NaN)
            if (r5 != r0) goto L3e
        L2e:
            com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType r2 = com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType.NetworkError
            com.bytedance.bdp.appbase.network.BdpRequestHelper r0 = com.bytedance.bdp.appbase.network.BdpRequestHelper.INSTANCE
            java.lang.String r1 = r0.buildNativeErrorMsg(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            X.C487430IxG.LIZ(r2, r1, r0, r3, r4)
            return
        L3e:
            com.bytedance.bdp.appbase.netapi.base.ErrorCode r0 = com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode.netError
            int r0 = r0.code
            if (r5 != r0) goto L4c
            java.lang.String r1 = r7.netMsg
            java.lang.Integer r0 = r7.netCode
            X.C487430IxG.LIZ(r6, r1, r0, r3, r4)
            return
        L4c:
            java.lang.String r1 = r7.msg
            int r0 = r7.errCode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C487430IxG.LIZ(r6, r1, r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester.LJ(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester, com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType, com.bytedance.bdp.appbase.netapi.base.ErrorInfo):void");
    }

    public final void LIZLLL(String cloudCode, String cloudAnonymousCode, boolean z) {
        AwemeCloudConstant$RefreshStatus awemeCloudConstant$RefreshStatus;
        Intrinsics.checkNotNullParameter(cloudCode, "cloudCode");
        Intrinsics.checkNotNullParameter(cloudAnonymousCode, "cloudAnonymousCode");
        if (z) {
            if (LIZLLL != AwemeCloudConstant$RefreshStatus.RefreshFromInner) {
                BdpLogger.i("AwemeCloudRequester", "inner login, wait for developer login");
                return;
            }
            awemeCloudConstant$RefreshStatus = AwemeCloudConstant$RefreshStatus.LoginFromInner;
        } else {
            awemeCloudConstant$RefreshStatus = AwemeCloudConstant$RefreshStatus.LoginFromDeveloper;
        }
        LIZLLL = awemeCloudConstant$RefreshStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cloudCodeToSession start, fromInner = ");
        sb.append(z);
        BdpLogger.i("AwemeCloudRequester", StringBuilderCache.release(sb));
        C487420IxF c487420IxF = new C487420IxF();
        c487420IxF.LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("cloud_code", cloudCode), TuplesKt.to("cloud_acode", cloudAnonymousCode));
        LIZ(c487420IxF).map(new ALambdaS36S1110000_11(z, this, cloudCode, 1)).start();
    }

    public final Chain<NetResult<C2228891C5k>> LJFF(String envId, String cloudPath, AwemeCloudConstant$Action action, String sid) {
        Intrinsics.checkNotNullParameter(envId, "envId");
        Intrinsics.checkNotNullParameter(cloudPath, "cloudPath");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(sid, "sid");
        C487450IxI c487450IxI = new C487450IxI(new C409930FvY(CollectionsKt__CollectionsJVMKt.listOf(cloudPath), action.name()));
        c487450IxI.LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("X-TT-ENVID", envId), TuplesKt.to("X-TT-SID", sid));
        return LIZIZ(c487450IxI);
    }
}
