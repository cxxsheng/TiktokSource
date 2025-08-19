package com.bytedance.bdp.bdpplatform.service.ui.dialog;

import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ModalDialog extends WindowAdapterDialog {
    public static DialogInterface.OnShowListener sGlobalOnShowListener;
    public ObjectAnimator downAnim;
    public AnimatorSet enAnimSet;
    public AnimatorSet exitAnimSet;
    public boolean keyboardHasShown;
    public IKeyboardObserver keyboardObserver;
    public Builder mBuilder;
    public TextView mNegativeBtn;
    public BdpModalConfig.OnModalStatusListener mOnModalStatusListener;
    public OnNegativeBtnClickListener mOnNegativeBtnClickListener;
    public OnPositiveBtnClickListener mOnPositiveBtnClickListener;
    public TextView mPositiveBtn;
    public OnSoftKeyboardChangeListener onSoftKeyboardChangeListener;
    public View rootView;
    public ObjectAnimator upAnim;

    /* loaded from: classes45.dex */
    public interface OnNegativeBtnClickListener {
        void onClick();
    }

    /* loaded from: classes45.dex */
    public interface OnPositiveBtnClickListener {

        /* renamed from: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog$OnPositiveBtnClickListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onClickWithContent(OnPositiveBtnClickListener onPositiveBtnClickListener, String str) {
            }
        }

        void onClick();

        void onClickWithContent(String str);
    }

    public interface OnSoftKeyboardChangeListener {
        void onKeyboardHide();

        void onKeyboardShow(int i);
    }

    public static class Builder {
        public boolean confirmBold;
        public boolean contentBold;
        public Integer contentSize;
        public Bitmap imageBitmap;
        public Activity mActivity;
        public boolean mCancelable;
        public String mContent;
        public String mNegativeBtnText;
        public String mNegativeBtnTextColor;
        public OnNegativeBtnClickListener mOnNegativeBtnClickListener;
        public OnPositiveBtnClickListener mOnPositiveBtnClickListener;
        public String mPlaceholderText;
        public String mPositiveBtnText;
        public String mPositiveBtnTextColor;
        public String mTitle;
        public BdpModalConfig.OnModalStatusListener onModalStatusListener;
        public boolean titleBold;
        public Integer titleSize;
        public Integer contentMaxLine = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
        public boolean mShowCancel = true;
        public boolean mEditable = false;
        public boolean isFromSDK = false;

        public ModalDialog build() {
            return new ModalDialog(this);
        }

        public Builder cancelable(boolean z) {
            this.mCancelable = z;
            return this;
        }

        public Builder confirmBold(boolean z) {
            this.confirmBold = z;
            return this;
        }

        public Builder content(String str) {
            this.mContent = str;
            return this;
        }

        public Builder contentBold(boolean z) {
            this.contentBold = z;
            return this;
        }

        public Builder contentSize(Integer num) {
            this.contentSize = num;
            return this;
        }

        public Builder editable(boolean z) {
            this.mEditable = z;
            return this;
        }

        public Builder imageSrc(Bitmap bitmap) {
            this.imageBitmap = bitmap;
            return this;
        }

        public Builder isFromSDK(boolean z) {
            this.isFromSDK = z;
            return this;
        }

        public Builder negativeBtnText(String str) {
            this.mNegativeBtnText = str;
            return this;
        }

        public Builder negativeBtnTextColor(String str) {
            this.mNegativeBtnTextColor = str;
            return this;
        }

        public Builder onModalStatusListener(BdpModalConfig.OnModalStatusListener onModalStatusListener) {
            this.onModalStatusListener = onModalStatusListener;
            return this;
        }

        public Builder onNegativeBtnClickListener(OnNegativeBtnClickListener onNegativeBtnClickListener) {
            this.mOnNegativeBtnClickListener = onNegativeBtnClickListener;
            return this;
        }

        public Builder onPositiveBtnClickListener(OnPositiveBtnClickListener onPositiveBtnClickListener) {
            this.mOnPositiveBtnClickListener = onPositiveBtnClickListener;
            return this;
        }

        public Builder placeholderText(String str) {
            this.mPlaceholderText = str;
            return this;
        }

        public Builder positiveBtnText(String str) {
            this.mPositiveBtnText = str;
            return this;
        }

        public Builder positiveBtnTextColor(String str) {
            this.mPositiveBtnTextColor = str;
            return this;
        }

        public Builder showCancel(boolean z) {
            this.mShowCancel = z;
            return this;
        }

        public Builder title(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder titleBold(boolean z) {
            this.titleBold = z;
            return this;
        }

        public Builder titleSize(Integer num) {
            this.titleSize = num;
            return this;
        }

        public static Builder builder(Activity activity) {
            return new Builder(activity);
        }

        public Builder contentMaxLine(int i) {
            this.contentMaxLine = Integer.valueOf(i);
            return this;
        }

        public Builder(Activity activity) {
            this.mActivity = activity;
        }
    }

    private void initKeyboardListener() {
        this.onSoftKeyboardChangeListener = new OnSoftKeyboardChangeListener() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.2
            @Override // com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.OnSoftKeyboardChangeListener
            public void onKeyboardHide() {
                ModalDialog modalDialog = ModalDialog.this;
                ObjectAnimator objectAnimator = modalDialog.downAnim;
                if (objectAnimator != null) {
                    modalDialog.keyboardHasShown = false;
                    objectAnimator.start();
                }
            }

            @Override // com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.OnSoftKeyboardChangeListener
            public void onKeyboardShow(int i) {
                ModalDialog modalDialog = ModalDialog.this;
                ObjectAnimator objectAnimator = modalDialog.upAnim;
                if (objectAnimator != null) {
                    modalDialog.keyboardHasShown = true;
                    objectAnimator.start();
                }
            }
        };
    }

    public void setCancel() {
        this.mNegativeBtn.performClick();
    }

    public void setConfirm() {
        this.mPositiveBtn.performClick();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        BdpModalConfig.OnModalStatusListener onModalStatusListener = this.mOnModalStatusListener;
        if (onModalStatusListener != null) {
            onModalStatusListener.onDismiss();
        }
    }

    public void clearKeyboardHeightProvider() {
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).removeObserver(this.keyboardObserver);
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).unBind();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() {
        Context baseContext = ((ContextWrapper) getContext()).getBaseContext();
        if (baseContext == null) {
            return;
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.enAnimSet.start();
        DialogInterface.OnShowListener onShowListener = sGlobalOnShowListener;
        if (onShowListener != null) {
            onShowListener.onShow(this);
        }
        BdpModalConfig.OnModalStatusListener onModalStatusListener = this.mOnModalStatusListener;
        if (onModalStatusListener != null) {
            onModalStatusListener.onShow(new BdpModalConfig.ModalRefreshLayoutCallback() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.7
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig.ModalRefreshLayoutCallback
                public void refresh() throws Resources.NotFoundException {
                    ModalDialog modalDialog = ModalDialog.this;
                    if (modalDialog.rootView != null) {
                        modalDialog.initView(modalDialog.mBuilder);
                        ModalDialog.this.rootView.requestLayout();
                    }
                }
            });
        }
    }

    public static void setGlobalOnShowListener(DialogInterface.OnShowListener onShowListener) {
        sGlobalOnShowListener = onShowListener;
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        super.show();
        DialogLancet.injectIfEnable(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(windowAdapterDialog);
        C1254790ieI.LIZ(windowAdapterDialog);
    }

    public ModalDialog(Builder builder) throws Resources.NotFoundException {
        super(builder.mActivity, R.style.__res_0x7f120678);
        this.mBuilder = builder;
        this.mOnModalStatusListener = builder.onModalStatusListener;
        initKeyboardHeightProvider(builder.mActivity);
        setCancelable(builder.mCancelable);
        setCanceledOnTouchOutside(false);
        initView(builder);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(WindowAdapterDialog windowAdapterDialog) {
        Intrinsics.checkNotNull(windowAdapterDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        }
        INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(WindowAdapterDialog windowAdapterDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        } else {
            ModalEventMonitor.record(3, windowAdapterDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(windowAdapterDialog);
        if (windowAdapterDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((windowAdapterDialog instanceof BottomSheetDialog) || (windowAdapterDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (windowAdapterDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(windowAdapterDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(windowAdapterDialog);
    }

    private void initKeyboardHeightProvider(Activity activity) {
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).bind(activity);
        this.keyboardObserver = new IKeyboardObserver() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.1
            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public void onKeyboardHeightChanged(int i, int i2) {
                ModalDialog modalDialog = ModalDialog.this;
                OnSoftKeyboardChangeListener onSoftKeyboardChangeListener = modalDialog.onSoftKeyboardChangeListener;
                if (onSoftKeyboardChangeListener != null) {
                    if (modalDialog.keyboardHasShown) {
                        onSoftKeyboardChangeListener.onKeyboardHide();
                    } else {
                        if (!UIUtils.isKeyboardActive(i)) {
                            return;
                        }
                        ModalDialog.this.onSoftKeyboardChangeListener.onKeyboardShow(i);
                    }
                }
            }
        };
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).addObserver(this.keyboardObserver);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z && getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()) != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getMeasuredState() & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).requestLayout();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(windowAdapterDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(windowAdapterDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                c2252541CzJ.LJIIIIZZ(windowAdapterDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(windowAdapterDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(windowAdapterDialog));
        }
    }

    public void initView(Builder builder) throws Resources.NotFoundException {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d0586, null);
        this.rootView = viewInflate;
        setContentView(viewInflate);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.height = DevicesUtil.getScreenHeight(getContext());
        attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getContext());
        getWindow().setAttributes(attributes);
        initAnimations(this.rootView);
        initContent(this.rootView, builder);
        initButtons(this.rootView, builder);
        setRootViewSize(this.rootView, builder);
        initKeyboardListener();
    }

    private void initAnimations(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.enAnimSet = animatorSet;
        animatorSet.play(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(100L)).with(ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f).setDuration(350L)).with(ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f).setDuration(350L));
        this.enAnimSet.setInterpolator(new Interpolator() { // from class: X.0WTZ
            public final float LIZIZ;
            public final float LIZLLL;
            public final float LIZ = (float) 0.14d;
            public final float LIZJ = (float) 0.34d;

            public static float LIZ(float f, float f2, float f3) {
                if (f == 0.0f || f == 1.0f) {
                    return f;
                }
                float f4 = ((f2 - 0.0f) * f) + 0.0f;
                float f5 = f2 + ((f3 - f2) * f);
                float f6 = f4 + ((f5 - f4) * f);
                return f6 + (((f5 + (((f3 + ((1.0f - f3) * f)) - f5) * f)) - f6) * f);
            }

            {
                float f = (float) 1.0d;
                this.LIZIZ = f;
                this.LIZLLL = f;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2;
                float f3 = 0.0f;
                if (f > 0.0f) {
                    if (f >= 1.0f) {
                        f3 = 1.0f;
                    } else {
                        float fLIZ = 0.0f;
                        float f4 = 1.0f;
                        f3 = f;
                        float f5 = 0.0f;
                        for (int i = 0; i < 8; i++) {
                            fLIZ = LIZ(f3, this.LIZ, this.LIZJ);
                            double dLIZ = (LIZ(f3 + 1.0E-4f, this.LIZ, this.LIZJ) - fLIZ) / 1.0E-4f;
                            float f6 = fLIZ - f;
                            if (Math.abs(f6) < 1.0E-4f) {
                                break;
                            }
                            if (Math.abs(dLIZ) < 9.999999747378752E-5d) {
                                break;
                            }
                            if (fLIZ < f) {
                                f5 = f3;
                            } else {
                                f4 = f3;
                            }
                            f3 = (float) (f3 - (f6 / dLIZ));
                        }
                        for (int i2 = 0; Math.abs(fLIZ - f) > 1.0E-4f && i2 < 8; i2++) {
                            if (fLIZ < f) {
                                f2 = (f3 + f4) / 2.0f;
                                f5 = f3;
                            } else {
                                f2 = (f3 + f5) / 2.0f;
                                f4 = f3;
                            }
                            f3 = f2;
                            fLIZ = LIZ(f3, this.LIZ, this.LIZJ);
                        }
                    }
                }
                return LIZ(f3, this.LIZIZ, this.LIZLLL);
            }
        });
        this.exitAnimSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(150L);
        this.exitAnimSet.play(duration).with(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f).setDuration(450L)).with(ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f).setDuration(450L));
        this.exitAnimSet.setInterpolator(new Interpolator() { // from class: X.0WTZ
            public final float LIZIZ;
            public final float LIZLLL;
            public final float LIZ = (float) 0.14d;
            public final float LIZJ = (float) 0.34d;

            public static float LIZ(float f, float f2, float f3) {
                if (f == 0.0f || f == 1.0f) {
                    return f;
                }
                float f4 = ((f2 - 0.0f) * f) + 0.0f;
                float f5 = f2 + ((f3 - f2) * f);
                float f6 = f4 + ((f5 - f4) * f);
                return f6 + (((f5 + (((f3 + ((1.0f - f3) * f)) - f5) * f)) - f6) * f);
            }

            {
                float f = (float) 1.0d;
                this.LIZIZ = f;
                this.LIZLLL = f;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2;
                float f3 = 0.0f;
                if (f > 0.0f) {
                    if (f >= 1.0f) {
                        f3 = 1.0f;
                    } else {
                        float fLIZ = 0.0f;
                        float f4 = 1.0f;
                        f3 = f;
                        float f5 = 0.0f;
                        for (int i = 0; i < 8; i++) {
                            fLIZ = LIZ(f3, this.LIZ, this.LIZJ);
                            double dLIZ = (LIZ(f3 + 1.0E-4f, this.LIZ, this.LIZJ) - fLIZ) / 1.0E-4f;
                            float f6 = fLIZ - f;
                            if (Math.abs(f6) < 1.0E-4f) {
                                break;
                            }
                            if (Math.abs(dLIZ) < 9.999999747378752E-5d) {
                                break;
                            }
                            if (fLIZ < f) {
                                f5 = f3;
                            } else {
                                f4 = f3;
                            }
                            f3 = (float) (f3 - (f6 / dLIZ));
                        }
                        for (int i2 = 0; Math.abs(fLIZ - f) > 1.0E-4f && i2 < 8; i2++) {
                            if (fLIZ < f) {
                                f2 = (f3 + f4) / 2.0f;
                                f5 = f3;
                            } else {
                                f2 = (f3 + f5) / 2.0f;
                                f4 = f3;
                            }
                            f3 = f2;
                            fLIZ = LIZ(f3, this.LIZ, this.LIZJ);
                        }
                    }
                }
                return LIZ(f3, this.LIZIZ, this.LIZLLL);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ModalDialog.this.clearKeyboardHeightProvider();
                UIUtils.dismissDialogSafety(ModalDialog.this);
            }
        });
        this.upAnim = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, -170.0f).setDuration(250L);
        this.downAnim = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, -170.0f, 0.0f).setDuration(250L);
    }

    private void initButtons(final View view, final Builder builder) {
        this.mOnNegativeBtnClickListener = builder.mOnNegativeBtnClickListener;
        this.mOnPositiveBtnClickListener = builder.mOnPositiveBtnClickListener;
        this.mNegativeBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bt__res_0x7f0a1019);
        this.mPositiveBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bua);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bs__res_0x7f0a0fef);
        String strTrimString = CharacterUtils.trimString(builder.mPositiveBtnText, 8, false, null);
        if (builder.isFromSDK) {
            strTrimString = builder.mPositiveBtnText;
        }
        if (TextUtils.isEmpty(strTrimString)) {
            strTrimString = getContext().getText(R.string.__res_0x7f110c75).toString();
        }
        this.mPositiveBtn.setTextColor(UIUtils.parseRGBAColor(builder.mPositiveBtnTextColor, "#f85959"));
        this.mPositiveBtn.setText(strTrimString);
        if (builder.confirmBold) {
            this.mPositiveBtn.setTypeface(Typeface.defaultFromStyle(1));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mPositiveBtn, new View.OnClickListener() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3__onClick$___twin___(View view2) {
                if (ModalDialog.this.mOnPositiveBtnClickListener != null) {
                    String string = ((EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.buc)).getText().toString();
                    if (!builder.mEditable) {
                        ModalDialog.this.mOnPositiveBtnClickListener.onClick();
                    } else {
                        ModalDialog.this.mOnPositiveBtnClickListener.onClickWithContent(string);
                    }
                }
                AnimatorSet animatorSet = ModalDialog.this.exitAnimSet;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }

            public static void com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass3.getClass().getName());
                    com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                }
            }

            public static void com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                anonymousClass3.com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.ui.di.ModalDialog$3", "com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        String strTrimString2 = CharacterUtils.trimString(builder.mNegativeBtnText, 8, false, null);
        if (builder.isFromSDK) {
            strTrimString2 = builder.mNegativeBtnText;
        }
        if (TextUtils.isEmpty(strTrimString2) || !builder.mShowCancel) {
            this.mNegativeBtn.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.mNegativeBtn.setTextColor(UIUtils.parseRGBAColor(builder.mNegativeBtnTextColor, "#cc000000"));
        this.mNegativeBtn.setText(strTrimString2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mNegativeBtn, new View.OnClickListener() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4__onClick$___twin___(View view2) {
                OnNegativeBtnClickListener onNegativeBtnClickListener = ModalDialog.this.mOnNegativeBtnClickListener;
                if (onNegativeBtnClickListener != null) {
                    onNegativeBtnClickListener.onClick();
                }
                AnimatorSet animatorSet = ModalDialog.this.exitAnimSet;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }

            public static void com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass4.getClass().getName());
                    com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                }
            }

            public static void com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                String simpleName;
                anonymousClass4.com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.ui.di.ModalDialog$4", "com_bytedance_bdp_bdpplatform_service_ui_dialog_ModalDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                OnNegativeBtnClickListener onNegativeBtnClickListener = ModalDialog.this.mOnNegativeBtnClickListener;
                if (onNegativeBtnClickListener != null) {
                    onNegativeBtnClickListener.onClick();
                }
            }
        });
    }

    private void initContent(View view, Builder builder) {
        float fDip2Px;
        int i;
        boolean z = !TextUtils.isEmpty(builder.mTitle);
        if (z) {
            fDip2Px = UIUtils.dip2Px(builder.mActivity, 8.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(builder.mActivity, 24.0f);
        }
        ((LinearLayout.LayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btm).getLayoutParams()).topMargin = (int) fDip2Px;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bud);
        if (builder.titleBold) {
            textView.setTypeface(Typeface.defaultFromStyle(1));
        }
        if (builder.titleSize != null) {
            textView.setTextSize(r0.intValue());
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        textView.setText(builder.mTitle);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bub);
        if (builder.contentBold) {
            textView2.setTypeface(Typeface.defaultFromStyle(1));
        }
        if (builder.contentSize != null) {
            textView2.setTextSize(r0.intValue());
        }
        Integer num = builder.contentMaxLine;
        if (num != null) {
            textView2.setMaxLines(num.intValue());
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.buc);
        if (builder.mEditable) {
            textView2.setVisibility(8);
            textView3.setVisibility(0);
            if (!TextUtils.isEmpty(builder.mContent)) {
                textView3.setText(builder.mContent);
            }
            textView3.setHint(builder.mPlaceholderText);
            return;
        }
        textView3.setVisibility(8);
        textView2.setVisibility(0);
        textView2.setText(builder.mContent);
    }

    private void setRootViewSize(View view, Builder builder) throws Resources.NotFoundException {
        boolean z;
        Context context = getContext();
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsAutoSizeChangeAdapter = isAutoSizeChangeAdapter();
        float screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(context) / context.getResources().getDimension(R.dimen.__res_0x7f070208);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 17;
        float dimension = context.getResources().getDimension(R.dimen.__res_0x7f070209);
        if (!z || zIsAutoSizeChangeAdapter) {
            dimension *= screenAvailableWidth;
        }
        int i = (int) dimension;
        layoutParams.width = i;
        initTopImage(view, builder, i);
        int screenHeight = (int) (DevicesUtil.getScreenHeight(context) * 0.6d);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        float dimension2 = context.getResources().getDimension(R.dimen.__res_0x7f070207);
        if (!z || zIsAutoSizeChangeAdapter) {
            dimension2 *= screenAvailableWidth;
        }
        int i2 = (int) dimension2;
        if (measuredHeight < i2) {
            layoutParams.height = i2;
            if (TextUtils.isEmpty(builder.mTitle)) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bub);
                ((LinearLayout.LayoutParams) findViewById(R.id.btm).getLayoutParams()).topMargin = 0;
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), 0);
                ((FrameLayout.LayoutParams) textView.getLayoutParams()).gravity = 17;
                return;
            }
            return;
        }
        if (measuredHeight > screenHeight) {
            Bitmap bitmap = builder.imageBitmap;
            if (bitmap != null && bitmap.getWidth() / builder.imageBitmap.getHeight() < 2) {
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bub);
                int i3 = measuredHeight - screenHeight;
                if (textView2 != null && textView2.getVisibility() == 0) {
                    int lineCount = textView2.getLineCount();
                    if (lineCount <= 4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta).getLayoutParams().height -= i3;
                    } else {
                        float measuredHeight2 = ((textView2.getMeasuredHeight() * 1.0f) / lineCount) * (lineCount - 4);
                        if (measuredHeight2 >= i3) {
                            textView2.getLayoutParams().height -= i3;
                        } else {
                            int i4 = (int) measuredHeight2;
                            textView2.getLayoutParams().height -= i4;
                            ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta).getLayoutParams();
                            layoutParams2.height = (layoutParams2.height - i3) + i4;
                        }
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta).getLayoutParams().height -= i3;
                }
            }
            layoutParams.height = screenHeight;
            return;
        }
        layoutParams.height = -2;
    }

    private void initTopImage(View view, Builder builder, int i) {
        if (builder.imageBitmap != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta);
            imageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = (int) ((i * 1.0f) / ((builder.imageBitmap.getWidth() * 1.0f) / builder.imageBitmap.getHeight()));
            imageView.setImageBitmap(builder.imageBitmap);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }
}
