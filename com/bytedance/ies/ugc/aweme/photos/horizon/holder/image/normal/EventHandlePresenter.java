package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal;

import X.C1074800dxz;
import X.C1659950tBm;
import X.C1662890tGW;
import X.C1663270tH8;
import X.InterfaceC1658360t9D;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS170S0100000_33;
import Y.ATListenerS639S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class EventHandlePresenter extends CommonVHPresenter {
    public final View p;
    public final AssembleScaleView q;
    public final InteractTagViewGroup r;
    public final SearchTagViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public IPinchViewModel f7799t;
    public InterfaceC1658360t9D u;
    public boolean v;
    public final AObjectS170S0100000_33 w;
    public final Function0<Integer> x;

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJII() {
        Fragment fragment;
        FragmentActivity activity;
        String eventType;
        Fragment fragment2 = this.k.getFragment();
        if (fragment2 != null && (activity = fragment2.getActivity()) != null && (eventType = this.k.getEventType()) != null) {
            this.f7799t = FeedPinchService.INSTANCE.getPinchViewModel(activity, eventType);
        }
        CommonHorizonParams commonHorizonParams = this.k;
        if ((commonHorizonParams instanceof CommonHorizonParams) && commonHorizonParams != null && (fragment = commonHorizonParams.getFragment()) != null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            Fragment feedItemFragment = commonHorizonParams.getFeedItemFragment();
            if (feedItemFragment != null) {
                fragment = feedItemFragment;
            }
            this.u = feedPinchService.getPinchItemViewModel(fragment);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.f7799t
            r4 = 0
            r1 = 1
            if (r0 == 0) goto L32
            boolean r0 = r0.GJ0()
            if (r0 != r1) goto L32
            com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService r3 = com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService.INSTANCE
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.k
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig r0 = r0.LIZIZ()
            com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom r0 = r0.LJJJ
            int r0 = r0.ordinal()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.k
            java.lang.String r1 = r0.getEventType()
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.k
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            boolean r0 = r3.LIZJ(r0, r2, r1)
            if (r0 == 0) goto L32
        L30:
            r4 = 1
        L31:
            return r4
        L32:
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r5.k
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            boolean r0 = X.C21629519e6.LJJIFFI(r0)
            if (r0 == 0) goto L31
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter.LJIIIZ():boolean");
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        IPinchViewModel iPinchViewModel = this.f7799t;
        if (iPinchViewModel != null) {
            iPinchViewModel.TM(this.w);
        }
        InteractTagViewGroup interactTagViewGroup = this.r;
        if (interactTagViewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactTagViewGroup);
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        Reference<Function0<Integer>> referenceLIZLLL;
        this.o.al1(this.q);
        HolderAbilityVM holderAbilityVM = this.o;
        Function0<Integer> function0 = this.x;
        if (function0 != null) {
            holderAbilityVM.getClass();
            referenceLIZLLL = C1074800dxz.LIZLLL(function0);
        } else {
            referenceLIZLLL = null;
        }
        holderAbilityVM.b = referenceLIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventHandlePresenter(C1662890tGW vhContext, C1663270tH8 ability) {
        WeakReference<View> weakReference;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i20);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (AssembleScaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = (InteractTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.xgt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.s = (SearchTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        HolderAbilityVM holderAbilityVM = this.o;
        SearchTagViewGroup searchTagViewGroup = this.s;
        if (searchTagViewGroup == null) {
            weakReference = null;
        } else {
            holderAbilityVM.getClass();
            weakReference = new WeakReference<>(searchTagViewGroup);
        }
        holderAbilityVM.c = weakReference;
        this.w = new AObjectS170S0100000_33(this, 32);
        this.x = new ALambdaS864S0100000_33(this, 116);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Fragment fragmentLIZ = C1659950tBm.LIZ(this.k);
        IPinchViewModel iPinchViewModel = this.f7799t;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(fragmentLIZ, this.w);
        }
        this.q.setEnableBlock(new ALambdaS864S0100000_33(this, 115));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new ATListenerS639S0100000_33(this, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.a, new View.OnLongClickListener() { // from class: X.0BJS
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0BJS.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0BJS c0bjs, View view) {
                View.OnLongClickListener onLongClickListener;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0bjs.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.hor.hol.ima.nor.EventHandlePresenter$bindViewListeners$2", "com_bytedance_ies_ugc_aweme_photos_horizon_holder_image_normal_EventHandlePresenter$bindViewListeners$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                EventHandlePresenter eventHandlePresenter = c0bjs.a;
                boolean zOnLongClick = false;
                if (!eventHandlePresenter.v && !eventHandlePresenter.q.LJIILIIL()) {
                    EventHandlePresenter eventHandlePresenter2 = c0bjs.a;
                    C0B9O c0b9o = eventHandlePresenter2.k.LJIILJJIL;
                    if ((c0b9o == null || !c0b9o.onLongPressIntercept(eventHandlePresenter2.q)) && (onLongClickListener = c0bjs.a.k.LJIIL) != null) {
                        zOnLongClick = onLongClickListener.onLongClick(view);
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS43S0100000_6(this, 343));
        CleanModeExecutor.INSTANCE.observeHolderClean(fragmentLIZ, this.k.getEventType(), new AObjectS170S0100000_33(this, 31));
    }
}
