package com.bytedance.android.xr.impl.notification;

import X.C1816900xGv;
import X.C1816950xH0;
import X.C1817110xHG;
import X.C1817500xHt;
import X.C1822560xQ3;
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
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class XrSingleRingNotification extends XrBaseAvCallRingNotification {
    public final Context P;
    public final Intent Q;
    public final String R;
    public final C1824700xTV S;
    public final String T;
    public final RelativeLayout U;
    public OvalClipImageView V;
    public final int W;

    @Override // X.AbstractC1820110xM6
    public final int LJIILJJIL() {
        return this.W;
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
    public final void LJJIJ() throws Resources.NotFoundException {
        boolean z;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        String roomId;
        ServerRoom serverRoom2;
        LJJIIJ("click_others");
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
            LJJIJIIJIL(new ALambdaS867S0100000_36(this, 204), new ALambdaS867S0100000_36(this, 205));
        }
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    public final void LJJIIZI() throws Resources.NotFoundException {
        boolean z;
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        EBizInfo eBizInfoLJFF;
        String roomId;
        ServerRoom serverRoom2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.Q.putExtra("av_call_is_auto_accept", true);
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
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "IncomingNotification", "IncomingNotification, isSecurityCall, accepted=true", 1);
            LIZIZ(true);
            this.s.LIZ(null, this.Q);
        } else {
            LJJIJIIJIL(new ALambdaS867S0100000_36(this, 202), new ALambdaS867S0100000_36(this, 203));
        }
        LJJIIJ("click_detail");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0167  */
    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.XrSingleRingNotification.LJJIII():void");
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
        C1817500xHt.LJIILL(actionType, strLIZIZ2, "video_call_private", null, strLIZIZ, strLJFF, "private", 136);
    }

    @Override // com.bytedance.android.xr.impl.notification.XrBaseAvCallRingNotification, X.AbstractC1820110xM6
    public final void LJJI(int i) throws Resources.NotFoundException {
        int i2;
        super.LJJI(i);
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
        if (!this.H) {
            this.z.setVisibility(8);
            this.A.setVisibility(0);
        } else {
            this.z.setVisibility(0);
            this.A.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrSingleRingNotification(Context context, Intent intent, String roomId, C1824700xTV user, InterfaceC1819890xLk callback, String token) {
        super(context, intent, roomId, callback, token);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(token, "token");
        this.P = context;
        this.Q = intent;
        this.R = roomId;
        this.S = user;
        this.T = "single call";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.w, R.id._3qh_res_0x7f0ac0f7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.U = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.W = NotificationWidget.NotificationBlockPolicy.POLICY_WAIT.getValue();
    }
}
