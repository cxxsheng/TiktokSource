package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C098S;
import X.C0E5G;
import X.C0LQ0;
import X.C0LRZ;
import X.C10J9;
import X.C10JF;
import X.C10JL;
import X.C1314104yO;
import X.C241400pl;
import X.C853520XTn;
import X.InterfaceC1477705jg;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.adapter.AmeDecoration2Staggered;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment;
import com.ss.android.ugc.aweme.profile.ui.CustomStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class BaseBatchManageFragment extends DialogFragment implements InterfaceC1477705jg, SceneInterface {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean hasLocation;
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;

    public boolean enableWaterfallLayout() {
        return false;
    }

    public abstract C10JF getAdapter();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/batch_manage/BaseBatchManageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseBatchManageFragment";
    }

    public abstract C10JL getViewModel();

    @Override // X.InterfaceC1477705jg
    public abstract /* synthetic */ void onClick(View view, Aweme aweme, String str);

    @Override // X.InterfaceC1477705jg
    public /* bridge */ /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public /* bridge */ /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    public void onItemSelected(List<? extends Aweme> selectedData) {
        Intrinsics.checkNotNullParameter(selectedData, "selectedData");
    }

    public /* bridge */ /* synthetic */ void onLongPress() {
    }

    public void onRemoveFail(List<? extends Aweme> list) {
    }

    public void onRemoveSuccess(List<? extends Aweme> list) {
    }

    public abstract void setViewModel(C10JL c10jl);

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void loadMore() {
        C10JL viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.loadMore();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C10JL viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.onDestroy();
        }
        EventBusWrapper.unregister(this);
    }

    private final void initStatusView() {
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(builderCreateDefaultBuilder);
    }

    private final void locateEnterAweme() {
        if (this.hasLocation) {
            return;
        }
        this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.10Ym
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                int iP8;
                String aid;
                Aweme awemeG4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a._$_findCachedViewById(R.id._4ii_res_0x7f0ac601).getViewTreeObserver(), this.a.onPreDrawListener);
                BaseBatchManageFragment baseBatchManageFragment = this.a;
                if (!baseBatchManageFragment.hasLocation) {
                    baseBatchManageFragment.hasLocation = true;
                    C10JL viewModel = baseBatchManageFragment.getViewModel();
                    if (viewModel != null && viewModel.P8() == 0) {
                        RecyclerView recyclerView = (RecyclerView) this.a._$_findCachedViewById(R.id._4ii_res_0x7f0ac601);
                        List<Aweme> items = this.a.getAdapter().getItems();
                        BaseBatchManageFragment baseBatchManageFragment2 = this.a;
                        Iterator it = ((ArrayList) items).iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                Aweme aweme = (Aweme) it.next();
                                if (aweme.getAid() != null) {
                                    String aid2 = aweme.getAid();
                                    C10JL viewModel2 = baseBatchManageFragment2.getViewModel();
                                    if (viewModel2 != null && (awemeG4 = viewModel2.G4()) != null) {
                                        aid = awemeG4.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    if (Intrinsics.areEqual(aid2, aid)) {
                                        break;
                                    }
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        recyclerView.scrollToPosition(i);
                    } else {
                        RecyclerView recyclerView2 = (RecyclerView) this.a._$_findCachedViewById(R.id._4ii_res_0x7f0ac601);
                        C10JL viewModel3 = this.a.getViewModel();
                        if (viewModel3 != null) {
                            iP8 = viewModel3.P8();
                        } else {
                            iP8 = 0;
                        }
                        recyclerView2.scrollBy(0, iP8);
                    }
                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC19306910Ym.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i2 = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i2 + 1;
                        if (i2 % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return false;
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(_$_findCachedViewById(R.id._4ii_res_0x7f0ac601).getViewTreeObserver(), this.onPreDrawListener);
    }

    public final boolean hasMore() {
        Boolean boolValueOf;
        C10JL viewModel = getViewModel();
        if (viewModel != null) {
            boolValueOf = Boolean.valueOf(viewModel.hasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initData() {
        List<Aweme> items;
        C10JL viewModel = getViewModel();
        if (viewModel != null) {
            C0LRZ c0lrz = (C0LRZ) viewModel.Mz0().getValue();
            if (c0lrz != null) {
                handleData(new C0LRZ<>(LoadStatus.DEFAULT, c0lrz.LIZIZ, 12));
            }
            viewModel.Mz0().observe(this, new C1314104yO(new ALambdaS922S0100000_38(this, 733)));
            C10JL viewModel2 = getViewModel();
            if (viewModel2 == null || (items = viewModel2.getItems()) == null || items.isEmpty()) {
                viewModel.LJJIIJZLJL();
            }
        }
        ((RecyclerView) _$_findCachedViewById(R.id._4ii_res_0x7f0ac601)).setAdapter(getAdapter());
        getAdapter().o = new InterfaceC1512505pI() { // from class: X.10JQ
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.loadMore();
            }
        };
        C10JF adapter = getAdapter();
        C10J9 c10j9 = new C10J9() { // from class: X.10JH
            @Override // X.C10J9
            public final void LIZIZ() {
                Context context = this.LIZ.getContext();
                if (context != null) {
                    DuxToast.showText(context, "一次最多添加50个");
                }
            }

            @Override // X.C10J9
            public final void LIZ(List<? extends Aweme> selectedData) {
                Intrinsics.checkNotNullParameter(selectedData, "selectedData");
                this.LIZ.onItemSelected(selectedData);
                if (selectedData.isEmpty()) {
                    ((DuxButton) this.LIZ._$_findCachedViewById(R.id.vze)).setEnabled(false);
                    ((DuxButton) this.LIZ._$_findCachedViewById(R.id._6u_res_0x7f0a0575)).setEnabled(false);
                } else {
                    ((DuxButton) this.LIZ._$_findCachedViewById(R.id.vze)).setEnabled(true);
                    ((DuxButton) this.LIZ._$_findCachedViewById(R.id._6u_res_0x7f0a0575)).setEnabled(true);
                }
            }
        };
        adapter.getClass();
        adapter.B = c10j9;
        c10j9.LIZ(adapter.LLLZIIL());
    }

    private final void initView() {
        Window window;
        initStatusView();
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(getContext());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJIIIIZZ(window, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 3523));
        initRecyclerView((RecyclerView) _$_findCachedViewById(R.id._4ii_res_0x7f0ac601));
        initBackgroundColor$default(this, false, 1, null);
    }

    public void showNewPcGuide() {
        String str;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Uri.Builder builderBuildUpon = Uri.parse(C241400pl.LIZ).buildUpon();
            if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "center");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height", "560");
                if (UIUtils.getScreenWidth(activity) >= 960) {
                    str = "500";
                } else {
                    str = "420";
                }
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "width", str);
            } else {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "bottom");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height_percent", "65");
            }
            SmartRouter.buildRoute(activity, builderBuildUpon.build().toString()).open();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.__res_0x7f120a35);
        EventBusWrapper.register(this);
    }

    private final void setStatusBarTextColor(Window window) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            setStatusBarTextColor(window);
        }
        return dialogOnCreateDialog;
    }

    private final void initRecyclerView(RecyclerView recyclerView) {
        if (enableWaterfallLayout()) {
            initRecyclerViewForWaterfall(recyclerView);
            return;
        }
        final FragmentActivity activity = getActivity();
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(activity) { // from class: com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment$initRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                if (this.c.getAdapter().getBasicItemCount() > 0 && this.c.hasMore()) {
                    this.c.getAdapter().LLLZI();
                }
            }
        };
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            ((RecyclerView) _$_findCachedViewById(R.id._4ii_res_0x7f0ac601)).setLayoutManager(wrapGridLayoutManager);
            recyclerView.addItemDecoration(new C0E5G((int) UIUtils.dip2Px(recyclerView.getContext(), 1.0f)));
        }
    }

    private final void initRecyclerViewForWaterfall(RecyclerView recyclerView) {
        getAdapter().C = true;
        CustomStaggeredGridLayoutManager customStaggeredGridLayoutManager = new CustomStaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment$initRecyclerViewForWaterfall$layoutManager$1
            {
                super(2);
            }

            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                if (this.a.getAdapter().getBasicItemCount() > 0 && this.a.hasMore()) {
                    this.a.getAdapter().LLLZI();
                }
            }
        };
        getAdapter().p = null;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            ((RecyclerView) _$_findCachedViewById(R.id._4ii_res_0x7f0ac601)).setLayoutManager(customStaggeredGridLayoutManager);
            recyclerView.addItemDecoration(new AmeDecoration2Staggered());
            recyclerView.setItemAnimator(null);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void handleHasMore(boolean z) {
        if (!z) {
            getAdapter().o = null;
            getAdapter().LLLLLJIL(R.string.__res_0x7f11226e);
            getAdapter().setShowFooter(true);
            getAdapter().LLLLLLLLLL();
            return;
        }
        getAdapter().resetLoadMoreState();
        getAdapter().o = new InterfaceC1512505pI() { // from class: X.10JP
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.loadMore();
            }
        };
    }

    public void mobGuideClick(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "mobGuideClick", "(Ljava/lang/String;)V", "0");
    }

    public void mobGuideShow(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "mobGuideShow", "(Ljava/lang/String;)V", "0");
    }

    private final void initBackgroundColor(boolean z) {
        if (TiktokSkinHelper.isNightMode()) {
            return;
        }
        if (enableWaterfallLayout()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._4tq_res_0x7f0ac7c4);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            if (!z) {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._4tq_res_0x7f0ac7c4);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061629));
                }
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._4qm_res_0x7f0ac746);
                if (view_$_findCachedViewById3 != null) {
                    view_$_findCachedViewById3.setVisibility(0);
                }
            } else {
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._4tq_res_0x7f0ac7c4);
                if (view_$_findCachedViewById4 != null) {
                    view_$_findCachedViewById4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
                }
                View view_$_findCachedViewById5 = _$_findCachedViewById(R.id._4qm_res_0x7f0ac746);
                if (view_$_findCachedViewById5 != null) {
                    view_$_findCachedViewById5.setVisibility(8);
                }
            }
            View view = getView();
            if (view != null) {
                view.setBackgroundColor(0);
                return;
            }
            return;
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id._4tq_res_0x7f0ac7c4);
        if (view_$_findCachedViewById6 != null) {
            ViewExtensionKt.LJFF(view_$_findCachedViewById6);
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id._4qm_res_0x7f0ac746);
        if (view_$_findCachedViewById7 != null) {
            ViewExtensionKt.LJFF(view_$_findCachedViewById7);
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary));
    }

    public final void handleData(C0LRZ<Aweme> c0lrz) {
        Boolean boolValueOf = null;
        boolean z = false;
        switch (C0LQ0.LIZ[c0lrz.LIZ.ordinal()]) {
            case 1:
                _$_findCachedViewById(R.id.uje).setVisibility(0);
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
                break;
            case 2:
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
                getAdapter().showLoadMoreLoading();
                break;
            case 3:
                _$_findCachedViewById(R.id.uje).setVisibility(4);
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset(true);
                C10JL viewModel = getViewModel();
                if (viewModel != null) {
                    boolValueOf = Boolean.valueOf(viewModel.hasMore());
                }
                handleHasMore(C098S.LIZIZ(boolValueOf));
                C10JF adapter = getAdapter();
                List<Aweme> listEmptyList = c0lrz.LIZIZ;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                adapter.submitList(listEmptyList);
                break;
            case 4:
                getAdapter().resetLoadMoreState();
                C10JL viewModel2 = getViewModel();
                if (viewModel2 != null) {
                    boolValueOf = Boolean.valueOf(viewModel2.hasMore());
                }
                handleHasMore(C098S.LIZIZ(boolValueOf));
                C10JF adapter2 = getAdapter();
                List<Aweme> listEmptyList2 = c0lrz.LIZIZ;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                adapter2.LLLZZ(listEmptyList2);
                break;
            case 5:
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
                getAdapter().submitList(CollectionsKt__CollectionsKt.emptyList());
                break;
            case 6:
                getAdapter().LLLLLLLLLL();
                break;
            case 7:
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showError();
                break;
            case 8:
                getAdapter().LLLLLLZZ();
                break;
            case 9:
                _$_findCachedViewById(R.id.uje).setVisibility(0);
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
                break;
            case 10:
                _$_findCachedViewById(R.id.uje).setVisibility(4);
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset(true);
                Context context = getContext();
                if (context != null) {
                    DuxToast.showText(context, "批量删除失败");
                }
                onRemoveFail(c0lrz.LIZLLL);
                break;
            case 11:
                _$_findCachedViewById(R.id.uje).setVisibility(4);
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset(true);
                Context context2 = getContext();
                if (context2 != null) {
                    DuxToast.showText(context2, "批量删除成功");
                }
                C10JF adapter3 = getAdapter();
                List<Aweme> listEmptyList3 = c0lrz.LIZIZ;
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                }
                adapter3.LLLZLZ(listEmptyList3);
                onRemoveSuccess(c0lrz.LIZLLL);
                break;
            default:
                C10JF adapter4 = getAdapter();
                List<Aweme> listEmptyList4 = c0lrz.LIZIZ;
                if (listEmptyList4 == null) {
                    listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
                }
                adapter4.submitList(listEmptyList4);
                locateEnterAweme();
                break;
        }
        List<Aweme> list = c0lrz.LIZIZ;
        if (list == null || list.isEmpty()) {
            z = true;
        }
        initBackgroundColor(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.bat15.bas248", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a9b, viewGroup, false);
    }

    public final void mobBatchAddToFavorite(String fromTabs, String enterFrom, String toastType) {
        Intrinsics.checkNotNullParameter(fromTabs, "fromTabs");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_tabs", fromTabs);
        eventMapBuilderNewBuilder.appendParam("toast_type", toastType);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "mobBatchAddToFavorite", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void mobBatchOperationClick(String tabName, int i, String clickPosition) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("item_cnt", i);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("batch_management_item_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "com.ss.android.ugc.aweme.profile.tab2.batch_manage.BaseBatchManageFragment", "mobBatchOperationClick", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static /* synthetic */ void initBackgroundColor$default(BaseBatchManageFragment baseBatchManageFragment, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            baseBatchManageFragment.initBackgroundColor(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initBackgroundColor");
    }

    public static /* synthetic */ void mobBatchAddToFavorite$default(BaseBatchManageFragment baseBatchManageFragment, String str, String str2, String str3, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str3 = "folder_toast";
            }
            baseBatchManageFragment.mobBatchAddToFavorite(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobBatchAddToFavorite");
    }
}
