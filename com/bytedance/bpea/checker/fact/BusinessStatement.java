package com.bytedance.bpea.checker.fact;

import X.C0USM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BusinessStatement {
    public final Map<String, Object> actionParams = new LinkedHashMap();
    public final C0USM basicStatement;
    public boolean hasPreLoaded;

    public final boolean getHasPreLoaded() {
        return this.hasPreLoaded;
    }

    public final void autoLoad() {
        if (this.hasPreLoaded) {
            return;
        }
        for (String str : this.basicStatement.LIZ) {
            this.actionParams.put(str, loadBusinessByAction(str));
        }
        this.hasPreLoaded = true;
    }

    public BusinessStatement(C0USM c0usm) {
        this.basicStatement = c0usm;
    }

    public final Object get(String str) {
        Object objLoadBusinessByAction;
        if (!this.basicStatement.LIZ.contains(str)) {
            return null;
        }
        if (this.actionParams.containsKey(str)) {
            return this.actionParams.get(str);
        }
        if (this.hasPreLoaded || (objLoadBusinessByAction = loadBusinessByAction(str)) == null) {
            return null;
        }
        this.actionParams.put(str, objLoadBusinessByAction);
        return objLoadBusinessByAction;
    }

    private final Object loadBusinessByAction(String str) {
        StatementConverter<?> statementConverter;
        Object objCreateFailure;
        if (this.basicStatement.LIZ.contains(str) && (statementConverter = CertStatementsManager.INSTANCE.getStatementConverterMap$fact_checker_release().get(str)) != null) {
            try {
                JsonElement jsonElement = new JsonParser().parse(this.basicStatement.LIZJ);
                Intrinsics.checkExpressionValueIsNotNull(jsonElement, "JsonParser().parse(basicStatement.businessJson)");
                JsonElement jsonElement2 = jsonElement.getAsJsonObject().get(str);
                if (jsonElement2 != null) {
                    objCreateFailure = statementConverter.convert(jsonElement2.getAsJsonObject());
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bp.che.fact.BusinessStatement", "loadBusinessByAction", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                return objCreateFailure;
            }
        }
        return null;
    }
}
