package com.bytedance.android.xr.fusion.view;

import X.C0OA2;
import X.C1811190x7i;
import X.C1814130xCS;
import X.C1820480xMh;
import X.C1821510xOM;
import X.C1821660xOb;
import X.C1821670xOc;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1828450xZY;
import X.C961510b1G;
import X.HandlerC791130Utw;
import X.InterfaceC1821270xNy;
import X.InterfaceC1821500xOL;
import X.InterfaceC1822120xPL;
import Y.AUListenerS172S0300000_36;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.CoPlayInViteLimitCountSettings;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.floatwindow.VideoWindowLayout;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$GestureType;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate;
import com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS351S0300000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrFeedShareSceneDispatcher implements InterfaceC1821270xNy {
    public final Context a;
    public final VideoWindowLayout b;
    public final FrameLayout c;
    public final List<C1821510xOM> d;
    public final XrRoomInfo e;
    public final View f;
    public boolean g;
    public final CopyOnWriteArrayList<MemberInfoDisplayView> h;
    public long i;
    public IXrPreviewUIEventCallback j;
    public final Lazy k;
    public final XrInteractDelegateHolder l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1821500xOL f7396m;
    public final Lazy n;
    public volatile boolean o;
    public final C1821660xOb p;

    @Override // X.InterfaceC1821270xNy
    public final void LJI(long j, RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    static {
        new Object() { // from class: X.0xKa
        };
    }

    public final FeedShareTopInviteWidget LJIIJ() {
        return (FeedShareTopInviteWidget) this.n.getValue();
    }

    public final boolean LJIIJJI() {
        Iterator<C1821510xOM> it = this.d.iterator();
        while (it.hasNext()) {
            if (it.next().LJFF == CameraState.OPEN) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJIILJJIL() {
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJIILLIIL() && !C1820480xMh.LIZ(this.e)) {
            return false;
        }
        return true;
    }

    public final int LJIIL() {
        int width = 0;
        View childAt = this.b.getChildAt(0);
        if (childAt != null) {
            width = childAt.getWidth();
        }
        if (width <= C1814130xCS.LIZ(64).intValue()) {
            Lazy lazy = CoPlayInViteLimitCountSettings.LIZ;
            return ((Number) CoPlayInViteLimitCountSettings.LIZ.getValue()).intValue();
        }
        return 2;
    }

    public final class XrInteractDelegateHolder {
        public FeedShareDisplayDelegate LIZ;
        public FeedShareDisplayDelegate LIZIZ;
        public C1821670xOc LIZJ;

        public final InterfaceC1821500xOL LIZJ() {
            InterfaceC1821500xOL interfaceC1821500xOL;
            XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = XrFeedShareSceneDispatcher.this;
            if (xrFeedShareSceneDispatcher.g) {
                if (this.LIZJ == null) {
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher2 = XrFeedShareSceneDispatcher.this;
                    this.LIZJ = new C1821670xOc(xrFeedShareSceneDispatcher2.a, xrFeedShareSceneDispatcher2.c, xrFeedShareSceneDispatcher2.d, xrFeedShareSceneDispatcher2.e);
                }
                interfaceC1821500xOL = this.LIZJ;
            } else if (xrFeedShareSceneDispatcher.LJIILJJIL()) {
                if (this.LIZIZ == null) {
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher3 = XrFeedShareSceneDispatcher.this;
                    this.LIZIZ = new FeedShareDisplayDelegate(xrFeedShareSceneDispatcher3.a, xrFeedShareSceneDispatcher3.b, xrFeedShareSceneDispatcher3.d, xrFeedShareSceneDispatcher3.e, true, new ALambdaS867S0100000_36(xrFeedShareSceneDispatcher3, 158));
                }
                interfaceC1821500xOL = this.LIZIZ;
            } else {
                if (this.LIZ == null) {
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher4 = XrFeedShareSceneDispatcher.this;
                    FeedShareDisplayDelegate feedShareDisplayDelegate = new FeedShareDisplayDelegate(xrFeedShareSceneDispatcher4.a, xrFeedShareSceneDispatcher4.b, xrFeedShareSceneDispatcher4.d, xrFeedShareSceneDispatcher4.e, false, new ALambdaS867S0100000_36(xrFeedShareSceneDispatcher4, 159));
                    this.LIZ = feedShareDisplayDelegate;
                    feedShareDisplayDelegate.LJIILLIIL(Boolean.FALSE, 0.0f);
                }
                interfaceC1821500xOL = this.LIZ;
            }
            xrFeedShareSceneDispatcher.f7396m = interfaceC1821500xOL;
            return XrFeedShareSceneDispatcher.this.f7396m;
        }

        public final void LIZIZ() {
            XrChatMsgPresenter xrChatMsgPresenterLJIIL;
            XrChatMsgPresenter xrChatMsgPresenterLJIIL2;
            Handler handler;
            Handler handler2;
            FeedShareDisplayDelegate feedShareDisplayDelegate = this.LIZ;
            if (feedShareDisplayDelegate != null) {
                feedShareDisplayDelegate.LJFF(null);
            }
            C1821670xOc c1821670xOc = this.LIZJ;
            if (c1821670xOc != null) {
                c1821670xOc.LJFF(null);
            }
            FeedShareDisplayDelegate feedShareDisplayDelegate2 = this.LIZIZ;
            if (feedShareDisplayDelegate2 != null) {
                feedShareDisplayDelegate2.LJFF(null);
            }
            FeedShareDisplayDelegate feedShareDisplayDelegate3 = this.LIZ;
            if (feedShareDisplayDelegate3 != null && (handler2 = feedShareDisplayDelegate3.b.getHandler()) != null) {
                QmiHandler.removeCallbacks2(handler2, feedShareDisplayDelegate3.h);
            }
            FeedShareDisplayDelegate feedShareDisplayDelegate4 = this.LIZ;
            if (feedShareDisplayDelegate4 != null) {
                feedShareDisplayDelegate4.LJIL();
            }
            FeedShareDisplayDelegate feedShareDisplayDelegate5 = this.LIZIZ;
            if (feedShareDisplayDelegate5 != null && (handler = feedShareDisplayDelegate5.b.getHandler()) != null) {
                QmiHandler.removeCallbacks2(handler, feedShareDisplayDelegate5.h);
            }
            FeedShareDisplayDelegate feedShareDisplayDelegate6 = this.LIZ;
            if (feedShareDisplayDelegate6 != null) {
                XrRoomInfo xrRoomInfo = feedShareDisplayDelegate6.d;
                if (xrRoomInfo != null && (xrChatMsgPresenterLJIIL2 = xrRoomInfo.LJIIL()) != null) {
                    xrChatMsgPresenterLJIIL2.LIZIZ.remove("FeedShareDisplayDelegate");
                    xrChatMsgPresenterLJIIL2.LIZJ.clear();
                }
                VideoWindowLayout videoWindowLayout = feedShareDisplayDelegate6.b;
                FeedShareDetectListener listener = feedShareDisplayDelegate6.LJIJI();
                videoWindowLayout.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (videoWindowLayout.k.contains(listener)) {
                    videoWindowLayout.k.remove(listener);
                }
            }
            FeedShareDisplayDelegate feedShareDisplayDelegate7 = this.LIZIZ;
            if (feedShareDisplayDelegate7 != null) {
                XrRoomInfo xrRoomInfo2 = feedShareDisplayDelegate7.d;
                if (xrRoomInfo2 != null && (xrChatMsgPresenterLJIIL = xrRoomInfo2.LJIIL()) != null) {
                    xrChatMsgPresenterLJIIL.LIZIZ.remove("FeedShareDisplayDelegate");
                    xrChatMsgPresenterLJIIL.LIZJ.clear();
                }
                VideoWindowLayout videoWindowLayout2 = feedShareDisplayDelegate7.b;
                FeedShareDetectListener listener2 = feedShareDisplayDelegate7.LJIJI();
                videoWindowLayout2.getClass();
                Intrinsics.checkNotNullParameter(listener2, "listener");
                if (videoWindowLayout2.k.contains(listener2)) {
                    videoWindowLayout2.k.remove(listener2);
                }
            }
            C1821670xOc c1821670xOc2 = this.LIZJ;
            if (c1821670xOc2 != null) {
                HandlerC791130Utw handlerC791130Utw = c1821670xOc2.j;
                if (handlerC791130Utw != null) {
                    QmiHandler.removeMessages2(handlerC791130Utw, 1002);
                }
                c1821670xOc2.j = null;
                c1821670xOc2.d = null;
            }
        }

        public final void LIZ() {
            FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("backToFeedShareDisplayView memberList = ");
            sb.append(XrFeedShareSceneDispatcher.this.d.size());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb), 1);
            XrFeedShareSceneDispatcher.this.g = false;
            InterfaceC1821500xOL interfaceC1821500xOLLIZJ = LIZJ();
            C1821670xOc c1821670xOc = this.LIZJ;
            if (c1821670xOc != null) {
                feedShareMemberInfoDisplayView = c1821670xOc.d;
            } else {
                feedShareMemberInfoDisplayView = null;
            }
            if (interfaceC1821500xOLLIZJ instanceof FeedShareDisplayDelegate) {
                if (XrFeedShareSceneDispatcher.this.b.getChildCount() == 0) {
                    CopyOnWriteArrayList<MemberInfoDisplayView> copyOnWriteArrayList = XrFeedShareSceneDispatcher.this.h;
                    ArrayList arrayList = new ArrayList();
                    Iterator<MemberInfoDisplayView> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        MemberInfoDisplayView next = it.next();
                        if (next.getVisibility() == 8) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        View view = (View) it2.next();
                        Intrinsics.checkNotNull(view);
                        C1822360xPj.LIZ(view);
                        Intrinsics.checkNotNullParameter(view, "<this>");
                        UIUtils.setViewVisibility(view, 4);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        FeedShareDisplayDelegate feedShareDisplayDelegate = (FeedShareDisplayDelegate) interfaceC1821500xOLLIZJ;
                        layoutParams2.width = feedShareDisplayDelegate.LJIJ(null);
                        layoutParams2.height = feedShareDisplayDelegate.LJIJ(null);
                        layoutParams2.setMargins(1, 0, 1, 0);
                        XrFeedShareSceneDispatcher.this.b.addView(view, i, layoutParams2);
                        i++;
                    }
                    interfaceC1821500xOLLIZJ.LJIIIZ(XrFeedShareSceneDispatcher.this.d, new IFusionMemberDisplayDelegate$initDisplayLayout$1());
                }
                C1821670xOc c1821670xOc2 = this.LIZJ;
                if (c1821670xOc2 != null) {
                    c1821670xOc2.LJFF(null);
                }
                FeedShareDisplayDelegate feedShareDisplayDelegate2 = (FeedShareDisplayDelegate) interfaceC1821500xOLLIZJ;
                feedShareDisplayDelegate2.LJFF(XrFeedShareSceneDispatcher.this.p);
                XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = XrFeedShareSceneDispatcher.this;
                C1822360xPj.LJI(xrFeedShareSceneDispatcher.b);
                xrFeedShareSceneDispatcher.b.setAlpha(1.0f);
                xrFeedShareSceneDispatcher.b.setClickable(true);
                XrInteractDelegateHolder xrInteractDelegateHolder = xrFeedShareSceneDispatcher.l;
                Boolean bool = Boolean.FALSE;
                FeedShareDisplayDelegate feedShareDisplayDelegate3 = xrInteractDelegateHolder.LIZ;
                if (feedShareDisplayDelegate3 != null) {
                    feedShareDisplayDelegate3.LJIILLIIL(bool, 0.0f);
                }
                FeedShareDisplayDelegate feedShareDisplayDelegate4 = xrInteractDelegateHolder.LIZIZ;
                if (feedShareDisplayDelegate4 != null) {
                    feedShareDisplayDelegate4.LJIILLIIL(bool, 0.0f);
                }
                FeedShareDisplayDelegate.LJIJJLI(feedShareDisplayDelegate2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                if (duration != null) {
                    duration.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                }
                duration.addUpdateListener(new AUListenerS172S0300000_36(XrFeedShareSceneDispatcher.this, feedShareMemberInfoDisplayView, this, 0));
                duration.start();
            }
        }

        public XrInteractDelegateHolder() {
        }
    }

    public final void LJII() {
        final FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        final FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2;
        if (this.d.size() < LJIIL()) {
            if (LJIILJJIL()) {
                View childAt = this.b.getChildAt(0);
                if ((childAt instanceof FeedShareMemberInfoDisplayView) && (feedShareMemberInfoDisplayView2 = (FeedShareMemberInfoDisplayView) childAt) != null) {
                    TimonTransmit.android_view_View_post(feedShareMemberInfoDisplayView2, new Runnable() { // from class: X.0xOf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a.d.size() >= this.a.LJIIL()) {
                                return;
                            }
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(feedShareMemberInfoDisplayView2.getWidth() - C1814130xCS.LIZ(8).intValue(), feedShareMemberInfoDisplayView2.getHeight() - C1814130xCS.LIZ(8).intValue());
                            layoutParams.setMargins(C1814130xCS.LIZ(4).intValue(), 0, 0, 0);
                            layoutParams.gravity = 16;
                            this.a.LJIIJ().LJIIJJI(this.a.LJIILJJIL());
                            this.a.LJIIJ().LJIIIIZZ(layoutParams);
                        }
                    });
                    return;
                }
                return;
            }
            View childAt2 = this.b.getChildAt(0);
            if (!(childAt2 instanceof FeedShareMemberInfoDisplayView) || (feedShareMemberInfoDisplayView = (FeedShareMemberInfoDisplayView) childAt2) == null) {
                return;
            }
            TimonTransmit.android_view_View_post(feedShareMemberInfoDisplayView, new Runnable() { // from class: X.0xP0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.d.size() >= this.a.LJIIL()) {
                        return;
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(feedShareMemberInfoDisplayView.getWidth(), feedShareMemberInfoDisplayView.getHeight());
                    layoutParams.gravity = 16;
                    this.a.LJIIJ().LJIIJJI(this.a.LJIILJJIL());
                    this.a.LJIIJ().LJIIIIZZ(layoutParams);
                }
            });
            return;
        }
        FeedShareTopInviteWidget feedShareTopInviteWidgetLJIIJ = LJIIJ();
        View viewLJIIIZ = feedShareTopInviteWidgetLJIIJ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(viewLJIIIZ, "<get-feedShareInviteTopView>(...)");
        C1822360xPj.LIZ(viewLJIIIZ);
        feedShareTopInviteWidgetLJIIJ.LIZLLL = false;
    }

    @Override // X.InterfaceC1821270xNy
    public final void onAttach() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttach, isUseAbsorbWindow=");
        sb.append(this.g);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb), 1);
        this.o = true;
        C1822360xPj.LJI(this.b);
        this.b.setAlpha(1.0f);
        this.b.setClickable(true);
        XrInteractDelegateHolder xrInteractDelegateHolder = this.l;
        Boolean bool = Boolean.FALSE;
        FeedShareDisplayDelegate feedShareDisplayDelegate = xrInteractDelegateHolder.LIZ;
        if (feedShareDisplayDelegate != null) {
            feedShareDisplayDelegate.LJIILLIIL(bool, 0.0f);
        }
        FeedShareDisplayDelegate feedShareDisplayDelegate2 = xrInteractDelegateHolder.LIZIZ;
        if (feedShareDisplayDelegate2 != null) {
            feedShareDisplayDelegate2.LJIILLIIL(bool, 0.0f);
        }
        LJIILIIL(new ALambdaS867S0100000_36(this, 163), LJIILJJIL());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.lqf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().cancel();
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void onDetach() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] XrFeedShareSceneDispatcher", "onDetach", 1);
        C0OA2 c0oa2 = LJIIJ().LJ;
        if (c0oa2 != null && c0oa2.isShowing()) {
            c0oa2.LIZLLL();
        }
        FeedShareTopInviteWidget feedShareTopInviteWidgetLJIIJ = LJIIJ();
        View viewLJIIIZ = feedShareTopInviteWidgetLJIIJ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(viewLJIIIZ, "<get-feedShareInviteTopView>(...)");
        C1822360xPj.LIZ(viewLJIIIZ);
        feedShareTopInviteWidgetLJIIJ.LIZLLL = false;
        Iterator<MemberInfoDisplayView> it = this.h.iterator();
        while (it.hasNext()) {
            MemberInfoDisplayView next = it.next();
            Intrinsics.checkNotNull(next);
            C1822360xPj.LIZ(next);
        }
        this.l.LIZIZ();
        this.o = false;
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIZ(IXrPreviewUIEventCallback iXrPreviewUIEventCallback) {
        this.j = iXrPreviewUIEventCallback;
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJFF(List<C1821510xOM> memberList) {
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.o = true;
        LJIILIIL(new ALambdaS561S0200000_36(this, (XrFeedShareSceneDispatcher) memberList, (List<C1821510xOM>) 62), LJIILJJIL());
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJIIIIZZ(C1811190x7i changes) {
        Intrinsics.checkNotNullParameter(changes, "changes");
        XrInteractDelegateHolder xrInteractDelegateHolder = this.l;
        Boolean bool = changes.LIZ;
        float f = changes.LIZIZ;
        FeedShareDisplayDelegate feedShareDisplayDelegate = xrInteractDelegateHolder.LIZ;
        if (feedShareDisplayDelegate != null) {
            feedShareDisplayDelegate.LJIILLIIL(bool, f);
        }
        FeedShareDisplayDelegate feedShareDisplayDelegate2 = xrInteractDelegateHolder.LIZIZ;
        if (feedShareDisplayDelegate2 != null) {
            feedShareDisplayDelegate2.LJIILLIIL(bool, f);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZJ(int i, long j) {
        InterfaceC1821500xOL interfaceC1821500xOL = this.f7396m;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LIZJ(i, j);
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZ(long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC1821500xOL interfaceC1821500xOL = this.f7396m;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LIZ(j, status);
        }
        final FeedShareTopInviteWidget feedShareTopInviteWidgetLJIIJ = LJIIJ();
        RoundKornerFrameLayout roundKornerFrameLayoutLJIIJ = feedShareTopInviteWidgetLJIIJ.LJIIJ();
        if (roundKornerFrameLayoutLJIIJ != null) {
            TimonTransmit.android_view_View_post(roundKornerFrameLayoutLJIIJ, new Runnable() { // from class: X.0x9j
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:24:0x00e3  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 397
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1812440x9j.run():void");
                }
            });
        }
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZLLL(long j, XrFusionTexturePresenter$removeMemberTask$1 animateDoneCallback) {
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        InterfaceC1821500xOL interfaceC1821500xOL = this.f7396m;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LJIIL(j, AFLambdaS394S0000000_36.get$arr$(25), animateDoneCallback);
        }
        LJII();
    }

    public final void LJIILIIL(final Function0 function0, boolean z) {
        final ViewGroup viewGroup;
        MemberInfoDisplayView next;
        Long lValueOf;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateViewByMemberList, memberList.size = ");
        sb.append(this.d.size());
        sb.append(", memberViewList.size = ");
        sb.append(this.h.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb), 1);
        List<C1821510xOM> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C1821510xOM) it.next()).LIZ));
        }
        CopyOnWriteArrayList<MemberInfoDisplayView> copyOnWriteArrayList = this.h;
        ArrayList arrayList2 = new ArrayList();
        Iterator<MemberInfoDisplayView> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            MemberInfoDisplayView next2 = it2.next();
            MemberInfoDisplayView memberInfoDisplayView = next2;
            C1821510xOM currentModel = memberInfoDisplayView.getCurrentModel();
            if (currentModel != null) {
                lValueOf = Long.valueOf(currentModel.LIZ);
            } else {
                lValueOf = null;
            }
            if (!CollectionsKt___CollectionsKt.contains(arrayList, lValueOf) || !(memberInfoDisplayView instanceof FeedShareMemberInfoDisplayView) || z != ((FeedShareMemberInfoDisplayView) memberInfoDisplayView).getDisplayViewParams().LIZ) {
                arrayList2.add(next2);
            }
        }
        copyOnWriteArrayList.removeAll(arrayList2);
        for (C1821510xOM c1821510xOM : this.d) {
            long j = c1821510xOM.LIZ;
            Iterator<MemberInfoDisplayView> it3 = this.h.iterator();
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
            MemberInfoDisplayView memberInfoDisplayView2 = next;
            if (memberInfoDisplayView2 == null) {
                FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = new FeedShareMemberInfoDisplayView(this.a, this.d, this.e, new ALambdaS867S0100000_36(this, 165), new ALambdaS867S0100000_36(this, 166), new C961510b1G(z), new ALambdaS920S0100000_36(this, 38));
                feedShareMemberInfoDisplayView.LJI(c1821510xOM);
                this.h.add(feedShareMemberInfoDisplayView);
            } else {
                memberInfoDisplayView2.LJI(c1821510xOM);
                memberInfoDisplayView2.LJFF();
            }
        }
        if (this.g) {
            viewGroup = this.c;
        } else {
            viewGroup = this.b;
        }
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(1.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0xOd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.o) {
                    Iterator<MemberInfoDisplayView> it4 = this.a.h.iterator();
                    int i = 0;
                    while (it4.hasNext()) {
                        int i2 = i + 1;
                        MemberInfoDisplayView next3 = it4.next();
                        if (!Intrinsics.areEqual(next3.getParent(), viewGroup)) {
                            Intrinsics.checkNotNull(next3);
                            C1822360xPj.LIZ(next3);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                            next3.setVisibility(8);
                            C1822360xPj.LIZLLL(viewGroup, next3, i, layoutParams);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateViewByMemberList, addView, index = ");
                            sb2.append(i);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb2), 1);
                        }
                        i = i2;
                    }
                    function0.invoke();
                }
            }
        });
    }

    @Override // X.InterfaceC1821270xNy
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        if (num != null && num.intValue() > 0) {
            this.d.add(num.intValue(), callerModel);
        } else {
            this.d.add(callerModel);
        }
        int size = this.d.size() - this.h.size();
        if (size > 0) {
            int i = 0;
            do {
                FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = new FeedShareMemberInfoDisplayView(this.a, this.d, this.e, new ALambdaS867S0100000_36(this, BalanceExecutionNormalLow.ID), new ALambdaS867S0100000_36(this, 161), new C961510b1G(LJIILJJIL()), new ALambdaS920S0100000_36(this, 37));
                if (this.g) {
                    viewGroup = this.c;
                } else {
                    viewGroup = this.b;
                }
                this.h.add(feedShareMemberInfoDisplayView);
                viewGroup.addView(feedShareMemberInfoDisplayView, this.h.indexOf(feedShareMemberInfoDisplayView), new FrameLayout.LayoutParams(-1, -1));
                i++;
            } while (i < size);
        }
        InterfaceC1821500xOL interfaceC1821500xOL = this.f7396m;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LIZIZ(num, callerModel, animateDoneCallback);
        }
        LJII();
    }

    @Override // X.InterfaceC1821270xNy
    public final void LJ(long j, CallerState status, C1828450xZY c1828450xZY, ModelUpdateReason updateReason, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        InterfaceC1821500xOL interfaceC1821500xOL = this.f7396m;
        if (interfaceC1821500xOL != null) {
            interfaceC1821500xOL.LJ(j, status, c1828450xZY, false, true, function0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0xOb] */
    public XrFeedShareSceneDispatcher(Context context, VideoWindowLayout feedShareContainerView, FrameLayout absorbContainerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo, View rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedShareContainerView, "feedShareContainerView");
        Intrinsics.checkNotNullParameter(absorbContainerView, "absorbContainerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = context;
        this.b = feedShareContainerView;
        this.c = absorbContainerView;
        this.d = memberList;
        this.e = xrRoomInfo;
        this.f = rootView;
        ViewCompat.setAccessibilityDelegate(feedShareContainerView, new AccessibilityDelegateCompat() { // from class: X.0xPC
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                if (event.getEventType() == 1) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = this.a;
                    if (jElapsedRealtime - xrFeedShareSceneDispatcher.i > 1000) {
                        IXrPreviewUIEventCallback iXrPreviewUIEventCallback = xrFeedShareSceneDispatcher.j;
                        if (iXrPreviewUIEventCallback != null) {
                            iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.INVITE.getValue(), null);
                        }
                        this.a.i = SystemClock.elapsedRealtime();
                    }
                }
            }
        });
        this.h = new CopyOnWriteArrayList<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 164));
        XrInteractDelegateHolder xrInteractDelegateHolder = new XrInteractDelegateHolder();
        this.l = xrInteractDelegateHolder;
        this.f7396m = xrInteractDelegateHolder.LIZJ();
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<FeedShareTopInviteWidget>() { // from class: com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher$feedShareTopInviteWidget$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedShareTopInviteWidget invoke() {
                XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = this.this$0;
                return new FeedShareTopInviteWidget(xrFeedShareSceneDispatcher.a, xrFeedShareSceneDispatcher.b, xrFeedShareSceneDispatcher.LJIILJJIL(), new ALambdaS867S0100000_36(this.this$0, 162));
            }
        });
        this.p = new InterfaceC1822120xPL() { // from class: X.0xOb
            @Override // X.InterfaceC1822120xPL
            public final void LJIILIIL(View host) {
                Intrinsics.checkNotNullParameter(host, "host");
            }

            @Override // X.InterfaceC1822120xPL
            public final void LJIILJJIL(View host) {
                Intrinsics.checkNotNullParameter(host, "host");
            }

            @Override // X.InterfaceC1822120xPL
            public final void isAnimating() {
            }

            @Override // X.InterfaceC1822120xPL
            public final void LIZ(boolean z) {
                XrGameSceneManager xrGameSceneManagerLJIJJLI;
                if (this.LIZ.LJIIJ().LJIIIZ().getParent() != null) {
                    new View.AccessibilityDelegate().sendAccessibilityEvent(this.LIZ.b, 1);
                }
                if (z && this.LIZ.LJIIJ().LJIIIZ().getParent() != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = this.LIZ;
                    if (jElapsedRealtime - xrFeedShareSceneDispatcher.i > 1000) {
                        IXrPreviewUIEventCallback iXrPreviewUIEventCallback = xrFeedShareSceneDispatcher.j;
                        if (iXrPreviewUIEventCallback != null) {
                            iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.INVITE.getValue(), null);
                        }
                        this.LIZ.i = SystemClock.elapsedRealtime();
                        return;
                    }
                    return;
                }
                XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                xrFeedShareSceneManager.getClass();
                if (XrFeedShareSceneManager.LJIILLIIL() && ((!XrFeedShareSceneManager.LJJIIJ() || (XrFeedShareSceneManager.LJJIIJ() && !this.LIZ.LJIIJJI())) && !C1822330xPg.LIZ(XQContextImpl.LJIIIIZZ().getCurrentActivity()))) {
                    xrFeedShareSceneManager.LJIJ(false, false, true, null);
                }
                XrRoomInfo xrRoomInfo2 = this.LIZ.e;
                if (xrRoomInfo2 == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo2.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJIIJ()) {
                    return;
                }
                if (this.LIZ.LJIIJJI() && C1820480xMh.LIZ(this.LIZ.e)) {
                    return;
                }
                this.LIZ.e.LJIJJLI().LJIIIIZZ(true, false);
            }

            /* JADX WARN: Type inference failed for: r0v27, types: [T, X.0xOL] */
            @Override // X.InterfaceC1822120xPL
            public final void LIZIZ(View host, VideoWindowPreviewConfig$VideoWindowPreviewRegion regionHorizontal, VideoWindowPreviewConfig$VideoWindowPreviewRegion regionVertical, float f, VideoWindowPreviewConfig$GestureType gestureType) {
                int size;
                int height;
                boolean z;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(regionHorizontal, "regionHorizontal");
                Intrinsics.checkNotNullParameter(regionVertical, "regionVertical");
                Intrinsics.checkNotNullParameter(gestureType, "gestureType");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReachRegion transX = ");
                sb.append(f);
                sb.append(", width/2 = ");
                sb.append(this.LIZ.b.getWidth() / 2);
                sb.append(", regionHorizontal = ");
                sb.append(regionHorizontal);
                sb.append(", gestureType = ");
                sb.append(gestureType);
                C1821510xOM currentModel = null;
                boolean z2 = true;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb), 1);
                if (regionHorizontal == VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_LEFT || regionHorizontal == VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_RIGHT) {
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = this.LIZ;
                    if (f >= (-xrFeedShareSceneDispatcher.b.getWidth()) / 2) {
                        Intrinsics.checkNotNull(xrFeedShareSceneDispatcher.b.getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
                        if (f <= ((View) r1).getWidth() - (xrFeedShareSceneDispatcher.b.getWidth() / 2)) {
                            return;
                        }
                    }
                    XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher2 = this.LIZ;
                    if (!xrFeedShareSceneDispatcher2.g && gestureType == VideoWindowPreviewConfig$GestureType.MOVE) {
                        final XrFeedShareSceneDispatcher.XrInteractDelegateHolder xrInteractDelegateHolder2 = xrFeedShareSceneDispatcher2.l;
                        xrInteractDelegateHolder2.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("exchangeToAbsorbWindow memberList: ");
                        sb2.append(XrFeedShareSceneDispatcher.this.d.size());
                        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb2), 1);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher3 = XrFeedShareSceneDispatcher.this;
                        objectRef.element = xrFeedShareSceneDispatcher3.f7396m;
                        xrFeedShareSceneDispatcher3.g = true;
                        xrInteractDelegateHolder2.LIZJ();
                        if (Intrinsics.areEqual(objectRef.element, XrFeedShareSceneDispatcher.this.f7396m) && !(objectRef.element instanceof FeedShareDisplayDelegate)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("exchangeToAbsorbWindow equel: ");
                            sb3.append(Intrinsics.areEqual(objectRef.element, XrFeedShareSceneDispatcher.this.f7396m));
                            sb3.append("，isFeedShareDisplayDelegate = ");
                            sb3.append(objectRef.element instanceof FeedShareDisplayDelegate);
                            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareSceneDispatcher", StringBuilderCache.release(sb3), 1);
                            return;
                        }
                        if (regionHorizontal == VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_RIGHT) {
                            size = 0;
                        } else {
                            size = XrFeedShareSceneDispatcher.this.d.size() - 1;
                        }
                        View childAt = XrFeedShareSceneDispatcher.this.b.getChildAt(size);
                        if (childAt != null) {
                            height = childAt.getHeight();
                        } else {
                            height = 0;
                        }
                        int[] iArr = new int[2];
                        if (childAt != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(childAt, iArr);
                        }
                        int i = iArr[0];
                        int i2 = iArr[1];
                        Integer numValueOf = Integer.valueOf(height);
                        Intrinsics.checkNotNullParameter(numValueOf, "<this>");
                        int iIntValue = i2 + (Integer.valueOf(UIUtils.px2dip(XQContext.INSTANCE.getContextSecurity(), numValueOf.floatValue())).intValue() / 2);
                        int size2 = XrFeedShareSceneDispatcher.this.d.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            C1821510xOM c1821510xOM = XrFeedShareSceneDispatcher.this.d.get(i3);
                            C1821670xOc c1821670xOc = xrInteractDelegateHolder2.LIZJ;
                            if (c1821670xOc != null && c1821670xOc.LIZLLL(c1821510xOM) == z2) {
                                MemberInfoDisplayView memberInfoDisplayView = (MemberInfoDisplayView) XrFeedShareSceneDispatcher.this.b.getChildAt(i3);
                                final XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher4 = XrFeedShareSceneDispatcher.this;
                                if (memberInfoDisplayView != null) {
                                    currentModel = memberInfoDisplayView.getCurrentModel();
                                }
                                xrFeedShareSceneDispatcher4.getClass();
                                final FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView = new FeedShareMemberInfoDisplayView(xrFeedShareSceneDispatcher4.a, xrFeedShareSceneDispatcher4.d, xrFeedShareSceneDispatcher4.e, new Function0<Boolean>() { // from class: com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher$buildMemberInfoDisplayView$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Boolean invoke() {
                                        return Boolean.valueOf(xrFeedShareSceneDispatcher4.g);
                                    }
                                }, new Function0<ViewGroup>() { // from class: com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher$buildMemberInfoDisplayView$2
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ ViewGroup invoke() {
                                        XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher5 = xrFeedShareSceneDispatcher4;
                                        if (xrFeedShareSceneDispatcher5.g) {
                                            return xrFeedShareSceneDispatcher5.c;
                                        }
                                        return xrFeedShareSceneDispatcher5.b;
                                    }
                                }, new C961510b1G(xrFeedShareSceneDispatcher4.LJIILJJIL()), new ALambdaS920S0100000_36(xrFeedShareSceneDispatcher4, 36));
                                if (currentModel != null) {
                                    feedShareMemberInfoDisplayView.LJI(currentModel);
                                }
                                xrFeedShareSceneDispatcher4.h.add(feedShareMemberInfoDisplayView);
                                Intrinsics.checkNotNull(feedShareMemberInfoDisplayView, "null cannot be cast to non-null type com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView");
                                if (c1821510xOM.LJFF == CameraState.CLOSE) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                feedShareMemberInfoDisplayView.LJIIZILJ(c1821510xOM, z);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                layoutParams.width = C1814110xCQ.LIZJ(64);
                                layoutParams.height = C1814110xCQ.LIZJ(64);
                                layoutParams.setMargins(1, 0, 1, 0);
                                XrFeedShareSceneDispatcher.this.c.addView(feedShareMemberInfoDisplayView, layoutParams);
                                feedShareMemberInfoDisplayView.setX(i);
                                feedShareMemberInfoDisplayView.setY(iIntValue);
                                feedShareMemberInfoDisplayView.setCornerRadius(C1814110xCQ.LIZIZ(6));
                                C1821670xOc c1821670xOc2 = xrInteractDelegateHolder2.LIZJ;
                                if (c1821670xOc2 != null) {
                                    ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(xrInteractDelegateHolder2, (XrFeedShareSceneDispatcher.XrInteractDelegateHolder) objectRef, (Ref.ObjectRef<InterfaceC1821500xOL>) 61);
                                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("bindAbsorbWindowView lastRegion = ");
                                    sb4.append(regionHorizontal);
                                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb4), 1);
                                    c1821670xOc2.d = feedShareMemberInfoDisplayView;
                                    c1821670xOc2.e = regionHorizontal;
                                    c1821670xOc2.h = aLambdaS561S0200000_36;
                                    c1821670xOc2.f = true;
                                    feedShareMemberInfoDisplayView.LJIILLIIL(true, null);
                                }
                                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                                if (duration != null) {
                                    duration.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                                }
                                final XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher5 = XrFeedShareSceneDispatcher.this;
                                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher$XrInteractDelegateHolder$exchangeToAbsorbWindow$2
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        float animatedFraction = animation.getAnimatedFraction();
                                        xrFeedShareSceneDispatcher5.b.setAlpha(1 - animatedFraction);
                                        feedShareMemberInfoDisplayView.setAlpha(animatedFraction);
                                        if (animatedFraction == 1.0f) {
                                            InterfaceC1821500xOL interfaceC1821500xOL = objectRef.element;
                                            Intrinsics.checkNotNull(interfaceC1821500xOL, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate");
                                            FeedShareDetectListener feedShareDetectListenerLJIJI = ((FeedShareDisplayDelegate) interfaceC1821500xOL).LJIJI();
                                            Intrinsics.checkNotNull(feedShareDetectListenerLJIJI, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.FeedShareDetectListener");
                                            FeedShareMemberInfoDisplayView remoteView = feedShareMemberInfoDisplayView;
                                            ALambdaS351S0300000_36 aLambdaS351S0300000_36 = new ALambdaS351S0300000_36((Ref.ObjectRef) objectRef, (Ref.ObjectRef<InterfaceC1821500xOL>) xrFeedShareSceneDispatcher5, (XrFeedShareSceneDispatcher) xrInteractDelegateHolder2, (XrFeedShareSceneDispatcher.XrInteractDelegateHolder) 0);
                                            feedShareDetectListenerLJIJI.getClass();
                                            Intrinsics.checkNotNullParameter(remoteView, "remoteView");
                                            if (!feedShareDetectListenerLJIJI.LJIILIIL) {
                                                aLambdaS351S0300000_36.invoke(feedShareDetectListenerLJIJI.LJIIJ, feedShareDetectListenerLJIJI.LJIIJJI);
                                                return;
                                            }
                                            feedShareDetectListenerLJIJI.LIZ = remoteView;
                                            feedShareDetectListenerLJIJI.LJFF = 0;
                                            feedShareDetectListenerLJIJI.LJ = 0;
                                            feedShareDetectListenerLJIJI.LJIILJJIL = aLambdaS351S0300000_36;
                                        }
                                    }
                                });
                                duration.start();
                                return;
                            }
                            i3++;
                            z2 = true;
                        }
                    }
                }
            }
        };
    }
}
