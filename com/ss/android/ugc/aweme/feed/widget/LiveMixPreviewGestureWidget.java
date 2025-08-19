package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC21647719h2;
import X.C04K2;
import X.C1BN0;
import X.C1BRK;
import X.C1EWD;
import X.C318750CUs;
import X.C405000Fnb;
import X.C405740Fon;
import X.C565630M0g;
import X.C788130Up6;
import X.C919310ZvC;
import X.C920120ZwV;
import X.C926970a7Y;
import X.C926990a7a;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.InterfaceC282640Avj;
import X.InterfaceC927000a7b;
import X.InterfaceC927010a7c;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.widget.LiveMixPreviewGestureWidget;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveMixPreviewGestureWidget extends LivePreviewGestureWidget {

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC282640Avj f10143J;
    public InterfaceC927010a7c K;
    public InterfaceC927000a7b L;
    public FrameLayout M;
    public boolean N;
    public boolean P;

    /* renamed from: O, reason: collision with root package name */
    public int f10144O = 1;
    public final C926990a7a Q = new InterfaceC1234520i7b() { // from class: X.0a7a
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            LiveMixPreviewGestureWidget liveMixPreviewGestureWidget = this.a;
            if (liveMixPreviewGestureWidget.N) {
                liveMixPreviewGestureWidget.Ti();
            }
        }
    };
    public final C919310ZvC R = new C04K2() { // from class: X.0ZvC
        @Override // X.C04K2
        public final /* synthetic */ void LIZIZ(int i, String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LIZJ(int i, String str) {
        }

        @Override // X.C04K2
        public final void LIZLLL(boolean z) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJ(int i, String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJI() {
        }

        @Override // X.C04K2
        public final void LJII() {
        }

        @Override // X.C04K2
        public final void LJIIIIZZ() {
        }

        @Override // X.C04K2
        public final void LJIIIZ(View view, View view2) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIJ(String str, String str2) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIJJI() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILIIL() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILJJIL(long j, EndReason endReason) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILL(long j) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIZILJ(String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIJJ(long j, EndReason endReason) {
        }

        @Override // X.C04K2
        public final void onConfigurationChanged(Configuration configuration) {
        }

        @Override // X.C04K2
        public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
            C282610Avg.LIZ(this, liveRoomHostEvent);
        }

        @Override // X.C04K2
        public final void LJFF() {
            String mergeTag = this.LIZ.getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomEventListener onSmoothLeaveRoom");
            sb.append(this.LIZ.hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        }

        @Override // X.C04K2
        public final void LIZ(long j) {
            LiveMixPreviewGestureWidget liveMixPreviewGestureWidget = this.LIZ;
            Room room = liveMixPreviewGestureWidget.p;
            if (room != null && room.getId() == j) {
                EventBusWrapper.post(new DeleteAwemeEvent(liveMixPreviewGestureWidget.q, liveMixPreviewGestureWidget.Eh().j, "DetailFeedLiveViewHolder"));
            }
        }

        @Override // X.C04K2
        public final void LJIILLIIL(Boolean bool) {
            C920120ZwV c920120ZwV;
            VideoViewHolderProducerParams videoViewHolderProducerParams;
            InterfaceC1659530tB6 interfaceC1659530tB6;
            FeedViewPagerContext feedViewPagerContext;
            VHPreviewContext vHPreviewContextEh = this.LIZ.Eh();
            if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null && (videoViewHolderProducerParams = c920120ZwV.u2) != null && (interfaceC1659530tB6 = videoViewHolderProducerParams.LIZLLL) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
                feedViewPagerContext.LJIILLIIL(Intrinsics.areEqual(bool, Boolean.FALSE));
            }
            LiveMixPreviewGestureWidget liveMixPreviewGestureWidget = this.LIZ;
            if (bool != null) {
                bool.booleanValue();
            }
            liveMixPreviewGestureWidget.getClass();
        }

        @Override // X.C04K2
        public final void LJIJ(Room room) {
            String mergeTag = this.LIZ.getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomEventListener onExitRoom");
            sb.append(this.LIZ.hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        }

        @Override // X.C04K2
        public final void LJIJI(Room room) {
            String mergeTag = this.LIZ.getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("roomEventListener onEnterRoom");
            sb.append(this.LIZ.hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        }

        @Override // X.C04K2
        public final void LJIIL(boolean z, View view, View view2, View view3) {
            Activity activity;
            Window window;
            Context context = this.LIZ.context;
            if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
                return;
            }
            if (z) {
                C928110a9O c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII();
                if (c928110a9OLLLLII != null && c928110a9OLLLLII.LIZ(activity)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        if (!Ri()) {
            return "LiveTouchWidgetGroup";
        }
        return "LiveMixPreviewGestureWidget";
    }

    public final boolean Ri() {
        C920120ZwV c920120ZwV;
        boolean z = C926970a7Y.LIZ;
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh instanceof C920120ZwV) {
            c920120ZwV = (C920120ZwV) vHPreviewContextEh;
        } else {
            c920120ZwV = null;
        }
        return C926970a7Y.LIZ(c920120ZwV);
    }

    public final void Vi() {
        if (this.N) {
            this.N = false;
            Eh().N = false;
            Eh().l = false;
        }
    }

    public final void Ti() {
        if (this.N && this.f10143J != null) {
            String mergeTag = getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceStopRoom ");
            sb.append(hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
            this.N = false;
            Eh().N = false;
            Eh().l = false;
            InterfaceC927000a7b interfaceC927000a7b = this.L;
            if (interfaceC927000a7b != null) {
                interfaceC927000a7b.LIZJ();
            }
            Qi();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        if (!Ri()) {
            return;
        }
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelect");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        this.P = true;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        if (!Ri()) {
            return;
        }
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
    }

    public final void Ui() {
        FragmentActivity fragmentActivity;
        Fragment fragmentSelf;
        InterfaceC282640Avj interfaceC282640Avj = this.f10143J;
        if (interfaceC282640Avj != null) {
            Context context = this.context;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                InterfaceC282640Avj realAction = interfaceC282640Avj.getRealAction();
                if (realAction != null) {
                    fragmentSelf = realAction.self();
                } else {
                    fragmentSelf = null;
                }
                Intrinsics.checkNotNull(fragmentSelf);
                fragmentTransactionBeginTransaction.remove(fragmentSelf);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCallRemoveRoomEvent remove live room fragment");
                sb.append(hashCode());
                C1EWD.LIZJ(4, "LiveMixPreviewGestureWidget", StringBuilderCache.release(sb));
            }
        }
        this.f10143J = null;
        InterfaceC927000a7b interfaceC927000a7b = this.L;
        if (interfaceC927000a7b != null) {
            interfaceC927000a7b.LIZ();
        }
        this.L = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        FrameLayout frameLayout;
        C920120ZwV c920120ZwV;
        super.Wh();
        if (!Ri()) {
            return;
        }
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoad");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.containerView;
        InterfaceC927010a7c interfaceC927010a7c = null;
        if (viewGroup != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pac)) != null) {
            frameLayout.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.feed.widget.LiveMixPreviewGestureWidget.onLoad()");
        } else {
            frameLayout = null;
        }
        this.M = frameLayout;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            interfaceC927010a7c = c920120ZwV.g2;
        }
        this.K = interfaceC927010a7c;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        IRoom liveRoom;
        super.hi();
        if (!Ri()) {
            return;
        }
        this.P = false;
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelect");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        if (this.N) {
            Vi();
            String mergeTag2 = getMergeTag();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopRoom");
            sb2.append(hashCode());
            C1EWD.LIZJ(4, mergeTag2, StringBuilderCache.release(sb2));
            Aweme aweme = this.q;
            if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && liveRoom.isLiveTypeAudio()) {
                InterfaceC927000a7b interfaceC927000a7b = this.L;
                if (interfaceC927000a7b != null) {
                    interfaceC927000a7b.LIZJ();
                }
            } else {
                InterfaceC927000a7b interfaceC927000a7b2 = this.L;
                if (interfaceC927000a7b2 != null) {
                    interfaceC927000a7b2.LIZIZ();
                }
            }
            Qi();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        FragmentActivity activity;
        super.onResume();
        if (!Ri()) {
            return;
        }
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        if (this.N) {
            Fragment fragment = Eh().z;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(activity).Ol1("LiveMixPreviewGestureWidget#onResume", false);
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.enableViewPagerPaging(false);
            }
            Si(true);
        }
    }

    public final void Qi() {
        C920120ZwV c920120ZwV;
        FragmentActivity activity;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        VideoViewHolderProducerParams videoViewHolderProducerParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doAfterStopRoom");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        Object parent2 = null;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.bH0(this.Q);
        }
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh instanceof C920120ZwV) {
            c920120ZwV = (C920120ZwV) vHPreviewContextEh;
        } else {
            c920120ZwV = null;
        }
        if (c920120ZwV != null && (videoViewHolderProducerParams = c920120ZwV.u2) != null && (interfaceC1659530tB6 = videoViewHolderProducerParams.LIZLLL) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
            feedViewPagerContext.LJIILLIIL(false);
        }
        LiveOuterService.LLLLLLIL().LJJJLIIL(null);
        Fragment fragment = Eh().z;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && (parent = viewGroup.getParent()) != null) {
                parent2 = parent.getParent();
            }
            if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            C788130Up6.LIZ.getClass();
            C1BRK c1brk = (C1BRK) C788130Up6.LJFF(C1BRK.class, activity);
            if (c1brk != null) {
                c1brk.YC0("live_preview", "live");
            }
            String mergeTag2 = getMergeTag();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resume bottom_space ");
            sb2.append(hashCode());
            C1EWD.LIZJ(4, mergeTag2, StringBuilderCache.release(sb2));
        }
        Wi(false);
        Ni();
        FrameLayout frameLayout = this.M;
        if (frameLayout != null) {
            frameLayout.setAlpha(0.0f);
        }
        FrameLayout frameLayout2 = this.M;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        Si(false);
        ThreadExtensionKt.postOnUIThread(100L, new ALambdaS853S0100000_22(this, 685));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        if (!Ri()) {
            return;
        }
        this.P = false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        super.Vh(i);
        if (!Ri()) {
            return;
        }
        this.P = true;
    }

    public final void Si(boolean z) {
        FragmentActivity fragmentActivity;
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        Context context = this.context;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        String str = Eh().j;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "LiveMixPreviewGestureWidget");
        cleanModeCommand.LJFF = false;
        cleanModeService.toggleCleanMode(fragmentActivity, str, cleanModeCommand);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        if (!Ri()) {
            return;
        }
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHolderPause");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        if (!Ri()) {
            return;
        }
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHolderResume");
        sb.append(hashCode());
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onForceStopMixRoom(C405740Fon c405740Fon) {
        if (Ri() && c405740Fon != null && c405740Fon.LIZ) {
            String mergeTag = getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onForceStopMixRoom");
            sb.append(hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
            Ti();
        }
    }

    @Subscribe
    public final void onNewLiveRoomCreate(C405000Fnb c405000Fnb) {
        InterfaceC282640Avj interfaceC282640Avj;
        if (Ri() && c405000Fnb != null && c405000Fnb.LIZ && (interfaceC282640Avj = this.f10143J) != null && interfaceC282640Avj.hashCode() != c405000Fnb.LIZIZ) {
            String mergeTag = getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNewLiveRoomCreate");
            sb.append(hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
            Ti();
        }
    }

    @Subscribe
    public final void onCallRemoveRoomEvent(C318750CUs c318750CUs) {
        String str;
        String str2;
        if (!Ri()) {
            return;
        }
        if (c318750CUs != null && (str2 = c318750CUs.LIZ) != null && str2.equals("empty") && this.N) {
            String mergeTag = getMergeTag();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCallRemoveRoomEvent disableOtherAction = false ");
            sb.append(hashCode());
            C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
            Vi();
            InterfaceC927010a7c interfaceC927010a7c = this.K;
            if (interfaceC927010a7c != null) {
                interfaceC927010a7c.LIZIZ();
            }
            Qi();
        }
        if (this.N) {
            Vi();
            Qi();
        }
        Ui();
        if (c318750CUs != null && (str = c318750CUs.LIZ) != null && str.equals("toLiveTab")) {
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS853S0100000_22(this, 686));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3 A[PHI: r1
      0x00b3: PHI (r1v1 X.0tB6) = (r1v0 X.0tB6), (r1v0 X.0tB6), (r1v0 X.0tB6), (r1v10 X.0tB6), (r1v10 X.0tB6) binds: [B:3:0x0007, B:5:0x000b, B:7:0x000f, B:9:0x0013, B:16:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Wi(boolean r6) {
        /*
            r5 = this;
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r2 = r5.Eh()
            boolean r0 = r2 instanceof X.C920120ZwV
            r1 = 0
            if (r0 == 0) goto Lb3
            X.0ZwV r2 = (X.C920120ZwV) r2
            if (r2 == 0) goto Lb3
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r2.u2
            if (r0 == 0) goto Lb3
            X.0tB6 r1 = r0.LIZLLL
            if (r1 == 0) goto Lb3
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r1.feedDataContext()
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
            if (r0 == 0) goto L23
            r0.isInPreviewMixRoom = r6
        L23:
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r1.feedDataContext()
            if (r0 == 0) goto Lb3
            int r0 = r0.getCurrentPosition()
        L2d:
            r4 = 1
            if (r6 == 0) goto L9f
            if (r0 != 0) goto L9f
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext r0 = r1.feedViewPagerContext()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r0 = r0.a
            com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout r1 = r0.getRefreshLayout()
            if (r1 == 0) goto L46
            r0 = 0
            r1.setEnabled(r0)
        L46:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.q
            if (r0 == 0) goto L4c
            r0.isInPreviewMixRoom = r6
        L4c:
            if (r6 != 0) goto L4f
            r4 = 2
        L4f:
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r1 = r5.Eh()
            boolean r0 = r1 instanceof X.C920120ZwV
            if (r0 == 0) goto L6d
            X.0ZwV r1 = (X.C920120ZwV) r1
            if (r1 == 0) goto L6d
            X.08j8<X.19e5> r3 = r1.L1
            if (r3 == 0) goto L6d
            X.19e5 r2 = new X.19e5
            r1 = 76
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.<init>(r1, r0)
            r3.onInternalEvent(r2)
        L6d:
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r5.Eh()
            androidx.fragment.app.Fragment r0 = r0.z
            if (r0 == 0) goto L8b
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L8b
            X.0M0g r0 = X.AbstractC21647719h2.w
            r0.getClass()
            X.19h2 r2 = X.C565630M0g.LIZ(r1)
            r1 = r6 ^ 1
            java.lang.String r0 = "LiveMixPreviewGestureWidget#setMixRoomStatus"
            r2.Ol1(r0, r1)
        L8b:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L96
            r0 = r6 ^ 1
            r1.enableViewPagerPaging(r0)
        L96:
            X.0a7d r0 = new X.0a7d
            r0.<init>(r6)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            return
        L9f:
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext r0 = r1.feedViewPagerContext()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r0 = r0.a
            com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout r0 = r0.getRefreshLayout()
            if (r0 == 0) goto L46
            r0.setEnabled(r4)
            goto L46
        Lb3:
            r0 = -1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LiveMixPreviewGestureWidget.Wi(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewGestureWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zi(android.os.Bundle r10, X.C923160a1P r11) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LiveMixPreviewGestureWidget.zi(android.os.Bundle, X.0a1P):void");
    }
}
