package com.ss.android.ugc.aweme.legoImp.task;

import X.C152800bT;
import X.C440390H8o;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.MiuiAntiBurnOptTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class MiuiAntiBurnOptTask implements LegoTask {
    public static ActivityStack.OnAppBackGroundListener f;
    public Field c;
    public Object d;
    public final AtomicInteger a = new AtomicInteger(0);
    public Disposable b = null;
    public boolean e = true;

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
        return WorkType.BOOT_FINISH;
    }

    public final synchronized void LIZJ() {
        if (this.b != null) {
            return;
        }
        this.b = Observable.interval(0L, 10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.02gd
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws IllegalAccessException, IllegalArgumentException {
                MiuiAntiBurnOptTask miuiAntiBurnOptTask = this.a;
                miuiAntiBurnOptTask.getClass();
                if (!ActivityStack.isAppBackGround()) {
                    boolean z = false;
                    if (ActivityStack.getTopActivity() instanceof IMainActivity) {
                        if (miuiAntiBurnOptTask.a.incrementAndGet() % 4 == 0) {
                            z = true;
                        }
                        miuiAntiBurnOptTask.LIZ(z);
                        return;
                    }
                    miuiAntiBurnOptTask.LIZ(false);
                }
            }
        });
    }

    public final void LIZ(boolean z) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Field field = this.c;
        if (field == null || (obj = this.d) == null || this.e == z) {
            return;
        }
        this.e = z;
        try {
            field.set(obj, Boolean.valueOf(z));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.miu1", "ena", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        if (C152800bT.LIZ && C440390H8o.LIZLLL()) {
            try {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImplStub").getDeclaredMethod("getInstance", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
                this.d = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                Field declaredField = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("mScreenAntiBurnEnabled");
                this.c = declaredField;
                declaredField.setAccessible(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.miu1", "set3", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (this.c != null && this.d != null) {
                ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.02ge
                    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                    public final void onAppForeground() {
                        this.a.LIZJ();
                    }

                    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                    public final void onAppBackground() {
                        MiuiAntiBurnOptTask miuiAntiBurnOptTask = this.a;
                        synchronized (miuiAntiBurnOptTask) {
                            Disposable disposable = miuiAntiBurnOptTask.b;
                            if (disposable != null) {
                                disposable.dispose();
                                miuiAntiBurnOptTask.b = null;
                            }
                        }
                    }
                };
                f = onAppBackGroundListener;
                ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
                if (!ActivityStack.isAppBackGround()) {
                    LIZJ();
                }
            }
        }
    }
}
