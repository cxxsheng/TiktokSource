package com.bytedance.timon.bpea.datacollect;

import X.AbstractC1244470iNe;
import X.C1242400iKJ;
import X.C1242410iKK;
import X.C1243490iM4;
import X.C1243810iMa;
import X.C1243820iMb;
import X.C1243910iMk;
import X.C1243980iMr;
import X.C1244000iMt;
import X.C1244220iNF;
import X.C1244450iNc;
import android.app.Application;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.checker.fact.FactChecker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class DataCollectionModule extends AbstractC1244470iNe {
    public static volatile DataCollectionModule LJFF;
    public final C1243820iMb LIZIZ = new C1243820iMb("Collect", null);
    public boolean LIZJ = true;
    public final String LIZLLL = "DataCollectionModule";
    public final Map<Integer, C1244450iNc> LJ = MapsKt__MapsKt.mutableMapOf(new Pair(-3001, new C1244450iNc(-3001)), new Pair(-1000, new C1244450iNc(-1000)), new Pair(-1001, new C1244450iNc(-1001)), new Pair(-5001, new C1244450iNc(-5001)), new Pair(-5002, new C1244450iNc(-5002)), new Pair(-2101, new C1244450iNc(-2101)), new Pair(-2102, new C1244450iNc(-2102)), new Pair(-2001, new C1244450iNc(-2001)));

    public static DataCollectionModule LJI() {
        if (LJFF == null) {
            synchronized (DataCollectionModule.class) {
                if (LJFF == null) {
                    LJFF = new DataCollectionModule();
                }
            }
        }
        return LJFF;
    }

    @Override // com.bytedance.timon.bpea.IBPEADomainModule
    public final String LIZJ() {
        return "DataCollectionModule";
    }

    @Override // X.AbstractC1244470iNe
    public final void LJFF(JsonObject jsonObject) {
        Iterator<Map.Entry<Integer, C1244450iNc>> it = this.LJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ = jsonObject;
        }
    }

    @Override // com.bytedance.timon.bpea.IBPEADomainModule
    public final void LIZIZ(JsonObject jsonObject) {
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        if (!this.LIZJ) {
            return;
        }
        JsonObject asJsonObject4 = null;
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("dataCollection");
            if (asJsonObject != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConfigUpdate --> ");
                sb.append(asJsonObject.toString());
                StringBuilderCache.release(sb);
            }
        } else {
            asJsonObject = null;
        }
        Integer num = this.LIZ;
        if (num == null || (num.intValue() & 4) <= 0) {
            if (asJsonObject != null && (asJsonObject3 = asJsonObject.getAsJsonObject("limit")) != null) {
                asJsonObject2 = asJsonObject3.getAsJsonObject("dynamicList");
            } else {
                asJsonObject2 = null;
            }
            LJ(asJsonObject2);
        }
        if (asJsonObject != null) {
            asJsonObject4 = asJsonObject.getAsJsonObject("errorStrategy");
        }
        LJFF(asJsonObject4);
    }

    @Override // X.AbstractC1244470iNe
    public final void LJ(JsonObject jsonObject) {
        Object objCreateFailure;
        if (jsonObject == null) {
            objCreateFailure = null;
        } else {
            try {
                C1242410iKK c1242410iKK = C1242400iKJ.LIZ;
                C1242400iKJ.LIZ(new JSONObject(new Gson().toJson((JsonElement) jsonObject)));
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.bp.datacollect.DataCollectionModule", "setDynamicList", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243490iM4.LIZLLL().e(this.LIZLLL, "", thM1869exceptionOrNullimpl);
        }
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
        Iterator<Map.Entry<Integer, C1244450iNc>> it = this.LJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZIZ = num;
        }
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("dataCollection");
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
        C1244450iNc c1244450iNc = this.LJ.get(-3001);
        if (c1244450iNc != null) {
            C1244220iNF.LIZ(this.LIZIZ, "RulerChecker", -3001, c1244450iNc);
        }
        C1244450iNc c1244450iNc2 = this.LJ.get(-1000);
        if (c1244450iNc2 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "LegalChecker", -1000, c1244450iNc2);
        }
        C1244450iNc c1244450iNc3 = this.LJ.get(-1001);
        if (c1244450iNc3 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "LegalChecker", -1001, c1244450iNc3);
        }
        C1244450iNc c1244450iNc4 = this.LJ.get(-5001);
        if (c1244450iNc4 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "FactChecker", -5001, c1244450iNc4);
        }
        C1244450iNc c1244450iNc5 = this.LJ.get(-5002);
        if (c1244450iNc5 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "FactChecker", -5002, c1244450iNc5);
        }
        C1244450iNc c1244450iNc6 = this.LJ.get(-2101);
        if (c1244450iNc6 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "ConditionChecker", -2101, c1244450iNc6);
        }
        C1244450iNc c1244450iNc7 = this.LJ.get(-2102);
        if (c1244450iNc7 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "ConditionChecker", -2102, c1244450iNc7);
        }
        C1244450iNc c1244450iNc8 = this.LJ.get(-2001);
        if (c1244450iNc8 != null) {
            C1244220iNF.LIZ(this.LIZIZ, "ConditionChecker", -2001, c1244450iNc8);
        }
    }
}
