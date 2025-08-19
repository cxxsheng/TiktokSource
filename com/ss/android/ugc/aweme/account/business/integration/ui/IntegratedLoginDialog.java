package com.ss.android.ugc.aweme.account.business.integration.ui;

import X.C0VCQ;
import X.C0VDR;
import X.C0VIR;
import X.C0VJ6;
import X.C1DE0;
import X.C2256591DDy;
import X.C798290VDc;
import X.C799930VJk;
import X.C803860VYn;
import X.C803870VYo;
import X.InterfaceC2256521DDr;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.experiment.IntegrateLoginDialogExp;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.account.utils.HubbleLoginUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class IntegratedLoginDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public static final C798290VDc Companion = new Object() { // from class: X.0VDc
    };
    public IntegratedLoginFragmentDelegate delegate;
    public final IntegratedLoginDialogFragment fragment;
    public IntegratedLoginViewModel viewModel;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return false;
    }

    public final IntegratedLoginFragmentDelegate getDelegate() {
        return this.delegate;
    }

    public final IntegratedLoginDialogFragment getFragment() {
        return this.fragment;
    }

    public final IntegratedLoginFragmentDelegate getIntegratedLoginFragmentDelegate() {
        return this.delegate;
    }

    public final IntegratedLoginViewModel getViewModel() {
        IntegratedLoginViewModel integratedLoginViewModel = this.viewModel;
        if (integratedLoginViewModel != null) {
            return integratedLoginViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(2.0f, 2.0f, 2.0f, 12.0f), null, false, false, false, false, false, false, 4091);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_integration_ui_IntegratedLoginDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Lazy lazy = IntegrateLoginDialogExp.LIZ;
        if (((Boolean) IntegrateLoginDialogExp.LIZIZ.getValue()).booleanValue() && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu))) != null) {
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(ScreenUtils.getScreenHeight(getContext()));
        }
    }

    private final void initLoginDialogCnf() {
        C803860VYn.LIZ(new C803870VYo(this, this.fragment.getArguments(), findViewById(R.id.root_view), findViewById(R.id.d0e), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), findViewById(R.id.v9__res_0x7f0a9185), new ALambdaS844S0100000_13(this, 67)));
    }

    public final C0VCQ getIntegratedViewList() {
        LinearLayout linearLayout;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxAvatar duxAvatar;
        DuxAccountActionButton duxAccountActionButton;
        DuxTextView duxTextView4;
        AccountPrivacyView accountPrivacyView;
        DuxTextView duxTextView5;
        View viewFindViewById = findViewById(R.id.root_view);
        if (viewFindViewById != null) {
            C799930VJk.LIZ.getClass();
            C799930VJk.LJI(viewFindViewById);
        }
        ConstraintLayout constraintLayout = null;
        if (viewFindViewById != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.d0e);
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.rpj);
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.title);
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.uvg);
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.user_name);
            duxAvatar = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.avatar);
            duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.p0__res_0x7f0a6a57);
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.ft__res_0x7f0a29e2);
            accountPrivacyView = (AccountPrivacyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.p1l);
            duxTextView5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.ehv);
        } else {
            linearLayout = null;
            duxTextView = null;
            duxTextView2 = null;
            duxTextView3 = null;
            duxAvatar = null;
            duxAccountActionButton = null;
            duxTextView4 = null;
            accountPrivacyView = null;
            duxTextView5 = null;
        }
        return new C0VCQ(constraintLayout, linearLayout, duxTextView, duxTextView2, duxTextView3, duxAvatar, duxAccountActionButton, duxTextView4, accountPrivacyView, duxTextView5);
    }

    public final void initView() {
        View viewFindViewById;
        TextView textView = (TextView) findViewById(R.id.title);
        if (textView != null) {
            textView.setText(C0VJ6.LIZ(this.fragment.getArguments()));
        }
        AccountHeaderView accountHeaderView = (AccountHeaderView) findViewById(R.id.header_view);
        if (accountHeaderView != null) {
            accountHeaderView.LIZIZ(this.fragment, LeftAreaType.UNKNOWN, RightAreaType.UNKNOWN);
        }
        float f = 8;
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate = new IntegratedLoginFragmentDelegate(this.fragment, getViewModel(), getIntegratedViewList(), new C0VDR(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0));
        this.delegate = integratedLoginFragmentDelegate;
        integratedLoginFragmentDelegate.LJI();
        View viewFindViewById2 = findViewById(R.id.root_view);
        if (viewFindViewById2 != null) {
            LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.d0e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.kkf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.bxw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            SmartImageView smartImageView2 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            AccountHeaderView accountHeaderView2 = (AccountHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.header_view);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.title);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.e88);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.p0__res_0x7f0a6a57);
            Bundle arguments = this.fragment.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            loginGuideThemeUiManager.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, smartImageView, smartImageView2, accountHeaderView2, textView2, textView3, duxAccountActionButton, arguments);
            Lazy lazy = HubbleLoginUtils.LIZ;
            IntegratedLoginDialogFragment integratedLoginDialogFragment = this.fragment;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById2, R.id.title);
            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            HubbleLoginUtils.LIZ(integratedLoginDialogFragment, "IntegratedLoginDialog");
        }
        IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate2 = this.delegate;
        if (integratedLoginFragmentDelegate2 != null && integratedLoginFragmentDelegate2.LJII() && (viewFindViewById = findViewById(R.id.e88)) != null) {
            ViewExtensionKt.LJFF(viewFindViewById);
        }
        View viewFindViewById3 = findViewById(R.id.root_view);
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById3, R.id._43f_res_0x7f0ac94a);
        }
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(viewFindViewById3, 43));
    }

    public final void setDelegate(IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate) {
        this.delegate = integratedLoginFragmentDelegate;
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    public final void setViewModel(IntegratedLoginViewModel integratedLoginViewModel) {
        Intrinsics.checkNotNullParameter(integratedLoginViewModel, "<set-?>");
        this.viewModel = integratedLoginViewModel;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_integration_ui_IntegratedLoginDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0388);
        setCanceledOnTouchOutside(true);
        setCancelable(false);
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(this, 7));
        }
        View viewFindViewById2 = findViewById(R.id.ehu);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(0);
        }
        setViewModel((IntegratedLoginViewModel) ViewModelProviders.of(this.fragment).get(IntegratedLoginViewModel.class));
        initView();
        initLoginDialogCnf();
        Window window = getWindow();
        if (window != null) {
            C799930VJk.LIZ.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedLoginDialog(IntegratedLoginDialogFragment fragment, Context context) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        this.fragment = fragment;
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        DouyinOpenViewModel douyinOpenViewModel;
        if (i == 100 && (douyinOpenViewModel = getViewModel().d) != null && !douyinOpenViewModel.c) {
            douyinOpenViewModel.d.setValue(Boolean.FALSE);
        }
        C0VIR.LIZIZ(i, i2, intent);
    }
}
