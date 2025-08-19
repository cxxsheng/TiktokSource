package com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal;

import X.AnonymousClass1357;
import X.C1268490j0O;
import X.C19948512ue;
import Y.AConsumerS127S0100000_40;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DDPFSignalListener {
    public static boolean LIZIZ;
    public static DDPFSignalConfig LIZJ;
    public static final CompositeDisposable LIZ = new CompositeDisposable();
    public static HashMap<String, SignalConfigData> LIZLLL = new HashMap<>();

    public static void LIZIZ() {
        DDPFSignalConfig dDPFSignalConfigLIZ;
        DDPFSignalConfig dDPFSignalConfig;
        HashMap<String, SignalConfigData> totalSignalConfigMap;
        if (LIZIZ || (dDPFSignalConfigLIZ = AnonymousClass1357.LIZ()) == null) {
            return;
        }
        LIZJ = dDPFSignalConfigLIZ;
        if (!(!dDPFSignalConfigLIZ.getEnable()) && (dDPFSignalConfig = LIZJ) != null && (totalSignalConfigMap = dDPFSignalConfig.getTotalSignalConfigMap()) != null) {
            LIZLLL = totalSignalConfigMap;
            CompositeDisposable compositeDisposable = LIZ;
            C1268490j0O.LIZ.getClass();
            ScenarioAndActionContext scenarioAndActionContext = C1268490j0O.LIZIZ;
            Set<String> setKeySet = LIZLLL.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            compositeDisposable.add(scenarioAndActionContext.LJI(CollectionsKt___CollectionsKt.toList(setKeySet)).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(81), 59)));
            LIZIZ = true;
        }
    }

    public static void LIZ(String str, C19948512ue c19948512ue) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", str);
        Map<String, Object> map = c19948512ue.LIZ;
        if (map != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(map);
        } else {
            jSONObject = null;
        }
        jSONObject2.put("signal_params", jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_user_action_signal", jSONObject2, "com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal.DDPFSignalListener", "com.ss.android.ugc.aweme.ml.feature.producer.ddpf_signal.DDPFSignalListener", "buildNotifySignal", "(Ljava/lang/String;Lcom/ss/ugc/clientai/core/api/SmartMethodParams;)V", "0");
    }
}
