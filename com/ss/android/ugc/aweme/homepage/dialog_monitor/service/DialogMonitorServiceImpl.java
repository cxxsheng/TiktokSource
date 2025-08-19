package com.ss.android.ugc.aweme.homepage.dialog_monitor.service;

import X.C2397761Imx;
import X.C502410JgK;
import X.C855900Xb7;
import X.C855970XbE;
import X.C856010XbI;
import X.C856020XbJ;
import X.C856150XbW;
import X.InterfaceC19821612aB;
import X.InterfaceC856030XbK;
import X.RunnableC856000XbH;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS107S0100000_20;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.hook.window.HookWindowHelper;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorHelper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorLegoTask;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDKV2;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogPopViewErrorMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.keva.DialogMobKevaHelper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.keva.DialogMobKevaHelperKt;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorPizzaDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.MonitorScene;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ui.UserActionConsumer;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DialogMonitorServiceImpl implements IDialogMonitorService {
    public static volatile DialogMonitorServiceImpl LIZ;

    public static DialogMonitorServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (DialogMonitorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DialogMonitorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final boolean LIZIZ() {
        return DialogMonitorHelper.INSTANCE.enableMonitor();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJIIIZ() {
        if (DialogMobKevaHelperKt.LIZ.getValue() != null) {
            DialogMobKevaHelper.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final InterfaceC856030XbK LIZ() {
        if (DialogMonitorHelper.INSTANCE.enableMonitor()) {
            Lazy lazy = DialogMonitorPizzaDataManager.LIZ;
            return new InterfaceC856030XbK() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorPizzaDataManager$onShowPopViewListener$1
                @Override // X.InterfaceC856030XbK
                public final void LIZ(C856010XbI param) {
                    IPizzaPopViewRegistry iPizzaPopViewRegistry;
                    Intrinsics.checkNotNullParameter(param, "param");
                    InterfaceC19821612aB interfaceC19821612aB = param.LIZIZ;
                    if ((interfaceC19821612aB instanceof IPizzaPopViewRegistry) && (iPizzaPopViewRegistry = (IPizzaPopViewRegistry) interfaceC19821612aB) != null) {
                        Lazy lazy2 = DialogMonitorPizzaDataManager.LIZ;
                        ThreadUtils.LIZIZ(new RunnableC856000XbH(param.LIZJ, new ALambdaS904S0100000_20(iPizzaPopViewRegistry, 228)));
                    }
                }

                @Override // X.InterfaceC856030XbK
                public final void LIZIZ(C856020XbJ param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Lazy lazy2 = DialogMonitorPizzaDataManager.LIZ;
                    String str = param.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pizza_dialog_monitor_");
                    sb.append(str);
                    C855970XbE c855970XbE = (C855970XbE) PopViewManager.LIZLLL(StringBuilderCache.release(sb));
                    if (c855970XbE != null) {
                        ThreadUtils.LIZIZ(new RunnableC856000XbH(param.LIZJ, new ALambdaS904S0100000_20(c855970XbE, 227)));
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJFF() {
        Lazy lazy = DialogPopViewErrorMonitorExp.LIZ;
        if (((Boolean) DialogPopViewErrorMonitorExp.LIZ.getValue()).booleanValue()) {
            int i = C856150XbW.LIZ;
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Xb6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final FragmentActivity fragmentActivity;
                    int i2 = C856150XbW.LIZ;
                    Activity mainActivity = ActivityStack.getMainActivity();
                    if ((mainActivity instanceof IMainActivity) && (mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XbS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3 = C856150XbW.LIZ;
                                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility != null) {
                                    bottomTabAbility.rQ();
                                }
                                C565630M0g c565630M0g = AbstractC21647719h2.w;
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                c565630M0g.getClass();
                                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity2);
                                if (abstractC21647719h2LIZ != null) {
                                    FragmentActivity fragmentActivity3 = fragmentActivity;
                                    abstractC21647719h2LIZ.Dl1(fragmentActivity3, new Observer() { // from class: X.0XbT
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) {
                                            ((Number) obj).intValue();
                                            int i4 = C856150XbW.LIZ;
                                            C856150XbW.LIZ(MonitorScene.TOP_TAB_CHANGE);
                                        }
                                    });
                                    abstractC21647719h2LIZ.ul1(fragmentActivity3, new Observer() { // from class: X.0XbU
                                        @Override // androidx.lifecycle.Observer
                                        public final void onChanged(Object obj) {
                                            ((Number) obj).intValue();
                                            int i4 = C856150XbW.LIZ;
                                            C856150XbW.LIZ(MonitorScene.MAIN_PAGE_CHANGE);
                                        }
                                    });
                                }
                                C1BQH c1bqhLIZ = C0M1D.LIZ(fragmentActivity);
                                if (c1bqhLIZ != null) {
                                    c1bqhLIZ.x7(new InterfaceC2209471BSs() { // from class: X.0XbV
                                        public final void LIZ(String str, String str2, boolean z, boolean z2) {
                                            int i4 = C856150XbW.LIZ;
                                            C856150XbW.LIZ(MonitorScene.BOTTOM_TAB_CHANGE);
                                        }

                                        @Override // X.InterfaceC2209471BSs
                                        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                                            LIZ(str, str2, z, z2);
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final LegoTask LJI() {
        DialogMonitorHelper.INSTANCE.getClass();
        if (((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue()) {
            return new DialogMonitorLegoTask();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final Object LJIIJ() {
        DialogMonitorHelper.INSTANCE.getClass();
        if (((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue()) {
            DialogMonitorOccasionManager.LIZ.getClass();
            return new PublishCallback() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager$publishCallback$1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "Dialog_Monitor";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult result, PublishModel model) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(model, "model");
                    PublishCallback.DefaultImpls.onFinish(this, result, model);
                    if (result instanceof C502410JgK) {
                        DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
                        DialogMonitorOccasionManager.DialogMonitorOccasion dialogMonitorOccasion = new DialogMonitorOccasionManager.DialogMonitorOccasion(DialogMonitorOccasionManager.DialogMonitorOccasion.Type.PUBLISH, null, 6);
                        dialogMonitorOccasionManager.getClass();
                        DialogMonitorOccasionManager.LJ(dialogMonitorOccasion);
                    }
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJII() {
        DialogMonitorHelper.INSTANCE.getClass();
        if (((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue()) {
            DialogMonitorOccasionManager.LIZ.getClass();
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                DialogMonitorOccasionManager.LIZJ(topActivity);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJIIIIZZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        DialogMonitorSDK.INSTANCE.doDialogAfterShow(dialog);
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        DialogMonitorHelper.INSTANCE.getClass();
        if (((Boolean) DialogMonitorExp.LIZ.getValue()).booleanValue()) {
            DialogMonitorOccasionManager.LIZ.getClass();
            DialogMonitorOccasionManager.LIZLLL(eventType);
        }
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LIZJ(final Dialog dialog) {
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        final Application application;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        boolean z = DialogMonitorSDKV2.LIZ;
        int iIdentityHashCode = System.identityHashCode(dialog);
        if (iIdentityHashCode != DialogMonitorSDKV2.LIZLLL) {
            DialogMonitorSDKV2.LIZLLL = iIdentityHashCode;
            if (!(dialog instanceof ToastDialog) && !C2397761Imx.LIZIZ.isLoginAuthLoadingDialog(dialog) && !Intrinsics.areEqual(dialog.getClass().getName(), "com.lynx.tasm.behavior.KeyboardMonitor")) {
                if (!DialogMonitorSDKV2.LIZ && (application = ApplicationHolder.getApplication()) != null) {
                    DialogMonitorSDKV2.LIZ = true;
                    LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0WTz
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r0v6, types: [X.0WTy] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z2 = DialogMonitorSDKV2.LIZ;
                            Application application2 = application;
                            HookWindowHelper hookWindowHelper = HookWindowHelper.LIZ;
                            HookWindowHelper.LJ(application2);
                            ((ArrayList) HookWindowHelper.LIZJ).add(new WeakReference(DialogMonitorSDKV2.LJFF.getValue()));
                            DialogMonitorSDKV2.LIZJ = new Object() { // from class: X.0WTy
                            };
                            DialogMonitorSDKV2.LIZIZ = new UserActionConsumer(new C0WQM() { // from class: X.0WU5
                                @Override // X.C0WQM
                                public void onBackEvent(Window window, View rootView) {
                                    Intrinsics.checkNotNullParameter(window, "window");
                                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                                    C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
                                    if (c855930XbALIZJ != null) {
                                        c855930XbALIZJ.LJIIL = "5";
                                    }
                                }

                                @Override // X.C0WQM
                                public void onClickEvent(Window window, View rootView, boolean z3) {
                                    String str;
                                    Intrinsics.checkNotNullParameter(window, "window");
                                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                                    C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
                                    if (c855930XbALIZJ != null) {
                                        if (z3) {
                                            str = "3";
                                        } else {
                                            str = "7";
                                        }
                                        c855930XbALIZJ.LJIIL = str;
                                        if (!z3 && c855930XbALIZJ.LJIIJ == 0) {
                                            c855930XbALIZJ.LJIIJ = SystemClock.elapsedRealtime();
                                            C855940XbB.LIZ(c855930XbALIZJ);
                                        }
                                    }
                                }

                                @Override // X.C0WQM
                                public void onDragEvent(Window window, View rootView, boolean z3) {
                                    String str;
                                    Intrinsics.checkNotNullParameter(window, "window");
                                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                                    C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
                                    if (c855930XbALIZJ != null) {
                                        if (z3) {
                                            str = "3";
                                        } else {
                                            str = "7";
                                        }
                                        c855930XbALIZJ.LJIIL = str;
                                        if (!z3 && c855930XbALIZJ.LJIIJ == 0) {
                                            c855930XbALIZJ.LJIIJ = SystemClock.elapsedRealtime();
                                            C855940XbB.LIZ(c855930XbALIZJ);
                                        }
                                    }
                                }
                            });
                            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0WU2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z3 = DialogMonitorSDKV2.LIZ;
                                    AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(151), 36));
                                    DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
                                    InterfaceC855980XbF interfaceC855980XbF = new InterfaceC855980XbF() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDKV2$observeOccasionChange$1
                                        @Override // X.InterfaceC855980XbF
                                        public final void LIZ(DialogMonitorOccasionManager.DialogMonitorOccasion occasion) {
                                            Intrinsics.checkNotNullParameter(occasion, "occasion");
                                            if (occasion.LIZ == DialogMonitorOccasionManager.DialogMonitorOccasion.Type.ENTER_PAGE && !DialogMonitorDataManager.LJ().isEmpty()) {
                                                DialogMonitorDataManager.LIZ(AFLambdaS378S0000000_20.get$arr$(152));
                                            }
                                        }
                                    };
                                    dialogMonitorOccasionManager.getClass();
                                    Lazy lazy = DialogMonitorOccasionManager.LJIIIZ;
                                    if (!((List) lazy.getValue()).contains(interfaceC855980XbF)) {
                                        ((List) lazy.getValue()).add(interfaceC855980XbF);
                                    }
                                }
                            });
                        }
                    });
                }
                Window window = dialog.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && !DialogMonitorDataManager.LJI(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) {
                    TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0Xb8
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
                        /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 378
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC855910Xb8.run():void");
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJIIJJI(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        int iIdentityHashCode = System.identityHashCode(dialog);
        if (iIdentityHashCode != C855900Xb7.LIZ && !(dialog instanceof ToastDialog) && !C2397761Imx.LIZIZ.isLoginAuthLoadingDialog(dialog)) {
            String name = dialog.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "KeyboardMonitor", false, 2, (Object) null)) {
                C855900Xb7.LIZ = iIdentityHashCode;
                Task.callInBackground(new ACallableS407S0100000_20(new RuntimeException("DialogTraceReporter"), 37));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LIZLLL(Dialog dialog, String registryTaskId) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(registryTaskId, "registryTaskId");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (DialogMonitorHelper.INSTANCE.enableMonitor()) {
            Lazy lazy = DialogMonitorPizzaDataManager.LIZ;
            Window window = dialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pizza_dialog_monitor_");
                sb.append(registryTaskId);
                Object objLIZLLL = PopViewManager.LIZLLL(StringBuilderCache.release(sb));
                if (objLIZLLL != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(DialogMonitorPizzaDataManager.LIZIZ(), objLIZLLL);
                }
            }
        }
    }
}
