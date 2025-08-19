package com.bytedance.android.xr.impl.sdk;

import X.C1812290x9U;
import X.C1812430x9i;
import X.C1814770xDU;
import X.C1815710xF0;
import X.C1816820xGn;
import X.C1819710xLS;
import X.C1821260xNx;
import X.C1823620xRl;
import X.InterfaceC1815200xEB;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xr.business.chat.controller.XrChatMsgController;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.common.notification.XrNotificationRequestManager;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor;
import com.bytedance.android.xr.floating.IXrFloatWindow;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class XrtcSdkInquireServiceImpl implements IXrtcSdkInquireService {
    public static volatile XrtcSdkInquireServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(164));

    public static XrtcSdkInquireServiceImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (XrtcSdkInquireServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XrtcSdkInquireServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJIIJZLJL() {
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJIIZI() {
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJJIJ(String secUid, String uuid, Object msgContent, String conversationId) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJJIJIIJI() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LIZ() {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final int LIZIZ() {
        return XrConfigFetchImpl.LJJJJI().LIZIZ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LIZLLL() {
        XrFeedShareSceneManager.a.getClass();
        return XrFeedShareSceneManager.LJJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final String LJ() {
        String strLJ;
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || (strLJ = iXrRtcServiceUtilsLJIILLIIL.LJ()) == null) {
            return "";
        }
        return strLJ;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final Boolean LJI() {
        return Boolean.valueOf(XrConfigFetchImpl.LJJJJI().LJIIIZ());
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIIIIZZ() {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final long LJIIJ() {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL != null) {
            return iXrRtcServiceUtilsLJIILLIIL.LJIIJ();
        }
        return 0L;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIIJJI() {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIIJJI()) {
            return false;
        }
        return true;
    }

    public final IXrRtcServiceUtils LJIILLIIL() {
        return (IXrRtcServiceUtils) this.LIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJJIJIIJIL() {
        XrNotificationRequestManager.LIZ.getClass();
        XrNotificationRequestManager.LJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final int LJJIJL() {
        return XrConfigFetchImpl.LJJJJI().LJJIFFI().LJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJIJLIJ() {
        return XrConfigFetchImpl.LJJJJI().LJJIFFI().LIZJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean isInAvCall() {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.isInAvCall()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean isOnTheCall() {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.isOnTheCall()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJII() {
        TelephonyStatusMonitor.LJII.getClass();
        if (C1823620xRl.LIZ()) {
            return true;
        }
        Lazy lazy = RoomInfoUtils.LIZ;
        if (RoomInfoUtils.LJFF()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final String LJJIIJ() {
        XrEvnModel xrEvnModel;
        C1816820xGn chatInfo;
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        if (xrRoomInfoLIZ != null && (xrEvnModel = xrRoomInfoLIZ.LJI) != null && (chatInfo = xrEvnModel.getChatInfo()) != null) {
            return chatInfo.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJI() {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("xrtc_call_page_show_im_push", 1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.xrc5", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf = 1;
        }
        if ((numValueOf != null && numValueOf.intValue() == 1) || IMProxy.get().getExperimentService().LJJJZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final Bundle LJJIJIL() {
        C1812430x9i c1812430x9iLIZIZ;
        Bundle bundle = new Bundle();
        C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
        if (c1812290x9ULJ != null && (c1812430x9iLIZIZ = c1812290x9ULJ.LIZIZ()) != null) {
            bundle.putString("invitePanelTopText", c1812430x9iLIZIZ.LIZLLL());
            bundle.putString("invitePanelButtonText", c1812430x9iLIZIZ.LIZIZ());
            bundle.putString("invitePanelButtonTextColor", c1812430x9iLIZIZ.LIZJ());
            bundle.putString("invitePanelButtonBgColor", c1812430x9iLIZIZ.LIZ());
        }
        return bundle;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJIZ() {
        MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
        if (MissCallNotificationUtils.LJ == null) {
            missCallNotificationUtils.getClass();
            MissCallNotificationUtils.LJ = Boolean.valueOf(((InterfaceC1815200xEB) MissCallNotificationUtils.LIZLLL.getValue()).getBoolean("xr_miss_call_clear_data", false));
        } else {
            missCallNotificationUtils.getClass();
        }
        return Intrinsics.areEqual(MissCallNotificationUtils.LJ, Boolean.FALSE);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return XrAppEnvImpl.LIZ().LIZJ(activity);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJFF(DialogFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.LJFF(fragment);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIIIZ(long j) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIIIZ(j)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJIIL(FragmentActivity fragmentActivity) {
        IXrFloatWindow iXrFloatWindow;
        if (fragmentActivity != null && (iXrFloatWindow = XrCallingFloatWindowController.b) != null) {
            iXrFloatWindow.LJIIL(fragmentActivity);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIILJJIL(long j) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIILJJIL(j)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final String LJIIZILJ(long j) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL != null) {
            return iXrRtcServiceUtilsLJIILLIIL.LJIIZILJ(j);
        }
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIJI(int i) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIJI(i)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIJJLI(boolean z) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIJJLI(z)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJJIFFI(long j) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL != null) {
            iXrRtcServiceUtilsLJIILLIIL.LJJIFFI(j);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final String LJJIL(long j, long j2) {
        String strLJJIII;
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || (strLJJIII = iXrRtcServiceUtilsLJIILLIIL.LJJIII(j, j2)) == null) {
            return "";
        }
        return strLJJIII;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJIILL(int i, boolean z) {
        IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.onFloatingUiEvent(IXrFloatWindow.FloatingUIEvent.UPDATE_POSITION_FOR_KEYBOARD.getValue(), new Pair(Boolean.valueOf(z), Integer.valueOf(i)), "activity_resume");
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJIL(DialogFragment fragment, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        IXrFloatWindow iXrFloatWindow = XrCallingFloatWindowController.b;
        if (iXrFloatWindow != null) {
            iXrFloatWindow.LJIIZILJ(fragment);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJJIIZ(String str, Function0<Unit> callback) throws JSONException {
        String localClassName;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrRoomInfo xrRoomInfoLIZ;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isInAvCall() && !LIZ()) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                localClassName = topActivity.getLocalClassName();
            } else {
                localClassName = null;
            }
            if (Intrinsics.areEqual(localClassName, Reflection.getOrCreateKotlinClass(XrAvCallActivity.class).getQualifiedName())) {
                Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
                Lazy lazy = RoomInfoUtils.LIZ;
                XrRoomInfo xrRoomInfoLIZ2 = RoomInfoUtils.LIZ();
                if (xrRoomInfoLIZ2 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfoLIZ2.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJ() && (xrRoomInfoLIZ = RoomInfoUtils.LIZ()) != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfoLIZ.LJIJJLI()) != null) {
                    xrGameSceneManagerLJIJJLI2.LJIIIIZZ(false, false);
                }
                C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
                XrFeedShareSceneManager.a.getClass();
                c1814770xDU.LJJIII(currentActivity, true, null, false, false, XrFeedShareSceneManager.LJJI(), false, new ALambdaS163S1200000_36(currentActivity, (Activity) str, (String) callback, (Function0<Unit>) 2));
            }
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJIJ(long j, Long l, String str) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJIJ(j, l, str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJII(long j, Long l, String str) {
        IXrRtcServiceUtils iXrRtcServiceUtilsLJIILLIIL = LJIILLIIL();
        if (iXrRtcServiceUtilsLJIILLIIL == null || !iXrRtcServiceUtilsLJIILLIIL.LJJII(j, l, str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final boolean LJJ(Long l, Long l2, String str) {
        long jLongValue;
        MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        missCallNotificationUtils.getClass();
        return MissCallNotificationUtils.LIZIZ(2, jLongValue, l, str);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJIJJ(Long l, Long l2, String str) {
        long jLongValue;
        C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
        C1819710xLS c1819710xLS = new C1819710xLS();
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        c1819710xLS.LJFF(jLongValue);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        c1819710xLS.LIZLLL(jLongValue2);
        c1819710xLS.LJ(System.currentTimeMillis());
        c1815710xF0.LJFF(str, c1819710xLS);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService
    public final void LJJJ(long j, String secUid, long j2, String uuid, int i, Object msgContent, String conversationId) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        if (xrRoomInfoLIZ == null || xrRoomInfoLIZ.LJJJJZ()) {
            return;
        }
        C1821260xNx c1821260xNx = new C1821260xNx(Long.valueOf(j), secUid, uuid, j2, i, msgContent, conversationId, 448);
        XrChatMsgPresenter xrChatMsgPresenter = ((XrChatMsgController) xrRoomInfoLIZ.LJJIIJ.getValue()).LIZ;
        if (xrChatMsgPresenter != null) {
            xrChatMsgPresenter.LIZ(c1821260xNx);
        }
    }
}
