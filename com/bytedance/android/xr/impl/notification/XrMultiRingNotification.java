package com.bytedance.android.xr.impl.notification;

import X.C1816900xGv;
import X.C1816950xH0;
import X.C1817110xHG;
import X.C1817500xHt;
import X.C1824700xTV;
import X.InterfaceC1819890xLk;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.widget.GroupCallPushAvatarView;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class XrMultiRingNotification extends XrBaseAvCallRingNotification {
    public final Context P;
    public final Intent Q;
    public final String R;
    public final C1824700xTV S;
    public final String T;
    public final int U;
    public final OvalClipImageView V;
    public final RelativeLayout W;

    /* renamed from: X, reason: collision with root package name */
    public final GroupCallPushAvatarView f7404X;

    @Override // X.AbstractC1820110xM6
    public final int LJIILJJIL() {
        return this.U;
    }

    @Override // X.AbstractC1820110xM6
    public final String LJIILL() {
        return this.T;
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    public final void LJJIJIIJI() {
        LJJIIJ("click_cancel");
        this.s.LIZIZ();
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIJI() throws JSONException {
        String str = this.R;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrBaseAvCallRingNotification.LJJIIJZLJL(C1817110xHG.LIZJ(str), str);
        LJJIIZ(this.R);
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    public final void LJJIIZI() throws Resources.NotFoundException {
        boolean z;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        String roomId;
        ServerRoom serverRoom2;
        if (XQContextImpl.LJIIIIZZ().LJ() == null) {
            ExceptionMonitor.ensureNotReachHere("currentActivity is null!");
        } else {
            this.Q.putExtra("start_call_millis", SystemClock.elapsedRealtime());
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.R);
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL()) {
                String str = this.R;
                XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null) {
                    roomId = serverRoom2.getRoomId();
                } else {
                    roomId = null;
                }
                Intrinsics.areEqual(str, roomId);
            }
            if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (eBizInfoLJFF = roomMetaData.LJFF()) != null && eBizInfoLJFF.is_external_h5_call()) {
                z = true;
            } else {
                z = false;
            }
            XQContextImpl.LJIIIIZZ().LJ();
            if (z) {
                LIZIZ(true);
                this.s.LIZ(null, this.Q);
            } else {
                LJJIJIIJIL(new ALambdaS867S0100000_36(this, CameraPositionSearchWaitTime.DEFAULT), new ALambdaS561S0200000_36(this, xrRoomInfoLIZJ, 72));
            }
        }
        LJJIIJ("click_detail");
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    public final void LJJIJ() throws Resources.NotFoundException {
        boolean z;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        String roomId;
        ServerRoom serverRoom2;
        LJJIIJ("click_others");
        if (XQContextImpl.LJIIIIZZ().LJ() == null) {
            ExceptionMonitor.ensureNotReachHere("currentActivity is null!");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.Q.putExtra("av_call_is_from_click_blank_space", true);
        this.Q.putExtra("start_call_millis", jElapsedRealtime);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.R);
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            String str = this.R;
            XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
            if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null) {
                roomId = serverRoom2.getRoomId();
            } else {
                roomId = null;
            }
            Intrinsics.areEqual(str, roomId);
        }
        if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null && (eBizInfoLJFF = roomMetaData.LJFF()) != null && eBizInfoLJFF.is_external_h5_call()) {
            z = true;
        } else {
            z = false;
        }
        XQContextImpl.LJIIIIZZ().LJ();
        if (z) {
            LIZIZ(true);
            this.s.LIZJ(null, this.Q);
        } else {
            LJJIJIIJIL(new ALambdaS867S0100000_36(this, 201), new ALambdaS561S0200000_36(this, xrRoomInfoLIZJ, 73));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0241  */
    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.XrMultiRingNotification.LJJIII():void");
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    public final void LJJIIJ(String actionType) throws JSONException {
        String strLIZIZ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        String str = C1817500xHt.LIZ;
        String strLIZIZ2 = XrHostInquireUtils.LIZIZ();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.R);
        if (xrRoomInfoLIZJ != null) {
            strLIZIZ = C1816950xH0.LIZIZ(xrRoomInfoLIZJ);
        } else {
            strLIZIZ = null;
        }
        XrRoomInfo xrRoomInfoLIZJ2 = C1817110xHG.LIZJ(this.R);
        if (xrRoomInfoLIZJ2 != null) {
            strLJFF = C1816950xH0.LJFF(xrRoomInfoLIZJ2);
        } else {
            strLJFF = null;
        }
        C1817500xHt.LJIILL(actionType, strLIZIZ2, "video_call_group", null, strLIZIZ, strLJFF, "group", 136);
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification, X.AbstractC1820110xM6
    public final void LJJI(int i) throws Resources.NotFoundException {
        Long conversationShortId;
        int i2;
        ServerRoom serverRoom;
        super.LJJI(i);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.R);
        if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null) {
            conversationShortId = serverRoom.getConversationShortId();
        } else {
            conversationShortId = null;
        }
        if (i == InteractState.FEED_SHARE.getValue()) {
            TextView textView = this.B;
            String string = this.P.getResources().getString(R.string.__res_0x7f11ba66);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            this.z.setVisibility(8);
            this.A.setVisibility(0);
            return;
        }
        if (i == InteractState.EFFECT_GAME.getValue()) {
            TextView textView2 = this.B;
            String string2 = this.P.getResources().getString(R.string.__res_0x7f11ba40);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            this.z.setVisibility(8);
            this.A.setVisibility(0);
            return;
        }
        Lazy lazy = RoomInfoUtils.LIZ;
        if (!RoomInfoUtils.LIZLLL(conversationShortId)) {
            TextView textView3 = this.B;
            String string3 = this.P.getResources().getString(R.string.__res_0x7f11bb64);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Object[] objArr = new Object[1];
            Resources resources = this.P.getResources();
            if (this.H) {
                i2 = R.string.__res_0x7f11bbb5;
            } else {
                i2 = R.string.__res_0x7f11b9ed;
            }
            objArr[0] = resources.getString(i2);
            String str3 = String.format(string3, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView3.setText(str3);
        } else {
            TextView textView4 = this.B;
            String string4 = this.P.getResources().getString(R.string.__res_0x7f11bafd);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String str4 = String.format(string4, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView4.setText(str4);
        }
        if (!this.H) {
            this.z.setVisibility(8);
            this.A.setVisibility(0);
        } else {
            this.z.setVisibility(0);
            this.A.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrMultiRingNotification(Context context, Intent intent, String callId, C1824700xTV user, InterfaceC1819890xLk callback, String token) {
        super(context, intent, callId, callback, token);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(token, "token");
        this.P = context;
        this.Q = intent;
        this.R = callId;
        this.S = user;
        this.T = "group call";
        this.U = NotificationWidget.NotificationBlockPolicy.POLICY_WAIT.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.w, R.id.jg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.V = (OvalClipImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.w, R.id._3qh_res_0x7f0ac0f7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.W = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.w, R.id._3qg_res_0x7f0ac0f6), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.w, R.id._3qf_res_0x7f0ac0f5), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.w, R.id._3zk_res_0x7f0ac264);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f7404X = (GroupCallPushAvatarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
