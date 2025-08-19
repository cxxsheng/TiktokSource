package com.bytedance.android.shopping.sameproduct;

import X.C0DBC;
import X.C0DBV;
import X.C0DE4;
import X.C1262104q0;
import X.C2043507sk;
import X.C291270BNa;
import X.C332270Cta;
import X.C339360DBz;
import X.InterfaceC339130DBc;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS3S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.bytedance.android.shopping.anchorv3.AnchorV3GridLayoutManager;
import com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment;
import com.bytedance.android.shopping.sameproduct.adapter.SameProductListAdapter;
import com.bytedance.android.shopping.sameproduct.model.SameProductPageParams;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductState;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SameProductListFragment extends ToggleBottomSheetFragment {
    public static final C1262104q0 Companion = new Object() { // from class: X.04q0
    };
    public View backView;
    public final View.OnClickListener closeListener;
    public View closeView;
    public DoubleColorBallStatusView loadingView;
    public View maskView;
    public int peekHeight;
    public RecyclerView recyclerView;
    public SameProductListAdapter sameProductAdapter;
    public SameProductPageParams sameProductPageParams;
    public final lifecycleAwareLazy viewModel$delegate;

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0d94;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0d95;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/sameproduct/SameProductListFragment";
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SameProductListFragment";
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public String getTAG() {
        return "javaClass";
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getHeight() {
        return this.peekHeight;
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment
    public int getPeekHeight() {
        return this.peekHeight;
    }

    public final SameProductViewModel getViewModel() {
        return (SameProductViewModel) this.viewModel$delegate.getValue();
    }

    public final void notifyListChanged() {
        withState(getViewModel(), new ALambdaS891S0100000_7(this, 444));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.post(new C0DBV(getViewModel().i.LIZIZ));
    }

    public SameProductListFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SameProductViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 929);
        this.viewModel$delegate = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(27), 29));
        this.peekHeight = SharedUtils.Companion.getPREFERRED_DIALOG_HEIGHT();
        this.closeListener = new ACListenerS40S0100000_2(this, 907);
    }

    private final void initSubscribe() {
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SameProductState) obj).getHeaderList();
            }
        }, null, new ALambdaS944S0100000_7(this, 125), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SameProductState) obj).getSameProductList();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SameProductState) obj).getLoadedProductListApi());
            }
        }, null, new ALambdaS995S0100000_7(this, 18), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SameProductState) obj).isMainProductLoading());
            }
        }, null, new ALambdaS944S0100000_7(this, 126), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SameProductState) obj).isProductListLoading());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SameProductState) obj).getHasMoreSameProduct());
            }
        }, null, new ALambdaS995S0100000_7(this, 16), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, getViewModel(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SameProductState) obj).isMainProductApiError());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.sameproduct.SameProductListFragment.initSubscribe.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SameProductState) obj).isProductListApiError());
            }
        }, null, new ALambdaS995S0100000_7(this, 17), 4, null);
    }

    public final void checkLoadSameProduct() {
        LinearLayoutManager linearLayoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (itemCount > 2 && (itemCount - 1) - iFindLastVisibleItemPosition <= 3) {
                getViewModel().Zk1();
            }
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        if ((layoutManager2 instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager2) != null) {
            int i = staggeredGridLayoutManager.findLastVisibleItemPositions(null)[0];
            int itemCount2 = staggeredGridLayoutManager.getItemCount();
            if (itemCount2 > 2 && (itemCount2 - 1) - i <= 3) {
                getViewModel().Zk1();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setIsFromProductFlowStyle() {
        /*
            r6 = this;
            com.bytedance.android.shopping.sameproduct.model.SameProductPageParams r0 = r6.sameProductPageParams
            r5 = 0
            if (r0 == 0) goto L50
            boolean r1 = r0.isFullScreenFlowPage()
            r0 = 1
            if (r1 != r0) goto L50
        Lc:
            r4 = 8
            java.lang.String r2 = "closeView"
            java.lang.String r3 = "backView"
            r1 = 0
            if (r0 == 0) goto L52
            android.view.View r0 = r6.closeView
            if (r0 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r1
        L1d:
            r0.setVisibility(r5)
            android.view.View r0 = r6.backView
            if (r0 != 0) goto L28
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r1
        L28:
            r0.setVisibility(r4)
            android.view.View r2 = r6.maskView
            if (r2 == 0) goto L4d
            android.view.View r0 = r6.backView
            if (r0 != 0) goto L4e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L36:
            android.content.Context r1 = r1.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.content.res.Resources r1 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r1)
            r0 = 2131101772(0x7f06084c, float:1.7815963E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setBackgroundColor(r0)
        L4d:
            return
        L4e:
            r1 = r0
            goto L36
        L50:
            r0 = 0
            goto Lc
        L52:
            android.view.View r0 = r6.backView
            if (r0 != 0) goto L5a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r1
        L5a:
            r0.setVisibility(r5)
            android.view.View r0 = r6.closeView
            if (r0 != 0) goto L68
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L64:
            r1.setVisibility(r4)
            return
        L68:
            r1 = r0
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sameproduct.SameProductListFragment.setIsFromProductFlowStyle():void");
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185);
        } else {
            viewFindViewById = null;
        }
        this.maskView = viewFindViewById;
        setIsFromProductFlowStyle();
    }

    private final void initViews(View view) {
        int sameProductStyle;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g2n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g2m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.loadingView = (DoubleColorBallStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gz7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.backView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gz8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.closeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        RecyclerView recyclerView = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this.closeListener);
        View view2 = this.backView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backView");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this.closeListener);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        SameProductPageParams sameProductPageParams = this.sameProductPageParams;
        if (sameProductPageParams != null) {
            sameProductStyle = sameProductPageParams.getSameProductStyle();
        } else {
            sameProductStyle = 0;
        }
        SameProductListAdapter sameProductListAdapter = new SameProductListAdapter(this, recyclerView2, sameProductStyle);
        sameProductListAdapter.p = new ALambdaS838S0100000_7(this, 928);
        this.sameProductAdapter = sameProductListAdapter;
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.sameProductAdapter);
        SameProductPageParams sameProductPageParams2 = this.sameProductPageParams;
        if (sameProductPageParams2 != null && sameProductPageParams2.getSameProductStyle() == 2) {
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView4 = null;
            }
            recyclerView4.setLayoutManager(new AnchorV3GridLayoutManager());
            recyclerView4.addItemDecoration(new C291270BNa(12.0f, 0.0f, 12.0f, 9.0f, 10.0f, new SameProductListFragment$initViews$2$1(C291270BNa.g)));
        } else {
            SameProductPageParams sameProductPageParams3 = this.sameProductPageParams;
            if (sameProductPageParams3 != null && sameProductPageParams3.getSameProductStyle() == 1) {
                RecyclerView recyclerView5 = this.recyclerView;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView5 = null;
                }
                recyclerView5.setLayoutManager(new LinearLayoutManager(recyclerView5.getContext()));
                SameProductListAdapter sameProductListAdapter2 = this.sameProductAdapter;
                Intrinsics.checkNotNull(sameProductListAdapter2);
                recyclerView5.addItemDecoration(new C0DE4(sameProductListAdapter2, new InterfaceC339130DBc() { // from class: X.0DBb
                    public final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    public final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

                    @Override // X.InterfaceC339130DBc
                    public final void LIZ(Rect outRect, C0DE3 c0de3) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        if (c0de3 == null) {
                            return;
                        }
                        int i = c0de3.LIZJ;
                        if (i != 0) {
                            if (i != 1) {
                                int i2 = this.LIZ;
                                outRect.set(i2, 0, i2, this.LIZIZ);
                                return;
                            } else {
                                int i3 = this.LIZ;
                                outRect.set(i3, 0, i3, i3);
                                return;
                            }
                        }
                        int i4 = this.LIZ;
                        outRect.set(i4, 0, i4, 0);
                    }
                }));
            }
        }
        RecyclerView recyclerView6 = this.recyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView6;
        }
        recyclerView.addOnScrollListener(new ASListenerS3S0100000_7(this, 34));
    }

    @Override // com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        String mainProductRequestId;
        SameProductPageParams sameProductPageParams;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if ((obj instanceof SameProductPageParams) && (sameProductPageParams = (SameProductPageParams) obj) != null) {
            Context context = getContext();
            if (context != null) {
                C2043507sk c2043507sk = new C2043507sk();
                C2043507sk.LIZ(c2043507sk, "page_name", "product_flow_page");
                C2043507sk.LIZ(c2043507sk, "source_page", sameProductPageParams.getEnterFrom());
                C2043507sk.LIZ(c2043507sk, "ecom_entrance_form", sameProductPageParams.getEcomEntranceForm());
                C2043507sk.LIZ(c2043507sk, "author_id", sameProductPageParams.getAuthorId());
                C2043507sk.LIZ(c2043507sk, "group_id", sameProductPageParams.getVideoId());
                Integer followStatus = sameProductPageParams.getFollowStatus();
                if (followStatus != null) {
                    string = followStatus.toString();
                } else {
                    string = null;
                }
                C2043507sk.LIZ(c2043507sk, "follow_status", string);
                C2043507sk.LIZ(c2043507sk, "inflow_landing_page_type", "product_inflow_similar_tab");
                C2043507sk.LIZ(c2043507sk, "target_product_id", sameProductPageParams.getMainProductId());
                if (sameProductPageParams.isFromFlowGuessULike()) {
                    C2043507sk.LIZ(c2043507sk, "module_label", "guess_you_like_product");
                    C2043507sk.LIZ(c2043507sk, "from_product_module_label", "guess_you_like_product");
                }
                C2043507sk.LIZ(c2043507sk, "ecom_group_type", UGCMonitor.TYPE_VIDEO);
                C332270Cta.LIZ.getClass();
                Activity activityLIZ = C332270Cta.LIZ(context);
                Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((C0DBC) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C0DBC.class)).a = c2043507sk;
            }
            this.sameProductPageParams = sameProductPageParams;
            SameProductViewModel viewModel = getViewModel();
            viewModel.b = sameProductPageParams;
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(sameProductPageParams.getEntranceInfo());
            if (jSONObjectOrNull != null) {
                viewModel.k = jSONObjectOrNull.optString("ecom_scene_id");
            }
            getViewModel().Yk1();
            getViewModel().Zk1();
        }
        C339360DBz c339360DBz = new C339360DBz();
        c339360DBz.a = "same_product";
        c339360DBz.b = "SameProductListFragment";
        SameProductPageParams sameProductPageParams2 = this.sameProductPageParams;
        if (sameProductPageParams2 != null) {
            mainProductRequestId = sameProductPageParams2.getMainProductRequestId();
        } else {
            mainProductRequestId = null;
        }
        c339360DBz.c = mainProductRequestId;
        c339360DBz.post(null, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        initSubscribe();
    }
}
