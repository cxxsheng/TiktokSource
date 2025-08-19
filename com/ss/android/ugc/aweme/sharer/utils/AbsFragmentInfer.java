package com.ss.android.ugc.aweme.sharer.utils;

import X.C0XDY;
import X.C1087040eHj;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C3237017g;
import X.C818860VxZ;
import X.C893080Ytz;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AbsFragmentInfer extends DialogFragment implements SceneInterface {
    public static final C1087040eHj Companion = new Object() { // from class: X.0eHj
    };
    public Function1<? super Dialog, Unit> cb;
    public DialogInterface.OnCancelListener fragCancelListener;
    public DialogInterface.OnDismissListener fragDismissListener;
    public Fragment fragment;
    public Context inContext;
    public boolean isKeyBoardShow;
    public boolean isNeedSkipCloseByConfigChange;
    public int orientation = -1;
    public int screenWidthDp;
    public Dialog showDialog;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sharer/utils/AbsFragmentInfer";
    }

    public String getSceneSimpleName() {
        return "AbsFragmentInfer";
    }

    public final Function1<Dialog, Unit> getCb() {
        return this.cb;
    }

    public final DialogInterface.OnCancelListener getFragCancelListener() {
        return this.fragCancelListener;
    }

    public final DialogInterface.OnDismissListener getFragDismissListener() {
        return this.fragDismissListener;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final boolean isKeyBoardOpen() {
        return this.isKeyBoardShow;
    }

    private final Dialog getDefaultDialog() {
        return new Dialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer.getDefaultDialog.1
            public void com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1__hide$___twin___() {
                super.hide();
            }

            public void com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1__onStart$___twin___() {
                INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            @Override // android.app.Dialog
            public void show() {
                INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
                dismiss();
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
                super.show();
                C1254790ieI.LIZ(dialog);
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog);
                }
                super.onStart();
            }

            public static void com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AnonymousClass1 anonymousClass1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass1, false);
                }
                anonymousClass1.com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1__hide$___twin___();
            }

            public static void com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AnonymousClass1 anonymousClass1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass1, true);
                }
                anonymousClass1.com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1__onStart$___twin___();
            }

            public static void com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AnonymousClass1 anonymousClass1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass1, false);
                }
                anonymousClass1.com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1__onStop$___twin___();
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
                Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
                if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                    GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
                } else {
                    GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
                }
                INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
                } else {
                    ModalEventMonitor.record(3, dialog.getClass().getName());
                    INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
                }
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
                DialogType dialogType;
                INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
                INVOKESPECIAL_com_ss_android_ugc_aweme_sharer_utils_AbsFragmentInfer$getDefaultDialog$1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        };
    }

    public final Context getInContext() {
        Context context = this.inContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inContext");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        CrashlyticsWrapper.log("AbsFragmentInfer", "onResume");
        registerKeyBoardListener();
    }

    private final void registerKeyBoardListener() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View rootView;
        Dialog dialog = this.showDialog;
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView()) != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            KeyboardUtils.LIZ(C893080Ytz.LIZ(activity), rootView, new C0XDY() { // from class: X.0e91
                @Override // X.C0XDY
                public final void onHide() {
                    this.LIZ.isKeyBoardShow = false;
                    CrashlyticsWrapper.log("AbsFragmentInfer", " observer key board on hide ");
                }

                @Override // X.C0XDY
                public final void onShow() {
                    this.LIZ.isKeyBoardShow = true;
                    CrashlyticsWrapper.log("AbsFragmentInfer", " observer key board on show ");
                }
            });
        }
    }

    public final void setCb(Function1<? super Dialog, Unit> function1) {
        this.cb = function1;
    }

    public final void setFragCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.fragCancelListener = onCancelListener;
    }

    public final void setFragDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.fragDismissListener = onDismissListener;
    }

    public final void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public final void setIsNeedCloseByConfigChange(boolean z) {
        this.isNeedSkipCloseByConfigChange = z;
    }

    public final void setDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.showDialog = dialog;
    }

    public final void setInContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.inContext = context;
    }

    public final void setOnCancelListener(DialogInterface.OnCancelListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fragCancelListener = listener;
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fragDismissListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        DialogInterface.OnCancelListener onCancelListener = this.fragCancelListener;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialog);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.fragDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    private final float getScreenWidthChangedPercent(Configuration configuration) {
        int i = this.screenWidthDp;
        if (i <= 0) {
            return 0.0f;
        }
        return Math.abs((configuration.screenWidthDp - i) / i);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!this.isNeedSkipCloseByConfigChange && needDismissDialogFrag(newConfig)) {
            dismiss();
        }
        this.screenWidthDp = newConfig.screenWidthDp;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.orientation = getResources().getConfiguration().orientation;
        this.screenWidthDp = getResources().getConfiguration().screenWidthDp;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Function1<? super Dialog, Unit> function1;
        Dialog dialog = this.showDialog;
        if (dialog != null && (function1 = this.cb) != null) {
            function1.invoke(dialog);
        }
        Dialog dialog2 = this.showDialog;
        if (dialog2 == null) {
            return getDefaultDialog();
        }
        return dialog2;
    }

    private final boolean needDismissDialogFrag(Configuration configuration) {
        if (configuration.orientation != this.orientation) {
            CrashlyticsWrapper.log(4, "AbsFragmentInfer", "screen orientation has changed, dismiss dialog fragment.");
            return true;
        }
        float screenWidthChangedPercent = getScreenWidthChangedPercent(configuration);
        if (screenWidthChangedPercent > C3237017g.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screen width has changed over range ");
            sb.append(screenWidthChangedPercent);
            sb.append(", dismiss dialog fragment.");
            CrashlyticsWrapper.log(4, "AbsFragmentInfer", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.findFragmentByTag(str) != null) {
            return;
        }
        try {
            super.show(manager, str);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ut.abs87", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    public void init(Context inContext, Fragment fragment, Function1<? super Dialog, Unit> cb) {
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(cb, "cb");
        setInContext(inContext);
        this.fragment = fragment;
        this.cb = cb;
    }
}
