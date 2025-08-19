package com.minigame.merge.interactgame.cloud;

import X.C483500Iqv;
import X.C487440IxH;
import X.InterfaceC487460IxJ;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.AbsAwemeCloudRequester;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.Cloudcode2sessionParams;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.GetPreSignedUrlModel;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.GetPreSignedUrlObj;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.GetPreSignedUrlParams;
import com.bytedance.minigame.merge.netapi.apt.interactgame.service.RefreshSidParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.process.InteractHostProcessProvider;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS36S1110000_11;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class AwemeCloudRequester extends AbsAwemeCloudRequester {
    public static final LinkedBlockingQueue<InterfaceC487460IxJ> LIZIZ;
    public static volatile AwemeCloudConstant$RefreshStatus LIZJ;
    public final Lazy LIZ;

    static {
        new C487440IxH();
        LIZIZ = new LinkedBlockingQueue<>();
        LIZJ = AwemeCloudConstant$RefreshStatus.Idle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCloudRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(appContext, 125));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r5 == (-108)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType r6, com.bytedance.bdp.appbase.netapi.base.ErrorInfo r7) {
        /*
            java.lang.Throwable r1 = r7.tr
            if (r1 == 0) goto L21
            com.bytedance.bdp.appbase.network.BdpRequestHelper r0 = com.bytedance.bdp.appbase.network.BdpRequestHelper.INSTANCE
            int r5 = r0.buildNativeErrorCode(r1)
        La:
            r0 = -104(0xffffffffffffff98, float:NaN)
            r4 = 8
            r3 = 0
            if (r5 != r0) goto L24
            com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType r2 = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.RequestTimeout
            com.bytedance.bdp.appbase.network.BdpRequestHelper r0 = com.bytedance.bdp.appbase.network.BdpRequestHelper.INSTANCE
            java.lang.String r1 = r0.buildNativeErrorMsg(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            X.C487440IxH.LIZ(r2, r1, r0, r3, r4)
            return
        L21:
            int r5 = r7.errCode
            goto La
        L24:
            switch(r5) {
                case -107: goto L2b;
                case -106: goto L2b;
                case -105: goto L3b;
                case -104: goto L3b;
                case -103: goto L2b;
                case -102: goto L2b;
                case -101: goto L2b;
                default: goto L27;
            }
        L27:
            r0 = -108(0xffffffffffffff94, float:NaN)
            if (r5 != r0) goto L3b
        L2b:
            com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType r2 = com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType.NetworkError
            com.bytedance.bdp.appbase.network.BdpRequestHelper r0 = com.bytedance.bdp.appbase.network.BdpRequestHelper.INSTANCE
            java.lang.String r1 = r0.buildNativeErrorMsg(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            X.C487440IxH.LIZ(r2, r1, r0, r3, r4)
            return
        L3b:
            com.bytedance.bdp.appbase.netapi.base.ErrorCode r0 = com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode.netError
            int r0 = r0.code
            if (r5 != r0) goto L49
            java.lang.String r1 = r7.netMsg
            java.lang.Integer r0 = r7.netCode
            X.C487440IxH.LIZ(r6, r1, r0, r3, r4)
            return
        L49:
            java.lang.String r1 = r7.msg
            int r0 = r7.errCode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C487440IxH.LIZ(r6, r1, r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.interactgame.cloud.AwemeCloudRequester.LIZIZ(com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType, com.bytedance.bdp.appbase.netapi.base.ErrorInfo):void");
    }

    public final void LIZLLL(AwemeCloudConstant$RefreshFromSource from, InterfaceC487460IxJ interfaceC487460IxJ) {
        String sidJson;
        Intrinsics.checkNotNullParameter(from, "from");
        String appId = ((AbsAwemeCloudRequester) this).appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSid start, from:");
        sb.append(from);
        sb.append(", appId = ");
        sb.append(appId);
        BdpLogger.i("AwemeCloudRequester", StringBuilderCache.release(sb));
        if (interfaceC487460IxJ != null) {
            LIZIZ.put(interfaceC487460IxJ);
        }
        if (LIZJ == AwemeCloudConstant$RefreshStatus.Idle) {
            LIZJ = AwemeCloudConstant$RefreshStatus.RefreshFromInner;
            JsonUtils.Companion companion = JsonUtils.Companion;
            if (!TextUtils.isEmpty(appId)) {
                try {
                    InteractHostProcessProvider interactHostProcessProviderLIZ = C483500Iqv.LIZ();
                    Intrinsics.checkNotNull(appId);
                    sidJson = interactHostProcessProviderLIZ.getSidJson(appId);
                } catch (IpcException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.int30", "gsid1j", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                    BdpLogger.e("InteractHostProcessBridge", e);
                }
            } else {
                sidJson = "{}";
            }
            JSONObject jSONObjectSafeToJsonObj = companion.safeToJsonObj(sidJson);
            String sid = jSONObjectSafeToJsonObj.optString("sid");
            long jOptLong = jSONObjectSafeToJsonObj.optLong("expiredTime");
            boolean zOptBoolean = jSONObjectSafeToJsonObj.optBoolean("isAnonymous");
            Intrinsics.checkNotNullExpressionValue(sid, "sid");
            if (StringsKt__StringsKt.isBlank(sid)) {
                AwemeCloudConstant$ResultType awemeCloudConstant$ResultType = AwemeCloudConstant$ResultType.NotLogin;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sid not exist, anonymous = ");
                sb2.append(zOptBoolean);
                C487440IxH.LIZ(awemeCloudConstant$ResultType, StringBuilderCache.release(sb2), null, null, 12);
                return;
            }
            if (jOptLong > System.currentTimeMillis() / 1000) {
                AwemeCloudConstant$ResultType awemeCloudConstant$ResultType2 = AwemeCloudConstant$ResultType.Success;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sid not expired, anonymous = ");
                sb3.append(zOptBoolean);
                String strRelease = StringBuilderCache.release(sb3);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sid", sid);
                C487440IxH.LIZ(awemeCloudConstant$ResultType2, strRelease, null, jSONObject, 4);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sid expired, do request, anonymous = ");
            sb4.append(zOptBoolean);
            BdpLogger.i("AwemeCloudRequester", StringBuilderCache.release(sb4));
            RefreshSidParams refreshSidParams = new RefreshSidParams();
            refreshSidParams.queries = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sid", sid));
            requestRefreshSid(refreshSidParams).map(new ALambdaS36S1110000_11(appId, this, zOptBoolean, 4)).start();
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("refresh task already exist, currentStatus: ");
        sb5.append(LIZJ);
        sb5.append(", currentListenerSize:");
        sb5.append(LIZIZ.size());
        BdpLogger.i("AwemeCloudRequester", StringBuilderCache.release(sb5));
    }

    public final void LIZ(String cloudCode, String cloudAnonymousCode, boolean z) {
        AwemeCloudConstant$RefreshStatus awemeCloudConstant$RefreshStatus;
        Intrinsics.checkNotNullParameter(cloudCode, "cloudCode");
        Intrinsics.checkNotNullParameter(cloudAnonymousCode, "cloudAnonymousCode");
        if (z) {
            if (LIZJ != AwemeCloudConstant$RefreshStatus.RefreshFromInner) {
                BdpLogger.i("AwemeCloudRequester", "inner login, wait for developer login");
                return;
            }
            awemeCloudConstant$RefreshStatus = AwemeCloudConstant$RefreshStatus.LoginFromInner;
        } else {
            awemeCloudConstant$RefreshStatus = AwemeCloudConstant$RefreshStatus.LoginFromDeveloper;
        }
        LIZJ = awemeCloudConstant$RefreshStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cloudCodeToSession start, fromInner = ");
        sb.append(z);
        BdpLogger.i("AwemeCloudRequester", StringBuilderCache.release(sb));
        Cloudcode2sessionParams cloudcode2sessionParams = new Cloudcode2sessionParams();
        cloudcode2sessionParams.queries = MapsKt__MapsKt.mapOf(TuplesKt.to("cloud_code", cloudCode), TuplesKt.to("cloud_acode", cloudAnonymousCode));
        requestCloudcode2session(cloudcode2sessionParams).map(new ALambdaS36S1110000_11(z, this, cloudCode, 3)).start();
    }

    public final Chain<NetResult<GetPreSignedUrlModel>> LIZJ(String envId, String cloudPath, AwemeCloudConstant$Action action, String sid) {
        Intrinsics.checkNotNullParameter(envId, "envId");
        Intrinsics.checkNotNullParameter(cloudPath, "cloudPath");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(sid, "sid");
        GetPreSignedUrlParams getPreSignedUrlParams = new GetPreSignedUrlParams(new GetPreSignedUrlObj(CollectionsKt__CollectionsJVMKt.listOf(cloudPath), action.name()));
        getPreSignedUrlParams.headers = MapsKt__MapsKt.mapOf(TuplesKt.to("X-TT-ENVID", envId), TuplesKt.to("X-TT-SID", sid));
        return requestGetPreSignedUrl(getPreSignedUrlParams);
    }
}
