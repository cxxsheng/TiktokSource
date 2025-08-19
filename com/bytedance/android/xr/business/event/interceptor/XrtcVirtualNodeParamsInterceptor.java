package com.bytedance.android.xr.business.event.interceptor;

import X.C1816900xGv;
import X.C1817110xHG;
import X.InterfaceC1818630xJi;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrtcVirtualNodeParamsInterceptor implements InterfaceC1818630xJi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(78));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CallBusinessType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CallBusinessType[] $VALUES;
        public static final CallBusinessType AV_CALL;
        public static final CallBusinessType CUSTOMER_SERVICE_CALL;
        public static final CallBusinessType SECURITY_CALL;
        public final int value;

        public static EnumEntries<CallBusinessType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CallBusinessType[] values() {
            return (CallBusinessType[]) $VALUES.clone();
        }

        static {
            CallBusinessType callBusinessType = new CallBusinessType("AV_CALL", 0, 0);
            AV_CALL = callBusinessType;
            CallBusinessType callBusinessType2 = new CallBusinessType("SECURITY_CALL", 1, 1);
            SECURITY_CALL = callBusinessType2;
            CallBusinessType callBusinessType3 = new CallBusinessType("CUSTOMER_SERVICE_CALL", 2, 2);
            CUSTOMER_SERVICE_CALL = callBusinessType3;
            CallBusinessType[] callBusinessTypeArr = {callBusinessType, callBusinessType2, callBusinessType3};
            $VALUES = callBusinessTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(callBusinessTypeArr);
        }

        public static CallBusinessType valueOf(String str) {
            return (CallBusinessType) Enum.valueOf(CallBusinessType.class, str);
        }

        public CallBusinessType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC1818630xJi
    public final void LIZ(String key, JSONObject params, XrRoomInfo xrRoomInfo) throws JSONException {
        boolean z;
        boolean z2;
        int value;
        Integer callType;
        C1816900xGv roomMetaData;
        String strLJIILLIIL;
        InitState initState;
        C1816900xGv roomMetaData2;
        EBizInfo eBizInfoLJFF;
        C1816900xGv roomMetaData3;
        EBizInfo eBizInfoLJFF2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(params, "params");
        int i = 1;
        if (StringsKt__StringsJVMKt.startsWith(key, "virtual", true)) {
            String strOptString = params.optString("room_id");
            XrFeedShareSceneManager.a.getClass();
            params.put("is_feed_share", XrFeedShareSceneManager.LJIILLIIL() ? 1 : 0);
            Object value2 = this.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            params.put("device_score", Float.valueOf(((IXrConfigFetchApi) value2).LJJIJIIJIL()));
            String str = ProfileManager.VERSION;
            params.put("is_rtc_capture", ProfileManager.VERSION);
            Integer numLJIILJJIL = XrHostInquireUtils.LIZ().LJIILJJIL();
            if (numLJIILJJIL != null) {
                params.put("scene_type", numLJIILJJIL.intValue());
            }
            if (xrRoomInfo == null) {
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                xrRoomInfo = C1817110xHG.LIZJ(strOptString);
                if (xrRoomInfo == null) {
                    return;
                }
            }
            ServerRoom serverRoom = xrRoomInfo.LIZJ;
            if (serverRoom != null && (roomMetaData3 = serverRoom.getRoomMetaData()) != null && (eBizInfoLJFF2 = roomMetaData3.LJFF()) != null && eBizInfoLJFF2.getEbiz_type() == CallBusinessType.SECURITY_CALL.getValue()) {
                z = true;
            } else {
                z = false;
            }
            ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
            if (serverRoom2 != null && (roomMetaData2 = serverRoom2.getRoomMetaData()) != null && (eBizInfoLJFF = roomMetaData2.LJFF()) != null && eBizInfoLJFF.getEbiz_type() == CallBusinessType.CUSTOMER_SERVICE_CALL.getValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                params.put("business_type", CallBusinessType.SECURITY_CALL.getValue());
            } else if (z2) {
                params.put("business_type", CallBusinessType.CUSTOMER_SERVICE_CALL.getValue());
            } else {
                params.put("business_type", CallBusinessType.AV_CALL.getValue());
            }
            if (!xrRoomInfo.LJI.getEnableZoom()) {
                str = "0";
            }
            params.put("support_float_window", str);
            ServerRoom serverRoom3 = xrRoomInfo.LIZJ;
            if (serverRoom3 != null && (initState = serverRoom3.getInitState()) != null) {
                params.put("entrance_type", initState.getEntrance_type());
            }
            ServerRoom serverRoom4 = xrRoomInfo.LIZJ;
            if (serverRoom4 != null && (roomMetaData = serverRoom4.getRoomMetaData()) != null && (strLJIILLIIL = roomMetaData.LJIILLIIL()) != null) {
                params.put("voip_entrance_type", strLJIILLIIL);
            }
            params.put("source", xrRoomInfo.LJI.getSource());
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            String strLJII = XrRtcMonitorHelper.LJII(xrRoomInfo.LIZJ);
            if (strLJII != null) {
                params.put("rtc_media_type", strLJII);
            }
            ServerRoom serverRoom5 = xrRoomInfo.LIZJ;
            if (serverRoom5 != null && (callType = serverRoom5.getCallType()) != null) {
                value = callType.intValue();
            } else {
                value = CallType.Call_TYPE_NOT_USED.getValue();
            }
            params.put("chat_type", XrRtcMonitorHelper.LJI(Integer.valueOf(value)));
            params.put("voip_state", xrRoomInfo.LJJIL.getValue());
            params.put("call_state", xrRoomInfo.LJJIL.getValue());
            if (!xrRoomInfo.LJJIIZ() && !xrRoomInfo.LJI.isPreJoinRoom()) {
                i = 0;
            }
            params.put("pre_join_room", i);
        }
    }
}
