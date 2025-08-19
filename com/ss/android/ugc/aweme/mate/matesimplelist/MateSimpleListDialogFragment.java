package com.ss.android.ugc.aweme.mate.matesimplelist;

import X.C05RT;
import X.C0BM3;
import X.C0FFD;
import X.C0FFE;
import X.C19375110kM;
import X.C375070EgQ;
import X.C383280Etf;
import X.C560290LrU;
import X.C850140XGn;
import X.C853520XTn;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.mate.MateSimpleListConfig;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListOtherVM;
import com.ss.android.ugc.aweme.mate.matesimplelist.ui.holder.AddMateBannerItemHolder;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class MateSimpleListDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C0FFE Companion = new Object() { // from class: X.0FFE
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/matesimplelist/MateSimpleListDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MateSimpleListDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207e3);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int screenHeight;
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setWindowAnimations(R.style.__res_0x7f1207e1);
            }
            if (getResources().getConfiguration().orientation == 2) {
                screenHeight = ScreenUtils.getScreenWidth(getActivity());
            } else {
                screenHeight = ScreenUtils.getScreenHeight(getActivity());
            }
            double navigationBarHeight = ((screenHeight - ScreenUtils.getNavigationBarHeight(getActivity())) - ScreenUtils.getStatusBarHeight()) * 0.73d;
            View view2 = getView();
            CoordinatorLayout.Behavior behavior = null;
            if (view2 != null) {
                parent = view2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    behavior = layoutParams2.getBehavior();
                }
            } else {
                layoutParams2 = null;
            }
            if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
                bottomSheetBehavior.setPeekHeight((int) navigationBarHeight);
                bottomSheetBehavior.setHideable(true);
            }
            if (layoutParams2 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) navigationBarHeight;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        MateSimpleListConfig mateSimpleListConfig;
        DmtStatusView dmtStatusView;
        MutableLiveData<Unit> mutableLiveData;
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i57);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0FFD c0ffd = new C0FFD(context, this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("mate_simple_list_config");
        } else {
            serializable = null;
        }
        if (serializable instanceof MateSimpleListConfig) {
            mateSimpleListConfig = (MateSimpleListConfig) serializable;
        } else {
            mateSimpleListConfig = null;
        }
        if (mateSimpleListConfig == null) {
            mateSimpleListConfig = new MateSimpleListConfig();
        }
        MateSimpleListModule mateSimpleListModule = new MateSimpleListModule(c0ffd, mateSimpleListConfig);
        if (viewGroup != null) {
            View viewInflate = View.inflate(viewGroup.getContext(), R.layout.__res_0x7f0d1342, viewGroup);
            mateSimpleListModule.e = viewGroup;
            Intrinsics.checkNotNull(viewInflate);
            mateSimpleListModule.LIZ().bl1(mateSimpleListModule.c);
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vf2);
            mateSimpleListModule.d = recyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(mateSimpleListModule.a.LIZ));
                recyclerView.addItemDecoration(new C0BM3(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1));
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                    simpleItemAnimator.setSupportsChangeAnimations(false);
                }
                recyclerView.setItemAnimator(null);
            }
            C05RT c05rt = new C05RT(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mateSimpleListModule.a.LIZ, R.color.__res_0x7f0600f2), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 79, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            c05rt.g = new ALambdaS892S0100000_8(mateSimpleListModule, 339);
            RecyclerView recyclerView2 = mateSimpleListModule.d;
            if (recyclerView2 != null) {
                recyclerView2.addItemDecoration(c05rt);
            }
            EzListAdapter ezListAdapter = (EzListAdapter) mateSimpleListModule.j.getValue();
            ezListAdapter.getTypePool().getRealPool().register(C375070EgQ.class, C19375110kM.class, null);
            ezListAdapter.getTypePool().getRealPool().register(C850140XGn.class, AddMateBannerItemHolder.class, null);
            ezListAdapter.observeViewModel(mateSimpleListModule.LIZ());
            RecyclerView recyclerView3 = mateSimpleListModule.d;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter(ezListAdapter);
            }
            View view2 = mateSimpleListModule.e;
            if (view2 != null) {
                dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ql0);
            } else {
                dmtStatusView = null;
            }
            mateSimpleListModule.f = dmtStatusView;
            FrameLayout frameLayout = new FrameLayout(mateSimpleListModule.a.LIZ);
            View.inflate(mateSimpleListModule.a.LIZ, R.layout.__res_0x7f0d133f, frameLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(mateSimpleListModule.a.LIZ);
            builderCreateDefaultBuilder.setEmptyView(frameLayout);
            builderCreateDefaultBuilder.setErrorView(C560290LrU.LIZ(mateSimpleListModule.a.LIZ, new ALambdaS839S0100000_8(mateSimpleListModule, 378)));
            DmtStatusView dmtStatusView2 = mateSimpleListModule.f;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            }
            BuildersKt__Builders_commonKt.launch$default(mateSimpleListModule.h, null, null, new MateSimpleListModule$initObserver$1(mateSimpleListModule, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(mateSimpleListModule.h, null, null, new MateSimpleListModule$initObserver$2(mateSimpleListModule, null), 3, null);
            if (!mateSimpleListModule.b.getShowAddMateBanner()) {
                MateListUtils.LJI("mate_simple_list", "skip init banner, config disable");
            } else {
                MateSimpleListOtherVM mateSimpleListOtherVM = (MateSimpleListOtherVM) mateSimpleListModule.i.getValue();
                if (mateSimpleListOtherVM != null && (mutableLiveData = mateSimpleListOtherVM.b) != null) {
                    mutableLiveData.observe(mateSimpleListModule.c, new C383280Etf(new ALambdaS892S0100000_8(mateSimpleListModule, 338)));
                }
                BuildersKt__Builders_commonKt.launch$default(mateSimpleListModule.h, null, null, new MateSimpleListModule$initBanner$2(mateSimpleListModule, null), 3, null);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", mateSimpleListModule.b.getEnterFrom());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListModule", "com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListModule", "initData", "()V", "0");
            mateSimpleListModule.LIZ().fl1("init");
            MateSimpleListOtherVM mateSimpleListOtherVM2 = (MateSimpleListOtherVM) mateSimpleListModule.i.getValue();
            if (mateSimpleListOtherVM2 != null) {
                mateSimpleListOtherVM2.c = mateSimpleListModule.b.getEnterFrom();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d133e, viewGroup, false);
    }
}
