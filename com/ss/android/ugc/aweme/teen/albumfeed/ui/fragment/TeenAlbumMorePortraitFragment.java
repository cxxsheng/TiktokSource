package com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment;

import X.C1306420jzZ;
import X.C1307660k1Z;
import X.C1311780k8D;
import X.C1311970k8W;
import X.C2374809Cd;
import Y.ACListenerS42S0100000_4;
import Y.ADListenerS712S0100000_28;
import Y.AObjectS83S0200000_28;
import Y.ASListenerS1S0000000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumMorePortraitFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.widget.FixedStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumTailFragmentVM;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumMorePortraitFragment extends SafeBottomDialogFragment {
    public static final C1311780k8D Companion = new Object() { // from class: X.0k8D
    };
    public static String closeType = "click_video_detail";
    public C1307660k1Z adapter;
    public final TeenAlbumInfo albumInfo;
    public final HashMap<String, String> extraMob;
    public View footerShadow;
    public final int handleBarHeight;
    public Integer lastOrientation;
    public Function0<Unit> mDismissCallback;
    public int parentHeight;
    public RecyclerView recyclerView;
    public DmtStatusView statusView;
    public TeenAlbumTailFragmentVM tailAlbumListViewModel;
    public final int titleHeight;
    public DmtTextView tvTitle;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/albumfeed/ui/fragment/TeenAlbumMorePortraitFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenAlbumMorePortraitFragment";
    }

    public TeenAlbumMorePortraitFragment() {
        this(0, null, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        unlockRotation();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("album_tail_panel_show");
    }

    private final void lockRotation() {
        Integer numValueOf;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
        } else {
            numValueOf = null;
        }
        this.lastOrientation = numValueOf;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity2, 14);
        }
    }

    private final void unlockRotation() {
        Integer num = this.lastOrientation;
        if (num != null) {
            int iIntValue = num.intValue();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, iIntValue);
            }
        }
    }

    public final void showEmpty() {
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.tvTitle;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
    }

    public final void showError() {
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.tvTitle;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
    }

    public final void showLoadingView() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(new TeenAlbumInfo("", "", null, null, null, null, 0, null, 0, 0, null, 0, null, null));
            i++;
        } while (i < 10);
        setData(arrayList, false);
    }

    private final void initViewModel() {
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof TeenAmeBaseFragment) && parentFragment != null) {
            TeenAlbumTailFragmentVM teenAlbumTailFragmentVM = (TeenAlbumTailFragmentVM) new ViewModelProvider(parentFragment, new C2374809Cd()).get(TeenAlbumTailFragmentVM.class);
            teenAlbumTailFragmentVM.b.observe(this, new AObjectS83S0200000_28(teenAlbumTailFragmentVM, this, 24));
            List<TeenAlbumInfo> value = teenAlbumTailFragmentVM.a.getValue();
            if (value != null) {
                setData(CollectionsKt___CollectionsKt.filterNotNull(value), true);
            } else {
                showLoadingView();
                teenAlbumTailFragmentVM.Yk1(this.albumInfo, null, null);
            }
            this.tailAlbumListViewModel = teenAlbumTailFragmentVM;
        }
    }

    private final void setDialogBehavior() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0k8C
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        TeenAlbumMorePortraitFragment.Companion.getClass();
                        TeenAlbumMorePortraitFragment.closeType = "click_back";
                        return false;
                    }
                    return false;
                }
            });
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog2, new ADListenerS712S0100000_28(this, 21));
        }
        setDialogNoDim();
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setPeekHeight((int) (this.parentHeight * 0.75d));
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumMorePortraitFragment$setDialogBehavior$3$1$1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View view, float f) {
                    final float f2;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (f > 0.95d) {
                        f2 = 0.0f;
                    } else {
                        f2 = 1 - f;
                    }
                    DmtTextView dmtTextView = this.LIZ.tvTitle;
                    if (dmtTextView != null) {
                        dmtTextView.setAlpha(f2);
                    }
                    final TeenAlbumMorePortraitFragment teenAlbumMorePortraitFragment = this.LIZ;
                    DmtTextView dmtTextView2 = teenAlbumMorePortraitFragment.tvTitle;
                    if (dmtTextView2 != null) {
                        UiExtKt.LIZLLL(dmtTextView2, new Function1<ViewGroup.LayoutParams, Unit>() { // from class: com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumMorePortraitFragment$setDialogBehavior$3$1$1$onSlide$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup.LayoutParams layoutParams) {
                                ViewGroup.LayoutParams configLayoutParams = layoutParams;
                                Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
                                configLayoutParams.height = ((int) (teenAlbumMorePortraitFragment.titleHeight * f2)) + 1;
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View view, int i) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (5 == i) {
                        TeenAlbumMorePortraitFragment.Companion.getClass();
                        TeenAlbumMorePortraitFragment.closeType = "drag";
                        this.LIZ.dismiss();
                        Function0<Unit> function0 = this.LIZ.mDismissCallback;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        C1306420jzZ.LJI(TeenAlbumMorePortraitFragment.closeType, false);
                        return;
                    }
                    if (3 != i) {
                        return;
                    }
                    bottomSheetBehaviorFrom.setSkipCollapsed(true);
                }
            });
        }
    }

    public final void setOnDismissCallback(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.mDismissCallback = block;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        lockRotation();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
        setDialogBehavior();
    }

    private final void initStatusView(DmtStatusView dmtStatusView) {
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d3627, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z5__res_0x7f0aaa2b), new ACListenerS42S0100000_4(this, 536));
        View viewInflate2 = getLayoutInflater().inflate(R.layout.__res_0x7f0d3626, (ViewGroup) null);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setEmptyView(viewInflate2);
        builderCreateDefaultBuilder.setErrorView(viewInflate);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
    }

    private final void initView(View view) {
        this.tvTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6h);
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6i);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6f);
        this.footerShadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6g);
        C1307660k1Z c1307660k1Z = new C1307660k1Z(null, this.extraMob, false);
        c1307660k1Z.z = new ALambdaS851S0100000_20(this, 804);
        c1307660k1Z.A = new ALambdaS912S0100000_28(this, 394);
        this.adapter = c1307660k1Z;
        FixedStaggeredGridLayoutManager fixedStaggeredGridLayoutManager = new FixedStaggeredGridLayoutManager();
        fixedStaggeredGridLayoutManager.setGapStrategy(0);
        final int iLIZIZ = TagFlowLayout.LIZIZ(getContext(), 4.0f);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(fixedStaggeredGridLayoutManager);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08kK
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int i = iLIZIZ;
                    outRect.set(i, 0, i, i * 2);
                }
            });
        }
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS1S0000000_4(1));
        }
        UiExtKt.LIZLLL(this.statusView, new ALambdaS912S0100000_28(this, 395));
        UiExtKt.LIZLLL(this.recyclerView, new ALambdaS912S0100000_28(this, 396));
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            initStatusView(dmtStatusView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initViewModel();
        closeType = "click_video_detail";
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LIZ("album_tail_panel_show");
    }

    public final void setData(List<TeenAlbumInfo> list, boolean z) {
        int i;
        int statusBarHeight;
        FixedStaggeredGridLayoutManager fixedStaggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(list, "list");
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        DmtTextView dmtTextView = this.tvTitle;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if ((layoutManager instanceof FixedStaggeredGridLayoutManager) && (fixedStaggeredGridLayoutManager = (FixedStaggeredGridLayoutManager) layoutManager) != null) {
            fixedStaggeredGridLayoutManager.a = z;
        }
        if (z) {
            i = this.parentHeight - this.handleBarHeight;
            statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        } else {
            i = ((int) (this.parentHeight * 0.75d)) - this.handleBarHeight;
            statusBarHeight = this.titleHeight;
        }
        UiExtKt.LIZLLL(this.recyclerView, new ALambdaS42S0001000_28(i - statusBarHeight, 2));
        C1307660k1Z c1307660k1Z = this.adapter;
        if (c1307660k1Z != null) {
            c1307660k1Z.y.clear();
            c1307660k1Z.y.addAll(CollectionsKt___CollectionsKt.filterNotNull(list));
            c1307660k1Z.notifyDataSetChanged();
        }
        C1307660k1Z c1307660k1Z2 = this.adapter;
        if (c1307660k1Z2 != null) {
            c1307660k1Z2.LLLLLLLLLL();
        }
    }

    public TeenAlbumMorePortraitFragment(int i, TeenAlbumInfo teenAlbumInfo, HashMap<String, String> map) {
        this.parentHeight = i;
        this.albumInfo = teenAlbumInfo;
        this.extraMob = map;
        this.titleHeight = UnitUtils.dp2px(30);
        this.handleBarHeight = UnitUtils.dp2px(24);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.parentHeight == 0) {
            this.parentHeight = ScreenUtils.getScreenHeight(getContext());
        }
        return View.inflate(getContext(), R.layout.__res_0x7f0d3625, viewGroup);
    }
}
