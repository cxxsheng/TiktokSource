package com.bytedance.ies.tools.prefetch;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class UriWrapper {
    public static final /* synthetic */ KProperty[] LJFF;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Uri>() { // from class: com.bytedance.ies.tools.prefetch.UriWrapper$uri$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Uri invoke() {
            return Uri.parse(this.this$0.LJ);
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.ies.tools.prefetch.UriWrapper$host$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String host = this.this$0.LIZIZ().getHost();
            if (host == null) {
                return "";
            }
            return host;
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<SortedMap<String, String>>() { // from class: com.bytedance.ies.tools.prefetch.UriWrapper$queryMap$2
        {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SortedMap<String, String> invoke() throws UnsupportedEncodingException {
            int i;
            String query;
            List<String> listSplit$default;
            Uri uriLIZIZ = this.this$0.LIZIZ();
            TreeMap treeMap = new TreeMap();
            String fragment = uriLIZIZ.getFragment();
            if (fragment != null && StringsKt__StringsKt.contains$default((CharSequence) fragment, (CharSequence) "?", false, 2, (Object) null)) {
                i = 0;
                int i2 = 6;
                Object obj = null;
                for (String str : StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.split$default((CharSequence) fragment, new String[]{"?"}, false, 0, 6, (Object) null).get(1), new String[]{"&"}, false, 0, 6, (Object) null)) {
                    i2 = i2;
                    obj = obj;
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "=", 0, false, i2, obj);
                    if (iIndexOf$default >= 0) {
                        if (str != null) {
                            String strSubstring = str.substring(0, iIndexOf$default);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                            Intrinsics.checkExpressionValueIsNotNull(strDecode, "URLDecoder.decode(pair.s…tring(0, index), \"UTF-8\")");
                            String strSubstring2 = str.substring(iIndexOf$default + 1);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                            String strDecode2 = URLDecoder.decode(strSubstring2, "UTF-8");
                            Intrinsics.checkExpressionValueIsNotNull(strDecode2, "URLDecoder.decode(pair.s…ring(index + 1), \"UTF-8\")");
                            treeMap.put(strDecode, strDecode2);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                }
            } else {
                i = 0;
            }
            String query2 = uriLIZIZ.getQuery();
            if (query2 != null && query2.length() != 0 && (query = uriLIZIZ.getQuery()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, (boolean) i, i, 6, (Object) null)) != null) {
                for (String str2 : listSplit$default) {
                    int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", i, (boolean) i, 6, (Object) null);
                    if (iIndexOf$default2 >= 0) {
                        if (str2 != null) {
                            String strSubstring3 = str2.substring(i, iIndexOf$default2);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            String strDecode3 = URLDecoder.decode(strSubstring3, "UTF-8");
                            Intrinsics.checkExpressionValueIsNotNull(strDecode3, "URLDecoder.decode(pair.s…tring(0, index), \"UTF-8\")");
                            String strSubstring4 = str2.substring(iIndexOf$default2 + 1);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring4, "(this as java.lang.String).substring(startIndex)");
                            String strDecode4 = URLDecoder.decode(strSubstring4, "UTF-8");
                            Intrinsics.checkExpressionValueIsNotNull(strDecode4, "URLDecoder.decode(pair.s…ring(index + 1), \"UTF-8\")");
                            treeMap.put(strDecode3, strDecode4);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                }
            }
            return treeMap;
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.ies.tools.prefetch.UriWrapper$hash$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() throws UnsupportedEncodingException {
            String fragment = this.this$0.LIZIZ().getFragment();
            if (fragment == null) {
                fragment = "";
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) fragment, (CharSequence) "?", false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) fragment, new String[]{"?"}, false, 0, 6, (Object) null);
                String str = (String) listSplit$default.get(1);
                if (str.length() > 0) {
                    for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null)) {
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                        if (iIndexOf$default > 0) {
                            SortedMap<String, String> sortedMapLIZ = this.this$0.LIZ();
                            if (str2 != null) {
                                String strSubstring = str2.substring(0, iIndexOf$default);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                                String strSubstring2 = str2.substring(iIndexOf$default + 1);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                                sortedMapLIZ.put(strDecode, URLDecoder.decode(strSubstring2, "UTF-8"));
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append((String) listSplit$default.get(0));
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(fragment);
            return StringBuilderCache.release(sb2);
        }
    });
    public final String LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UriWrapper.class), "uri", "getUri()Landroid/net/Uri;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UriWrapper.class), "host", "getHost()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UriWrapper.class), "queryMap", "getQueryMap()Ljava/util/SortedMap;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(UriWrapper.class), "hash", "getHash()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl4);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final SortedMap<String, String> LIZ() {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LJFF;
        return (SortedMap) lazy.getValue();
    }

    public final Uri LIZIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LJFF;
        return (Uri) lazy.getValue();
    }

    public UriWrapper(String str) {
        this.LJ = str;
    }
}
