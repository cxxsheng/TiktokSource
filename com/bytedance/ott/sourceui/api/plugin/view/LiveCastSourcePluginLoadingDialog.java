package com.bytedance.ott.sourceui.api.plugin.view;

import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.common.view.CastDialog;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.interfaces.IMatchRoomLandScapeAnimCallback;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener;
import com.bytedance.ott.sourceui.api.utils.CastSourceUIUtilsKt;
import com.bytedance.ott.sourceui.api.utils.extension.PrimitivesUIExtKt;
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
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class LiveCastSourcePluginLoadingDialog extends CastDialog implements DialogInterface.OnDismissListener {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static WeakReference<LiveCastSourcePluginLoadingDialog> searchDialogInst;
    public FrameLayout contentFl;
    public final ICastPluginLoader controller;
    public LiveCastSourcePluginLoadingDialog$controllerLoadedListener$1 controllerLoadedListener;
    public final ICastSourceUIDepend depend;
    public boolean hasLoggedPageShow;
    public boolean hideNavBarForLandscape;
    public boolean hideNavBarForPortrait;
    public final LiveScreenMode liveScreenMode;
    public long loadPluginTimestamp;
    public LiveCastSourcePluginLoadingView pluginLoadingView;
    public final int screenHeight;
    public final int screenWidth;
    public View searchView;
    public final Lazy searchViewOpt$delegate;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[LiveScreenMode.values().length];
            $EnumSwitchMapping$0 = iArr;
            LiveScreenMode liveScreenMode = LiveScreenMode.FULL_SCREEN;
            iArr[liveScreenMode.ordinal()] = 1;
            int[] iArr2 = new int[LiveScreenMode.values().length];
            $EnumSwitchMapping$1 = iArr2;
            LiveScreenMode liveScreenMode2 = LiveScreenMode.PORTRAIT_SCREEN;
            iArr2[liveScreenMode2.ordinal()] = 1;
            LiveScreenMode liveScreenMode3 = LiveScreenMode.LANDSCAPE_SCREEN;
            iArr2[liveScreenMode3.ordinal()] = 2;
            iArr2[liveScreenMode.ordinal()] = 3;
            int[] iArr3 = new int[LiveScreenMode.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[liveScreenMode.ordinal()] = 1;
            iArr3[liveScreenMode2.ordinal()] = 2;
            iArr3[liveScreenMode3.ordinal()] = 3;
        }
    }

    private final boolean getSearchViewOpt() {
        Lazy lazy = this.searchViewOpt$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    private final int getLayout() {
        if (WhenMappings.$EnumSwitchMapping$0[this.liveScreenMode.ordinal()] != 1) {
            return R.layout.__res_0x7f0d3576;
        }
        return R.layout.__res_0x7f0d3575;
    }

    private final boolean isPad() {
        Boolean boolIsPad;
        ICastSourceUIDepend iCastSourceUIDepend = this.depend;
        if (iCastSourceUIDepend != null) {
            boolIsPad = iCastSourceUIDepend.isPad();
        } else {
            boolIsPad = null;
        }
        return Intrinsics.areEqual(boolIsPad, Boolean.TRUE);
    }

    @Override // com.bytedance.ott.sourceui.api.common.view.CastDialog, android.app.Dialog
    public void show() {
        IMatchRoomLandScapeAnimCallback matchRoomLandScapeAnimCallback;
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        ICastSourceUIDepend iCastSourceUIDepend = this.depend;
        if (iCastSourceUIDepend != null && (matchRoomLandScapeAnimCallback = iCastSourceUIDepend.getMatchRoomLandScapeAnimCallback()) != null) {
            matchRoomLandScapeAnimCallback.showDialog(Integer.valueOf(PrimitivesUIExtKt.getDpInt(375)), this);
        }
    }

    public static final class Companion {
        public final boolean close() {
            LiveCastSourcePluginLoadingDialog liveCastSourcePluginLoadingDialog;
            WeakReference<LiveCastSourcePluginLoadingDialog> weakReference = LiveCastSourcePluginLoadingDialog.searchDialogInst;
            if (weakReference != null && (liveCastSourcePluginLoadingDialog = weakReference.get()) != null) {
                try {
                    if (liveCastSourcePluginLoadingDialog.isShowing()) {
                        liveCastSourcePluginLoadingDialog.dismiss();
                        return true;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.LiveCastSourcePluginLoadingDialog$Companion", "clo", "java/lang/Exception", ProfileManager.VERSION);
                    CastSourceUILog.INSTANCE.e("LiveCastSourcePluginLoadingDialog", "dialog dimiss error: " + e);
                    return true;
                }
            }
            return false;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LiveCastSourcePluginLoadingDialog.class), "searchViewOpt", "getSearchViewOpt()Z");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public final void showSearchView() {
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if (config != null && config.getPluginLoadingTest() == 2) {
            return;
        }
        LivePluginLoadingCastSourceUIDepend livePluginLoadingCastSourceUIDepend = new LivePluginLoadingCastSourceUIDepend(new WeakReference(this), this.depend);
        int i = WhenMappings.$EnumSwitchMapping$2[this.liveScreenMode.ordinal()];
        View castLandscapeSearchView2$default = null;
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ICastPluginLoader iCastPluginLoader = this.controller;
            if (iCastPluginLoader != null) {
                castLandscapeSearchView2$default = iCastPluginLoader.getCastSearchView(getContext(), livePluginLoadingCastSourceUIDepend);
            }
        } else {
            ICastPluginLoader iCastPluginLoader2 = this.controller;
            if (iCastPluginLoader2 != null) {
                castLandscapeSearchView2$default = ICastPluginLoader.DefaultImpls.getCastLandscapeSearchView2$default(iCastPluginLoader2, getContext(), livePluginLoadingCastSourceUIDepend, false, 4, null);
            }
        }
        this.searchView = castLandscapeSearchView2$default;
        if (castLandscapeSearchView2$default != null) {
            FrameLayout frameLayout = this.contentFl;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            FrameLayout frameLayout2 = this.contentFl;
            if (frameLayout2 != null) {
                frameLayout2.addView(castLandscapeSearchView2$default);
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.view.CastDialog, android.app.Dialog
    public void onStart() throws JSONException {
        Context context;
        float f;
        int iDip2Px;
        Integer searchViewTargetHeight;
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        boolean z = false;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            int i = WhenMappings.$EnumSwitchMapping$1[this.liveScreenMode.ordinal()];
            Boolean boolIsPad = null;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, Integer.MIN_VALUE, Integer.MIN_VALUE);
                        window.setWindowAnimations(R.style.__res_0x7f1208fd);
                        ICastSourceUIDepend iCastSourceUIDepend = this.depend;
                        if (iCastSourceUIDepend != null) {
                            boolIsPad = iCastSourceUIDepend.isPad();
                        }
                        if (Intrinsics.areEqual(boolIsPad, Boolean.TRUE)) {
                            setPadLayoutParams(window);
                        } else {
                            window.setGravity(5);
                            window.setLayout(-2, -1);
                        }
                    }
                } else {
                    window.setWindowAnimations(R.style.__res_0x7f1208fc);
                    ICastSourceUIDepend iCastSourceUIDepend2 = this.depend;
                    if (iCastSourceUIDepend2 != null) {
                        boolIsPad = iCastSourceUIDepend2.isPad();
                    }
                    if (Intrinsics.areEqual(boolIsPad, Boolean.TRUE)) {
                        setPadLayoutParams(window);
                    } else {
                        window.setGravity(80);
                        ICastSourceUIDepend iCastSourceUIDepend3 = this.depend;
                        if (iCastSourceUIDepend3 != null && (searchViewTargetHeight = iCastSourceUIDepend3.getSearchViewTargetHeight()) != null) {
                            iDip2Px = searchViewTargetHeight.intValue();
                        } else {
                            iDip2Px = (int) CastSourceUIUtilsKt.dip2Px(getContext(), 432.0f);
                        }
                        window.setLayout(-1, iDip2Px);
                    }
                }
            } else {
                window.setWindowAnimations(R.style.__res_0x7f1208fc);
                ICastSourceUIDepend iCastSourceUIDepend4 = this.depend;
                if (iCastSourceUIDepend4 != null) {
                    boolIsPad = iCastSourceUIDepend4.isPad();
                }
                if (Intrinsics.areEqual(boolIsPad, Boolean.TRUE)) {
                    setPadLayoutParams(window);
                } else {
                    window.setGravity(80);
                    if (getSearchViewOpt()) {
                        context = getContext();
                        f = 406.0f;
                    } else {
                        context = getContext();
                        f = 340.0f;
                    }
                    window.setLayout(-1, (int) CastSourceUIUtilsKt.dip2Px(context, f));
                }
            }
        }
        if (!this.hasLoggedPageShow) {
            this.hasLoggedPageShow = true;
            CastSourceUIApiAppLogEvent castSourceUIApiAppLogEvent = CastSourceUIApiAppLogEvent.INSTANCE;
            ICastSourceUIDepend iCastSourceUIDepend5 = this.depend;
            if (this.liveScreenMode == LiveScreenMode.FULL_SCREEN) {
                z = true;
            }
            castSourceUIApiAppLogEvent.sendPluginPageShow(iCastSourceUIDepend5, z);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CastDialog castDialog) {
        super.show();
        DialogLancet.injectIfEnable(castDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CastDialog castDialog) {
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(castDialog);
        C1254790ieI.LIZ(castDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(CastDialog castDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(castDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CastDialog castDialog) {
        Intrinsics.checkNotNull(castDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(castDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(castDialog);
        }
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(castDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CastDialog castDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(castDialog);
        } else {
            ModalEventMonitor.record(3, castDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(castDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CastDialog castDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(castDialog);
        if (castDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((castDialog instanceof BottomSheetDialog) || (castDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (castDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(castDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(castDialog);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        LiveCastSourcePluginLoadingDialog liveCastSourcePluginLoadingDialog;
        IMatchRoomLandScapeAnimCallback matchRoomLandScapeAnimCallback;
        WeakReference<LiveCastSourcePluginLoadingDialog> weakReference = searchDialogInst;
        if (weakReference != null) {
            liveCastSourcePluginLoadingDialog = weakReference.get();
        } else {
            liveCastSourcePluginLoadingDialog = null;
        }
        if (Intrinsics.areEqual(liveCastSourcePluginLoadingDialog, this)) {
            if (CastSourceUIManager.INSTANCE.getCastingDevice() == null) {
                CastSourceUIApiAppLogEvent.INSTANCE.exit();
            }
            ICastSourceUIDepend iCastSourceUIDepend = this.depend;
            if (iCastSourceUIDepend != null && (matchRoomLandScapeAnimCallback = iCastSourceUIDepend.getMatchRoomLandScapeAnimCallback()) != null) {
                matchRoomLandScapeAnimCallback.dismissDialog();
            }
            WeakReference<LiveCastSourcePluginLoadingDialog> weakReference2 = searchDialogInst;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CastDialog castDialog) {
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(castDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((castDialog instanceof Dialog) && castDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(castDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (castDialog instanceof Dialog) && castDialog != null) {
                c2252541CzJ.LJIIIIZZ(castDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (castDialog instanceof Dialog) && castDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(castDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (castDialog instanceof Dialog) && castDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(castDialog));
        }
    }

    public final void setPadLayoutParams(Window window) {
        if (!isPad()) {
            return;
        }
        window.setGravity(8388693);
        window.setLayout((int) CastSourceUIUtilsKt.dip2Px(window.getContext(), 375.0f), (int) CastSourceUIUtilsKt.dip2Px(window.getContext(), 432.0f));
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.horizontalMargin = PrimitivesUIExtKt.getDp(20) / this.screenWidth;
            attributes.verticalMargin = PrimitivesUIExtKt.getDp(20) / this.screenHeight;
            window.setAttributes(attributes);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        LiveCastSourcePluginLoadingDialog liveCastSourcePluginLoadingDialog;
        requestWindowFeature(1);
        super.onCreate(bundle);
        WeakReference<LiveCastSourcePluginLoadingDialog> weakReference = searchDialogInst;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<LiveCastSourcePluginLoadingDialog> weakReference2 = searchDialogInst;
            if (weakReference2 != null && (liveCastSourcePluginLoadingDialog = weakReference2.get()) != null) {
                try {
                    if (liveCastSourcePluginLoadingDialog.isShowing()) {
                        liveCastSourcePluginLoadingDialog.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.LiveCastSourcePluginLoadingDialog", "oc", "java/lang/Exception", ProfileManager.VERSION);
                    CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dismiss dialog error: ");
                    sb.append(e);
                    castSourceUILog.e("LiveCastSourcePluginLoadingDialog", StringBuilderCache.release(sb));
                }
            }
            WeakReference<LiveCastSourcePluginLoadingDialog> weakReference3 = searchDialogInst;
            if (weakReference3 != null) {
                weakReference3.clear();
            }
        }
        searchDialogInst = new WeakReference<>(this);
        setContentView(getLayout());
        this.contentFl = (FrameLayout) findViewById(R.id.e4f);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        LiveCastSourcePluginLoadingView liveCastSourcePluginLoadingView = new LiveCastSourcePluginLoadingView(context, this.depend, this.liveScreenMode, this.controller) { // from class: com.bytedance.ott.sourceui.api.plugin.view.LiveCastSourcePluginLoadingDialog.onCreate.2
            public boolean com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog$onCreate$2__onTouchEvent$___twin___(MotionEvent motionEvent) {
                return super.onTouchEvent(motionEvent);
            }

            @Override // com.bytedance.ott.sourceui.api.plugin.view.LiveCastSourcePluginLoadingView, com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                return com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
            }

            @Override // android.view.View
            public void onConfigurationChanged(Configuration configuration) {
                super.onConfigurationChanged(configuration);
                Window window = LiveCastSourcePluginLoadingDialog.this.getWindow();
                if (window != null) {
                    LiveCastSourcePluginLoadingDialog.this.setPadLayoutParams(window);
                }
            }

            public static boolean com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AnonymousClass2 anonymousClass2, MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(anonymousClass2.com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog$onCreate$2__onTouchEvent$___twin___(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, anonymousClass2);
                            return zBooleanValue;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ott.sou1.api.plu.v.LiveCastSourcePluginLoadingDialog$onCreate$2", "com_bytedance_ott_sourceui_api_plugin_view_LiveCastSourcePluginLoadingDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.pluginLoadingView = liveCastSourcePluginLoadingView;
        liveCastSourcePluginLoadingView.setOnBackClick(new ALambdaS879S0100000_48(this, 36));
        LiveCastSourcePluginLoadingView liveCastSourcePluginLoadingView2 = this.pluginLoadingView;
        if (liveCastSourcePluginLoadingView2 != null) {
            liveCastSourcePluginLoadingView2.setOnRetryClick(new ALambdaS879S0100000_48(this, 37));
        }
        FrameLayout frameLayout = this.contentFl;
        if (frameLayout != null) {
            frameLayout.addView(this.pluginLoadingView);
        }
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader == null) {
            LiveCastSourcePluginLoadingView liveCastSourcePluginLoadingView3 = this.pluginLoadingView;
            if (liveCastSourcePluginLoadingView3 != null) {
                liveCastSourcePluginLoadingView3.updateViewStatus(2);
            }
        } else {
            if (iCastPluginLoader.hasLoadedController()) {
                showSearchView();
                return;
            }
            iCastPluginLoader.setPluginLoadListener(this.controllerLoadedListener);
            this.loadPluginTimestamp = SystemClock.uptimeMillis();
            ICastPluginLoader iCastPluginLoader2 = this.controller;
            if (iCastPluginLoader2 != null) {
                ICastPluginLoader.DefaultImpls.loadPlugin$default(iCastPluginLoader2, false, 1, null);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Configuration configuration;
        super.onWindowFocusChanged(z);
        if (z) {
            CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustWindowLayout: hideNavBarForLandscape=");
            sb.append(this.hideNavBarForLandscape);
            sb.append(", hideNavBarForPortrait=");
            sb.append(this.hideNavBarForPortrait);
            castSourceUILog.d("LiveCastSourcePluginLoadingDialog", StringBuilderCache.release(sb));
            Window window = getWindow();
            Boolean boolIsPad = null;
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                if (this.hideNavBarForLandscape && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                    Window window2 = getWindow();
                    if (window2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 201327616);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 4 | 1024 | 2 | 512);
                }
            } else if (this.hideNavBarForPortrait && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 2 | 512);
            }
            if (this.liveScreenMode == LiveScreenMode.FULL_SCREEN) {
                ICastSourceUIDepend iCastSourceUIDepend = this.depend;
                if (iCastSourceUIDepend != null) {
                    boolIsPad = iCastSourceUIDepend.isPad();
                }
                if (!Intrinsics.areEqual(boolIsPad, Boolean.TRUE)) {
                    Window window3 = getWindow();
                    if (window3 != null) {
                        window3.setGravity(5);
                    }
                    Window window4 = getWindow();
                    if (window4 != null) {
                        window4.setLayout(-2, -1);
                    }
                }
            }
        }
    }

    public static final class LivePluginLoadingCastSourceUIDepend extends CastSourceUIDependWrapper {
        public ICastSourceUIDepend depend;
        public final WeakReference<Dialog> dialogWR;

        public LivePluginLoadingCastSourceUIDepend(WeakReference<Dialog> weakReference, ICastSourceUIDepend iCastSourceUIDepend) {
            super(iCastSourceUIDepend);
            this.dialogWR = weakReference;
            this.depend = iCastSourceUIDepend;
        }

        @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
        public boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
            ICastSourceUIDepend iCastSourceUIDepend = this.depend;
            if (iCastSourceUIDepend != null) {
                return iCastSourceUIDepend.useRouteOutCertIdToIntent(context, intent);
            }
            return false;
        }

        @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
        public void onSearchPageClose(Context context, boolean z, int i) {
            Dialog dialog = this.dialogWR.get();
            if (dialog != null) {
                try {
                    if (dialog.isShowing()) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.liv376", "oseapagclo", "java/lang/Exception", ProfileManager.VERSION);
                    CastSourceUILog.INSTANCE.e("LiveCastSourcePluginLoadingDialog", "dismiss dialog error: " + e);
                }
            }
            super.onSearchPageClose(context, z, i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.ott.sourceui.api.plugin.view.LiveCastSourcePluginLoadingDialog$controllerLoadedListener$1] */
    public LiveCastSourcePluginLoadingDialog(Context context, ICastPluginLoader iCastPluginLoader, ICastSourceUIDepend iCastSourceUIDepend, LiveScreenMode liveScreenMode) {
        int i;
        int i2;
        Object obj;
        boolean zBooleanValue;
        Object obj2;
        Map<Integer, Object> options;
        Map<Integer, Object> options2;
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2;
        super(context);
        this.controller = iCastPluginLoader;
        this.depend = iCastSourceUIDepend;
        this.liveScreenMode = liveScreenMode;
        Resources resources = context.getResources();
        if (resources != null && (displayMetrics2 = resources.getDisplayMetrics()) != null) {
            i = displayMetrics2.widthPixels;
        } else {
            i = 0;
        }
        this.screenWidth = i;
        Resources resources2 = context.getResources();
        if (resources2 != null && (displayMetrics = resources2.getDisplayMetrics()) != null) {
            i2 = displayMetrics.heightPixels;
        } else {
            i2 = 0;
        }
        this.screenHeight = i2;
        if (iCastSourceUIDepend != null && (options2 = iCastSourceUIDepend.getOptions()) != null) {
            obj = options2.get(100000);
        } else {
            obj = null;
        }
        Boolean bool = (Boolean) (obj instanceof Boolean ? obj : null);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.hideNavBarForLandscape = zBooleanValue;
        if (iCastSourceUIDepend != null && (options = iCastSourceUIDepend.getOptions()) != null) {
            obj2 = options.get(100001);
        } else {
            obj2 = null;
        }
        Boolean bool2 = (Boolean) (obj2 instanceof Boolean ? obj2 : null);
        this.hideNavBarForPortrait = bool2 != null ? bool2.booleanValue() : false;
        this.controllerLoadedListener = new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.plugin.view.LiveCastSourcePluginLoadingDialog$controllerLoadedListener$1
            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onSuccess() throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, true, 0, null, "cast");
                this.this$0.showSearchView();
            }

            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onFailed(int i3, String str) throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, false, i3, str, "cast");
                LiveCastSourcePluginLoadingView liveCastSourcePluginLoadingView = this.this$0.pluginLoadingView;
                if (liveCastSourcePluginLoadingView != null) {
                    liveCastSourcePluginLoadingView.updateViewStatus(2);
                }
            }
        };
        this.searchViewOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(27));
    }
}
