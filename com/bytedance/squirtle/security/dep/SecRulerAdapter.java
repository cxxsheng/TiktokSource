package com.bytedance.squirtle.security.dep;

import X.C021W;
import X.C02AP;
import X.C1236250iAO;
import X.C5781027c;
import X.C721202kx;
import X.C722102l6;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.ExprRunner;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprException;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.bytedance.squirtle.security.config.SecDomainHelper;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes.dex */
public final class SecRulerAdapter {
    public static final SecRulerAdapter LIZJ = new SecRulerAdapter();
    public static final AtomicBoolean LIZ = new AtomicBoolean();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SecRulerAdapter$RULER_COMMON_HEADER$2) new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.squirtle.security.dep.SecRulerAdapter$RULER_COMMON_HEADER$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
            long updateVersionCode;
            int appId;
            Pair[] pairArr = new Pair[3];
            Long l = C1236250iAO.LIZJ;
            if (l != null) {
                updateVersionCode = l.longValue();
            } else {
                updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
            }
            pairArr[0] = TuplesKt.to("update_version_code", Long.valueOf(updateVersionCode));
            Integer num = C1236250iAO.LIZLLL;
            if (num != null) {
                appId = num.intValue();
            } else {
                appId = AppContextManager.INSTANCE.getAppId();
            }
            pairArr[1] = TuplesKt.to(Constants.APP_ID, Integer.valueOf(appId));
            pairArr[2] = TuplesKt.to("os_name", "android");
            return MapsKt__MapsKt.mapOf(pairArr);
        }
    });

    public static List LJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Func[]{new Func() { // from class: X.025x
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                if (list != null && list.size() >= 2) {
                    boolean z = false;
                    Object obj = list.get(0);
                    Object obj2 = null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str = (String) obj;
                    Object obj3 = list.get(1);
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    String str2 = (String) obj3;
                    if (str == null || str.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        return "";
                    }
                    try {
                        Uri uriLJFF = Uri.parse(str);
                        if (uriLJFF == null || uriLJFF.getScheme() == null) {
                            AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
                            uriLJFF = SecRulerAdapter.LJFF(str);
                        }
                        if (uriLJFF == null || uriLJFF.isOpaque()) {
                            return "";
                        }
                        return uriLJFF.getQueryParameter(str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dep.SecRulerAdapter$prepareCustomizeFunc$1", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj2 = objCreateFailure;
                        }
                        Void r5 = (Void) obj2;
                        if (r5 != null) {
                            return r5;
                        }
                    }
                }
                return "";
            }
        }, new Func() { // from class: X.025y
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                Object objCreateFailure;
                if (list != null && !list.isEmpty()) {
                    boolean z = false;
                    Object obj = list.get(0);
                    Object obj2 = null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str == null || str.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        return "";
                    }
                    try {
                        Uri uri = Uri.parse(str);
                        if (uri == null || uri.getScheme() == null) {
                            AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
                            uri = SecRulerAdapter.LJFF(str);
                        }
                        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                        objCreateFailure = C5767026o.LIZIZ(uri);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dep.SecRulerAdapter$prepareCustomizeFunc$2", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj2 = objCreateFailure;
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                }
                return "";
            }
        }, new Func() { // from class: X.025w
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                Object objCreateFailure;
                if (list != null && !list.isEmpty()) {
                    boolean z = false;
                    Object obj = list.get(0);
                    Object obj2 = null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str == null || str.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        return "";
                    }
                    try {
                        Uri uri = Uri.parse(str);
                        if (uri == null || uri.getScheme() == null) {
                            AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
                            uri = SecRulerAdapter.LJFF(str);
                        }
                        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                        objCreateFailure = uri.getPath();
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dep.SecRulerAdapter$prepareCustomizeFunc$3", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj2 = objCreateFailure;
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                }
                return "";
            }
        }, new Func() { // from class: X.022Q
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                Object objCreateFailure;
                if (list != null && !list.isEmpty()) {
                    Object obj = list.get(0);
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    try {
                        objCreateFailure = Uri.decode((String) obj);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.dep.SecRulerAdapter$prepareCustomizeFunc$4", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        return objCreateFailure;
                    }
                }
                return null;
            }
        }, new Func() { // from class: X.026d
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                if (list != null && !list.isEmpty()) {
                    Object obj = list.get(0);
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    return Float.valueOf(SecDomainHelper.LIZ((String) obj));
                }
                return Boolean.FALSE;
            }
        }, new Func() { // from class: X.026U
            @Override // com.bytedance.ruler.base.interfaces.Func
            public final Object execute(List<? extends Object> list) {
                String str;
                int length;
                if (list != null && list.size() >= 2) {
                    Object obj = list.get(0);
                    Object obj2 = null;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str2 = (String) obj;
                    Object obj3 = list.get(1);
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    if (str2 == null || obj3 == null) {
                        return null;
                    }
                    AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 2, 2, (Object) null);
                    if (listSplit$default.size() == 1) {
                        str = "";
                    } else {
                        str = (String) listSplit$default.get(1);
                    }
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                    String str3 = (String) listSplit$default2.get(0);
                    Iterator it = SequencesKt___SequencesKt.withIndex(StringsKt___StringsKt.asSequence(str3)).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Character.isDigit(((Character) ((IndexedValue) next).getValue()).charValue())) {
                            obj2 = next;
                            break;
                        }
                    }
                    IndexedValue indexedValue = (IndexedValue) obj2;
                    if (indexedValue != null) {
                        length = indexedValue.getIndex();
                        if (str3 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    } else {
                        length = str3.length();
                    }
                    String strSubstring = str3.substring(0, length);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('.');
                    sb.append(str);
                    linkedHashMap.put("suffixDomain", StringBuilderCache.release(sb));
                    linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, obj3);
                    linkedHashMap.put("host", str2);
                    linkedHashMap.put("bizid", strSubstring);
                    linkedHashMap.put("tags", listSplit$default2);
                    linkedHashMap.put("source", "zijieapi");
                    return SecRulerAdapter.LIZJ.LIZIZ(linkedHashMap);
                }
                return Boolean.FALSE;
            }
        }});
    }

    public final synchronized void LIZLLL() {
        if (LIZ.compareAndSet(false, true)) {
            Iterator it = LJ().iterator();
            while (it.hasNext()) {
                C721202kx.LIZ((Func) it.next());
            }
            for (Operator operator : CollectionsKt__CollectionsJVMKt.listOf(new Operator() { // from class: X.026e
                @Override // com.bytedance.ruler.base.interfaces.Operator
                public final Object execute(List<? extends Object> list) throws ExprException {
                    validateParams(list, true);
                    if (list == null) {
                        Intrinsics.throwNpe();
                    }
                    Object obj = list.get(0);
                    Object obj2 = list.get(1);
                    if (obj instanceof String) {
                        if (obj2 instanceof Collection) {
                            for (Object obj3 : (Iterable) obj2) {
                                if ((obj3 instanceof String) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(obj3.toString()).matcher((CharSequence) obj).find()) {
                                    return Boolean.TRUE;
                                }
                            }
                            return Boolean.FALSE;
                        }
                        if (obj2 instanceof String) {
                            return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) obj2).matcher((CharSequence) obj).find());
                        }
                        throw new ExprException(101, "params invalid");
                    }
                    throw new ExprException(101, "params invalid");
                }
            })) {
                ExprRunner exprRunnerLIZIZ = C721202kx.LIZIZ();
                if (exprRunnerLIZIZ != null) {
                    exprRunnerLIZIZ.addOperator(operator);
                }
            }
            Iterator it2 = C021W.LIZIZ().iterator();
            while (it2.hasNext()) {
                C721202kx.LIZ((Func) it2.next());
            }
        }
    }

    public final C722102l6 LIZIZ(Map<String, ?> map) {
        LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) LIZIZ.getValue());
        linkedHashMap.putAll(map);
        return StrategyCenter.LJFF(linkedHashMap);
    }

    public static Uri LJFF(String str) {
        String strRelease = str;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease, '/', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = strRelease.length();
        }
        if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) strRelease, '.', iIndexOf$default, false, 4, (Object) null) > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(strRelease);
            strRelease = StringBuilderCache.release(sb);
        }
        return Uri.parse(strRelease);
    }

    public final boolean LIZ(String str, Map<String, ?> map) {
        LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) LIZIZ.getValue());
        linkedHashMap.putAll(map);
        Object result = C721202kx.LIZIZ().LIZ(new C5781027c(new C02AP(), linkedHashMap), str).getResult();
        if (!(result instanceof Boolean)) {
            result = null;
        }
        return Intrinsics.areEqual(result, Boolean.TRUE);
    }

    public final Object LIZJ(String str, Map<String, ?> map) {
        LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) LIZIZ.getValue());
        linkedHashMap.putAll(map);
        return C721202kx.LIZIZ().LIZ(new C5781027c(new C02AP(), linkedHashMap), str).getResult();
    }
}
