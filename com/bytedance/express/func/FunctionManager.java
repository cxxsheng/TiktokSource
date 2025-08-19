package com.bytedance.express.func;

import X.AbstractC1241490iIq;
import X.AbstractC1250780iXp;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.ExprException;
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

/* loaded from: classes21.dex */
public final class FunctionManager {
    public static final FunctionManager LIZIZ = new FunctionManager();
    public final Map<String, Func> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("add", new AbstractC1250780iXp() { // from class: X.0iXe
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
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
    }), TuplesKt.to("array", new AbstractC1250780iXp() { // from class: X.0iXn
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
            if (list != null) {
                return list;
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("getProperty", new AbstractC1250780iXp() { // from class: X.0iXl
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
            if (list != null && list.size() == 2 && (list.get(0) instanceof Map)) {
                Object obj = list.get(0);
                if (obj != null) {
                    return ((Map) obj).get(list.get(1));
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            }
            throw new ExprException(105, "params error");
        }
    }), TuplesKt.to("lowcase", new AbstractC1250780iXp() { // from class: X.0iXf
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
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
    }), TuplesKt.to("upcase", new AbstractC1250780iXp() { // from class: X.0iXg
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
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
    }), TuplesKt.to("is_start_with", new AbstractC1241490iIq() { // from class: X.0iXo
        @Override // X.AbstractC1241490iIq
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsJVMKt.startsWith(str, str2, z);
        }
    }), TuplesKt.to("is_end_with", new AbstractC1241490iIq() { // from class: X.0iXb
        @Override // X.AbstractC1241490iIq
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsJVMKt.endsWith(str, str2, z);
        }
    }), TuplesKt.to("is_equal_with", new AbstractC1241490iIq() { // from class: X.0iXc
        @Override // X.AbstractC1241490iIq
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsJVMKt.equals(str, str2, z);
        }
    }), TuplesKt.to("is_contains_with", new AbstractC1241490iIq() { // from class: X.0iXa
        @Override // X.AbstractC1241490iIq
        public final boolean LIZ(String str, String str2, boolean z) {
            return StringsKt__StringsKt.contains(str, str2, z);
        }
    }), TuplesKt.to("is_match_with", new AbstractC1241490iIq() { // from class: X.0iX4
        public final LruCache<String, Pattern> LIZJ = new LruCache<>(30);

        @Override // X.AbstractC1241490iIq
        public final boolean LIZ(String str, String str2, boolean z) {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = this.LIZJ.get(str2);
            if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile == null) {
                patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
                this.LIZJ.put(str2, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
            return patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str).find();
        }
    }), TuplesKt.to("is_empty", new AbstractC1250780iXp() { // from class: X.0iXj
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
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
    }), TuplesKt.to("is_sample_rate", new AbstractC1250780iXp() { // from class: X.0iXd
        public Random LIZIZ;

        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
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
    }), TuplesKt.to("indexOf", new AbstractC1250780iXp() { // from class: X.0iXh
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
            int iIntValue;
            if (list != null && list.size() == 2 && (list.get(0) instanceof Collection)) {
                Object obj = list.get(0);
                if (!(obj instanceof Collection)) {
                    obj = null;
                }
                Collection collection = (Collection) obj;
                if (collection != null) {
                    Object obj2 = list.get(1);
                    if ((obj2 instanceof Number) && (iIntValue = ((Number) obj2).intValue()) >= 0 && iIntValue < collection.size()) {
                        return CollectionsKt___CollectionsKt.elementAt(collection, iIntValue);
                    }
                }
                return null;
            }
            throw new ExprException(101, "");
        }
    }), TuplesKt.to("dot", new AbstractC1250780iXp() { // from class: X.0iXk
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List<? extends Object> list) throws ExprException {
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
    }), TuplesKt.to("isNull", new AbstractC1250780iXp() { // from class: X.0iXm
        @Override // com.bytedance.ruler.base.interfaces.Func
        public final Object execute(List list) throws ExprException {
            if (list != null && list.size() == 1) {
                if (list.get(0) == null) {
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
            throw new ExprException(105, "params error");
        }
    }));

    public final Func LIZ(String str) {
        return this.LIZ.get(str);
    }
}
