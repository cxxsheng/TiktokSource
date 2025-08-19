package com.bytedance.android.xr.fusion;

import X.C0OA2;
import X.C0OA4;
import X.C1362040lRH;
import X.C1746180vQr;
import X.C1811010x7Q;
import X.C1811370x80;
import X.C1811640x8R;
import X.C1811750x8c;
import X.C1811890x8q;
import X.C1812410x9g;
import X.C1812590x9y;
import X.C1814480xD1;
import X.C1814720xDP;
import X.C1815710xF0;
import X.C1817110xHG;
import X.C1817500xHt;
import X.C1822330xPg;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1826506yq;
import X.InterfaceC1811550x8I;
import X.InterfaceC1811900x8r;
import X.InterfaceC1811970x8y;
import X.InterfaceC1812020x93;
import X.InterfaceC1812150x9G;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.ACListenerS73S0100000_36;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.FeedShareDataItemModel;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.widget.dialog.FeedShareEmojiDialog;
import com.bytedance.android.xr.widget.dialog.FeedShareExitDialog;
import com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class FeedShareInterPanelContainer implements InterfaceC1811550x8I {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public final InterfaceC1812020x93 LIZLLL;
    public ViewGroup LJ;
    public ViewGroup LJFF;
    public View LJI;
    public ImageView LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public View LJIIL;
    public ImageView LJIILIIL;
    public ViewGroup LJIILJJIL;
    public LinearLayout LJIILL;
    public ImageView LJIILLIIL;
    public TextView LJIIZILJ;
    public ImageView LJIJ;
    public ImageView LJIJI;
    public ImageView LJIJJ;
    public ImageView LJIJJLI;
    public ImageView LJIL;
    public View LJJ;
    public View LJJI;
    public View LJJIFFI;
    public View LJJII;
    public View LJJIII;
    public View LJJIIJ;
    public ViewStub LJJIIJZLJL;
    public TextView LJJIIZ;
    public View LJJIIZI;
    public View LJJIJ;
    public View LJJIJIIJI;
    public FrameLayout LJJIJIIJIL;
    public C1811890x8q LJJIJIL;
    public XrRoomInfo LJJIJL;
    public FeedShareMoreFunctionDialog LJJIJLIJ;
    public FeedShareExitDialog LJJIL;
    public FeedShareEmojiDialog LJJIZ;
    public C0OA2 LJJJ;
    public final Lazy LJJJI;
    public final Lazy LJJJIL;
    public int LJJJJ;
    public Integer LJJJJI;
    public Boolean LJJJJIZL;
    public final C1811750x8c LJJJJJ;

    @Override // X.InterfaceC1811550x8I
    public final void onInitRoomABAbility(FeedShareRoomABInfo roomABInfo) {
        Intrinsics.checkNotNullParameter(roomABInfo, "roomABInfo");
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJI() {
        C0OA2 c0oa2 = this.LJJJ;
        if (c0oa2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa2);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIZILJ() {
        LJIJI().getClass();
    }

    @Override // X.InterfaceC1811550x8I
    public final C1811890x8q LIZIZ() {
        C1811890x8q c1811890x8q = this.LJJIJIL;
        if (c1811890x8q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            return null;
        }
        return c1811890x8q;
    }

    @Override // X.InterfaceC1811550x8I
    public final boolean LIZJ() {
        if (((C1811640x8R) this.LJJJIL.getValue()).LJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJ() {
        LJIJI().getClass();
        LJIJI().getClass();
    }

    public final C1811370x80 LJIJI() {
        return (C1811370x80) this.LJJJI.getValue();
    }

    @Override // X.InterfaceC1811550x8I
    public final View getMicrophoneViewExternal() {
        ImageView imageView = this.LJIJJLI;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
            return null;
        }
        return imageView;
    }

    @Override // X.InterfaceC1811550x8I
    public final void LIZLLL() {
        ImageView imageView = this.LJII;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f087562);
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIJ() {
        FeedShareEmojiDialog feedShareEmojiDialog;
        FeedShareEmojiDialog feedShareEmojiDialog2 = this.LJJIZ;
        if (feedShareEmojiDialog2 != null && feedShareEmojiDialog2.isShowing() && (feedShareEmojiDialog = this.LJJIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareEmojiDialog);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIL() {
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog2 = this.LJJIJLIJ;
        if (feedShareMoreFunctionDialog2 != null && feedShareMoreFunctionDialog2.isShowing() && (feedShareMoreFunctionDialog = this.LJJIJLIJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareMoreFunctionDialog);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIIZ() {
        boolean z;
        String strLJIIZILJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrRoomInfo xrRoomInfo = this.LJJIJL;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = this.LJJIJL;
        if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJ();
        }
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.LJJIJLIJ;
        if (feedShareMoreFunctionDialog != null) {
            XrRoomInfo xrRoomInfo3 = this.LJJIJL;
            ImageView imageView = null;
            if (xrRoomInfo3 != null) {
                strLJIIZILJ = xrRoomInfo3.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            ImageView imageView2 = this.LJIL;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
            } else {
                imageView = imageView2;
            }
            feedShareMoreFunctionDialog.LIZLLL(imageView, strLJIIZILJ, z);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public void LJFF() {
        if (this.LJJJJ != 0) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(((Activity) context).getWindow(), 1024);
            this.LJJJJ = 0;
            Context context2 = this.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) context2, this.LJJJJ);
            ViewGroup viewGroup = this.LJFF;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                viewGroup = null;
            }
            viewGroup.setVisibility(0);
            ViewGroup viewGroup3 = this.LJ;
            if (viewGroup3 != null) {
                viewGroup2 = viewGroup3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
            }
            viewGroup2.setVisibility(8);
            XrFeedShareSceneManager.a.getClass();
            FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
            if (feedShareDataItemModel != null) {
                feedShareDataItemModel.LIZJ(true);
            }
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILJJIL() throws JSONException {
        ServerRoom serverRoom;
        FeedShareExitDialog feedShareExitDialog = this.LJJIL;
        String roomId = null;
        if (feedShareExitDialog != null) {
            View anchorView = this.LJI;
            if (anchorView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeFeedView");
                anchorView = null;
            }
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(anchorView, feedShareExitDialog.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(feedShareExitDialog, anchorView, 0, 0);
            feedShareExitDialog.LIZIZ(true);
        }
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.LJJIJL;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        }
        JSONObject jSONObject = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplsexidie", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C1817500xHt.LJJIIZI("livesdk_co_play_close_button", jSONObject);
    }

    @Override // X.InterfaceC1811550x8I
    public void LJIILL() {
        if (this.LJJJJ != 1) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(((Activity) context).getWindow(), 1024);
            this.LJJJJ = 1;
            Context context2 = this.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation((Activity) context2, this.LJJJJ);
            ViewGroup viewGroup = this.LJFF;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            ViewGroup viewGroup3 = this.LJ;
            if (viewGroup3 != null) {
                viewGroup2 = viewGroup3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
            }
            viewGroup2.setVisibility(0);
            XrFeedShareSceneManager.a.getClass();
            FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
            if (feedShareDataItemModel != null) {
                feedShareDataItemModel.LIZJ(false);
            }
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILLIIL() throws JSONException {
        String roomId;
        ServerRoom serverRoom;
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.LJJIJL;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        C1817500xHt.LJIILLIIL(Integer.valueOf(LJIJI().LIZ), roomId, "watch");
        ((ArrayList) LJIJI().LJ).clear();
        LJIJI().LIZ = 0;
        int i = C1811010x7Q.LIZIZ;
        if (101 <= i && i < 301) {
            C1811010x7Q.LIZ = null;
            C1811010x7Q.LIZIZ = 0;
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIILIIL() {
        View view = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FeedShareInterPanelContainer", "showBackRecommendFeedBubble", 1);
        C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
        if (!c1815710xF0.LIZIZ().getBoolean(String.valueOf(XrUserManager.LIZJ()), false)) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!C1822330xPg.LIZ((Activity) context)) {
                View view2 = this.LJIIIIZZ;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                    view2 = null;
                }
                if (view2.getVisibility() == 0) {
                    Context context2 = this.LIZ;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    C0OA4 c0oa4 = new C0OA4((Activity) context2);
                    c0oa4.LJIIJJI = R.string.__res_0x7f11b9f3;
                    c0oa4.LIZLLL = false;
                    c0oa4.LJ = true;
                    c0oa4.LJIJ = false;
                    c0oa4.LJII = 5000L;
                    c0oa4.LJFF = -20;
                    c0oa4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.LIZ).getResources(), R.color.__res_0x7f062538);
                    c0oa4.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ContextThemeWrapper) this.LIZ).getResources(), R.color.ConstTextInverse);
                    this.LJJJ = new C0OA2(c0oa4);
                    int[] iArr = new int[2];
                    View view3 = this.LJIIIIZZ;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                        view3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
                    C0OA2 c0oa2 = this.LJJJ;
                    if (c0oa2 != null) {
                        View view4 = this.LJIIIIZZ;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                        } else {
                            view = view4;
                        }
                        C1811010x7Q.LIZ(c0oa2, 250, view, 80);
                        c1815710xF0.LIZIZ().LIZ(Boolean.TRUE, String.valueOf(XrUserManager.LIZJ()));
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIIIZZ(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        C1811640x8R c1811640x8R = (C1811640x8R) this.LJJJIL.getValue();
        ImageView imageView = this.LJIILIIL;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            imageView = null;
        }
        c1811640x8R.LIZIZ(imageView, true, onClick);
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJIIJJI(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShareRoleChange isHost = ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FeedShareInterPanelContainer", StringBuilderCache.release(sb), 1);
    }

    @Override // X.InterfaceC1811550x8I
    public final void LJII(boolean z) {
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.LJIJI;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
            } else {
                imageView = imageView2;
            }
            C1822360xPj.LJI(imageView);
            return;
        }
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        ImageView imageView3 = this.LJIJI;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
            imageView3 = null;
        }
        c1812410x9g.getClass();
        C1812410x9g.LJ(imageView3, false);
        ImageView imageView4 = this.LJIJI;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
        } else {
            imageView = imageView4;
        }
        C1822360xPj.LJFF(imageView);
    }

    @Override // X.InterfaceC1811550x8I
    public void onEnterCleanModeEvent(boolean z) {
        int i;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterCleanModeEvent cleanMode = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        View view = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, "FeedShareInterPanelContainer", null, strRelease, 2);
        View view2 = this.LJIIJJI;
        if (view2 != null) {
            view = view2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
        }
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override // X.InterfaceC1811550x8I
    public final void onFeedShareDebugInfoShow(String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        if (XrDebugUtils.LIZ()) {
            TextView textView = this.LJJIIZ;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("debugInfoTextView");
                textView = null;
            }
            textView.setVisibility(8);
            TextView textView3 = this.LJJIIZ;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("debugInfoTextView");
            } else {
                textView2 = textView3;
            }
            textView2.setText(debugInfo);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void LIZ(int i) {
        XrRoomInfo xrRoomInfo = this.LJJIJL;
        if (xrRoomInfo != null && xrRoomInfo.LJIIIZ().LJ()) {
            if (i <= 30) {
                LJIJJLI(0);
                return;
            }
            float f = (((i - 30) / 255.0f) * 0.8f) + 0.2f;
            if (f < 0.3f) {
                LJIJJLI(1);
                return;
            }
            if (f < 0.4f) {
                LJIJJLI(2);
            } else if (f < 0.5f) {
                LJIJJLI(3);
            } else {
                LJIJJLI(4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r4) {
        /*
            r3 = this;
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r3.LJJIJL
            r2 = 0
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.LJIIZILJ()
        L9:
            X.C1814480xD1.LIZLLL(r0)
            if (r4 == 0) goto L52
            r0 = 1
            if (r4 == r0) goto L4e
            r0 = 2
            if (r4 == r0) goto L4a
            r0 = 3
            if (r4 == r0) goto L46
            r0 = 4
            if (r4 != r0) goto L52
            r1 = 2131238672(0x7f081f10, float:1.809363E38)
        L1d:
            android.widget.ImageView r0 = r3.LJIJ
            if (r0 != 0) goto L27
            java.lang.String r0 = "micStatus"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L27:
            r0.setImageResource(r1)
            android.widget.ImageView r0 = r3.LJIJI
            if (r0 != 0) goto L34
            java.lang.String r0 = "landScapeMicStatus"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        L34:
            r0.setImageResource(r1)
            android.widget.ImageView r0 = r3.LJIJJLI
            if (r0 != 0) goto L44
            java.lang.String r0 = "microphoneViewExternal"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L40:
            r2.setImageResource(r1)
            return
        L44:
            r2 = r0
            goto L40
        L46:
            r1 = 2131238671(0x7f081f0f, float:1.8093627E38)
            goto L1d
        L4a:
            r1 = 2131238670(0x7f081f0e, float:1.8093625E38)
            goto L1d
        L4e:
            r1 = 2131238669(0x7f081f0d, float:1.8093623E38)
            goto L1d
        L52:
            r1 = 2131238668(0x7f081f0c, float:1.8093621E38)
            goto L1d
        L56:
            r0 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.FeedShareInterPanelContainer.LJIJJLI(int):void");
    }

    public void LJIJ(ViewGroup rootView) {
        boolean z;
        String strLJIIZILJ;
        int i;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FeedShareInterPanelContainer", "attach.", 1);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        this.LJJIJL = C1817110xHG.LIZJ(this.LIZJ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d4559, rootView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LJJIJIIJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        rootView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View view = this.LJJIJIIJI;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final FrameLayout rootView2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJJIJIIJIL = rootView2;
        if (rootView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPanelLayout");
            rootView2 = null;
        }
        View view2 = this.LJJIJIIJI;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uct);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LJ = viewGroup;
        View view3 = this.LJJIJIIJI;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.n8j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.LJFF = viewGroup2;
        View view4 = this.LJJIJIIJI;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.dwr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view5 = this.LJJIJIIJI;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.dwu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.LJII = imageView;
        View view6 = this.LJJIJIIJI;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ri__res_0x7f0a740f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view7 = this.LJJIJIIJI;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.bks);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view8 = this.LJJIJIIJI;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.i_0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view9 = this.LJJIJIIJI;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.top_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View view10 = this.LJJIJIIJI;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view10 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.b_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View view11 = this.LJJIJIIJI;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view11 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.bkn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View view12 = this.LJJIJIIJI;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view12 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.jc__res_0x7f0a404f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIILJJIL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View view13 = this.LJJIJIIJI;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view13 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.lyj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.LJIILL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View view14 = this.LJJIJIIJI;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view14 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.lxt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.LJIILLIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View view15 = this.LJJIJIIJI;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view15 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.jec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.LJIIZILJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View view16 = this.LJJIJIIJI;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view16 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id.mask_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.LJJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View view17 = this.LJJIJIIJI;
        if (view17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view17 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id.qyt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.LJIJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View view18 = this.LJJIJIIJI;
        if (view18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view18 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id.n8s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.LJIJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View view19 = this.LJJIJIIJI;
        if (view19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view19 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view19, R.id.hl9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.LJIJJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View view20 = this.LJJIJIIJI;
        if (view20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view20 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view20, R.id._1iy_res_0x7f0ab326);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.LJJIIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View view21 = this.LJJIJIIJI;
        if (view21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view21 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view21, R.id._5d1_res_0x7f0acb9b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.LJJIIJZLJL = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View view22 = this.LJIIL;
        if (view22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backPortraitBtn");
            view22 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view22, new ACListenerS66S0100000_29(this, 9));
        View view23 = this.LJJIJIIJI;
        if (view23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view23 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view23, R.id.v___res_0x7f0a9229);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        this.LJIJJLI = new ImageView(this.LIZ);
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 24.0f);
        ImageView imageView2 = this.LJIJJLI;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new ViewGroup.LayoutParams(iDip2Px, iDip2Px));
        ImageView imageView3 = this.LJIJJLI;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
            imageView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 999));
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = new FeedShareMoreFunctionDialog(this.LIZ);
        this.LJJIJLIJ = feedShareMoreFunctionDialog;
        Intrinsics.checkNotNull(feedShareMoreFunctionDialog);
        View view24 = (View) feedShareMoreFunctionDialog.LJIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(view24, "<get-inviteView>(...)");
        this.LJJ = view24;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog2 = this.LJJIJLIJ;
        Intrinsics.checkNotNull(feedShareMoreFunctionDialog2);
        View view25 = (View) feedShareMoreFunctionDialog2.LJIJJLI.getValue();
        Intrinsics.checkNotNullExpressionValue(view25, "<get-createGroupContainerView>(...)");
        this.LJJIIZI = view25;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog3 = this.LJJIJLIJ;
        Intrinsics.checkNotNull(feedShareMoreFunctionDialog3);
        View view26 = (View) feedShareMoreFunctionDialog3.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(view26, "<get-reportLayout>(...)");
        this.LJJIJ = view26;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog4 = this.LJJIJLIJ;
        Intrinsics.checkNotNull(feedShareMoreFunctionDialog4);
        View view27 = (View) feedShareMoreFunctionDialog4.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(view27, "<get-cameraView>(...)");
        this.LJJI = view27;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog5 = this.LJJIJLIJ;
        Intrinsics.checkNotNull(feedShareMoreFunctionDialog5);
        View view28 = (View) feedShareMoreFunctionDialog5.LJIILJJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(view28, "<get-volumeView>(...)");
        this.LJJIFFI = view28;
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null) {
            FeedShareRoomABInfo feedShareRoomABInfo = xrFeedShareLocalInfo.LIZJ;
        }
        ImageView imageView4 = this.LJIL;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
            imageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS73S0100000_36(this, 4));
        LIZLLL();
        XrRoomInfo xrRoomInfo = this.LJJIJL;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ.LJ()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = this.LJJIJL;
        if (xrRoomInfo2 != null) {
            strLJIIZILJ = xrRoomInfo2.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        C1814480xD1.LIZLLL(strLJIIZILJ);
        int i2 = R.drawable.__res_0x7f081f0c;
        if (z) {
            i = R.drawable.__res_0x7f081f0c;
        } else {
            i = R.drawable.__res_0x7f081f0a;
            i2 = R.drawable.__res_0x7f081f0b;
        }
        ImageView imageView5 = this.LJIJ;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micStatus");
            imageView5 = null;
        }
        imageView5.setImageResource(i);
        ImageView imageView6 = this.LJIJI;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
            imageView6 = null;
        }
        imageView6.setImageResource(i);
        ImageView imageView7 = this.LJIJJLI;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
            imageView7 = null;
        }
        imageView7.setImageResource(i2);
        final FeedShareEmojiDialog feedShareEmojiDialog = new FeedShareEmojiDialog(this.LIZ);
        this.LJJIZ = feedShareEmojiDialog;
        final XrRoomInfo xrRoomInfo3 = this.LJJIJL;
        Intrinsics.checkNotNullParameter(rootView2, "rootView");
        feedShareEmojiDialog.LJI = new C1362040lRH(feedShareEmojiDialog.LIZ);
        View view29 = (View) feedShareEmojiDialog.LJ.getValue();
        Intrinsics.checkNotNull(view29, "null cannot be cast to non-null type com.bytedance.android.xr.business.chat.view.XrEmojiRecyclerViewNew");
        RecyclerView recyclerView = (RecyclerView) view29;
        Context context = feedShareEmojiDialog.LIZ;
        C1362040lRH adapter = feedShareEmojiDialog.LJI;
        Intrinsics.checkNotNull(adapter);
        InterfaceC1812150x9G interfaceC1812150x9G = new InterfaceC1812150x9G() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareEmojiDialog$initEmojiShow$1
            @Override // X.InterfaceC1812150x9G
            public final void LIZ(final int i3, final int i4, final long j, final String secUid, final Emoji emoji) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEmojiShow x1 = ");
                sb.append(i3);
                sb.append(", y1 = ");
                sb.append(i4);
                sb.append(", imUid = ");
                sb.append(j);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "FeedShareEmojiDialog", StringBuilderCache.release(sb), 1);
                final FeedShareEmojiDialog feedShareEmojiDialog2 = feedShareEmojiDialog;
                final ViewGroup viewGroup3 = rootView2;
                final XrRoomInfo xrRoomInfo4 = xrRoomInfo3;
                C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.widget.dialog.FeedShareEmojiDialog$initEmojiShow$1$onEmojiShow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ViewGroup.LayoutParams layoutParams;
                        List<ServerRoomParticipant> listLJIILL;
                        C1746180vQr c1746180vQr = new C1746180vQr(feedShareEmojiDialog2.LIZ, viewGroup3);
                        c1746180vQr.LIZ(emoji);
                        XrRoomInfo xrRoomInfo5 = xrRoomInfo4;
                        if (xrRoomInfo5 != null && (listLJIILL = xrRoomInfo5.LJIILL()) != null) {
                            long j2 = j;
                            String secUid2 = secUid;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listLJIILL) {
                                ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                                if (serverRoomParticipant.isOnTheCall() || serverRoomParticipant.isAccepted()) {
                                    arrayList.add(obj);
                                }
                            }
                            if (arrayList.size() > 2) {
                                Intrinsics.checkNotNullParameter(secUid2, "secUid");
                                XrUserManager.LJI(j2, secUid2, new C1812590x9y(c1746180vQr));
                            } else {
                                AvatarImageView avatarImageView = c1746180vQr.LJ;
                                if (avatarImageView != null) {
                                    C1822360xPj.LJFF(avatarImageView);
                                }
                            }
                        }
                        View view30 = c1746180vQr.LIZJ;
                        if (view30 != null) {
                            layoutParams = view30.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        final View view31 = c1746180vQr.LIZJ;
                        if (view31 != null) {
                            int i5 = i3;
                            int i6 = i4;
                            final ViewGroup viewGroup4 = viewGroup3;
                            view31.setX(i5);
                            view31.setY(i6);
                            viewGroup4.addView(view31, layoutParams);
                            TimonTransmit.android_view_View_postDelayed(view31, new Runnable() { // from class: X.07lI
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, view31);
                                }
                            }, PageSessionHandleDelay.DEFAULT);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        recyclerView.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(6, 1));
        recyclerView.setAdapter(adapter);
        C1814720xDP.LIZ().LIZIZ(context, adapter, interfaceC1812150x9G);
        C1814720xDP.LIZ().LIZLLL();
        ImageView imageView8 = this.LJIJJ;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiView");
            imageView8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView8, new ACListenerS66S0100000_29(this, 8));
        FeedShareExitDialog feedShareExitDialog = new FeedShareExitDialog(this.LIZ);
        this.LJJIL = feedShareExitDialog;
        Intrinsics.checkNotNull(feedShareExitDialog);
        View view30 = (View) feedShareExitDialog.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(view30, "<get-closeView>(...)");
        this.LJJII = view30;
        FeedShareExitDialog feedShareExitDialog2 = this.LJJIL;
        Intrinsics.checkNotNull(feedShareExitDialog2);
        View view31 = (View) feedShareExitDialog2.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(view31, "<get-floatWindowView>(...)");
        this.LJJIII = view31;
        Context context2 = this.LIZ;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation((Activity) context2) == 0) {
            this.LJJJJ = 0;
            ViewGroup viewGroup3 = this.LJFF;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("landscapeLayout");
                viewGroup3 = null;
            }
            viewGroup3.setVisibility(0);
            ViewGroup viewGroup4 = this.LJ;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitLayout");
                viewGroup4 = null;
            }
            viewGroup4.setVisibility(8);
        }
        View view32 = this.LJIIJ;
        if (view32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLayout");
            view32 = null;
        }
        C1826506yq.LIZ(this.LIZ, view32);
        C1811890x8q c1811890x8q = new C1811890x8q();
        this.LJJIJIL = c1811890x8q;
        View view33 = this.LJJIJIIJI;
        if (view33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view33 = null;
        }
        Intrinsics.checkNotNullParameter(view33, "view");
        c1811890x8q.LIZ = view33;
        c1811890x8q.LJJIIZ = "FeedShareInterPanelContainer";
        C1811750x8c visibleChanger = this.LJJJJJ;
        Intrinsics.checkNotNullParameter(visibleChanger, "visibleChanger");
        c1811890x8q.LIZIZ = visibleChanger;
        c1811890x8q.LJJI = new InterfaceC1811970x8y() { // from class: X.0x8m
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJI;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeFeedView");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LIZLLL = new InterfaceC1811970x8y() { // from class: X.0x8Z
            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                ImageView imageView9 = this.LIZ.LJIJ;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("micStatus");
                    return null;
                }
                return imageView9;
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
                String strLJIIZILJ2;
                int i3;
                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
                XrRoomInfo xrRoomInfo4 = this.LIZ.LJJIJL;
                ImageView imageView9 = null;
                if (xrRoomInfo4 != null) {
                    strLJIIZILJ2 = xrRoomInfo4.LJIIZILJ();
                } else {
                    strLJIIZILJ2 = null;
                }
                C1814480xD1.LIZLLL(strLJIIZILJ2);
                int i4 = R.drawable.__res_0x7f081f0c;
                if (z2) {
                    i3 = R.drawable.__res_0x7f081f0c;
                } else {
                    i3 = R.drawable.__res_0x7f081f0a;
                }
                XrRoomInfo xrRoomInfo5 = this.LIZ.LJJIJL;
                if (xrRoomInfo5 == null || (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo5.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ2.LJ()) {
                    i4 = R.drawable.__res_0x7f081f0b;
                }
                ImageView imageView10 = this.LIZ.LJIJ;
                if (imageView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("micStatus");
                    imageView10 = null;
                }
                imageView10.setImageResource(i3);
                ImageView imageView11 = this.LIZ.LJIJI;
                if (imageView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                    imageView11 = null;
                }
                imageView11.setImageResource(i3);
                ImageView imageView12 = this.LIZ.LJIJJLI;
                if (imageView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                } else {
                    imageView9 = imageView12;
                }
                imageView9.setImageResource(i4);
            }
        };
        c1811890x8q.LJ = new InterfaceC1811970x8y() { // from class: X.0x8a
            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                ImageView imageView9 = this.LIZ.LJIJI;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                    return null;
                }
                return imageView9;
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
                String strLJIIZILJ2;
                int i3;
                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
                XrRoomInfo xrRoomInfo4 = this.LIZ.LJJIJL;
                ImageView imageView9 = null;
                if (xrRoomInfo4 != null) {
                    strLJIIZILJ2 = xrRoomInfo4.LJIIZILJ();
                } else {
                    strLJIIZILJ2 = null;
                }
                C1814480xD1.LIZLLL(strLJIIZILJ2);
                int i4 = R.drawable.__res_0x7f081f0c;
                if (z2) {
                    i3 = R.drawable.__res_0x7f081f0c;
                } else {
                    i3 = R.drawable.__res_0x7f081f0a;
                }
                XrRoomInfo xrRoomInfo5 = this.LIZ.LJJIJL;
                if (xrRoomInfo5 == null || (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo5.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ2.LJ()) {
                    i4 = R.drawable.__res_0x7f081f0b;
                }
                ImageView imageView10 = this.LIZ.LJIJ;
                if (imageView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("micStatus");
                    imageView10 = null;
                }
                imageView10.setImageResource(i3);
                ImageView imageView11 = this.LIZ.LJIJI;
                if (imageView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
                    imageView11 = null;
                }
                imageView11.setImageResource(i3);
                ImageView imageView12 = this.LIZ.LJIJJLI;
                if (imageView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
                } else {
                    imageView9 = imageView12;
                }
                imageView9.setImageResource(i4);
            }
        };
        c1811890x8q.LIZJ = new InterfaceC1811970x8y() { // from class: X.0x8b
            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJI;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraView");
                    return null;
                }
                return view34;
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog6 = this.LIZ.LJJIJLIJ;
                if (feedShareMoreFunctionDialog6 != null) {
                    feedShareMoreFunctionDialog6.LJ(z2);
                }
            }
        };
        c1811890x8q.LJIIIIZZ = new InterfaceC1811970x8y() { // from class: X.0x8g
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJ;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inviteView");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJIIJ = new InterfaceC1811970x8y() { // from class: X.0x8d
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                ImageView imageView9 = this.LIZ.LJIILIIL;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenView");
                    return null;
                }
                return imageView9;
            }
        };
        c1811890x8q.LJIL = new InterfaceC1811970x8y() { // from class: X.0x8h
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJIFFI;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("volumeView");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJJ = new InterfaceC1811970x8y() { // from class: X.0x8e
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                ImageView imageView9 = this.LIZ.LJIL;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                    return null;
                }
                return imageView9;
            }
        };
        new InterfaceC1811970x8y() { // from class: X.0x8f
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                TextView textView = this.LIZ.LJJIIZ;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("debugInfoTextView");
                    return null;
                }
                return textView;
            }
        };
        c1811890x8q.LJJIII = new InterfaceC1811970x8y() { // from class: X.0x8i
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJIIIIZZ;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backRecommendFeedView");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJIJJ = new InterfaceC1811970x8y() { // from class: X.0x8j
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJIIIZ;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("floatWindow");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJIJJLI = new InterfaceC1811970x8y() { // from class: X.0x8k
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJIII;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("goFloatWindow");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJJIFFI = new InterfaceC1811970x8y() { // from class: X.0x8l
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJII;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("exitView");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJJIIJ = new InterfaceC1811970x8y() { // from class: X.0x8n
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJIIZI;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("createGroupView");
                    return null;
                }
                return view34;
            }
        };
        c1811890x8q.LJJIIJZLJL = new InterfaceC1811970x8y() { // from class: X.0x8o
            @Override // X.InterfaceC1811970x8y
            public final void LIZ(boolean z2) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZIZ(Integer num, String str) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LIZJ(Integer num) {
            }

            @Override // X.InterfaceC1811970x8y
            public final void LJJIZ() {
            }

            @Override // X.InterfaceC1811970x8y
            public final View getView() {
                View view34 = this.LIZ.LJJIJ;
                if (view34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reportView");
                    return null;
                }
                return view34;
            }
        };
        LJIJJ(new FeedShareInterPanelContainer$attach$1(this.LIZLLL), new FeedShareInterPanelContainer$attach$2(this.LIZLLL));
        boolean zLJI = XrFeedShareSceneManager.LJI();
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        View view34 = this.LJI;
        if (view34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeFeedView");
            view34 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, view34, false, this.LIZ.getResources().getString(R.string.__res_0x7f11b9ce), this.LIZJ, false, 100);
        View view35 = this.LJIIIZ;
        if (view35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatWindow");
            view35 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, view35, false, this.LIZ.getResources().getString(R.string.__res_0x7f11bb1f), this.LIZJ, false, 100);
        View view36 = this.LJJI;
        if (view36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraView");
            view36 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 3, view36, false, this.LIZ.getResources().getString(R.string.__res_0x7f11ba08), this.LIZJ, false, 100);
        ImageView imageView9 = this.LJIJ;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micStatus");
            imageView9 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 2, imageView9, false, this.LIZ.getResources().getString(R.string.__res_0x7f11bae7), this.LIZJ, false, 36);
        ImageView imageView10 = this.LJIJI;
        if (imageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landScapeMicStatus");
            imageView10 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 2, imageView10, false, this.LIZ.getResources().getString(R.string.__res_0x7f11bae7), this.LIZJ, false, 36);
        ImageView imageView11 = this.LJIJJLI;
        if (imageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("microphoneViewExternal");
            imageView11 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 2, imageView11, false, this.LIZ.getResources().getString(R.string.__res_0x7f11bae7), this.LIZJ, false, 36);
        View view37 = this.LJJIFFI;
        if (view37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeView");
            view37 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 3, view37, false, this.LIZ.getResources().getString(R.string.__res_0x7f11baf7), this.LIZJ, false, 100);
        View view38 = this.LJJ;
        if (view38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteView");
            view38 = null;
        }
        Resources resources = this.LIZ.getResources();
        int i3 = R.string.__res_0x7f11ba1d;
        C1812410x9g.LJFF(c1812410x9g, 4, view38, false, resources.getString(R.string.__res_0x7f11ba1d), this.LIZJ, false, 100);
        String string = this.LIZ.getResources().getString(R.string.__res_0x7f11b9c6);
        ImageView imageView12 = this.LJIILIIL;
        if (imageView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            imageView12 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, imageView12, false, string, this.LIZJ, false, 36);
        String string2 = this.LIZ.getResources().getString(R.string.__res_0x7f11b9d8);
        ImageView imageView13 = this.LJIL;
        if (imageView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
            imageView13 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, imageView13, false, string2, this.LIZJ, false, 36);
        String string3 = this.LIZ.getResources().getString(R.string.__res_0x7f11b9d0);
        ImageView imageView14 = this.LJIJJ;
        if (imageView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiView");
            imageView14 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, imageView14, false, string3, this.LIZJ, false, 36);
        Resources resources2 = this.LIZ.getResources();
        if (zLJI) {
            i3 = R.string.__res_0x7f11b9d5;
        }
        String string4 = resources2.getString(i3);
        LinearLayout linearLayout = this.LJIILL;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputTextContainer");
            linearLayout = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, linearLayout, false, string4, this.LIZJ, false, 36);
        View view39 = this.LJJII;
        if (view39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitView");
            view39 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, view39, false, this.LIZ.getResources().getString(R.string.__res_0x7f11ba47), this.LIZJ, false, 100);
        View view40 = this.LJJIII;
        if (view40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goFloatWindow");
            view40 = null;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, view40, false, this.LIZ.getResources().getString(R.string.__res_0x7f11ba8c), this.LIZJ, false, 100);
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        ViewStub viewStub = this.LJJIIJZLJL;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showInteractiveViewStub");
            viewStub = null;
        }
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJII(lifecycleOwner, viewStub);
        }
    }

    @Override // X.InterfaceC1811550x8I
    public final void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
        C1811640x8R c1811640x8R = (C1811640x8R) this.LJJJIL.getValue();
        ImageView imageView = this.LJIILIIL;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            imageView = null;
        }
        c1811640x8R.LIZ(xrTogetherFeedActivityInfo, xrTogetherFeedActivityCallback, imageView, this.LIZ);
    }

    public final void LJIJJ(Function1<? super View, Unit> onInputTextClick, Function1<? super View, Unit> onInputInviteClick) {
        int i;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i4;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        Intrinsics.checkNotNullParameter(onInputTextClick, "onInputTextClick");
        Intrinsics.checkNotNullParameter(onInputInviteClick, "onInputInviteClick");
        Resources resources = this.LIZ.getResources();
        if (resources == null) {
            return;
        }
        XrFeedShareSceneManager.a.getClass();
        boolean zLJI = XrFeedShareSceneManager.LJI();
        ImageView imageView = this.LJIILIIL;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenView");
            imageView = null;
        }
        if (zLJI) {
            XrRoomInfo xrRoomInfo = this.LJJIJL;
            if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI2.LJII()) {
                i4 = R.drawable.__res_0x7f0875a5;
            } else {
                i4 = R.drawable.__res_0x7f0875a3;
            }
            Integer num = this.LJJJJI;
            if (num == null || i4 != num.intValue()) {
                imageView.setImageResource(i4);
                this.LJJJJI = Integer.valueOf(i4);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ed1);
                    layoutParams.height = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ed1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                }
            }
        } else {
            XrRoomInfo xrRoomInfo2 = this.LJJIJL;
            if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo2.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII()) {
                i = R.drawable.__res_0x7f0875a2;
            } else {
                i = R.drawable.__res_0x7f0875a4;
            }
            Integer num2 = this.LJJJJI;
            if (num2 == null || i != num2.intValue()) {
                imageView.setImageResource(i);
                this.LJJJJI = Integer.valueOf(i);
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ed2);
                    layoutParams2.height = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ed2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                }
            }
        }
        if (Intrinsics.areEqual(this.LJJJJIZL, Boolean.valueOf(zLJI))) {
            return;
        }
        ViewGroup viewGroup = this.LJIILJJIL;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputContainer");
            viewGroup = null;
        }
        if (zLJI) {
            viewGroup.setBackgroundResource(R.drawable.__res_0x7f0875b7);
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams2.setMarginStart(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ecc));
                marginLayoutParams2.setMarginEnd(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ecc));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams2);
            }
        } else {
            viewGroup.setBackgroundResource(0);
            ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams.setMarginStart(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ecd));
                marginLayoutParams.setMarginEnd(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ecd));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            }
        }
        LinearLayout linearLayout = this.LJIILL;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputTextContainer");
            linearLayout = null;
        }
        if (zLJI) {
            linearLayout.setBackgroundResource(0);
            linearLayout.setGravity(8388627);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(onInputTextClick, linearLayout, 180));
        } else {
            linearLayout.setBackgroundResource(R.drawable.__res_0x7f0875b7);
            linearLayout.setGravity(17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(onInputInviteClick, linearLayout, 181));
        }
        ImageView imageView3 = this.LJIILLIIL;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputInviteIcon");
            imageView3 = null;
        }
        int i5 = 8;
        if (zLJI) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView3.setVisibility(i2);
        TextView textView = this.LJIIZILJ;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputTextView");
            textView = null;
        }
        if (zLJI) {
            textView.setPadding(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ece), 0, 0, 0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06253c));
            textView.setText(R.string.__res_0x7f11ba10);
        } else {
            textView.setPadding(0, 0, 0, 0);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstTextInverse));
            textView.setText(R.string.__res_0x7f11ba1d);
        }
        ImageView imageView4 = this.LJIJ;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("micStatus");
            imageView4 = null;
        }
        if (zLJI) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView4.setVisibility(i3);
        ImageView imageView5 = this.LJIJJ;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiView");
            imageView5 = null;
        }
        if (zLJI) {
            i5 = 0;
        }
        imageView5.setVisibility(i5);
        ImageView imageView6 = this.LJIL;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
        } else {
            imageView2 = imageView6;
        }
        if (zLJI) {
            imageView2.setPadding(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ed0), 0, resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ecf), 0);
            imageView2.setImageResource(R.drawable.__res_0x7f08750b);
        } else {
            imageView2.setPadding(resources.getDimensionPixelOffset(R.dimen.__res_0x7f070ed0), 0, 0, 0);
            imageView2.setImageResource(R.drawable.__res_0x7f08750c);
        }
        this.LJJJJIZL = Boolean.valueOf(zLJI);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0x8c] */
    public FeedShareInterPanelContainer(XrAvCallActivity context, Lifecycle lifecycle, XrAvCallActivity lifecycleOwner, String callId, AvCallViewDelegate$getComponentListener$1 componentListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(componentListener, "componentListener");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = callId;
        this.LIZLLL = componentListener;
        this.LJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(126));
        this.LJJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(125));
        this.LJJJJ = context.getResources().getConfiguration().orientation;
        this.LJJJJJ = new InterfaceC1811900x8r() { // from class: X.0x8c
            @Override // X.InterfaceC1811900x8r
            public final void LLILZLL() {
            }

            @Override // X.InterfaceC1811900x8r
            public final void LLILZIL(boolean z) {
                if (z) {
                    this.LIZ.LIZLLL();
                    return;
                }
                FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = this.LIZ.LJJIJLIJ;
                if (feedShareMoreFunctionDialog == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(feedShareMoreFunctionDialog);
            }
        };
    }
}
