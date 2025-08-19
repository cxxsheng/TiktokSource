package com.bytedance.android.xr.business.manager.ring;

import X.AbstractC1814990xDq;
import X.C1814420xCv;
import X.C1816900xGv;
import X.C1817110xHG;
import X.C1822560xQ3;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class XrBackgroundNotificationClickReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZ(Context context, Intent intent) throws JSONException {
        boolean z;
        String roomId;
        Integer callType;
        C1816900xGv roomMetaData;
        BizInfo bizInfoLIZJ;
        ItemSharingParam item_sharing;
        Integer version;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if (context != null && intent != null) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("room_id");
            if (stringExtra != null) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XrNotificationClickReceiver, onReceive, action=");
                sb.append(action);
                sb.append(", roomId=");
                sb.append(stringExtra);
                xrRtcLogger.LJI("XrBackgroundNotificationClickReceiver", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(context.getPackageName());
                sb2.append(".decline_call");
                if (Intrinsics.areEqual(action, StringBuilderCache.release(sb2))) {
                    ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                    XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(stringExtra);
                    if (xrRoomInfoLIZJ != null) {
                        RoomState roomState = xrRoomInfoLIZJ.LJJIL;
                        ServerRoom serverRoom = xrRoomInfoLIZJ.LIZJ;
                        int i = 1;
                        if (serverRoom != null && serverRoom.isGroup().booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("XrBackgroundNotificationClickReceiver, onClickRefuse, roomId=");
                        sb3.append(stringExtra);
                        sb3.append(", isGroupCall=");
                        sb3.append(z);
                        String source = null;
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "liukeang", StringBuilderCache.release(sb3), 1);
                        C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "200", "click_refuse_back_notification", 3);
                        AbstractC1814990xDq abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ;
                        if (abstractC1814990xDq != null) {
                            abstractC1814990xDq.LIZIZ(c1814420xCv);
                        }
                        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                        ServerRoom serverRoom2 = xrRoomInfoLIZJ.LIZJ;
                        if (serverRoom2 != null) {
                            roomId = serverRoom2.getRoomId();
                        } else {
                            roomId = null;
                        }
                        ServerRoom serverRoom3 = xrRoomInfoLIZJ.LIZJ;
                        if (serverRoom3 != null) {
                            callType = serverRoom3.getCallType();
                        } else {
                            callType = null;
                        }
                        String strLJI = XrRtcMonitorHelper.LJI(callType);
                        XrEvnModel xrEvnModel = xrRoomInfoLIZJ.LJI;
                        if (xrEvnModel != null) {
                            source = xrEvnModel.getSource();
                        }
                        String strLJII = XrRtcMonitorHelper.LJII(xrRoomInfoLIZJ.LIZJ);
                        ServerRoom serverRoom4 = xrRoomInfoLIZJ.LIZJ;
                        if (serverRoom4 == null || (roomMetaData = serverRoom4.getRoomMetaData()) == null || (bizInfoLIZJ = roomMetaData.LIZJ()) == null || (item_sharing = bizInfoLIZJ.getItem_sharing()) == null || (version = item_sharing.getVersion()) == null || version.intValue() <= 0) {
                            i = 0;
                        }
                        XrRtcMonitorHelper.LJIJJLI(roomId, strLJI, source, strLJII, Integer.valueOf(i), roomState.getValue(), "top_banner", 2);
                    }
                }
            }
        }
    }
}
