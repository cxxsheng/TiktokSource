package com.bytedance.android.xr.fusion.view;

import X.C1811190x7i;
import X.C1812410x9g;
import X.C1814110xCQ;
import X.C1814150xCU;
import X.C1814160xCV;
import X.C1814480xD1;
import X.C1816190xFm;
import X.C1816820xGn;
import X.C1820480xMh;
import X.C1821260xNx;
import X.C1821310xO2;
import X.C1821510xOM;
import X.C1821640xOZ;
import X.C1821650xOa;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1824750xTa;
import X.C1828450xZY;
import X.HandlerC1821330xO4;
import X.HandlerC791110Utu;
import X.InterfaceC1817040xH9;
import X.InterfaceC1818620xJh;
import X.InterfaceC1819490xL6;
import X.InterfaceC1821100xNh;
import X.InterfaceC1821270xNy;
import X.InterfaceC1823580xRh;
import X.InterpolatorC836960Wlf;
import X.RunnableC1821390xOA;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.feedshare.FeedShareFloatWindowInviteFriendView;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS69S0200100_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFeedShareFloatWindowSceneDispatcher implements InterfaceC1821270xNy, InterfaceC1821100xNh {
    public static final /* synthetic */ int B = 0;
    public final RunnableC1821390xOA A;
    public final Context a;
    public final FrameLayout b;
    public final List<C1821510xOM> c;
    public final XrRoomInfo d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final LinearLayout i;
    public final LinearLayout j;
    public final ImageView k;
    public final FeedShareFloatWindowInviteFriendView l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f7394m;
    public final OvalClipImageView n;
    public final TextView o;
    public final FrameLayout p;
    public final FrameLayout q;
    public boolean r;
    public IXrPreviewUIEventCallback s;

    /* renamed from: t, reason: collision with root package name */
    public final C1821640xOZ f7395t;
    public final CopyOnWriteArrayList<MemberInfoDisplayView> u;
    public final List<Long> v;
    public final C1821310xO2 w;
    public final Lazy x;
    public final Lazy y;
    public boolean z;

    @Override // X.InterfaceC1821270xNy
    public final void LIZ(long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJI(long j, RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    public final HandlerC1821330xO4 LJIIZILJ() {
        return (HandlerC1821330xO4) this.y.getValue();
    }

    public final View LJIJ() {
        return (View) this.x.getValue();
    }

    public final void LJIILIIL() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            QmiHandler.removeMessages2(LJIIZILJ(), 20013);
            IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.s;
            if (iXrPreviewUIEventCallback != null) {
                iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.CLOSE_VOIP.getValue(), null);
            }
        }
    }

    public final void LJIILJJIL() {
        boolean z;
        LinearLayout linearLayout = this.i;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            QmiHandler.removeMessages2(LJIIZILJ(), 20013);
            IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.s;
            if (iXrPreviewUIEventCallback != null) {
                iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.INVITE.getValue(), null);
            }
            LJIL();
            return;
        }
        if (this.r) {
            return;
        }
        LJIIJ(null);
    }

    public final void LJIILL() {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        LinearLayout linearLayout = this.j;
        boolean z = false;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            XrRoomInfo xrRoomInfo = this.d;
            if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LJ()) {
                z = true;
            }
            XrRoomInfo xrRoomInfo2 = this.d;
            if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ.LJIIJ(1, "", !z);
            }
            LJIL();
        }
    }

    public final void LJIILLIIL() {
        LinearLayout linearLayout = this.f;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            QmiHandler.removeMessages2(LJIIZILJ(), 20013);
            IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.s;
            if (iXrPreviewUIEventCallback != null) {
                iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.RECOVERY_FULL_SCREEN.getValue(), null);
            }
        }
    }

    public final void LJIL() {
        XrRtcLogger.LIZ.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "resetClearFloatWindowTask");
        QmiHandler.removeMessages2(LJIIZILJ(), 20013);
        LJIIZILJ().sendMessageDelayed(Message.obtain(LJIIZILJ(), 20013), PageSessionHandleDelay.DEFAULT);
    }

    public final void LJIIL() {
        boolean z;
        FrameLayout frameLayout = this.f7394m;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            XrRoomInfo xrRoomInfo = this.d;
            if (xrRoomInfo != null && xrRoomInfo.LJJJJZ()) {
                return;
            }
            QmiHandler.removeMessages2(LJIIZILJ(), 20013);
            IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.s;
            if (iXrPreviewUIEventCallback != null) {
                iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.SHOW_IM_CHAT.getValue(), null);
            }
            FrameLayout frameLayout2 = this.f7394m;
            if (frameLayout2 != null) {
                C1822360xPj.LJFF(frameLayout2);
            }
            QmiHandler.removeCallbacks2(LJIIZILJ(), this.A);
            return;
        }
        LJIIJ(null);
    }

    public final void LJIJI() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 1002));
        }
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS40S0100000_2(this, 1003));
        }
        LinearLayout linearLayout3 = this.i;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS40S0100000_2(this, 1004));
        }
        LinearLayout linearLayout4 = this.j;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS40S0100000_2(this, 1005));
        }
        FrameLayout frameLayout = this.f7394m;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1006));
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void onDetach() {
        XrChatMsgPresenter xrChatMsgPresenterLJIIL;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "onDetach");
        C1821640xOZ c1821640xOZ = this.f7395t;
        if (c1821640xOZ != null) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", "onFloatWindowDestroyed", 1);
            HandlerC791110Utu handlerC791110Utu = c1821640xOZ.f;
            if (handlerC791110Utu != null) {
                QmiHandler.removeMessages2(handlerC791110Utu, 2002);
            }
            c1821640xOZ.f = null;
            c1821640xOZ.c = null;
        }
        this.b.setLayoutTransition(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, LJIJ());
        Iterator<MemberInfoDisplayView> it = this.u.iterator();
        while (it.hasNext()) {
            MemberInfoDisplayView next = it.next();
            Intrinsics.checkNotNull(next);
            C1822360xPj.LIZ(next);
        }
        XrRoomInfo xrRoomInfo = this.d;
        if (xrRoomInfo != null && (xrChatMsgPresenterLJIIL = xrRoomInfo.LJIIL()) != null) {
            xrChatMsgPresenterLJIIL.LIZIZ.remove("XrFeedShareFloatWindowSceneDispatcher");
            xrChatMsgPresenterLJIIL.LIZJ.clear();
        }
        this.r = true;
    }

    @Override // X.InterfaceC1821270xNy
    public final void onAttach() {
        String strLJIIZILJ;
        XrChatMsgPresenter xrChatMsgPresenterLJIIL;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "onAttach");
        FrameLayout frameLayout = this.f7394m;
        if (frameLayout != null) {
            C1822360xPj.LJFF(frameLayout);
        }
        QmiHandler.removeCallbacks2(LJIIZILJ(), this.A);
        if (!Intrinsics.areEqual(LJIJ().getParent(), this.b)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttach addView(rootView) ");
            sb.append(LJIJ().getParent());
            xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.setMarginStart((int) C1814110xCQ.LIZ(Float.valueOf(8.0f)));
            layoutParams.setMarginEnd((int) C1814110xCQ.LIZ(Float.valueOf(8.0f)));
            View viewLJIJ = LJIJ();
            Intrinsics.checkNotNullExpressionValue(viewLJIJ, "<get-rootView>(...)");
            C1822360xPj.LIZ(viewLJIJ);
            this.b.addView(LJIJ(), layoutParams);
        }
        LJJI(this.c);
        LJIJI();
        LJJIFFI();
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "initMicStatus");
        XrRoomInfo xrRoomInfo = this.d;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LJ()) {
            C1814480xD1.LIZLLL(this.d.LJIIZILJ());
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setImageDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f081f04));
            }
        } else {
            XrRoomInfo xrRoomInfo2 = this.d;
            if (xrRoomInfo2 != null) {
                strLJIIZILJ = xrRoomInfo2.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            C1814480xD1.LIZLLL(strLJIIZILJ);
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setImageDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f081f05));
            }
        }
        C1821640xOZ c1821640xOZ = this.f7395t;
        if (c1821640xOZ != null) {
            c1821640xOZ.LJIIIZ(this.c, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
        }
        XrRoomInfo xrRoomInfo3 = this.d;
        if (xrRoomInfo3 != null && (xrChatMsgPresenterLJIIL = xrRoomInfo3.LJIIL()) != null) {
            xrChatMsgPresenterLJIIL.LIZJ("XrFeedShareFloatWindowSceneDispatcher", this);
        }
    }

    public final void LJJIFFI() {
        int i;
        MemberInfoDisplayView next;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewByMemberList, memberViewList.size = ");
        sb.append(this.u.size());
        sb.append(", memberList.size = ");
        sb.append(this.c);
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
        List<C1821510xOM> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C1821510xOM) it.next()).LIZ));
        }
        CopyOnWriteArrayList<MemberInfoDisplayView> copyOnWriteArrayList = this.u;
        ArrayList arrayList2 = new ArrayList();
        Iterator<MemberInfoDisplayView> it2 = copyOnWriteArrayList.iterator();
        while (true) {
            Long lValueOf = null;
            if (!it2.hasNext()) {
                break;
            }
            MemberInfoDisplayView next2 = it2.next();
            C1821510xOM currentModel = next2.getCurrentModel();
            if (currentModel != null) {
                lValueOf = Long.valueOf(currentModel.LIZ);
            }
            if (!CollectionsKt___CollectionsKt.contains(arrayList, lValueOf)) {
                arrayList2.add(next2);
            }
        }
        copyOnWriteArrayList.removeAll(arrayList2);
        Iterator<T> it3 = this.c.iterator();
        while (true) {
            i = 0;
            if (!it3.hasNext()) {
                break;
            }
            C1821510xOM c1821510xOM = (C1821510xOM) it3.next();
            long j = c1821510xOM.LIZ;
            Iterator<MemberInfoDisplayView> it4 = this.u.iterator();
            while (true) {
                if (it4.hasNext()) {
                    next = it4.next();
                    C1821510xOM currentModel2 = next.getCurrentModel();
                    if (currentModel2 != null && currentModel2.LIZ == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MemberInfoDisplayView memberInfoDisplayView = next;
            if (memberInfoDisplayView == null) {
                C1821650xOa c1821650xOa = new C1821650xOa(this.a, this.c, this.d, new ALambdaS867S0100000_36(this, 157));
                c1821650xOa.LJI(c1821510xOM);
                this.u.add(c1821650xOa);
            } else {
                memberInfoDisplayView.LJI(c1821510xOM);
                memberInfoDisplayView.LJFF();
            }
        }
        FrameLayout frameLayout = this.q;
        Iterator<MemberInfoDisplayView> it5 = this.u.iterator();
        while (it5.hasNext()) {
            int i2 = i + 1;
            MemberInfoDisplayView next3 = it5.next();
            if (!Intrinsics.areEqual(next3.getParent(), frameLayout)) {
                Intrinsics.checkNotNull(next3);
                C1822360xPj.LIZ(next3);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                next3.setVisibility(8);
                if (frameLayout != null) {
                    frameLayout.addView(next3, i, layoutParams);
                }
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIIZZ(C1811190x7i changes) {
        Intrinsics.checkNotNullParameter(changes, "changes");
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIZ(IXrPreviewUIEventCallback iXrPreviewUIEventCallback) {
        XrRtcLogger.LIZ.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "setUIEventListener");
        this.s = iXrPreviewUIEventCallback;
    }

    public final void LJIIJ(Boolean bool) {
        XrRtcLogger.LIZ.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "changeFloatWindowControlStatus");
        if (bool != null) {
            if (bool.booleanValue()) {
                LJJ(true, false);
                LJIL();
                return;
            } else {
                LJJ(false, false);
                return;
            }
        }
        if (this.r) {
            LJJ(true, true);
            LJIL();
        } else {
            LJJ(false, true);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJFF(List<C1821510xOM> memberList) throws Resources.NotFoundException {
        String roomId;
        String roomId2;
        String roomId3;
        String roomId4;
        XrChatMsgPresenter xrChatMsgPresenterLJIIL;
        ServerRoom serverRoom;
        String roomId5;
        ServerRoom serverRoom2;
        ServerRoom serverRoom3;
        ServerRoom serverRoom4;
        ServerRoom serverRoom5;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        XrRtcLogger.LIZ.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "initDisplayLayout");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        Float fValueOf = Float.valueOf(8.0f);
        layoutParams.setMarginStart((int) C1814110xCQ.LIZ(fValueOf));
        layoutParams.setMarginEnd((int) C1814110xCQ.LIZ(fValueOf));
        this.b.addView(LJIJ(), layoutParams);
        LJJI(memberList);
        LJIJI();
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        LinearLayout linearLayout = this.e;
        String string = this.a.getResources().getString(R.string.__res_0x7f11b9ce);
        XrRoomInfo xrRoomInfo = this.d;
        String str = "";
        if (xrRoomInfo == null || (serverRoom5 = xrRoomInfo.LIZJ) == null || (roomId = serverRoom5.getRoomId()) == null) {
            roomId = "";
        }
        C1812410x9g.LJFF(c1812410x9g, 4, linearLayout, false, string, roomId, false, 100);
        LinearLayout linearLayout2 = this.f;
        String string2 = this.a.getResources().getString(R.string.__res_0x7f11b9d2);
        XrRoomInfo xrRoomInfo2 = this.d;
        if (xrRoomInfo2 == null || (serverRoom4 = xrRoomInfo2.LIZJ) == null || (roomId2 = serverRoom4.getRoomId()) == null) {
            roomId2 = "";
        }
        C1812410x9g.LJFF(c1812410x9g, 4, linearLayout2, false, string2, roomId2, false, 100);
        LinearLayout linearLayout3 = this.i;
        String string3 = this.a.getResources().getString(R.string.__res_0x7f11ba1d);
        XrRoomInfo xrRoomInfo3 = this.d;
        if (xrRoomInfo3 == null || (serverRoom3 = xrRoomInfo3.LIZJ) == null || (roomId3 = serverRoom3.getRoomId()) == null) {
            roomId3 = "";
        }
        C1812410x9g.LJFF(c1812410x9g, 4, linearLayout3, false, string3, roomId3, false, 100);
        LinearLayout linearLayout4 = this.j;
        String string4 = this.a.getResources().getString(R.string.__res_0x7f11baff);
        XrRoomInfo xrRoomInfo4 = this.d;
        if (xrRoomInfo4 == null || (serverRoom2 = xrRoomInfo4.LIZJ) == null || (roomId4 = serverRoom2.getRoomId()) == null) {
            roomId4 = "";
        }
        C1812410x9g.LJFF(c1812410x9g, 4, linearLayout4, false, string4, roomId4, false, 100);
        View viewLJIJ = LJIJ();
        String string5 = this.a.getResources().getString(R.string.__res_0x7f11b9eb);
        XrRoomInfo xrRoomInfo5 = this.d;
        if (xrRoomInfo5 != null && (serverRoom = xrRoomInfo5.LIZJ) != null && (roomId5 = serverRoom.getRoomId()) != null) {
            str = roomId5;
        }
        C1812410x9g.LJFF(c1812410x9g, 4, viewLJIJ, false, string5, str, false, 100);
        LJJIFFI();
        C1821640xOZ c1821640xOZ = this.f7395t;
        if (c1821640xOZ != null) {
            c1821640xOZ.LJIIIZ(memberList, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
        }
        XrRoomInfo xrRoomInfo6 = this.d;
        if (xrRoomInfo6 != null && (xrChatMsgPresenterLJIIL = xrRoomInfo6.LJIIL()) != null) {
            xrChatMsgPresenterLJIIL.LIZJ("XrFeedShareFloatWindowSceneDispatcher", this);
        }
    }

    public final void LJJI(List<C1821510xOM> list) {
        List imUids;
        List imSecUids;
        C1814160xCV c1814160xCV;
        OvalClipImageView ovalClipImageView;
        OvalClipImageView ovalClipImageView2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewByMemberList, memberList.size = ");
        sb.append(list.size());
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        for (C1821510xOM c1821510xOM : list) {
            if (c1821510xOM.LIZLLL == CallerState.ACCEPTED && c1821510xOM.LIZ != XrUserManager.LIZJ()) {
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateViewByMemberList, ACCEPTED member.uid = ");
                sb2.append(c1821510xOM.LIZ);
                xrRtcLogger2.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", StringBuilderCache.release(sb2));
                Long lValueOf = Long.valueOf(c1821510xOM.LIZ);
                String str = c1821510xOM.LIZIZ;
                if (str == null) {
                    str = "";
                }
                arrayList.add(new C1816190xFm(lValueOf, str, null));
            }
        }
        FeedShareFloatWindowInviteFriendView feedShareFloatWindowInviteFriendView = this.l;
        if (feedShareFloatWindowInviteFriendView != null) {
            List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
            if (!feedShareFloatWindowInviteFriendView.e) {
                feedShareFloatWindowInviteFriendView.c.setLayoutManager(new FeedShareFloatWindowInviteFriendView.AdvanceLinearLayoutManager(XQContext.INSTANCE.getContextSecurity()));
                feedShareFloatWindowInviteFriendView.c.setAdapter(feedShareFloatWindowInviteFriendView.d);
                feedShareFloatWindowInviteFriendView.c.setItemAnimator(new C1824750xTa());
                if (feedShareFloatWindowInviteFriendView.c.getItemDecorationCount() == 0) {
                    feedShareFloatWindowInviteFriendView.c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0xS3
                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            super.getItemOffsets(outRect, view, parent, state);
                            outRect.right = -C1814120xCR.LIZ(8).intValue();
                        }
                    });
                }
                feedShareFloatWindowInviteFriendView.e = true;
            }
            ((ArrayList) feedShareFloatWindowInviteFriendView.f).clear();
            ((ArrayList) feedShareFloatWindowInviteFriendView.f).addAll(arrayList);
            XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
            String str2 = feedShareFloatWindowInviteFriendView.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("lastSubmitData update, lastSubmitData=");
            sb3.append(feedShareFloatWindowInviteFriendView.f);
            xrRtcLogger3.LJI(str2, StringBuilderCache.release(sb3));
            if (listReversed.size() >= 3) {
                List listSubList = listReversed.subList(listReversed.size() - 3, listReversed.size());
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C1816190xFm) it.next()).LIZ);
                }
                imUids = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
            } else {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
                Iterator it2 = listReversed.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C1816190xFm) it2.next()).LIZ);
                }
                imUids = CollectionsKt___CollectionsKt.filterNotNull(arrayList3);
            }
            if (listReversed.size() >= 3) {
                List listSubList2 = listReversed.subList(listReversed.size() - 3, listReversed.size());
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList2, 10));
                Iterator it3 = listSubList2.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((C1816190xFm) it3.next()).LIZIZ);
                }
                imSecUids = CollectionsKt___CollectionsKt.filterNotNull(arrayList4);
            } else {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
                Iterator it4 = listReversed.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((C1816190xFm) it4.next()).LIZIZ);
                }
                imSecUids = CollectionsKt___CollectionsKt.filterNotNull(arrayList5);
            }
            int size = ((ArrayList) feedShareFloatWindowInviteFriendView.f).size();
            for (int i = 0; i < size; i++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = feedShareFloatWindowInviteFriendView.c.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition instanceof C1814160xCV) {
                    c1814160xCV = (C1814160xCV) viewHolderFindViewHolderForAdapterPosition;
                } else {
                    c1814160xCV = null;
                }
                if (((ArrayList) feedShareFloatWindowInviteFriendView.f).size() > 1) {
                    if (c1814160xCV != null && (ovalClipImageView2 = c1814160xCV.d) != null) {
                        ovalClipImageView2.setStrokeStyle(1);
                    }
                } else if (c1814160xCV != null && (ovalClipImageView = c1814160xCV.d) != null) {
                    ovalClipImageView.setStrokeStyle(0);
                }
            }
            C1814150xCU c1814150xCU = feedShareFloatWindowInviteFriendView.d;
            c1814150xCU.getClass();
            Intrinsics.checkNotNullParameter(imUids, "imUids");
            Intrinsics.checkNotNullParameter(imSecUids, "imSecUids");
            final ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(c1814150xCU.a);
            c1814150xCU.a.clear();
            c1814150xCU.a.addAll(imUids);
            c1814150xCU.b.clear();
            c1814150xCU.b.addAll(imSecUids);
            final ArrayList<Long> arrayList7 = c1814150xCU.a;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList6, arrayList7) { // from class: X.0r5v
                public final ArrayList<Long> a;
                public final ArrayList<Long> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList6, "oldDatas");
                    Intrinsics.checkNotNullParameter(arrayList7, "newDatas");
                    this.a = arrayList6;
                    this.b = arrayList7;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i2, int i3) {
                    Long l = this.a.get(i2);
                    Intrinsics.checkNotNullExpressionValue(l, "get(...)");
                    long jLongValue = l.longValue();
                    Long l2 = this.b.get(i3);
                    Intrinsics.checkNotNullExpressionValue(l2, "get(...)");
                    if (jLongValue == l2.longValue()) {
                        return true;
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i2, int i3) {
                    Long l = this.a.get(i2);
                    Intrinsics.checkNotNullExpressionValue(l, "get(...)");
                    long jLongValue = l.longValue();
                    Long l2 = this.b.get(i3);
                    Intrinsics.checkNotNullExpressionValue(l2, "get(...)");
                    if (jLongValue == l2.longValue()) {
                        return true;
                    }
                    return false;
                }
            }, true);
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(c1814150xCU);
        }
    }

    @Override // X.InterfaceC1821100xNh
    public final void LJII(long j, boolean z) {
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJIFFI()) {
            return;
        }
        FrameLayout frameLayout = this.f7394m;
        if (frameLayout != null && frameLayout.getVisibility() == 8) {
            return;
        }
        LJIJJ(null, false);
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZLLL(long j, XrFusionTexturePresenter$removeMemberTask$1 animateDoneCallback) {
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        XrRtcLogger.LIZ.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "removeMember");
        C1821640xOZ c1821640xOZ = this.f7395t;
        if (c1821640xOZ != null) {
            c1821640xOZ.LJIIL(j, AFLambdaS394S0000000_36.get$arr$(25), new ALambdaS69S0200100_36(this, (XrFeedShareFloatWindowSceneDispatcher) j, (long) animateDoneCallback, (Function0<Unit>) 1));
        }
    }

    public final void LJIJJLI(final View view, final boolean z) {
        float f;
        if (!z && view.getVisibility() == 8) {
            return;
        }
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
        } else {
            f = 1.0f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setDuration(250L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0xO7
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher = this.a;
                boolean z2 = z;
                xrFeedShareFloatWindowSceneDispatcher.r = !z2;
                if (!z2) {
                    C1822360xPj.LJFF(view);
                }
            }
        });
        view.startAnimation(alphaAnimation);
    }

    public final void LJIJJ(final Function0 function0, final boolean z) {
        float f;
        float f2;
        float f3;
        InterpolatorC836960Wlf interpolatorC836960Wlf;
        FrameLayout frameLayout = this.f7394m;
        if (frameLayout != null) {
            frameLayout.clearAnimation();
        }
        float f4 = 0.0f;
        if (z) {
            f = 0.0f;
            f4 = 1.0f;
            f2 = 0.8f;
            f3 = 1.0f;
        } else {
            f = 1.0f;
            f2 = 1.0f;
            f3 = 0.8f;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f4);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, 0.5f, 1, 0.5f);
        if (z) {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.3f, 1.0f, 0.7f, 1.0f);
        } else {
            interpolatorC836960Wlf = new InterpolatorC836960Wlf(0.25f, 0.1f, 0.25f, 1.0f);
        }
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(400L);
        animationSet.setInterpolator(interpolatorC836960Wlf);
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0xNz
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                if (z) {
                    this.z = true;
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                if (!z) {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher = this;
                    xrFeedShareFloatWindowSceneDispatcher.z = false;
                    FrameLayout frameLayout2 = xrFeedShareFloatWindowSceneDispatcher.f7394m;
                    if (frameLayout2 != null) {
                        C1822360xPj.LJFF(frameLayout2);
                    }
                    QmiHandler.removeCallbacks2(this.LJIIZILJ(), this.A);
                }
            }
        });
        FrameLayout frameLayout2 = this.f7394m;
        if (frameLayout2 != null) {
            frameLayout2.startAnimation(animationSet);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZJ(int i, long j) {
        C1814160xCV c1814160xCV;
        Long lValueOf;
        C1814160xCV c1814160xCV2;
        if (j != XrUserManager.LIZJ()) {
            XrFeedShareSceneManager.a.getClass();
            if (!XrFeedShareSceneManager.LJJIFFI() || this.z) {
                return;
            }
            if (this.r) {
                FrameLayout frameLayout = this.q;
                if (frameLayout != null) {
                    C1822360xPj.LJI(frameLayout);
                }
                C1821640xOZ c1821640xOZ = this.f7395t;
                if (c1821640xOZ != null) {
                    c1821640xOZ.LIZJ(i, j);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.q;
            if (frameLayout2 != null) {
                C1822360xPj.LJFF(frameLayout2);
            }
            FeedShareFloatWindowInviteFriendView feedShareFloatWindowInviteFriendView = this.l;
            if (feedShareFloatWindowInviteFriendView != null && j != XrUserManager.LIZJ() && ((ArrayList) feedShareFloatWindowInviteFriendView.f).size() != 0) {
                int size = ((ArrayList) feedShareFloatWindowInviteFriendView.f).size();
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = feedShareFloatWindowInviteFriendView.c.findViewHolderForAdapterPosition(i2);
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C1814160xCV) && (c1814160xCV = (C1814160xCV) viewHolderFindViewHolderForAdapterPosition) != null && c1814160xCV.b == j) {
                        if (i <= 30) {
                            c1814160xCV.e.setAlpha(0.0f);
                            c1814160xCV.e.setVisibility(8);
                        } else {
                            Long l = feedShareFloatWindowInviteFriendView.g;
                            if (l == null || l.longValue() != j) {
                                int size2 = ((ArrayList) feedShareFloatWindowInviteFriendView.f).size();
                                for (int i3 = 0; i3 < size2; i3++) {
                                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = feedShareFloatWindowInviteFriendView.c.findViewHolderForAdapterPosition(i3);
                                    if ((viewHolderFindViewHolderForAdapterPosition2 instanceof C1814160xCV) && (c1814160xCV2 = (C1814160xCV) viewHolderFindViewHolderForAdapterPosition2) != null) {
                                        lValueOf = Long.valueOf(c1814160xCV2.b);
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (Intrinsics.areEqual(lValueOf, feedShareFloatWindowInviteFriendView.g)) {
                                        c1814160xCV.e.setAlpha(0.0f);
                                        c1814160xCV.e.setVisibility(8);
                                    }
                                }
                            }
                            c1814160xCV.e.setVisibility(0);
                            c1814160xCV.e.setAlpha((((i - 30) / 255.0f) * 0.8f) + 0.2f);
                            feedShareFloatWindowInviteFriendView.g = Long.valueOf(j);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1821100xNh
    public final void LJIIJJI(C1821260xNx chatMsgModel, Function0<Unit> function0) {
        String strLIZ;
        XrRoomInfo xrRoomInfo;
        List<ServerRoomParticipant> listLJIILL;
        XrEvnModel xrEvnModel;
        C1816820xGn chatInfo;
        Intrinsics.checkNotNullParameter(chatMsgModel, "chatMsgModel");
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJIFFI()) {
            return;
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        String str = null;
        if (interfaceC1817040xH9LJ != null) {
            strLIZ = interfaceC1817040xH9LJ.LIZ();
        } else {
            strLIZ = null;
        }
        XrRoomInfo xrRoomInfo2 = this.d;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && (chatInfo = xrEvnModel.getChatInfo()) != null) {
            str = chatInfo.LIZIZ;
        }
        if (Intrinsics.areEqual(strLIZ, str)) {
            return;
        }
        Long l = chatMsgModel.LIZ;
        long jLIZJ = XrUserManager.LIZJ();
        if ((l == null || l.longValue() != jLIZJ) && (xrRoomInfo = this.d) != null && (listLJIILL = xrRoomInfo.LJIILL()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILL, 10));
            Iterator<T> it = listLJIILL.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((ServerRoomParticipant) it.next()).getUserImUid()));
            }
            if (!CollectionsKt___CollectionsKt.contains(arrayList, chatMsgModel.LIZ) || !(chatMsgModel.LJFF instanceof XrTextContent)) {
                return;
            }
            LJJ(false, false);
            final OvalClipImageView ovalClipImageView = this.n;
            Long l2 = chatMsgModel.LIZ;
            if (l2 != null) {
                Intrinsics.checkNotNull(l2);
                XrUserManager.LJI(l2.longValue(), chatMsgModel.LIZIZ, new InterfaceC1818620xJh() { // from class: X.0xBZ
                    @Override // X.InterfaceC1818620xJh
                    public final void onFail(String str2) {
                    }

                    @Override // X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        String strLIZ2;
                        OvalClipImageView ovalClipImageView2;
                        Intrinsics.checkNotNullParameter(user, "user");
                        C20956082t c20956082tLIZ = user.LIZ();
                        if (c20956082tLIZ != null && (strLIZ2 = c20956082tLIZ.LIZ()) != null && (ovalClipImageView2 = ovalClipImageView) != null) {
                            ovalClipImageView2.LJI(Integer.valueOf(C1814110xCQ.LIZJ(36)), Integer.valueOf(C1814110xCQ.LIZJ(36)), strLIZ2);
                        }
                    }
                });
            }
            TextView textView = this.o;
            if (textView != null) {
                Object obj = chatMsgModel.LJFF;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.xrsdk.api.model.XrTextContent");
                textView.setText(((XrTextContent) obj).getText());
            }
            EmojiViewHelper.checkEmoji(this.o);
            LJIJJ(function0, true);
            FrameLayout frameLayout = this.f7394m;
            if (frameLayout != null) {
                C1822360xPj.LJI(frameLayout);
            }
            FrameLayout frameLayout2 = this.q;
            if (frameLayout2 != null) {
                C1822360xPj.LJFF(frameLayout2);
            }
            QmiHandler.removeCallbacks2(LJIIZILJ(), this.A);
            LJIIZILJ().postDelayed(this.A, PageSessionHandleDelay.DEFAULT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher.LJJ(boolean, boolean):void");
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "addMember");
        if (num != null && num.intValue() > 0) {
            this.c.add(num.intValue(), callerModel);
        } else {
            this.c.add(callerModel);
        }
        if (this.c.size() > 1 && (linearLayout = this.i) != null) {
            C1822360xPj.LJFF(linearLayout);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAddMemberView, memberList.size = ");
        sb.append(this.c.size());
        sb.append(", memberViewList.size = ");
        sb.append(this.u.size());
        xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
        int size = this.c.size() - this.u.size();
        if (size > 0) {
            int i = 0;
            do {
                C1821650xOa c1821650xOa = new C1821650xOa(this.a, this.c, this.d, new ALambdaS867S0100000_36(this, 154));
                this.u.add(c1821650xOa);
                c1821650xOa.setVisibility(8);
                int iIndexOf = this.u.indexOf(c1821650xOa);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout = this.q;
                if (frameLayout != null) {
                    frameLayout.addView(c1821650xOa, iIndexOf, layoutParams);
                }
                i++;
            } while (i < size);
        }
        LJJI(this.c);
        C1821640xOZ c1821640xOZ = this.f7395t;
        if (c1821640xOZ != null) {
            c1821640xOZ.LIZIZ(num, callerModel, animateDoneCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0xOA] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0xO2, X.0xRh] */
    public XrFeedShareFloatWindowSceneDispatcher(Context context, FrameLayout floatWindowContainerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo) {
        OvalClipImageView ovalClipImageView;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(floatWindowContainerView, "floatWindowContainerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.a = context;
        this.b = floatWindowContainerView;
        this.c = memberList;
        this.d = xrRoomInfo;
        this.r = true;
        this.u = new CopyOnWriteArrayList<>();
        this.v = new ArrayList();
        ?? r2 = new InterfaceC1823580xRh() { // from class: X.0xO2
            @Override // X.InterfaceC1823580xRh
            @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
            public final void LJIIIIZZ(String source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1823580xRh
            public final void LJIL(int i, Boolean bool, String source, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
                if (z) {
                    XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher = this.a;
                    ImageView imageView = xrFeedShareFloatWindowSceneDispatcher.k;
                    if (imageView != null) {
                        imageView.setImageDrawable(xrFeedShareFloatWindowSceneDispatcher.a.getResources().getDrawable(R.drawable.__res_0x7f081f05));
                        return;
                    }
                    return;
                }
                XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher2 = this.a;
                ImageView imageView2 = xrFeedShareFloatWindowSceneDispatcher2.k;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setImageDrawable(xrFeedShareFloatWindowSceneDispatcher2.a.getResources().getDrawable(R.drawable.__res_0x7f081f04));
            }
        };
        this.w = r2;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 156));
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.close);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.anp);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id._0u8_res_0x7f0aaecb);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.b3n);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.l6v);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.qyt);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.qya);
        this.l = (FeedShareFloatWindowInviteFriendView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.wlv);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.rmn);
        this.f7394m = frameLayout;
        if (frameLayout != null) {
            ovalClipImageView = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.mgm);
        } else {
            ovalClipImageView = null;
        }
        this.n = ovalClipImageView;
        this.o = frameLayout != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.om6) : null;
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.j8e);
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.itl);
        this.q = frameLayout2;
        Intrinsics.checkNotNull(frameLayout2);
        this.f7395t = new C1821640xOZ(context, frameLayout2, memberList);
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != 0) {
            xrCollectDeviceManagerLJIIIZ.LIZ(r2, true);
        }
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 155));
        this.A = new Runnable() { // from class: X.0xOA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJJ(null, false);
            }
        };
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJ(long j, CallerState status, C1828450xZY c1828450xZY, ModelUpdateReason modelUpdateReason, Function0<Unit> function0) {
        Object next;
        LinearLayout linearLayout;
        XrRoomInfo xrRoomInfo;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(modelUpdateReason, "modelUpdateReason");
        XrRtcLogger.LIZ.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", "updateCallerStatus");
        C1821640xOZ c1821640xOZ = this.f7395t;
        if (c1821640xOZ != null) {
            c1821640xOZ.LJ(j, status, c1828450xZY, false, true, function0);
        }
        if (status == CallerState.ACCEPTED) {
            if (!((ArrayList) this.v).contains(Long.valueOf(j))) {
                Iterator<T> it = this.c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1821510xOM) next).LIZ == j) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1821510xOM c1821510xOM = (C1821510xOM) next;
                if (c1821510xOM != null && status.compareTo(c1821510xOM.LIZLLL) >= 0) {
                    c1821510xOM.LIZLLL = status;
                    XrRoomInfo xrRoomInfo2 = this.d;
                    if ((xrRoomInfo2 != null && xrRoomInfo2.LJJIIZI()) || ((xrRoomInfo = this.d) != null && xrRoomInfo.LJJ())) {
                        XrFeedShareSceneManager.a.getClass();
                        if ((XrFeedShareSceneManager.LJJ() || (this.d.LJIJJLI().LJII() && C1820480xMh.LIZ(this.d))) && j != XrUserManager.LIZJ()) {
                            this.d.LJIIL().LIZ(new C1821260xNx(Long.valueOf(c1821510xOM.LIZ), c1821510xOM.LIZIZ, null, 0L, XrChatMsgType.TEXT.getValue(), new XrTextContent(this.a.getString(R.string.__res_0x7f11ba11)), null, 972));
                            ((ArrayList) this.v).add(Long.valueOf(j));
                        }
                    }
                }
                LJJI(this.c);
                if (!this.r) {
                    List<C1821510xOM> list = this.c;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        C1821510xOM c1821510xOM2 = (C1821510xOM) obj;
                        if (c1821510xOM2.LIZLLL == CallerState.ACCEPTED && c1821510xOM2.LIZ != XrUserManager.LIZJ()) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        FeedShareFloatWindowInviteFriendView feedShareFloatWindowInviteFriendView = this.l;
                        if (feedShareFloatWindowInviteFriendView != null) {
                            C1822360xPj.LJI(feedShareFloatWindowInviteFriendView);
                        }
                        LinearLayout linearLayout2 = this.i;
                        if (linearLayout2 != null) {
                            C1822360xPj.LJFF(linearLayout2);
                            return;
                        }
                        return;
                    }
                    FeedShareFloatWindowInviteFriendView feedShareFloatWindowInviteFriendView2 = this.l;
                    if (feedShareFloatWindowInviteFriendView2 != null) {
                        C1822360xPj.LJFF(feedShareFloatWindowInviteFriendView2);
                    }
                    if (this.c.size() >= 2 || (linearLayout = this.i) == null) {
                        return;
                    }
                    C1822360xPj.LJI(linearLayout);
                }
            }
        }
    }
}
