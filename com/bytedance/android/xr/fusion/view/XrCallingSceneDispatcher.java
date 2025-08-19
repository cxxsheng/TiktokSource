package com.bytedance.android.xr.fusion.view;

import X.C1811190x7i;
import X.C1817510xHu;
import X.C1819730xLU;
import X.C1821510xOM;
import X.C1821530xOO;
import X.C1821610xOW;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1828450xZY;
import X.InterfaceC1813100xAn;
import X.InterfaceC1821270xNy;
import X.InterfaceC1821500xOL;
import X.ViewOnClickListenerC1812500x9p;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.floating.XrFloatingWindowParam;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.InitState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS38S0300100_36;
import kotlin.jvm.internal.ALambdaS62S0500000_36;
import kotlin.jvm.internal.ALambdaS69S0200100_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrCallingSceneDispatcher implements InterfaceC1821270xNy, InterfaceC1813100xAn {
    public final Context a;
    public final FrameLayout b;
    public final List<C1821510xOM> c;
    public final XrRoomInfo d;
    public boolean e;
    public InterfaceC1821500xOL f;
    public final CopyOnWriteArrayList<MemberInfoDisplayView> g;
    public IXrPreviewUIEventCallback h;
    public final XrMemberPreviewDelegateHolder i;
    public final Lazy j;

    public XrCallingSceneDispatcher() {
        throw null;
    }

    static {
        new Object() { // from class: X.0xKZ
        };
    }

    @Override // X.InterfaceC1821270xNy
    public final void onAttach() {
        boolean z = true;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] XrCallingSceneDispatcher", "onAttach", 1);
        XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder = this.i;
        XrRoomInfo xrRoomInfo = this.d;
        if (xrRoomInfo == null || !xrRoomInfo.LJJIJIL()) {
            z = false;
        }
        xrMemberPreviewDelegateHolder.LIZ(z);
        LJIIJJI();
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LJIIIZ(this.c, new ALambdaS867S0100000_36(this, 150));
        }
        InterfaceC1821500xOL interfaceC1821500xOL2 = this.f;
        if (interfaceC1821500xOL2 != null) {
            interfaceC1821500xOL2.LJIIIIZZ((ViewOnClickListenerC1812500x9p) this.j.getValue());
        }
    }

    public final void LJII() {
        int size = this.c.size() - this.g.size();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAddMemberView, toAdd = ");
        sb.append(size);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        if (size <= 0) {
            return;
        }
        int i = 0;
        do {
            C1821610xOW c1821610xOW = new C1821610xOW(this.a, this.d, new ALambdaS867S0100000_36(this, 148), new ALambdaS867S0100000_36(this, 149));
            this.g.add(c1821610xOW);
            int iIndexOf = this.g.indexOf(c1821610xOW);
            c1821610xOW.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAddMemberView, addView, index = ");
            sb2.append(iIndexOf);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb2), 1);
            c1821610xOW.setImportantForAccessibility(2);
            this.b.addView(c1821610xOW, iIndexOf, layoutParams);
            i++;
        } while (i < size);
    }

    public final void LJIIJ() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullScreenShow useFloatWindowStyle = ");
        sb.append(this.e);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        if (!this.e) {
            return;
        }
        this.e = false;
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL instanceof SingleMemberDisplayDelegate) {
            Intrinsics.checkNotNull(interfaceC1821500xOL, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate");
            SingleMemberDisplayDelegate singleMemberDisplayDelegate = (SingleMemberDisplayDelegate) interfaceC1821500xOL;
            C1821610xOW c1821610xOWLJIJ = singleMemberDisplayDelegate.LJIJ();
            if (c1821610xOWLJIJ != null) {
                c1821610xOWLJIJ.setFloatWindow(false);
            }
            C1821610xOW c1821610xOWLJIILLIIL = singleMemberDisplayDelegate.LJIILLIIL(null);
            if (c1821610xOWLJIILLIIL != null) {
                c1821610xOWLJIILLIIL.setFloatWindow(false);
            }
            XrRoomInfo xrRoomInfo = singleMemberDisplayDelegate.c;
            if (xrRoomInfo != null && xrRoomInfo.LJJIIZI()) {
                singleMemberDisplayDelegate.LJJII(new ALambdaS867S0100000_36(singleMemberDisplayDelegate, 142), false);
                return;
            }
            TextView textView = singleMemberDisplayDelegate.f;
            if (textView != null) {
                textView.setVisibility(8);
            }
            C1821610xOW c1821610xOWLJIJ2 = singleMemberDisplayDelegate.LJIJ();
            if (c1821610xOWLJIJ2 == null) {
                return;
            }
            c1821610xOWLJIJ2.setCornerRadius(0.0f);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void onDetach() {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        SingleMemberDisplayDelegate singleMemberDisplayDelegate;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetach, memberViewList.size = ");
        sb.append(this.g.size());
        Boolean boolValueOf = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if ((interfaceC1821500xOL instanceof SingleMemberDisplayDelegate) && (singleMemberDisplayDelegate = (SingleMemberDisplayDelegate) interfaceC1821500xOL) != null && XrUseSurfaceViewExp.LIZ()) {
            singleMemberDisplayDelegate.n.LIZIZ("onDetach");
        }
        InterfaceC1821500xOL interfaceC1821500xOL2 = this.f;
        if (interfaceC1821500xOL2 != null) {
            interfaceC1821500xOL2.LJIIIIZZ(null);
        }
        Iterator<MemberInfoDisplayView> it = this.g.iterator();
        while (it.hasNext()) {
            MemberInfoDisplayView next = it.next();
            Intrinsics.checkNotNull(next);
            C1822360xPj.LIZ(next);
        }
        GroupMemberDisplayDelegate groupMemberDisplayDelegate = this.i.LIZIZ;
        if (groupMemberDisplayDelegate != null) {
            groupMemberDisplayDelegate.LJIILLIIL();
        }
        XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder = this.i;
        if (xrMemberPreviewDelegateHolder.LIZ && (xrRoomInfo = XrCallingSceneDispatcher.this.d) != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            SingleMemberDisplayDelegate singleMemberDisplayDelegate2 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate2 != null) {
                boolValueOf = Boolean.valueOf(singleMemberDisplayDelegate2.i);
            }
            xrEvnModel.setRemoteOrUpRemote(boolValueOf);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.lqf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().cancel();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.bgm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.animate().cancel();
        }
    }

    public final void LJIIJJI() {
        MemberInfoDisplayView next;
        Long lValueOf;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewByMemberList, memberList.size = ");
        sb.append(this.c.size());
        sb.append(", memberViewList.size = ");
        sb.append(this.g.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        List<C1821510xOM> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C1821510xOM) it.next()).LIZ));
        }
        CopyOnWriteArrayList<MemberInfoDisplayView> copyOnWriteArrayList = this.g;
        ArrayList arrayList2 = new ArrayList();
        Iterator<MemberInfoDisplayView> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            MemberInfoDisplayView next2 = it2.next();
            C1821510xOM currentModel = next2.getCurrentModel();
            if (currentModel != null) {
                lValueOf = Long.valueOf(currentModel.LIZ);
            } else {
                lValueOf = null;
            }
            if (!CollectionsKt___CollectionsKt.contains(arrayList, lValueOf)) {
                arrayList2.add(next2);
            }
        }
        copyOnWriteArrayList.removeAll(arrayList2);
        for (C1821510xOM c1821510xOM : this.c) {
            long j = c1821510xOM.LIZ;
            Iterator<MemberInfoDisplayView> it3 = this.g.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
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
                C1821610xOW c1821610xOW = new C1821610xOW(this.a, this.d, new ALambdaS867S0100000_36(this, 152), new ALambdaS867S0100000_36(this, 153));
                c1821610xOW.LJI(c1821510xOM);
                c1821610xOW.setImportantForAccessibility(2);
                this.g.add(c1821610xOW);
            } else {
                memberInfoDisplayView.LJI(c1821510xOM);
                memberInfoDisplayView.LJFF();
            }
        }
        Iterator<MemberInfoDisplayView> it4 = this.g.iterator();
        int i = 0;
        while (it4.hasNext()) {
            int i2 = i + 1;
            MemberInfoDisplayView next3 = it4.next();
            if (!Intrinsics.areEqual(next3.getParent(), this.b)) {
                Intrinsics.checkNotNull(next3);
                C1822360xPj.LIZ(next3);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                next3.setVisibility(8);
                this.b.setVisibility(0);
                this.b.setAlpha(1.0f);
                C1822360xPj.LIZLLL(this.b, next3, i, layoutParams);
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] XrCallingSceneDispatcher", "updateViewByMemberList, addView, index = " + i, 1);
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIZ(IXrPreviewUIEventCallback iXrPreviewUIEventCallback) {
        this.h = iXrPreviewUIEventCallback;
    }

    public final class XrMemberPreviewDelegateHolder {
        public boolean LIZ = true;
        public GroupMemberDisplayDelegate LIZIZ;
        public SingleMemberDisplayDelegate LIZJ;

        public XrMemberPreviewDelegateHolder() {
        }

        public final void LIZ(boolean z) {
            InterfaceC1821500xOL interfaceC1821500xOL;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCurrentDelegate isSingleModel: ");
            sb.append(z);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
            this.LIZ = z;
            XrCallingSceneDispatcher xrCallingSceneDispatcher = XrCallingSceneDispatcher.this;
            if (z) {
                if (this.LIZJ == null) {
                    XrCallingSceneDispatcher xrCallingSceneDispatcher2 = XrCallingSceneDispatcher.this;
                    this.LIZJ = new SingleMemberDisplayDelegate(xrCallingSceneDispatcher2.a, xrCallingSceneDispatcher2.b, xrCallingSceneDispatcher2.c, xrCallingSceneDispatcher2.d, new ALambdaS867S0100000_36(xrCallingSceneDispatcher2, 145));
                }
                interfaceC1821500xOL = this.LIZJ;
            } else {
                if (this.LIZIZ == null) {
                    XrCallingSceneDispatcher xrCallingSceneDispatcher3 = XrCallingSceneDispatcher.this;
                    this.LIZIZ = new GroupMemberDisplayDelegate(xrCallingSceneDispatcher3.a, xrCallingSceneDispatcher3.b, xrCallingSceneDispatcher3.c, xrCallingSceneDispatcher3.d);
                }
                interfaceC1821500xOL = this.LIZIZ;
            }
            xrCallingSceneDispatcher.f = interfaceC1821500xOL;
        }
    }

    @Override // X.InterfaceC1813100xAn
    public final void LJIJI(boolean z) {
        Iterator<MemberInfoDisplayView> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJFF(final List<C1821510xOM> memberList) {
        boolean z;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addDisplayViewToContainer size:");
        sb.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder = this.i;
        XrRoomInfo xrRoomInfo = this.d;
        if (xrRoomInfo != null && xrRoomInfo.LJJIJIL()) {
            z = true;
        } else {
            z = false;
        }
        xrMemberPreviewDelegateHolder.LIZ(z);
        if (!this.i.LIZ) {
            AvCallPreviewConfig.LIZ.getClass();
            AvCallPreviewConfig.LIZLLL = true;
        }
        LJIIJJI();
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LJIIIZ(memberList, new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher$initDisplayLayout$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    XrRoomInfo xrRoomInfo2;
                    XrEvnModel xrEvnModel;
                    Object next;
                    InterfaceC1821500xOL interfaceC1821500xOL2;
                    XrEvnModel xrEvnModel2;
                    XrRoomInfo xrRoomInfo3 = this.this$0.d;
                    if ((xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null && xrEvnModel2.isFromWindow()) || ((xrRoomInfo2 = this.this$0.d) != null && (xrEvnModel = xrRoomInfo2.LJI) != null && xrEvnModel.isFloatWindow())) {
                        Iterator<T> it = memberList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((C1821510xOM) next).LIZ == XrUserManager.LIZJ()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1821510xOM c1821510xOM = (C1821510xOM) next;
                        if (c1821510xOM != null && (interfaceC1821500xOL2 = this.this$0.f) != null) {
                            interfaceC1821500xOL2.LJ(c1821510xOM.LIZ, c1821510xOM.LIZLLL, c1821510xOM.LIZJ, true, false, null);
                        }
                    }
                    XrCallingSceneDispatcher xrCallingSceneDispatcher = this.this$0;
                    InterfaceC1821500xOL interfaceC1821500xOL3 = xrCallingSceneDispatcher.f;
                    if (interfaceC1821500xOL3 != null) {
                        interfaceC1821500xOL3.LJIIIIZZ((ViewOnClickListenerC1812500x9p) xrCallingSceneDispatcher.j.getValue());
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (this.e) {
            XrFloatingWindowParam xrFloatingWindowParamLJFF = XrCallingFloatWindowController.LJFF(Boolean.TRUE, false, false, false, 62);
            Pair pair = new Pair(Integer.valueOf(xrFloatingWindowParamLJFF.getWindowWidth()), Integer.valueOf(xrFloatingWindowParamLJFF.getWindowHeight()));
            IXrPreviewUIEventCallback iXrPreviewUIEventCallback = this.h;
            if (iXrPreviewUIEventCallback != null) {
                iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.FLOAT_WINDOW_UPDATE_SIZE.getValue(), pair);
            }
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIIZZ(C1811190x7i changes) {
        final C1821610xOW c1821610xOW;
        Intrinsics.checkNotNullParameter(changes, "changes");
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL instanceof SingleMemberDisplayDelegate) {
            Intrinsics.checkNotNull(interfaceC1821500xOL, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate");
            final SingleMemberDisplayDelegate singleMemberDisplayDelegate = (SingleMemberDisplayDelegate) interfaceC1821500xOL;
            singleMemberDisplayDelegate.getClass();
            Boolean bool = changes.LIZ;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onScreenSizeChange, screenLayoutSizeChange=");
            sb.append(bool);
            sb.append(", AvCallPreviewStyle=");
            sb.append(singleMemberDisplayDelegate.g.getValue());
            sb.append("thread=");
            sb.append(ThreadMethodProxy.currentThread());
            xrRtcLogger.LJI("[xr_preview] SingleMemberDisplayDelegate", StringBuilderCache.release(sb));
            if (bool != null) {
                bool.booleanValue();
                if (singleMemberDisplayDelegate.g.getValue() == IAvCallViewController$AvCallPreviewStyle.TRADITIONAL) {
                    if (singleMemberDisplayDelegate.i) {
                        c1821610xOW = singleMemberDisplayDelegate.f7392m;
                    } else {
                        c1821610xOW = singleMemberDisplayDelegate.l;
                    }
                    if (c1821610xOW != null) {
                        TimonTransmit.android_view_View_post(c1821610xOW, new Runnable() { // from class: X.0xPA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                C1821610xOW c1821610xOW2 = c1821610xOW;
                                Float fValueOf = Float.valueOf(singleMemberDisplayDelegate.LJIJI());
                                Float.valueOf(singleMemberDisplayDelegate.LJIJJ());
                                c1821540xOP.getClass();
                                C1821540xOP.LJ(c1821610xOW2, null, false, fValueOf, null);
                            }
                        });
                    }
                }
                if (singleMemberDisplayDelegate.g.getValue() == IAvCallViewController$AvCallPreviewStyle.AVERAGE) {
                    float f = (changes.LIZIZ - changes.LIZJ) / 4;
                    C1821610xOW c1821610xOW2 = singleMemberDisplayDelegate.f7392m;
                    if (c1821610xOW2 != null) {
                        if (c1821610xOW2.getTranslationY() > 0.0f) {
                            c1821610xOW2.setTranslationY(c1821610xOW2.getTranslationY() + f);
                        } else {
                            c1821610xOW2.setTranslationY(c1821610xOW2.getTranslationY() - f);
                        }
                    }
                    C1821610xOW c1821610xOW3 = singleMemberDisplayDelegate.l;
                    if (c1821610xOW3 != null) {
                        if (c1821610xOW3.getTranslationY() > 0.0f) {
                            c1821610xOW3.setTranslationY(c1821610xOW3.getTranslationY() + f);
                        } else {
                            c1821610xOW3.setTranslationY(c1821610xOW3.getTranslationY() - f);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZJ(int i, long j) {
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LIZJ(i, j);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZ(long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LIZ(j, status);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJI(long j, RecordState status) {
        int i;
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL instanceof GroupMemberDisplayDelegate) {
            Intrinsics.checkNotNull(interfaceC1821500xOL, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate");
            GroupMemberDisplayDelegate groupMemberDisplayDelegate = (GroupMemberDisplayDelegate) interfaceC1821500xOL;
            groupMemberDisplayDelegate.getClass();
            C1821610xOW c1821610xOWLJIILJJIL = groupMemberDisplayDelegate.LJIILJJIL(j);
            if (c1821610xOWLJIILJJIL != null) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateRecordStatus, status = ");
                sb.append(status);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] CallingMemberInfoDisplayView", StringBuilderCache.release(sb), 1);
                C1821510xOM currentModel = c1821610xOWLJIILJJIL.getCurrentModel();
                if (currentModel != null && currentModel.LJ != status) {
                    currentModel.LJ = status;
                    View viewLJIIIIZZ = c1821610xOWLJIILJJIL.LJIIIIZZ(R.id.vnm);
                    if (currentModel.LJ == RecordState.IS_RECORDING && c1821610xOWLJIILJJIL.I) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    viewLJIIIIZZ.setVisibility(i);
                    c1821610xOWLJIILJJIL.LJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZLLL(final long j, final XrFusionTexturePresenter$removeMemberTask$1 animateDoneCallback) {
        Object next;
        CallerState callerState;
        XrRoomInfo xrRoomInfo;
        ServerRoom serverRoom;
        InitState initState;
        XrEvnModel xrEvnModel;
        XrRoomInfo xrRoomInfo2;
        ServerRoom serverRoom2;
        InitState initState2;
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        int size = this.c.size();
        Iterator<T> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1821510xOM) next).LIZ == XrUserManager.LIZJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1821510xOM c1821510xOM = (C1821510xOM) next;
        if (c1821510xOM != null) {
            callerState = c1821510xOM.LIZLLL;
        } else {
            callerState = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMemberTask currentMemberSize: ");
        sb.append(size);
        sb.append(", currentState: ");
        sb.append(callerState);
        sb.append(" isUseSingleView: ");
        sb.append(this.i.LIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        if (size == 3 && callerState == CallerState.ACCEPTED && (xrRoomInfo2 = this.d) != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null && (initState2 = serverRoom2.getInitState()) != null && initState2.getEntrance_type() == 1) {
            XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder = this.i;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher$removeMember$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    animateDoneCallback.invoke();
                    return Unit.INSTANCE;
                }
            };
            xrMemberPreviewDelegateHolder.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exchangeToSingleMemberDisplayLayout imUid: ");
            sb2.append(j);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb2), 1);
            xrMemberPreviewDelegateHolder.LIZ(true);
            GroupMemberDisplayDelegate groupMemberDisplayDelegate = xrMemberPreviewDelegateHolder.LIZIZ;
            if (groupMemberDisplayDelegate != null) {
                groupMemberDisplayDelegate.LJIIL(j, AFLambdaS394S0000000_36.get$arr$(25), new ALambdaS38S0300100_36(XrCallingSceneDispatcher.this, (XrCallingSceneDispatcher) xrMemberPreviewDelegateHolder, (XrMemberPreviewDelegateHolder) function0, (Function0<Unit>) j, 1L));
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo3 = this.d;
        if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null && xrEvnModel.getHasSwitchGroupCall()) {
            InterfaceC1821500xOL interfaceC1821500xOL = this.f;
            if (interfaceC1821500xOL == null) {
                return;
            }
            interfaceC1821500xOL.LJIIL(j, AFLambdaS394S0000000_36.get$arr$(25), new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher$removeMember$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    List<C1821510xOM> list = this.this$0.c;
                    long j2 = j;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C1821510xOM) obj).LIZ == j2) {
                            arrayList.add(obj);
                        }
                    }
                    this.this$0.c.removeAll(arrayList);
                    animateDoneCallback.invoke();
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (size == 2 && callerState == CallerState.ACCEPTED && (xrRoomInfo = this.d) != null && (serverRoom = xrRoomInfo.LIZJ) != null && (initState = serverRoom.getInitState()) != null && initState.getEntrance_type() == 1) {
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJIILLIIL()) {
                InterfaceC1821500xOL interfaceC1821500xOL2 = this.f;
                if (interfaceC1821500xOL2 == null) {
                    return;
                }
                interfaceC1821500xOL2.LJIIL(j, AFLambdaS394S0000000_36.get$arr$(25), new ALambdaS69S0200100_36(this, (XrCallingSceneDispatcher) animateDoneCallback, (Function0<Unit>) j, 0L));
                return;
            }
        }
        animateDoneCallback.invoke();
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZIZ(Integer num, C1821510xOM callerModel, final Function0<Unit> animateDoneCallback) {
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyleLJI;
        Boolean boolValueOf;
        C1821610xOW c1821610xOW;
        C1821510xOM currentModel;
        View view;
        View view2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        C1821610xOW c1821610xOW2;
        C1821610xOW c1821610xOW3;
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        int size = this.c.size();
        XrMemberPreviewDelegateHolder xrMemberPreviewDelegateHolder = this.i;
        if (xrMemberPreviewDelegateHolder.LIZ && size == 2) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher$addMember$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    animateDoneCallback.invoke();
                    return Unit.INSTANCE;
                }
            };
            xrMemberPreviewDelegateHolder.LIZ(false);
            AvCallPreviewConfig.LIZ.getClass();
            AvCallPreviewConfig.LIZLLL = true;
            SingleMemberDisplayDelegate singleMemberDisplayDelegate = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate != null) {
                iAvCallViewController$AvCallPreviewStyleLJI = singleMemberDisplayDelegate.LJI();
            } else {
                iAvCallViewController$AvCallPreviewStyleLJI = null;
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exchangeToGroupMemberDisplayLayout index: ");
            sb.append(num);
            sb.append(", callerModel: ");
            sb.append(callerModel);
            sb.append(", previewStyle: ");
            sb.append(iAvCallViewController$AvCallPreviewStyleLJI);
            sb.append(" isRemoteUporSmall: ");
            SingleMemberDisplayDelegate singleMemberDisplayDelegate2 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate2 != null) {
                boolValueOf = Boolean.valueOf(singleMemberDisplayDelegate2.i);
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
            SingleMemberDisplayDelegate singleMemberDisplayDelegate3 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate3 != null && (c1821610xOW3 = singleMemberDisplayDelegate3.f7392m) != null) {
                c1821610xOW3.setOnMoveGestureListener(null);
            }
            SingleMemberDisplayDelegate singleMemberDisplayDelegate4 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate4 != null && (c1821610xOW2 = singleMemberDisplayDelegate4.l) != null) {
                c1821610xOW2.setOnMoveGestureListener(null);
            }
            SingleMemberDisplayDelegate singleMemberDisplayDelegate5 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate5 != null && (view2 = singleMemberDisplayDelegate5.e) != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            SingleMemberDisplayDelegate singleMemberDisplayDelegate6 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate6 != null && (view = singleMemberDisplayDelegate6.e) != null) {
                view.setAlpha(0.0f);
            }
            SingleMemberDisplayDelegate singleMemberDisplayDelegate7 = xrMemberPreviewDelegateHolder.LIZJ;
            if (singleMemberDisplayDelegate7 != null && XrUseSurfaceViewExp.LIZ()) {
                singleMemberDisplayDelegate7.n.LIZIZ("change_to_group");
            }
            if (iAvCallViewController$AvCallPreviewStyleLJI != null) {
                int i = C1821530xOO.LIZ[iAvCallViewController$AvCallPreviewStyleLJI.ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        List<C1821510xOM> list = CollectionsKt___CollectionsKt.toList(XrCallingSceneDispatcher.this.c);
                        GroupMemberDisplayDelegate groupMemberDisplayDelegate = xrMemberPreviewDelegateHolder.LIZIZ;
                        if (groupMemberDisplayDelegate != null) {
                            groupMemberDisplayDelegate.LJIIIZ(list, new ALambdaS62S0500000_36(num, (Integer) XrCallingSceneDispatcher.this, (XrCallingSceneDispatcher) callerModel, (C1821510xOM) xrMemberPreviewDelegateHolder, (XrMemberPreviewDelegateHolder) function0, (Function0<Unit>) 0));
                        }
                    }
                } else {
                    SingleMemberDisplayDelegate singleMemberDisplayDelegate8 = xrMemberPreviewDelegateHolder.LIZJ;
                    if (singleMemberDisplayDelegate8 != null) {
                        if (singleMemberDisplayDelegate8.i) {
                            c1821610xOW = singleMemberDisplayDelegate8.f7392m;
                        } else {
                            c1821610xOW = singleMemberDisplayDelegate8.l;
                        }
                    } else {
                        c1821610xOW = null;
                    }
                    if (num != null && num.intValue() > 0) {
                        XrCallingSceneDispatcher.this.c.add(num.intValue(), callerModel);
                    } else {
                        XrCallingSceneDispatcher.this.c.add(callerModel);
                    }
                    int i2 = 0;
                    final int i3 = -1;
                    for (Object obj : XrCallingSceneDispatcher.this.c) {
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1821510xOM c1821510xOM = (C1821510xOM) obj;
                        if (c1821610xOW != null && (currentModel = c1821610xOW.getCurrentModel()) != null && c1821510xOM.LIZ == currentModel.LIZ) {
                            i3 = i2;
                        }
                        i2 = i4;
                    }
                    XrCallingSceneDispatcher.this.LJII();
                    final GroupMemberDisplayDelegate groupMemberDisplayDelegate2 = xrMemberPreviewDelegateHolder.LIZIZ;
                    if (groupMemberDisplayDelegate2 != null) {
                        final List<C1821510xOM> memberList = XrCallingSceneDispatcher.this.c;
                        final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(function0, (Function0<Unit>) 146);
                        Intrinsics.checkNotNullParameter(memberList, "memberList");
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("generateGroupMemberLayout, floatViewIdx: ");
                        sb2.append(i3);
                        sb2.append(", memberList = ");
                        sb2.append(memberList.size());
                        sb2.append(", width = ");
                        sb2.append(groupMemberDisplayDelegate2.a.getWidth());
                        sb2.append(", height = ");
                        sb2.append(groupMemberDisplayDelegate2.a.getHeight());
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb2), 1);
                        if (i3 == -1) {
                            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                            xrRtcLogger2.LIZ(C1817510xHu.LIZIZ(), "[xr_preview] GroupMemberDisplayDelegate", "floatViewIdx = -1 and return...", null);
                        } else if (c1821610xOW == null) {
                            C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
                            xrRtcLogger2.LIZ(C1817510xHu.LIZIZ(), "[xr_preview] GroupMemberDisplayDelegate", "floatView is null and return ...", null);
                        } else {
                            final Ref.IntRef intRef = new Ref.IntRef();
                            intRef.element = groupMemberDisplayDelegate2.a.getWidth();
                            final Ref.IntRef intRef2 = new Ref.IntRef();
                            intRef2.element = groupMemberDisplayDelegate2.a.getHeight();
                            final C1821610xOW c1821610xOW4 = c1821610xOW;
                            Function0<Unit> function02 = new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.GroupMemberDisplayDelegate$generateGroupMemberLayout$generateGroupMemberLayout$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    Long lValueOf;
                                    Long lValueOf2;
                                    Long lValueOf3;
                                    C1821510xOM currentModel2;
                                    groupMemberDisplayDelegate2.LJIILL(memberList);
                                    final View viewLJIILIIL = groupMemberDisplayDelegate2.LJIILIIL(0);
                                    final View viewLJIILIIL2 = groupMemberDisplayDelegate2.LJIILIIL(1);
                                    View viewLJIILIIL3 = groupMemberDisplayDelegate2.LJIILIIL(2);
                                    viewLJIILIIL.setVisibility(0);
                                    viewLJIILIIL2.setVisibility(0);
                                    viewLJIILIIL3.setVisibility(0);
                                    ViewCompat.setZ(viewLJIILIIL, -2.0f);
                                    ViewCompat.setZ(viewLJIILIIL2, -2.0f);
                                    ViewCompat.setZ(viewLJIILIIL3, -2.0f);
                                    if (i3 == 0) {
                                        viewLJIILIIL2.setScaleX(0.5f);
                                        viewLJIILIIL2.setScaleY(0.5f);
                                        viewLJIILIIL2.setTranslationY(((-intRef2.element) * 1.0f) / 4);
                                        viewLJIILIIL2.setTranslationX(intRef.element * 0.75f);
                                        ViewCompat.setZ(viewLJIILIIL, -1.0f);
                                    } else {
                                        viewLJIILIIL.setTranslationY(((-intRef2.element) * 1.0f) / 4);
                                        viewLJIILIIL.setScaleY(0.5f);
                                        ViewCompat.setZ(viewLJIILIIL2, -1.0f);
                                    }
                                    viewLJIILIIL3.setScaleY(0.5f);
                                    viewLJIILIIL3.setTranslationY(intRef2.element * 0.25f);
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    valueAnimatorOfFloat.setDuration(300L);
                                    final int i5 = i3;
                                    final Ref.IntRef intRef3 = intRef;
                                    final Function0<Unit> function03 = aLambdaS867S0100000_36;
                                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03rR
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator animator) {
                                            Intrinsics.checkNotNullParameter(animator, "animator");
                                            if (i5 == 0) {
                                                Object animatedValue = animator.getAnimatedValue();
                                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                viewLJIILIIL2.setTranslationX((intRef3.element * 0.75f) - ((((Float) animatedValue).floatValue() * intRef3.element) / 2.0f));
                                            } else {
                                                View view3 = viewLJIILIIL;
                                                Object animatedValue2 = animator.getAnimatedValue();
                                                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                                                view3.setScaleX(((Float) animatedValue2).floatValue() / 2.0f);
                                                Object animatedValue3 = animator.getAnimatedValue();
                                                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                                                viewLJIILIIL.setTranslationX(intRef3.element * (-0.25f) * ((Float) animatedValue3).floatValue());
                                            }
                                            Object animatedValue4 = animator.getAnimatedValue();
                                            Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                                            if (((Float) animatedValue4).floatValue() == 1.0f) {
                                                function03.invoke();
                                            }
                                        }
                                    });
                                    valueAnimatorOfFloat.start();
                                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("container1: ");
                                    Intrinsics.checkNotNull(viewLJIILIIL, "null cannot be cast to non-null type com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView");
                                    C1821510xOM currentModel3 = ((MemberInfoDisplayView) viewLJIILIIL).getCurrentModel();
                                    if (currentModel3 != null) {
                                        lValueOf = Long.valueOf(currentModel3.LIZ);
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb3.append(lValueOf);
                                    sb3.append(", container2: ");
                                    Intrinsics.checkNotNull(viewLJIILIIL2, "null cannot be cast to non-null type com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView");
                                    C1821510xOM currentModel4 = ((MemberInfoDisplayView) viewLJIILIIL2).getCurrentModel();
                                    if (currentModel4 != null) {
                                        lValueOf2 = Long.valueOf(currentModel4.LIZ);
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    sb3.append(lValueOf2);
                                    sb3.append(",floatView: ");
                                    MemberInfoDisplayView memberInfoDisplayView = c1821610xOW4;
                                    if (memberInfoDisplayView != null && (currentModel2 = memberInfoDisplayView.getCurrentModel()) != null) {
                                        lValueOf3 = Long.valueOf(currentModel2.LIZ);
                                    } else {
                                        lValueOf3 = null;
                                    }
                                    sb3.append(lValueOf3);
                                    C1822560xQ3.LIZLLL(xrRtcLogger3, null, "[xr_preview] GroupMemberDisplayDelegate", StringBuilderCache.release(sb3), 1);
                                    if (i3 == 0) {
                                        GroupMemberDisplayDelegate groupMemberDisplayDelegate3 = groupMemberDisplayDelegate2;
                                        MemberInfoDisplayView memberInfoDisplayView2 = c1821610xOW4;
                                        int i6 = intRef.element;
                                        int i7 = intRef2.element;
                                        groupMemberDisplayDelegate3.getClass();
                                        GroupMemberDisplayDelegate.LJIIJJI(memberInfoDisplayView2, i6, i7, true);
                                    } else {
                                        GroupMemberDisplayDelegate groupMemberDisplayDelegate4 = groupMemberDisplayDelegate2;
                                        MemberInfoDisplayView memberInfoDisplayView3 = c1821610xOW4;
                                        int i8 = intRef.element;
                                        int i9 = intRef2.element;
                                        groupMemberDisplayDelegate4.getClass();
                                        GroupMemberDisplayDelegate.LJIIJJI(memberInfoDisplayView3, i8, i9, false);
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            if (intRef.element <= 0 && intRef2.element <= 0) {
                                aLambdaS867S0100000_36.invoke();
                            } else {
                                function02.invoke();
                            }
                        }
                    }
                }
            }
            GroupMemberDisplayDelegate groupMemberDisplayDelegate3 = xrMemberPreviewDelegateHolder.LIZIZ;
            if (groupMemberDisplayDelegate3 != null) {
                groupMemberDisplayDelegate3.LJIIIIZZ((ViewOnClickListenerC1812500x9p) XrCallingSceneDispatcher.this.j.getValue());
                return;
            }
            return;
        }
        if (num != null && num.intValue() > 0) {
            this.c.add(num.intValue(), callerModel);
        } else {
            this.c.add(callerModel);
        }
        LJII();
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL == null) {
            return;
        }
        interfaceC1821500xOL.LIZIZ(num, callerModel, new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher$addMember$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                animateDoneCallback.invoke();
                return Unit.INSTANCE;
            }
        });
    }

    public XrCallingSceneDispatcher(Context context, FrameLayout containerView, List memberList, XrRoomInfo xrRoomInfo) {
        XrRingToneInfo xrRingToneInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.a = context;
        this.b = containerView;
        this.c = memberList;
        this.d = xrRoomInfo;
        this.e = false;
        System.currentTimeMillis();
        this.g = new CopyOnWriteArrayList<>();
        this.i = new XrMemberPreviewDelegateHolder();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 151));
        if (xrRoomInfo != null && (xrRingToneInfo = xrRoomInfo.LJII) != null) {
            XrRingToneInfo.LIZJ(xrRingToneInfo, this);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJ(long j, CallerState status, C1828450xZY c1828450xZY, ModelUpdateReason modelUpdateReason, Function0<Unit> function0) {
        XrRoomInfo xrRoomInfo;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(modelUpdateReason, "modelUpdateReason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCallerStatus uid = ");
        sb.append(j);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", updateReason = ");
        sb.append(modelUpdateReason);
        sb.append(", textureView = ");
        sb.append(c1828450xZY);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        InterfaceC1821500xOL interfaceC1821500xOL = this.f;
        if (interfaceC1821500xOL != null) {
            int i = C1819730xLU.LIZ[modelUpdateReason.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (j != XrUserManager.LIZJ() && status == CallerState.ACCEPTED) {
                            interfaceC1821500xOL.LJ(j, status, c1828450xZY, true, true, function0);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    XrRoomInfo xrRoomInfo2 = this.d;
                    if ((xrRoomInfo2 != null && xrRoomInfo2.LJJIIZI()) || ((xrRoomInfo = this.d) != null && xrRoomInfo.LJJ())) {
                        interfaceC1821500xOL.LJ(j, status, c1828450xZY, true, true, function0);
                    }
                }
            } else {
                interfaceC1821500xOL.LJ(j, status, c1828450xZY, false, false, function0);
            }
            interfaceC1821500xOL.LJIIIIZZ((ViewOnClickListenerC1812500x9p) this.j.getValue());
        }
    }
}
