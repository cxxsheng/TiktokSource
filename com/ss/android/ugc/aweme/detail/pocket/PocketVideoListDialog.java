package com.ss.android.ugc.aweme.detail.pocket;

import O.O;
import X.AbstractC1696680u91;
import X.C0LUT;
import X.C1697090u9g;
import X.C1697950uB4;
import X.C1698000uB9;
import X.C1698010uBA;
import X.C1698110uBK;
import X.InterfaceC1696360u8V;
import X.InterfaceC1696780u9B;
import X.InterfaceC1696860u9J;
import X.InterfaceC1698140uBN;
import X.InterfaceC1698630uCA;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog;
import com.ss.android.ugc.aweme.experiment.PlayletSegmentTabConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.common.SeriesTabEnum;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class PocketVideoListDialog<K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>> extends BottomSheetDialogFragment implements InterfaceC1696360u8V<Aweme, K, VM>, InterfaceC1698630uCA {
    public static final C1698110uBK Companion = new Object() { // from class: X.0uBK
    };
    public View cacheView;
    public DuxTabLayout episodeListTabView;
    public View episodeListView;
    public boolean hasInit;
    public boolean initialized;
    public DmtStatusView listStatusView;
    public BottomSheetBehavior<View> mBehavior;
    public View mBottomView;
    public ViewStub mBottomViewStub;
    public ArrayList<InterfaceC1698140uBN> mDialogAppearanceCallbackLists;
    public final Function1<Boolean, Unit> mPadSplitStatusChangeCallback;
    public View mTopView;
    public ViewStub mTopViewStub;
    public View mView;
    public FpsRecyclerView recyclerView;
    public PocketRefreshLayout refreshLayout;
    public float slide;
    public PocketVideoListPager viewPager;
    public final String TAG = "PocketVideoListDialog";
    public C1697950uB4 pagerAdapter = new C1697950uB4(0);
    public final Lazy factory$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketVideoListDialog) this, 242));
    public final Lazy mPocketComponent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33((PocketVideoListDialog) this, 243));
    public List<PlayletSegmentTabConfig> currentTabs = new ArrayList();
    public List<C1698010uBA> cachePageView = new ArrayList();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog", f = "PocketVideoListDialog.kt", i = {0, 0, 0}, l = {257}, m = "initPager", n = {"this", "relatedInfo", "hideMoreSeriesModule"}, s = {"L$0", "L$1", "Z$0"})
    /* renamed from: com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog$initPager$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ PocketVideoListDialog<K, VM> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PocketVideoListDialog<K, VM> pocketVideoListDialog, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = pocketVideoListDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.initPager(null, false, this);
        }
    }

    public String appendSchema(String str) {
        return str == null ? "" : str;
    }

    public int getBottomViewLayoutId() {
        return R.layout.__res_0x7f0d2860;
    }

    public int getCenterListLayoutId() {
        return R.layout.__res_0x7f0d284a;
    }

    @Override // X.InterfaceC1696870u9K
    public Aweme getCurrentAwemePlaying() {
        return null;
    }

    public abstract InterfaceC1696860u9J<Aweme, K, VM> getPocketComponentFactory();

    @Override // X.InterfaceC1696870u9K
    public Fragment getPocketFragment() {
        return this;
    }

    @Override // X.InterfaceC1696870u9K
    public abstract /* synthetic */ String getPocketLabel();

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f12091a;
    }

    public int getTopViewLayoutId() {
        return R.layout.__res_0x7f0d2861;
    }

    @Override // X.InterfaceC1696870u9K
    public abstract /* synthetic */ VM getViewModel();

    public abstract void initBottomView(View view);

    public abstract void initTopView(View view);

    public abstract /* synthetic */ boolean isShareViewModel();

    public void onBottomSheetSlide(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onBottomSheetStateChanged(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void onFirstScreen(SeriesTabEnum tab, AnnieXLynxView view) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC1698630uCA
    public abstract /* synthetic */ void onScrolled(int i);

    @Override // X.InterfaceC1698630uCA
    public abstract /* synthetic */ void scrollStateIdle(String str);

    @Override // X.InterfaceC1696360u8V
    public abstract /* synthetic */ void updateCurrentAweme(Aweme aweme);

    public final View getEpisodeListView() {
        return this.episodeListView;
    }

    public final BottomSheetBehavior<View> getMBehavior() {
        return this.mBehavior;
    }

    public final View getMBottomView() {
        return this.mBottomView;
    }

    public final ArrayList<InterfaceC1698140uBN> getMDialogAppearanceCallbackLists() {
        return this.mDialogAppearanceCallbackLists;
    }

    public Function1<Boolean, Unit> getMPadSplitStatusChangeCallback() {
        return this.mPadSplitStatusChangeCallback;
    }

    public final C1697950uB4 getPagerAdapter() {
        return this.pagerAdapter;
    }

    public String getTAG() {
        return this.TAG;
    }

    @Override // X.InterfaceC1696360u8V
    public void hide() {
        dismiss();
    }

    public HashMap<String, String> getLogParam() {
        return new HashMap<>();
    }

    @Override // X.InterfaceC1696870u9K
    public InterfaceC1696780u9B<Aweme, K, VM> getPocketComponent() {
        return getMPocketComponent();
    }

    @Override // X.InterfaceC1696870u9K
    public Context getPocketContext() {
        return getContext();
    }

    public int getRootViewLayoutId() {
        boolean z = C0LUT.LIZ;
        return R.layout.__res_0x7f0d285f;
    }

    public final List<C1698010uBA> getViewPages() {
        return this.pagerAdapter.a;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        setDialogStatusForPad(false);
    }

    private final InterfaceC1696780u9B<Aweme, K, VM> getMPocketComponent() {
        return (InterfaceC1696780u9B) this.mPocketComponent$delegate.getValue();
    }

    public final InterfaceC1696860u9J<Aweme, K, VM> getFactory() {
        return (InterfaceC1696860u9J) this.factory$delegate.getValue();
    }

    @Override // X.InterfaceC1696870u9K
    public FragmentActivity getPocketActivity() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    public final FpsRecyclerView getRecyclerView() {
        FpsRecyclerView fpsRecyclerView = this.recyclerView;
        if (fpsRecyclerView != null) {
            return fpsRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public final PocketRefreshLayout getRefreshLayout() {
        PocketRefreshLayout pocketRefreshLayout = this.refreshLayout;
        if (pocketRefreshLayout != null) {
            return pocketRefreshLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        return null;
    }

    public final PocketVideoListPager getViewPager() {
        PocketVideoListPager pocketVideoListPager = this.viewPager;
        if (pocketVideoListPager != null) {
            return pocketVideoListPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        return null;
    }

    public boolean isShow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getMPocketComponent().dF(this);
        super.onDestroyView();
    }

    private final void initDialogBehavior() {
        View view = this.mView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.0uBD
            public CallbackRunnable _d_p;
            public final /* synthetic */ PocketVideoListDialog<K, VM> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById;
                Dialog dialog = this.a.getDialog();
                if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
                    PocketVideoListDialog<K, VM> pocketVideoListDialog = this.a;
                    final BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    final PocketVideoListDialog<K, VM> pocketVideoListDialog2 = this.a;
                    bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById.getHeight());
                    viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0uBE
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            int i9 = i4 - i2;
                            if (i9 > i8 - i6) {
                                bottomSheetBehaviorFrom.setPeekHeight(i9);
                            }
                        }
                    });
                    bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0uBC
                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View p0, float f) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            pocketVideoListDialog2.onBottomSheetSlide(p0, f);
                        }

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View p0, int i) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            pocketVideoListDialog2.onBottomSheetStateChanged(p0, i);
                        }
                    });
                    pocketVideoListDialog.setMBehavior(bottomSheetBehaviorFrom);
                }
            }
        });
    }

    private final void initTopView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.mTopView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 218));
        }
        initTopView(this.mTopView);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS864S0100000_33((PocketVideoListDialog) this, 244));
    }

    private final void initPagerOnce() throws Resources.NotFoundException {
        if (this.initialized) {
            return;
        }
        getViewPager().setAdapter(this.pagerAdapter);
        DuxTabLayout duxTabLayout = this.episodeListTabView;
        if (duxTabLayout != null) {
            duxTabLayout.setupWithViewPager(getViewPager());
        }
        getViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener(this) { // from class: X.0uB7
            public final /* synthetic */ PocketVideoListDialog<K, VM> a;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            {
                this.a = this;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1698010uBA c1698010uBA = (C1698010uBA) CollectionsKt___CollectionsKt.getOrNull(this.a.getPagerAdapter().a, i);
                if (c1698010uBA == null) {
                    return;
                }
                C1697090u9g.LJIILJJIL("playlet", "ce_select_panel_tab_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("model_name", this.a.getModelName(c1698010uBA.LIZJ))), this.a.getCurrentAwemePlaying(), null);
            }
        });
        this.initialized = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        getLifecycle().removeObserver(getMPocketComponent());
        ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
        if (arrayList != null) {
            Iterator<InterfaceC1698140uBN> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onDialogEvent(false);
            }
        }
        super.onDestroy();
    }

    public final void initDialogWindow() {
        Window window;
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                dialog2.setCanceledOnTouchOutside(true);
            }
        }
    }

    public void initView() {
        View view = this.mView;
        DmtStatusView dmtStatusView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f4i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mTopViewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.mView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mBottomViewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.mView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xnl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setViewPager((PocketVideoListPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View view4 = this.mView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.listStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view5 = this.mView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        this.episodeListTabView = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.xnm);
        View view6 = this.episodeListView;
        Intrinsics.checkNotNull(view6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.vt7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setRefreshLayout((PocketRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View view7 = this.episodeListView;
        Intrinsics.checkNotNull(view7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        setRecyclerView((FpsRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        if (getTopViewLayoutId() > 0) {
            ViewStub viewStub = this.mTopViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopViewStub");
                viewStub = null;
            }
            viewStub.setLayoutResource(getTopViewLayoutId());
            ViewStub viewStub2 = this.mTopViewStub;
            if (viewStub2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopViewStub");
                viewStub2 = null;
            }
            this.mTopView = viewStub2.inflate();
            initTopView();
        }
        if (getBottomViewLayoutId() > 0) {
            ViewStub viewStub3 = this.mBottomViewStub;
            if (viewStub3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBottomViewStub");
                viewStub3 = null;
            }
            viewStub3.setLayoutResource(getBottomViewLayoutId());
            ViewStub viewStub4 = this.mBottomViewStub;
            if (viewStub4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBottomViewStub");
                viewStub4 = null;
            }
            View viewInflate = viewStub4.inflate();
            this.mBottomView = viewInflate;
            initBottomView(viewInflate);
        }
        InterfaceC1696780u9B<Aweme, K, VM> mPocketComponent = getMPocketComponent();
        DmtStatusView dmtStatusView2 = this.listStatusView;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listStatusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        mPocketComponent.initStatusView(dmtStatusView);
        mPocketComponent.mb(getRefreshLayout(), getRecyclerView(), getPocketLabel());
    }

    public final void setEpisodeListView(View view) {
        this.episodeListView = view;
    }

    public final void setMBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    public final void setMDialogAppearanceCallbackLists(ArrayList<InterfaceC1698140uBN> arrayList) {
        this.mDialogAppearanceCallbackLists = arrayList;
    }

    public final void setPagerAdapter(C1697950uB4 c1697950uB4) {
        Intrinsics.checkNotNullParameter(c1697950uB4, "<set-?>");
        this.pagerAdapter = c1697950uB4;
    }

    public final void setRecyclerView(FpsRecyclerView fpsRecyclerView) {
        Intrinsics.checkNotNullParameter(fpsRecyclerView, "<set-?>");
        this.recyclerView = fpsRecyclerView;
    }

    public final void setRefreshLayout(PocketRefreshLayout pocketRefreshLayout) {
        Intrinsics.checkNotNullParameter(pocketRefreshLayout, "<set-?>");
        this.refreshLayout = pocketRefreshLayout;
    }

    public final void setViewPager(PocketVideoListPager pocketVideoListPager) {
        Intrinsics.checkNotNullParameter(pocketVideoListPager, "<set-?>");
        this.viewPager = pocketVideoListPager;
    }

    @Override // X.InterfaceC1696360u8V
    public void removeOnDialogAppearanceCallback(InterfaceC1698140uBN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
        if (arrayList != null) {
            arrayList.remove(callback);
        }
    }

    public final void setDialogStatusForPad(boolean z) {
        IPadCommonServiceDelegate.INSTANCE.LJIIIIZZ(new ALambdaS144S0110000_33((PocketVideoListDialog) this, z, true));
    }

    @Override // X.InterfaceC1696360u8V
    public void addOnDialogAppearanceCallback(InterfaceC1698140uBN callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.mDialogAppearanceCallbackLists == null) {
            this.mDialogAppearanceCallbackLists = new ArrayList<>();
        }
        ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
        if (arrayList != null) {
            arrayList.add(callback);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lifecycle lifecycle = getLifecycle();
        InterfaceC1696780u9B<Aweme, K, VM> mPocketComponent = getMPocketComponent();
        Intrinsics.checkNotNull(mPocketComponent);
        lifecycle.addObserver(mPocketComponent);
    }

    public final String getModelName(SeriesTabEnum seriesTabEnum) {
        int i = C1698000uB9.LIZ[seriesTabEnum.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return "undefined";
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return "more";
                }
                return "related";
            }
            return MiPushMessage.KEY_DESC;
        }
        return "select";
    }

    private final void initPagerTab(List<C1698010uBA> list) {
        DuxTabLayout.Tab tabLJIIJJI;
        boolean z;
        if (list.size() > 1) {
            DuxTabLayout duxTabLayout = this.episodeListTabView;
            if (duxTabLayout != null) {
                duxTabLayout.LJIILIIL();
            }
            IMExtKt.LJJ(this.episodeListTabView);
            DuxTabLayout duxTabLayout2 = this.episodeListTabView;
            if (duxTabLayout2 != null) {
                duxTabLayout2.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
            }
            DuxTabLayout duxTabLayout3 = this.episodeListTabView;
            if (duxTabLayout3 != null) {
                ResUtil.INSTANCE.getClass();
                duxTabLayout3.setSelectedTabIndicatorHeight(ResUtil.LIZ(2.0f));
            }
            DuxTabLayout duxTabLayout4 = this.episodeListTabView;
            if (duxTabLayout4 != null) {
                ResUtil.INSTANCE.getClass();
                duxTabLayout4.setTabPaddingEnd(ResUtil.LIZ(16.0f));
            }
            DuxTabLayout duxTabLayout5 = this.episodeListTabView;
            if (duxTabLayout5 != null) {
                ResUtil.INSTANCE.getClass();
                duxTabLayout5.setTabPaddingStart(ResUtil.LIZ(16.0f));
            }
            DuxTabLayout duxTabLayout6 = this.episodeListTabView;
            if (duxTabLayout6 != null) {
                ResUtil.INSTANCE.getClass();
                duxTabLayout6.setTabMinWidth(ResUtil.LIZ(2.0f));
            }
            if (this.episodeListTabView != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1698010uBA c1698010uBA = (C1698010uBA) obj;
                    DuxTabLayout duxTabLayout7 = this.episodeListTabView;
                    if (duxTabLayout7 != null) {
                        tabLJIIJJI = duxTabLayout7.LJIIJJI(-1);
                        if (tabLJIIJJI != null) {
                            tabLJIIJJI.LIZJ = c1698010uBA.LIZ;
                            tabLJIIJJI.LIZJ();
                            DuxTabLayout duxTabLayout8 = this.episodeListTabView;
                            if (duxTabLayout8 != null) {
                                if (i == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                duxTabLayout8.LIZJ(tabLJIIJJI, i, z);
                            }
                        }
                    } else {
                        tabLJIIJJI = null;
                    }
                    if (i == 0 && tabLJIIJJI != null) {
                        tabLJIIJJI.LIZ();
                    }
                    i = i2;
                }
                return;
            }
            return;
        }
        IMExtKt.LJI(this.episodeListTabView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mView = view;
        if (!this.hasInit) {
            this.hasInit = true;
            initView();
        }
        initDialogWindow();
        initDialogBehavior();
        getMPocketComponent().W21(this);
        Iterator<T> it = getViewPages().iterator();
        while (it.hasNext()) {
            C1697090u9g.LJIILJJIL("playlet", "ce_select_panel_tab_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("model_name", getModelName(((C1698010uBA) it.next()).LIZJ))), getCurrentAwemePlaying(), null);
        }
    }

    @Override // X.InterfaceC1696360u8V
    public void show(FragmentManager fragmentManager, PocketDialogShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (fragmentManager == null) {
            return;
        }
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commit();
            show(fragmentManager, getTAG());
            ArrayList<InterfaceC1698140uBN> arrayList = this.mDialogAppearanceCallbackLists;
            if (arrayList != null) {
                Iterator<InterfaceC1698140uBN> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onDialogEvent(true);
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.poc.poc1", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALog.i(getTAG(), O.C("dialog show exception ", e.getMessage()));
        }
    }

    @Override // X.InterfaceC1696360u8V
    public void show(FragmentManager fragmentManager, Aweme aweme, PocketDialogShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        show(fragmentManager, type);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        ViewParent parent;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.cacheView == null) {
            this.cacheView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getRootViewLayoutId(), viewGroup, false);
            if (C0LUT.LIZ) {
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) (ResUtil.INSTANCE.getScreenHeight() * 0.77d));
                View view = this.cacheView;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
        }
        View view2 = this.cacheView;
        ViewParent parent2 = null;
        if (view2 != null && view2.getParent() != null) {
            View view3 = this.cacheView;
            if (view3 != null) {
                parent = view3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, this.cacheView);
            }
        }
        if (this.episodeListView == null) {
            this.episodeListView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getCenterListLayoutId(), null, false);
            ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
            View view4 = this.episodeListView;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
            }
        }
        View view5 = this.episodeListView;
        if (view5 != null && view5.getParent() != null) {
            View view6 = this.episodeListView;
            if (view6 != null) {
                parent2 = view6.getParent();
            }
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.cacheView);
            }
        }
        return this.cacheView;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initPager(java.util.List<com.ss.android.ugc.aweme.playlet.model.RelatedItemTagInfo> r15, boolean r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog.initPager(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
