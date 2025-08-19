package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog;

import X.AnonymousClass0505;
import X.C020P;
import X.C0BNK;
import X.C0HHR;
import X.C0T9N;
import X.C1316580kFx;
import X.C922503cK;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS22S0101000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogInAnimationExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogNotShowAutoDismissExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogNotShowExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AutoCloseConfig;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ContentStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ImageInfoStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class NewUpdatedTeenGuideDialogV2 extends AbsNewUpdatedTeenGuideDialog {
    public static final C1316580kFx Companion = new Object() { // from class: X.0kFx
    };
    public static final Lazy<CacheChoice> cacheChoice$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(212));
    public final Lazy btnIKnow$delegate;
    public final Lazy btnIKnowSingle$delegate;
    public final String dialogTaskId;
    public Animator enterAnimator;
    public final List<ContentStruct> iconUrlList;
    public final PopupWindowStruct windowConfig;

    public final DuxButton getBtnIKnow() {
        return (DuxButton) this.btnIKnow$delegate.getValue();
    }

    public final DuxButton getBtnIKnowSingle() {
        return (DuxButton) this.btnIKnowSingle$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public int getContentLayout() {
        if (TeenDialogNotShowExp.LIZ()) {
            return R.layout.__res_0x7f0d0a56;
        }
        return R.layout.__res_0x7f0d0a55;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewUpdatedTeenGuideDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (TeenDialogInAnimationExp.LIZ()) {
            initEnterAnimation();
        }
    }

    private final void initEnterAnimation() {
        final View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0kFu
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewTreeObserver viewTreeObserver2 = viewFindViewById.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        this.createEnterAnimation(viewFindViewById);
                    }
                });
            }
            viewFindViewById.setTranslationY(10086.0f);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (TeenDialogInAnimationExp.LIZ()) {
            View viewFindViewById = findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                createExitAnimation(viewFindViewById);
                return;
            } else {
                super.dismiss();
                return;
            }
        }
        super.dismiss();
    }

    private final void adjustTwoButtonStyle() {
        if (TeenDialogNotShowExp.LIZ()) {
            getBtnIKnow().setVisibility(8);
        } else if (this.windowConfig.getButtonType() == 2) {
            findViewById(R.id.cda).setVisibility(0);
            getBtnIKnow().setVisibility(0);
            getBtnIKnowSingle().setVisibility(8);
            findViewById(R.id.sle).setVisibility(8);
        }
    }

    private final void initAccessibility() {
        C0HHR.LJ(findViewById(R.id.sle), new C0T9N() { // from class: X.0X62
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
            }
        });
        C0HHR.LJ(findViewById(R.id.cda), new C0T9N() { // from class: X.0X63
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
            }
        });
        C0HHR.LJ(getBtnIKnow(), new C0T9N() { // from class: X.0X64
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
            }
        });
        C0HHR.LJ(getBtnIKnowSingle(), new C0T9N() { // from class: X.0X65
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
            }
        });
        C0HHR.LJ(findViewById(R.id.cgd), new C0T9N() { // from class: X.0X66
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public void adjustSmallDeviceSizeGearFirst() {
        if (TeenDialogNotShowExp.LIZ()) {
            return;
        }
        super.adjustSmallDeviceSizeGearFirst();
        View viewFindViewById = findViewById(R.id.r9v);
        if (viewFindViewById != null) {
            C922503cK.LIZ(viewFindViewById, 8.0f, 8.0f, 8.0f, 4);
        }
        C922503cK.LIZ(getBtnIKnowSingle(), 12.0f, 12.0f, 0.0f, 12);
        C922503cK.LIZ(findViewById(R.id.cda), 12.0f, 0.0f, 0.0f, 14);
        C922503cK.LIZ(getBtnIKnow(), 0.0f, 12.0f, 0.0f, 13);
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public void adjustSmallDeviceSizeGearSecond() {
        super.adjustSmallDeviceSizeGearSecond();
        adjustSmallDeviceSizeGearFirst();
        C922503cK.LIZ(findViewById(R.id.oi2), 12.0f, 0.0f, 0.0f, 14);
        C922503cK.LIZ(findViewById(R.id.oi0), 12.0f, 0.0f, 0.0f, 14);
        C922503cK.LIZ(findViewById(R.id.oi1), 12.0f, 0.0f, 0.0f, 14);
    }

    public final void mobAlertCancel() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        teenDialogController.getClass();
        eventMapBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewUpdatedTeenGuideDialogV2", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewUpdatedTeenGuideDialogV2", "mobAlertCancel", "()V", "0");
    }

    public final void safeSuperDismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.di.NewUpdatedTeenGuideDialogV2", "safeSuperDismiss", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("NewUpdatedTeenGuideDialogV2 safeDismiss errorMsg=");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            C020P.LIZ(sb.toString());
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public C0BNK getTimer() {
        AutoCloseConfig autoCloseConfig;
        if ((TeenDialogNotShowExp.LIZ() && ((Number) TeenDialogNotShowAutoDismissExp.LIZ.getValue()).intValue() <= 0) || (autoCloseConfig = this.windowConfig.getAutoCloseConfig()) == null) {
            return null;
        }
        if (Integer.valueOf(autoCloseConfig.getCountdownNum()).intValue() <= 0) {
            return null;
        }
        C0BNK c0bnk = new C0BNK(TimeUnit.SECONDS.toMillis(r1.intValue()), 500L, new ALambdaS859S0100000_28(this, 182));
        c0bnk.LIZJ.observeForever(new AnonymousClass0505(new ALambdaS912S0100000_28(this, 87)));
        return c0bnk;
    }

    private final void initView() {
        ContentStruct contentStruct;
        String imageUrl;
        ContentStruct contentStruct2;
        String imageUrl2;
        ContentStruct contentStruct3;
        String imageUrl3;
        ContentStruct contentStruct4;
        String imageUrl4;
        List<ContentStruct> list = this.iconUrlList;
        String str = "";
        if (list != null && (contentStruct4 = list.get(0)) != null) {
            ImageInfoStruct iconUrl = contentStruct4.getIconUrl();
            if (iconUrl == null || (imageUrl4 = iconUrl.getImageUrl()) == null) {
                imageUrl4 = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl4);
            ScaleType scaleType = ScaleType.FIT_CENTER;
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f08167d;
            lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
            Companion.getClass();
            lightenImageRequestBuilderLoad.LJJIJ = cacheChoice$delegate.getValue();
            lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8j));
            lightenImageRequestBuilderLoad.display();
        }
        List<ContentStruct> list2 = this.iconUrlList;
        if (list2 != null && (contentStruct3 = list2.get(1)) != null) {
            ImageInfoStruct iconUrl2 = contentStruct3.getIconUrl();
            if (iconUrl2 == null || (imageUrl3 = iconUrl2.getImageUrl()) == null) {
                imageUrl3 = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(imageUrl3);
            ScaleType scaleType2 = ScaleType.FIT_CENTER;
            lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f081680;
            lightenImageRequestBuilderLoad2.LJIJJLI = scaleType2;
            lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType2);
            Companion.getClass();
            lightenImageRequestBuilderLoad2.LJJIJ = cacheChoice$delegate.getValue();
            lightenImageRequestBuilderLoad2.into((ISmartImageView) findViewById(R.id.z8u));
            lightenImageRequestBuilderLoad2.display();
        }
        List<ContentStruct> list3 = this.iconUrlList;
        if (list3 != null && (contentStruct2 = list3.get(2)) != null) {
            ImageInfoStruct iconUrl3 = contentStruct2.getIconUrl();
            if (iconUrl3 == null || (imageUrl2 = iconUrl3.getImageUrl()) == null) {
                imageUrl2 = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(imageUrl2);
            ScaleType scaleType3 = ScaleType.FIT_CENTER;
            lightenImageRequestBuilderLoad3.LJIJI = R.drawable.__res_0x7f08167e;
            lightenImageRequestBuilderLoad3.LJIJJLI = scaleType3;
            lightenImageRequestBuilderLoad3.actualImageScaleType(scaleType3);
            Companion.getClass();
            lightenImageRequestBuilderLoad3.LJJIJ = cacheChoice$delegate.getValue();
            lightenImageRequestBuilderLoad3.into((ISmartImageView) findViewById(R.id.z8k));
            lightenImageRequestBuilderLoad3.display();
        }
        List<ContentStruct> list4 = this.iconUrlList;
        if (list4 != null && (contentStruct = list4.get(3)) != null) {
            ImageInfoStruct iconUrl4 = contentStruct.getIconUrl();
            if (iconUrl4 != null && (imageUrl = iconUrl4.getImageUrl()) != null) {
                str = imageUrl;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(str);
            ScaleType scaleType4 = ScaleType.FIT_CENTER;
            lightenImageRequestBuilderLoad4.LJIJI = R.drawable.__res_0x7f08167f;
            lightenImageRequestBuilderLoad4.LJIJJLI = scaleType4;
            lightenImageRequestBuilderLoad4.actualImageScaleType(scaleType4);
            Companion.getClass();
            lightenImageRequestBuilderLoad4.LJJIJ = cacheChoice$delegate.getValue();
            lightenImageRequestBuilderLoad4.into((ISmartImageView) findViewById(R.id.z8t));
            lightenImageRequestBuilderLoad4.display();
        }
        ((TextView) findViewById(R.id.cda)).setText(this.windowConfig.getEnterText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cda), new ACListenerS40S0100000_2(this, 1763));
        ((TextView) findViewById(R.id.sle)).setText(this.windowConfig.getEnterText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sle), new ACListenerS40S0100000_2(this, 1764));
        if (TeenDialogNotShowExp.LIZ()) {
            getBtnIKnow().setVisibility(8);
            getBtnIKnowSingle().setText(getContext().getText(R.string.__res_0x7f118835));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBtnIKnowSingle(), new ACListenerS40S0100000_2(this, 1765));
        } else {
            getBtnIKnow().setText(this.windowConfig.getExitText());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBtnIKnow(), new ACListenerS40S0100000_2(this, 1766));
            getBtnIKnowSingle().setText(this.windowConfig.getExitText());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBtnIKnowSingle(), new ACListenerS40S0100000_2(this, 1767));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cgd), new ACListenerS40S0100000_2(this, 1761));
        AutoCloseConfig autoCloseConfig = this.windowConfig.getAutoCloseConfig();
        if (autoCloseConfig != null) {
            Integer numValueOf = Integer.valueOf(autoCloseConfig.getEnlargeCloseHeight());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.r9v);
                if (viewGroup != null) {
                    View view = new View(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1762));
                    Lazy lazy = UtilsKt.LIZ;
                    viewGroup.addView(view, new ViewGroup.LayoutParams(-1, UnitUtils.dp2px(iIntValue)));
                }
            }
        }
        adjustTwoButtonStyle();
        initAccessibility();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewUpdatedTeenGuideDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AbsNewUpdatedTeenGuideDialog absNewUpdatedTeenGuideDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(absNewUpdatedTeenGuideDialog);
        }
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (TeenDialogInAnimationExp.LIZ()) {
            Window window = getWindow();
            if (window != null) {
                window.setWindowAnimations(0);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setStatusBarColor(0);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window3, 0);
            }
        }
        initView();
    }

    private final void createExitAnimation(View view) {
        int navigationBarColor;
        Animator animator = this.enterAnimator;
        if (animator != null) {
            animator.cancel();
        }
        Window window = getWindow();
        if (window != null) {
            navigationBarColor = window.getNavigationBarColor();
        } else {
            navigationBarColor = -1;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), view.getHeight());
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(navigationBarColor, this, 4));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0kFv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.safeSuperDismiss();
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public void adjustLargeFontStyle(float f) {
        super.adjustLargeFontStyle(f);
        ((AppCompatTextView) findViewById(R.id.z8v)).setTextSize(1, 20.0f * f);
        float f2 = 12.0f * f;
        ((AppCompatTextView) findViewById(R.id._2jc_res_0x7f0ab984)).setTextSize(1, f2);
        ((AppCompatTextView) findViewById(R.id.yep)).setTextSize(1, f2);
        ((AppCompatTextView) findViewById(R.id._21v_res_0x7f0abc6f)).setTextSize(1, f2);
        ((AppCompatTextView) findViewById(R.id._2_4_res_0x7f0abe5c)).setTextSize(1, f2);
        ((AppCompatTextView) findViewById(R.id.sle)).setTextSize(1, 14.0f * f);
        float f3 = f * 15.0f;
        ((AppCompatButton) findViewById(R.id.cda)).setTextSize(1, f3);
        getBtnIKnow().setTextSize(1, f3);
        getBtnIKnowSingle().setTextSize(1, f3);
    }

    public final void createEnterAnimation(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getHeight(), 0.0f);
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 75));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(((Number) TeenDialogInAnimationExp.LIZ.getValue()).intValue());
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0kFw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.enterAnimator = null;
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        this.enterAnimator = animatorSet;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mobAlertClose(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "cancelType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.mobAlertClose(r6)
            java.lang.String r0 = r5.dialogTaskId
            if (r0 == 0) goto L42
            int r0 = r6.hashCode()
            java.lang.String r4 = "close"
            java.lang.String r2 = "not_remind"
            switch(r0) {
                case -1124208655: goto L58;
                case 3015911: goto L5f;
                case 3296907: goto L6a;
                case 94756344: goto L76;
                case 96634189: goto L7f;
                default: goto L17;
            }
        L17:
            com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType r3 = com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType.CLOSE_BY_AUTO_DISMISS
        L19:
            int r1 = r6.hashCode()
            r0 = -1124208655(0xffffffffbcfdeff1, float:-0.030998202)
            if (r1 == r0) goto L4c
            r0 = 94756344(0x5a5ddf8, float:1.5598064E-35)
            if (r1 == r0) goto L43
            r0 = 1564261185(0x5d3cbb41, float:8.4997094E17)
            if (r1 != r0) goto L55
            java.lang.String r0 = "enter_teen_mode"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.popview.pizza.PopViewClickType r2 = com.ss.android.ugc.aweme.popview.pizza.PopViewClickType.ACCEPT
        L36:
            X.0XcB r1 = X.C856560XcB.LIZIZ
            java.lang.String r0 = r5.dialogTaskId
            r1.LIZIZ(r0, r2)
            java.lang.String r0 = r5.dialogTaskId
            r1.LIZ(r0, r3)
        L42:
            return
        L43:
            boolean r0 = r6.equals(r4)
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.popview.pizza.PopViewClickType r2 = com.ss.android.ugc.aweme.popview.pizza.PopViewClickType.CLOSE
            goto L36
        L4c:
            boolean r0 = r6.equals(r2)
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.popview.pizza.PopViewClickType r2 = com.ss.android.ugc.aweme.popview.pizza.PopViewClickType.HOLD
            goto L36
        L55:
            com.ss.android.ugc.aweme.popview.pizza.PopViewClickType r2 = com.ss.android.ugc.aweme.popview.pizza.PopViewClickType.OTHER
            goto L36
        L58:
            boolean r0 = r6.equals(r2)
            if (r0 != 0) goto L73
            goto L17
        L5f:
            java.lang.String r0 = "back"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType r3 = com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType.CLOSE_BY_SYSTEM_BACK
            goto L19
        L6a:
            java.lang.String r0 = "know"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L73
            goto L17
        L73:
            com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType r3 = com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType.CLOSE_AFTER_CLICK_BTN
            goto L19
        L76:
            boolean r0 = r6.equals(r4)
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType r3 = com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType.CLOSE_BY_X_BTN
            goto L19
        L7f:
            java.lang.String r0 = "empty"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType r3 = com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType.CLICK_OUTSIDE_CLOSE
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewUpdatedTeenGuideDialogV2.mobAlertClose(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewUpdatedTeenGuideDialogV2(Context context, PopupWindowStruct windowConfig, String str, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        this.windowConfig = windowConfig;
        this.dialogTaskId = str;
        this.iconUrlList = windowConfig.getContentList();
        this.btnIKnow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 180));
        this.btnIKnowSingle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 181));
    }
}
