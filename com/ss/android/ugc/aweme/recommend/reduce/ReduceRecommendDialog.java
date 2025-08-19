package com.ss.android.ugc.aweme.recommend.reduce;

import X.AnonymousClass1164;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C19423010s5;
import X.C19423110s6;
import X.C19424510sK;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendApi;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ReduceRecommendDialog extends BottomSheetDialog {
    public static final C19424510sK Companion = new Object() { // from class: X.10sK
    };
    public final Activity activity;
    public Function0<Unit> callBack;
    public boolean confirm;
    public final boolean isRecommend;
    public DmtButton leftBt;
    public Function0<Unit> leftBtnClickCallBack;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public DmtButton rightBt;
    public Function0<Unit> rightBtnClickCallBack;
    public final int scene;

    public final Activity getActivity() {
        return this.activity;
    }

    public final Function0<Unit> getCallBack() {
        return this.callBack;
    }

    public final boolean getConfirm() {
        return this.confirm;
    }

    public final DmtButton getLeftBt() {
        return this.leftBt;
    }

    public final Function0<Unit> getLeftBtnClickCallBack() {
        return this.leftBtnClickCallBack;
    }

    public final DmtButton getRightBt() {
        return this.rightBt;
    }

    public final Function0<Unit> getRightBtnClickCallBack() {
        return this.rightBtnClickCallBack;
    }

    public final int getScene() {
        return this.scene;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }

    private final void addKeyCallback() {
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.10sI
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.mob("click_back");
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
    }

    private final void setBottomSheetCallback() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04rb
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 5) {
                        this.LIZ.mob("slide_down");
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f120730);
        }
        setBottomSheetCallback();
        addKeyCallback();
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View viewFindViewById = findViewById(R.id.ehu);
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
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

    private final void initView() {
        final boolean zIsRecUserNewSetting = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().isRecUserNewSetting();
        this.leftBt = (DmtButton) findViewById(R.id.uos);
        DmtButton dmtButton = (DmtButton) findViewById(R.id.uot);
        this.rightBt = dmtButton;
        if (dmtButton != null) {
            dmtButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        DmtButton dmtButton2 = this.rightBt;
        if (dmtButton2 != null) {
            dmtButton2.setBackgroundResource(R.drawable.__res_0x7f081348);
        }
        if (zIsRecUserNewSetting) {
            DmtButton dmtButton3 = this.rightBt;
            if (dmtButton3 != null) {
                dmtButton3.setText(getContext().getText(R.string.__res_0x7f111a05));
            }
            TextView textView = (TextView) findViewById(R.id.uov);
            if (textView != null) {
                textView.setText(getContext().getText(R.string.__res_0x7f111a07));
            }
            TextView textView2 = (TextView) findViewById(R.id.uou);
            if (textView2 != null) {
                textView2.setText(getContext().getText(R.string.__res_0x7f111a06));
            }
        }
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3625));
        }
        DmtButton dmtButton4 = this.leftBt;
        if (dmtButton4 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, dmtButton4, new ALambdaS922S0100000_38(this, 802));
        }
        DmtButton dmtButton5 = this.rightBt;
        if (dmtButton5 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, dmtButton5, new ALambdaS105S0110000_38(zIsRecUserNewSetting, this, 22));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.10sG
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i;
                Function0<Unit> callBack = this.getCallBack();
                if (callBack != null) {
                    callBack.invoke();
                }
                if (this.getConfirm()) {
                    AnonymousClass1164.LIZIZ.LJIIIIZZ().LIZIZ();
                }
                boolean z = false;
                if (this.getScene() == 0) {
                    int i2 = C19423010s5.LIZLLL;
                    C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
                    if (this.getConfirm()) {
                        c19423010s5LIZ.LIZJ.erase("CONTINUOUS_CLOSE_DIALOG");
                    } else {
                        Keva keva = c19423010s5LIZ.LIZJ;
                        keva.storeInt("CONTINUOUS_CLOSE_DIALOG", keva.getInt("CONTINUOUS_CLOSE_DIALOG", 0) + 1);
                    }
                }
                ReduceRecommendApi.Api api = ReduceRecommendApi.LIZ;
                Boolean boolValueOf = Boolean.valueOf(this.getConfirm());
                C19424510sK c19424510sK = ReduceRecommendDialog.Companion;
                int scene = this.getScene();
                c19424510sK.getClass();
                if (scene != 0) {
                    if (scene != 1) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                } else {
                    int i3 = C19423010s5.LIZLLL;
                    if (Intrinsics.areEqual(C19423110s6.LIZ().LIZIZ, "2")) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (zIsRecUserNewSetting && this.getConfirm()) {
                    z = true;
                }
                ReduceRecommendApi.LIZ(boolValueOf, numValueOf, z).subscribeOn(Schedulers.io()).subscribe();
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        String str;
        setContentView(R.layout.__res_0x7f0d09af);
        INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        mob("show");
        if (this.scene == 0) {
            int i = C19423010s5.LIZLLL;
            C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
            c19423010s5LIZ.getClass();
            String str2 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
            c19423010s5LIZ.LIZJ.storeInt(str2, c19423010s5LIZ.LIZJ.getInt(new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()), 0) + 1);
            Keva keva = c19423010s5LIZ.LIZJ;
            keva.storeInt("SHOWN_TIMES", keva.getInt("SHOWN_TIMES", 0) + 1);
            if (!c19423010s5LIZ.LIZJ.contains("FIRST_SHOW_DIALOG")) {
                c19423010s5LIZ.LIZJ.storeLong("FIRST_SHOW_DIALOG", System.currentTimeMillis());
            }
            c19423010s5LIZ.LIZJ.storeBoolean("REDUCE_RECOMMEND_ALREADY_SHOW", true);
            C19423010s5 c19423010s5LIZ2 = C19423110s6.LIZ();
            boolean z = this.isRecommend;
            if (c19423010s5LIZ2.LIZLLL() < 1) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                if (z) {
                    str = "homepage_hot";
                } else {
                    str = "homepage_familiar";
                }
                eventMapBuilder.appendParam("enter_from", str);
                eventMapBuilder.appendParam("card_type", "item");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("decrease_follow_card_trigger", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendKeva", "com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendKeva", "mob", "(Z)V", "0");
                String str3 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
                Keva keva2 = c19423010s5LIZ2.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TODAY_MOB_TIMES");
                sb.append(str3);
                keva2.storeInt(StringBuilderCache.release(sb), c19423010s5LIZ2.LIZLLL() + 1);
                c19423010s5LIZ2.LIZJ.storeBoolean("REDUCE_RECOMMEND_ALREADY_MOB", true);
            }
        }
    }

    public final void setCallBack(Function0<Unit> function0) {
        this.callBack = function0;
    }

    public final void setConfirm(boolean z) {
        this.confirm = z;
    }

    public final void setLeftBt(DmtButton dmtButton) {
        this.leftBt = dmtButton;
    }

    public final void setLeftBtnClickCallBack(Function0<Unit> function0) {
        this.leftBtnClickCallBack = function0;
    }

    public final void setRightBt(DmtButton dmtButton) {
        this.rightBt = dmtButton;
    }

    public final void setRightBtnClickCallBack(Function0<Unit> function0) {
        this.rightBtnClickCallBack = function0;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_recommend_reduce_ReduceRecommendDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final void mob(String str) {
        String str2;
        String str3;
        String str4;
        if (this.scene == 1) {
            str2 = "4";
            str3 = "big_card";
        } else {
            int i = C19423010s5.LIZLLL;
            str2 = C19423110s6.LIZ().LIZIZ;
            str3 = "item";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (this.isRecommend) {
            str4 = "homepage_hot";
        } else {
            str4 = "homepage_familiar";
        }
        eventMapBuilder.appendParam("enter_from", str4);
        eventMapBuilder.appendParam("event_type", str);
        eventMapBuilder.appendParam("card_type", str3);
        eventMapBuilder.appendParam("trigger_rule", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("decrease_follow_card", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog", "com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog", "mob", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReduceRecommendDialog(Activity activity, boolean z, int i) {
        super(activity, R.style.__res_0x7f1206f5);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.isRecommend = z;
        this.scene = i;
    }
}
