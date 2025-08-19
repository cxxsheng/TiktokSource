package com.bytedance.ies.ugc.aweme.classroom.ui.fragment;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C843710WwY;
import X.C845180Wyv;
import X.C845580WzZ;
import X.WindowCallbackC1907210zca;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes14.dex */
public abstract class ClassroomBaseDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public final OnBackPressedCallback backPressedCallback;
    public final boolean canceledOnTouchOutside;
    public final boolean cancellable;
    public final int[] keys;
    public final Lazy operationViewModel$delegate;
    public final Lazy pageViewModel$delegate;
    public final Lazy rootViewModel$delegate;
    public final QUIManager uiManager;

    public abstract int dialogGravity();

    public abstract Pair<Integer, Integer> dialogLayoutParams();

    public abstract int dialogTheme();

    public abstract int getLayoutId();

    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/ui/fragment/ClassroomBaseDialogFragment";
    }

    public String getSceneSimpleName() {
        return "ClassroomBaseDialogFragment";
    }

    public void handleBackPressed() {
    }

    public QModel model() {
        return null;
    }

    public abstract List<QUIModule> subModules();

    public List<QIPresenter> subPresenters() {
        return null;
    }

    public void windowAttributes(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
    }

    public final OnBackPressedCallback getBackPressedCallback() {
        return this.backPressedCallback;
    }

    public boolean getCanceledOnTouchOutside() {
        return this.canceledOnTouchOutside;
    }

    public boolean getCancellable() {
        return this.cancellable;
    }

    public QUIManager getUiManager() {
        return this.uiManager;
    }

    public final class ClassroomRootModule extends QUIModule {
        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "ClassroomBaseDialogFragment$ClassroomRootModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<QUIModule> subModules() {
            return ClassroomBaseDialogFragment.this.subModules();
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            List<QIPresenter> listSubPresenters = ClassroomBaseDialogFragment.this.subPresenters();
            if (listSubPresenters == null) {
                return null;
            }
            QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
            Iterator<T> it = listSubPresenters.iterator();
            while (it.hasNext()) {
                qGroupPresenter2.add((QIPresenter) it.next());
            }
            return qGroupPresenter2;
        }

        public ClassroomRootModule() {
            super(-1, null);
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            View viewRequireView = ClassroomBaseDialogFragment.this.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            return viewRequireView;
        }
    }

    public final ClassroomLessonOperationViewModel getOperationViewModel() {
        return (ClassroomLessonOperationViewModel) this.operationViewModel$delegate.getValue();
    }

    public final C845180Wyv getPageViewModel() {
        return (C845180Wyv) this.pageViewModel$delegate.getValue();
    }

    public final C843710WwY getRootViewModel() {
        return (C843710WwY) this.rootViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        getUiManager().unbind(ClassroomRootModule.class);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.ui.fra.cla5", "dis", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void handleBackPress() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), this.backPressedCallback);
        }
    }

    public ClassroomBaseDialogFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C845180Wyv.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        this.pageViewModel$delegate = C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.operationViewModel$delegate = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.rootViewModel$delegate = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.uiManager = new QUIManager();
        this.keys = new int[]{25, 24, 4};
        this.backPressedCallback = new OnBackPressedCallback() { // from class: X.0WxR
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                this.LIZ.handleBackPressed();
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.fra.ClassroomBaseDialogFragment$backPressedCallback$1", "com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                super(true);
            }
        };
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Window.Callback callback;
        final Context contextRequireContext = requireContext();
        final int iDialogTheme = dialogTheme();
        Dialog dialog = new Dialog(contextRequireContext, iDialogTheme) { // from class: com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseDialogFragment$onCreateDialog$dialog$1
            public void com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1__hide$___twin___() {
                super.hide();
            }

            public void com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1__onStart$___twin___() {
                INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            @Override // android.app.Dialog
            public void show() {
                Window window = getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
                    window.setLayout(this.this$0.dialogLayoutParams().getFirst().intValue(), this.this$0.dialogLayoutParams().getSecond().intValue());
                    window.setGravity(this.this$0.dialogGravity());
                    INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
                    this.this$0.windowAttributes(window);
                    return;
                }
                INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            }

            public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog2) {
                super.show();
                C1254790ieI.LIZ(dialog2);
            }

            public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog2) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog2);
                }
                super.onStart();
            }

            public static void com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ClassroomBaseDialogFragment$onCreateDialog$dialog$1 classroomBaseDialogFragment$onCreateDialog$dialog$1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(classroomBaseDialogFragment$onCreateDialog$dialog$1, false);
                }
                classroomBaseDialogFragment$onCreateDialog$dialog$1.com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1__hide$___twin___();
            }

            public static void com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ClassroomBaseDialogFragment$onCreateDialog$dialog$1 classroomBaseDialogFragment$onCreateDialog$dialog$1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(classroomBaseDialogFragment$onCreateDialog$dialog$1, true);
                }
                classroomBaseDialogFragment$onCreateDialog$dialog$1.com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1__onStart$___twin___();
            }

            public static void com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ClassroomBaseDialogFragment$onCreateDialog$dialog$1 classroomBaseDialogFragment$onCreateDialog$dialog$1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(classroomBaseDialogFragment$onCreateDialog$dialog$1, false);
                }
                classroomBaseDialogFragment$onCreateDialog$dialog$1.com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1__onStop$___twin___();
            }

            public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog2) {
                Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type android.app.Dialog");
                if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                    GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog2);
                } else {
                    GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog2);
                }
                INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog2);
            }

            public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog2);
                } else {
                    ModalEventMonitor.record(3, dialog2.getClass().getName());
                    INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog2);
                }
            }

            public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog2) {
                DialogType dialogType;
                INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog2);
                if (dialog2 instanceof AlertDialog) {
                    dialogType = DialogType.INTERNAL_ALERT;
                } else if ((dialog2 instanceof BottomSheetDialog) || (dialog2 instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
                    dialogType = DialogType.BOTTOM_SHEET;
                } else if (dialog2.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
                    dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
                } else {
                    dialogType = null;
                }
                DialogLancet.addEyeProtectionMaskView(dialog2, dialogType);
                TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog2);
            }

            public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog2) {
                INVOKESPECIAL_com_bytedance_ies_ugc_aweme_classroom_ui_fragment_ClassroomBaseDialogFragment$onCreateDialog$dialog$1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
                if (GlobalDialogMonitorOpt.LIZ()) {
                    if ((dialog2 instanceof Dialog) && dialog2 != null) {
                        C2252541CzJ.LIZIZ.LIZJ(dialog2);
                    }
                } else {
                    C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
                    if (c2252541CzJ.LIZIZ() && (dialog2 instanceof Dialog) && dialog2 != null) {
                        c2252541CzJ.LJIIIIZZ(dialog2);
                    }
                }
                if (DialogTraceMonitorExp.LIZ() && (dialog2 instanceof Dialog) && dialog2 != null) {
                    C2252541CzJ.LIZIZ.LJIIJJI(dialog2);
                }
                C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
                if (c2252511CzG.enable() && (dialog2 instanceof Dialog) && dialog2 != null) {
                    c2252511CzG.LIZIZ(new C1865307Ce(dialog2));
                }
            }
        };
        Window window = dialog.getWindow();
        if (window == null || (callback = window.getCallback()) == null) {
            callback = dialog;
        }
        WindowCallbackC1907210zca windowCallbackC1907210zca = new WindowCallbackC1907210zca(callback) { // from class: X.0Wx1
            @Override // X.WindowCallbackC1907210zca, android.view.Window.Callback
            public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                Window.Callback callback2;
                Window window2;
                FragmentActivity activity = this.getActivity();
                if (activity != null && (window2 = activity.getWindow()) != null) {
                    callback2 = window2.getCallback();
                } else {
                    callback2 = null;
                }
                if (keyEvent != null && ArraysKt___ArraysKt.contains(this.keys, keyEvent.getKeyCode()) && callback2 != null) {
                    return callback2.dispatchKeyEvent(keyEvent);
                }
                return super.dispatchKeyEvent(keyEvent);
            }
        };
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setCallback(windowCallbackC1907210zca);
        }
        dialog.setCancelable(getCancellable());
        dialog.setCanceledOnTouchOutside(getCanceledOnTouchOutside());
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            Fragment fragmentFindFragmentByTag = manager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                super.show(manager, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.ui.fra.cla5", "s", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            Fragment fragmentFindFragmentByTag = manager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                super.showNow(manager, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.ui.fra.cla5", "snow", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        handleBackPress();
        getUiManager().setFragment(this);
        QUIManager uiManager = getUiManager();
        ClassroomRootModule classroomRootModule = new ClassroomRootModule();
        Context context = getContext();
        if (context == null && (context = view.getContext()) == null) {
            context = ((IBaseHostApp) AppUtils.LIZ.getValue()).getCurrentActivity();
            Intrinsics.checkNotNull(context);
        }
        uiManager.init(classroomRootModule, context, this);
        getUiManager().bind(ClassroomRootModule.class, model());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }
}
