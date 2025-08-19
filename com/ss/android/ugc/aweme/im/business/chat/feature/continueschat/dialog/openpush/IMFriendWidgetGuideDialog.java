package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush;

import X.C0FF8;
import X.C1123420fEP;
import X.C1254790ieI;
import X.C1669160tQd;
import X.C1723450uqC;
import X.C1865307Ce;
import X.C20433414qf;
import X.C20548015Lv;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS49S0100000_12;
import Y.ACListenerS62S0100000_25;
import Y.ACallableS412S0100000_25;
import Y.AContinuationS673S0100000_25;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.popviewmanager.debug.UnitUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMFriendWidgetGuideDialog extends BottomSheetDialog implements ByteXGenericLifecycleObserver {
    public static final C1123420fEP Companion = new Object() { // from class: X.0fEP
    };
    public final Activity activity;
    public final Lazy enableContinuesChatUI$delegate;
    public final Lazy fireWidgetHelper$delegate;
    public boolean hasRequestPermission;
    public final IMUser imUser;
    public final LifecycleOwner lifecycleOwner;
    public final SingleSessionInfo singleSessionInfo;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final boolean getHasRequestPermission() {
        return this.hasRequestPermission;
    }

    public final IMUser getImUser() {
        return this.imUser;
    }

    public final SingleSessionInfo getSingleSessionInfo() {
        return this.singleSessionInfo;
    }

    private final boolean getEnableContinuesChatUI() {
        return ((Boolean) this.enableContinuesChatUI$delegate.getValue()).booleanValue();
    }

    public final C20548015Lv getFireWidgetHelper() {
        return (C20548015Lv) this.fireWidgetHelper$delegate.getValue();
    }

    public final void playFloatGuideVideo() {
        PlatformAbility.LIZIZ.getUg().LJIILJJIL(this.activity);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
            Activity activity = this.activity;
            if (activity instanceof AppCompatActivity) {
                ((AppCompatActivity) activity).getLifecycle().removeObserver(this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.imf6", "dis", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        try {
            if (isShowing()) {
                dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.imf6", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.hasRequestPermission) {
            this.hasRequestPermission = false;
            if (C1669160tQd.LIZIZ()) {
                dismiss();
                playFloatGuideVideo();
            } else {
                dismiss();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                backToLauncher(context);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        float f;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        UnitUtils unitUtils = UnitUtils.INSTANCE;
        if (getEnableContinuesChatUI()) {
            f = 560.0f;
        } else {
            f = 476.0f;
        }
        BottomSheetBehavior.from(findViewById(R.id.ehu)).setPeekHeight(unitUtils.dp2px(f));
        PlatformAbility.LIZIZ.getUg().LIZ();
        C20548015Lv fireWidgetHelper = getFireWidgetHelper();
        SingleSessionInfo singleSessionInfo = this.singleSessionInfo;
        fireWidgetHelper.getClass();
        C20548015Lv.LIZJ(false, singleSessionInfo);
    }

    private final void initContinuesChatUI() {
        String uid;
        String secUid;
        String displayName;
        C0FF8 c0ff8 = new C0FF8();
        IMUser iMUser = this.imUser;
        String conversationId = null;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        c0ff8.LIZ.LIZ = uid;
        IMUser iMUser2 = this.imUser;
        if (iMUser2 != null) {
            secUid = iMUser2.getSecUid();
        } else {
            secUid = null;
        }
        c0ff8.LIZ.LIZIZ = secUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "IMFriendWidgetFireGuideDialog-initView";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 185));
        TextView textView = (TextView) findViewById(R.id.osw);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        IMUser iMUser3 = this.imUser;
        if (iMUser3 != null) {
            displayName = iMUser3.getDisplayName();
        } else {
            displayName = null;
        }
        sb.append(displayName);
        textView.setText(StringBuilderCache.release(sb));
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SingleSessionInfo singleSessionInfo = this.singleSessionInfo;
        if (singleSessionInfo != null) {
            conversationId = singleSessionInfo.getConversationId();
        }
        c20433414qfLIZ.LJII(conversationId);
        ImTask.callInBackground("IMFriendWidgetGuideDialog_initContinuesChatUI", new ACallableS412S0100000_25(this, 13)).continueWith(new AContinuationS673S0100000_25(this, 1), Task.UI_THREAD_EXECUTOR);
    }

    private final void initView() {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        ImImageView imImageView;
        View viewFindViewById = findViewById(R.id.cpn);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS62S0100000_25(this, 20));
        }
        IMResManager iMResManager = IMResManager.LIZ;
        ResFetchScene resFetchScene = ResFetchScene.WIDGET;
        iMResManager.getClass();
        String strLIZIZ = IMResManager.LIZIZ(resFetchScene, "guide@3x.png");
        if (strLIZIZ != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZIZ)) != null && (imImageView = (ImImageView) findViewById(R.id.m4x)) != null) {
            imImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.m4w), new ACListenerS49S0100000_12(this, 28));
        if (getEnableContinuesChatUI()) {
            initContinuesChatUI();
        }
    }

    public final void setHasRequestPermission(boolean z) {
        this.hasRequestPermission = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public final void backToLauncher(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.HOME");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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
        int i;
        String secUid;
        LifecycleOwner lifecycleOwner;
        super.onCreate(bundle);
        if (ImEnterChatFragmentExp.LIZIZ() && (lifecycleOwner = this.lifecycleOwner) != null) {
            lifecycleOwner.getLifecycle().addObserver(this);
        } else {
            Activity activity = this.activity;
            if (activity instanceof AppCompatActivity) {
                ((ComponentActivity) activity).getLifecycle().addObserver(this);
            }
        }
        if (getEnableContinuesChatUI()) {
            i = R.layout.__res_0x7f0d1786;
        } else {
            i = R.layout.__res_0x7f0d1787;
        }
        setContentView(i);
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
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        IMWidgetManager.LIZIZ = secUid;
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMFriendWidgetGuideDialog(Activity activity, LifecycleOwner lifecycleOwner, SingleSessionInfo singleSessionInfo) {
        IMUser fromUser;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.lifecycleOwner = lifecycleOwner;
        this.singleSessionInfo = singleSessionInfo;
        if (singleSessionInfo != null) {
            fromUser = singleSessionInfo.getFromUser();
        } else {
            fromUser = null;
        }
        this.imUser = fromUser;
        this.fireWidgetHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(328));
        this.enableContinuesChatUI$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    }
}
