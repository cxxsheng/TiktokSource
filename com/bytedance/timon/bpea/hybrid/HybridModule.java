package com.bytedance.timon.bpea.hybrid;

import X.AbstractC1244470iNe;
import X.C0X5F;
import X.C1243810iMa;
import X.C1243820iMb;
import X.C1243910iMk;
import X.C1243980iMr;
import X.C1244000iMt;
import X.C1244220iNF;
import X.C1244450iNc;
import X.C1250430iXG;
import X.C1250440iXH;
import android.app.Application;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.session.SessionChecker;
import com.bytedance.bpea.checker.fact.FactChecker;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HybridModule extends AbstractC1244470iNe {
    public static volatile HybridModule LJ;
    public final C1243820iMb LIZIZ = new C1243820iMb("Collect", "HybridTokenCert");
    public boolean LIZJ = true;
    public final Map<Integer, C1244450iNc> LIZLLL = MapsKt__MapsKt.mutableMapOf(new Pair(-3001, new C1244450iNc(-3001)), new Pair(-1000, new C1244450iNc(-1000)), new Pair(-1001, new C1244450iNc(-1001)), new Pair(-5001, new C1244450iNc(-5001)), new Pair(-5002, new C1244450iNc(-5002)), new Pair(-2101, new C1244450iNc(-2101)), new Pair(-2102, new C1244450iNc(-2102)), new Pair(-2001, new C1244450iNc(-2001)));

    public static HybridModule LJI() {
        if (LJ == null) {
            synchronized (HybridModule.class) {
                if (LJ == null) {
                    LJ = new HybridModule();
                }
            }
        }
        return LJ;
    }

    @Override // com.bytedance.timon.bpea.IBPEADomainModule
    public final String LIZJ() {
        return "hybirdModule";
    }

    @Override // X.AbstractC1244470iNe
    public final void LJFF(JsonObject jsonObject) {
        Iterator<Map.Entry<Integer, C1244450iNc>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ = jsonObject;
        }
    }

    @Override // com.bytedance.timon.bpea.IBPEADomainModule
    public final void LIZIZ(JsonObject jsonObject) {
        JsonObject asJsonObject;
        if (!this.LIZJ) {
            return;
        }
        JsonObject asJsonObject2 = null;
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("hybrid");
            if (asJsonObject != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConfigUpdate --> ");
                sb.append(asJsonObject.toString());
                StringBuilderCache.release(sb);
            }
        } else {
            asJsonObject = null;
        }
        LJII(asJsonObject);
        if (asJsonObject != null) {
            asJsonObject2 = asJsonObject.getAsJsonObject("errorStrategy");
        }
        LJFF(asJsonObject2);
    }

    public static void LJII(JsonObject jsonObject) {
        JsonObject asJsonObject;
        WebViewPageContextProvider webViewPageContextProvider = WebViewPageContextProvider.INSTANCE;
        webViewPageContextProvider.LIZIZ = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        C1250440iXH c1250440iXH = C1250440iXH.LIZJ;
        c1250440iXH.LIZIZ = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        long jLongValue = 300;
        if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject("context")) != null) {
            JsonPrimitive asJsonPrimitive = asJsonObject.getAsJsonPrimitive("cleanInterval");
            if (asJsonPrimitive != null && asJsonPrimitive.isNumber()) {
                jLongValue = asJsonPrimitive.getAsNumber().longValue();
            }
            JsonPrimitive asJsonPrimitive2 = asJsonObject.getAsJsonPrimitive("cleanThreshold");
            if (asJsonPrimitive2 != null && asJsonPrimitive2.isNumber()) {
                webViewPageContextProvider.LIZIZ = asJsonPrimitive2.getAsNumber().longValue() * 1000;
                c1250440iXH.LIZIZ = asJsonPrimitive2.getAsNumber().longValue() * 1000;
            }
            JsonPrimitive asJsonPrimitive3 = asJsonObject.getAsJsonPrimitive("enableSessionCheck");
            if (asJsonPrimitive3 != null && asJsonPrimitive3.isBoolean()) {
                SessionChecker.INSTANCE.setEnableSessionCheck(asJsonPrimitive3.getAsBoolean());
            }
        }
        C0X5F.LIZ(jLongValue * 1000);
        SessionChecker.INSTANCE.setLatestUrlGetter(AFLambdaS440S0000000_27.get$arr$(2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.AbstractC1244470iNe
    public final void LIZLLL(JsonArray jsonArray) throws BPEAException, IllegalAccessException, InstantiationException {
        if (jsonArray == null) {
            C1244220iNF.LIZJ(this.LIZIZ);
            Class[] clsArr = {C1243980iMr.class, C1243910iMk.class, C1244000iMt.class};
            if (C1243810iMa.LIZ) {
                clsArr = new Class[]{C1243980iMr.class, C1244000iMt.class};
            }
            C1244220iNF.LIZIZ(this.LIZIZ, clsArr);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            JsonElement jsonElement1 = next;
            Intrinsics.checkExpressionValueIsNotNull(jsonElement1, "jsonElement1");
            if (jsonElement1.isJsonPrimitive() && ((JsonPrimitive) jsonElement1).isString()) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            JsonElement jsonElement = (JsonElement) it2.next();
            if (jsonElement != null) {
                String asString = jsonElement.getAsString();
                if (asString != null) {
                    switch (asString.hashCode()) {
                        case -718049147:
                            if (!asString.equals("BDFactStrategyUnit")) {
                                break;
                            } else {
                                arrayList.add(FactChecker.class);
                                break;
                            }
                        case 495840462:
                            if (!asString.equals("BDLegalStrategyUnit")) {
                                break;
                            } else {
                                arrayList.add(C1243980iMr.class);
                                break;
                            }
                        case 1107321552:
                            if (!asString.equals("BDLimitStrategyUnit")) {
                                break;
                            } else {
                                arrayList.add(C1244000iMt.class);
                                break;
                            }
                        case 1682757909:
                            if (asString.equals("BDRuleStrategyUnit") && !C1243810iMa.LIZ) {
                                arrayList.add(C1243910iMk.class);
                                break;
                            } else {
                                break;
                            }
                            break;
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonPrimitive");
            }
        }
        C1244220iNF.LIZJ(this.LIZIZ);
        C1243820iMb c1243820iMb = this.LIZIZ;
        Object[] array = arrayList.toArray(new Class[0]);
        if (array != null) {
            C1244220iNF.LIZIZ(c1243820iMb, (Class[]) array);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // X.AbstractC1244470iNe, com.bytedance.timon.bpea.IBPEADomainModule
    public final void LIZ(JsonObject jsonObject, Application application, Integer num) {
        JsonObject asJsonObject;
        JsonPrimitive asJsonPrimitive;
        Iterator<Map.Entry<Integer, C1244450iNc>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZIZ = num;
        }
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("hybrid");
            if (asJsonObject != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("enable")) != null && asJsonPrimitive.isBoolean()) {
                boolean z = true;
                if (!asJsonPrimitive.getAsBoolean()) {
                    z = false;
                }
                this.LIZJ = z;
            }
        } else {
            asJsonObject = null;
        }
        if (!this.LIZJ) {
            return;
        }
        if (asJsonObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init --> ");
            sb.append(asJsonObject.toString());
            StringBuilderCache.release(sb);
        }
        super.LIZ(asJsonObject, application, num);
        C1244450iNc c1244450iNc = this.LIZLLL.get(-3001);
        if (c1244450iNc != null) {
            C1244220iNF.LIZ(this.LIZIZ, "RulerChecker", -3001, c1244450iNc);
        }
        C1244450iNc c1244450iNc2 = this.LIZLLL.get(-1000);
        if (c1244450iNc2 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "LegalChecker", -1000, c1244450iNc2);
        }
        C1244450iNc c1244450iNc3 = this.LIZLLL.get(-1001);
        if (c1244450iNc3 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "LegalChecker", -1001, c1244450iNc3);
        }
        C1244450iNc c1244450iNc4 = this.LIZLLL.get(-5001);
        if (c1244450iNc4 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "FactChecker", -5001, c1244450iNc4);
        }
        C1244450iNc c1244450iNc5 = this.LIZLLL.get(-5002);
        if (c1244450iNc5 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "FactChecker", -5002, c1244450iNc5);
        }
        C1244450iNc c1244450iNc6 = this.LIZLLL.get(-2101);
        if (c1244450iNc6 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "ConditionChecker", -2101, c1244450iNc6);
        }
        C1244450iNc c1244450iNc7 = this.LIZLLL.get(-2102);
        if (c1244450iNc7 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "ConditionChecker", -2102, c1244450iNc7);
        }
        C1244450iNc c1244450iNc8 = this.LIZLLL.get(-2001);
        if (c1244450iNc8 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "ConditionChecker", -2001, c1244450iNc8);
        }
        SessionChecker sessionChecker = SessionChecker.INSTANCE;
        sessionChecker.addPageContextProviders(C1250440iXH.LIZJ);
        sessionChecker.addPageContextProviders(WebViewPageContextProvider.INSTANCE);
        sessionChecker.addApiContextProvider(C1250430iXG.LIZJ);
        LJII(asJsonObject);
    }
}
