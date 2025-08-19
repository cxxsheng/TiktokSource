package com.bytedance.android.xr.impl.jsb;

import X.AbstractC1814990xDq;
import X.AbstractC1816710xGc;
import X.C1812620xA1;
import X.C1814240xCd;
import X.C1814420xCv;
import X.C1814770xDU;
import X.C1816600xGR;
import X.C1817110xHG;
import X.C1817510xHu;
import X.C1817880xIV;
import X.C1819500xL7;
import X.C405750Foo;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.event.XrBizType;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.ExternalInitInfo;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xr.xrsdk_api.model.PutVoipRequest;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService;
import com.bytedance.android.xrsdk.api.jsb.JsbRoomState;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrtcJsbServiceImpl implements IXrtcJsbService {
    public static volatile XrtcJsbServiceImpl LIZ;

    public static XrtcJsbServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (XrtcJsbServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrtcJsbServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final long LIZIZ(String roomId) {
        long j;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null) {
            return -1L;
        }
        C1817880xIV c1817880xIV = xrRoomInfoLIZJ.LJIIJ;
        if (c1817880xIV != null) {
            j = c1817880xIV.c;
        } else {
            j = 0;
        }
        return j / 1000;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJI(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null) {
            return false;
        }
        return xrRoomInfoLIZJ.LJIIIZ().LJ();
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null) {
            return 0;
        }
        switch (C1814240xCd.LIZ[xrRoomInfoLIZJ.LJJIL.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 3;
            case 6:
                return 4;
            default:
                return -1;
        }
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJIIIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null) {
            return 0;
        }
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        if (C1812620xA1.LIZ().LIZLLL()) {
            return 2;
        }
        return !xrRoomInfoLIZJ.LJIIIZ().LJFF() ? 1 : 0;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final String LJFF(String uuid) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        Collection<XrRoomInfo> collectionValues = C1817110xHG.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((XrRoomInfo) obj).LJI.isKefuCallV2()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1817880xIV c1817880xIV = ((XrRoomInfo) next).LJIIJ;
                if (c1817880xIV != null) {
                    str = c1817880xIV.a;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        XrRoomInfo xrRoomInfo = (XrRoomInfo) next;
        if (xrRoomInfo == null && (xrRoomInfo = (XrRoomInfo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) == null) {
            return null;
        }
        return xrRoomInfo.LJIIZILJ();
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJIIL(String roomId) {
        List<ServerRoomParticipant> listLJIILL;
        Object next;
        Integer externalPEventType;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null || (listLJIILL = xrRoomInfoLIZJ.LJIILL()) == null) {
            return 0;
        }
        Iterator<T> it = listLJIILL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ServerRoomParticipant) next).getP_type() == ParticipantType.SYSTEM.getValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) next;
        if (serverRoomParticipant == null || (externalPEventType = serverRoomParticipant.getExternalPEventType()) == null) {
            return 0;
        }
        return externalPEventType.intValue();
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJIIJJI(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        EventBusWrapper.post(new C405750Foo(z));
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LIZLLL(String roomId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null) {
            return false;
        }
        xrRoomInfoLIZJ.LJIIIZ().LJIIJ(1, "jsb_switch_mic", z);
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final int LJII(int i, String roomId) throws JSONException {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        if (C1812620xA1.LIZ().LIZLLL()) {
            return 2;
        }
        boolean z = true;
        if (i > 1) {
            return 2;
        }
        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
        if (i != 0) {
            z = false;
        }
        c1814770xDU.LJJ(z);
        return i;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJIIIIZZ(String roomId, String url) {
        String strLJIIZILJ;
        C1817880xIV c1817880xIV;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(url, "url");
        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
        XrRoomInfo xrRoomInfo = c1814770xDU.c;
        if (xrRoomInfo != null) {
            strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        if (Intrinsics.areEqual(strLJIIZILJ, roomId)) {
            XrRoomInfo xrRoomInfo2 = c1814770xDU.c;
            if (xrRoomInfo2 != null && (c1817880xIV = xrRoomInfo2.LJIIJ) != null) {
                c1817880xIV.b = url;
            }
            XrFusionTextureViewController xrFusionTextureViewController = c1814770xDU.f7370m;
            if (xrFusionTextureViewController != null) {
                xrFusionTextureViewController.LIZLLL();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final boolean LJIIJ(String roomId, JsbRoomState targetState) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(roomId);
        if (xrRoomInfoLIZJ == null) {
            EventBusWrapper.post(new C1819500xL7());
            return false;
        }
        AbstractC1814990xDq abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ;
        if (abstractC1814990xDq == null) {
            return false;
        }
        int i = C1814240xCd.LIZIZ[targetState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                iXRLiveCore.stopInteract();
            }
            AbstractC1814990xDq abstractC1814990xDq2 = xrRoomInfoLIZJ.LJJIIZ;
            if (abstractC1814990xDq2 != null && abstractC1814990xDq2.LJIIIZ()) {
                return abstractC1814990xDq.LIZIZ(new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "jsb_end_2", "jsb_end_2", 3));
            }
            return abstractC1814990xDq.LJIIZILJ(true, null);
        }
        return abstractC1814990xDq.LIZIZ(new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "jsb_end", "jsb_end", 3));
    }

    @Override // com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService
    public final void LIZJ(final AwemeCallExtraParam awemeCallExtraParam, final Function2 function2) throws JSONException {
        final String uuid;
        ExternalInitInfo externalInitInfo;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo = C1814770xDU.f3758Y.c;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isKefuCallV2()) {
            return;
        }
        final VoipRoomCore voipRoomCore = C1817510xHu.LIZLLL;
        voipRoomCore.getClass();
        AwemeCallExtraParam.CustomerCallParams customerCallParams = awemeCallExtraParam.getCustomerCallParams();
        String extra = null;
        if (customerCallParams != null && (uuid = customerCallParams.getUuid()) != null && uuid.length() != 0 && C1817880xIV.d.containsKey(uuid)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("r:voip_entrance", "0");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            final XrBizType xrBizType = XrBizType.KEFU_2;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            int value = VoipType.VOIP_TYPE_VIDEO.getValue();
            long jLIZJ = XrUserManager.LIZJ();
            InitState initState = new InitState(0, 0);
            if (awemeCallExtraParam.getBizId() != null && awemeCallExtraParam.getCustomerCallParams() != null) {
                Integer bizId = awemeCallExtraParam.getBizId();
                Intrinsics.checkNotNull(bizId);
                int iIntValue = bizId.intValue();
                AwemeCallExtraParam.CustomerCallParams customerCallParams2 = awemeCallExtraParam.getCustomerCallParams();
                if (customerCallParams2 != null) {
                    extra = customerCallParams2.getExtra();
                }
                externalInitInfo = new ExternalInitInfo(iIntValue, extra);
            } else {
                externalInitInfo = null;
            }
            PutVoipRequest putVoipRequest = new PutVoipRequest(string, value, Long.valueOf(jLIZJ), null, null, 1, initState, null, externalInitInfo, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, null, null);
            voipRoomCore.LJIILLIIL();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C1816600xGR.LIZJ(putVoipRequest, new AbstractC1816710xGc<ResultData<VoipInfoV2>>() { // from class: X.0xHv
                @Override // X.AbstractC1816710xGc
                public final C1816720xGd LIZ() {
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    return new C1816720xGd("put", null, jCurrentTimeMillis, "caller", UGCMonitor.TYPE_VIDEO, "personal", "caller", null, 130);
                }

                @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    super.onError(errorData, list);
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                    String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(CallType.Call_TYPE_1V1.getValue()));
                    XrRtcMonitorHelper.LJJIJIIJIL(xrBizType, null, null, Integer.valueOf(iCurrentTimeMillis), "0", String.valueOf(errorData.LIZ), strLJI, "audio", "caller", null, 1, 59406);
                    EventBusWrapper.post(new C1819500xL7());
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "");
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:127:0x025d A[PHI: r15
                  0x025d: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v8 java.lang.String), (r15v8 java.lang.String) binds: [B:97:0x019a, B:99:0x019e, B:101:0x01a4] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:129:0x0261 A[PHI: r15 r17
                  0x0261: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v7 java.lang.String), (r15v7 java.lang.String), (r15v7 java.lang.String) binds: [B:127:0x025d, B:104:0x01aa, B:106:0x01b0, B:108:0x01b8] A[DONT_GENERATE, DONT_INLINE]
                  0x0261: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v4 java.lang.String), (r17v4 java.lang.String), (r17v4 java.lang.String) binds: [B:127:0x025d, B:104:0x01aa, B:106:0x01b0, B:108:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x019c A[PHI: r15
                  0x019c: PHI (r15v8 java.lang.String) = (r15v0 java.lang.String), (r15v9 java.lang.String) binds: [B:97:0x019a, B:95:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.Object r27, java.util.List r28) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 625
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1817520xHv.onSuccess(java.lang.Object, java.util.List):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true, false, 6);
                }
            });
        }
    }
}
