package kotlin.jvm.internal;

import X.C02G4;
import X.C1235250i8m;
import X.C1235360i8x;
import X.C1235370i8y;
import X.C1235390i90;
import X.C1235450i96;
import X.C1235460i97;
import X.C1246490iQu;
import X.C722102l6;
import X.C722402l9;
import android.app.ActivityManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.route.impl.RulerEngineExecute;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS117S0201000_27 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS117S0201000_27 aLambdaS117S0201000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("api_id", String.valueOf(aLambdaS117S0201000_27.i2));
        jSONObject.put("issue_type", "leakage_error");
        jSONObject.put("stack_trace", ((Throwable) aLambdaS117S0201000_27.l1).getStackTrace());
        if (!((List) aLambdaS117S0201000_27.l0).isEmpty()) {
            jSONObject.put("replaceProcess", C1246490iQu.LIZ((ActivityManager.RunningAppProcessInfo) ((List) aLambdaS117S0201000_27.l0).get(0)));
        }
        TMDataCollector.INSTANCE.reportMonitorEvent("timon_major_issue", jSONObject, null, jSONObject2, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS117S0201000_27 aLambdaS117S0201000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("api_id", String.valueOf(aLambdaS117S0201000_27.i2));
        jSONObject.put("issue_type", "replace_error");
        jSONObject.put("replaceProcess", C1246490iQu.LIZ((ActivityManager.RunningAppProcessInfo) aLambdaS117S0201000_27.l1));
        jSONObject.put("originProcess", C1246490iQu.LIZ((ActivityManager.RunningAppProcessInfo) aLambdaS117S0201000_27.l0));
        TMDataCollector.INSTANCE.reportMonitorEvent("timon_major_issue", jSONObject, null, jSONObject2, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS117S0201000_27 aLambdaS117S0201000_27) {
        int iIntValue;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        C1235360i8x c1235360i8x = (C1235360i8x) aLambdaS117S0201000_27.l0;
        C02G4 c02g4 = c1235360i8x.LJIILL;
        if (c02g4 == null && (c02g4 = c1235360i8x.LJIILJJIL) == null) {
            return C1235370i8y.LIZIZ;
        }
        Map mapLIZ = ((RulerEngineExecute) aLambdaS117S0201000_27.l1).LIZ(aLambdaS117S0201000_27.i2, c02g4, c1235360i8x);
        mapLIZ.put("source", "router_risk_inspect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanTrace params=");
        sb.append(mapLIZ);
        C1235250i8m.LIZIZ("RulerEngineExecute", StringBuilderCache.release(sb));
        Pair pairLIZIZ = C1235390i90.LIZIZ(new ALambdaS858S0100000_27(mapLIZ, 73));
        C722102l6 c722102l6 = (C722102l6) pairLIZIZ.getFirst();
        StringBuilder sb2 = new StringBuilder();
        for (String str : c722102l6.LJFF) {
            if (sb2.length() > 1) {
                sb2.append("|");
            }
            sb2.append(str);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C722402l9> it = c722102l6.LJIIIZ.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement2 = it.next().LJ;
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("risk")) != null) {
                arrayList.add(Integer.valueOf(jsonElement.getAsInt()));
            }
        }
        if (arrayList.size() > 0) {
            CollectionsKt___CollectionsKt.sortDescending(arrayList);
            iIntValue = ((Number) arrayList.get(0)).intValue();
        } else {
            iIntValue = 300;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ScanTrace Result policyNames=");
        sb3.append((Object) sb2);
        sb3.append(", riskLevel=");
        sb3.append(iIntValue);
        C1235250i8m.LIZIZ("RulerEngineExecute", StringBuilderCache.release(sb3));
        String string = c02g4.toString();
        String string2 = sb2.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "policyNames.toString()");
        return new C1235460i97(string, iIntValue, ((Number) pairLIZIZ.getSecond()).longValue(), string2, 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS117S0201000_27 aLambdaS117S0201000_27) {
        String str;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        C1235360i8x c1235360i8x = (C1235360i8x) aLambdaS117S0201000_27.l0;
        C02G4 c02g4 = c1235360i8x.LJIILL;
        if (c02g4 == null && (c02g4 = c1235360i8x.LJIILJJIL) == null) {
            return C1235370i8y.LIZ;
        }
        Map mapLIZ = ((RulerEngineExecute) aLambdaS117S0201000_27.l1).LIZ(aLambdaS117S0201000_27.i2, c02g4, c1235360i8x);
        mapLIZ.put("source", "router_control");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanNode params=");
        sb.append(mapLIZ);
        C1235250i8m.LIZIZ("RulerEngineExecute", StringBuilderCache.release(sb));
        Pair pairLIZIZ = C1235390i90.LIZIZ(new ALambdaS858S0100000_27(mapLIZ, 74));
        C722102l6 c722102l6 = (C722102l6) pairLIZIZ.getFirst();
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : c722102l6.LJFF) {
            if (sb2.length() > 0) {
                sb2.append("|");
            }
            sb2.append(str2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C722402l9> it = c722102l6.LJIIIZ.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement2 = it.next().LJ;
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("action")) != null && (asString = jsonElement.getAsString()) != null) {
                arrayList.add(asString);
            }
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, new Comparator<String>() { // from class: X.02DQ
                @Override // java.util.Comparator
                public final int compare(String str3, String str4) {
                    if (!Intrinsics.areEqual(str3, str4)) {
                        if (!Intrinsics.areEqual(str3, "block")) {
                            if (!Intrinsics.areEqual(str4, "block")) {
                                if (!Intrinsics.areEqual(str3, "warning")) {
                                    if (Intrinsics.areEqual(str4, "warning")) {
                                        return 1;
                                    }
                                    return 0;
                                }
                                return -1;
                            }
                            return 1;
                        }
                        return -1;
                    }
                    return 0;
                }
            });
        }
        String str3 = "pass";
        if (arrayList.size() <= 0) {
            str = "pass";
        } else {
            str = (String) arrayList.get(0);
            int iHashCode = str.hashCode();
            if (iHashCode != 3433489) {
                if (iHashCode != 93832333) {
                    if (iHashCode == 1124446108) {
                        str.equals("warning");
                    }
                } else if (str.equals("block")) {
                    str3 = "block";
                }
            } else {
                str.equals("pass");
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ScanNode result policyNames=");
        sb3.append((Object) sb2);
        sb3.append(", downgrade=");
        sb3.append(str3);
        C1235250i8m.LIZIZ("RulerEngineExecute", StringBuilderCache.release(sb3));
        String string = c02g4.toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string2 = sb2.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "policyNames.toString()");
        return new C1235450i96(string, null, jCurrentTimeMillis, string2, str, str3, ((Number) pairLIZIZ.getSecond()).longValue(), 66);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0201000_27(ActivityManager.RunningAppProcessInfo runningAppProcessInfo, ActivityManager.RunningAppProcessInfo runningAppProcessInfo2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = runningAppProcessInfo;
        this.l1 = runningAppProcessInfo2;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0201000_27(RulerEngineExecute rulerEngineExecute, C1235360i8x c1235360i8x, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = rulerEngineExecute;
        this.l0 = c1235360i8x;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS117S0201000_27(int i, Throwable th, List list, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = th;
        this.l0 = list;
    }
}
