package com.bytedance.ies.tools.prefetch;

import X.C617602Mh;
import X.C619002Mv;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Rule {
    public static final /* synthetic */ KProperty[] LJII;
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;
    public final List<String> LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Rule.class), "hostRegMatcher", "getHostRegMatcher()Lkotlin/text/Regex;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Rule.class), "hashRegMatcher", "getHashRegMatcher()Lkotlin/text/Regex;");
        Reflection.property1(propertyReference1Impl2);
        LJII = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public Rule(String str, JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = null;
        String strOptString = jSONObject.optString("host", null);
        String strOptString2 = jSONObject.optString("hash", null);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("query");
        if (jSONArrayOptJSONArray != null) {
            linkedHashMap = new LinkedHashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                String strOptString3 = jSONObject2.optString("key");
                Intrinsics.checkExpressionValueIsNotNull(strOptString3, "obj.optString(\"key\")");
                String strOptString4 = jSONObject2.optString("value");
                Intrinsics.checkExpressionValueIsNotNull(strOptString4, "obj.optString(\"value\")");
                linkedHashMap.put(strOptString3, strOptString4);
            }
        }
        List<String> listLJ = C619002Mv.LJ(JSONObjectProtectorUtils.getJSONArray(jSONObject, "prefetch_apis"));
        this.LIZJ = str;
        this.LIZLLL = strOptString;
        this.LJ = strOptString2;
        this.LJFF = linkedHashMap;
        this.LJI = listLJ;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Regex>() { // from class: com.bytedance.ies.tools.prefetch.Rule$hostRegMatcher$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Regex invoke() {
                String str2 = this.this$0.LIZLLL;
                if (str2 == null) {
                    str2 = ".*?";
                }
                return new Regex(str2);
            }
        });
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<Regex>() { // from class: com.bytedance.ies.tools.prefetch.Rule$hashRegMatcher$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Regex invoke() {
                String str2 = this.this$0.LJ;
                if (str2 == null) {
                    str2 = ".*?";
                }
                return new Regex(str2);
            }
        });
    }

    public final void LIZIZ(String str, UriWrapper uriWrapper) {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.LJI, null, null, null, 0, null, (Rule$printLog$apis$1) new Function1<String, String>() { // from class: com.bytedance.ies.tools.prefetch.Rule$printLog$apis$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(String str2) {
                Locale locale = Locale.ROOT;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                String lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                return lowerCase;
            }
        }, 31, null);
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[occasion:");
            sb.append(str);
            sb.append("] matchRule:");
            sb.append(this.LIZJ);
            sb.append(" matchApis:");
            sb.append(strJoinToString$default);
            C617602Mh.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[scheme:");
        sb2.append(uriWrapper.LJ);
        sb2.append("] matchRule:");
        sb2.append(this.LIZJ);
        sb2.append(" matchApis:");
        sb2.append(strJoinToString$default);
        C617602Mh.LIZ(StringBuilderCache.release(sb2));
    }

    public final List<String> LIZ(String str, UriWrapper uriWrapper) {
        if (TextUtils.isEmpty(this.LIZLLL) && TextUtils.isEmpty(this.LJ) && this.LJFF == null) {
            LIZIZ(str, uriWrapper);
            return this.LJI;
        }
        Lazy lazy = uriWrapper.LIZIZ;
        KProperty[] kPropertyArr = UriWrapper.LJFF;
        String str2 = (String) lazy.getValue();
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            Lazy lazy2 = this.LIZ;
            KProperty[] kPropertyArr2 = LJII;
            if (!((Regex) lazy2.getValue()).matches(str2)) {
                return null;
            }
        }
        String str3 = (String) uriWrapper.LIZLLL.getValue();
        if (!TextUtils.isEmpty(this.LJ)) {
            Lazy lazy3 = this.LIZIZ;
            KProperty[] kPropertyArr3 = LJII;
            if (!((Regex) lazy3.getValue()).matches(str3)) {
                return null;
            }
        }
        SortedMap<String, String> sortedMapLIZ = uriWrapper.LIZ();
        if (this.LJFF != null) {
            if (sortedMapLIZ.size() >= this.LJFF.size()) {
                for (Map.Entry<String, String> entry : this.LJFF.entrySet()) {
                    if (sortedMapLIZ.containsKey(entry.getKey())) {
                        String value = entry.getValue();
                        if (value.length() != 0) {
                            Regex regex = new Regex(value);
                            String str4 = sortedMapLIZ.get(entry.getKey());
                            if (str4 == null) {
                                str4 = "";
                            }
                            if (!regex.matches(str4)) {
                                return null;
                            }
                        }
                    } else {
                        return null;
                    }
                }
            } else {
                return null;
            }
        }
        LIZIZ(str, uriWrapper);
        return this.LJI;
    }
}
