package com.ss.android.ugc.aweme.dpf.experiment;

import X.C554701zC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("ddpf_exp_map_inject_ab")
/* loaded from: classes.dex */
public final class ExpMapInjectAB {

    @Group(isDefault = true, value = "关闭")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ;

    static {
        C554701zC.LIZ(new Gson(), "{\n\"AnrScenario\": [\n\"0x1000100\",\n\"0x1000101\",\n\"0x1000200\",\n\"0x1000201\"\n],\n\"LowInteractiveScenario\": [\n\"0x1000100\",\n\"0x1000101\",\n\"0x1000200\",\n\"0x1000201\"\n],\n\"ActivityLifecycleScenario\": [],\n\"AppLifecycleScenario\": [],\n\"LiveScenario\": [],\n\"SearchScenario\": [\n\"0x30100\",\n\"0x30200\",\n\"0x30300\",\n\"0x30400\",\n\"0x30500\",\n\"0x30600\",\n\"0x30900\",\n\"0x30901\",\n\"0x30A00\",\n\"0x2010300\",\n\"0x2010700\",\n\"0x2010A00\"\n]\n}");
        LIZIZ = LazyKt__LazyJVMKt.lazy((ExpMapInjectAB$config$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.dpf.experiment.ExpMapInjectAB$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonObject invoke() {
                Object objCreateFailure;
                try {
                    ABManager aBManager = ABManager.getInstance();
                    objCreateFailure = ExpMapInjectAB.LIZ;
                    JsonObject jsonObject = (JsonObject) aBManager.getValueSafely(true, "ddpf_exp_map_inject_ab", 31744, JsonObject.class, objCreateFailure);
                    if (jsonObject == null) {
                        JsonObject jsonObject2 = ExpMapInjectAB.LIZ;
                    } else {
                        objCreateFailure = jsonObject;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.ex.ExpMapInjectAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                JsonObject jsonObject3 = ExpMapInjectAB.LIZ;
                JsonObject jsonObject4 = ExpMapInjectAB.LIZ;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = jsonObject4;
                }
                return (JsonObject) objCreateFailure;
            }
        });
    }
}
