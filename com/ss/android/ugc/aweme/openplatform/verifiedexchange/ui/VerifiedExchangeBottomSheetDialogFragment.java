package com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui;

import X.C0LJU;
import X.C1378405Kx;
import X.C1378505Ky;
import X.C20606615dV;
import X.C20606915dY;
import X.InterfaceC20606715dW;
import X.InterfaceC20607915di;
import X.InterfaceC286590B5a;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthOperationView;
import com.ss.android.ugc.aweme.openplatform.ui.AuthShowInfoFragment;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model.VerifiedExchangeModel;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.fragment.VerifiedExchangeBFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class VerifiedExchangeBottomSheetDialogFragment extends DialogFragment implements SceneInterface {
    public static final C0LJU Companion = new Object() { // from class: X.0LJU
    };
    public boolean agreementChecked;
    public AppCompatImageView cancelBtn;
    public VerifiedExchangeModel.VerifiedExchangeData dataModel;
    public FrameLayout fl;
    public InterfaceC286590B5a listener;
    public AuthOperationView operationView;
    public int pageIndex;
    public String clientKey = "";
    public String clientName = "";
    public String clientType = "";
    public String clientAppType = "";
    public boolean dismissKey = true;
    public boolean isOrientationPortrait = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/verifiedexchange/ui/VerifiedExchangeBottomSheetDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VerifiedExchangeBottomSheetDialogFragment";
    }

    public final boolean getAgreementChecked() {
        return this.agreementChecked;
    }

    public final AppCompatImageView getCancelBtn() {
        return this.cancelBtn;
    }

    public final String getClientAppType() {
        return this.clientAppType;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final String getClientType() {
        return this.clientType;
    }

    public final VerifiedExchangeModel.VerifiedExchangeData getDataModel() {
        return this.dataModel;
    }

    public final boolean getDismissKey() {
        return this.dismissKey;
    }

    public final FrameLayout getFl() {
        return this.fl;
    }

    public final InterfaceC286590B5a getListener() {
        return this.listener;
    }

    public final AuthOperationView getOperationView() {
        return this.operationView;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final boolean isOrientationPortrait() {
        return this.isOrientationPortrait;
    }

    public final void reset() {
        this.pageIndex = 0;
        this.agreementChecked = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        Intrinsics.checkNotNull(window);
        ViewGroup.LayoutParams layoutParams = null;
        window.setBackgroundDrawable(null);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 512);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
        if (this.isOrientationPortrait) {
            View view = getView();
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f084ad2);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.bottom_dialog_anim);
            FrameLayout frameLayout = this.fl;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ConstraintLayout.LayoutParams(-1, -2));
            }
            AuthOperationView authOperationView = this.operationView;
            if (authOperationView != null) {
                layoutParams = authOperationView.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = R.id.slp;
            return;
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f084ad3);
        }
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.gravity = 8388613;
        attributes2.width = MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(Float.valueOf(375.0f)));
        attributes2.height = -1;
        window.setAttributes(attributes2);
        window.setWindowAnimations(R.style.__res_0x7f120a86);
        FrameLayout frameLayout2 = this.fl;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ConstraintLayout.LayoutParams(-1, 0));
        }
        AuthOperationView authOperationView2 = this.operationView;
        if (authOperationView2 != null) {
            layoutParams = authOperationView2.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = -1;
    }

    public final void setAgreementChecked(boolean z) {
        this.agreementChecked = z;
    }

    public final void setCancelBtn(AppCompatImageView appCompatImageView) {
        this.cancelBtn = appCompatImageView;
    }

    public final void setDataModel(VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData) {
        this.dataModel = verifiedExchangeData;
    }

    public final void setDismissKey(boolean z) {
        this.dismissKey = z;
    }

    public final void setFl(FrameLayout frameLayout) {
        this.fl = frameLayout;
    }

    public final void setListener(InterfaceC286590B5a interfaceC286590B5a) {
        this.listener = interfaceC286590B5a;
    }

    public final void setOperationView(AuthOperationView authOperationView) {
        this.operationView = authOperationView;
    }

    public final void setOrientationPortrait(boolean z) {
        this.isOrientationPortrait = z;
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setClientAppType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientAppType = str;
    }

    public final void setClientKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientKey = str;
    }

    public final void setClientName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientName = str;
    }

    public final void setClientType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientType = str;
    }

    private final int dp2px(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.dismissKey) {
            mobPopupClick(String.valueOf(this.pageIndex), "blank");
            InterfaceC286590B5a interfaceC286590B5a = this.listener;
            if (interfaceC286590B5a != null) {
                interfaceC286590B5a.onCancel();
            }
            reset();
        } else {
            this.dismissKey = true;
        }
        super.onDismiss(dialog);
    }

    public final void showAuthInfoDialog(int i) {
        AuthShowInfoFragment authShowInfoFragmentLIZ = C1378405Kx.LIZ(i, !this.isOrientationPortrait, new ALambdaS926S0100000_42(this, 348));
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.slp, authShowInfoFragmentLIZ, "AuthManagerDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void mobPopupShow(String popupType) {
        String str;
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_method", "inside");
        eventMapBuilderNewBuilder.appendParam("client_key", this.clientKey);
        eventMapBuilderNewBuilder.appendParam("client_name", this.clientName);
        eventMapBuilderNewBuilder.appendParam("client_type", this.clientType);
        eventMapBuilderNewBuilder.appendParam("client_app_type", this.clientAppType);
        if (this.isOrientationPortrait) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        eventMapBuilderNewBuilder.appendParam("screen_type", str);
        eventMapBuilderNewBuilder.appendParam("popup_type", popupType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_auth_realinfo_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment", "com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment", "mobPopupShow", "(Ljava/lang/String;)V", "0");
    }

    public final void showPage(int i) {
        DuxButton authConfirmButton;
        DuxButton authConfirmButton2;
        DuxButton authRefuseButton;
        DuxButton authConfirmButton3;
        DuxButton authConfirmButton4;
        DuxButton authRefuseButton2;
        DuxButton authConfirmButton5;
        DuxButton authConfirmButton6;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        reset();
                        this.dismissKey = false;
                        dismiss();
                        AuthOperationView authOperationView = this.operationView;
                        if (authOperationView != null && (authConfirmButton6 = authOperationView.getAuthConfirmButton()) != null) {
                            authConfirmButton6.setEnabled(false);
                        }
                        InterfaceC286590B5a interfaceC286590B5a = this.listener;
                        if (interfaceC286590B5a != null) {
                            interfaceC286590B5a.onConfirm();
                            return;
                        }
                        return;
                    }
                    return;
                }
                mobPopupShow(String.valueOf(i));
                AppCompatImageView appCompatImageView = this.cancelBtn;
                if (appCompatImageView != null) {
                    UtilityKotlinExtentionsKt.setVisibilityVisible(appCompatImageView);
                }
                AuthOperationView authOperationView2 = this.operationView;
                if (authOperationView2 != null && (authConfirmButton5 = authOperationView2.getAuthConfirmButton()) != null) {
                    authConfirmButton5.setText(R.string.__res_0x7f116586);
                }
                AuthOperationView authOperationView3 = this.operationView;
                if (authOperationView3 != null && (authRefuseButton2 = authOperationView3.getAuthRefuseButton()) != null) {
                    UtilityKotlinExtentionsKt.setVisibilityGone(authRefuseButton2);
                }
                VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData = this.dataModel;
                if (verifiedExchangeData != null) {
                    Intrinsics.checkNotNull(verifiedExchangeData);
                    InterfaceC20607915di interfaceC20607915di = new InterfaceC20607915di() { // from class: X.15dg
                        @Override // X.InterfaceC20607915di
                        public final void LIZ(DuxTextView agreement) {
                            Intrinsics.checkNotNullParameter(agreement, "agreement");
                            if (this.LIZ.getAgreementChecked()) {
                                agreement.setVisibility(8);
                            }
                        }
                    };
                    VerifiedExchangeBFragment verifiedExchangeBFragment = new VerifiedExchangeBFragment();
                    verifiedExchangeBFragment.d = interfaceC20607915di;
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("data_model", verifiedExchangeData);
                    verifiedExchangeBFragment.setArguments(bundle);
                    FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.slp, verifiedExchangeBFragment);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } else {
                    dismiss();
                }
                AuthOperationView authOperationView4 = this.operationView;
                if (authOperationView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(authOperationView4.getAuthBottomModuleList());
                }
                AuthOperationView authOperationView5 = this.operationView;
                if (authOperationView5 == null || (authConfirmButton4 = authOperationView5.getAuthConfirmButton()) == null) {
                    return;
                }
                authConfirmButton4.setEnabled(true);
                return;
            }
            mobPopupShow(String.valueOf(i));
            AppCompatImageView appCompatImageView2 = this.cancelBtn;
            if (appCompatImageView2 != null) {
                UtilityKotlinExtentionsKt.setVisibilityGone(appCompatImageView2);
            }
            AuthOperationView authOperationView6 = this.operationView;
            if (authOperationView6 != null && (authConfirmButton3 = authOperationView6.getAuthConfirmButton()) != null) {
                authConfirmButton3.setEnabled(true);
            }
            AuthOperationView authOperationView7 = this.operationView;
            if (authOperationView7 != null && (authRefuseButton = authOperationView7.getAuthRefuseButton()) != null) {
                UtilityKotlinExtentionsKt.setVisibilityVisible(authRefuseButton);
            }
            AuthOperationView authOperationView8 = this.operationView;
            if (authOperationView8 != null && (authConfirmButton2 = authOperationView8.getAuthConfirmButton()) != null) {
                authConfirmButton2.setText(R.string.__res_0x7f116585);
            }
            AuthOperationView authOperationView9 = this.operationView;
            if (authOperationView9 != null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                final C20606915dY c20606915dY = new C20606915dY(contextRequireContext);
                String string = getString(R.string.__res_0x7f116581);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(R.string.__res_0x7f116582);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
                final URLSpan uRLSpan = new URLSpan("https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin_agreement/c8ca32a5-b8d6-4cd9-ab1b-49bd0046e622.html");
                SpannableString spannableString = new SpannableString(string);
                final String url = uRLSpan.getURL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new URLSpan(url) { // from class: com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment$showPage$1$1
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        SmartRouter.buildRoute(c20606915dY.getContext(), new Uri.Builder().scheme("sslocal").authority("webview").appendQueryParameter("url", uRLSpan.getURL()).appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).build().toString()).open();
                    }
                }, iIndexOf$default, string2.length() + iIndexOf$default, 33);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20606915dY, R.id.a_h);
                textView.setText(spannableString);
                textView.setLinkTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                c20606915dY.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.15dh
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        this.LIZ.setAgreementChecked(z);
                    }
                });
                LinearLayout authBottomModuleList = authOperationView9.getAuthBottomModuleList();
                c20606915dY.setMode(authOperationView9.a);
                c20606915dY.setAlwaysLight(authOperationView9.b);
                authBottomModuleList.addView(c20606915dY);
            }
            VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeData2 = this.dataModel;
            if (verifiedExchangeData2 != null) {
                Intrinsics.checkNotNull(verifiedExchangeData2);
                InterfaceC20606715dW interfaceC20606715dW = new InterfaceC20606715dW() { // from class: X.04ny
                    @Override // X.InterfaceC20606715dW
                    public final void LIZ(RemoteImageView infoBtn) {
                        Intrinsics.checkNotNullParameter(infoBtn, "infoBtn");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(infoBtn, new ACListenerS40S0100000_2(this.LIZ, 3298));
                    }
                };
                C20606615dV c20606615dV = new C20606615dV();
                c20606615dV.d = interfaceC20606715dW;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("data_model", verifiedExchangeData2);
                c20606615dV.setArguments(bundle2);
                FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.replace(R.id.slp, c20606615dV);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                return;
            }
            dismiss();
            return;
        }
        AuthOperationView authOperationView10 = this.operationView;
        if (authOperationView10 == null || (authConfirmButton = authOperationView10.getAuthConfirmButton()) == null) {
            return;
        }
        authConfirmButton.setEnabled(false);
    }

    public final void mobPopupClick(String popupType, String buttonType) {
        String str;
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_method", "inside");
        eventMapBuilderNewBuilder.appendParam("client_key", this.clientKey);
        eventMapBuilderNewBuilder.appendParam("client_name", this.clientName);
        eventMapBuilderNewBuilder.appendParam("client_type", this.clientType);
        eventMapBuilderNewBuilder.appendParam("client_app_type", this.clientAppType);
        if (this.isOrientationPortrait) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        eventMapBuilderNewBuilder.appendParam("screen_type", str);
        eventMapBuilderNewBuilder.appendParam("popup_type", popupType);
        eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_auth_realinfo_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment", "com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment", "mobPopupClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.fl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.slp);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_w_res_0x7f0ac47c);
        this.cancelBtn = appCompatImageView;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS43S0100000_6(this, 540));
        }
        AppCompatImageView appCompatImageView2 = this.cancelBtn;
        if (appCompatImageView2 != null) {
            UtilityKotlinExtentionsKt.setVisibilityGone(appCompatImageView2);
        }
        AuthOperationView authOperationView = (AuthOperationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.slq);
        if (authOperationView != null) {
            authOperationView.setAlwaysLight(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(authOperationView.getAuthConfirmButton(), new ACListenerS43S0100000_6(this, 541));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(authOperationView.getAuthRefuseButton(), new ACListenerS43S0100000_6(this, 542));
        } else {
            authOperationView = null;
        }
        this.operationView = authOperationView;
        this.pageIndex = 1;
        this.agreementChecked = false;
        showPage(1);
    }

    public final void mobResult(boolean z, int i, String errorMsg) {
        String str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("enter_method", "inside");
        eventMapBuilderNewBuilder.appendParam("client_key", this.clientKey);
        eventMapBuilderNewBuilder.appendParam("client_name", this.clientName);
        eventMapBuilderNewBuilder.appendParam("client_type", this.clientType);
        eventMapBuilderNewBuilder.appendParam("client_app_type", this.clientAppType);
        if (this.isOrientationPortrait) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        eventMapBuilderNewBuilder.appendParam("screen_type", str);
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_auth_realinfo_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment", "com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment", "mobResult", "(ZILjava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        dialog.setCanceledOnTouchOutside(true);
        Dialog dialog2 = getDialog();
        Intrinsics.checkNotNull(dialog2);
        Window window = dialog2.getWindow();
        Intrinsics.checkNotNull(window);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        if (this.isOrientationPortrait) {
            Intrinsics.checkNotNull(window);
            window.setGravity(80);
        } else {
            Intrinsics.checkNotNull(window);
            window.setGravity(8388613);
        }
        Dialog dialog3 = getDialog();
        Intrinsics.checkNotNull(dialog3);
        dialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15JG
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    keyEvent.getAction();
                    return true;
                }
                return false;
            }
        });
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d274c, viewGroup, false);
    }
}
