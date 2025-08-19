package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class HookActivityTaskManagerTask implements LegoTask {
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT <= 29) {
            return;
        }
        final float floatValue = ABManager.getInstance().getFloatValue(true, "main_activity_recycled_ab", 31744, 0.9f);
        if (floatValue <= 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HookActivityTaskManager is disabled by ABtest value. releaseActivityRatio:");
            sb.append(floatValue);
            ALog.i("HookATMTask", StringBuilderCache.release(sb));
            return;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("IActivityTaskManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredMethod(FetchV3Method.METHOD_GET, new Class[0]);
            declaredMethod.setAccessible(true);
            final Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                return;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityTaskManager");
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3}, new InvocationHandler(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, floatValue) { // from class: X.02jI
                public final Object a;
                public final float b;

                {
                    this.a = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    this.b = floatValue;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method, Object[] objArr) {
                    if ("releaseSomeActivities".equals(method.getName())) {
                        float f = this.b;
                        if (f > 0.0f) {
                            if (f >= 1.0f) {
                                return null;
                            }
                            Runtime runtime = Runtime.getRuntime();
                            if (runtime.totalMemory() - runtime.freeMemory() <= runtime.maxMemory() * this.b) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
                        }
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
                }
            });
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            declaredField2.set(obj, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.hoo7", "ru", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" Replace IActivityTaskManager failed, ex:  ");
            sb2.append(e.getMessage());
            ALog.e("HookATMTask", StringBuilderCache.release(sb2), e);
        }
    }
}
