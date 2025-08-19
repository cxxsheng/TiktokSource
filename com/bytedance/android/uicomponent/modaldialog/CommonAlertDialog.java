package com.bytedance.android.uicomponent.modaldialog;

import X.C06SV;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1263404qD;
import X.C1865307Ce;
import X.C1872707Fa;
import X.C1872807Fb;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0201000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CommonAlertDialog extends Dialog {
    public static final C1872807Fb Companion = new Object() { // from class: X.07Fb
    };
    public final C1872707Fa builder;
    public View view;

    public void com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = (int) C06SV.LIZ(getContext(), 280.0f);
                    attributes.height = -2;
                    attributes.gravity = 17;
                }
            } else {
                attributes = null;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommonAlertDialog commonAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commonAlertDialog, false);
        }
        commonAlertDialog.com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog__hide$___twin___();
    }

    public static void com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommonAlertDialog commonAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commonAlertDialog, true);
        }
        commonAlertDialog.com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommonAlertDialog commonAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commonAlertDialog, false);
        }
        commonAlertDialog.com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private final void commonConfigForVerticalAction(TextView textView) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e50));
        layoutParams.setMargins((int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e5a), 0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e5a), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setGravity(17);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View view = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(this.builder.LJIILIIL, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.view = viewInflate;
        setContentView(viewInflate);
        setCancelable(true);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        } else {
            view = view2;
        }
        initView(view);
        setCanceledOnTouchOutside(this.builder.LJIIJ);
    }

    public final void updateFirstActionText(CharSequence charSequence) {
        View childAt;
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej);
        if (viewGroup != null && (childAt = viewGroup.getChildAt(0)) != null && (childAt instanceof TextView)) {
            ((TextView) childAt).setText(charSequence);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_uicomponent_modaldialog_CommonAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    private final void initView(View view) {
        boolean z;
        ViewGroup viewGroup;
        Float f = this.builder.LJI;
        if (f != null) {
            float fFloatValue = f.floatValue();
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) C06SV.LIZ(getContext(), fFloatValue);
        }
        Float f2 = this.builder.LJII;
        if (f2 != null) {
            float fFloatValue2 = f2.floatValue();
            Float f3 = this.builder.LJIIIIZZ;
            if (f3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container).setPadding((int) C06SV.LIZ(getContext(), fFloatValue2), 0, (int) C06SV.LIZ(getContext(), f3.floatValue()), 0);
            }
        }
        C1872707Fa c1872707Fa = this.builder;
        View view2 = c1872707Fa.LJ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container));
            if (view2.getParent() != null) {
                ViewParent parent = view2.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                }
            }
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container)).addView(view2);
        } else {
            String str = c1872707Fa.LIZIZ;
            if (str != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(str);
            }
            String str2 = this.builder.LIZJ;
            if (str2 != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content)).setText(str2);
            }
            C1872707Fa c1872707Fa2 = this.builder;
            String str3 = c1872707Fa2.LIZLLL;
            if (str3 != null) {
                Function2<? super SimpleDraweeView, ? super String, Unit> function2 = c1872707Fa2.LJIIL;
                if (function2 != null) {
                    function2.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon), str3);
                }
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon)).setVisibility(0);
            }
            String str4 = this.builder.LIZIZ;
            if (str4 != null && str4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title).setVisibility(8);
            }
            String str5 = this.builder.LIZLLL;
            if (str5 == null || str5.length() == 0) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon)).setVisibility(8);
            }
        }
        List<? extends C1263404qD> list = this.builder.LJFF;
        if (list != null) {
            if (list.isEmpty()) {
                return;
            }
            if (list.size() == 2) {
                addHorizonActionView(view, list);
            } else {
                addVerticalActionView(view, list);
            }
        }
        if (!this.builder.LJIIIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider).setVisibility(4);
        }
        Integer num = this.builder.LJIIJJI;
        if (num != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmz).setBackground(getContext().getDrawable(num.intValue()));
        }
    }

    private final void setForceTypeface(C1263404qD c1263404qD, TextView textView) {
        Typeface typeface = c1263404qD.LIZLLL;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
    }

    public CommonAlertDialog(Context context, C1872707Fa c1872707Fa) {
        super(context, R.style.__res_0x7f120cb6);
        this.builder = c1872707Fa;
    }

    private final void addVerticalActionView(View view, List<? extends C1263404qD> list) {
        int i;
        ((LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).setOrientation(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            TextView textView = new TextView(getContext());
            Context context = getContext();
            if (i2 == 0) {
                i = R.style.__res_0x7f120cb1;
            } else {
                i = R.style.__res_0x7f120cb2;
            }
            textView.setTextAppearance(context, i);
            if (i2 == 0) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
            }
            String str = list.get(i2).LIZIZ;
            if (str != null && str.length() != 0) {
                textView.setText(list.get(i2).LIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0201000_2(i2, list, this, 5));
                commonConfigForVerticalAction(textView);
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).addView(textView);
                if (i2 != CollectionsKt__CollectionsKt.getLastIndex(list)) {
                    View view2 = new View(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(-1, (int) Math.floor(getContext().getResources().getDimension(R.dimen.__res_0x7f070e58) + 0.5d)));
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622db));
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).addView(view2);
                }
                setForceTypeface(list.get(i2), textView);
            }
        }
    }

    private final void addHorizonActionView(View view, List<? extends C1263404qD> list) {
        ((LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).setOrientation(0);
        TextView textView = new TextView(getContext());
        textView.setTextAppearance(getContext(), R.style.__res_0x7f120cb2);
        textView.setText(list.get(0).LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(list, this, 173));
        textView.setGravity(17);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).addView(textView);
        View view2 = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams((int) Math.floor(getContext().getResources().getDimension(R.dimen.__res_0x7f070e4f) + 0.5d), (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e50)));
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622db));
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).addView(view2);
        TextView textView2 = new TextView(getContext());
        textView2.setTextAppearance(getContext(), R.style.__res_0x7f120cb1);
        textView2.setText(list.get(1).LIZIZ);
        textView2.setTypeface(Typeface.defaultFromStyle(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(list, this, 174));
        textView2.setGravity(17);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ej)).addView(textView2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e50), 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e50), 1.0f);
        textView.setPadding((int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e5a), 0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e5a), 0);
        textView2.setPadding((int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e5a), 0, (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070e5a), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        setForceTypeface(list.get(0), textView);
        setForceTypeface(list.get(1), textView2);
    }
}
