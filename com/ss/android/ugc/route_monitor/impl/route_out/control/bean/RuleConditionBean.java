package com.ss.android.ugc.route_monitor.impl.route_out.control.bean;

import X.C02V6;
import X.C1254020id3;
import X.C1254530ids;
import X.C1254550idu;
import X.C599902Fm;
import android.net.Uri;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import com.tt.miniapp.change.DdlTimeType;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RuleConditionBean {
    public static final C02V6 Companion = new C02V6();
    public String key = "";
    public int operation;
    public Object value;

    public final String getKey() {
        return this.key;
    }

    public final int getOperation() {
        return this.operation;
    }

    public final Object getValue() {
        return this.value;
    }

    private final boolean isEqualOperation() {
        int i = this.operation;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    private final boolean isCommonEqualMatchOperation() {
        int i = this.operation;
        if (!isEqualOperation() && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final JSONObject toJsonObject$route_monitor_release() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.key);
            jSONObject.put("operation", this.operation);
            Object objValueOf = this.value;
            if (objValueOf instanceof List) {
                objValueOf = C599902Fm.LJ((List) objValueOf);
            } else if (objValueOf instanceof Map) {
                if (objValueOf != null) {
                    objValueOf = C599902Fm.LJFF((Map) objValueOf);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                }
            } else if (objValueOf instanceof Integer) {
                objValueOf = Long.valueOf(((Number) objValueOf).intValue());
            }
            jSONObject.put("value", objValueOf);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.RuleConditionBean", "toJsonObject$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return jSONObject;
        }
    }

    private final boolean commonEqualMatch(Object obj) {
        boolean zAreEqual;
        int i = this.operation;
        if (i != 5) {
            if (i != 6) {
                Object obj2 = null;
                if (i != 7) {
                    if (i != 8) {
                        return false;
                    }
                    Object obj3 = this.value;
                    if (obj3 instanceof List) {
                        obj2 = obj3;
                    }
                    List list = (List) obj2;
                    if (list == null) {
                        return false;
                    }
                    zAreEqual = list.contains(obj);
                } else {
                    Object obj4 = this.value;
                    if (obj4 instanceof List) {
                        obj2 = obj4;
                    }
                    List list2 = (List) obj2;
                    if (list2 == null) {
                        return false;
                    }
                    return list2.contains(obj);
                }
            } else {
                zAreEqual = Intrinsics.areEqual(obj, this.value);
            }
            return !zAreEqual;
        }
        return Intrinsics.areEqual(obj, this.value);
    }

    private final boolean matchBooleanValue(ControlRule controlRule, boolean z) {
        String name;
        String str = this.key;
        int i = this.operation;
        Object obj = this.value;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchBooleanValue() called with: certId=");
        sb.append(controlRule.getCertId());
        sb.append(", ruleId=");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str);
        sb.append(", operation = ");
        sb.append(i);
        sb.append(", ruleValue = ");
        sb.append(obj);
        sb.append(", valueClass=");
        if (obj != null) {
            name = obj.getClass().getName();
        } else {
            name = "null";
        }
        sb.append(name);
        sb.append(", booleanValue = ");
        sb.append(z);
        logger.i("ControlRule", StringBuilderCache.release(sb));
        if (isEqualOperation()) {
            return commonEqualMatch(Boolean.valueOf(z));
        }
        C1254530ids.LIZ(controlRule, str, i);
        return false;
    }

    private final boolean matchListValue(ControlRule controlRule, Object obj) {
        String name;
        Object obj2;
        String str = this.key;
        int i = this.operation;
        Object obj3 = this.value;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchListValue() called with: certId=");
        sb.append(controlRule.getCertId());
        sb.append(", ruleId=");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str);
        sb.append(", operation = ");
        sb.append(i);
        sb.append(", ruleValue = ");
        sb.append(obj3);
        sb.append(", valueClass=");
        if (obj3 != null) {
            name = obj3.getClass().getName();
        } else {
            name = "null";
        }
        sb.append(name);
        sb.append(", valueAny = ");
        sb.append(obj);
        logger.i("ControlRule", StringBuilderCache.release(sb));
        if (!(obj3 instanceof List)) {
            obj2 = null;
        } else {
            obj2 = obj3;
        }
        List list = (List) obj2;
        if (list == null) {
            C1254530ids.LIZIZ(controlRule, str, i, obj3);
            return false;
        }
        if (i != 7) {
            if (i == 8) {
                if (!list.contains(C599902Fm.LIZ(obj))) {
                    return true;
                }
            } else {
                switch (i) {
                    case 12:
                    case 13:
                    case 14:
                        return getOperationResultByIn(obj3, obj, i);
                    case 15:
                    case 16:
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        return getOperationResultByNotIn(obj3, obj, i);
                    default:
                        C1254530ids.LIZ(controlRule, str, i);
                        break;
                }
            }
            return false;
        }
        return list.contains(C599902Fm.LIZ(obj));
    }

    private final boolean matchLongValue(ControlRule controlRule, long j) {
        String name;
        Object obj;
        String str = this.key;
        int i = this.operation;
        Object obj2 = this.value;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchLongValue() called with: certId=");
        sb.append(controlRule.getCertId());
        sb.append(", ruleId=");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str);
        sb.append(", operation = ");
        sb.append(i);
        sb.append(", ruleValue = ");
        sb.append(obj2);
        sb.append(", valueClass=");
        if (obj2 != null) {
            name = obj2.getClass().getName();
        } else {
            name = "null";
        }
        sb.append(name);
        sb.append(", longValue = ");
        sb.append(j);
        logger.i("ControlRule", StringBuilderCache.release(sb));
        if (isCommonEqualMatchOperation()) {
            return commonEqualMatch(Long.valueOf(j));
        }
        Object obj3 = null;
        if (!(obj2 instanceof Integer)) {
            obj = null;
        } else {
            obj = obj2;
        }
        Number number = (Number) obj;
        if (number == null) {
            if (obj2 instanceof Long) {
                obj3 = obj2;
            }
            number = (Number) obj3;
            if (number == null) {
                C1254530ids.LIZIZ(controlRule, str, i, obj2);
                return false;
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C1254530ids.LIZ(controlRule, str, i);
                        return false;
                    }
                    if (j > number.longValue()) {
                        return false;
                    }
                    return true;
                }
                if (j >= number.longValue()) {
                    return false;
                }
                return true;
            }
            if (j < number.longValue()) {
                return false;
            }
            return true;
        }
        if (j <= number.longValue()) {
            return false;
        }
        return true;
    }

    private final boolean matchMapValue(ControlRule controlRule, Map<String, ? extends Object> map) {
        String name;
        Object obj;
        String str = this.key;
        int i = this.operation;
        Object obj2 = this.value;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchMapValue() called with: certId=");
        sb.append(controlRule.getCertId());
        sb.append(", ruleId=");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str);
        sb.append(", operation = ");
        sb.append(i);
        sb.append(", ruleValue = ");
        sb.append(obj2);
        sb.append(", valueClass=");
        if (obj2 != null) {
            name = obj2.getClass().getName();
        } else {
            name = "null";
        }
        sb.append(name);
        sb.append(", mapValue = ");
        sb.append(map);
        logger.i("ControlRule", StringBuilderCache.release(sb));
        if (!(obj2 instanceof Map)) {
            obj = null;
        } else {
            obj = obj2;
        }
        Map map2 = (Map) obj;
        if (map2 == null) {
            C1254530ids.LIZIZ(controlRule, str, i, obj2);
            return false;
        }
        for (Map.Entry entry : map2.entrySet()) {
            if (!Intrinsics.areEqual(C599902Fm.LIZ(map2.get(entry.getKey())), C599902Fm.LIZ(map.get(entry.getKey())))) {
                return false;
            }
        }
        return true;
    }

    private final boolean matchStringValue(ControlRule controlRule, String str) {
        String name;
        Object obj;
        String str2 = this.key;
        int i = this.operation;
        Object obj2 = this.value;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchStringValue() called with: certId=");
        sb.append(controlRule.getCertId());
        sb.append(", ruleId=");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str2);
        sb.append(", operation = ");
        sb.append(i);
        sb.append(", ruleValue = ");
        sb.append(obj2);
        sb.append(", valueClass=");
        if (obj2 != null) {
            name = obj2.getClass().getName();
        } else {
            name = "null";
        }
        sb.append(name);
        sb.append(", stringValue = ");
        sb.append(str);
        logger.i("ControlRule", StringBuilderCache.release(sb));
        if (isCommonEqualMatchOperation()) {
            return commonEqualMatch(str);
        }
        if (!(obj2 instanceof String)) {
            obj = null;
        } else {
            obj = obj2;
        }
        String str3 = (String) obj;
        if (str3 == null) {
            C1254530ids.LIZIZ(controlRule, str2, i, obj2);
            return false;
        }
        switch (i) {
            case 9:
                return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str3, false, 2, (Object) null);
            case 10:
                return StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null);
            case 11:
                return StringsKt__StringsJVMKt.endsWith$default(str, str3, false, 2, null);
            default:
                C1254530ids.LIZ(controlRule, str2, i);
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean match(ControlRule controlRule, C1254550idu c1254550idu) {
        String string;
        if (this.operation == 0) {
            return true;
        }
        String str = this.key;
        switch (str.hashCode()) {
            case -1967941631:
                if (str.equals("androidIntentAction")) {
                    return matchListValue(controlRule, c1254550idu.LIZ);
                }
                break;
            case -1438232444:
                if (str.equals("productDiversion")) {
                    return matchBooleanValue(controlRule, c1254550idu.LJII);
                }
                break;
            case -1263203643:
                if (str.equals("openUrl")) {
                    Uri uri = c1254550idu.LJFF;
                    if (uri == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    return matchStringValue(controlRule, string);
                }
                break;
            case -907987547:
                if (str.equals("scheme")) {
                    return matchListValue(controlRule, c1254550idu.LIZIZ);
                }
                break;
            case -714528385:
                if (str.equals("targetAppAndroid")) {
                    return matchListValue(controlRule, c1254550idu.LJ);
                }
                break;
            case -98099363:
                if (str.equals("bizData")) {
                    return matchMapValue(controlRule, c1254550idu.LJIIIIZZ);
                }
                break;
            case 3556:
                if (str.equals("os")) {
                    c1254550idu.getClass();
                    return matchListValue(controlRule, "android");
                }
                break;
            case 69094146:
                if (str.equals("fromScene")) {
                    return matchStringValue(controlRule, c1254550idu.LIZLLL);
                }
                break;
            case 688591589:
                if (str.equals(DdlTimeType.versionCode)) {
                    return matchLongValue(controlRule, c1254550idu.LJI);
                }
                break;
            case 1467830421:
                if (str.equals("lastCertId")) {
                    return matchStringValue(controlRule, c1254550idu.LIZJ.LIZ);
                }
                break;
        }
        if (!C1254020id3.LJ.LIZLLL.contains(this.key)) {
            String str2 = this.key;
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportControlRuleConditionKeyUnsupported() called with: rule = ");
            sb.append(controlRule.getRuleId());
            sb.append(", key = ");
            sb.append(str2);
            logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
            C1254530ids.LIZJ(controlRule, str2, null);
        }
        return true;
    }

    private final boolean getOperationResultByIn(Object obj, Object obj2, int i) {
        boolean zContains$default;
        if (!(obj instanceof List)) {
            obj = null;
        }
        List<String> list = (List) obj;
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (list != null && str != null) {
            for (String str2 : list) {
                if (i == 12) {
                    zContains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null);
                } else if (i == 13) {
                    zContains$default = StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null);
                } else if (i == 14) {
                    zContains$default = StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null);
                } else {
                    continue;
                }
                if (zContains$default) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean getOperationResultByNotIn(Object obj, Object obj2, int i) {
        if (!(obj instanceof List)) {
            obj = null;
        }
        List<String> list = (List) obj;
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (list != null && str != null) {
            for (String str2 : list) {
                if (i == 15) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                        return false;
                    }
                } else if (i == 16) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                        return false;
                    }
                } else if (i != 17 || StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
                    return false;
                }
            }
        }
        return true;
    }
}
