package com.bytedance.helios.sdk.engine;

import X.AbstractC1246530iQy;
import X.C1246410iQm;
import X.C1246460iQr;
import X.C1246540iQz;
import X.C1247050iRo;
import X.C1247140iRx;
import X.C1247770iSy;
import X.C1247820iT3;
import X.C1248010iTM;
import X.C1248410iU0;
import X.C1250040iWd;
import X.InterfaceC1248060iTR;
import X.InterfaceC1248100iTV;
import X.InterfaceC1248160iTb;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.RenamedArrayMap;
import com.bytedance.helios.api.config.RuleInfo;
import com.bytedance.helios.api.consumer.FrequencyExtra;
import com.bytedance.helios.api.consumer.FrequencyLog;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class LegacyEngineManager implements InterfaceC1248060iTR {
    public static final LegacyEngineManager LIZLLL = new LegacyEngineManager();
    public static final Map<String, Function0<Object>> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("$region", AFLambdaS325S0000000_27.get$arr$(22)), TuplesKt.to("$channel", AFLambdaS325S0000000_27.get$arr$(23)), TuplesKt.to("$version_code", AFLambdaS325S0000000_27.get$arr$(24)), TuplesKt.to("$device_id", AFLambdaS325S0000000_27.get$arr$(25)), TuplesKt.to("$os_version", AFLambdaS325S0000000_27.get$arr$(26)), TuplesKt.to("$first_start", AFLambdaS325S0000000_27.get$arr$(27)), TuplesKt.to("$app_id", AFLambdaS325S0000000_27.get$arr$(28)));
    public static Map<String, InterfaceC1248160iTb> LIZIZ = new LinkedHashMap();
    public static final C1247050iRo LIZJ = new C1247050iRo(true);

    @Override // X.InterfaceC1248060iTR
    public final String type() {
        return "legacy_engine";
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        for (RuleInfo ruleInfo : heliosEnvImpl.LJIIL.LJJI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('$');
            sb.append(ruleInfo.LIZIZ());
            String strRelease = StringBuilderCache.release(sb);
            final String strLIZIZ = ruleInfo.LIZIZ();
            linkedHashMap.put(strRelease, new InterfaceC1248160iTb(strLIZIZ) { // from class: X.0iT0
                public final String LIZ;

                {
                    this.LIZ = strLIZIZ;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1248160iTb
                public final boolean LIZ(PrivacyEventLegacy privacyEventLegacy) {
                    String str;
                    Context baseContext;
                    String string;
                    Object next;
                    ConcurrentHashMap<String, RuleInfo> concurrentHashMap = C1247780iSz.LIZ;
                    int i = privacyEventLegacy.K;
                    String str2 = this.LIZ;
                    String str3 = privacyEventLegacy.f7554J;
                    Application application = C1247780iSz.LIZJ;
                    if (application != null && (baseContext = application.getBaseContext()) != null && !C713302jg.LIZ(baseContext)) {
                        InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
                        InterfaceC1247890iTA interfaceC1247890iTA2 = C1248000iTL.LIZ;
                        if (interfaceC1247890iTA2 == null || (string = interfaceC1247890iTA2.getString("sky_eye_rule_update", "")) == null) {
                            string = "";
                        }
                        if (!TextUtils.equals(string, C1247780iSz.LIZIZ)) {
                            C1247780iSz.LIZIZ = string;
                            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{','}, false, 0, 6, (Object) null);
                            if (listSplit$default != null && !listSplit$default.isEmpty()) {
                                C1247780iSz.LIZ.clear();
                                for (String str4 : listSplit$default) {
                                    HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
                                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
                                    Iterator<T> it = heliosEnvImpl2.LJIIL.LJJI().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(str4, ((RuleInfo) next).LIZIZ())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    C1247780iSz c1247780iSz = C1247780iSz.LIZLLL;
                                    if (next == null) {
                                        HeliosEnvImpl heliosEnvImpl3 = HeliosEnvImpl.get();
                                        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl3, "HeliosEnvImpl.get()");
                                        RenamedArrayMap renamedArrayMap = heliosEnvImpl3.LJIILL;
                                        if (renamedArrayMap == null || (next = renamedArrayMap.get(str4)) == null) {
                                        }
                                    }
                                    C1247780iSz.LIZ.put(str4, next);
                                    c1247780iSz.LIZLLL(str4, true);
                                }
                            }
                        }
                    }
                    HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                    ApiConfig apiConfigLIZIZ = C1246540iQz.LIZIZ(i);
                    if (apiConfigLIZIZ != null && (str = apiConfigLIZIZ.LIZ) != null) {
                        str3 = str;
                    }
                    ConcurrentHashMap<String, RuleInfo> concurrentHashMap2 = C1247780iSz.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, RuleInfo> entry : concurrentHashMap2.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey(), str2)) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        if (((RuleInfo) entry2.getValue()).LIZ().contains(Integer.valueOf(i)) || CollectionsKt___CollectionsKt.contains(((RuleInfo) entry2.getValue()).LJ(), str3)) {
                            linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    boolean z = !linkedHashMap3.isEmpty();
                    if (z) {
                        privacyEventLegacy.P0.add(this.LIZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SceneCondition ruleName=");
                        sb2.append(this.LIZ);
                        sb2.append(" id=");
                        sb2.append(privacyEventLegacy.K);
                        sb2.append(" startedTime=");
                        sb2.append(privacyEventLegacy.U);
                        C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb2));
                    }
                    return z;
                }
            });
        }
        HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
        RenamedArrayMap renamedArrayMap = heliosEnvImpl2.LJIILL;
        Intrinsics.checkExpressionValueIsNotNull(renamedArrayMap, "HeliosEnvImpl.get().defaultRuleInfo");
        for (Map.Entry entry : renamedArrayMap.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('$');
            sb2.append((String) entry.getKey());
            String strRelease2 = StringBuilderCache.release(sb2);
            Object key = entry.getKey();
            Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
            final String str = (String) key;
            linkedHashMap.put(strRelease2, new InterfaceC1248160iTb(str) { // from class: X.0iT0
                public final String LIZ;

                {
                    this.LIZ = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1248160iTb
                public final boolean LIZ(PrivacyEventLegacy privacyEventLegacy) {
                    String str2;
                    Context baseContext;
                    String string;
                    Object next;
                    ConcurrentHashMap<String, RuleInfo> concurrentHashMap = C1247780iSz.LIZ;
                    int i = privacyEventLegacy.K;
                    String str22 = this.LIZ;
                    String str3 = privacyEventLegacy.f7554J;
                    Application application = C1247780iSz.LIZJ;
                    if (application != null && (baseContext = application.getBaseContext()) != null && !C713302jg.LIZ(baseContext)) {
                        InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
                        InterfaceC1247890iTA interfaceC1247890iTA2 = C1248000iTL.LIZ;
                        if (interfaceC1247890iTA2 == null || (string = interfaceC1247890iTA2.getString("sky_eye_rule_update", "")) == null) {
                            string = "";
                        }
                        if (!TextUtils.equals(string, C1247780iSz.LIZIZ)) {
                            C1247780iSz.LIZIZ = string;
                            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{','}, false, 0, 6, (Object) null);
                            if (listSplit$default != null && !listSplit$default.isEmpty()) {
                                C1247780iSz.LIZ.clear();
                                for (String str4 : listSplit$default) {
                                    HeliosEnvImpl heliosEnvImpl22 = HeliosEnvImpl.get();
                                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl22, "HeliosEnvImpl.get()");
                                    Iterator<T> it = heliosEnvImpl22.LJIIL.LJJI().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(str4, ((RuleInfo) next).LIZIZ())) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    C1247780iSz c1247780iSz = C1247780iSz.LIZLLL;
                                    if (next == null) {
                                        HeliosEnvImpl heliosEnvImpl3 = HeliosEnvImpl.get();
                                        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl3, "HeliosEnvImpl.get()");
                                        RenamedArrayMap renamedArrayMap2 = heliosEnvImpl3.LJIILL;
                                        if (renamedArrayMap2 == null || (next = renamedArrayMap2.get(str4)) == null) {
                                        }
                                    }
                                    C1247780iSz.LIZ.put(str4, next);
                                    c1247780iSz.LIZLLL(str4, true);
                                }
                            }
                        }
                    }
                    HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
                    ApiConfig apiConfigLIZIZ = C1246540iQz.LIZIZ(i);
                    if (apiConfigLIZIZ != null && (str2 = apiConfigLIZIZ.LIZ) != null) {
                        str3 = str2;
                    }
                    ConcurrentHashMap<String, RuleInfo> concurrentHashMap2 = C1247780iSz.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, RuleInfo> entry2 : concurrentHashMap2.entrySet()) {
                        if (Intrinsics.areEqual(entry2.getKey(), str22)) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry22 : linkedHashMap2.entrySet()) {
                        if (((RuleInfo) entry22.getValue()).LIZ().contains(Integer.valueOf(i)) || CollectionsKt___CollectionsKt.contains(((RuleInfo) entry22.getValue()).LJ(), str3)) {
                            linkedHashMap3.put(entry22.getKey(), entry22.getValue());
                        }
                    }
                    boolean z = !linkedHashMap3.isEmpty();
                    if (z) {
                        privacyEventLegacy.P0.add(this.LIZ);
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("SceneCondition ruleName=");
                        sb22.append(this.LIZ);
                        sb22.append(" id=");
                        sb22.append(privacyEventLegacy.K);
                        sb22.append(" startedTime=");
                        sb22.append(privacyEventLegacy.U);
                        C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb22));
                    }
                    return z;
                }
            });
        }
        InterfaceC1248160iTb interfaceC1248160iTb = new InterfaceC1248160iTb() { // from class: X.0iS9
            @Override // X.InterfaceC1248160iTb
            public final boolean LIZ(PrivacyEventLegacy privacyEventLegacy) {
                if (privacyEventLegacy.Q || (privacyEventLegacy.L0 == 1 && (!Intrinsics.areEqual(privacyEventLegacy.R, AbstractC1247170iS0.LIZLLL[0])))) {
                    privacyEventLegacy.P0.add("background");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("BackgroundCondition id=");
                    sb3.append(privacyEventLegacy.K);
                    sb3.append(" startedTime=");
                    sb3.append(privacyEventLegacy.U);
                    C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb3));
                }
                return privacyEventLegacy.Q;
            }
        };
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('$');
        sb3.append("background");
        linkedHashMap.put(StringBuilderCache.release(sb3), interfaceC1248160iTb);
        InterfaceC1248160iTb interfaceC1248160iTb2 = new InterfaceC1248160iTb() { // from class: X.0iRP
            @Override // X.InterfaceC1248160iTb
            public final boolean LIZ(PrivacyEventLegacy privacyEventLegacy) {
                Set<FrequencyLog> frequencyLogs;
                boolean zLJ = C1246790iRO.LJ(C1246790iRO.LIZIZ(privacyEventLegacy.K, privacyEventLegacy.b2), privacyEventLegacy);
                if (zLJ) {
                    privacyEventLegacy.P0.add("frequency");
                    FrequencyExtra frequencyExtra = privacyEventLegacy.v1;
                    if (frequencyExtra != null && (frequencyLogs = frequencyExtra.getFrequencyLogs()) != null) {
                        Iterator<T> it = frequencyLogs.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((FrequencyLog) it.next()).getName(), String.valueOf(privacyEventLegacy.K))) {
                                privacyEventLegacy.P0.add("frequency_api");
                            } else {
                                privacyEventLegacy.P0.add("frequency_group");
                            }
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("FrequencyCondition id=");
                    sb4.append(privacyEventLegacy.K);
                    sb4.append(" startedTime=");
                    sb4.append(privacyEventLegacy.U);
                    C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb4));
                }
                return zLJ;
            }
        };
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append('$');
        sb4.append("frequency");
        linkedHashMap.put(StringBuilderCache.release(sb4), interfaceC1248160iTb2);
        C1247050iRo c1247050iRo = new C1247050iRo(false);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append('$');
        sb5.append("parameter");
        linkedHashMap.put(StringBuilderCache.release(sb5), c1247050iRo);
        LIZIZ = linkedHashMap;
        HeliosEnvImpl heliosEnvImpl3 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl3, "HeliosEnvImpl.get()");
        List<RuleInfo> listLJJI = heliosEnvImpl3.LJIIL.LJJI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJI) {
            if (Intrinsics.areEqual(((RuleInfo) obj).LIZLLL(), "auto")) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RuleInfo ruleInfo2 = (RuleInfo) it.next();
            Iterator<T> it2 = C1248010iTM.LIZ.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1248100iTV) it2.next()).LIZ(ruleInfo2);
            }
        }
    }

    @Override // X.InterfaceC1248060iTR
    public final boolean LIZIZ(final PrivacyEventLegacy privacyEventLegacy, final boolean z) {
        List<C1247140iRx> listLIZJ;
        C1246460iQr c1246460iQrLJFF;
        String str;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        int i = privacyEventLegacy.K;
        String str2 = privacyEventLegacy.f7554J;
        HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
        ApiConfig apiConfigLIZIZ = C1246540iQz.LIZIZ(i);
        if (apiConfigLIZIZ != null && (str = apiConfigLIZIZ.LIZ) != null) {
            str2 = str;
        }
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        CopyOnWriteArrayList<C1247820iT3> copyOnWriteArrayListLIZ = heliosEnvImpl.LJIIL.LJFF().LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C1247820iT3> it = copyOnWriteArrayListLIZ.iterator();
        while (it.hasNext()) {
            C1247820iT3 next = it.next();
            C1247820iT3 c1247820iT3 = next;
            if (c1247820iT3.LIZ().contains(Integer.valueOf(i)) || (str2 != null && !StringsKt__StringsKt.isBlank(str2) && c1247820iT3.LJ().contains(str2))) {
                arrayList.add(next);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        Collection<C1247820iT3> collectionListOf = arrayList;
        if (zIsEmpty) {
            HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
            collectionListOf = CollectionsKt__CollectionsJVMKt.listOf(heliosEnvImpl2.LJIIL.LJFF().LIZIZ());
        }
        for (final C1247820iT3 c1247820iT32 : collectionListOf) {
            final Map mutableMap = MapsKt__MapsKt.toMutableMap(LIZ);
            for (final Map.Entry entry : ((LinkedHashMap) LIZIZ).entrySet()) {
                mutableMap.put(entry.getKey(), new Function0<Boolean>() { // from class: com.bytedance.helios.sdk.engine.LegacyEngineManager$validateRules$$inlined$forEach$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Boolean invoke() {
                        return Boolean.valueOf(((InterfaceC1248160iTb) entry.getValue()).LIZ(privacyEventLegacy));
                    }
                });
            }
            if (z) {
                listLIZJ = c1247820iT32.LIZIZ();
            } else {
                listLIZJ = c1247820iT32.LIZJ();
            }
            for (C1247140iRx c1247140iRx : listLIZJ) {
                boolean zLIZIZ = C1250040iWd.LIZIZ(c1247140iRx.LIZIZ(), mutableMap);
                C1247770iSy.LJ("Helios-Control-Api", "legacy_engine validateRules isBlock=" + z + " isEffectConfig=" + zLIZIZ + " effectExpression=" + c1247140iRx.LIZIZ() + " id=" + privacyEventLegacy.K + " startedTime=" + privacyEventLegacy.U);
                if (zLIZIZ && (!LIZIZ.isEmpty())) {
                    privacyEventLegacy.u1.setApiInfo(c1247820iT32);
                    privacyEventLegacy.u1.setControlConfig(c1247140iRx);
                    boolean zLIZIZ2 = C1250040iWd.LIZIZ(c1247140iRx.LIZ(), mutableMap);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("legacy_engine");
                    sb.append(" validateRules isBlock=");
                    sb.append(z);
                    sb.append(" isCondition=");
                    sb.append(zLIZIZ2);
                    sb.append(" conditionExpression=");
                    sb.append(c1247140iRx.LIZ());
                    sb.append(" id=");
                    sb.append(privacyEventLegacy.K);
                    sb.append(" startedTime=");
                    sb.append(privacyEventLegacy.U);
                    C1247770iSy.LJ("Helios-Control-Api", StringBuilderCache.release(sb));
                    if (zLIZIZ2) {
                        booleanRef.element = true;
                        privacyEventLegacy.u1.getHitControlConfigs().add(c1247140iRx);
                        if (z) {
                            int i2 = privacyEventLegacy.K;
                            if ((i2 == 102600 || i2 == 102601) && privacyEventLegacy.P0.contains("parameter")) {
                                LIZJ.LIZ(privacyEventLegacy);
                            }
                            C1247820iT3 c1247820iT33 = (C1247820iT3) privacyEventLegacy.u1.getApiInfo();
                            if (c1247820iT33 != null) {
                                c1246460iQrLJFF = c1247820iT33.LJFF();
                            } else {
                                c1246460iQrLJFF = null;
                            }
                            Pair<Boolean, Object> pairLIZIZ = C1246410iQm.LIZIZ(privacyEventLegacy.K, privacyEventLegacy.Z, privacyEventLegacy.u1.getReturnType(), c1246460iQrLJFF);
                            if (pairLIZIZ != null) {
                                privacyEventLegacy.u1.setInterceptResult(pairLIZIZ);
                            }
                            return booleanRef.element;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return booleanRef.element;
    }
}
