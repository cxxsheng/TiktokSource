package com.bytedance.bpea.checker.fact;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CertStatementsManagerKt {
    public static final List<String> toStringList(JsonArray jsonArray) {
        if (jsonArray.size() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement element = it.next();
            try {
                Intrinsics.checkExpressionValueIsNotNull(element, "element");
                String asString = element.getAsString();
                Intrinsics.checkExpressionValueIsNotNull(asString, "element.asString");
                Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(asString)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bp.che.fact.CertStatementsManagerKt", "tstrli", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return arrayList;
    }
}
