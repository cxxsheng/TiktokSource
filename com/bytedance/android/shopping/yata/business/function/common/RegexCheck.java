package com.bytedance.android.shopping.yata.business.function.common;

import X.C0E62;
import X.C0E6Y;
import X.C353970DnU;
import X.C354060Dnd;
import X.InterfaceC354070Dne;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes53.dex */
public final class RegexCheck {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC354070Dne interfaceC354070Dne, String str, Map map) {
        Map map2;
        String str2 = (String) map.get("failed_trigger");
        Object obj = map.get("trigger_match_vo");
        if (obj instanceof Map) {
            map2 = (Map) obj;
        } else {
            map2 = null;
        }
        if (interfaceC354070Dne.LJFF().isTruthyValue(map2)) {
            List<C0E6Y> nodeListFilterFields = interfaceC354070Dne.LIZJ().getNodeListFilterFields(new ALambdaS891S0100000_7(map2, (Map<String, ?>) 492));
            if (nodeListFilterFields != null) {
                for (C0E6Y c0e6y : nodeListFilterFields) {
                    if (interfaceC354070Dne.LJFF().isTruthyValue(str2)) {
                        interfaceC354070Dne.LIZJ().triggerEvent(null, c0e6y.getKey(), str2, null);
                    }
                }
                return;
            }
            return;
        }
        if (interfaceC354070Dne.LJFF().isTruthyValue(str2)) {
            interfaceC354070Dne.LIZJ().triggerEvent(null, str, str2, null);
        }
    }

    public static boolean LIZ(String selfEventName, InterfaceC354070Dne abilities, List list, Map map, C0E62 input, String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(selfEventName, "selfEventName");
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        Intrinsics.checkNotNullParameter(input, "input");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map map2 = (Map) it.next();
                String str2 = (String) map2.get("field_path");
                if (abilities.LJFF().isFalsyValue(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("field_path(");
                    sb.append(str2);
                    sb.append(") is nullOrEmpty");
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        ECLogService.INSTANCE.tag("yata_business_RegexCheck").d(msg);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.y.bu.mon.ya", "d", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                    }
                    C354060Dnd.LIZ(abilities, selfEventName, "field_path is empty", input);
                }
                String str3 = (String) map2.get("regex");
                Object objValueOf = "";
                if (str3 == null) {
                    str3 = "";
                }
                C353970DnU c353970DnULJFF = abilities.LJFF();
                Intrinsics.checkNotNull(str2);
                Object obj = c353970DnULJFF.get(map, str2, null);
                if (obj instanceof Boolean) {
                    objValueOf = String.valueOf(((Boolean) obj).booleanValue());
                } else if (obj instanceof Number) {
                    objValueOf = String.valueOf(obj);
                } else if (!abilities.LJFF().isNull(obj)) {
                    if (obj instanceof String) {
                        objValueOf = obj;
                    } else {
                        LIZIZ(abilities, str, map2);
                        C354060Dnd.LIZ(abilities, selfEventName, "target is illegal", input);
                        return false;
                    }
                }
                if (abilities.LJFF().isFalsyValue(Boolean.valueOf(new Regex(str3).matches((CharSequence) objValueOf)))) {
                    LIZIZ(abilities, str, map2);
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
