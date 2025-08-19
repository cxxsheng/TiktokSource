package com.bytedance.timon.network.hook.urlconnection;

import X.AbstractC1242970iLE;
import X.C1250010iWa;
import X.C1250020iWb;
import X.C1250290iX2;
import X.InterfaceC1255900ig5;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes21.dex */
public final class URLConnectionRequestHookImpl extends AbstractC1242970iLE {
    public final Lazy LIZ;
    public HashMap<String, ArrayList<String>> LIZIZ;
    public HashMap<String, ArrayList<String>> LIZJ;
    public TMProxyOutputStream LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final InterfaceC1255900ig5 LJIILIIL;
    public final URLConnection LJIILJJIL;
    public final URLConnection LJIILL;

    @Override // X.InterfaceC1243020iLJ
    public final void LIZIZ() {
        this.LJIIJJI = true;
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZLLL() {
        this.LJIIL = true;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "URLConnection";
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        URL url = this.LJIILJJIL.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "request.url");
        return url.getHost();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        URL url = this.LJIILJJIL.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "request.url");
        return url.getPath();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        URL url = this.LJIILJJIL.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "request.url");
        return url.getProtocol();
    }

    @Override // X.InterfaceC1095720eVj
    public final String LIZ() {
        URLConnection uRLConnection = this.LJIILJJIL;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            uRLConnection = null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getRequestMethod();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        try {
            return this.LJIILJJIL.getURL().toURI().toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.hoo.urlconnection.URLConnectionRequestHookImpl", "gur", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        TMProxyOutputStream tMProxyOutputStream;
        String requestProperty = this.LJIILJJIL.getRequestProperty("Content-Type");
        Pattern pattern = C1250020iWb.LIZLLL;
        if (C1250010iWa.LIZ(C1250290iX2.LIZ(requestProperty)) && (tMProxyOutputStream = this.LIZLLL) != null) {
            byte[] byteArray = tMProxyOutputStream.LIZ().toByteArray();
            Intrinsics.checkExpressionValueIsNotNull(byteArray, "cacheOutputStream.toByteArray()");
            return new String(byteArray, Charsets.UTF_8);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        String lowerCase;
        HashMap map = this.LIZJ;
        if (map == null) {
            map = new HashMap();
            this.LIZJ = map;
            if (this.LJIIJ) {
                return map;
            }
            Map<String, List<String>> requestProperties = this.LJIILJJIL.getRequestProperties();
            if (requestProperties != null) {
                for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                        lowerCase = key.toLowerCase(locale);
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    } else {
                        lowerCase = "null";
                    }
                    ArrayList arrayList = (ArrayList) map.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    List<String> value = entry.getValue();
                    if (value != null) {
                        Iterator it = value.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                    map.put(lowerCase, arrayList);
                }
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1095720eVj
    public final Map<String, List<String>> getQueries() {
        HashMap<String, ArrayList<String>> map = this.LIZIZ;
        HashMap<String, ArrayList<String>> map2 = map;
        if (map == null) {
            HashMap<String, ArrayList<String>> map3 = new HashMap<>();
            map2 = map3;
            if (getUrl() != null) {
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
                this.LIZIZ = map3;
                map2 = map3;
            }
        }
        return map2;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        if ((!((HashMap) this.LJ.getValue()).isEmpty()) || (!((HashSet) this.LJI.getValue()).isEmpty()) || (!((HashMap) this.LJFF.getValue()).isEmpty()) || (!((HashMap) this.LJII.getValue()).isEmpty()) || (!((HashSet) this.LJIIIIZZ.getValue()).isEmpty()) || (!((HashMap) this.LJIIIZ.getValue()).isEmpty()) || this.LJIIJJI) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        HashMap map;
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        if (!isModify()) {
            return;
        }
        URLConnection uRLConnection = this.LJIILL;
        Object objCreateFailure = null;
        if (!((HashSet) this.LJIIIIZZ.getValue()).isEmpty() || !((HashMap) this.LJII.getValue()).isEmpty()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, List<String>> entry : getQueries().entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
            if (!((HashMap) this.LJII.getValue()).isEmpty()) {
                for (Map.Entry entry2 : ((HashMap) this.LJII.getValue()).entrySet()) {
                    ArrayList arrayList = (ArrayList) map2.get(entry2.getKey());
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(entry2.getValue());
                    map2.put(entry2.getKey(), arrayList);
                }
            }
            if (!((HashSet) this.LJIIIIZZ.getValue()).isEmpty()) {
                Iterator it = ((HashSet) this.LJIIIIZZ.getValue()).iterator();
                while (it.hasNext()) {
                    map2.remove(it.next());
                }
            }
            if (!((HashMap) this.LJIIIZ.getValue()).isEmpty()) {
                for (Map.Entry entry3 : ((HashMap) this.LJIIIZ.getValue()).entrySet()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(entry3.getValue());
                    map2.put(entry3.getKey(), arrayList2);
                }
            }
            Uri.Builder builderBuildUpon = Uri.parse(getUrl()).buildUpon();
            builderBuildUpon.clearQuery();
            for (Map.Entry entry4 : map2.entrySet()) {
                List list = (List) entry4.getValue();
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        builderBuildUpon.appendQueryParameter((String) entry4.getKey(), (String) it2.next());
                    }
                }
            }
            try {
                ((Field) this.LIZ.getValue()).set(uRLConnection, new URL(builderBuildUpon.build().toString()));
                Field field_delegate = uRLConnection.getClass().getDeclaredField("delegate");
                Intrinsics.checkExpressionValueIsNotNull(field_delegate, "field_delegate");
                field_delegate.setAccessible(true);
                Object obj = field_delegate.get(uRLConnection);
                if (obj != null) {
                    ((Field) this.LIZ.getValue()).set(obj, new URL(builderBuildUpon.build().toString()));
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.urlconnection.URLConnectionRequestHookImpl", "modifiedUrl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                this.LJIILIIL.LIZLLL("URLConnectionRequestHookImpl", thM1869exceptionOrNullimpl);
            }
        }
        if (!((HashMap) this.LJ.getValue()).isEmpty() && (map = (HashMap) this.LJ.getValue()) != null) {
            for (Map.Entry entry5 : map.entrySet()) {
                this.LJIILJJIL.addRequestProperty((String) entry5.getKey(), (String) entry5.getValue());
            }
        }
        Iterator it3 = ((HashSet) this.LJI.getValue()).iterator();
        while (it3.hasNext()) {
            this.LJIILJJIL.setRequestProperty((String) it3.next(), "");
        }
        for (Map.Entry entry6 : ((HashMap) this.LJFF.getValue()).entrySet()) {
            this.LJIILJJIL.setRequestProperty((String) entry6.getKey(), (String) entry6.getValue());
        }
        if (this.LJIIJJI) {
            this.LJIILJJIL.setRequestProperty("cookie", "");
            HashMap<String, ArrayList<String>> map3 = this.LIZJ;
            if (map3 != null) {
                map3.remove("cookie");
            }
        }
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZJ(Map<String, String> map) {
        ((HashMap) this.LJII.getValue()).putAll(map);
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJ(Map<String, String> map) {
        ((HashMap) this.LJ.getValue()).putAll(map);
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJFF(Set<String> set) {
        ((AbstractCollection) this.LJIIIIZZ.getValue()).addAll(set);
    }

    public URLConnectionRequestHookImpl(InterfaceC1255900ig5 interfaceC1255900ig5, URLConnection uRLConnection, URLConnection uRLConnection2, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LJIILIIL = interfaceC1255900ig5;
        this.LJIILJJIL = uRLConnection;
        this.LJIILL = uRLConnection2;
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(140));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(140));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(142));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(48));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(141));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(49));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(143));
    }
}
