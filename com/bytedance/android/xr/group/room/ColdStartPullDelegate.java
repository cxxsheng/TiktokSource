package com.bytedance.android.xr.group.room;

import X.AbstractC1816440xGB;
import X.C1817280xHX;
import X.C1822560xQ3;
import android.util.Pair;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.group.room.ColdStartPullDelegate;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.AggregatedCommonResult;
import com.bytedance.android.xr.xrsdk_api.model.ColdStartAggregatedResponseV2;
import com.bytedance.android.xr.xrsdk_api.model.MissCallResponse;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ColdStartPullDelegate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(150));

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0xGD] */
    public static void LIZ(RoomUpdateReason reason) {
        final String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ColdStartPullDelegate", "pullAllMsg", 1);
        final ALambdaS1021S0100000_36 aLambdaS1021S0100000_36 = new ALambdaS1021S0100000_36(reason, 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pullAllRoomInfo, enableAggregatePull=true, reason=");
        sb.append(reason);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ColdStartPullDelegate", StringBuilderCache.release(sb), 1);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        int i = C1817280xHX.LIZ[reason.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = null;
            } else {
                str = "pull_reconnect";
            }
        } else {
            str = "pull_cl";
        }
        ?? r5 = new AbstractC1816440xGB<AggregatedCommonResult<ColdStartAggregatedResponseV2>>() { // from class: X.0xGD
            @Override // X.AbstractC1816440xGB
            public final C1816450xGC LIZ() {
                return new C1816450xGC("/room/core/pull/v1/", jCurrentTimeMillis, str);
            }

            @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("coldStartAggregatedPull errorData ");
                sb2.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ColdStartPullDelegate", StringBuilderCache.release(sb2), 1);
                aLambdaS1021S0100000_36.invoke(null, Boolean.FALSE, Integer.valueOf(errorData.LIZ));
            }

            @Override // X.AbstractC1816440xGB, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) {
                List<VoipInfoV2> data;
                ColdStartAggregatedResponseV2 coldStartAggregatedResponseV2;
                ResultData<MissCallResponse> missCalls;
                MissCallResponse data2;
                ColdStartAggregatedResponseV2 coldStartAggregatedResponseV22;
                ResultData<List<VoipInfoV2>> roomInfo;
                AggregatedCommonResult aggregatedCommonResult = (AggregatedCommonResult) obj;
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("coldStartAggregatedPull onSuccess ");
                sb2.append(aggregatedCommonResult);
                List<VoipMissCallInfo> missCalls2 = null;
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ColdStartPullDelegate", StringBuilderCache.release(sb2), 1);
                super.onSuccess(aggregatedCommonResult, list);
                Function3<List<VoipInfoV2>, Boolean, Integer, Unit> function3 = aLambdaS1021S0100000_36;
                if (aggregatedCommonResult != null && (coldStartAggregatedResponseV22 = (ColdStartAggregatedResponseV2) aggregatedCommonResult.getData()) != null && (roomInfo = coldStartAggregatedResponseV22.getRoomInfo()) != null) {
                    data = roomInfo.getData();
                } else {
                    data = null;
                }
                function3.invoke(data, Boolean.TRUE, null);
                Lazy lazy = ColdStartPullDelegate.LIZ;
                if (aggregatedCommonResult != null && (coldStartAggregatedResponseV2 = (ColdStartAggregatedResponseV2) aggregatedCommonResult.getData()) != null && (missCalls = coldStartAggregatedResponseV2.getMissCalls()) != null && (data2 = missCalls.getData()) != null) {
                    missCalls2 = data2.getMissCalls();
                }
                ((C1819780xLZ) ColdStartPullDelegate.LIZ.getValue()).onColdStartPullMissCalls(missCalls2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false);
            }
        };
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", "coldStartAggregatedPullV2", null, 4);
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.xr.business.network.XrApiManager$coldStartAggregatedPullV2$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString()), new XQNameValuePair((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LIZIZ(RtcConfig.LJIIL, listMutableListOf, r5, new TypeToken<AggregatedCommonResult<ColdStartAggregatedResponseV2>>() { // from class: X.0xGE
        }.getType());
    }
}
