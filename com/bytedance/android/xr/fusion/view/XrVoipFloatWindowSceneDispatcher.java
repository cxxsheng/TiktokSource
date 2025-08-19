package com.bytedance.android.xr.fusion.view;

import X.AbstractC1814990xDq;
import X.C1442905e4;
import X.C1811190x7i;
import X.C1814130xCS;
import X.C1819740xLV;
import X.C1821450xOG;
import X.C1821510xOM;
import X.C1821520xON;
import X.C1821610xOW;
import X.C1821620xOX;
import X.C1821630xOY;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1828450xZY;
import X.C208600kT;
import X.HandlerC791140Utx;
import X.InterfaceC1813980xCD;
import X.InterfaceC1818620xJh;
import X.InterfaceC1821270xNy;
import X.InterfaceC1821500xOL;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.floating.XrFloatingWindowParam;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS38S0300100_36;
import kotlin.jvm.internal.ALambdaS69S0200100_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS86S0100100_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrVoipFloatWindowSceneDispatcher implements InterfaceC1821270xNy {
    public final Lazy A;
    public AnimatorSet B;
    public final XrVoipFloatWindowSceneDispatcher$stateCallback$1 C;
    public final Lazy D;
    public final Context a;
    public final FrameLayout b;
    public final List<C1821510xOM> c;
    public final XrRoomInfo d;
    public final View e;
    public volatile boolean f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final OvalClipImageView i;
    public final OvalClipImageView j;
    public final AppCompatImageView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxTextView f7397m;
    public final RelativeLayout n;
    public final AppCompatImageView o;
    public final OvalClipImageView p;
    public final OvalClipImageView q;
    public final OvalClipImageView r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final DuxTextView f7398t;
    public InterfaceC1821500xOL u;
    public final Lazy v;
    public final Lazy w;
    public final CopyOnWriteArrayList<MemberInfoDisplayView> x;
    public IXrPreviewUIEventCallback y;
    public final C1821450xOG z;

    @Override // X.InterfaceC1821270xNy
    public final void LJI(long j, RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    static {
        new Object() { // from class: X.0xKb
        };
    }

    public final float LJIIZILJ() {
        return ((Number) this.D.getValue()).floatValue();
    }

    public final C1821630xOY LJIJ() {
        return (C1821630xOY) this.v.getValue();
    }

    public final SingleMemberDisplayDelegate LJIJJ() {
        return (SingleMemberDisplayDelegate) this.w.getValue();
    }

    public final void LJIILL() {
        boolean z;
        InterfaceC1821500xOL interfaceC1821500xOLLJIJI = LJIJI();
        if (interfaceC1821500xOLLJIJI != null) {
            if (this.c.size() <= 2) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1821500xOLLJIJI.LJIIJ(z);
        }
    }

    public final void LJIILLIIL() {
        AnimatorSet animatorSet = this.B;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.B = null;
        AppCompatImageView appCompatImageView = this.k;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        AppCompatImageView appCompatImageView2 = this.o;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(8);
        }
    }

    public final InterfaceC1821500xOL LJIJI() {
        InterfaceC1821500xOL interfaceC1821500xOLLJIJ;
        if (this.u == null) {
            if (LJIL()) {
                interfaceC1821500xOLLJIJ = LJIJJ();
            } else {
                interfaceC1821500xOLLJIJ = LJIJ();
            }
            this.u = interfaceC1821500xOLLJIJ;
        }
        return this.u;
    }

    public final void LJIJJLI() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
        DuxTextView duxTextView = this.f7397m;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.f7398t;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
    }

    public final void LJIIJ() {
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        if (xrRoomInfoLIZ == null) {
            return;
        }
        int iLJIILJJIL = xrRoomInfoLIZ.LJIILJJIL();
        if (iLJIILJJIL == 1) {
            ServerRoomParticipant serverRoomParticipantLJI = xrRoomInfoLIZ.LJI(Long.valueOf(XrUserManager.LIZJ()));
            if (serverRoomParticipantLJI != null) {
                LJII(serverRoomParticipantLJI, this.i);
                return;
            }
            return;
        }
        if (iLJIILJJIL == 2) {
            ServerRoomParticipant serverRoomParticipantLJFF = xrRoomInfoLIZ.LJFF();
            if (serverRoomParticipantLJFF == null) {
                return;
            }
            LJII(serverRoomParticipantLJFF, this.i);
            return;
        }
        if (iLJIILJJIL > 2) {
            List<ServerRoomParticipant> listLJIILL = xrRoomInfoLIZ.LJIILL();
            if (listLJIILL == null) {
                return;
            }
            ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) CollectionsKt___CollectionsKt.first((List) listLJIILL);
            ServerRoomParticipant serverRoomParticipant2 = listLJIILL.get(1);
            LJII(serverRoomParticipant, this.p);
            LJII(serverRoomParticipant2, this.q);
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatarFloatWindowUI, ripple animation not handled! participants.size=");
        sb.append(xrRoomInfoLIZ.LJIILJJIL());
        xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
    }

    public final boolean LJIL() {
        XrRoomInfo xrRoomInfo;
        int iLJIILJJIL;
        Object obj;
        Object next;
        boolean z;
        boolean z2;
        if (C208600kT.LIZ == 1 && (xrRoomInfo = this.d) != null && (iLJIILJJIL = xrRoomInfo.LJIILJJIL()) != 1 && iLJIILJJIL <= 2) {
            long jLIZJ = XrUserManager.LIZJ();
            Iterator<T> it = this.c.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1821510xOM) next).LIZ == jLIZJ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1821510xOM c1821510xOM = (C1821510xOM) next;
            if (c1821510xOM != null) {
                Iterator<T> it2 = this.c.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((C1821510xOM) next2).LIZ != jLIZJ) {
                        obj = next2;
                        break;
                    }
                }
                C1821510xOM c1821510xOM2 = (C1821510xOM) obj;
                if (c1821510xOM2 != null) {
                    CameraState cameraState = c1821510xOM.LJFF;
                    CameraState cameraState2 = CameraState.OPEN;
                    if (cameraState == cameraState2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c1821510xOM2.LJFF == cameraState2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!XrClearInnerPush.LIZJ || !xrRoomInfo.LJJIJIIJI()) {
                        if (!z) {
                            if (z2 && xrRoomInfo.LJJIIZI()) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1821270xNy
    public final void onAttach() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", "onAttach");
        this.f = false;
        if (!Intrinsics.areEqual(this.e.getParent(), this.b)) {
            View rootView = this.e;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            C1822360xPj.LIZ(rootView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetach addView(rootView) ");
            sb.append(this.e.getParent());
            xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
            this.b.addView(this.e);
        }
        this.b.setVisibility(0);
        this.b.setClickable(false);
        this.b.setAlpha(1.0f);
        if (LJIL()) {
            LJIILIIL();
        } else {
            LJIIL();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.lqf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().cancel();
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void onDetach() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", "onDetach");
        if (XrUseSurfaceViewExp.LIZ()) {
            this.z.LIZIZ("float_onDetach");
        }
        LJIJ().getClass();
        C1821630xOY c1821630xOYLJIJ = LJIJ();
        c1821630xOYLJIJ.getClass();
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", "onFloatWindowDestroyed", 1);
        HandlerC791140Utx handlerC791140Utx = c1821630xOYLJIJ.g;
        if (handlerC791140Utx != null) {
            QmiHandler.removeMessages2(handlerC791140Utx, 2002);
        }
        c1821630xOYLJIJ.g = null;
        c1821630xOYLJIJ.e = null;
        this.b.setLayoutTransition(null);
        this.b.endViewTransition(this.e);
        TimonTransmit.android_view_View_post(this.e, new Runnable() { // from class: X.0xOE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(xrVoipFloatWindowSceneDispatcher.b, xrVoipFloatWindowSceneDispatcher.e);
            }
        });
        XrRoomInfo xrRoomInfo = this.d;
        if (xrRoomInfo != null) {
            xrRoomInfo.LJJJJJ(this.C);
        }
        Iterator<MemberInfoDisplayView> it = this.x.iterator();
        while (it.hasNext()) {
            MemberInfoDisplayView next = it.next();
            Intrinsics.checkNotNull(next);
            C1822360xPj.LIZ(next);
        }
    }

    public final void LJIIL() {
        Object next;
        boolean z;
        XrRoomInfo xrRoomInfo;
        MemberInfoDisplayView next2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        CameraState cameraState = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowSceneDispatcher", "changeToAvatarStyleFloatwindow", 1);
        LJIIJJI(this.c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.bgm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.u = LJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewByMemberList, memberViewList.size = ");
        sb.append(this.x.size());
        sb.append(", memberList.size = ");
        sb.append(this.c);
        xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
        List<C1821510xOM> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C1821510xOM) it.next()).LIZ));
        }
        CopyOnWriteArrayList<MemberInfoDisplayView> copyOnWriteArrayList = this.x;
        if (copyOnWriteArrayList != null) {
            Iterator<MemberInfoDisplayView> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                MemberInfoDisplayView next3 = it2.next();
                Intrinsics.checkNotNull(next3);
                C1822360xPj.LIZ(next3);
            }
        }
        this.x.clear();
        for (C1821510xOM c1821510xOM : this.c) {
            long j = c1821510xOM.LIZ;
            Iterator<MemberInfoDisplayView> it3 = this.x.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    C1821510xOM currentModel = next2.getCurrentModel();
                    if (currentModel != null && currentModel.LIZ == j) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            MemberInfoDisplayView memberInfoDisplayView = next2;
            if (memberInfoDisplayView == null) {
                C1821620xOX c1821620xOX = new C1821620xOX(this.a, this.c, this.d, (C1821520xON) this.A.getValue());
                c1821620xOX.LJI(c1821510xOM);
                this.x.add(c1821620xOX);
            } else {
                memberInfoDisplayView.LJI(c1821510xOM);
                memberInfoDisplayView.LJFF();
            }
        }
        FrameLayout frameLayout = this.g;
        Iterator<MemberInfoDisplayView> it4 = this.x.iterator();
        int i = 0;
        while (it4.hasNext()) {
            int i2 = i + 1;
            MemberInfoDisplayView next4 = it4.next();
            if (!Intrinsics.areEqual(next4.getParent(), frameLayout)) {
                Intrinsics.checkNotNull(next4);
                C1822360xPj.LIZ(next4);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                next4.setVisibility(8);
                if (frameLayout != null) {
                    frameLayout.addView(next4, i, layoutParams);
                }
            }
            i = i2;
        }
        LJIJ().LJIIIZ(this.c, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
        LJIILL();
        Iterator<T> it5 = this.c.iterator();
        while (true) {
            if (it5.hasNext()) {
                next = it5.next();
                if (((C1821510xOM) next).LIZ != XrUserManager.LIZJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1821510xOM c1821510xOM2 = (C1821510xOM) next;
        if (c1821510xOM2 != null) {
            cameraState = c1821510xOM2.LJFF;
        }
        if (cameraState == CameraState.OPEN && c1821510xOM2.LIZLLL == CallerState.ACCEPTED) {
            z = true;
        } else {
            z = false;
        }
        if (this.c.size() > 2 || (XrClearInnerPush.LIZJ && (xrRoomInfo = this.d) != null && xrRoomInfo.LJJIJIIJI())) {
            z = false;
        }
        XrFloatingWindowParam xrFloatingWindowParamLJFF = XrCallingFloatWindowController.LJFF(Boolean.valueOf(z), false, false, false, 62);
        Pair pair = new Pair(Integer.valueOf(xrFloatingWindowParamLJFF.getWindowWidth()), Integer.valueOf(xrFloatingWindowParamLJFF.getWindowHeight()));
        IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.y;
        if (iXrPreviewUIEventCallback != null) {
            iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.FLOAT_WINDOW_UPDATE_SIZE.getValue(), pair);
        }
    }

    public final void LJIILIIL() {
        MemberInfoDisplayView next;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowSceneDispatcher", "changeToVideoStyleFloatwindow", 1);
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        this.u = LJIJJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewByMemberList, memberList.size = ");
        sb.append(this.c.size());
        sb.append(", memberViewList.size = ");
        sb.append(this.x.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb), 1);
        List<C1821510xOM> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C1821510xOM) it.next()).LIZ));
        }
        CopyOnWriteArrayList<MemberInfoDisplayView> copyOnWriteArrayList = this.x;
        if (copyOnWriteArrayList != null) {
            Iterator<MemberInfoDisplayView> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                MemberInfoDisplayView next2 = it2.next();
                Intrinsics.checkNotNull(next2);
                C1822360xPj.LIZ(next2);
            }
        }
        this.x.clear();
        for (C1821510xOM c1821510xOM : this.c) {
            long j = c1821510xOM.LIZ;
            Iterator<MemberInfoDisplayView> it3 = this.x.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    C1821510xOM currentModel = next.getCurrentModel();
                    if (currentModel != null && currentModel.LIZ == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MemberInfoDisplayView memberInfoDisplayView = next;
            if (memberInfoDisplayView == null) {
                C1821610xOW c1821610xOW = new C1821610xOW(this.a, this.d, AFLambdaS334S0000000_36.get$arr$(145), new ALambdaS867S0100000_36(this, 177));
                c1821610xOW.LJI(c1821510xOM);
                this.x.add(c1821610xOW);
            } else {
                memberInfoDisplayView.LJI(c1821510xOM);
                memberInfoDisplayView.LJFF();
            }
        }
        Iterator<MemberInfoDisplayView> it4 = this.x.iterator();
        int i = 0;
        while (it4.hasNext()) {
            int i2 = i + 1;
            MemberInfoDisplayView next3 = it4.next();
            if (!Intrinsics.areEqual(next3.getParent(), this.g)) {
                Intrinsics.checkNotNull(next3);
                C1822360xPj.LIZ(next3);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                next3.setVisibility(8);
                FrameLayout frameLayout3 = this.g;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                FrameLayout frameLayout4 = this.g;
                if (frameLayout4 != null) {
                    frameLayout4.setAlpha(1.0f);
                }
                FrameLayout frameLayout5 = this.g;
                if (frameLayout5 != null) {
                    C1822360xPj.LIZLLL(frameLayout5, next3, i, layoutParams);
                }
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] XrVoipFloatWindowSceneDispatcher", "updateViewByMemberList2, addView, index = " + i, 1);
            }
            i = i2;
        }
        LJIJJ().LJIIIZ(this.c, new ALambdaS867S0100000_36(this, 172));
        if (XrUseSurfaceViewExp.LIZ()) {
            C1821610xOW c1821610xOW2 = LJIJJ().l;
            if (c1821610xOW2 != null) {
                c1821610xOW2.bringToFront();
            }
            this.z.LIZ();
        }
        LJIJJ().LJIIIIZZ(null);
        XrFloatingWindowParam xrFloatingWindowParamLJFF = XrCallingFloatWindowController.LJFF(Boolean.TRUE, false, false, false, 62);
        Pair pair = new Pair(Integer.valueOf(xrFloatingWindowParamLJFF.getWindowWidth()), Integer.valueOf(xrFloatingWindowParamLJFF.getWindowHeight()));
        IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.y;
        if (iXrPreviewUIEventCallback != null) {
            iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.FLOAT_WINDOW_UPDATE_SIZE.getValue(), pair);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIZ(IXrPreviewUIEventCallback iXrPreviewUIEventCallback) {
        this.y = iXrPreviewUIEventCallback;
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIIZZ(C1811190x7i changes) {
        Intrinsics.checkNotNullParameter(changes, "changes");
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJFF(List<C1821510xOM> memberList) {
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", "initDisplayLayout");
        if (!Intrinsics.areEqual(this.e.getParent(), this.b)) {
            View rootView = this.e;
            Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
            C1822360xPj.LIZ(rootView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initDisplayLayout addView(rootView) ");
            sb.append(this.e.getParent());
            xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
            this.b.addView(this.e);
        }
        this.b.setVisibility(0);
        this.b.setClickable(false);
        this.b.setAlpha(1.0f);
        if (LJIL()) {
            LJIILIIL();
        } else {
            LJIIL();
        }
    }

    public final void LJIIJJI(List<C1821510xOM> list) {
        XrRoomInfo xrRoomInfo;
        XrRoomInfo xrRoomInfo2;
        boolean z;
        AbstractC1814990xDq abstractC1814990xDq;
        XrRoomInfo xrRoomInfo3 = this.d;
        if ((xrRoomInfo3 != null && xrRoomInfo3.LJJII()) || (((xrRoomInfo = this.d) != null && xrRoomInfo.LJJIJIIJI()) || ((xrRoomInfo2 = this.d) != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null && abstractC1814990xDq.LJII()))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int size = list.size();
            if (1 <= size && size < 3) {
                FrameLayout frameLayout = this.h;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                RelativeLayout relativeLayout = this.n;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                FrameLayout frameLayout2 = this.g;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                if (XrClearInnerPush.LIZJ) {
                    View view = this.l;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    DuxTextView duxTextView = this.f7397m;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(0);
                    }
                    LJJ(this.j, this.k, this.i, this.l);
                } else {
                    LJJ(this.j, this.k, this.i);
                }
                LJIIJ();
            } else if (list.size() > 2) {
                FrameLayout frameLayout3 = this.h;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                RelativeLayout relativeLayout2 = this.n;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
                FrameLayout frameLayout4 = this.g;
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(8);
                }
                if (XrClearInnerPush.LIZJ) {
                    View view2 = this.s;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    DuxTextView duxTextView2 = this.f7398t;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                    }
                    OvalClipImageView ovalClipImageView = this.p;
                    if (ovalClipImageView != null) {
                        ViewExtensionKt.setMargin(ovalClipImageView, C1814130xCS.LIZ(8).intValue(), C1814130xCS.LIZ(23).intValue(), 0, 0);
                    }
                    OvalClipImageView ovalClipImageView2 = this.p;
                    if (ovalClipImageView2 != null) {
                        ViewExtensionKt.LJIIIIZZ(ovalClipImageView2, C1814130xCS.LIZ(33).intValue());
                    }
                    OvalClipImageView ovalClipImageView3 = this.p;
                    if (ovalClipImageView3 != null) {
                        int iIntValue = C1814130xCS.LIZ(33).intValue();
                        ViewGroup.LayoutParams layoutParams = ovalClipImageView3.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = iIntValue;
                        }
                        ovalClipImageView3.requestLayout();
                    }
                    OvalClipImageView ovalClipImageView4 = this.p;
                    if (ovalClipImageView4 != null) {
                        ovalClipImageView4.setCustomStrokeStyle(0);
                    }
                    OvalClipImageView ovalClipImageView5 = this.q;
                    if (ovalClipImageView5 != null) {
                        ViewExtensionKt.setMargin(ovalClipImageView5, C1814130xCS.LIZ(23).intValue(), C1814130xCS.LIZ(8).intValue(), 0, 0);
                    }
                    OvalClipImageView ovalClipImageView6 = this.q;
                    if (ovalClipImageView6 != null) {
                        ViewExtensionKt.LJIIIIZZ(ovalClipImageView6, C1814130xCS.LIZ(33).intValue());
                    }
                    OvalClipImageView ovalClipImageView7 = this.q;
                    if (ovalClipImageView7 != null) {
                        int iIntValue2 = C1814130xCS.LIZ(33).intValue();
                        ViewGroup.LayoutParams layoutParams2 = ovalClipImageView7.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = iIntValue2;
                        }
                        ovalClipImageView7.requestLayout();
                    }
                    OvalClipImageView ovalClipImageView8 = this.q;
                    if (ovalClipImageView8 != null) {
                        ovalClipImageView8.setCustomStrokeStyle(0);
                    }
                    LJJ(this.r, this.o, this.s);
                    OvalClipImageView ovalClipImageView9 = this.r;
                    if (ovalClipImageView9 != null) {
                        ovalClipImageView9.setVisibility(8);
                    }
                    AppCompatImageView appCompatImageView = this.o;
                    if (appCompatImageView != null) {
                        appCompatImageView.setBackground(ContextCompat.getDrawable(this.a, R.drawable.__res_0x7f0874f2));
                    }
                } else {
                    LJJ(this.r, this.o, this.p, this.q);
                }
                LJIIJ();
            } else {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeAvatarFloatWindowUI, ripple animation not handled! participants.size=");
                sb.append(list.size());
                xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb));
            }
            XrRoomInfo xrRoomInfo4 = this.d;
            if (xrRoomInfo4 != null) {
                xrRoomInfo4.LJJJI(this.C);
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo5 = this.d;
        if (xrRoomInfo5 != null && xrRoomInfo5.LJJIIZI()) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeAvatarFloatWindowUI, size=");
            sb2.append(list.size());
            xrRtcLogger2.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb2));
            XrRoomInfo xrRoomInfo6 = this.d;
            if (xrRoomInfo6 != null) {
                xrRoomInfo6.LJJJJJ(this.C);
            }
            if (list.size() > 2) {
                LJIILLIIL();
                FrameLayout frameLayout5 = this.h;
                if (frameLayout5 != null) {
                    frameLayout5.setVisibility(8);
                }
                RelativeLayout relativeLayout3 = this.n;
                if (relativeLayout3 != null) {
                    relativeLayout3.setVisibility(0);
                }
                FrameLayout frameLayout6 = this.g;
                if (frameLayout6 != null) {
                    frameLayout6.setVisibility(8);
                }
                LJIIJ();
            } else if (list.size() == 2) {
                FrameLayout frameLayout7 = this.h;
                if (frameLayout7 != null) {
                    frameLayout7.setVisibility(8);
                }
                RelativeLayout relativeLayout4 = this.n;
                if (relativeLayout4 != null) {
                    relativeLayout4.setVisibility(8);
                }
                FrameLayout frameLayout8 = this.g;
                if (frameLayout8 != null) {
                    frameLayout8.setVisibility(0);
                }
            } else {
                LJIILLIIL();
                FrameLayout frameLayout9 = this.h;
                if (frameLayout9 != null) {
                    frameLayout9.setVisibility(0);
                }
                RelativeLayout relativeLayout5 = this.n;
                if (relativeLayout5 != null) {
                    relativeLayout5.setVisibility(8);
                }
                FrameLayout frameLayout10 = this.g;
                if (frameLayout10 != null) {
                    frameLayout10.setVisibility(8);
                }
                LJIIJ();
            }
            LJIJJLI();
            return;
        }
        LJIJJLI();
        XrRtcLogger.LIZ.LJI("[xr_preview] XrVoipFloatWindowSceneDispatcher", "changeAvatarFloatWindowUI, do nothing...");
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZLLL(long j, XrFusionTexturePresenter$removeMemberTask$1 animateDoneCallback) {
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        LJIILJJIL(new ALambdaS86S0100100_36(this, j, 2), new ALambdaS69S0200100_36(this, (XrVoipFloatWindowSceneDispatcher) j, (long) animateDoneCallback, (Function0<Unit>) 6), new ALambdaS867S0100000_36(animateDoneCallback, (Function0<Unit>) 174));
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZJ(int i, long j) {
        InterfaceC1821500xOL interfaceC1821500xOLLJIJI = LJIJI();
        if (interfaceC1821500xOLLJIJI != null) {
            interfaceC1821500xOLLJIJI.LIZJ(i, j);
        }
        if (i > 30 && Long.valueOf(j) != null && !this.f) {
            XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: X.0xPH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f = true;
                    FrameLayout frameLayout = this.a.h;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                    RelativeLayout relativeLayout = this.a.n;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(8);
                    }
                    FrameLayout frameLayout2 = this.a.g;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(0);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZ(final long j, final CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantCameraStateChanged, uid = ");
        sb.append(j);
        sb.append(", status = ");
        sb.append(status);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb), 1);
        new Object(j, status) { // from class: X.0UPG
            public final long LIZ;
            public final CameraState LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0UPG) {
                    return CheckNpe.checkEqual(((C0UPG) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("XrVoipFloatWindowSceneDispatcher$CameraStateUpdate:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(status, "status");
                this.LIZ = j;
                this.LIZIZ = status;
            }
        };
        LJIILJJIL(new ALambdaS69S0200100_36(this, status, j, 2), new ALambdaS69S0200100_36(this, j, status, 3), AFLambdaS334S0000000_36.get$arr$(144));
    }

    public final void LJII(ServerRoomParticipant serverRoomParticipant, final OvalClipImageView ovalClipImageView) {
        OvalClipImageView ovalClipImageView2;
        if (ovalClipImageView == null) {
            return;
        }
        Integer pType = serverRoomParticipant.getPType();
        int value = ParticipantType.SYSTEM.getValue();
        if (pType != null && pType.intValue() == value) {
            XrExternalUserInfo externalUserDisPlayInfo = serverRoomParticipant.getExternalUserDisPlayInfo();
            if (externalUserDisPlayInfo != null && (ovalClipImageView2 = this.i) != null) {
                ovalClipImageView2.LJI(Integer.valueOf((int) LJIIZILJ()), Integer.valueOf((int) LJIIZILJ()), externalUserDisPlayInfo.getAvatar());
                return;
            }
            return;
        }
        XrUserManager.LJI(serverRoomParticipant.getUserImUid(), serverRoomParticipant.getUserSecUid(), new InterfaceC1818620xJh() { // from class: X.0xFv
            @Override // X.InterfaceC1818620xJh
            public final void onFail(String str) {
            }

            @Override // X.InterfaceC1818620xJh
            public final void LIZ(C1824700xTV user) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(user, "user");
                OvalClipImageView ovalClipImageView3 = ovalClipImageView;
                C20956082t c20956082tLIZ = user.LIZ();
                if (c20956082tLIZ != null) {
                    strLIZ = c20956082tLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                ovalClipImageView3.LJI(Integer.valueOf((int) this.LJIIZILJ()), Integer.valueOf((int) this.LJIIZILJ()), strLIZ);
            }
        });
    }

    public final void LJIILJJIL(Function0 function0, Function0 function02, Function0 function03) {
        if (LJIL() && Intrinsics.areEqual(LJIJI(), LJIJ())) {
            function0.invoke();
            LJIILIIL();
            function03.invoke();
        } else {
            if (!LJIL() && Intrinsics.areEqual(LJIJI(), LJIJJ())) {
                function0.invoke();
                LJIIL();
                function03.invoke();
                return;
            }
            function02.invoke();
        }
    }

    public final void LJJ(OvalClipImageView ovalClipImageView, AppCompatImageView appCompatImageView, View... viewArr) {
        if (appCompatImageView == null || ovalClipImageView == null) {
            return;
        }
        LJIILLIIL();
        ArrayList arrayList = new ArrayList();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.26f, 0.0f, 0.6f, 0.2f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        for (View view : viewArr) {
            if (view != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f, 0.9f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f, 0.9f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat2.setDuration(1000L);
                objectAnimatorOfFloat2.setInterpolator(interpolatorCreate);
                objectAnimatorOfFloat2.setRepeatCount(-1);
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                arrayList.add(objectAnimatorOfFloat);
                Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                arrayList.add(objectAnimatorOfFloat2);
            }
        }
        appCompatImageView.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(appCompatImageView, (Property<AppCompatImageView, Float>) View.ALPHA, 0.0f, 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(1000L);
        objectAnimatorOfFloat3.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        Intrinsics.checkNotNull(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        ovalClipImageView.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(ovalClipImageView, (Property<OvalClipImageView, Float>) View.SCALE_X, 0.9f, 1.0f, 0.9f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(ovalClipImageView, (Property<OvalClipImageView, Float>) View.SCALE_Y, 0.9f, 1.0f, 0.9f);
        objectAnimatorOfFloat4.setDuration(1000L);
        objectAnimatorOfFloat4.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat5.setDuration(1000L);
        objectAnimatorOfFloat5.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat5.setRepeatCount(-1);
        Intrinsics.checkNotNull(objectAnimatorOfFloat4);
        arrayList.add(objectAnimatorOfFloat4);
        Intrinsics.checkNotNull(objectAnimatorOfFloat5);
        arrayList.add(objectAnimatorOfFloat5);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.B = animatorSet;
        animatorSet.start();
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        if (XrUseSurfaceViewExp.LIZ()) {
            this.z.LIZIZ("addMember");
        }
        if (num != null && num.intValue() > 0) {
            this.c.add(num.intValue(), callerModel);
        } else {
            this.c.add(callerModel);
        }
        int size = this.c.size() - this.x.size();
        if (size > 0) {
            int i = 0;
            do {
                if (Intrinsics.areEqual(LJIJI(), LJIJJ())) {
                    C1821610xOW c1821610xOW = new C1821610xOW(this.a, this.d, AFLambdaS334S0000000_36.get$arr$(143), new ALambdaS867S0100000_36(this, 173));
                    this.x.add(c1821610xOW);
                    int iIndexOf = this.x.indexOf(c1821610xOW);
                    c1821610xOW.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkAddMemberView, addView, index = ");
                    sb.append(iIndexOf);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowSceneDispatcher", StringBuilderCache.release(sb), 1);
                    FrameLayout frameLayout = this.g;
                    if (frameLayout != null) {
                        frameLayout.addView(c1821610xOW, iIndexOf, layoutParams);
                    }
                } else if (Intrinsics.areEqual(LJIJI(), LJIJ())) {
                    C1821620xOX c1821620xOX = new C1821620xOX(this.a, this.c, this.d, (C1821520xON) this.A.getValue());
                    this.x.add(c1821620xOX);
                    c1821620xOX.setVisibility(8);
                    int iIndexOf2 = this.x.indexOf(c1821620xOX);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    FrameLayout frameLayout2 = this.g;
                    if (frameLayout2 != null) {
                        frameLayout2.addView(c1821620xOX, iIndexOf2, layoutParams2);
                    }
                }
                i++;
            } while (i < size);
        }
        LJIILJJIL(AFLambdaS334S0000000_36.get$arr$(141), new ALambdaS155S0400000_36(this, (XrVoipFloatWindowSceneDispatcher) num, (Integer) callerModel, (C1821510xOM) animateDoneCallback, (Function0<Unit>) 5), new ALambdaS867S0100000_36(animateDoneCallback, (Function0<Unit>) 170));
        if (this.c.size() > 2) {
            LJIILL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v52, types: [com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher$stateCallback$1] */
    public XrVoipFloatWindowSceneDispatcher(Context context, FrameLayout floatWindowContainerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(floatWindowContainerView, "floatWindowContainerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.a = context;
        this.b = floatWindowContainerView;
        this.c = memberList;
        this.d = xrRoomInfo;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d453e, (ViewGroup) null);
        this.e = viewInflate;
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.itl);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.itx);
        this.i = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mh__res_0x7f0a5479);
        this.j = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mia);
        this.k = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mib);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mop);
        this.f7397m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mos);
        this.n = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wab);
        this.o = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mhf);
        this.p = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mgn);
        this.q = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mgo);
        this.r = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mhe);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.moq);
        this.f7398t = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mor);
        this.v = LazyKt__LazyJVMKt.lazy(new Function0<C1821630xOY>() { // from class: com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher$floatWindowDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1821630xOY invoke() {
                XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher = this.this$0;
                Context context2 = xrVoipFloatWindowSceneDispatcher.a;
                FrameLayout frameLayout = xrVoipFloatWindowSceneDispatcher.g;
                Intrinsics.checkNotNull(frameLayout);
                XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher2 = this.this$0;
                return new C1821630xOY(context2, frameLayout, xrVoipFloatWindowSceneDispatcher2.c, (C1821520xON) xrVoipFloatWindowSceneDispatcher2.A.getValue(), this.this$0.d);
            }
        });
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 178));
        this.x = new CopyOnWriteArrayList<>();
        this.z = new C1821450xOG(floatWindowContainerView, xrRoomInfo);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 171));
        this.C = new InterfaceC1813980xCD() { // from class: com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher$stateCallback$1
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                if (toState == RoomState.ONTHECALL) {
                    C1822620xQ9.LIZ(new ALambdaS867S0100000_36(this.a, 175));
                }
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo2, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo2, roomState, roomState2);
            }
        };
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(142));
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJ(final long j, final CallerState status, final C1828450xZY c1828450xZY, final ModelUpdateReason modelUpdateReason, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(modelUpdateReason, "modelUpdateReason");
        LJIILJJIL(new ALambdaS38S0300100_36(this, status, c1828450xZY, j, 2), new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher$updateCallerStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                XrRoomInfo xrRoomInfo;
                InterfaceC1821500xOL interfaceC1821500xOLLJIJI = this.this$0.LJIJI();
                if (interfaceC1821500xOLLJIJI != null) {
                    ModelUpdateReason modelUpdateReason2 = modelUpdateReason;
                    long j2 = j;
                    CallerState callerState = status;
                    C1828450xZY c1828450xZY2 = c1828450xZY;
                    Function0<Unit> function02 = function0;
                    XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher = this.this$0;
                    int i = C1819740xLV.LIZ[modelUpdateReason2.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                if (j2 != XrUserManager.LIZJ() && callerState == CallerState.ACCEPTED) {
                                    interfaceC1821500xOLLJIJI.LJ(j2, callerState, c1828450xZY2, true, true, function02);
                                }
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            XrRoomInfo xrRoomInfo2 = xrVoipFloatWindowSceneDispatcher.d;
                            if ((xrRoomInfo2 != null && xrRoomInfo2.LJJIIZI()) || ((xrRoomInfo = xrVoipFloatWindowSceneDispatcher.d) != null && xrRoomInfo.LJJ())) {
                                interfaceC1821500xOLLJIJI.LJ(j2, callerState, c1828450xZY2, true, true, function02);
                            }
                        }
                    } else {
                        interfaceC1821500xOLLJIJI.LJ(j2, callerState, c1828450xZY2, false, false, function02);
                    }
                    interfaceC1821500xOLLJIJI.LJIIIIZZ(null);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS867S0100000_36(function0, (Function0<Unit>) 176));
    }
}
