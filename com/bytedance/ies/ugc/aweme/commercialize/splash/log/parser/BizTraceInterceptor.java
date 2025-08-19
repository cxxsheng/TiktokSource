package com.bytedance.ies.ugc.aweme.commercialize.splash.log.parser;

import O.O;
import X.AbstractC21287518Cg;
import X.AbstractC21288118Cm;
import X.C21288018Cl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BizTraceInterceptor extends AbstractC21287518Cg {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(62));

    @Override // X.AbstractC21287518Cg
    public final boolean LIZIZ(AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        return tracePoint instanceof C21288018Cl;
    }

    @Override // X.AbstractC21287518Cg
    public final void LIZ(List<? extends AbstractC21288118Cm> targetList, Map<String, Object> dataMap) throws Throwable {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        try {
            Object jSONObject = ((LinkedHashMap) dataMap).get("biz");
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                dataMap.put("biz", jSONObject);
            }
            JSONObject jSONObject2 = (JSONObject) jSONObject;
            for (AbstractC21288118Cm abstractC21288118Cm : targetList) {
                if (!jSONObject2.has(abstractC21288118Cm.LIZ)) {
                    jSONObject2.put(abstractC21288118Cm.LIZ, abstractC21288118Cm.LIZIZ());
                } else {
                    new StringBuilder();
                    throw new IllegalStateException(O.C("Already has a key named ", abstractC21288118Cm.LIZ));
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.log.par.BizTraceInterceptor", "oint", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && ((Boolean) this.LIZ.getValue()).booleanValue()) {
            throw thM1869exceptionOrNullimpl;
        }
    }
}
