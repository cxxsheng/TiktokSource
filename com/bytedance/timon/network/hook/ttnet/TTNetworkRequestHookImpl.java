package com.bytedance.timon.network.hook.ttnet;

import X.AbstractC1242970iLE;
import X.C461670Hwo;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.TimonNetworkDropException;
import java.io.ByteArrayOutputStream;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class TTNetworkRequestHookImpl extends AbstractC1242970iLE {
    public HashMap<String, ArrayList<String>> LIZ;
    public HashMap<String, ArrayList<String>> LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public final Request LJII;

    @Override // X.InterfaceC1243020iLJ
    public final void LIZIZ() {
        this.LJI = true;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "TTNet";
    }

    @Override // X.InterfaceC1095720eVj
    public final String LIZ() {
        return this.LJII.getMethod();
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZLLL() throws TimonNetworkDropException {
        throw new TimonNetworkDropException();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        return this.LJII.getHost();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        return this.LJII.getPath();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        return this.LJII.getUrl();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        String str = this.LIZJ;
        if (str == null) {
            Uri uri = Uri.parse(this.LJII.getUrl());
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            String scheme = uri.getScheme();
            this.LIZJ = scheme;
            return scheme;
        }
        return str;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        if ((!((HashMap) this.LIZLLL.getValue()).isEmpty()) || (!((HashMap) this.LJ.getValue()).isEmpty()) || (!((HashSet) this.LJFF.getValue()).isEmpty()) || this.LJI) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        HashMap<String, ArrayList<String>> map = this.LIZIZ;
        if (map == null) {
            map = new HashMap<>();
            List<Header> headers = this.LJII.getHeaders();
            if (headers != null) {
                for (Header header : headers) {
                    Intrinsics.checkExpressionValueIsNotNull(header, "header");
                    String name = header.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "header.name");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    String lowerCase = name.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    ArrayList<String> arrayList = map.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(header.getValue());
                    map.put(lowerCase, arrayList);
                }
            }
            this.LIZIZ = map;
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1095720eVj
    public final Map<String, List<String>> getQueries() {
        HashMap<String, ArrayList<String>> map = this.LIZ;
        HashMap<String, ArrayList<String>> map2 = map;
        if (map == null) {
            HashMap<String, ArrayList<String>> map3 = new HashMap<>();
            Uri uri = Uri.parse(getUrl());
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkExpressionValueIsNotNull(queryParameterNames, "uri.queryParameterNames");
            for (String name : queryParameterNames) {
                ArrayList arrayList = (ArrayList) map3.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<String> queryParameters = uri.getQueryParameters(name);
                Intrinsics.checkExpressionValueIsNotNull(queryParameters, "uri.getQueryParameters(name)");
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                map3.put(name, arrayList);
            }
            this.LIZ = map3;
            map2 = map3;
        }
        return map2;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        String strMimeType;
        if (this.LJII.getBody() != null) {
            TypedOutput body = this.LJII.getBody();
            if (body != null) {
                strMimeType = body.mimeType();
            } else {
                strMimeType = null;
            }
            if (C461670Hwo.LIZ(strMimeType)) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                this.LJII.getBody().writeTo(byteArrayOutputStream);
                return byteArrayOutputStream.toString();
            }
            if (C461670Hwo.LIZIZ(strMimeType)) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                this.LJII.getBody().writeTo(byteArrayOutputStream2);
                String string = byteArrayOutputStream2.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "bytes.toString()");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new char[]{'&'}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new char[]{'='}, false, 0, 6, (Object) null);
                    if (listSplit$default2.size() == 2) {
                        String str = (String) listSplit$default2.get(0);
                        String lowerCase = (String) listSplit$default2.get(1);
                        if (!new Regex("-?\\d+(\\.\\d+)?").matches(lowerCase)) {
                            if (!StringsKt__StringsJVMKt.equals("true", lowerCase, true) && !StringsKt__StringsJVMKt.equals("false", lowerCase, true)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('\"');
                                sb.append(lowerCase);
                                sb.append('\"');
                                lowerCase = StringBuilderCache.release(sb);
                            } else if (lowerCase != null) {
                                lowerCase = lowerCase.toLowerCase();
                                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                        String str2 = "\"" + str + "\": " + lowerCase;
                        if (str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('{');
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
                sb2.append('}');
                return StringBuilderCache.release(sb2);
            }
        }
        return null;
    }

    public final Request LJI() {
        if (!isModify()) {
            return this.LJII;
        }
        Request.Builder builderNewBuilder = this.LJII.newBuilder();
        if (!((HashSet) this.LJFF.getValue()).isEmpty() || !((HashMap) this.LIZLLL.getValue()).isEmpty()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, List<String>> entry : getQueries().entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            if (!((HashMap) this.LIZLLL.getValue()).isEmpty()) {
                for (Map.Entry entry2 : ((HashMap) this.LIZLLL.getValue()).entrySet()) {
                    ArrayList arrayList = (ArrayList) map.get(entry2.getKey());
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(entry2.getValue());
                    map.put(entry2.getKey(), arrayList);
                }
            }
            if (!((HashSet) this.LJFF.getValue()).isEmpty()) {
                Iterator it = ((HashSet) this.LJFF.getValue()).iterator();
                while (it.hasNext()) {
                    map.remove(it.next());
                }
            }
            Uri.Builder builderBuildUpon = Uri.parse(getUrl()).buildUpon();
            builderBuildUpon.clearQuery();
            for (Map.Entry entry3 : map.entrySet()) {
                List list = (List) entry3.getValue();
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        builderBuildUpon.appendQueryParameter((String) entry3.getKey(), (String) it2.next());
                    }
                }
            }
            if (builderNewBuilder != null) {
                builderNewBuilder.url(builderBuildUpon.build().toString());
            }
        }
        if (((HashMap) this.LJ.getValue()).isEmpty() && !this.LJI) {
            if (builderNewBuilder == null) {
                return null;
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            if (this.LJI) {
                for (Map.Entry<String, List<String>> entry4 : getHeaders().entrySet()) {
                    List<String> value = entry4.getValue();
                    if (value != null) {
                        for (String str : value) {
                            String key = entry4.getKey();
                            Locale locale = Locale.ROOT;
                            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                            if (key != null) {
                                Intrinsics.checkExpressionValueIsNotNull(key.toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
                                if (!Intrinsics.areEqual(r1, "cookie")) {
                                    arrayList2.add(new Header(entry4.getKey(), str));
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                    }
                }
            } else {
                for (Map.Entry<String, List<String>> entry5 : getHeaders().entrySet()) {
                    List<String> value2 = entry5.getValue();
                    if (value2 != null) {
                        Iterator<T> it3 = value2.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new Header(entry5.getKey(), (String) it3.next()));
                        }
                    }
                }
            }
            for (Map.Entry entry6 : ((HashMap) this.LJ.getValue()).entrySet()) {
                arrayList2.add(new Header((String) entry6.getKey(), (String) entry6.getValue()));
            }
            if (builderNewBuilder == null) {
                return null;
            }
            builderNewBuilder.headers(arrayList2);
        }
        return builderNewBuilder.build();
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZJ(Map<String, String> map) {
        ((HashMap) this.LIZLLL.getValue()).putAll(map);
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJ(Map<String, String> map) {
        ((HashMap) this.LJ.getValue()).putAll(map);
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJFF(Set<String> set) {
        ((AbstractCollection) this.LJFF.getValue()).addAll(set);
    }

    public TTNetworkRequestHookImpl(Request request, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LJII = request;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(139));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(138));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(47));
    }
}
