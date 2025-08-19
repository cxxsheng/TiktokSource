package kotlin.jvm.internal;

import X.AbstractC1817700xID;
import X.C1815600xEp;
import X.C1817210xHQ;
import X.C1817220xHR;
import X.C1817510xHu;
import X.C1818070xIo;
import X.C1818730xJs;
import X.C1820500xMj;
import X.C1822560xQ3;
import X.C1829600xbP;
import X.C1838840xqJ;
import X.C1838960xqV;
import X.InterfaceC1811550x8I;
import X.InterfaceC1811570x8K;
import X.InterfaceC1811610x8O;
import X.InterfaceC1815330xEO;
import X.InterfaceC1817310xHa;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.anim.RecyclerViewItemAnimatorV1;
import com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings;
import com.bytedance.android.xr.business.effect.panel.view.XrSwitchButton;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.JoinRoomStatus;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS93S0210000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        ((XrSwitchButton) aLambdaS93S0210000_36.l1).f = aLambdaS93S0210000_36.z2;
        Function0 function0 = (Function0) aLambdaS93S0210000_36.l0;
        if (function0 != null) {
            function0.invoke();
        }
        C1818730xJs c1818730xJs = ((XrSwitchButton) aLambdaS93S0210000_36.l1).g;
        if (c1818730xJs != null) {
            c1818730xJs.LIZ(aLambdaS93S0210000_36.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        int i;
        InterfaceC1811610x8O interfaceC1811610x8OLIZ;
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = ((AvCallViewDelegate) aLambdaS93S0210000_36.l1).LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LIZLLL();
        }
        AvCallPanelContainer avCallPanelContainer = ((AvCallViewDelegate) aLambdaS93S0210000_36.l1).A;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        if (aLambdaS93S0210000_36.z2) {
            i = 1;
        } else {
            i = 2;
        }
        avCallPanelContainer.LJJIJIL(i);
        InterfaceC1811570x8K interfaceC1811570x8K = ((AvCallViewDelegate) aLambdaS93S0210000_36.l1).I;
        if (interfaceC1811570x8K != null && (interfaceC1811610x8OLIZ = interfaceC1811570x8K.LIZ()) != null) {
            interfaceC1811610x8OLIZ.LIZ((Effect) aLambdaS93S0210000_36.l0, aLambdaS93S0210000_36.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        IMInternalProxy.get().getConversationService().LJIJI((Context) aLambdaS93S0210000_36.l0, 4, CSBBoxInfoSetting.LIZIZ(), null, new ALambdaS147S0110000_36(aLambdaS93S0210000_36.z2, (CSBBoxSessionInteract) aLambdaS93S0210000_36.l1, 18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        List listMutableListOf;
        ContactParams.Builder builder = (ContactParams.Builder) aLambdaS93S0210000_36.l1;
        if (aLambdaS93S0210000_36.z2) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C1838960xqV.LIZIZ(C1838840xqJ.LIZIZ.create(), new CreateGroupParams(), null, (ChatEnterParams) aLambdaS93S0210000_36.l0, false, null, 24));
        } else {
            listMutableListOf = null;
        }
        builder.LIZ(new EntranceParams(listMutableListOf, null, false, 6, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行Add动画(isNeedAnim=");
        sb.append(aLambdaS93S0210000_36.z2);
        sb.append(")    ");
        sb.append(C1829600xbP.LIZIZ((RecyclerView.ViewHolder) aLambdaS93S0210000_36.l0));
        sb.append("  ");
        RecyclerViewItemAnimatorV1 recyclerViewItemAnimatorV1 = (RecyclerViewItemAnimatorV1) aLambdaS93S0210000_36.l1;
        View view = ((RecyclerView.ViewHolder) aLambdaS93S0210000_36.l0).itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        recyclerViewItemAnimatorV1.getClass();
        sb.append(RecyclerViewItemAnimatorV1.LJI(view));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行Move动画(isNeedAnim=");
        sb.append(aLambdaS93S0210000_36.z2);
        sb.append(")  ");
        sb.append(C1829600xbP.LIZIZ((RecyclerView.ViewHolder) aLambdaS93S0210000_36.l0));
        sb.append("  ");
        RecyclerViewItemAnimatorV1 recyclerViewItemAnimatorV1 = (RecyclerViewItemAnimatorV1) aLambdaS93S0210000_36.l1;
        View view = ((RecyclerView.ViewHolder) aLambdaS93S0210000_36.l0).itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        recyclerViewItemAnimatorV1.getClass();
        sb.append(RecyclerViewItemAnimatorV1.LJI(view));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S0210000_36 aLambdaS93S0210000_36) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行Remove动画(isNeedAnim=");
        sb.append(aLambdaS93S0210000_36.z2);
        sb.append(")     ");
        sb.append(C1829600xbP.LIZIZ((RecyclerView.ViewHolder) aLambdaS93S0210000_36.l0));
        sb.append("  ");
        RecyclerViewItemAnimatorV1 recyclerViewItemAnimatorV1 = (RecyclerViewItemAnimatorV1) aLambdaS93S0210000_36.l1;
        View view = ((RecyclerView.ViewHolder) aLambdaS93S0210000_36.l0).itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        recyclerViewItemAnimatorV1.getClass();
        sb.append(RecyclerViewItemAnimatorV1.LJI(view));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS93S0210000_36 aLambdaS93S0210000_36) throws JSONException {
        boolean z;
        String strLJJJIL;
        String str;
        AbstractC1817700xID abstractC1817700xIDLIZIZ;
        C1817220xHR c1817220xHR;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        XrEvnModel xrEvnModel5;
        XrEvnModel xrEvnModel6;
        C1817220xHR c1817220xHR2;
        C1817210xHQ c1817210xHQ;
        XrEvnModel xrEvnModel7;
        String str3 = "";
        ((XrRoomInfo) aLambdaS93S0210000_36.l0).LJI.setMemberCount(0);
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        Intrinsics.checkNotNull(iXRLiveCore);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str4 = XRLiveCoreController.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" # try to joinRoom, current livecore = ");
        sb.append(iXRLiveCore);
        sb.append(", joinRoomStatus=");
        XRLiveCoreController.a.getClass();
        sb.append(XRLiveCoreController.f7367m);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str4, StringBuilderCache.release(sb), 1);
        boolean z2 = aLambdaS93S0210000_36.z2;
        XRLiveCoreController.n = z2;
        ((XrRoomInfo) aLambdaS93S0210000_36.l0).LJI.setPreJoinRoom(z2);
        C1818070xIo c1818070xIoLIZJ = XRLiveCoreController.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" joinRoom, callId, rtcExtraInfo=");
        sb2.append(((XrRoomInfo) aLambdaS93S0210000_36.l0).LJJJIL());
        sb2.append(", livecore_param=");
        sb2.append(((InterfaceC1817310xHa) aLambdaS93S0210000_36.l1).liveCoreParam());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str4, StringBuilderCache.release(sb2), 1);
        Long fromImUid = ((InterfaceC1817310xHa) aLambdaS93S0210000_36.l1).getFromImUid();
        long jLIZJ = XrUserManager.LIZJ();
        if (fromImUid != null && fromImUid.longValue() == jLIZJ) {
            z = true;
        } else {
            z = false;
        }
        ((InterfaceC1817310xHa) aLambdaS93S0210000_36.l1).getVoipType();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" joinRoom, getRoomInfo, 1.avCallInfo.voipInfo?.individual?.live_core_param=");
        sb3.append(((InterfaceC1817310xHa) aLambdaS93S0210000_36.l1).liveCoreParam());
        sb3.append(",\n3. interactConfig=");
        sb3.append(c1818070xIoLIZJ);
        sb3.append(", \n4.rtc_ext_info=");
        XrRoomInfo xrRoomInfo = (XrRoomInfo) aLambdaS93S0210000_36.l0;
        if (xrRoomInfo != null) {
            strLJJJIL = xrRoomInfo.LJJJIL();
        } else {
            strLJJJIL = null;
        }
        sb3.append(strLJJJIL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str4, StringBuilderCache.release(sb3), 1);
        XrRoomInfo xrRoomInfo2 = (XrRoomInfo) aLambdaS93S0210000_36.l0;
        if (xrRoomInfo2 != null && (xrEvnModel7 = xrRoomInfo2.LJI) != null) {
            xrEvnModel7.setStartJoinRoomTime(SystemClock.elapsedRealtime());
        }
        XrRoomInfo xrRoomInfo3 = (XrRoomInfo) aLambdaS93S0210000_36.l0;
        if (xrRoomInfo3 != null && (c1817210xHQ = xrRoomInfo3.LJIIJJI) != null) {
            C1817210xHQ.LIZ(c1817210xHQ, "start_join_room", null, null, 6);
        }
        XrRoomInfo xrRoomInfo4 = XRLiveCoreController.e;
        if (xrRoomInfo4 != null && (c1817220xHR2 = xrRoomInfo4.LJJIIZI) != null) {
            C1817220xHR.LJ(c1817220xHR2, "self_join_room", 9998);
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRoomInfo roomInfo = (XrRoomInfo) aLambdaS93S0210000_36.l0;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        ServerRoom serverRoom = roomInfo.LIZJ;
        if (serverRoom != null) {
            String roomId = serverRoom.getRoomId();
            String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(XrUserManager.LIZLLL(serverRoom.getFromImUid()));
            String strLJII = XrRtcMonitorHelper.LJII(serverRoom);
            String source = roomInfo.LJI.getSource();
            String strLJI = XrRtcMonitorHelper.LJI(serverRoom.getCallType());
            String strLJJJIL2 = roomInfo.LJJJIL();
            if (roomInfo.LJI.getShowByWsPullTimeout()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            if (roomId != null) {
                try {
                    jSONObject.put("room_id", roomId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1pre1joro", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (source != null) {
                jSONObject.put("source", source);
            }
            if (strLJJJIL2 != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, strLJJJIL2);
            }
            jSONObject.put("ws_pull_time_out", str2);
            jSONObject.put("rtc_user_role", strLJIIIIZZ);
            jSONObject2.put("rtc_user_role", strLJIIIIZZ);
            if (strLJII != null) {
                jSONObject.put("rtc_media_type", strLJII);
                jSONObject2.put("rtc_media_type", strLJII);
            }
            jSONObject.put("chat_type", strLJI);
            jSONObject2.put("chat_type", strLJI);
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ2 != null && (xrEvnModel6 = xrRoomInfoLIZJ2.LJI) != null) {
                    numValueOf = Integer.valueOf(xrEvnModel6.getSelfUp());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("self_up", numValueOf);
                XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ3 != null && (xrEvnModel5 = xrRoomInfoLIZJ3.LJI) != null) {
                    numValueOf2 = Integer.valueOf(xrEvnModel5.getSelfUp());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("self_down", numValueOf2);
                XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ4 != null && (xrEvnModel4 = xrRoomInfoLIZJ4.LJI) != null) {
                    numValueOf3 = Integer.valueOf(xrEvnModel4.getOtherUp());
                } else {
                    numValueOf3 = null;
                }
                jSONObject.put("other_up", numValueOf3);
                XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ5 != null && (xrEvnModel3 = xrRoomInfoLIZJ5.LJI) != null) {
                    numValueOf4 = Integer.valueOf(xrEvnModel3.getOtherDown());
                } else {
                    numValueOf4 = null;
                }
                jSONObject.put("other_down", numValueOf4);
            }
            xrRtcMonitorHelper.getClass();
            XrRtcMonitorHelper.LJJJI("video_call_dev_pre_join_room", jSONObject, jSONObject2, null);
        }
        XrRoomInfo xrRoomInfo5 = (XrRoomInfo) aLambdaS93S0210000_36.l0;
        if (xrRoomInfo5 != null && (xrEvnModel2 = xrRoomInfo5.LJI) != null) {
            xrEvnModel2.setPreJoinRoom(SystemClock.elapsedRealtime());
        }
        try {
            XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
            JoinRoomStatus joinRoomStatus = JoinRoomStatus.JOINING;
            xRLiveCoreController.getClass();
            XRLiveCoreController.LJIIJJI(joinRoomStatus);
            XrRoomInfo xrRoomInfo6 = (XrRoomInfo) aLambdaS93S0210000_36.l0;
            if (xrRoomInfo6.LIZ == RoomRole.CALLEE && aLambdaS93S0210000_36.z2) {
                xrRoomInfo6.LJI.getHasClickAccept();
            }
            C1820500xMj c1820500xMjLIZ = C1820500xMj.LJ.LIZ();
            ((XrRoomInfo) aLambdaS93S0210000_36.l0).LJIIIZ().LIZLLL();
            Intrinsics.areEqual(((InterfaceC1817310xHa) aLambdaS93S0210000_36.l1).isGroup(), Boolean.TRUE);
            c1820500xMjLIZ.getClass();
            String strLJJJIL3 = ((XrRoomInfo) aLambdaS93S0210000_36.l0).LJJJIL();
            if (strLJJJIL3 == null) {
                strLJJJIL3 = "";
            }
            iXRLiveCore.startInteractOld(c1818070xIoLIZJ, strLJJJIL3, (NeptuneCoreSettings) ((XrRoomInfo) aLambdaS93S0210000_36.l0).LJJIII.getValue(), AFLambdaS334S0000000_36.get$arr$(95));
            C1815600xEp c1815600xEp = C1815600xEp.a;
            IXrRTCMsgAbility messageAbility = iXRLiveCore.getMessageAbility();
            C1815600xEp.b = messageAbility;
            if (messageAbility != null) {
                messageAbility.addMessageObservable(c1815600xEp);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.man.x.XRLiveCoreController$joinRoom$joinRoomTask$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            String str5 = XRLiveCoreController.b;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" joinRoom, startInteract, isPreJoin=");
            sb4.append(aLambdaS93S0210000_36.z2);
            sb4.append(", caught exception, detail=");
            sb4.append(Log.getStackTraceString(e2));
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, str5, StringBuilderCache.release(sb4), 1);
            XRLiveCoreController xRLiveCoreController2 = XRLiveCoreController.a;
            JoinRoomStatus joinRoomStatus2 = JoinRoomStatus.INIT;
            xRLiveCoreController2.getClass();
            XRLiveCoreController.LJIIJJI(joinRoomStatus2);
            XrRoomInfo xrRoomInfo7 = XRLiveCoreController.e;
            if (xrRoomInfo7 != null && (xrEvnModel = xrRoomInfo7.LJI) != null) {
                xrEvnModel.setJoinRoomStatus(joinRoomStatus2);
            }
            ExceptionMonitor.ensureNotReachHere(e2, "join room failed!");
            if (!z) {
                if (aLambdaS93S0210000_36.z2) {
                    str = "rtc_stage_ringing";
                } else {
                    str = "rtc_stage_accept";
                }
            } else {
                str = null;
            }
            XrRoomInfo xrRoomInfo8 = XRLiveCoreController.e;
            if (xrRoomInfo8 != null && (c1817220xHR = xrRoomInfo8.LJJIIZI) != null) {
                C1817220xHR.LJ(c1817220xHR, "self_join_room", 1);
            }
            XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJI((XrRoomInfo) aLambdaS93S0210000_36.l0, (int) XRLiveCoreController.LIZ(), "0", str, -20000, null, null, 992);
            XrRoomInfo xrRoomInfo9 = (XrRoomInfo) aLambdaS93S0210000_36.l0;
            int iLIZ = (int) XRLiveCoreController.LIZ();
            String message = e2.getMessage();
            if (message != null) {
                str3 = message;
            }
            xrRtcMonitorHelper2.LJJIFFI(xrRoomInfo9, false, iLIZ, "try_to_join_room_exception", str3);
            InterfaceC1815330xEO interfaceC1815330xEO = ((XrRoomInfo) aLambdaS93S0210000_36.l0).LJJIJL;
            if (interfaceC1815330xEO != null && (abstractC1817700xIDLIZIZ = interfaceC1815330xEO.LIZIZ("join_rtc")) != null) {
                abstractC1817700xIDLIZIZ.LIZ(1, null);
            }
        }
        Pair<Boolean, Boolean> pair = XRLiveCoreController.u;
        if (pair != null && pair.getFirst().booleanValue()) {
            XRLiveCoreController xRLiveCoreController3 = XRLiveCoreController.a;
            Pair<Boolean, Boolean> pair2 = XRLiveCoreController.u;
            Intrinsics.checkNotNull(pair2);
            boolean zBooleanValue = pair2.getSecond().booleanValue();
            xRLiveCoreController3.getClass();
            XRLiveCoreController.LJIIL(zBooleanValue);
            XRLiveCoreController.u = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0210000_36(Context context, boolean z, CSBBoxSessionInteract cSBBoxSessionInteract, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.z2 = z;
        this.l1 = cSBBoxSessionInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0210000_36(RecyclerViewItemAnimatorV1 recyclerViewItemAnimatorV1, boolean z, RecyclerView.ViewHolder viewHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = recyclerViewItemAnimatorV1;
        this.z2 = z;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0210000_36(XrRoomInfo xrRoomInfo, boolean z, InterfaceC1817310xHa interfaceC1817310xHa, int i) {
        super(0);
        this.$t = i;
        this.l0 = xrRoomInfo;
        this.z2 = z;
        this.l1 = interfaceC1817310xHa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0210000_36(ContactParams.Builder builder, boolean z, ChatEnterParams chatEnterParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = builder;
        this.z2 = z;
        this.l0 = chatEnterParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0210000_36(AvCallViewDelegate avCallViewDelegate, boolean z, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = avCallViewDelegate;
        this.z2 = z;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0210000_36(XrSwitchButton xrSwitchButton, XrSwitchButton xrSwitchButton2, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = xrSwitchButton;
        this.z2 = xrSwitchButton2;
        this.l0 = z;
    }
}
