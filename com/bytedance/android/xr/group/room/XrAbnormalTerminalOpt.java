package com.bytedance.android.xr.group.room;

import X.C1442905e4;
import X.C1814430xCw;
import X.C1814930xDk;
import X.C1822560xQ3;
import X.C500380Jd3;
import X.InterfaceC1813980xCD;
import X.InterfaceC1821030xNa;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.ab.XrAbnormalTerminalOptDebugExp;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.XrAbnormalTerminalInfoContent;
import com.bytedance.android.xr.xrsdk_api.model.XrAbnormalTerminalOptType;
import com.bytedance.android.xr.xrsdk_api.model.XrAbnormalTerminalType;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ClickNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public final class XrAbnormalTerminalOpt implements InterfaceC1813980xCD, InterfaceC1821030xNa {
    public final XrRoomInfo a;
    public final Lazy b;
    public boolean c;
    public boolean d;
    public boolean e;

    @Override // X.InterfaceC1821030xNa
    public final void LIZ() {
        LJI("on_system_phone_receive", "");
        if (this.c) {
            return;
        }
        this.c = true;
        XRLiveCoreController.a.getClass();
        LJII(XRLiveCoreController.d, XrAbnormalTerminalOptType.INTERRUPT_START.getOptInt(), XrAbnormalTerminalType.SYSTEM_CALL.getType());
        LJIIIIZZ(true, false);
    }

    @Override // X.InterfaceC1821030xNa
    public final void LIZIZ() {
        LJI("on_system_phone_call", "");
        if (this.c) {
            return;
        }
        this.c = true;
        XRLiveCoreController.a.getClass();
        LJII(XRLiveCoreController.d, XrAbnormalTerminalOptType.INTERRUPT_START.getOptInt(), XrAbnormalTerminalType.SYSTEM_CALL.getType());
        LJIIIIZZ(true, false);
    }

    @Override // X.InterfaceC1821030xNa
    public final void onIdle() {
        LJI("on_system_phone_idle", "");
        this.c = false;
        XRLiveCoreController.a.getClass();
        LJII(XRLiveCoreController.d, XrAbnormalTerminalOptType.INTERRUPT_END.getOptInt(), XrAbnormalTerminalType.SYSTEM_CALL.getType());
        LIZJ(true);
    }

    public XrAbnormalTerminalOpt(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.a = roomInfo;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(154));
    }

    public static void LIZJ(boolean z) {
        int i;
        Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (z) {
            i = 10065;
        } else {
            i = 10066;
        }
        notificationManager.cancel(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSelf->");
        sb.append(z);
        LJI("cancel_notification", StringBuilderCache.release(sb));
    }

    public static ClickNoticePiece LIZLLL(Context context, Map map) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.__res_0x7f11bb5e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new ClickNoticePiece(string, 41, "xr_abnormal_terminal", map, true);
    }

    public static void LJI(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_name", str);
        eventMapBuilderNewBuilder.appendParam("data", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("XrAbnormalTerminalOpt", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.group.room.XrAbnormalTerminalOpt", "com.bytedance.android.xr.group.room.XrAbnormalTerminalOpt", "sendDebugEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        if (((Boolean) XrAbnormalTerminalOptDebugExp.LIZ.getValue()).booleanValue() && XrDebugUtils.LIZ()) {
            XrToast xrToast = XrToast.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("->data:");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, strRelease, toastType, null);
        }
    }

    public static void LJIIIIZZ(boolean z, boolean z2) {
        String str;
        int i;
        int i2;
        String stringAppName = AppContextManager.INSTANCE.getStringAppName();
        if (z) {
            str = "xrtc_channel_system_abnormal_self";
            i = 10065;
        } else {
            str = "xrtc_channel_system_abnormal_other";
            i = 10066;
        }
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        if (z) {
            if (z2) {
                i2 = R.string.__res_0x7f11b9c4;
            } else {
                i2 = R.string.__res_0x7f11b9c3;
            }
        } else if (z2) {
            i2 = R.string.__res_0x7f11b9c2;
        } else {
            i2 = R.string.__res_0x7f11b9c1;
        }
        if (XQContextImpl.LJIIIIZZ().isAppForeground()) {
            XrToast.LIZLLL(XrToast.a, null, i2, ToastType.TYPE_NORMAL, null, 9);
        }
        String string = contextSecurity.getResources().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        NotificationCompat.Builder builder = new NotificationCompat.Builder(contextSecurity);
        Object systemService = contextSecurity.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            if (notificationManager.getNotificationChannel(str) != null) {
                notificationManager.deleteNotificationChannel(str);
            }
            notificationManager.createNotificationChannel(new NotificationChannel(str, stringAppName, 4));
            builder.setChannelId(str);
        }
        builder.setTicker(stringAppName);
        builder.setContentTitle(stringAppName);
        builder.setContentText(string);
        builder.setAutoCancel(false);
        builder.setWhen(System.currentTimeMillis());
        builder.setOngoing(true);
        builder.setVisibility(1);
        builder.setSmallIcon(R.drawable.__res_0x7f08019b);
        Intent intent = new Intent();
        intent.setAction("rtc_notify_receiver_action");
        builder.setContentIntent(PendingIntent.getBroadcast(contextSecurity, 1, intent, 201326592));
        notificationManager.notify(i, builder.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSelf->");
        sb.append(z);
        LJI("update_notification", StringBuilderCache.release(sb));
    }

    public final void LJII(IXRLiveCore iXRLiveCore, int i, int i2) {
        String strLJIIZILJ;
        ServerRoomParticipant serverRoomParticipantLJFF;
        if (iXRLiveCore != null && (strLJIIZILJ = this.a.LJIIZILJ()) != null && this.a.LJIILJJIL() <= 2 && (serverRoomParticipantLJFF = this.a.LJFF()) != null) {
            long userImUid = serverRoomParticipantLJFF.getUserImUid();
            String strLJIIIZ = GsonUtil.LJIIIZ(new XrAbnormalTerminalInfoContent(i, i2));
            XrMsgModel xrMsgModel = new XrMsgModel(C500380Jd3.LIZ(), Integer.valueOf(XrMsgType.ABNORMAL_TERMINAL_SYNC.getValue()), strLJIIIZ, null);
            LJI("send_rtm_msg", strLJIIIZ);
            iXRLiveCore.getMessageAbility().sendRTMMessage(String.valueOf(userImUid), strLJIIZILJ, null, xrMsgModel);
        }
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        C1814430xCw c1814430xCw;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState == RoomState.CALLING || toState == RoomState.RINGING) {
            XrRtcLogger.LIZ.LJI("XrAbnormalTerminalOpt", "addTelephonyStatusListener");
        }
        if (toState == RoomState.ONTHECALL) {
            this.e = true;
        }
        RoomState.Companion.getClass();
        if (!C1814930xDk.LIZIZ(toState)) {
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("XrAbnormalTerminalOpt", "removeTelephonyStatusListener");
        this.c = false;
        this.d = false;
        LIZJ(true);
        LIZJ(false);
        if ((obj instanceof C1814430xCw) && (c1814430xCw = (C1814430xCw) obj) != null) {
            if (this.e || Intrinsics.areEqual(c1814430xCw.LIZJ, "202")) {
                XQContext xQContext = XQContext.INSTANCE;
                Context contextSecurity = xQContext.getContextSecurity();
                if (Intrinsics.areEqual(c1814430xCw.LIZJ, "307")) {
                    XrToast xrToast = XrToast.a;
                    String string = contextSecurity.getString(R.string.__res_0x7f11b9bd);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ToastType toastType = ToastType.TYPE_SHOW_GLOBAL;
                    xrToast.getClass();
                    XrToast.LIZJ(null, string, toastType, null);
                    return;
                }
                Context contextSecurity2 = xQContext.getContextSecurity();
                XrRoomInfo xrRoomInfo = this.a;
                String str = c1814430xCw.LIZJ;
                ServerRoom serverRoom = xrRoomInfo.LIZJ;
                if (serverRoom != null) {
                    Integer callType = serverRoom.getCallType();
                    int value = CallType.Call_TYPE_MULT.getValue();
                    if (callType != null && callType.intValue() == value) {
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrTerminalOptExp", "sendAbnormalTerminalNotice failed -> not single_call", 1);
                        return;
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new XrAbnormalTerminalOpt$sendAbnormalTerminalNotice$1(xrRoomInfo, this, str, contextSecurity2, null), 2, null);
            }
        }
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }
}
