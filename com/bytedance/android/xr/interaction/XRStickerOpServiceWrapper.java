package com.bytedance.android.xr.interaction;

import X.AbstractC1816510xGI;
import X.C1822560xQ3;
import X.C1822740xQL;
import X.InterfaceC1822720xQJ;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.interaction.model.DataMessgae;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.interaction.model.ReplyMessage;
import com.bytedance.android.xr.interaction.model.ReplyRequest;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrStickerPanelAddFavoriteAndSearchTabExpr;
import com.bytedance.android.xrsdk.api.model.ws.OpWsPSM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS44S0200100_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRStickerOpServiceWrapper {
    public static final XRStickerOpServiceWrapper LIZ = new XRStickerOpServiceWrapper();

    public static void LIZIZ(long j, long j2, String effectId, String resourceId, String panel, List toUserIds, int i, Long l) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(toUserIds, "toUserIds");
        final DataMessgae dataMessgae = new DataMessgae(i, panel, resourceId, effectId, l);
        int value = XRStickerBusinessMethod.SELF.getValue();
        String json = GsonProtectorUtils.toJson(new Gson(), dataMessgae);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        OperationRequest operationRequest = new OperationRequest(j2, j, 1, value, toUserIds, json);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<InterfaceC1822720xQJ> arrayList = XROpService.LIZ;
        XROpService.LIZ(operationRequest, new Function2<Boolean, OperationRequest, Unit>() { // from class: com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper$reportStickerUse$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, OperationRequest operationRequest2) {
                boolean zBooleanValue = bool.booleanValue();
                OperationRequest request = operationRequest2;
                Intrinsics.checkNotNullParameter(request, "request");
                C1822740xQL.LIZ(request, dataMessgae, jCurrentTimeMillis, zBooleanValue);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(long j, long j2, String effectId, String resourceId, String panel, List toUserIds, int i, final Function2 function2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(toUserIds, "toUserIds");
        final DataMessgae dataMessgae = new DataMessgae(i, panel, resourceId, effectId, null);
        int value = XRStickerBusinessMethod.OTHER.getValue();
        String json = GsonProtectorUtils.toJson(new Gson(), dataMessgae);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        OperationRequest operationRequest = new OperationRequest(j2, j, 1, value, toUserIds, json);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<InterfaceC1822720xQJ> arrayList = XROpService.LIZ;
        XROpService.LIZ(operationRequest, new Function2<Boolean, OperationRequest, Unit>() { // from class: com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper$requestStickerUse$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, OperationRequest operationRequest2) {
                boolean zBooleanValue = bool.booleanValue();
                OperationRequest request = operationRequest2;
                Intrinsics.checkNotNullParameter(request, "request");
                C1822740xQL.LIZ(request, dataMessgae, jCurrentTimeMillis, zBooleanValue);
                Function2<Boolean, OperationRequest, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.valueOf(zBooleanValue), request);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(XRStickerOpServiceWrapper xRStickerOpServiceWrapper, long j, long j2, long j3, long j4, int i, Integer num, String str, int i2) {
        Boolean bool;
        String str2;
        String str3 = str;
        Integer num2 = num;
        if ((i2 & 32) != 0) {
            num2 = null;
        }
        if ((i2 & 64) != 0) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        if ((i2 & 128) != 0) {
            str3 = null;
        }
        if (XrStickerPanelAddFavoriteAndSearchTabExpr.LIZ()) {
            str2 = "default";
        } else {
            str2 = "dxlens";
        }
        ReplyMessage replyMessage = new ReplyMessage(num2, Boolean.valueOf(Intrinsics.areEqual(bool, Boolean.TRUE)), Boolean.valueOf(Intrinsics.areEqual(str3, str2)));
        String json = GsonProtectorUtils.toJson(new Gson(), replyMessage);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        ReplyRequest replyRequest = new ReplyRequest(j2, j, j4, i, j3, json);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<InterfaceC1822720xQJ> arrayList = XROpService.LIZ;
        final ALambdaS44S0200100_36 aLambdaS44S0200100_36 = new ALambdaS44S0200100_36(replyRequest, replyMessage, jCurrentTimeMillis, 0);
        AbstractC1816510xGI<ResultData<Object>> abstractC1816510xGI = new AbstractC1816510xGI<ResultData<Object>>() { // from class: X.0xGK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(false);
            }

            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) {
                Function1<Boolean, Unit> function1 = aLambdaS44S0200100_36;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            }

            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                Function1<Boolean, Unit> function1 = aLambdaS44S0200100_36;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            }
        };
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reply ");
        sb.append(replyRequest);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
        int i3 = OpWsPSM.LIZLLL;
        OpWsPSM.WsRequestMethod wsRequestMethod = OpWsPSM.WsRequestMethod.REPLY;
        if (XrWsHttpMixManager.LIZ(i3, wsRequestMethod.getMETHOD())) {
            XrWsHttpMixManager.LIZ.LJIIJ(replyRequest, i3, wsRequestMethod.getMETHOD(), abstractC1816510xGI, true);
        } else {
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIILIIL, "/maya/interaction/reply/v1/", new ArrayList(), replyRequest, abstractC1816510xGI, new TypeToken<ResultData<Object>>() { // from class: X.0xQV
            }.getType(), false, 192);
        }
    }
}
