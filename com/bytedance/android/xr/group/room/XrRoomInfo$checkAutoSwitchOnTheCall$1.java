package com.bytedance.android.xr.group.room;

import X.AbstractC1814990xDq;
import X.C1814420xCv;
import X.InterfaceC1817460xHp;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.utils.XrSettingUtils;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrRoomInfo$checkAutoSwitchOnTheCall$1 extends Lambda implements Function1<ServerRoom, Unit> {
    public final /* synthetic */ long $realUid;
    public final /* synthetic */ XrRoomInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRoomInfo$checkAutoSwitchOnTheCall$1(long j, XrRoomInfo xrRoomInfo) {
        super(1);
        this.$realUid = j;
        this.this$0 = xrRoomInfo;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ServerRoom serverRoom) throws JSONException {
        Integer numValueOf;
        String str;
        int value;
        ServerRoom it = serverRoom;
        Intrinsics.checkNotNullParameter(it, "it");
        ServerRoomParticipant participantInfo = it.getParticipantInfo(Long.valueOf(this.$realUid));
        if (participantInfo == null || (!participantInfo.isAccepted() && !participantInfo.isOnTheCall())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAutoSwitchOnTheCall uid=");
            sb.append(this.$realUid);
            sb.append(" status=");
            if (participantInfo != null) {
                numValueOf = Integer.valueOf(participantInfo.getStatus());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            Logger.d("XrRoomInfo", StringBuilderCache.release(sb));
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            long j = this.$realUid;
            JSONObject jSONObject = new JSONObject();
            String roomId = it.getRoomId();
            String str2 = "";
            if (roomId == null) {
                roomId = "";
            }
            String strLJII = XrRtcMonitorHelper.LJII(it);
            if (strLJII != null) {
                str2 = strLJII;
            }
            if (XrUserManager.LIZLLL(it.getFromImUid())) {
                str = "caller";
            } else {
                str = "callee";
            }
            String strLJI = XrRtcMonitorHelper.LJI(it.getCallType());
            ServerRoomParticipant participantInfo2 = it.getParticipantInfo(Long.valueOf(j));
            if (participantInfo2 != null) {
                value = participantInfo2.getStatus();
            } else {
                value = VoipStatus.VOIP_STATUS_NOT_USED.getValue();
            }
            try {
                jSONObject.put("room_id", roomId);
                jSONObject.put("rtc_media_type", str2);
                jSONObject.put("rtc_user_role", str);
                jSONObject.put("chat_type", strLJI);
                jSONObject.put("server_voip_status_code", value);
                jSONObject.put("to_im_uid", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1ser1sta1erwhfirfam1", "org/json/JSONException", ProfileManager.VERSION);
            }
            xrRtcMonitorHelper.getClass();
            XrRtcMonitorHelper.LJJJI("video_call_dev_server_state_error_when_first_fame", jSONObject, null, null);
            Lazy lazy = XrSettingUtils.LIZ;
            IXrConfigFetchApi iXrConfigFetchApiLJJJJI = XrConfigFetchImpl.LJJJJI();
            Intrinsics.checkNotNullExpressionValue(iXrConfigFetchApiLJJJJI, "getService(...)");
            InterfaceC1817460xHp interfaceC1817460xHpLJIIZILJ = iXrConfigFetchApiLJJJJI.LJIIZILJ();
            if (interfaceC1817460xHpLJIIZILJ != null && interfaceC1817460xHpLJIIZILJ.LIZIZ()) {
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "311", "checkAutoSwitchOnTheCall", 7);
                AbstractC1814990xDq abstractC1814990xDq = this.this$0.LJJIIZ;
                if (abstractC1814990xDq != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
