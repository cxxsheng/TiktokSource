package com.ss.android.ugc.aweme.profile.videocover;

import X.AbstractC1331840keZ;
import X.C0E5G;
import X.C0XNL;
import X.C1090930eO0;
import X.C10K5;
import X.C10KA;
import X.C1314504yS;
import X.C1315180kDh;
import X.C1352600lC3;
import X.C2258008mF;
import X.C503110JhS;
import X.C540090L0a;
import X.InterfaceC1017920cUF;
import X.InterfaceC1477705jg;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PostSelectionPanel extends BottomSheetDialogFragment {
    public C10K5 mAdapter;
    public View mCloseBtn;
    public RecyclerView mListView;
    public DmtStatusView statusView;
    public String enterFrom = "";
    public final Lazy mSimplePostViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 634));

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_profile_videocover_PostSelectionPanel_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0olB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        super/*androidx.fragment.app.DialogFragment*/.dismiss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.videocover.PostSelectionPanel$dismiss$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final C10KA getMSimplePostViewModel() {
        return (C10KA) this.mSimplePostViewModel$delegate.getValue();
    }

    private final int getDesiredPanelHeight() {
        Context activity = getActivity();
        if (activity == null) {
            activity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(activity);
        if (fullScreenHeight == 0) {
            fullScreenHeight = 2160;
        }
        return (fullScreenHeight - ScreenUtils.getStatusBarHeight()) - ScreenUtils.getNavigationBarHeight(activity);
    }

    private final void initObserver() {
        getMSimplePostViewModel().a.observe(this, new C1314504yS(new ALambdaS922S0100000_38(this, 782)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C1352600lC3.LIZIZ(fragmentActivityRequireActivity).e.setValue(Boolean.TRUE);
        }
    }

    public final void loadMore() {
        C10KA mSimplePostViewModel = getMSimplePostViewModel();
        mSimplePostViewModel.b = mSimplePostViewModel.Yk1(20).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(mSimplePostViewModel, 783), 128), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(mSimplePostViewModel, 784), 128), new Action() { // from class: X.10KN
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(mSimplePostViewModel, 785), 128));
    }

    public final void refresh() {
        C10KA mSimplePostViewModel = getMSimplePostViewModel();
        mSimplePostViewModel.getClass();
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        RecommendCoverAwemeApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RecommendCoverAwemeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<RecommendItemList> observableObserveOn = ((RecommendCoverAwemeApi) objCreate).getRecommendCoverAweme(curUser.getSecUid()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Observable observableYk1 = mSimplePostViewModel.Yk1(9);
        final AFLambdaS451S0000000_38 aFLambdaS451S0000000_38 = AFLambdaS451S0000000_38.get$arr$(11);
        mSimplePostViewModel.b = Observable.zip(observableObserveOn, observableYk1, new BiFunction(aFLambdaS451S0000000_38) { // from class: X.10KJ
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS451S0000000_38, "function");
                this.LIZ = aFLambdaS451S0000000_38;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(mSimplePostViewModel, 786), 128), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(mSimplePostViewModel, 787), 128), new Action() { // from class: X.10KO
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(mSimplePostViewModel, 788), 128));
    }

    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.enterFrom = enterFrom;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.profile.videocover.PostSelectionPanel.onCreateDialog.1
            @Override // android.app.Dialog
            public void onBackPressed() {
                dismiss();
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void onCreate(Bundle bundle2) {
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                super.onCreate(bundle2);
                PostSelectionPanel.this.configBottomSheetBehavior(getWindow());
                Window window = getWindow();
                if (window != null) {
                    C1090930eO0.LIZ(window, -1);
                }
                Dialog dialog = PostSelectionPanel.this.getDialog();
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(false);
                }
                Window window2 = getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window2, R.id.v9__res_0x7f0a9185)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS40S0100000_2(this, 3596));
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 201326592);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, Integer.MIN_VALUE);
                    window3.setStatusBarColor(0);
                }
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishStart(C503110JhS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    public final void handleHasMore(boolean z) {
        C10K5 c10k5 = this.mAdapter;
        if (c10k5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c10k5 = null;
        }
        c10k5.getClass();
        if (!z) {
            C10K5 c10k52 = this.mAdapter;
            if (c10k52 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c10k52 = null;
            }
            c10k52.setShowFooter(true);
            C10K5 c10k53 = this.mAdapter;
            if (c10k53 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c10k53 = null;
            }
            c10k53.LLLLLLLLLL();
            C10K5 c10k54 = this.mAdapter;
            if (c10k54 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c10k54 = null;
            }
            c10k54.o = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (getActivity() != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C1352600lC3.LIZIZ(fragmentActivityRequireActivity).e.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.10KK] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0kiK, X.10K5, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter] */
    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
        DmtStatusView dmtStatusView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3594));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mCloseBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vl0);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapGridLayoutManager(recyclerView.getContext(), 3, 0));
            recyclerView.addItemDecoration(new C0E5G(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            C1315180kDh.LIZIZ(recyclerView, new InterfaceC1017920cUF() { // from class: X.10KE
                @Override // X.InterfaceC1017920cUF
                public final void preload() {
                    this.a.loadMore();
                }

                @Override // X.InterfaceC1017920cUF
                public final boolean hasMore() {
                    return this.a.getMSimplePostViewModel().c;
                }

                @Override // X.InterfaceC1017920cUF
                public final void handleHasMore(boolean z) {
                    this.a.handleHasMore(z);
                }
            }, 4, true);
            final ?? r0 = new InterfaceC1477705jg() { // from class: X.10KK
                @Override // X.InterfaceC1477705jg
                public final /* synthetic */ void onClickDiggItem(View view2, Aweme aweme, int i) {
                }

                @Override // X.InterfaceC1477705jg
                public final /* synthetic */ void onClickWithType(View view2, Aweme aweme, String str, int i) {
                }

                @Override // X.InterfaceC1477705jg
                public final void onClick(View view2, Aweme aweme, String str) {
                    this.a.onVideoClicked(view2, aweme, str);
                }
            };
            ?? r2 = new AbstractC1331840keZ<Aweme>(r0) { // from class: X.10K5
                public final int B;
                public final InterfaceC1477705jg C;

                {
                    Intrinsics.checkNotNullParameter(r0, "onAwemeClickListener");
                    this.B = 1;
                    this.C = r0;
                }

                @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onAttachedToRecyclerView(RecyclerView recyclerView2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onAttachedToRecyclerView(recyclerView2);
                    final RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if (layoutManager instanceof WrapGridLayoutManager) {
                        ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10K7
                            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                            public final int getSpanSize(int i) {
                                int itemViewType = getItemViewType(i);
                                if (itemViewType != Integer.MIN_VALUE && itemViewType != 3 && itemViewType != 4 && itemViewType != 5) {
                                    return 1;
                                }
                                return ((GridLayoutManager) layoutManager).getSpanCount();
                            }
                        });
                    }
                }

                @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final int getBasicItemViewType(int i) {
                    int basicItemViewType = super.getBasicItemViewType(i);
                    if (basicItemViewType == 0 && i < this.mItems.size()) {
                        Aweme aweme = (Aweme) this.mItems.get(i);
                        if (Intrinsics.areEqual(aweme.getAid(), "type_recommend_title")) {
                            return 3;
                        }
                        if (Intrinsics.areEqual(aweme.getAid(), "type_post_title")) {
                            return 4;
                        }
                        if (Intrinsics.areEqual(aweme.getAid(), "type_post_empty")) {
                            return 5;
                        }
                    }
                    return basicItemViewType;
                }

                @Override // X.AbstractC1331840keZ
                public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                    C1DXP c1dxp;
                    boolean z;
                    if ((viewHolder instanceof C10HP) && (c1dxp = (C1DXP) viewHolder) != null) {
                        Aweme aweme = (Aweme) this.mItems.get(i);
                        if (this.B == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1dxp.p2(aweme, i, true, "", z, 0);
                    }
                }

                @Override // X.AbstractC1331840keZ
                public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) throws Throwable {
                    if (viewGroup == null || viewGroup.getContext() == null) {
                        return null;
                    }
                    if (i != 0) {
                        if (i != 3 && i != 4) {
                            if (i != 5) {
                                return null;
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b9b, viewGroup, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            return new C10K6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b9c, viewGroup, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                        return new C10K8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2ae1, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                    final InterfaceC1477705jg interfaceC1477705jg = this.C;
                    final int i2 = this.B;
                    return new C1DXP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, interfaceC1477705jg, i2) { // from class: X.10HP
                        public final int L0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "", interfaceC1477705jg);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
                            Intrinsics.checkNotNullParameter(interfaceC1477705jg, "clickListener");
                            this.L0 = i2;
                        }

                        @Override // X.C1DXP
                        public final void p2(Aweme aweme, int i3, boolean z, String str, boolean z2, int i4) {
                            super.p2(aweme, i3, z, str, z2, i4);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fcj);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3gk_res_0x7f0abf60);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2jn_res_0x7f0ab98f);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4oo_res_0x7f0ac6f7);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.phr);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yxv);
                            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lkw);
                            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.i_m_res_0x7f0a3f43);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
                            imageView.setVisibility(8);
                            imageView2.setVisibility(8);
                            if (this.L0 == 1) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2wp_res_0x7f0abb9e).setVisibility(8);
                            }
                        }
                    };
                }

                @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    String str;
                    super.onBindBasicViewHolder(viewHolder, i);
                    if (viewHolder instanceof C10K8) {
                        C10K8 c10k8 = (C10K8) viewHolder;
                        int basicItemViewType = getBasicItemViewType(i);
                        if (basicItemViewType != 3) {
                            if (basicItemViewType != 4) {
                                c10k8.getClass();
                                return;
                            }
                            TextView textView = c10k8.a;
                            if (textView != null) {
                                textView.setText(c10k8.itemView.getContext().getString(R.string.__res_0x7f116fb8));
                            }
                            TextView textView2 = c10k8.a;
                            if (textView2 != null) {
                                textView2.setVisibility(0);
                            }
                            TextView textView3 = c10k8.b;
                            if (textView3 == null) {
                                return;
                            }
                            textView3.setVisibility(8);
                            return;
                        }
                        TextView textView4 = c10k8.a;
                        if (textView4 != null) {
                            textView4.setText(c10k8.itemView.getContext().getString(R.string.__res_0x7f11703f));
                        }
                        TextView textView5 = c10k8.a;
                        if (textView5 != null) {
                            textView5.setVisibility(0);
                        }
                        String str2 = C10KA.e;
                        if (str2 == null || str2.length() == 0 || (str = C10KA.f) == null || str.length() == 0) {
                            return;
                        }
                        TextView textView6 = c10k8.b;
                        if (textView6 != null) {
                            textView6.setText(C10KA.e);
                        }
                        TextView textView7 = c10k8.b;
                        if (textView7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS40S0100000_2(c10k8, 3597));
                        }
                        TextView textView8 = c10k8.b;
                        if (textView8 == null) {
                            return;
                        }
                        textView8.setVisibility(0);
                        return;
                    }
                    if (!(viewHolder instanceof C10K6)) {
                        return;
                    }
                    C10K6 c10k6 = (C10K6) viewHolder;
                    ViewGroup viewGroup = c10k6.a;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    if (AccountProxyService.userService().getCurUser().isSecret()) {
                        TextView textView9 = c10k6.b;
                        if (textView9 == null) {
                            return;
                        }
                        textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView9.getContext(), R.color.__res_0x7f060198));
                        textView9.setText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.VIDEO_COVER_VISIBILITY_RANGE));
                        return;
                    }
                    final TextView textView10 = c10k6.b;
                    if (textView10 == null) {
                        return;
                    }
                    textView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView10.getContext(), R.color.__res_0x7f060280));
                    textView10.setText(ResUtilKt.getString(R.string.__res_0x7f116f31));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView10, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.videocover.EmptyViewHolder$bind$2$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, EmptyViewHolder$bind$2$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(EmptyViewHolder$bind$2$1 emptyViewHolder$bind$2$1, View view2) {
                            String simpleName;
                            emptyViewHolder$bind$2$1.getClass();
                            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS482S0200000_9(textView10, CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(616)), 53));
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(emptyViewHolder$bind$2$1.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.videocover.EmptyViewHolder$bind$2$1", "com_ss_android_ugc_aweme_profile_videocover_EmptyViewHolder$bind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            };
            r2.LLLLLIL("没有更多视频啦");
            r2.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198);
            this.mAdapter = r2;
            r2.setShowFooter(true);
            C10K5 c10k5 = this.mAdapter;
            if (c10k5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c10k5 = null;
            }
            recyclerView.setAdapter(c10k5);
        } else {
            recyclerView = null;
        }
        this.mListView = recyclerView;
        DmtStatusView dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(dmtStatusView2.getContext());
            builder.setErrorViewStatus(C2258008mF.LIZIZ(dmtStatusView2.getContext(), new ACListenerS40S0100000_2(this, 3595)));
            builder.useDefaultLoadingView();
            dmtStatusView2.setBuilder(builder);
            dmtStatusView = dmtStatusView2;
        }
        this.statusView = dmtStatusView;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._29z_res_0x7f0abdb7)).setText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.VIDEO_COVER_TIP));
    }

    public final void configBottomSheetBehavior(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            float f = 12;
            gradientDrawable.setCornerRadii(new float[]{TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f, 0.0f, 0.0f});
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(gradientDrawable);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            layoutParams.height = getDesiredPanelHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, layoutParams);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setHideable(false);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(getDesiredPanelHeight());
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.10KD
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f2) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View v, int i) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == 5) {
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initObserver();
        refresh();
        EventBusWrapper.register(this);
    }

    public void com_ss_android_ugc_aweme_profile_videocover_PostSelectionPanel_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2b96, viewGroup, false);
    }

    public final void onVideoClicked(View view, Aweme aweme, String str) {
        if (!NoDoubleClickUtils.isDoubleClick(view) && aweme != null && getActivity() != null) {
            if (!(getActivity() instanceof IMainActivity) && !(getActivity() instanceof UserProfileActivity)) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                C540090L0a.LIZIZ(activity, aweme, this.enterFrom, 3, false, 1001);
            } else {
                C540090L0a.LIZ(this, aweme, this.enterFrom, 3, false, 1001);
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", this.enterFrom);
            eventMapBuilder.appendParam("enter_method", "item_list");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_cover_edit_page", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.videocover.PostSelectionPanel", "com.ss.android.ugc.aweme.profile.videocover.PostSelectionPanel", "onVideoClicked", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
    }
}
