package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import X.C0WU1;
import X.C2397761Imx;
import X.C502700Jgn;
import X.C824890WHk;
import X.C824900WHl;
import Y.AConsumerS107S0100000_20;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.hook.window.HookWindowHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorShowDelayConfig;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ui.UserActionConsumer;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DialogMonitorSDK {
    public static volatile boolean LIZ;
    public static UserActionConsumer LIZIZ;
    public static C0WU1 LIZJ;
    public static final DialogMonitorSDK INSTANCE = new DialogMonitorSDK();
    public static final CoroutineScope LIZLLL = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("DialogMonitorSDK").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C502700Jgn(CoroutineExceptionHandler.Key)));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(427));

    public static String LIZLLL() {
        DialogMonitorOccasionManager.LIZ.getClass();
        String str = DialogMonitorOccasionManager.LIZLLL;
        if (str == null) {
            return LJ(AppMonitor.INSTANCE.getCurrentActivity());
        }
        return str;
    }

    public static boolean LIZ(View view) {
        String name = view.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "PopupDecorView", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static void LJFF(Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.dia10.dia20", "trcat1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Activity LIZJ(Window window) {
        Context context;
        if (window.getContext() instanceof ContextThemeWrapper) {
            Context context2 = window.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = window.getContext();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return ActivityStack.getValidTopActivity();
    }

    public static String LJ(Activity activity) {
        String strRQ;
        if (activity == null) {
            return "";
        }
        if (activity instanceof IMainActivity) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
                return "";
            }
            return strRQ;
        }
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }

    public static String LIZIZ(View view) {
        TextView textView;
        CharSequence text;
        String string;
        if (view instanceof ViewGroup) {
            Iterator<View> it = new C824900WHl((ViewGroup) view).iterator();
            while (true) {
                C824890WHk c824890WHk = (C824890WHk) it;
                if (!c824890WHk.hasNext()) {
                    break;
                }
                View view2 = (View) c824890WHk.next();
                INSTANCE.getClass();
                String strLIZIZ = LIZIZ(view2);
                if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                    return strLIZIZ;
                }
            }
        } else {
            if (!(view instanceof TextView) || (textView = (TextView) view) == null || !ViewExtensionsKt.isVisibile(textView) || (text = textView.getText()) == null || (string = text.toString()) == null || StringsKt__StringsKt.isBlank(string)) {
                break;
            }
            return string;
        }
        return null;
    }

    public final void doDialogAfterShow(final Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        final Application application;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!(dialog instanceof ToastDialog) && !C2397761Imx.LIZIZ.isLoginAuthLoadingDialog(dialog) && !Intrinsics.areEqual(dialog.getClass().getName(), "com.lynx.tasm.behavior.KeyboardMonitor")) {
            if (!LIZ && (application = ApplicationHolder.getApplication()) != null) {
                LIZ = true;
                LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.0WU0
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r0v6, types: [X.0WU1] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        DialogMonitorSDK dialogMonitorSDK = DialogMonitorSDK.INSTANCE;
                        Application application2 = application;
                        dialogMonitorSDK.getClass();
                        HookWindowHelper hookWindowHelper = HookWindowHelper.LIZ;
                        HookWindowHelper.LJ(application2);
                        ((ArrayList) HookWindowHelper.LIZJ).add(new WeakReference(DialogMonitorSDK.LJ.getValue()));
                        DialogMonitorSDK.LIZJ = new Object() { // from class: X.0WU1
                        };
                        DialogMonitorSDK.LIZIZ = new UserActionConsumer(new C0WQM() { // from class: X.0WU4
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
                            public void onClickEvent(Window window, View rootView, boolean z) {
                                String str;
                                Intrinsics.checkNotNullParameter(window, "window");
                                Intrinsics.checkNotNullParameter(rootView, "rootView");
                                C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
                                if (c855930XbALIZJ != null) {
                                    if (z) {
                                        str = "3";
                                    } else {
                                        str = "7";
                                    }
                                    c855930XbALIZJ.LJIIL = str;
                                    if (!z && c855930XbALIZJ.LJIIJ == 0) {
                                        c855930XbALIZJ.LJIIJ = SystemClock.elapsedRealtime();
                                        C855940XbB.LIZ(c855930XbALIZJ);
                                    }
                                }
                            }

                            @Override // X.C0WQM
                            public void onDragEvent(Window window, View rootView, boolean z) {
                                String str;
                                Intrinsics.checkNotNullParameter(window, "window");
                                Intrinsics.checkNotNullParameter(rootView, "rootView");
                                C855930XbA c855930XbALIZJ = DialogMonitorDataManager.LIZJ(rootView);
                                if (c855930XbALIZJ != null) {
                                    if (z) {
                                        str = "3";
                                    } else {
                                        str = "7";
                                    }
                                    c855930XbALIZJ.LJIIL = str;
                                    if (!z && c855930XbALIZJ.LJIIJ == 0) {
                                        c855930XbALIZJ.LJIIJ = SystemClock.elapsedRealtime();
                                        C855940XbB.LIZ(c855930XbALIZJ);
                                    }
                                }
                            }
                        });
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0WU3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DialogMonitorSDK.INSTANCE.getClass();
                                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(148), 35));
                                DialogMonitorOccasionManager dialogMonitorOccasionManager = DialogMonitorOccasionManager.LIZ;
                                InterfaceC855980XbF interfaceC855980XbF = new InterfaceC855980XbF() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK$observeOccasionChange$1
                                    @Override // X.InterfaceC855980XbF
                                    public final void LIZ(DialogMonitorOccasionManager.DialogMonitorOccasion occasion) {
                                        Intrinsics.checkNotNullParameter(occasion, "occasion");
                                        if (occasion.LIZ == DialogMonitorOccasionManager.DialogMonitorOccasion.Type.ENTER_PAGE && !DialogMonitorDataManager.LJ().isEmpty()) {
                                            DialogMonitorDataManager.LIZ(AFLambdaS378S0000000_20.get$arr$(149));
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
            DialogMonitorHelper.INSTANCE.getClass();
            long jLongValue = ((Number) DialogMonitorShowDelayConfig.LIZ.getValue()).longValue();
            Window window = dialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0Xb9
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:116:0x0265 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x013c  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x01c5  */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x01f0  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 616
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC855920Xb9.run():void");
                    }
                }, jLongValue);
            }
        }
    }
}
