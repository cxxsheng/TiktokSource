package com.bytedance.android.xr.business.entrance;

import X.AbstractC1814990xDq;
import X.C1811240x7n;
import X.C1811500x8D;
import X.C1814420xCv;
import X.C1814480xD1;
import X.C1814770xDU;
import X.C1822560xQ3;
import X.C810710VkQ;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.incoming.MultiRingManager;
import com.bytedance.android.xr.business.incoming.SingleRingManager;
import com.bytedance.android.xr.business.incoming.XrtcRingManagerProxy;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrtcLaunchHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Intent intent, String str) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterCallPage: from = ");
        sb.append(str);
        xrRtcLogger.LJI("XrtcLaunchHelper", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(XQContext.INSTANCE.getContextSecurity(), intent);
    }

    public static void LIZIZ(Intent intent, XrRoomInfo xrRoomInfo, boolean z) {
        if (xrRoomInfo != null && intent != null) {
            if (!xrRoomInfo.LJI.getEnableZoom()) {
                LIZ(intent, "disableZoom.");
                return;
            }
            if (xrRoomInfo.LJJIIZ() && xrRoomInfo.LJ()) {
                XrFeedShareSceneManager.a.getClass();
                if (XrFeedShareSceneManager.LJJIIJ() && XrFeedShareSceneManager.LJIILLIIL()) {
                    LIZJ(xrRoomInfo, intent, true, z, "isFeedShareFloatWindow");
                    return;
                }
            }
            LIZ(intent, "not isAudioCallAutoFloatWindow");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preCheckError: roomInfo ->");
        sb.append(xrRoomInfo);
        sb.append(", intent ->");
        sb.append(intent);
        LIZ(intent, StringBuilderCache.release(sb));
    }

    public static void LIZJ(XrRoomInfo roomInfo, Intent intent, boolean z, boolean z2, String from) {
        Long lValueOf;
        String callId;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(from, "from");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterFloatingWindow: from = ");
        sb.append(from);
        xrRtcLogger.LJI("XrtcLaunchHelper", StringBuilderCache.release(sb));
        String stringExtra = intent.getStringExtra("con_id");
        boolean booleanExtra = intent.getBooleanExtra("from_debug_page", false);
        long longExtra = intent.getLongExtra("start_call_millis", Long.MAX_VALUE);
        boolean booleanExtra2 = intent.getBooleanExtra("av_call_is_auto_accept", false);
        if (booleanExtra2) {
            C1814480xD1.LIZ.LIZ(roomInfo.LJIIZILJ(), "xrtcLaunchHelper");
        }
        if (intent.getBooleanExtra("av_call_is_click_accept", false)) {
            C1814480xD1.LIZ.LIZIZ(roomInfo.LJIIZILJ(), "xrtcLaunchHelper");
        }
        int intExtra = intent.getIntExtra("online_dot", -1);
        String stringExtra2 = intent.getStringExtra("online_status");
        ServerRoom serverRoom = roomInfo.LIZJ;
        String roomId = null;
        if (serverRoom != null && (callId = serverRoom.getCallId()) != null) {
            lValueOf = Long.valueOf(C810710VkQ.LIZ(callId));
        } else {
            lValueOf = null;
        }
        C1811500x8D c1811500x8D = new C1811500x8D(lValueOf, stringExtra, Integer.valueOf(intExtra), stringExtra2, booleanExtra, Long.valueOf(longExtra), booleanExtra2, roomInfo.LJIILLIIL);
        roomInfo.LJI.setAutoAccept(booleanExtra2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkEnterCallPage, initAndShowFloatWindow, enterData=");
        sb2.append(c1811500x8D);
        xrRtcLogger.LJI("XrtcLaunchHelper", StringBuilderCache.release(sb2));
        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
        if (c1814770xDU.LJJIJIIJI(c1811500x8D, z, z2, AFLambdaS334S0000000_36.get$arr$(75))) {
            c1814770xDU.LJJIIJ(!z);
            Lazy<XrtcRingManagerProxy> lazy = XrtcRingManagerProxy.LIZJ;
            XrtcRingManagerProxy xrtcRingManagerProxyLIZ = C1811240x7n.LIZ();
            ServerRoom serverRoom2 = roomInfo.LIZJ;
            if (serverRoom2 != null) {
                roomId = serverRoom2.getRoomId();
            }
            MultiRingManager multiRingManager = xrtcRingManagerProxyLIZ.LIZIZ.get(roomId);
            if (multiRingManager != null) {
                multiRingManager.LIZJ(roomId);
            }
            SingleRingManager singleRingManager = xrtcRingManagerProxyLIZ.LIZ.get(roomId);
            if (singleRingManager != null) {
                singleRingManager.LIZJ(roomId);
                return;
            }
            return;
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrtcLaunchHelper", "checkEnterCallPage, initAndShowFloatWindow fail", 1);
        if (roomInfo.LIZ == RoomRole.CALLER) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "305", "init_window_failed", 3);
            AbstractC1814990xDq abstractC1814990xDq = roomInfo.LJJIIZ;
            if (abstractC1814990xDq == null) {
                return;
            }
            abstractC1814990xDq.LIZIZ(c1814420xCv);
            return;
        }
        C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "305", "init_window_failed", 3);
        AbstractC1814990xDq abstractC1814990xDq2 = roomInfo.LJJIIZ;
        if (abstractC1814990xDq2 == null) {
            return;
        }
        abstractC1814990xDq2.LIZIZ(c1814420xCv2);
    }
}
