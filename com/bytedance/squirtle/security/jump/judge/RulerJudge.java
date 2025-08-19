package com.bytedance.squirtle.security.jump.judge;

import X.C1235250i8m;
import X.C1236350iAY;
import X.C1236410iAe;
import X.C1236510iAo;
import X.C1236790iBG;
import X.C722102l6;
import X.C722402l9;
import X.InterfaceC1236670iB4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.api.JudgeType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes21.dex */
public final class RulerJudge implements InterfaceC1236670iB4 {
    @Override // X.InterfaceC1236670iB4
    public final boolean LIZ(int i) {
        return true;
    }

    @Override // X.InterfaceC1236670iB4
    public final C1236410iAe LIZJ(Map<String, String> map) {
        return null;
    }

    @Override // X.InterfaceC1236670iB4
    public final JudgeType LIZIZ() {
        return JudgeType.TYPE_RULER_CHECK;
    }

    public static C1236410iAe LIZLLL(Map map) {
        Object objCreateFailure;
        String asString;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        String asString6;
        String asString7;
        Object objCreateFailure2;
        long jLongValue;
        Object objCreateFailure3;
        int iIntValue;
        Map<String, ? extends Object> map2;
        Object obj;
        Object objFirstOrNull;
        ArrayList<C722402l9> arrayList;
        C722402l9 c722402l9;
        JsonElement jsonElement;
        List<? extends Object> list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("judge_scan_");
        sb.append(C1236510iAo.LIZ(JudgeType.TYPE_RULER_CHECK));
        Object obj2 = null;
        C722102l6 c722102l6 = (C722102l6) C1236350iAY.LIZIZ(StringBuilderCache.release(sb), null, new ALambdaS858S0100000_27(map, 63));
        try {
            C1235250i8m.LIZJ("RulerJudge", new ALambdaS858S0100000_27(c722102l6, 62));
            if (c722102l6 == null || (list = c722102l6.LJIIJ) == null) {
                objFirstOrNull = null;
            } else {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(list);
            }
            if (!(objFirstOrNull instanceof JsonObject)) {
                objFirstOrNull = null;
            }
            objCreateFailure = (JsonObject) objFirstOrNull;
            if (objCreateFailure == null) {
                if (c722102l6 != null && (arrayList = c722102l6.LJIIIZ) != null && (c722402l9 = (C722402l9) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null && (jsonElement = c722402l9.LJ) != null) {
                    objCreateFailure = jsonElement.getAsJsonObject();
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.jud.RulerJudge", "internalScanWithReal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        if (jsonObject == null) {
            C1235250i8m.LIZ("RulerSubEngine", "ruler execute failed", null);
            return new C1236410iAe(JudgeType.TYPE_RULER_CHECK, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))), 4);
        }
        C1235250i8m.LIZJ("RulerSubEngine", new ALambdaS832S0100000_1(jsonObject, 83));
        JsonElement jsonElement2 = jsonObject.get("rule_name");
        if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement3 = jsonObject.get("value");
        if (jsonElement3 != null) {
            asString2 = jsonElement3.getAsString();
        } else {
            asString2 = null;
        }
        JsonElement jsonElement4 = jsonObject.get("style");
        if (jsonElement4 != null) {
            asString3 = jsonElement4.getAsString();
        } else {
            asString3 = null;
        }
        JsonElement jsonElement5 = jsonObject.get("heading");
        if (jsonElement5 != null) {
            asString4 = jsonElement5.getAsString();
        } else {
            asString4 = null;
        }
        JsonElement jsonElement6 = jsonObject.get("body");
        if (jsonElement6 != null) {
            asString5 = jsonElement6.getAsString();
        } else {
            asString5 = null;
        }
        JsonElement jsonElement7 = jsonObject.get("positive_btn");
        if (jsonElement7 != null) {
            asString6 = jsonElement7.getAsString();
        } else {
            asString6 = null;
        }
        JsonElement jsonElement8 = jsonObject.get("negative_button");
        if (jsonElement8 != null) {
            asString7 = jsonElement8.getAsString();
        } else {
            asString7 = null;
        }
        if (c722102l6 != null) {
            try {
                map2 = c722102l6.LJII;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.ju.jud.RulerJudge", "internalScanWithReal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (map2 != null && (obj = map2.get("silent_mode_duration")) != null) {
                objCreateFailure2 = Long.valueOf(((Long) obj).longValue());
                Result.m1866constructorimpl(objCreateFailure2);
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                Long l = (Long) objCreateFailure2;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                if (asString2 == null) {
                    try {
                        Intrinsics.throwNpe();
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.squirtle.sec.ju.jud.RulerJudge", "internalScanWithReal", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                }
                int length = asString2.length();
                String strSubstring = asString2.substring(RangesKt___RangesKt.coerceAtLeast(0, length - 4), length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                objCreateFailure3 = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
                Result.m1866constructorimpl(objCreateFailure3);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                if (thM1869exceptionOrNullimpl != null) {
                    C1235250i8m.LIZ("RulerSubEngine", "risk level access falied", thM1869exceptionOrNullimpl);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                    obj2 = objCreateFailure3;
                }
                Integer num = (Integer) obj2;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                return new C1236410iAe(JudgeType.TYPE_RULER_CHECK, iIntValue, new C1236790iBG(asString3, asString4, asString5, asString6, asString7), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("hit_strategy", asString), TuplesKt.to("silent_mode_duration", Long.valueOf(jLongValue))));
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
    }
}
