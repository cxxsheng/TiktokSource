package com.ss.android.ugc.aweme.hotspot.channeldialog.view;

import X.C1319380kKT;
import X.C1319610kKq;
import X.C1320070kLa;
import X.C14HE;
import X.C917803bZ;
import X.C920003bv;
import X.InterfaceC1319930kLM;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotSingleChannelDialog extends BottomSheetDialogFragment {
    public static final C1319380kKT Companion = new Object() { // from class: X.0kKT
    };
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 311));
    public final Lazy mainViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 313));
    public final Lazy fopViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 312));
    public final Lazy stateViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 314));

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setPeekHeight();
    }

    @JvmStatic
    public static final HotSpotSingleChannelDialog createHotSpotSingleChannelDialog() {
        Companion.getClass();
        return new HotSpotSingleChannelDialog();
    }

    private final C1320070kLa getFopViewModel() {
        return (C1320070kLa) this.fopViewModel$delegate.getValue();
    }

    public final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    public final HotSpotMainViewModel getMainViewModel() {
        return (HotSpotMainViewModel) this.mainViewModel$delegate.getValue();
    }

    public final C1319610kKq getStateViewModel() {
        return (C1319610kKq) this.stateViewModel$delegate.getValue();
    }

    private final double calculateDialogHeight() {
        double d;
        double d2;
        int iLIZ = C917803bZ.LIZ(getContext());
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            d = iLIZ;
            d2 = 0.843d;
        } else {
            d = iLIZ;
            d2 = 0.835d;
        }
        return d * d2;
    }

    private final void initData() {
        getMainViewModel().k.observe(this, new AObjectS165S0100000_28(this, 59));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed()) {
            DialogShowingManager dialogShowingManager = getDialogShowingManager();
            if (dialogShowingManager != null) {
                dialogShowingManager.setHotSpotDialogShowing(false);
            }
            getStateViewModel().Yk1(false);
        }
    }

    private final void initFragment() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("HotSpotSingleChannelDialog");
        if (fragmentFindFragmentByTag == null) {
            HotSpotBoardTabStruct hotSpotBoardTabStruct = new HotSpotBoardTabStruct();
            hotSpotBoardTabStruct.setMBoardType(getMainViewModel().bl1().getBoardType());
            hotSpotBoardTabStruct.setMBoardSubType(getMainViewModel().bl1().getBoardSubType());
            fragmentFindFragmentByTag = new HotSpotChannelFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("HotSpotBoardTabStruct", hotSpotBoardTabStruct);
            fragmentFindFragmentByTag.setArguments(bundle);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.kve, fragmentFindFragmentByTag, "HotSpotSingleChannelDialog");
        fragmentTransactionBeginTransaction.commit();
    }

    private final void setPeekHeight() {
        Object parent;
        CoordinatorLayout.LayoutParams layoutParams;
        View view;
        View view2 = getView();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if (!(layoutParams2 instanceof CoordinatorLayout.LayoutParams) || (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) == null || !(layoutParams.getBehavior() instanceof ViewPagerBottomSheetBehavior)) {
            return;
        }
        CoordinatorLayout.Behavior behavior = layoutParams.getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior<android.view.View>");
        int iCalculateDialogHeight = (int) calculateDialogHeight();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iCalculateDialogHeight;
        ((ViewPagerBottomSheetBehavior) behavior).setPeekHeight(iCalculateDialogHeight);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12091a);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        ViewPagerBottomSheetDialog viewPagerBottomSheetDialog = new ViewPagerBottomSheetDialog(requireContext(), getTheme());
        viewPagerBottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kKS
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.getStateViewModel().Yk1(true);
                DialogShowingManager dialogShowingManager = this.a.getDialogShowingManager();
                if (dialogShowingManager != null) {
                    dialogShowingManager.setHotSpotDialogShowing(true);
                }
            }
        });
        return viewPagerBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initFragment();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yrx);
        String str2 = HotSpotUtils.LIZ;
        textView.setTypeface(HotSpotUtils.LIZIZ(textView.getContext()));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.saf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2331));
        }
        InterfaceC1319930kLM interfaceC1319930kLM = getMainViewModel().A;
        if (interfaceC1319930kLM != null) {
            interfaceC1319930kLM.LJIIL();
            str = "相关热点";
        } else {
            str = "抖音热榜";
        }
        textView.setText(str);
        InterfaceC1319930kLM interfaceC1319930kLM2 = getMainViewModel().A;
        if (interfaceC1319930kLM2 == null || (strLJIIIIZZ = interfaceC1319930kLM2.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        textView2.setText(strLJIIIIZZ);
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1608, viewGroup, false);
    }
}
