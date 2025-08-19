package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ABRetrieveTask implements LegoTask {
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
    public final void run(Context context) {
        String string;
        Float fValueOf;
        String string2;
        Long lValueOf;
        String string3;
        Integer numValueOf;
        String string4;
        Integer num;
        ABRetrieveConfig aBRetrieveConfig = ABRetrieveBooleanConfig.LIZ;
        ABRetrieveConfig aBRetrieveConfig2 = (ABRetrieveConfig) ABRetrieveBooleanConfig.LIZIZ.getValue();
        HashMap map = new HashMap();
        List<String> boolConfig = aBRetrieveConfig2.getBoolConfig();
        int i = 0;
        if (boolConfig != null) {
            for (String str : boolConfig) {
                String strValueOf = String.valueOf(ConfigCenter.getInstance().getValueByKey(str));
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = strValueOf.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "true")) {
                    num = 1;
                } else if (Intrinsics.areEqual(lowerCase, "false")) {
                    num = 0;
                } else {
                    num = null;
                }
                map.put(str, num);
            }
        }
        List<String> intConfig = aBRetrieveConfig2.getIntConfig();
        if (intConfig != null) {
            for (String str2 : intConfig) {
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(str2);
                if (valueByKey != null && (string4 = valueByKey.toString()) != null) {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(string4));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.abr2", "saftint3", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    numValueOf = null;
                }
                map.put(str2, numValueOf);
            }
        }
        List<String> longConfig = aBRetrieveConfig2.getLongConfig();
        if (longConfig != null) {
            for (String str3 : longConfig) {
                Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(str3);
                if (valueByKey2 != null && (string3 = valueByKey2.toString()) != null) {
                    try {
                        lValueOf = Long.valueOf(Long.parseLong(string3));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.abr2", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    lValueOf = null;
                }
                map.put(str3, lValueOf);
            }
        }
        List<String> floatConfig = aBRetrieveConfig2.getFloatConfig();
        if (floatConfig != null) {
            for (String str4 : floatConfig) {
                Object valueByKey3 = ConfigCenter.getInstance().getValueByKey(str4);
                if (valueByKey3 != null && (string2 = valueByKey3.toString()) != null) {
                    try {
                        fValueOf = Float.valueOf(Float.parseFloat(string2));
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.abr2", "saftfl", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    fValueOf = null;
                }
                map.put(str4, fValueOf);
            }
        }
        List<String> stringConfig = aBRetrieveConfig2.getStringConfig();
        if (stringConfig != null) {
            for (String str5 : stringConfig) {
                Object valueByKey4 = ConfigCenter.getInstance().getValueByKey(str5);
                if (valueByKey4 != null) {
                    string = valueByKey4.toString();
                } else {
                    string = null;
                }
                map.put(str5, string);
            }
        }
        if (map.size() > 0 && !TextUtils.isEmpty(aBRetrieveConfig2.getAbKey())) {
            HashMap map2 = new HashMap();
            ALambdaS552S0200000_27 aLambdaS552S0200000_27 = new ALambdaS552S0200000_27(map2, (HashMap<String, Object>) aBRetrieveConfig2, (ABRetrieveConfig) 34);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null || !aBRetrieveConfig2.getDisableInvalidUpdate()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Object obj : linkedHashMap.entrySet()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry2 = (Map.Entry) obj;
                if (i / aBRetrieveConfig2.getAbParamsLength() > 0 && i % aBRetrieveConfig2.getAbParamsLength() == 0) {
                    aLambdaS552S0200000_27.invoke();
                }
                map2.put(entry2.getKey(), entry2.getValue());
                i = i2;
            }
            aLambdaS552S0200000_27.invoke();
        }
    }
}
