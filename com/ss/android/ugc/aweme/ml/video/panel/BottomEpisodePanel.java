package com.ss.android.ugc.aweme.ml.video.panel;

import X.C0XIO;
import X.C0XIR;
import X.C1688940twX;
import X.C850500XHx;
import Y.AObjectS158S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.ml.video.panel.uimodule.EpisodePanelRootModule;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Deprecated(message = "BottomSheetDialog 下拉，backPress，cancel 会销毁View，面板弹出渲染卡顿，使用BottomEpisodePanelV2")
/* loaded from: classes14.dex */
public final class BottomEpisodePanel extends BottomSheetDialogFragment implements QViewModelOwner {
    public static final C0XIO Companion = new Object() { // from class: X.0XIO
    };
    public C1688940twX heightChangeListener;
    public VideoItemParams videoItemParams;
    public final QUIManager rootUIManager = new QUIManager();
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public final Observer<String> closeObserver = new AObjectS158S0100000_20(this, 64);
    public final ViewModelProvider.Factory factory = new ViewModelProvider.NewInstanceFactory();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return this.factory;
    }

    private final C850500XHx getVm() {
        return (C850500XHx) this.vm$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        this.rootUIManager.unbind(EpisodePanelRootModule.class);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogBehavior();
        C1688940twX c1688940twX = this.heightChangeListener;
        if (c1688940twX != null) {
            c1688940twX.LIZJ(null, true);
        }
    }

    private final void initDialogBehavior() {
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
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = (ViewPagerBottomSheetBehavior) behavior;
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootUIManager.rootView(), R.id.viewpager);
        viewPagerBottomSheetBehavior.getClass();
        viewPager.addOnPageChangeListener(new C0XIR(viewPager, viewPagerBottomSheetBehavior));
        Intrinsics.checkNotNullExpressionValue(requireContext(), "requireContext(...)");
        int iLIZIZ = (int) (DuxUnitExtensionKt.LIZIZ(r1) * 0.65f);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iLIZIZ;
        viewPagerBottomSheetBehavior.setPeekHeight(iLIZIZ);
        viewPagerBottomSheetBehavior.LJFF(this.heightChangeListener);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1204b5);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new ViewPagerBottomSheetDialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.ml.video.panel.BottomEpisodePanel.onCreateDialog.1
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void onCreate(Bundle bundle2) {
                super.onCreate(bundle2);
                Window window = getWindow();
                if (window != null) {
                    window.setStatusBarColor(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                }
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Aweme aweme = getVm().b;
        C1688940twX c1688940twX = this.heightChangeListener;
        if (c1688940twX != null) {
            c1688940twX.LIZJ(new ALambdaS904S0100000_20(aweme, 258), false);
        }
    }

    public final void init(EpisodePanelEnterParams episodePanelEnterParams, VideoItemParams videoItemParams) {
        if (videoItemParams != null && episodePanelEnterParams != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("enter_params", episodePanelEnterParams);
            setArguments(bundle);
            this.heightChangeListener = new C1688940twX(videoItemParams, null);
            this.videoItemParams = videoItemParams;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        EpisodePanelEnterParams episodePanelEnterParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getVm().g.observe(this, this.closeObserver);
        Bundle arguments = getArguments();
        if (arguments != null && (episodePanelEnterParams = (EpisodePanelEnterParams) arguments.getParcelable("enter_params")) != null) {
            this.rootUIManager.bind(EpisodePanelRootModule.class, episodePanelEnterParams);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.rootUIManager;
        EpisodePanelRootModule episodePanelRootModule = new EpisodePanelRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(episodePanelRootModule, contextRequireContext, this);
        return this.rootUIManager.rootView();
    }
}
