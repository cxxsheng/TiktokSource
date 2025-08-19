package com.bytedance.android.xr.business.incoming;

import X.AbstractC1812260x9R;
import X.AbstractC1814990xDq;
import X.AbstractC1818560xJb;
import X.AbstractC1820110xM6;
import X.C1811500x8D;
import X.C1814420xCv;
import X.C1814480xD1;
import X.C1817200xHP;
import X.C1817220xHR;
import X.C1817500xHt;
import X.C1818020xIj;
import X.C1818210xJ2;
import X.C1818670xJm;
import X.C1819770xLY;
import X.C1819790xLa;
import X.C1819860xLh;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1823620xRl;
import X.InterfaceC438830H2o;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.api.IXrDouyinApi;
import com.bytedance.android.xr.business.ab.XrEnableToneRingExp;
import com.bytedance.android.xr.business.entrance.XrtcLaunchHelper;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.incoming.MultiRingManager;
import com.bytedance.android.xr.business.manager.XrNotificationUtils;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager;
import com.bytedance.android.xr.business.manager.ring.XrBaseRingManager$onRinging$shouldContinue$1;
import com.bytedance.android.xr.business.manager.xr.JoinRoomStatus;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.pull.ScreenLockUtils;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.common.notification.XrCommonNotificationChecker;
import com.bytedance.android.xr.common.notification.XrNotificationRequestAbandonReason;
import com.bytedance.android.xr.common.notification.XrNotificationRequestManager;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class MultiRingManager extends XrBaseRingManager {
    public AbstractC1820110xM6 LJIJI;
    public C1819860xLh LJIJJ;
    public String LJIJJLI;
    public final Lazy LJIJ = LazyKt__LazyJVMKt.lazy((MultiRingManager$xrDouyinApi$2) new Function0<C1819790xLa>() { // from class: com.bytedance.android.xr.business.incoming.MultiRingManager$xrDouyinApi$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1819790xLa invoke() {
            return C1819790xLa.LIZ;
        }
    });
    public final Lazy LJIL = LazyKt__LazyJVMKt.lazy((MultiRingManager$audioManager$2) new Function0<AudioManager>() { // from class: com.bytedance.android.xr.business.incoming.MultiRingManager$audioManager$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AudioManager invoke() {
            Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return (AudioManager) systemService;
        }
    });

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final boolean LJFF() {
        return false;
    }

    static {
        new Object() { // from class: X.0xJy
        };
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LJIIIZ() {
        Uri uriLJIJI;
        super.LJIIIZ();
        LIZ(true, XrBaseRingManager.RingEndReason.REFUSE, "200");
        XrRoomInfo xrRoomInfo = this.LJFF;
        if (xrRoomInfo != null && (uriLJIJI = xrRoomInfo.LJIJI()) != null) {
            new C1819770xLY();
            C1819770xLY.LIZ(uriLJIJI);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LIZLLL(long j) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" dismissIncomingNotification ");
        sb.append(XQContextImpl.LJIIIIZZ().getCurrentActivity());
        sb.append(' ');
        sb.append(this.LJIJI);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
        super.LIZLLL(j);
        C1819860xLh c1819860xLh = this.LJIJJ;
        if (c1819860xLh != null) {
            XrNotificationRequestManager.LIZ.LJIIIIZZ(c1819860xLh);
            this.LJIJJ = null;
        }
        final AbstractC1820110xM6 abstractC1820110xM6 = this.LJIJI;
        if (abstractC1820110xM6 != null) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                abstractC1820110xM6.LIZIZ(true);
            } else {
                TimonTransmit.android_view_View_post(abstractC1820110xM6.LIZJ(), new Runnable() { // from class: X.0xJQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC1820110xM6.LIZIZ(true);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LJIILJJIL(boolean z, boolean z2) {
        String callId;
        ServerRoom serverRoom;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopRinging, isEnd = ");
        sb.append(z);
        sb.append(", remindMode = ");
        sb.append(this.LIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
        AbstractC1820110xM6 abstractC1820110xM6 = this.LJIJI;
        if (abstractC1820110xM6 != null) {
            abstractC1820110xM6.LJIL();
        }
        int i = C1818210xJ2.LIZJ[this.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
                    XrRoomInfo xrRoomInfo = this.LJFF;
                    if (xrRoomInfo == null || (serverRoom = xrRoomInfo.LIZJ) == null || (callId = serverRoom.getCallId()) == null) {
                        callId = "";
                    }
                    XrNotificationUtils.LIZ(xrNotificationUtils, 500L, callId, 4);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZLLL(0L);
            }
        }
        if (z2 || (XrEnableToneRingExp.LIZ() && z)) {
            AVNoticeManager.LJIIIIZZ("multi stopRinging");
        }
        LJIIJJI(z);
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LJI(Object obj, Intent intent) {
        String strLJIIZILJ;
        XrEvnModel xrEvnModel;
        boolean z;
        XrEvnModel xrEvnModel2;
        AbstractC1814990xDq abstractC1814990xDq;
        C1817220xHR c1817220xHR;
        XrEvnModel xrEvnModel3;
        XrEvnModel xrEvnModel4;
        super.LJI(obj, intent);
        try {
            Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
            if (LIZIZ()) {
                return;
            }
            if (NetworkUtils.isNetworkAvailable(contextSecurity)) {
                XrRoomInfo xrRoomInfo = this.LJFF;
                if (xrRoomInfo != null && (xrEvnModel4 = xrRoomInfo.LJI) != null) {
                    xrEvnModel4.setHasClickAccept(true);
                }
                XrRoomInfo xrRoomInfo2 = this.LJFF;
                if (xrRoomInfo2 != null && (xrEvnModel3 = xrRoomInfo2.LJI) != null) {
                    xrEvnModel3.setMobParams(new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.INNER_PUSH.getValue(), null, null));
                }
                XrRoomInfo xrRoomInfo3 = this.LJFF;
                C1814480xD1 c1814480xD1 = C1814480xD1.LIZ;
                if (xrRoomInfo3 != null) {
                    strLJIIZILJ = xrRoomInfo3.LJIIZILJ();
                } else {
                    strLJIIZILJ = null;
                }
                c1814480xD1.LIZIZ(strLJIIZILJ, "onAcceptClick");
                XrRoomInfo xrRoomInfo4 = this.LJFF;
                if (xrRoomInfo4 != null && (c1817220xHR = xrRoomInfo4.LJJIIZI) != null) {
                    C1817220xHR.LJ(c1817220xHR, "click_accept", 0);
                }
                LJIILLIIL();
                XRLiveCoreController.a.getClass();
                if (XRLiveCoreController.f7367m != JoinRoomStatus.TRYING && XRLiveCoreController.f7367m != JoinRoomStatus.JOINING && XRLiveCoreController.f7367m != JoinRoomStatus.JOINED && !XRLiveCoreController.LIZLLL()) {
                    C1818020xIj.LIZIZ.LIZIZ(this.LJFF);
                }
                XrRoomInfo xrRoomInfo5 = this.LJFF;
                if (xrRoomInfo5 != null && (abstractC1814990xDq = xrRoomInfo5.LJJIIZ) != null) {
                    abstractC1814990xDq.LJIILIIL(obj, true, true, null);
                }
                XrRoomInfo xrRoomInfo6 = this.LJFF;
                if (xrRoomInfo6 != null && (xrEvnModel2 = xrRoomInfo6.LJI) != null) {
                    xrEvnModel2.setClickAcceptTime(SystemClock.elapsedRealtime());
                }
                XrRoomInfo xrRoomInfo7 = this.LJFF;
                if (xrRoomInfo7 != null && (xrEvnModel = xrRoomInfo7.LJI) != null) {
                    if (xrEvnModel.getEnableZoom() && XrAppEnvImpl.LIZ().LJII()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xrEvnModel.setEnableZoom(z);
                }
                if (intent != null) {
                    XrFeedShareSceneManager.a.getClass();
                    intent.putExtra("feed_share_room", XrFeedShareSceneManager.LJJI());
                    intent.putExtra("av_call_is_auto_accept", true);
                }
                if (!(contextSecurity instanceof Activity) && intent != null) {
                    intent.addFlags(268435456);
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiRingManager, onAccept, intent=");
                sb.append(intent);
                sb.append(", roomInfo=");
                sb.append(this.LJFF);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
                XrtcLaunchHelper.LIZIZ(intent, this.LJFF, false);
                LJIILJJIL(false, true);
                return;
            }
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb05, ToastType.TYPE_NORMAL, null, 9);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.bu.inc2.mul39", "oacc3cl", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(true, XrBaseRingManager.RingEndReason.PROCESS_FAILED, GeckoXAdapter.INVALID_BUCKET_ID);
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("accept exception ");
            sb2.append(th);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "MultRingManager", StringBuilderCache.release(sb2), 1);
            ExceptionMonitor.ensureNotReachHere(th);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LJII(Object obj, Intent intent) {
        String strLJIIZILJ;
        XrEvnModel xrEvnModel;
        boolean z;
        AbstractC1814990xDq abstractC1814990xDq;
        C1817220xHR c1817220xHR;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        ServerRoomParticipant serverRoomParticipantLJIIJ;
        ServerRoomParticipant serverRoomParticipantLJIIJ2;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Map<String, String> extras;
        XrEvnModel xrEvnModel4;
        super.LJII(obj, intent);
        try {
            Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
            if (LIZIZ()) {
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(contextSecurity)) {
                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb05, ToastType.TYPE_NORMAL, null, 9);
                return;
            }
            XrRoomInfo xrRoomInfo = this.LJFF;
            if (xrRoomInfo != null && (xrEvnModel4 = xrRoomInfo.LJI) != null) {
                xrEvnModel4.setMobParams(new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.INNER_PUSH.getValue(), null, null));
            }
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL()) {
                XrRoomInfo xrRoomInfo2 = this.LJFF;
                if (xrRoomInfo2 != null && (serverRoomParticipantLJIIJ = xrRoomInfo2.LJIIJ()) != null && !serverRoomParticipantLJIIJ.isCameraOff()) {
                    XrRoomInfo xrRoomInfo3 = this.LJFF;
                    if (xrRoomInfo3 != null) {
                        xrRoomInfo3.LJJJJJL(false);
                    }
                    XrRoomInfo xrRoomInfo4 = this.LJFF;
                    if (xrRoomInfo4 != null) {
                        serverRoomParticipantLJIIJ2 = xrRoomInfo4.LJIIJ();
                    } else {
                        serverRoomParticipantLJIIJ2 = null;
                    }
                    if ((serverRoomParticipantLJIIJ2 instanceof ServerRoomParticipant) && serverRoomParticipantLJIIJ2 != null && (extras = serverRoomParticipantLJIIJ2.getExtras()) != null) {
                        extras.put("camera_off", ProfileManager.VERSION);
                    }
                    XrRoomInfo xrRoomInfo5 = this.LJFF;
                    if (xrRoomInfo5 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo5.LJIIIZ()) != null) {
                        xrCollectDeviceManagerLJIIIZ.LJIIIZ(0, "", false);
                    }
                }
                XrRoomInfo xrRoomInfo6 = this.LJFF;
                if (xrRoomInfo6 != null && (xrEvnModel3 = xrRoomInfo6.LJI) != null) {
                    xrEvnModel3.setHasClickAccept(true);
                }
                XrRoomInfo xrRoomInfo7 = this.LJFF;
                if (xrRoomInfo7 != null && (xrEvnModel2 = xrRoomInfo7.LJI) != null) {
                    xrEvnModel2.setClickAcceptTime(SystemClock.elapsedRealtime());
                }
                C1814480xD1 c1814480xD1 = C1814480xD1.LIZ;
                XrRoomInfo xrRoomInfo8 = this.LJFF;
                if (xrRoomInfo8 != null) {
                    strLJIIZILJ = xrRoomInfo8.LJIIZILJ();
                } else {
                    strLJIIZILJ = null;
                }
                c1814480xD1.LIZIZ(strLJIIZILJ, "onBlankSpaceClick");
                XrRoomInfo xrRoomInfo9 = this.LJFF;
                if (xrRoomInfo9 != null && (c1817220xHR = xrRoomInfo9.LJJIIZI) != null) {
                    C1817220xHR.LJ(c1817220xHR, "click_accept", 0);
                }
                XrRoomInfo xrRoomInfo10 = this.LJFF;
                if (xrRoomInfo10 != null && (abstractC1814990xDq = xrRoomInfo10.LJJIIZ) != null) {
                    abstractC1814990xDq.LJIILIIL(obj, true, true, null);
                }
                XrRoomInfo xrRoomInfo11 = this.LJFF;
                if (xrRoomInfo11 != null && (xrEvnModel = xrRoomInfo11.LJI) != null) {
                    if (xrEvnModel.getEnableZoom() && XrAppEnvImpl.LIZ().LJII()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xrEvnModel.setEnableZoom(z);
                }
            }
            if (intent != null) {
                intent.putExtra("feed_share_room", XrFeedShareSceneManager.LJJI());
            }
            if (!(contextSecurity instanceof Activity) && intent != null) {
                intent.addFlags(268435456);
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiRingManager, onClickPush, intent=");
            sb.append(intent);
            sb.append(", roomInfo=");
            sb.append(this.LJFF);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
            XrtcLaunchHelper.LIZIZ(intent, this.LJFF, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.bu.inc2.mul39", "obla1spa2cl", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(true, XrBaseRingManager.RingEndReason.PROCESS_FAILED, GeckoXAdapter.INVALID_BUCKET_ID);
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("accept exception ");
            sb2.append(th);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "MultRingManager", StringBuilderCache.release(sb2), 1);
            ExceptionMonitor.ensureNotReachHere(th);
        }
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LIZ(boolean z, XrBaseRingManager.RingEndReason bizEndReason, String applogDevEndReason) {
        int value;
        AbstractC1814990xDq abstractC1814990xDq;
        Intrinsics.checkNotNullParameter(bizEndReason, "bizEndReason");
        Intrinsics.checkNotNullParameter(applogDevEndReason, "applogDevEndReason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callEnd, shouldReportStatus = ");
        sb.append(z);
        sb.append(", endReason = ");
        sb.append(bizEndReason);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo = this.LJFF;
        if (xrRoomInfo != null && xrRoomInfo.LIZJ != null) {
            switch (C1818210xJ2.LIZIZ[bizEndReason.ordinal()]) {
                case 1:
                    value = VoipStatus.CANCELLED.getValue();
                    break;
                case 2:
                    value = VoipStatus.REFUSED.getValue();
                    break;
                case 3:
                    value = VoipStatus.UNAVAILABLE.getValue();
                    break;
                case 4:
                    value = VoipStatus.REFUSED.getValue();
                    break;
                case 5:
                    value = VoipStatus.UNAVAILABLE.getValue();
                    break;
                case 6:
                    value = VoipStatus.OCCUPIED.getValue();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            C1814420xCv c1814420xCv = new C1814420xCv(z, null, Integer.valueOf(value), applogDevEndReason, "ringing", 2);
            XrRoomInfo xrRoomInfo2 = this.LJFF;
            if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
    }

    public final void LJIIZILJ(final Context context, final C1811500x8D c1811500x8D, final Intent intent, final Function0<Unit> function0) {
        long jLongValue;
        String fromSecUid;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        Long fromImUid;
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        this.LIZIZ = true;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", "startRinging", 1);
        XrRoomInfo xrRoomInfo = this.LJFF;
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null && (fromImUid = serverRoom2.getFromImUid()) != null) {
            jLongValue = fromImUid.longValue();
        } else {
            jLongValue = -1;
        }
        XrRoomInfo xrRoomInfo2 = this.LJFF;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
            fromSecUid = serverRoom.getFromSecUid();
        } else {
            fromSecUid = null;
        }
        XrUserManager.LJI(jLongValue, fromSecUid, new AbstractC1812260x9R() { // from class: X.0xIt
            @Override // X.AbstractC1812260x9R, X.InterfaceC1818620xJh
            public final void onFail(String str) {
                super.onFail(str);
                C1817200xHP.LIZ(this.LJFF, Boolean.FALSE, null, XrRtcMonitorHelper.AbandonShowOccupyReason.USER_INFO_ERROR.getValue(), null, 20);
                this.LIZ(true, XrBaseRingManager.RingEndReason.PROCESS_FAILED, GeckoXAdapter.INVALID_BUCKET_ID);
                XQContextImpl.LJIIIIZZ().isDebugMode();
            }

            @Override // X.AbstractC1812260x9R, X.InterfaceC1818620xJh
            public final void LIZ(C1824700xTV user) {
                boolean z;
                String strLIZ;
                XrEvnModel xrEvnModel;
                String str;
                Intrinsics.checkNotNullParameter(user, "user");
                String strLIZJ = user.LIZJ();
                boolean z2 = false;
                if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z3 = !z;
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryXrUser success ");
                sb.append(user);
                sb.append('}');
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "MultRingManager", StringBuilderCache.release(sb), 1);
                if (z3) {
                    XrRoomInfo xrRoomInfo3 = this.LJFF;
                    if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
                        XrFeedShareSceneManager.a.getClass();
                        if (!XrFeedShareSceneManager.LJIILLIIL()) {
                            str = "app_top_banner";
                        } else {
                            str = "inner_push";
                        }
                        xrEvnModel.setEnterFrom(str);
                    }
                    MultiRingManager multiRingManager = this;
                    multiRingManager.LJIJI = ((IXrDouyinApi) multiRingManager.LJIJ.getValue()).createXrRingNotification(context, intent, true, String.valueOf(c1811500x8D.LIZ), user, this.LJIILLIIL, "xrtc_token");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start showXrNotification ");
                    sb2.append(this.LJIJI);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "MultRingManager", StringBuilderCache.release(sb2), 1);
                    MultiRingManager multiRingManager2 = this;
                    AbstractC1820110xM6 abstractC1820110xM6 = multiRingManager2.LJIJI;
                    if (abstractC1820110xM6 != null) {
                        final XrRoomInfo xrRoomInfo4 = multiRingManager2.LJFF;
                        Intrinsics.checkNotNull(abstractC1820110xM6);
                        multiRingManager2.LJIJJ = new C1819860xLh(abstractC1820110xM6, new XrCommonNotificationChecker() { // from class: X.0xIz
                            @Override // com.bytedance.android.xr.common.notification.XrCommonNotificationChecker, X.InterfaceC1820180xMD
                            public final boolean LIZ(AbstractC1820110xM6 data) {
                                XrRoomInfo xrRoomInfo5;
                                XrRoomInfo xrRoomInfo6;
                                boolean z4;
                                AbstractC1814990xDq abstractC1814990xDq;
                                AbstractC1814990xDq abstractC1814990xDq2;
                                String value;
                                AbstractC1814990xDq abstractC1814990xDq3;
                                Intrinsics.checkNotNullParameter(data, "data");
                                boolean zLIZ = super.LIZ(data);
                                XrRoomInfo xrRoomInfo7 = xrRoomInfo4;
                                if ((xrRoomInfo7 != null && (abstractC1814990xDq3 = xrRoomInfo7.LJJIIZ) != null && abstractC1814990xDq3.LJI()) || (((xrRoomInfo5 = xrRoomInfo4) != null && (abstractC1814990xDq2 = xrRoomInfo5.LJJIIZ) != null && abstractC1814990xDq2.LJ()) || ((xrRoomInfo6 = xrRoomInfo4) != null && (abstractC1814990xDq = xrRoomInfo6.LJJIIZ) != null && abstractC1814990xDq.LJII()))) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (zLIZ) {
                                    if (!z4) {
                                        value = XrRtcMonitorHelper.AbandonShowOccupyReason.VOIP_STATE_NEED_NO_RING.getValue();
                                    }
                                    return true;
                                }
                                value = XrRtcMonitorHelper.AbandonShowOccupyReason.TEEN_MODE_ON.getValue();
                                C1817200xHP.LIZ(xrRoomInfo4, Boolean.FALSE, null, value, null, 20);
                                if (zLIZ && z4) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // com.bytedance.android.xr.common.notification.XrCommonNotificationChecker, X.InterfaceC1820180xMD
                            public final void LIZIZ(AbstractC1820110xM6 data, XrNotificationRequestAbandonReason reason) throws JSONException {
                                String roomId;
                                Integer callType;
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                super.LIZIZ(data, reason);
                                XrRoomInfo xrRoomInfo5 = xrRoomInfo4;
                                if (xrRoomInfo5 != null) {
                                    C1817220xHR c1817220xHR = xrRoomInfo5.LJJIIZI;
                                    if (c1817220xHR != null) {
                                        C1817220xHR.LJ(c1817220xHR, "show_call", 1);
                                    }
                                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                                    ServerRoom serverRoom3 = xrRoomInfo5.LIZJ;
                                    Long fromImUid2 = null;
                                    if (serverRoom3 != null) {
                                        roomId = serverRoom3.getRoomId();
                                    } else {
                                        roomId = null;
                                    }
                                    String source = xrRoomInfo5.LJI.getSource();
                                    String strLIZ2 = XrRtcMonitorHelper.LIZ();
                                    String strLJIIIZ = XrRtcMonitorHelper.LJIIIZ();
                                    String value = XrRtcMonitorHelper.AbandonShowOccupyReason.NOTIFICATION_BLOCK_POLICY.getValue();
                                    ServerRoom serverRoom4 = xrRoomInfo5.LIZJ;
                                    if (serverRoom4 != null) {
                                        callType = serverRoom4.getCallType();
                                    } else {
                                        callType = null;
                                    }
                                    String strLJI = XrRtcMonitorHelper.LJI(callType);
                                    ServerRoom serverRoom5 = xrRoomInfo5.LIZJ;
                                    if (serverRoom5 != null) {
                                        fromImUid2 = serverRoom5.getFromImUid();
                                    }
                                    XrRtcMonitorHelper.LJJIIZ(roomId, source, strLIZ2, strLJIIIZ, value, strLJI, XrRtcMonitorHelper.LJIIIIZZ(XrUserManager.LIZLLL(fromImUid2)), XrRtcMonitorHelper.LJII(xrRoomInfo5.LIZJ), CameraPositionConfigMaxFrameSize.DEFAULT);
                                }
                            }
                        });
                        C1819860xLh c1819860xLh = this.LJIJJ;
                        if (c1819860xLh != null) {
                            XrNotificationRequestManager.LIZ.LJIIIZ(c1819860xLh);
                        }
                    }
                    XrRoomInfo xrRoomInfo5 = this.LJFF;
                    Boolean bool = Boolean.TRUE;
                    C20956082t c20956082tLIZ = user.LIZ();
                    if (c20956082tLIZ == null || (strLIZ = c20956082tLIZ.LIZ()) == null || strLIZ.length() == 0) {
                        z2 = true;
                    }
                    C1817200xHP.LIZ(xrRoomInfo5, bool, "app_top_banner", null, Boolean.valueOf(!z2), 8);
                    MultiRingManager multiRingManager3 = this;
                    String str2 = C1817500xHt.LIZ;
                    multiRingManager3.LJIJJLI = C1817500xHt.LIZIZ("app_top_banner", XrEnvImpl.LIZ.detectCurrentScene(ActivityStack.getValidTopActivity()));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                        return;
                    }
                    return;
                }
                C1817200xHP.LIZ(this.LJFF, Boolean.FALSE, null, XrRtcMonitorHelper.AbandonShowOccupyReason.USER_INFO_NOT_VALID.getValue(), null, 20);
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive call (");
        sb.append(c1811500x8D.LIZ);
        sb.append("), shhw topbanner...");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final boolean LJIILIIL(final Context context, final C1811500x8D rtcEnterData, final Intent intent, final XrBaseRingManager$onRinging$shouldContinue$1 xrBaseRingManager$onRinging$shouldContinue$1) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcEnterData, "rtcEnterData");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String value = null;
        if (!XrHostInquireUtils.LIZJ()) {
            TelephonyStatusMonitor.LJII.getClass();
            if (!C1823620xRl.LIZ()) {
                if (!XQContextImpl.LJIIIIZZ().isAppForeground()) {
                    LJIIL(XrBaseRingManager.RemindMode.NOTIFICATION);
                    XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
                    XrRoomInfo xrRoomInfo = this.LJFF;
                    xrNotificationUtils.getClass();
                    XrNotificationUtils.LJII(context, intent, xrRoomInfo, null);
                    xrBaseRingManager$onRinging$shouldContinue$1.invoke();
                    boolean zLJFF = XrNotificationUtils.LJFF();
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startRinging isAppBackground and showNotification, hasIncomingNotification=");
                    sb.append(zLJFF);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
                    if (!zLJFF) {
                        C1817200xHP.LIZ(this.LJFF, Boolean.FALSE, null, XrRtcMonitorHelper.AbandonShowOccupyReason.VOIP_BACKGROUND_NOTIFICATION_PERMISSION.getValue(), null, 20);
                    } else {
                        C1817200xHP.LIZ(this.LJFF, Boolean.TRUE, "top_banner", null, null, 24);
                    }
                    this.LIZLLL = true;
                    this.LIZJ = new Runnable() { // from class: X.0xIv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String callId;
                            ServerRoom serverRoom;
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onAppForegroundOrScreenUnlock, isScreenLocked = ");
                            ScreenLockUtils screenLockUtils = ScreenLockUtils.LIZ;
                            sb2.append(ScreenLockUtils.LIZ());
                            sb2.append(", backgroud = ");
                            sb2.append(!XQContextImpl.LJIIIIZZ().isAppForeground());
                            sb2.append(", hasShowInAppTopBanner = ");
                            sb2.append(this.LIZIZ);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "SingleRingManager", StringBuilderCache.release(sb2), 1);
                            if (XQContextImpl.LJIIIIZZ().isAppForeground() && !this.LIZIZ) {
                                XrNotificationUtils xrNotificationUtils2 = XrNotificationUtils.LIZ;
                                XrRoomInfo xrRoomInfo2 = this.LJFF;
                                if (xrRoomInfo2 == null || (serverRoom = xrRoomInfo2.LIZJ) == null || (callId = serverRoom.getCallId()) == null) {
                                    callId = "";
                                }
                                XrNotificationUtils.LIZ(xrNotificationUtils2, 1000L, callId, 4);
                                C1818670xJm.LIZJ(this.LJIIIZ);
                                screenLockUtils.LIZJ();
                                this.LJIIL(XrBaseRingManager.RemindMode.IN_APP_PUSH);
                                this.LJIIZILJ(context, rtcEnterData, intent, xrBaseRingManager$onRinging$shouldContinue$1);
                            }
                        }
                    };
                    AbstractC1818560xJb abstractC1818560xJb = this.LJIIIZ;
                    if (abstractC1818560xJb != null) {
                        C1818670xJm.LIZJ(abstractC1818560xJb);
                    }
                    AbstractC1818560xJb abstractC1818560xJb2 = new AbstractC1818560xJb() { // from class: X.0xJG
                        @Override // X.AbstractC1818560xJb
                        public final void LIZ() {
                        }

                        @Override // X.AbstractC1818560xJb
                        public final void LIZIZ() {
                            Runnable runnable = this.LIZ.LIZJ;
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    };
                    this.LJIIIZ = abstractC1818560xJb2;
                    C1818670xJm.LIZ(abstractC1818560xJb2);
                    InterfaceC438830H2o interfaceC438830H2o = new InterfaceC438830H2o() { // from class: X.0xJM
                        @Override // X.InterfaceC438830H2o
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC438830H2o
                        public final void onScreenOff() {
                        }

                        @Override // X.InterfaceC438830H2o
                        public final void onScreenOn() {
                            Runnable runnable = this.LIZ.LIZJ;
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    };
                    this.LJIIJ = interfaceC438830H2o;
                    ScreenLockUtils screenLockUtils = ScreenLockUtils.LIZ;
                    Intrinsics.checkNotNull(interfaceC438830H2o);
                    screenLockUtils.LIZIZ(interfaceC438830H2o);
                    return true;
                }
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "MultRingManager", "startRinging isAppForeground and showTopBanner", 1);
                LJIIL(XrBaseRingManager.RemindMode.IN_APP_PUSH);
                LJIIZILJ(context, rtcEnterData, intent, xrBaseRingManager$onRinging$shouldContinue$1);
                return true;
            }
        }
        int i = C1818210xJ2.LIZ[XrEnvImpl.LIZ.detectCurrentScene(ActivityStack.getValidTopActivity()).ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                str = "";
            } else {
                str = "xs";
            }
        } else {
            str = "live";
        }
        if (XrHostInquireUtils.LIZJ()) {
            value = XrRtcMonitorHelper.AbandonShowOccupyReason.TEEN_MODE_ON.getValue();
        } else {
            TelephonyStatusMonitor.LJII.getClass();
            if (C1823620xRl.LIZ()) {
                value = XrRtcMonitorHelper.AbandonShowOccupyReason.SYSTEM_CALL.getValue();
            }
        }
        C1817200xHP.LIZ(this.LJFF, Boolean.FALSE, null, value, null, 16);
        C1817500xHt.LJIJI(str, "group");
        LIZ(true, XrBaseRingManager.RingEndReason.OCCUPIED, "301");
        return false;
    }

    @Override // com.bytedance.android.xr.business.manager.ring.XrBaseRingManager
    public final void LJIIIIZZ(final Context context, int i, final C1811500x8D rtcEnterData, final Intent intent, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcEnterData, "rtcEnterData");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!XQContextImpl.LJIIIIZZ().isAppForeground()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTopBannerInForeGround, interactState = ");
            sb.append(i);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "MultRingManager", StringBuilderCache.release(sb), 1);
            XrNotificationUtils xrNotificationUtils = XrNotificationUtils.LIZ;
            XrRoomInfo xrRoomInfo = this.LJFF;
            Integer numValueOf = Integer.valueOf(i);
            xrNotificationUtils.getClass();
            XrNotificationUtils.LJII(context, null, xrRoomInfo, numValueOf);
            this.LIZJ = new Runnable() { // from class: X.0xIx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String callId;
                    ServerRoom serverRoom;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAppForegroundOrScreenUnlock, isScreenLocked = ");
                    ScreenLockUtils screenLockUtils = ScreenLockUtils.LIZ;
                    sb2.append(ScreenLockUtils.LIZ());
                    sb2.append(", backgroud = ");
                    sb2.append(!XQContextImpl.LJIIIIZZ().isAppForeground());
                    sb2.append(", hasShowInAppTopBanner = ");
                    sb2.append(this.LIZIZ);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "SingleRingManager", StringBuilderCache.release(sb2), 1);
                    if (XQContextImpl.LJIIIIZZ().isAppForeground() && !this.LIZIZ) {
                        XrNotificationUtils xrNotificationUtils2 = XrNotificationUtils.LIZ;
                        XrRoomInfo xrRoomInfo2 = this.LJFF;
                        if (xrRoomInfo2 == null || (serverRoom = xrRoomInfo2.LIZJ) == null || (callId = serverRoom.getCallId()) == null) {
                            callId = "";
                        }
                        XrNotificationUtils.LIZ(xrNotificationUtils2, 1000L, callId, 4);
                        C1818670xJm.LIZJ(this.LJIIIZ);
                        this.LJIIL(XrBaseRingManager.RemindMode.IN_APP_PUSH);
                        screenLockUtils.LIZJ();
                        this.LJIIZILJ(context, rtcEnterData, intent, function0);
                    }
                }
            };
            return;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startRinging isAppForeground and showTopBanner, interactState = ");
        sb2.append(i);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "MultRingManager", StringBuilderCache.release(sb2), 1);
        LJIIL(XrBaseRingManager.RemindMode.IN_APP_PUSH);
        C1822620xQ9.LIZLLL(new ALambdaS180S0101000_36(this, i, 0));
    }
}
