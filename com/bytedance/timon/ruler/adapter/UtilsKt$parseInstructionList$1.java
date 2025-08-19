package com.bytedance.timon.ruler.adapter;

import X.C719602kh;
import X.C721202kx;
import X.InterfaceC719102kc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.ExprRunner;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class UtilsKt$parseInstructionList$1 extends Lambda implements Function1<JsonObject, Unit> {
    public UtilsKt$parseInstructionList$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject;
        try {
            JsonElement jsonElement = jsonObject2.get("cel");
            Intrinsics.checkExpressionValueIsNotNull(jsonElement, "it.get(\"cel\")");
            String cel = jsonElement.getAsString();
            if (jsonObject2.get("il") == null) {
                JsonArray jsonArray = new JsonArray();
                ExprRunner exprRunnerLIZIZ = C721202kx.LIZIZ();
                Intrinsics.checkExpressionValueIsNotNull(cel, "cel");
                List<InterfaceC719102kc> listLJ = exprRunnerLIZIZ.LJ(cel);
                if (listLJ != null) {
                    Iterator<InterfaceC719102kc> it = listLJ.iterator();
                    while (it.hasNext()) {
                        jsonArray.add(C719602kh.LIZ(it.next().LIZIZ()));
                    }
                }
                jsonObject2.add("il", jsonArray);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.UtilsKt$parseInstructionList$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
