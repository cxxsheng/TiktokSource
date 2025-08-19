package com.ss.android.ugc.aweme.tools.infini.thumb.main;

import X.C08PN;
import X.C0R1K;
import X.C1254790ieI;
import X.C1381050lvw;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2274291DtI;
import X.C693630R2o;
import X.C764470Ts2;
import X.C764500Ts5;
import X.InterfaceC1380900lvh;
import X.InterfaceC1381030lvu;
import X.InterfaceC1381110lw2;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS699S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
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
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.tools.infini.thumb.QuickSwitchEditDefaultOpenThumbs;
import com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;

/* loaded from: classes24.dex */
public final class InfiniThumbsScene extends UIScene<C1381050lvw, C764470Ts2> implements BaseJediView {
    public InterfaceC756950Tfu a;
    public ObjectContainer b;
    public InfiniThumbnailContainer c;
    public ImageView d;
    public ImageView e;
    public ImageView f;
    public LinearLayout g;

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
    }

    /* loaded from: classes52.dex */
    public static final class ConfirmDeleteDialog extends BottomSheetDialog {
        public boolean isConfirm;
        public final Function0<Unit> onCancel;
        public final Function0<Unit> onConfirm;

        private final void mobShow() {
            CreativeMonitorExperiment.LJ("show_delete_popup");
        }

        public final void mobDismiss() {
            CreativeMonitorExperiment.LJII("click_delete_popup", new ALambdaS890S0100000_6(this, 721));
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            try {
                super.dismiss();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.thu.mai.inf39", "dis", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
        public void show() {
            try {
                INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.thu.mai.inf39", "s", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
            super.show();
            DialogLancet.injectIfEnable(bottomSheetDialog);
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
            C1254790ieI.LIZ(bottomSheetDialog);
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
            Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
            if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
            } else {
                GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
            }
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
            } else {
                ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
                INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
            DialogType dialogType;
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_thumb_main_InfiniThumbsScene$ConfirmDeleteDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            super.onCreate(bundle);
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackground(null);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawableResource(R.color.transparent);
            }
            setContentView(R.layout.__res_0x7f0d1f34);
            setCanceledOnTouchOutside(true);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS699S0100000_6(this, 16));
            View viewFindViewById = findViewById(R.id._136_res_0x7f0ab67d);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4316));
            }
            View viewFindViewById2 = findViewById(R.id.tv_cancel);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 4317));
            }
            mobShow();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfirmDeleteDialog(Context context, Function0<Unit> onConfirm, Function0<Unit> onCancel) {
            super(context, R.style.__res_0x7f120ccf);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            this.onConfirm = onConfirm;
            this.onCancel = onCancel;
        }
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void Ne() {
        InfiniThumbnailContainer infiniThumbnailContainer = this.c;
        InterfaceC756950Tfu interfaceC756950Tfu = null;
        if (infiniThumbnailContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            infiniThumbnailContainer = null;
        }
        InterfaceC756950Tfu interfaceC756950Tfu2 = this.a;
        if (interfaceC756950Tfu2 != null) {
            interfaceC756950Tfu = interfaceC756950Tfu2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("infProject");
        }
        infiniThumbnailContainer.setThumbnailData(interfaceC756950Tfu.LJJIJLIJ());
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 1103), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJII);
            }
        }, null, new ALambdaS913S0100000_29(this, 1104), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 1105), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJIIJJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 1106), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 1100), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 1101), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initObservable$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1381050lvw) obj).LJIILJJIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 1102), 2, null);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1381050lvw) obj).LIZIZ;
            }
        }), new ALambdaS913S0100000_29(this, 1111));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LIZJ);
            }
        }), new ALambdaS913S0100000_29(this, 1112));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1381050lvw) obj).LJI);
            }
        }), new ALambdaS913S0100000_29(this, 1113));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJIIL);
            }
        }), new ALambdaS913S0100000_29(this, 1114));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJIILIIL);
            }
        }), new ALambdaS913S0100000_29(this, 1107));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C1381050lvw) obj).LJIILL);
            }
        }), new ALambdaS913S0100000_29(this, 1108));
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.13
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1381050lvw) obj).LJIIZILJ;
                }
            }), new ALambdaS913S0100000_29(this, 1109));
            observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene.onViewCreated.15
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1381050lvw) obj).LJIJ;
                }
            }), new ALambdaS913S0100000_29(this, 1110));
        }
        getUiActions().LIZ.invoke();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e1e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C2274291DtI.LIZIZ(this, false, AFLambdaS387S0000000_29.get$arr$(405), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS902S0100000_18(this, 795));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lh8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.skz);
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 1172));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.d = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.sk__res_0x7f0a7ac6);
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNull(imageView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(imageView2, this, 1173));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.e = imageView2;
        InfiniThumbnailContainer infiniThumbnailContainer = null;
        if (getUiStates().getState().LJIILIIL) {
            ImageView imageView3 = this.e;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openSelectFramePage");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            ImageView imageView4 = this.d;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openPhotoSelectPage");
                imageView4 = null;
            }
            imageView4.setImageResource(R.drawable.__res_0x7f0805f5);
            ImageView imageView5 = this.d;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openPhotoSelectPage");
                imageView5 = null;
            }
            ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView5);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mww);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lh6);
        final InfiniThumbnailContainer infiniThumbnailContainer2 = (InfiniThumbnailContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.h69);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        infiniThumbnailContainer2.setFakeItemContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        Object systemService = requireActivity().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        infiniThumbnailContainer2.setVibrator((Vibrator) systemService);
        infiniThumbnailContainer2.setShowDeleteBtn(getUiStates().getState().LJIIJ);
        infiniThumbnailContainer2.setTipListener(new InterfaceC1381110lw2() { // from class: X.0lvy
        });
        infiniThumbnailContainer2.setOnImageItemSwapListener(new InterfaceC1380900lvh() { // from class: X.0Ts4
            @Override // X.InterfaceC1380900lvh
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1380900lvh
            public final void LIZ(InterfaceC741680SwN holderPack) {
                Intrinsics.checkNotNullParameter(holderPack, "holderPack");
                this.LIZ.getUiActions().LIZLLL.invoke(holderPack);
            }

            @Override // X.InterfaceC1380900lvh
            public final void LIZJ(InterfaceC741680SwN resumePack, int i, int i2) {
                Intrinsics.checkNotNullParameter(resumePack, "resumePack");
                InterfaceC756950Tfu interfaceC756950Tfu = this.LIZ.a;
                if (interfaceC756950Tfu == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infProject");
                    interfaceC756950Tfu = null;
                }
                int size = interfaceC756950Tfu.LJJIJLIJ().size();
                if (i < size && i2 < size) {
                    if (i != i2) {
                        this.LIZ.getClass();
                    }
                    this.LIZ.getUiActions().LJ.invoke(resumePack, Integer.valueOf(i), Integer.valueOf(i2));
                }
            }
        });
        infiniThumbnailContainer2.setLifeOwner(this);
        infiniThumbnailContainer2.setOnActionCallback(new C08PN() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initView$3$3
            @Override // X.C08PN
            public final void LIZIZ() {
            }

            @Override // X.C08PN
            public final void LJJJLIIL() {
                this.getUiActions().LJII.invoke();
            }

            @Override // X.C08PN
            public final void LIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                this.getUiActions().LIZIZ.invoke(pack);
            }

            @Override // X.C08PN
            public final void LIZLLL(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                this.getUiActions().LJIIIZ.invoke(pack);
            }

            @Override // X.C08PN
            public final void LIZJ(InfiniThumbnailContainer.DeleteWay deleteWay, InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(deleteWay, "deleteWay");
                Intrinsics.checkNotNullParameter(pack, "pack");
                int i = C764500Ts5.LIZ[deleteWay.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.getUiActions().LJFF.invoke(pack);
                        Activity activity = this.getActivity();
                        if (activity == null) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InfiniThumbsScene.ConfirmDeleteDialog(activity, new ALambdaS292S0300000_18(this, pack, infiniThumbnailContainer2, 67), new ALambdaS543S0200000_18(this, pack, 86)));
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.getUiActions().LIZJ.invoke(pack);
            }
        });
        infiniThumbnailContainer2.setOnBubbleCallback(new InterfaceC1381030lvu() { // from class: X.0Ts3
            @Override // X.InterfaceC1381030lvu
            public final void onDismiss() {
            }

            @Override // X.InterfaceC1381030lvu
            public final void LIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                this.LIZ.getUiActions().LJIIJJI.invoke(pack);
            }

            @Override // X.InterfaceC1381030lvu
            public final void LIZIZ(InterfaceC741680SwN pack) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                this.LIZ.getUiActions().LJIIJ.invoke(pack);
            }
        });
        infiniThumbnailContainer2.setRequireActivity(new ALambdaS860S0100000_29(this, 1147));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene$initView$3$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJIIJJI);
            }
        }, null, new ALambdaS491S0200000_18(infiniThumbnailContainer2, this, 253), 2, null);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "apply(...)");
        this.c = infiniThumbnailContainer2;
        Ne();
        if (QuickSwitchEditDefaultOpenThumbs.LIZ() && QuickSwitchEditMultiMaterial.LIZ()) {
            InfiniThumbnailContainer infiniThumbnailContainer3 = this.c;
            if (infiniThumbnailContainer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
            } else {
                infiniThumbnailContainer = infiniThumbnailContainer3;
            }
            infiniThumbnailContainer.LJFF(getUiStates().getState().LIZJ, false);
            return viewGroup;
        }
        InfiniThumbnailContainer infiniThumbnailContainer4 = this.c;
        if (infiniThumbnailContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editingThumbnailContainer");
        } else {
            infiniThumbnailContainer = infiniThumbnailContainer4;
        }
        infiniThumbnailContainer.LJFF(true, false);
        return viewGroup;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
