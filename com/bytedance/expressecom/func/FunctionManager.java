package com.bytedance.expressecom.func;

import X.AbstractC1250480iXL;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.baseecom.interfaces.ConstFunc;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.interfaces.IExprContext;
import com.bytedance.ruler.baseecom.models.ExprException;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes21.dex */
public final class FunctionManager {
    public final Map<String, Func> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("add", new ConstFunc() { // from class: X.0iXM
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null) {
                if ((list.get(0) instanceof Integer) && (list.get(1) instanceof Integer)) {
                    Object obj = list.get(0);
                    if (obj != null) {
                        int iIntValue = ((Integer) obj).intValue();
                        Object obj2 = list.get(1);
                        if (obj2 != null) {
                            return Integer.valueOf(iIntValue + ((Integer) obj2).intValue());
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(String.valueOf(list.get(0)));
                sb.append(String.valueOf(list.get(1)));
                return StringBuilderCache.release(sb);
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("array", new ConstFunc() { // from class: X.0iXP
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null) {
                return list;
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("getProperty", new ConstFunc() { // from class: X.0iXT
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null && list.size() == 2 && (list.get(0) instanceof Map)) {
                Object obj = list.get(0);
                if (obj != null) {
                    return ((Map) obj).get(list.get(1));
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("lowcase", new ConstFunc() { // from class: X.0iXO
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null && list.size() == 1 && (list.get(0) instanceof String)) {
                Object obj = list.get(0);
                if (obj != null) {
                    Locale locale = Locale.US;
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
                    String lowerCase = ((String) obj).toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    return lowerCase;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("upcase", new ConstFunc() { // from class: X.0iXN
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null && list.size() == 1 && (list.get(0) instanceof String)) {
                Object obj = list.get(0);
                if (obj != null) {
                    Locale locale = Locale.US;
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
                    String upperCase = ((String) obj).toUpperCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                    return upperCase;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("is_start_with", new AbstractC1250480iXL() { // from class: X.0iXX
        @Override // X.AbstractC1250480iXL
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsJVMKt.startsWith(str, str2, z);
        }
    }), TuplesKt.to("is_end_with", new AbstractC1250480iXL() { // from class: X.0iXY
        @Override // X.AbstractC1250480iXL
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsJVMKt.endsWith(str, str2, z);
        }
    }), TuplesKt.to("is_equal_with", new AbstractC1250480iXL() { // from class: X.0iXW
        @Override // X.AbstractC1250480iXL
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsJVMKt.equals(str, str2, z);
        }
    }), TuplesKt.to("is_contains_with", new AbstractC1250480iXL() { // from class: X.0iXV
        @Override // X.AbstractC1250480iXL
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsKt.contains(str, str2, z);
        }
    }), TuplesKt.to("is_match_with", new AbstractC1250480iXL() { // from class: X.0iXF
        public final LruCache<String, Pattern> LIZJ = new LruCache<>(30);

        @Override // X.AbstractC1250480iXL
        public final boolean LIZ(String str, String str2, boolean z) {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = this.LIZJ.get(str2);
            if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile == null) {
                patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
                this.LIZJ.put(str2, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
            return patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str).find();
        }
    }), TuplesKt.to("is_empty", new ConstFunc() { // from class: X.0iXR
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null) {
                boolean z = true;
                if (list.size() == 1) {
                    Object obj = list.get(0);
                    if (obj != null && !(obj instanceof Collection)) {
                        if (obj != null && !(obj instanceof String)) {
                            return Boolean.FALSE;
                        }
                        CharSequence charSequence = (CharSequence) obj;
                        if (charSequence != null && charSequence.length() != 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    Collection collection = (Collection) obj;
                    if (collection != null && !collection.isEmpty()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("is_sample_rate", new ConstFunc() { // from class: X.0iXQ
        public Random LIZIZ;

        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null) {
                boolean z = true;
                if (list.size() == 1 && (list.get(0) instanceof Double)) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = RandomKt.Random(System.currentTimeMillis());
                    }
                    Random random = this.LIZIZ;
                    if (random != null) {
                        double dNextDouble = random.nextDouble();
                        Object obj = list.get(0);
                        if (obj != null) {
                            if (dNextDouble >= ((Double) obj).doubleValue()) {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
                    }
                    return Boolean.FALSE;
                }
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("indexOf", new ConstFunc() { // from class: X.0iXi
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            int iIntValue;
            if (list != null && list.size() == 2) {
                Object obj = list.get(0);
                if (!(obj instanceof Collection)) {
                    obj = null;
                }
                Collection collection = (Collection) obj;
                int iIntValue2 = -1;
                if (collection != null) {
                    Object obj2 = list.get(1);
                    if (!(obj2 instanceof Number) || (iIntValue = ((Number) obj2).intValue()) < 0 || iIntValue >= collection.size()) {
                        return null;
                    }
                    return CollectionsKt___CollectionsKt.elementAt(collection, iIntValue);
                }
                Object obj3 = list.get(0);
                if (!(obj3 instanceof String)) {
                    obj3 = null;
                }
                String str = (String) obj3;
                if (str == null) {
                    return null;
                }
                Object obj4 = list.get(1);
                if (obj4 instanceof Number) {
                    iIntValue2 = ((Number) obj4).intValue();
                }
                Character orNull = StringsKt___StringsKt.getOrNull(str, iIntValue2);
                if (orNull == null) {
                    return null;
                }
                return String.valueOf(orNull.charValue());
            }
            throw new ExprException(101, "");
        }
    }), TuplesKt.to("dot", new ConstFunc() { // from class: X.0iXS
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
            if (list != null && list.size() == 2) {
                Object obj = list.get(0);
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                Map map = (Map) obj;
                if (map == null) {
                    return null;
                }
                Object obj2 = list.get(1);
                if (obj2 != null) {
                    return map.get(obj2);
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            throw new ExprException(101, "");
        }
    }), TuplesKt.to("isNull", new ConstFunc() { // from class: X.0iXU
        @Override // com.bytedance.ruler.baseecom.interfaces.Func
        public final Object execute(IExprContext iExprContext, List list) throws ExprException {
            if (list != null && list.size() == 1) {
                if (list.get(0) == null) {
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
            throw new ExprException(105, "params error");
        }
    }));

    static {
        new FunctionManager();
    }
}
