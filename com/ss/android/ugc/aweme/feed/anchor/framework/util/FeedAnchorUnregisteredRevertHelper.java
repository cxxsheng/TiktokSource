package com.ss.android.ugc.aweme.feed.anchor.framework.util;

import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorDoubleLineRevertHelperPreload;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.doubleweakening.FeedAnchorFuncRevertHelperPreload;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.FeedAnchorUnregisteredRevertHelper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedAnchorUnregisteredRevertHelper {
    public static final Lazy LIZ;
    public static final Map<String, Boolean> LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FeedAnchorUnregisteredRevertHelper$settingConfigurationCallback$2) new Function0<ConfigurationCallbacks>() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.util.FeedAnchorUnregisteredRevertHelper$settingConfigurationCallback$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConfigurationCallbacks invoke() {
                return new ConfigurationCallbacks() { // from class: X.01dN
                    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                    public final void onChanged() {
                        Task.callInBackground(new Callable() { // from class: X.01dM
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Lazy lazy2 = FeedAnchorUnregisteredRevertHelper.LIZ;
                                int[] iArr = (int[]) FeedAnchorDoubleLineRevertHelperPreload.LIZIZ.getValue();
                                int length = iArr.length;
                                int i = 0;
                                while (true) {
                                    Lazy lazy3 = FeedAnchorUnregisteredRevertHelper.LIZ;
                                    if (i >= length) {
                                        break;
                                    }
                                    int i2 = iArr[i];
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("feed_anchor_double_line_revert_exempt_");
                                    sb.append(i2);
                                    FeedAnchorUnregisteredRevertHelper.LIZIZ(StringBuilderCache.release(sb));
                                    i++;
                                }
                                for (int i3 : (int[]) FeedAnchorFuncRevertHelperPreload.LIZIZ.getValue()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("feed_anchor_double_line_func_revert_exempt_");
                                    sb2.append(i3);
                                    FeedAnchorUnregisteredRevertHelper.LIZIZ(StringBuilderCache.release(sb2));
                                }
                                SettingsManager.getInstance().unregisterConfigurationCallbacks((ConfigurationCallbacks) FeedAnchorUnregisteredRevertHelper.LIZ.getValue());
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
            }
        });
        LIZ = lazy;
        SettingsManager.getInstance().registerConfigurationCallbacks((ConfigurationCallbacks) lazy.getValue());
        LIZIZ = new LinkedHashMap();
    }

    public static Boolean LIZIZ(final String key) {
        if (ABManager.getInstance().getBooleanValue(true, "anchor_func_double_line_config_opt_enable", 31744, false)) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.util.FeedAnchorUnregisteredRevertHelper$legoTask$1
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
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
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
                public final void run(Context context) {
                    Object objCreateFailure;
                    Object obj = null;
                    try {
                        Object valueByKey = ConfigCenter.getInstance().getValueByKey(key, false);
                        if (valueByKey != null) {
                            objCreateFailure = valueByKey.toString();
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.uti.FeedAnchorUnregisteredRevertHelper$legoTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(obj, "true");
                    String key2 = key;
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Keva.getRepo("ab_repo_cold_boot").storeBoolean(key2, zAreEqual);
                }
            });
            transaction.commit();
            Intrinsics.checkNotNullParameter(key, "key");
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean(key, false));
        }
        return null;
    }

    public static boolean LIZ(String str) {
        Object objCreateFailure;
        boolean zAreEqual;
        if (str == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
        Object objValueOf = linkedHashMap.get(str);
        if (objValueOf == null) {
            Boolean boolLIZIZ = LIZIZ(str);
            if (boolLIZIZ != null) {
                zAreEqual = boolLIZIZ.booleanValue();
            } else {
                Object obj = null;
                try {
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, false);
                    if (valueByKey != null) {
                        objCreateFailure = valueByKey.toString();
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.uti.FeedAnchorUnregisteredRevertHelper", "getABConfig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                zAreEqual = Intrinsics.areEqual(obj, "true");
            }
            objValueOf = Boolean.valueOf(zAreEqual);
            linkedHashMap.put(str, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }
}
