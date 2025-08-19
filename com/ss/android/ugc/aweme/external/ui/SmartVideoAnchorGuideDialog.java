package com.ss.android.ugc.aweme.external.ui;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SmartVideoAnchorGuideDialog extends BottomSheetDialog implements View.OnClickListener {
    public final Function0<Unit> cancelCallBack;
    public final Function0<Unit> confirmCallBack;
    public boolean dismissByConfirm;
    public final String enterFrom;
    public final Lazy uid$delegate;
    public final boolean useOrigin;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void mobEvent() {
        CreativeMonitorExperiment.LJII("ai_upload_new_guide_toast_show", new ALambdaS886S0100000_2(this, 204));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Function0<Unit> function0;
        super.dismiss();
        if (!this.dismissByConfirm && (function0 = this.cancelCallBack) != null) {
            function0.invoke();
        }
    }

    public final String getUid() {
        return (String) this.uid$delegate.getValue();
    }

    private final void addListener() {
        View viewFindViewById = findViewById(R.id.cou);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
        View viewFindViewById2 = findViewById(R.id.cot);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, this);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3548);
        fix(this);
        addListener();
        mobEvent();
    }

    public void com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.cou) {
                CreativeMonitorExperiment.LJII("click_ai_upload_new_guide_toast", new ALambdaS886S0100000_2(this, 205));
                this.dismissByConfirm = true;
                Function0<Unit> function0 = this.confirmCallBack;
                if (function0 != null) {
                    function0.invoke();
                }
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.cot) {
                return;
            }
            dismiss();
        }
    }

    public final void fix(BottomSheetDialog dialog) {
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Window window = dialog.getWindow();
        int screenHeight = UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context);
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            setLayout(window, -1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.v9__res_0x7f0a9185);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1991));
            }
            BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04m9
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        this.LIZ.dismiss();
                    }
                }
            });
            dialog.setCanceledOnTouchOutside(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
        try {
            String string = context.getResources().getString(R.string.__res_0x7f118488);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getResources().getString(R.string.__res_0x7f118489);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(' ');
            sb.append(string2);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(context, R.drawable.__res_0x7f080409), string.length(), string.length() + 1, 33);
            DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.ymv);
            if (dmtTextView != null) {
                dmtTextView.setText(spannableString);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.ui.sma72", "fix", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.useOrigin) {
            str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/viuhpquhf/onekey_only.webp";
        } else {
            str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/viuhpquhf/cut_same_enable.webp";
        }
        Uri uri = Uri.parse(str);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(uri);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        DraweeView draweeView = (DraweeView) findViewById(R.id.ymz);
        if (draweeView != null) {
            draweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public static void com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SmartVideoAnchorGuideDialog smartVideoAnchorGuideDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(smartVideoAnchorGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, smartVideoAnchorGuideDialog.getClass().getName());
            com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(smartVideoAnchorGuideDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SmartVideoAnchorGuideDialog smartVideoAnchorGuideDialog, View view) {
        String simpleName;
        smartVideoAnchorGuideDialog.com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(smartVideoAnchorGuideDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.sma72", "com_ss_android_ugc_aweme_external_ui_SmartVideoAnchorGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void setLayout(Window window, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append('-');
        sb.append(Build.MODEL);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals("vivo-V1821A", strRelease) && !TextUtils.equals("vivo-V1821T", strRelease)) {
            window.setLayout(i, i2);
        } else {
            window.setLayout(i, -2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartVideoAnchorGuideDialog(Context context, boolean z, String enterFrom, Function0<Unit> function0, Function0<Unit> function02) {
        super(context, R.style.__res_0x7f1205e8);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.useOrigin = z;
        this.enterFrom = enterFrom;
        this.confirmCallBack = function0;
        this.cancelCallBack = function02;
        this.uid$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(257));
    }
}
