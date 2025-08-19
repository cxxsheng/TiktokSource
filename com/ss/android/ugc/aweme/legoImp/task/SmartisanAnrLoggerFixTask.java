package com.ss.android.ugc.aweme.legoImp.task;

import O.O;
import X.RunnableC668702cU;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.SmartisanAnrLoggerFixTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SmartisanAnrLoggerFixTask implements LegoTask {
    public final Lazy a = LazyKt__LazyJVMKt.lazy((SmartisanAnrLoggerFixTask$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.legoImp.task.SmartisanAnrLoggerFixTask$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SmartisanAnrLoggerFixTask$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final RunnableC668702cU b = new Runnable() { // from class: X.02cU
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            this.a.getClass();
            SmartisanAnrLoggerFixTask.LIZ();
        }
    };

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    public static void LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String string;
        String string2;
        try {
            Field declaredField = Looper.class.getDeclaredField("sObserver");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                String str = "null";
                if (obj == null || (string = obj.toString()) == null) {
                    string = "null";
                }
                CrashlyticsWrapper.log("SmartisanAnrLogger", "observerField value: ".concat(string));
                declaredField.set(null, null);
                Object obj2 = declaredField.get(null);
                if (obj2 != null && (string2 = obj2.toString()) != null) {
                    str = string2;
                }
                CrashlyticsWrapper.log("SmartisanAnrLogger", "observerField value after set null: ".concat(str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sma22", "seobs1fietnu", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("SmartisanAnrLogger", O.C("observerField set error: ", e.getMessage()));
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        if (Build.VERSION.SDK_INT == 29) {
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = BRAND.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals("smartisan", lowerCase)) {
                try {
                    declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.AnrLogger").getDeclaredMethod("monitorLooper", new Class[0]);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sma22", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("SmartisanAnrLogger", O.C("invoke monitorLooper error: ", e.getMessage()));
                }
                if (declaredMethod == null) {
                    return;
                }
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
                CrashlyticsWrapper.log("SmartisanAnrLogger", "invoke monitorLooper success");
                LIZ();
                ((Handler) this.a.getValue()).post(this.b);
            }
        }
    }
}
