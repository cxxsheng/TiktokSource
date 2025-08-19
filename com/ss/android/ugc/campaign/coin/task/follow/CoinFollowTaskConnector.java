package com.ss.android.ugc.campaign.coin.task.follow;

import X.C1039703vE;
import X.C1102850ehE;
import X.C779450Ub6;
import X.C779460Ub7;
import X.InterfaceC1102830ehC;
import X.InterfaceC1106530enA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.incentive.x.UGColdStartApiManager;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CoinFollowTaskConnector implements InterfaceC1102830ehC {
    @Override // X.InterfaceC1102830ehC
    public final void LIZ(C1102850ehE c1102850ehE, Function1<? super CoinReplaceTaskData, Unit> onSuccess, final boolean z, Function1<? super Exception, Unit> onFailed) throws ExecutionException, InterruptedException {
        boolean z2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            CampaignLogger.INSTANCE.w("CoinFollowTaskConnector", "getShareTask: not login");
            return;
        }
        try {
            if (z) {
                UGColdStartApiManager uGColdStartApiManager = UGColdStartApiManager.LIZ;
                ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25((Function1) onFailed, (Function1<? super PayTributeTokenData, Unit>) onSuccess, (Function1<? super Throwable, Unit>) 67);
                uGColdStartApiManager.getClass();
                UGColdStartApiManager.LIZ(aLambdaS498S0200000_25);
                return;
            }
            String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskConnector$getFollowTask$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !z ? 1 : 0;
                }
            }).second;
            Server.CoinApi coinApi = Server.LIZ;
            Intrinsics.checkNotNull(str3);
            C779460Ub7 c779460Ub7 = new C779460Ub7(null);
            C779450Ub6 c779450Ub6 = new C779450Ub6(null);
            if (c1102850ehE == null) {
                str = null;
            } else {
                str = c1102850ehE.LIZIZ;
            }
            c779450Ub6.LIZ(str);
            c779460Ub7.LIZ(c779450Ub6);
            if (c1102850ehE == null) {
                str2 = null;
            } else {
                str2 = c1102850ehE.LIZ;
            }
            CoinShareTaskResponse coinShareTaskResponse = coinApi.getShareTask(str3, c779460Ub7, str2, null, 0, 0, null, null, null, null).get();
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getShareTask: ");
            sb2.append(coinShareTaskResponse);
            campaignLogger2.d("CoinFollowTaskConnector", StringBuilderCache.release(sb2));
            CoinReplaceTaskData data = coinShareTaskResponse.getData();
            if (data != null) {
                onSuccess.invoke(data);
            } else {
                onFailed.invoke(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.fo.coi14", "gfolta", "java/lang/Exception", ProfileManager.VERSION);
            onFailed.invoke(e);
            CampaignLogger.INSTANCE.e("CoinFollowTaskConnector", "getShareTask: throw = " + e);
        }
    }
}
