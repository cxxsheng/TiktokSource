package com.ixigua.commonui.uikit.dialog;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C1CM8;
import X.C2208811BQe;
import X.C2208821BQf;
import X.C2208831BQg;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS19S0200000_6;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ixigua.commonui.uikit.basic.XGTextView;
import com.ixigua.commonui.view.dialog.SSDialog;
import com.ixigua.utility.XGContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class XGAlertDialog extends SSDialog {
    public static final C2208831BQg Companion = new Object() { // from class: X.1BQg
    };
    public final C2208811BQe builder;
    public final float dimAlpha;
    public final boolean needDefaultAnimation;
    public final DialogInterface.OnCancelListener onCancelListener;
    public final DialogInterface.OnDismissListener onDismissListener;

    @Override // com.ixigua.commonui.view.dialog.SSDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.needDefaultAnimation) {
            doShowAnim();
        }
    }

    private final void doShowAnim() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window = getWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = null;
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 0.0f, 1.0f).setDuration(350L).start();
        SpringForce springForce = new SpringForce(1.0f);
        springForce.setDampingRatio(0.75f);
        springForce.setStiffness(550.0f);
        Window window2 = getWindow();
        if (window2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = null;
        }
        SpringAnimation springAnimation = new SpringAnimation(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, DynamicAnimation.SCALE_X);
        springAnimation.setSpring(springForce);
        springAnimation.setStartValue(0.0f);
        Window window3 = getWindow();
        if (window3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
        }
        SpringAnimation springAnimation2 = new SpringAnimation(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3, DynamicAnimation.SCALE_Y);
        springAnimation2.setSpring(springForce);
        springAnimation2.setStartValue(0.0f);
        springAnimation.start();
        springAnimation2.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    private final void setupView() {
        boolean z;
        View viewFindViewById = findViewById(R.id.cux);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.button_margin_top)");
        View viewFindViewById2 = findViewById(R.id.f2c);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.dialog_button_container)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.um_);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.primary_guide_button)");
        XGTextView xGTextView = (XGTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.xlc);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "findViewById(R.id.secondary_guide_button)");
        XGTextView xGTextView2 = (XGTextView) viewFindViewById4;
        this.builder.getClass();
        this.builder.getClass();
        this.builder.getClass();
        C2208811BQe c2208811BQe = this.builder;
        CharSequence charSequence = c2208811BQe.LIZ;
        boolean z2 = c2208811BQe.LIZIZ;
        int i = c2208811BQe.LIZJ;
        CharSequence charSequence2 = c2208811BQe.LIZLLL;
        int i2 = c2208811BQe.LJ;
        boolean z3 = c2208811BQe.LJFF;
        int i3 = c2208811BQe.LJI;
        ArrayList<C2208821BQf> arrayList = c2208811BQe.LJII;
        ?? r2 = 0;
        if (TextUtils.isEmpty(null)) {
            z = false;
        } else {
            View viewFindViewById5 = findViewById(R.id.f2__res_0x7f0a2b4b);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "findViewById(R.id.dialog_header_image)");
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewFindViewById5;
            View viewFindViewById6 = findViewById(R.id.f4h);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "findViewById(R.id.dialog_title_top_padding)");
            UIUtils.setViewVisibility(simpleDraweeView, 0);
            UIUtils.setViewVisibility(viewFindViewById6, 8);
            if (!TextUtils.isEmpty(null)) {
                simpleDraweeView.setImageURI((Uri) null);
                simpleDraweeView.setVisibility(simpleDraweeView.getVisibility());
            }
            z = true;
        }
        if (!TextUtils.isEmpty(charSequence)) {
            View viewFindViewById7 = findViewById(R.id.eny);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "findViewById(R.id.dialog_title)");
            TextView textView = (TextView) viewFindViewById7;
            UIUtils.setViewVisibility(textView, 0);
            textView.setText(charSequence);
            textView.setTypeface(Typeface.defaultFromStyle(z2 ? 1 : 0));
            textView.setGravity(i);
        }
        if (!TextUtils.isEmpty(charSequence2)) {
            View viewFindViewById8 = findViewById(R.id.f4a);
            Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "findViewById(R.id.dialog_text)");
            final XGTextView xGTextView3 = (XGTextView) viewFindViewById8;
            UIUtils.setViewVisibility(xGTextView3, 0);
            xGTextView3.setText(charSequence2);
            xGTextView3.setGravity(i2);
            if (z3) {
                xGTextView3.setMovementMethod(LinkMovementMethod.getInstance());
                xGTextView3.setHighlightColor(XGContextCompat.getColor(getContext(), R.color.transparent));
            }
            if (!TextUtils.isEmpty(charSequence)) {
                UIUtils.updateLayoutMargin(xGTextView3, -3, (int) UIUtils.dip2Px(getContext(), 8.0f), -3, -3);
            }
            TimonTransmit.android_view_View_post(xGTextView3, new Runnable() { // from class: X.0BgK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (xGTextView3.getLineCount() >= 5) {
                        if (xGTextView3.getMovementMethod() == null) {
                            xGTextView3.setMovementMethod(ScrollingMovementMethod.getInstance());
                        }
                        View viewFindViewById9 = this.a.findViewById(R.id.f4c);
                        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "findViewById(R.id.dialog_text_mask)");
                        UIUtils.setViewVisibility(viewFindViewById9, 0);
                        xGTextView3.append("\n");
                    }
                }
            });
        }
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 50.0f);
        Iterator<C2208821BQf> it = arrayList.iterator();
        while (it.hasNext()) {
            C2208821BQf next = it.next();
            int i4 = next.LIZ;
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 != 6) {
                            if (i4 == 101) {
                                xGTextView.setText(next.LIZIZ);
                                next.LIZLLL = xGTextView;
                            }
                        } else {
                            xGTextView2.setText(next.LIZIZ);
                            next.LIZLLL = xGTextView2;
                        }
                    } else {
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        XGTextView xGTextView4 = new XGTextView(context);
                        xGTextView4.setGravity(17);
                        xGTextView4.setFontType(3);
                        xGTextView4.setTextColor(XGContextCompat.getColor(getContext(), R.color.__res_0x7f060952));
                        xGTextView4.setText(next.LIZIZ);
                        xGTextView4.setEnabled(r2);
                        xGTextView4.setAlpha(0.3f);
                        if (i3 == 1) {
                            linearLayout.setOrientation(1);
                            linearLayout.setDividerDrawable(XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873f4));
                            linearLayout.addView(xGTextView4, new LinearLayout.LayoutParams(-1, iDip2Px2));
                        } else {
                            linearLayout.setOrientation(r2);
                            linearLayout.setDividerDrawable(XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873f5));
                            linearLayout.addView(xGTextView4, new LinearLayout.LayoutParams(r2, iDip2Px2, 1.0f));
                        }
                        if (z) {
                            UIUtils.updateLayout(viewFindViewById, -3, iDip2Px);
                        }
                    }
                } else {
                    Context context2 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    XGTextView xGTextView5 = new XGTextView(context2);
                    xGTextView5.setGravity(17);
                    xGTextView5.setFontType(3);
                    xGTextView5.setTextColor(XGContextCompat.getColor(getContext(), R.color.__res_0x7f060951));
                    xGTextView5.setText(next.LIZIZ);
                    C1CM8.LIZ(xGTextView5);
                    if (i3 == 1) {
                        linearLayout.setOrientation(1);
                        linearLayout.setDividerDrawable(XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873f4));
                        linearLayout.addView(xGTextView5, new LinearLayout.LayoutParams(-1, iDip2Px2));
                    } else {
                        linearLayout.setOrientation(0);
                        linearLayout.setDividerDrawable(XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873f5));
                        linearLayout.addView(xGTextView5, new LinearLayout.LayoutParams(0, iDip2Px2, 1.0f));
                    }
                    if (z) {
                        UIUtils.updateLayout(viewFindViewById, -3, iDip2Px);
                    }
                    next.LIZLLL = xGTextView5;
                }
            } else {
                Context context3 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                XGTextView xGTextView6 = new XGTextView(context3);
                xGTextView6.setGravity(17);
                xGTextView6.setFontType(3);
                xGTextView6.setTypeface(Typeface.defaultFromStyle(1));
                xGTextView6.setTextColor(XGContextCompat.getColor(getContext(), R.color.__res_0x7f0605b5));
                xGTextView6.setText(next.LIZIZ);
                C1CM8.LIZ(xGTextView6);
                if (i3 == 1) {
                    linearLayout.setOrientation(1);
                    linearLayout.setDividerDrawable(XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873f4));
                    linearLayout.addView(xGTextView6, new LinearLayout.LayoutParams(-1, iDip2Px2));
                } else {
                    linearLayout.setOrientation(0);
                    linearLayout.setDividerDrawable(XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873f5));
                    linearLayout.addView(xGTextView6, new LinearLayout.LayoutParams(0, iDip2Px2, 1.0f));
                }
                if (z) {
                    UIUtils.updateLayout(viewFindViewById, -3, iDip2Px);
                }
                next.LIZLLL = xGTextView6;
            }
            XGTextView xGTextView7 = next.LIZLLL;
            if (xGTextView7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(xGTextView7, new ACListenerS19S0200000_6(this, next, 69));
            }
            r2 = 0;
        }
        if (!TextUtils.isEmpty(xGTextView.getText())) {
            UIUtils.setViewVisibility(xGTextView, r2);
            if (!TextUtils.isEmpty(xGTextView2.getText())) {
                UIUtils.setViewVisibility(xGTextView2, r2);
            }
            UIUtils.setViewVisibility(linearLayout, 8);
            return;
        }
        View viewFindViewById9 = findViewById(R.id.cu__res_0x7f0a16e6);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "findViewById(R.id.button_separator)");
        UIUtils.setViewVisibility(viewFindViewById9, r2);
        UIUtils.setViewVisibility(linearLayout, r2);
    }

    public static void INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(SSDialog sSDialog) {
        super.show();
        DialogLancet.injectIfEnable(sSDialog);
    }

    public static void INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(SSDialog sSDialog) {
        INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(sSDialog);
        C1254790ieI.LIZ(sSDialog);
    }

    public XGAlertDialog(C2208811BQe c2208811BQe) {
        super(c2208811BQe.LJIIJ, c2208811BQe.LJIIJJI);
        this.builder = c2208811BQe;
        this.needDefaultAnimation = c2208811BQe.LJIIIIZZ;
        this.dimAlpha = c2208811BQe.LJIIIZ;
        this.onCancelListener = null;
        this.onDismissListener = null;
    }

    public static void INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(SSDialog sSDialog) {
        Intrinsics.checkNotNull(sSDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(sSDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(sSDialog);
        }
        INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(sSDialog);
    }

    public static void INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(SSDialog sSDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(sSDialog);
        } else {
            ModalEventMonitor.record(3, sSDialog.getClass().getName());
            INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(sSDialog);
        }
    }

    public static void INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(SSDialog sSDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(sSDialog);
        if (sSDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((sSDialog instanceof BottomSheetDialog) || (sSDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (sSDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(sSDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(sSDialog);
    }

    @Override // com.ixigua.commonui.view.dialog.SSDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d440a);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(this.dimAlpha);
        }
        setCanceledOnTouchOutside(false);
        DialogInterface.OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener != null) {
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, onCancelListener);
        }
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, onDismissListener);
        }
        setupView();
    }

    public static void INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(SSDialog sSDialog) {
        INVOKESPECIAL_com_ixigua_commonui_uikit_dialog_XGAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(sSDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((sSDialog instanceof Dialog) && sSDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(sSDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (sSDialog instanceof Dialog) && sSDialog != null) {
                c2252541CzJ.LJIIIIZZ(sSDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (sSDialog instanceof Dialog) && sSDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(sSDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (sSDialog instanceof Dialog) && sSDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(sSDialog));
        }
    }
}
