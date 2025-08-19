package com.ss.android.ugc.aweme.account.network;

import X.C0VRU;
import X.C0VTE;
import X.C1440650nU4;
import X.C400101aG;
import Y.AFunctionS452S0100000_19;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.experiment.AccountRegCookieOpt;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.reactivestreams.Publisher;

/* loaded from: classes13.dex */
public final class NetworkProxyAccount {
    public static final NetworkProxyAccount LIZ = new NetworkProxyAccount();
    public static final String LIZIZ;
    public static final Lazy LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        LIZIZ = StringBuilderCache.release(sb);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(313));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJIIJ(String str) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = str;
        }
        return (String) callScope.getCallResult().value;
    }

    public final String LJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = LIZJ(0, url, new ArrayList()).LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "getBody(...)");
        return str;
    }

    public static List LIZIZ(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0VTE c0vte = (C0VTE) it.next();
            arrayList.add(new Header(c0vte.LIZ, c0vte.LIZIZ));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static Map LJIIIIZZ(String str) {
        String str2;
        Pair[] pairArr = new Pair[1];
        if (C400101aG.LIZIZ()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[0] = new Pair("is_vcd", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "passport", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "login", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "device/one_login", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "mobile/chain_login", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "auth/share_login", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "auth/login", false, 2, (Object) null)) {
            mapMutableMapOf.put("safe_mobile_register_to_login", "true");
        }
        if (((Number) AccountRegCookieOpt.LIZ.getValue()).intValue() > 0) {
            mapMutableMapOf.put("reg_cookie_opt", "true");
        }
        return mapMutableMapOf;
    }

    public final void LJFF(String url, List headerList) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        try {
            Intrinsics.checkNotNull(sendGetRequest(url, UserPublishActiveness.INVALID_VALUE, headerList, 0).LIZJ);
        } catch (ApiServerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.net11", "exegwitint5", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            Intrinsics.checkNotNull(e.getResponse());
        }
    }

    public static Flowable LIZLLL(String path, Map map) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        sb.append(path);
        C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c1440650nU4.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        Flowable flowableSubscribeOn = Flowable.LJIL(strLJ).LJIILL(new Function() { // from class: X.0VOH
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final String url = (String) obj;
                Intrinsics.checkNotNullParameter(url, "url");
                return new Publisher() { // from class: X.0VOI
                    @Override // org.reactivestreams.Publisher
                    public final void subscribe(InterfaceC1631510sRu<? super String> interfaceC1631510sRu) {
                        try {
                            NetworkProxyAccount networkProxyAccount = NetworkProxyAccount.LIZ;
                            String str = url;
                            Intrinsics.checkNotNull(str);
                            interfaceC1631510sRu.onNext(networkProxyAccount.LJ(str));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.n.NetworkProxyAccount$executeGet$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
                            interfaceC1631510sRu.onError(th);
                        }
                    }
                };
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(flowableSubscribeOn, "subscribeOn(...)");
        return flowableSubscribeOn;
    }

    public static Flowable LJII(String path, Map params) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        sb.append(path);
        Flowable flowableSubscribeOn = Flowable.LJIL(new C1440650nU4(StringBuilderCache.release(sb)).LJ()).LJIILL(new AFunctionS452S0100000_19(params, 9)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(flowableSubscribeOn, "subscribeOn(...)");
        return flowableSubscribeOn;
    }

    public static String LIZ(String str, Map map) {
        if (map != null && !map.isEmpty()) {
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
            for (Map.Entry entry : map.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
            Uri uriBuild = builderClearQuery.build();
            for (String str2 : uri.getQueryParameterNames()) {
                if (TextUtils.isEmpty(uriBuild.getQueryParameter(str2))) {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            String string = builderClearQuery.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    public final C0VRU LIZJ(int i, String url, List list) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            C0VRU c0vruSendGetRequest = sendGetRequest(url, UserPublishActiveness.INVALID_VALUE, list, i);
            String str = c0vruSendGetRequest.LIZJ;
            Intrinsics.checkNotNullExpressionValue(str, "getBody(...)");
            RenamedArrayMap renamedArrayMapLJIIIZ = LJIIIZ(url, str, null);
            if (!renamedArrayMapLJIIIZ.isEmpty()) {
                return LIZJ(i, LIZ(url, renamedArrayMapLJIIIZ), list);
            }
            return c0vruSendGetRequest;
        } catch (ApiServerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.net11", "exeg", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return new C0VRU(-1, url, e.getResponse(), list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.collection.RenamedArrayMap LJIIIZ(java.lang.String r10, final java.lang.String r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.network.NetworkProxyAccount.LJIIIZ(java.lang.String, java.lang.String, java.util.Map):androidx.collection.RenamedArrayMap");
    }

    public final C0VRU LJI(String url, int i, List headerList, Map postParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(postParams, "postParams");
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        try {
            C0VRU c0vruSendPostRequest = sendPostRequest(url, postParams, UserPublishActiveness.INVALID_VALUE, headerList, i);
            String str = c0vruSendPostRequest.LIZJ;
            Intrinsics.checkNotNullExpressionValue(str, "getBody(...)");
            RenamedArrayMap renamedArrayMapLJIIIZ = LJIIIZ(url, str, postParams);
            if (!renamedArrayMapLJIIIZ.isEmpty()) {
                HashMap map = new HashMap(postParams);
                map.putAll(renamedArrayMapLJIIIZ);
                return LJI(url, i, headerList, map);
            }
            return c0vruSendPostRequest;
        } catch (ApiServerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.net11", "exepo", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return new C0VRU(-1, url, e.getResponse(), headerList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C0VRU sendGetRequest(@com.bytedance.retrofit2.http.Url java.lang.String r7, @com.bytedance.retrofit2.http.MaxLength int r8, @com.bytedance.retrofit2.http.HeaderList java.util.List<X.C0VTE> r9, int r10) {
        /*
            r6 = this;
            java.lang.String r3 = LJIIJ(r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendGetRequest, url: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", maxLength: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", header size: "
            r1.append(r0)
            r2 = 0
            if (r9 == 0) goto Lad
            int r0 = r9.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L28:
            r1.append(r0)
            java.lang.String r0 = ", requestFlag: "
            r1.append(r0)
            r1.append(r10)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.Map r0 = LJIIIIZZ(r7)
            LIZ(r3, r0)
            if (r9 == 0) goto La7
            boolean r0 = r9.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto La7
            java.util.List r1 = LIZIZ(r9)
        L4b:
            if (r10 == 0) goto L57
            com.bytedance.ttnet.http.RequestContext r2 = new com.bytedance.ttnet.http.RequestContext
            r2.<init>()
            int r0 = r2.request_flag
            r10 = r10 | r0
            r2.request_flag = r10
        L57:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.network.NetworkProxyAccount.LIZJ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.account.network.api.IAccountNetworkApi r0 = (com.ss.android.ugc.aweme.account.network.api.IAccountNetworkApi) r0
            com.bytedance.retrofit2.Call r0 = r0.getResponse(r3, r8, r1, r2)
            com.bytedance.retrofit2.SsResponse r5 = r0.execute()
            java.util.List r1 = r5.headers()
            if (r1 == 0) goto Lb7
            int r0 = r1.size()
            if (r0 <= 0) goto Lb7
            if (r1 == 0) goto Lb7
            java.util.List r1 = kotlin.collections.CollectionsKt.filterNotNull(r1)
            if (r1 == 0) goto Lb7
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L8a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.next()
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0
            X.0VTE r2 = new X.0VTE
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = r0.getValue()
            r2.<init>(r1, r0)
            r4.add(r2)
            goto L8a
        La7:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            goto L4b
        Lad:
            r0 = r2
            goto L28
        Lb0:
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r4 == 0) goto Lb7
            goto Lbb
        Lb7:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        Lbb:
            X.0VRU r3 = new X.0VRU
            com.bytedance.retrofit2.client.Response r0 = r5.raw()
            java.lang.String r2 = r0.getUrl()
            com.bytedance.retrofit2.client.Response r0 = r5.raw()
            int r1 = r0.getStatus()
            java.lang.Object r0 = r5.body()
            java.lang.String r0 = (java.lang.String) r0
            r3.<init>(r1, r2, r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.network.NetworkProxyAccount.sendGetRequest(java.lang.String, int, java.util.List, int):X.0VRU");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C0VRU sendPostRequest(@com.bytedance.retrofit2.http.Url java.lang.String r8, @com.bytedance.retrofit2.http.FieldMap java.util.Map<java.lang.String, java.lang.String> r9, @com.bytedance.retrofit2.http.MaxLength int r10, @com.bytedance.retrofit2.http.HeaderList java.util.List<X.C0VTE> r11, int r12) {
        /*
            r7 = this;
            java.lang.String r2 = LJIIJ(r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendPostRequest, url: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", map size: "
            r1.append(r0)
            int r0 = r9.size()
            r1.append(r0)
            java.lang.String r0 = " maxLength: "
            r1.append(r0)
            r4 = r10
            r1.append(r4)
            java.lang.String r0 = ", header: "
            r1.append(r0)
            r6 = 0
            if (r11 == 0) goto Lba
            int r0 = r11.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L35:
            r1.append(r0)
            java.lang.String r0 = ", requestFlag: "
            r1.append(r0)
            r1.append(r12)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.Map r3 = LJIIIIZZ(r8)
            r3.putAll(r9)
            if (r11 == 0) goto Lb4
            boolean r0 = r11.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb4
            java.util.List r5 = LIZIZ(r11)
        L58:
            if (r12 == 0) goto L64
            com.bytedance.ttnet.http.RequestContext r6 = new com.bytedance.ttnet.http.RequestContext
            r6.<init>()
            int r0 = r6.request_flag
            r0 = r0 | r12
            r6.request_flag = r0
        L64:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.network.NetworkProxyAccount.LIZJ
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.account.network.api.IAccountNetworkApi r1 = (com.ss.android.ugc.aweme.account.network.api.IAccountNetworkApi) r1
            com.bytedance.retrofit2.Call r0 = r1.getResponse(r2, r3, r4, r5, r6)
            com.bytedance.retrofit2.SsResponse r5 = r0.execute()
            java.util.List r1 = r5.headers()
            if (r1 == 0) goto Lc4
            int r0 = r1.size()
            if (r0 <= 0) goto Lc4
            if (r1 == 0) goto Lc4
            java.util.List r1 = kotlin.collections.CollectionsKt.filterNotNull(r1)
            if (r1 == 0) goto Lc4
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L97:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r0 = r3.next()
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0
            X.0VTE r2 = new X.0VTE
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = r0.getValue()
            r2.<init>(r1, r0)
            r4.add(r2)
            goto L97
        Lb4:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            goto L58
        Lba:
            r0 = r6
            goto L35
        Lbd:
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r4 == 0) goto Lc4
            goto Lc8
        Lc4:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        Lc8:
            X.0VRU r3 = new X.0VRU
            com.bytedance.retrofit2.client.Response r0 = r5.raw()
            java.lang.String r2 = r0.getUrl()
            com.bytedance.retrofit2.client.Response r0 = r5.raw()
            int r1 = r0.getStatus()
            java.lang.Object r0 = r5.body()
            java.lang.String r0 = (java.lang.String) r0
            r3.<init>(r1, r2, r0, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.network.NetworkProxyAccount.sendPostRequest(java.lang.String, java.util.Map, int, java.util.List, int):X.0VRU");
    }
}
