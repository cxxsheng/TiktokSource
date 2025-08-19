package com.ss.android.ugc.aweme.im.business.typingsettingpage;

import X.C1723440uqB;
import X.C1737070vCA;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1DEC;
import X.C1DED;
import X.C555440Ljf;
import X.C568800MCl;
import X.InterfaceC559030LpS;
import X.InterfaceC581420MkT;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.typingsettingpage.UserTypingPrivacyDialogFragment;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class UserTypingPrivacyDialogFragment extends BottomSheetDialogFragment implements IMPadComponent, SceneInterface {
    public static final C1737070vCA Companion = new C1737070vCA();
    public ImageView closeBtn;
    public DmtTextView contentTv;
    public Object handle;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public boolean mCallCancel;
    public final Lazy mEnterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 350));
    public CommonItemView privacyBtn;
    public Function1<? super Boolean, Unit> successCallback;
    public DmtTextView titleTv;

    @JvmStatic
    public static final void showWithEnterFrom(FragmentManager fragmentManager, String str, Function1<? super Boolean, Unit> function1) {
        Companion.getClass();
        C1737070vCA.LIZ(fragmentManager, str, function1);
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public UserTypingPrivacyDialogFragment getPointer() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/typingsettingpage/UserTypingPrivacyDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "UserTypingPrivacyDialogFragment";
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    public final Function1<Boolean, Unit> getSuccessCallback() {
        return this.successCallback;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadDialogAdapter;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    private final String getMEnterFrom() {
        return (String) this.mEnterFrom$delegate.getValue();
    }

    private final void setBottomSheetCallback() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0k9u
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.typingsettingpage.use34", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(0, new C1DED(2.0f, 2.0f, 2.0f, 0.0f), false, 1019);
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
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
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2529));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        if (!this.mCallCancel) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.typingsettingpage.use34", "osto", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior;
        View view2;
        super.onStart();
        setBottomSheetCallback();
        View view3 = getView();
        Object parent = null;
        if (view3 != null) {
            parent = view3.getParent();
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view2.setBackgroundColor(0);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getPad().isPad() && (bottomSheetBehavior = getBottomSheetBehavior()) != null) {
            bottomSheetBehavior.setState(3);
        }
        if (!platformAbility.getPad().LJI() && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0jul
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.__res_0x7f12091f);
                    }
                }
            }, 50L);
        }
    }

    public final void registerSuccessCallback(Function1<? super Boolean, Unit> function1) {
        this.successCallback = function1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    public final void setSuccessCallback(Function1<? super Boolean, Unit> function1) {
        this.successCallback = function1;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public final void logClickEvent(boolean z) {
        String str;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("status", str);
        C1866710yZG.LJFF("click_push_typing_setting", c1849320y7D.builder());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        setStyle(1, platformAbility.getPad().LJIIIIZZ(R.style.__res_0x7f12089a, true));
        platformAbility.getPad().LJIIL(this);
    }

    public final void onPrivacySwitchClick(String str) {
        CommonItemView commonItemView = this.privacyBtn;
        final int i = 0;
        if (commonItemView != null && commonItemView.LJIIIZ()) {
            i = 1;
        }
        CommonNetApiUtil.LJI("disable_im_typing_push", i, new InterfaceC581420MkT() { // from class: X.0y4m
            @Override // X.InterfaceC581420MkT
            public final void onSuccess() {
                boolean z;
                IMLog.LIZIZ("UserTypingPrivacyDialogFragment", "privacy setting change success");
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = C1723440uqB.LIZ;
                C1754050vdY.LJ().LIZ.storeBoolean("enable_typing_by_privacy", z);
                C1723440uqB.LIZ = z;
                Function1<Boolean, Unit> successCallback = this.getSuccessCallback();
                if (successCallback != null) {
                    successCallback.invoke(Boolean.valueOf(z));
                }
                this.logClickEvent(z);
                CommonItemView commonItemView2 = this.privacyBtn;
                if (commonItemView2 != null) {
                    commonItemView2.setChecked(z);
                }
            }

            @Override // X.InterfaceC581420MkT
            public final void onFailed(Exception exc) {
                if (this.getContext() != null) {
                    UserTypingPrivacyDialogFragment userTypingPrivacyDialogFragment = this;
                    C1745020vOz.LJIIIIZZ(userTypingPrivacyDialogFragment.getContext(), userTypingPrivacyDialogFragment.getString(R.string.__res_0x7f114664), 0, 12);
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0y4n
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kJ0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    private final void initView(View view) throws Resources.NotFoundException {
        DmtSettingSwitch dmtSettingSwitch;
        Resources resources;
        String string;
        CommonItemView commonItemView;
        String string2;
        DmtTextView dmtTextView;
        String string3;
        DmtTextView dmtTextView2;
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        boolean z = true;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setSkipCollapsed(true);
        }
        this.contentTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3qa_res_0x7f0ac0f0);
        this.titleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3qc_res_0x7f0ac0f2);
        this.closeBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3p__res_0x7f0ac0ef);
        this.privacyBtn = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uoj);
        Context context = getContext();
        ColorStateList colorStateList = null;
        if (context != null && (string3 = context.getString(R.string.__res_0x7f11132f)) != null && string3.length() > 0 && (dmtTextView2 = this.titleTv) != null) {
            dmtTextView2.setText(string3);
        }
        Context context2 = getContext();
        if (context2 != null && (string2 = context2.getString(R.string.__res_0x7f11132d)) != null && string2.length() > 0 && (dmtTextView = this.contentTv) != null) {
            dmtTextView.setText(string2);
        }
        Context context3 = getContext();
        if (context3 != null && (string = context3.getString(R.string.__res_0x7f11132e)) != null && string.length() > 0 && (commonItemView = this.privacyBtn) != null) {
            commonItemView.setLeftText(string);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.otb).setVisibility(0);
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2527));
        }
        CommonItemView commonItemView2 = this.privacyBtn;
        if (commonItemView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, new ACListenerS40S0100000_2(this, 2528));
        }
        if (!C1723440uqB.LIZ || !C568800MCl.LJ()) {
            z = false;
        }
        CommonItemView commonItemView3 = this.privacyBtn;
        if (commonItemView3 != null) {
            commonItemView3.setChecked(z);
        }
        CommonItemView commonItemView4 = this.privacyBtn;
        if (commonItemView4 != null && (dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonItemView4, R.id.zli)) != null) {
            Context context4 = getContext();
            if (context4 != null && (resources = context4.getResources()) != null) {
                colorStateList = resources.getColorStateList(R.color.__res_0x7f0607ee);
            }
            dmtSettingSwitch.setTrackTintList(colorStateList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setStyle(1, PlatformAbility.LIZIZ.getPad().LJIIIIZZ(R.style.__res_0x7f12089a, true));
        initView(view);
    }

    private final void loadUserAvatar(AutoRTLImageView autoRTLImageView, UrlModel urlModel) {
        if (autoRTLImageView == null) {
            return;
        }
        if (urlModel == null) {
            autoRTLImageView.setImageResource(R.drawable.im_ic_img_signin_defaultavatar);
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(autoRTLImageView);
        c555440Ljf.LIZ("cause_UserTypingPrivacyDialogFragment");
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(context, R.drawable.im_ic_img_signin_defaultavatar);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(true);
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17b8, viewGroup, false);
    }
}
