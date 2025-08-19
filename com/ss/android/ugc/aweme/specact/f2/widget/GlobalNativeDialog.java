package com.ss.android.ugc.aweme.specact.f2.widget;

import X.C1261570ipE;
import X.C1FR3;
import X.C2310941FQz;
import X.C818860VxZ;
import X.InterfaceC1288804uJ;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS635S0100000_29;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class GlobalNativeDialog {
    public static final /* synthetic */ KProperty<Object>[] LJIILJJIL;
    public final GDialog LIZ;
    public final ReadWriteProperty LIZIZ;
    public final ReadWriteProperty LIZJ;
    public final ReadWriteProperty LIZLLL;
    public final ReadWriteProperty LJ;
    public final ReadWriteProperty LJFF;
    public final ReadWriteProperty LJI;
    public final ReadWriteProperty LJII;
    public final ReadWriteProperty LJIIIIZZ;
    public final String LJIIIZ;
    public final InterfaceC1288804uJ LJIIJ;
    public final View.OnClickListener LJIIJJI;
    public final C1FR3 LJIIL;
    public final Function2<View, MotionEvent, Boolean> LJIILIIL;

    public final View LIZ() {
        return (View) this.LIZIZ.getValue(this, LJIILJJIL[0]);
    }

    public final TextView LIZIZ() {
        return (TextView) this.LJFF.getValue(this, LJIILJJIL[4]);
    }

    /* loaded from: classes23.dex */
    public final class GDialog extends Dialog {
        public final /* synthetic */ GlobalNativeDialog this$0;

        public void com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        private final void setTranslucentStatus() {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setType(1999);
                window.setStatusBarColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GDialog gDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(gDialog, false);
            }
            gDialog.com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GDialog gDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(gDialog, true);
            }
            gDialog.com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GDialog gDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(gDialog, false);
            }
            gDialog.com_ss_android_ugc_aweme_specact_f2_widget_GlobalNativeDialog$GDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(this.this$0.LIZ());
            Window window = getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(R.color.transparent);
            }
            setTranslucentStatus();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GDialog(GlobalNativeDialog globalNativeDialog, Context context) {
            super(context, com.ss.android.ugc.aweme.R.style.__res_0x7f120698);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = globalNativeDialog;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "contentView", "getContentView()Landroid/view/View;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "rlMask", "getRlMask()Landroidx/constraintlayout/widget/ConstraintLayout;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "ivBackground", "getIvBackground()Landroid/widget/ImageView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "ivClose", "getIvClose()Landroid/widget/ImageView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "tvDNDBtn", "getTvDNDBtn()Landroid/widget/TextView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "ivPrimaryBtn", "getIvPrimaryBtn()Landroid/widget/ImageView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "tvPrimaryBtn", "getTvPrimaryBtn()Landroid/widget/TextView;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(GlobalNativeDialog.class, "rlPrimaryBtnLayout", "getRlPrimaryBtnLayout()Landroid/widget/RelativeLayout;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        LJIILJJIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8};
    }

    public GlobalNativeDialog(C2310941FQz c2310941FQz) {
        Delegates delegates = Delegates.INSTANCE;
        ReadWriteProperty readWritePropertyNotNull = delegates.notNull();
        this.LIZIZ = readWritePropertyNotNull;
        ReadWriteProperty readWritePropertyNotNull2 = delegates.notNull();
        this.LIZJ = readWritePropertyNotNull2;
        ReadWriteProperty readWritePropertyNotNull3 = delegates.notNull();
        this.LIZLLL = readWritePropertyNotNull3;
        ReadWriteProperty readWritePropertyNotNull4 = delegates.notNull();
        this.LJ = readWritePropertyNotNull4;
        ReadWriteProperty readWritePropertyNotNull5 = delegates.notNull();
        this.LJFF = readWritePropertyNotNull5;
        ReadWriteProperty readWritePropertyNotNull6 = delegates.notNull();
        this.LJI = readWritePropertyNotNull6;
        ReadWriteProperty readWritePropertyNotNull7 = delegates.notNull();
        this.LJII = readWritePropertyNotNull7;
        ReadWriteProperty readWritePropertyNotNull8 = delegates.notNull();
        this.LJIIIIZZ = readWritePropertyNotNull8;
        AFLambdaS414S0000000_1 aFLambdaS414S0000000_1 = AFLambdaS414S0000000_1.get$arr$(106);
        this.LJIILIIL = aFLambdaS414S0000000_1;
        Context context = c2310941FQz.LIZ;
        this.LJIIIZ = c2310941FQz.LIZIZ;
        Bitmap bitmap = c2310941FQz.LJ;
        int i = c2310941FQz.LJI;
        Bitmap bitmap2 = c2310941FQz.LJFF;
        String str = c2310941FQz.LIZJ;
        int i2 = c2310941FQz.LJII;
        String str2 = c2310941FQz.LIZLLL;
        int i3 = c2310941FQz.LJIIIIZZ;
        this.LJIIJ = c2310941FQz.LJIIIZ;
        this.LJIIJJI = c2310941FQz.LJIIJ;
        this.LJIIL = c2310941FQz.LJIILIIL;
        View viewInflate = LayoutInflater.from(context).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d1475, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        KProperty<?>[] kPropertyArr = LJIILJJIL;
        readWritePropertyNotNull.setValue(this, kPropertyArr[0], viewInflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id.wcg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        readWritePropertyNotNull2.setValue(this, kPropertyArr[1], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id.jdt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        readWritePropertyNotNull3.setValue(this, kPropertyArr[2], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id.um6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        readWritePropertyNotNull8.setValue(this, kPropertyArr[7], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id.nde);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        readWritePropertyNotNull6.setValue(this, kPropertyArr[5], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id._20a_res_0x7f0abc31);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        readWritePropertyNotNull7.setValue(this, kPropertyArr[6], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id._2sf_res_0x7f0abaf3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        readWritePropertyNotNull5.setValue(this, kPropertyArr[4], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZ(), com.ss.android.ugc.aweme.R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        readWritePropertyNotNull4.setValue(this, kPropertyArr[3], viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        ((View) readWritePropertyNotNull2.getValue(this, kPropertyArr[1])).setBackgroundColor(i);
        ((ImageView) readWritePropertyNotNull3.getValue(this, kPropertyArr[2])).setImageBitmap(bitmap);
        ((ImageView) readWritePropertyNotNull6.getValue(this, kPropertyArr[5])).setImageBitmap(bitmap2);
        ((TextView) readWritePropertyNotNull7.getValue(this, kPropertyArr[6])).setTextColor(i2);
        ((TextView) readWritePropertyNotNull7.getValue(this, kPropertyArr[6])).setText(str);
        if (TextUtils.isEmpty(str2)) {
            LIZIZ().setText("");
            LIZIZ().setVisibility(4);
        } else {
            LIZIZ().setText(str2);
            LIZIZ().setTextColor(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZIZ(), new ACListenerS40S0100000_2(this, 4027));
            LIZIZ().setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) readWritePropertyNotNull8.getValue(this, kPropertyArr[7]), new ACListenerS40S0100000_2(this, 4028));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) readWritePropertyNotNull3.getValue(this, kPropertyArr[2]), new ACListenerS40S0100000_2(this, 4029));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) readWritePropertyNotNull4.getValue(this, kPropertyArr[3]), new ACListenerS40S0100000_2(this, 4030));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) readWritePropertyNotNull8.getValue(this, kPropertyArr[7]), new ATListenerS635S0100000_29((Function2) aFLambdaS414S0000000_1, 11));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZIZ(), new ATListenerS635S0100000_29((Function2) aFLambdaS414S0000000_1, 11));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) readWritePropertyNotNull4.getValue(this, kPropertyArr[3]), new ATListenerS635S0100000_29((Function2) aFLambdaS414S0000000_1, 11));
        GDialog gDialog = new GDialog(this, context);
        this.LIZ = gDialog;
        Intrinsics.checkNotNull(gDialog);
        gDialog.setOnCancelListener(c2310941FQz.LJIIJJI);
        Intrinsics.checkNotNull(gDialog);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(gDialog, c2310941FQz.LJIIL);
    }
}
