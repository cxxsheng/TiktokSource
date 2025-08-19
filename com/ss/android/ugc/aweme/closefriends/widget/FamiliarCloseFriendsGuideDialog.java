package com.ss.android.ugc.aweme.closefriends.widget;

import X.C05AE;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FamiliarCloseFriendsGuideDialog extends BottomSheetDialog {
    public final FragmentActivity activity;
    public int peekHeight;
    public Function0<Unit> tryOnceBlock;

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final Function0<Unit> getTryOnceBlock() {
        return this.tryOnceBlock;
    }

    private final void initView() {
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        TextView textView = (TextView) findViewById(R.id.rh0);
        if (textView != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            textView.setText(brandService.getString(R.string.__res_0x7f112eba, BrandService.LIZIZ));
        }
        View viewFindViewById = findViewById(R.id.close);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1592));
            C05AE.LIZ(viewFindViewById, "关闭");
        }
        View viewFindViewById2 = findViewById(R.id.kbm);
        if (viewFindViewById2 != null && (observableThrottleClick2 = ViewKt.throttleClick(viewFindViewById2, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 674), 413));
        }
        View viewFindViewById3 = findViewById(R.id.rhz);
        if (viewFindViewById3 != null && (observableThrottleClick = ViewKt.throttleClick(viewFindViewById3, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 675), 413));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Lazy lazy = FamiliarCloseFriendsGuideDialogController.LIZ;
        if (AccountProxyService.get().userService().isLogin()) {
            Keva keva = (Keva) FamiliarCloseFriendsGuideDialogController.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("familiar_close_friends_guide_shown_key_");
            sb.append(AccountProxyService.get().userService().getCurUserId());
            keva.storeBoolean(StringBuilderCache.release(sb), true);
        }
        if (this.peekHeight == 0) {
            View viewFindViewById = findViewById(R.id.wg4);
            int measuredHeight = 0;
            if (viewFindViewById != null) {
                viewFindViewById.measure(0, 0);
                measuredHeight = viewFindViewById.getMeasuredHeight();
            }
            this.peekHeight = measuredHeight;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
            int peekHeight = this.peekHeight;
            if (peekHeight == 0) {
                peekHeight = bottomSheetBehaviorFrom.getPeekHeight();
            }
            bottomSheetBehaviorFrom.setPeekHeight(peekHeight);
        }
    }

    public final void setTryOnceBlock(Function0<Unit> function0) {
        this.tryOnceBlock = function0;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCloseFriendsGuideDialog(FragmentActivity activity) {
        super(activity, R.style.__res_0x7f12078b);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_widget_FamiliarCloseFriendsGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d10c5);
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        initView();
    }
}
