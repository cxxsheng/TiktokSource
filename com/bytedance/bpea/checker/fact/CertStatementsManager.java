package com.bytedance.bpea.checker.fact;

import X.C0USM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CertStatementsManager {
    public static final CertStatementsManager INSTANCE = new CertStatementsManager();
    public static Map<String, StatementConverter<?>> statementConverterMap = new ConcurrentHashMap();
    public static Map<String, BusinessStatement> localStatements = MapsKt__MapsKt.emptyMap();
    public static Map<String, BusinessStatement> cloudStatements = MapsKt__MapsKt.emptyMap();
    public static final Gson gsonInstance = new Gson();

    public final Map<String, StatementConverter<?>> getStatementConverterMap$fact_checker_release() {
        return statementConverterMap;
    }

    public final void manualLoadBusinessInfo() {
        Iterator<Map.Entry<String, BusinessStatement>> it = cloudStatements.entrySet().iterator();
        while (it.hasNext()) {
            BusinessStatement value = it.next().getValue();
            if (!value.getHasPreLoaded()) {
                value.autoLoad();
            }
        }
        Iterator<Map.Entry<String, BusinessStatement>> it2 = localStatements.entrySet().iterator();
        while (it2.hasNext()) {
            BusinessStatement value2 = it2.next().getValue();
            if (!value2.getHasPreLoaded()) {
                value2.autoLoad();
            }
        }
    }

    public final void setStatementConverterMap$fact_checker_release(Map<String, StatementConverter<?>> map) {
        statementConverterMap = map;
    }

    public final void injectLocalStatement(Map<String, C0USM> map) {
        if (map.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C0USM> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new BusinessStatement(entry.getValue()));
        }
        localStatements = linkedHashMap;
    }

    private final List<String> parseActionType(JsonObject jsonObject) {
        Object objCreateFailure;
        Object obj = null;
        try {
            if (jsonObject.has("action_types")) {
                JsonArray asJsonArray = jsonObject.getAsJsonArray("action_types");
                Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "statementObj.getAsJsonAr…ATEMENT_KEY_ACTION_TYPES)");
                objCreateFailure = CertStatementsManagerKt.toStringList(asJsonArray);
            } else if (jsonObject.has("action_type")) {
                JsonArray asJsonArray2 = jsonObject.getAsJsonArray("action_type");
                Intrinsics.checkExpressionValueIsNotNull(asJsonArray2, "statementObj.getAsJsonAr…TATEMENT_KEY_ACTION_TYPE)");
                objCreateFailure = CertStatementsManagerKt.toStringList(asJsonArray2);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.che.fact.CertStatementsManager", "parseActionType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        List<String> list = (List) obj;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    private final List<String> parseDataType(JsonObject jsonObject) {
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            JsonArray asJsonArray = jsonObject.getAsJsonArray("data_types");
            Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "statementObj.getAsJsonAr…STATEMENT_KEY_DATA_TYPES)");
            objCreateFailure = CertStatementsManagerKt.toStringList(asJsonArray);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.che.fact.CertStatementsManager", "parseDataType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<String> list = (List) objCreateFailure;
        if (list == null) {
            try {
                JsonElement jsonElement = jsonObject.get("data_types");
                Intrinsics.checkExpressionValueIsNotNull(jsonElement, "statementObj.get(BPEA_STATEMENT_KEY_DATA_TYPES)");
                String dataType = jsonElement.getAsString();
                Intrinsics.checkExpressionValueIsNotNull(dataType, "dataType");
                objCreateFailure2 = CollectionsKt__CollectionsJVMKt.listOf(dataType);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.bp.che.fact.CertStatementsManager", "parseDataType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            list = (List) obj;
        }
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void updateStatementsByCloud(JsonObject jsonObject) {
        Set<String> setKeySet;
        JsonElement jsonElement;
        Object objCreateFailure;
        if (jsonObject != null && (setKeySet = jsonObject.keySet()) != null && setKeySet.size() > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String cert : jsonObject.keySet()) {
                try {
                    jsonElement = jsonObject.get(cert);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bp.che.fact.CertStatementsManager", "updateStatementsByCloud", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (jsonElement != null) {
                    JsonObject jsonObject2 = (JsonObject) jsonElement;
                    CertStatementsManager certStatementsManager = INSTANCE;
                    List<String> actionType = certStatementsManager.parseActionType(jsonObject2);
                    List<String> dataType = certStatementsManager.parseDataType(jsonObject2);
                    try {
                        objCreateFailure = gsonInstance.toJson((JsonElement) jsonObject2.getAsJsonObject("params"));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.bp.che.fact.CertStatementsManager", "updateStatementsByCloud", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    String str = (String) objCreateFailure;
                    if (str == null) {
                        str = "";
                    }
                    Intrinsics.checkExpressionValueIsNotNull(cert, "cert");
                    linkedHashMap.put(cert, new BusinessStatement(new C0USM(actionType, dataType, str)));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                }
                CatcherTrace.reportThrowable(th, "c.b.bp.che.fact.CertStatementsManager", "updateStatementsByCloud", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            cloudStatements = linkedHashMap;
        }
    }

    public final <T> void addConverter(String str, StatementConverter<T> statementConverter) {
        statementConverterMap.put(str, statementConverter);
    }

    public final Object getCertStatement(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        if (cloudStatements.containsKey(str)) {
            BusinessStatement businessStatement = cloudStatements.get(str);
            if (businessStatement == null) {
                return null;
            }
            return businessStatement.get(str2);
        }
        BusinessStatement businessStatement2 = localStatements.get(str);
        if (businessStatement2 == null) {
            return null;
        }
        return businessStatement2.get(str2);
    }
}
