package com.ss.android.ugc.aweme.net.monitor;

import X.C01YW;
import X.C1278780jGz;
import X.C1293110je6;
import X.C1293120je7;
import X.InterfaceC1278790jH0;
import X.InterfaceC1278800jH1;
import X.InterfaceC1278810jH2;
import X.InterfaceC1293150jeA;
import X.InterfaceC1293190jeE;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.model.UnexpectedConfig;
import com.ss.android.ugc.aweme.net.model.UnexpectedNetworkMonitorConfig;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Response;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes21.dex */
public final class NetWorkMonitorManager implements InterfaceC1278790jH0, InterfaceC1278810jH2, InterfaceC1293190jeE, InterfaceC1293150jeA, InterfaceC1278800jH1 {
    public static final CopyOnWriteArrayList<Object> LIZIZ;
    public static final boolean LIZJ;
    public static final Object LIZ = new Object();
    public static final NetWorkMonitorManager instance = new NetWorkMonitorManager();

    @Override // X.InterfaceC1293150jeA
    public final boolean LIZLLL() {
        return false;
    }

    static {
        CopyOnWriteArrayList<Object> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LIZIZ = copyOnWriteArrayList;
        LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_repo_native_network_monitor", 1).getBoolean("keva_key_native_network_monitor", true);
        copyOnWriteArrayList.add(new C1293110je6());
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0jeB
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
                defaultExecutor.execute(new Runnable() { // from class: X.0je8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UnexpectedConfig[] urls;
                        UnexpectedConfig[] responses;
                        System.currentTimeMillis();
                        try {
                            String stringValue = SettingsManager.getInstance().getStringValue("unexpected_network_monitor_config", "");
                            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                            if (!StringsKt__StringsKt.isBlank(stringValue)) {
                                UnexpectedNetworkMonitorConfig unexpectedNetworkMonitorConfig = (UnexpectedNetworkMonitorConfig) GsonUtil.fromJson(stringValue, UnexpectedNetworkMonitorConfig.class);
                                Object obj = NetWorkMonitorManager.LIZ;
                                if (unexpectedNetworkMonitorConfig != null) {
                                    urls = unexpectedNetworkMonitorConfig.getUrls();
                                } else {
                                    urls = null;
                                }
                                List listLIZ = C1293120je7.LIZ(urls);
                                if (unexpectedNetworkMonitorConfig != null) {
                                    responses = unexpectedNetworkMonitorConfig.getResponses();
                                } else {
                                    responses = null;
                                }
                                List listLIZ2 = C1293120je7.LIZ(responses);
                                synchronized (NetWorkMonitorManager.LIZ) {
                                    CopyOnWriteArrayList<Object> copyOnWriteArrayList2 = NetWorkMonitorManager.LIZIZ;
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<Object> it = copyOnWriteArrayList2.iterator();
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        if (next instanceof C1293100je5) {
                                            arrayList.add(next);
                                        }
                                    }
                                    CopyOnWriteArrayList<Object> copyOnWriteArrayList3 = NetWorkMonitorManager.LIZIZ;
                                    copyOnWriteArrayList3.removeAll(arrayList);
                                    if ((!listLIZ.isEmpty()) || (!listLIZ2.isEmpty())) {
                                        copyOnWriteArrayList3.add(new C1293100je5(listLIZ, listLIZ2));
                                    }
                                }
                            }
                            Object obj2 = NetWorkMonitorManager.LIZ;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.NetWorkMonitorManager$Companion$addUnexpectedNetworkMonitor$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            Object obj3 = NetWorkMonitorManager.LIZ;
                            C1293120je7.LIZJ(null, "addUnexpectedNetworkMonitor", e);
                        }
                        System.currentTimeMillis();
                    }
                });
            }
        });
        copyOnWriteArrayList.add(new C1278780jGz());
    }

    @Override // X.InterfaceC1278790jH0
    public final InterceptContext<Request, SsResponse<?>> LJIIJ(InterceptContext<Request, SsResponse<?>> interceptContext) {
        String url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oafttnet1", "java/lang/Exception", ProfileManager.VERSION);
            Request request = interceptContext.getRequest();
            if (request != null) {
                url = request.getUrl();
            } else {
                url = null;
            }
            C1293120je7.LIZJ(url, "onAfterTTNet", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LIZLLL()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1278790jH0) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1278790jH0) it2.next()).LJIIJ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278790jH0
    public final InterceptContext<Request, SsResponse<?>> LJIILJJIL(InterceptContext<Request, SsResponse<?>> interceptContext) {
        String url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "obettnet1", "java/lang/Exception", ProfileManager.VERSION);
            Request request = interceptContext.getRequest();
            if (request != null) {
                url = request.getUrl();
            } else {
                url = null;
            }
            C1293120je7.LIZJ(url, "onBeforeTTNet", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LIZLLL()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1278790jH0) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1278790jH0) it2.next()).LJIILJJIL(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278800jH1
    public InterceptContext<String, WebResourceResponse> onShouldInterceptRequestUrl(InterceptContext<String, WebResourceResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oshointreur", "java/lang/Exception", ProfileManager.VERSION);
            C1293120je7.LIZJ(interceptContext.getRequest(), "onShouldInterceptRequestUrl", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJFF()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1278800jH1) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1278800jH1) it2.next()).onShouldInterceptRequestUrl(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LIZ(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oarepro1", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onAddRequestProperty", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LIZ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.DROP || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LIZIZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oberes1cod", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onBeforeResponseCode", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LIZIZ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293190jeE
    public final InterceptContext<HttpRequest, HttpResponse> LIZJ(InterceptContext<HttpRequest, HttpResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oafhtcli", "java/lang/Exception", ProfileManager.VERSION);
            HttpRequest request = interceptContext.getRequest();
            Intrinsics.checkNotNull(request, "null cannot be cast to non-null type org.apache.http.client.methods.HttpUriRequest");
            C1293120je7.LIZJ(((HttpUriRequest) request).getURI().toString(), "onAfterHttpClient", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LIZ()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293190jeE) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1293190jeE) it2.next()).LIZJ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293190jeE
    public final InterceptContext<HttpRequest, HttpResponse> LJ(InterceptContext<HttpRequest, HttpResponse> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "obehtcli", "java/lang/Exception", ProfileManager.VERSION);
            HttpRequest request = interceptContext.getRequest();
            Intrinsics.checkNotNull(request, "null cannot be cast to non-null type org.apache.http.client.methods.HttpUriRequest");
            C1293120je7.LIZJ(((HttpUriRequest) request).getURI().toString(), "onBeforeHttpClient", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LIZ()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293190jeE) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1293190jeE) it2.next()).LJ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJFF(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "obeinpstr1", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onBeforeInputStream", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJFF(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJI(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oserepro1", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onSetRequestProperty", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJI(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.DROP || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJII(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oafinpstr1", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onAfterInputStream", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJII(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, Integer> LJIIIIZZ(InterceptContext<HttpURLConnection, Integer> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oafres1cod", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onAfterResponseCode", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJIIIIZZ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<URL, URLConnection> LJIIIZ(InterceptContext<URL, URLConnection> interceptContext) {
        String string;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oopcon12", "java/lang/Exception", ProfileManager.VERSION);
            URL request = interceptContext.getRequest();
            if (request != null) {
                string = request.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onOpenConnection", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    URL request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJIIIZ(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<okhttp3.Request, Response> LJIIJJI(InterceptContext<okhttp3.Request, Response> interceptContext) {
        String string;
        HttpUrl httpUrlUrl;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "obeokht", "java/lang/Exception", ProfileManager.VERSION);
            okhttp3.Request request = interceptContext.getRequest();
            if (request != null && (httpUrlUrl = request.url()) != null) {
                string = httpUrlUrl.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onBeforeOkHttp", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LIZJ()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1278810jH2) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1278810jH2) it2.next()).LJIIJJI(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278810jH2
    public final InterceptContext<okhttp3.Request, Response> LJIIL(InterceptContext<okhttp3.Request, Response> interceptContext) {
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oafokht", "java/lang/Exception", ProfileManager.VERSION);
            Response response = interceptContext.getResponse();
            Intrinsics.checkNotNull(response);
            C1293120je7.LIZJ(response.request().url().toString(), "onAfterOkHttp", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LIZJ()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1278810jH2) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1278810jH2) it2.next()).LJIIL(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILIIL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "obeerstr1", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onBeforeErrorStream", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJIILIIL(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1293150jeA
    public final InterceptContext<HttpURLConnection, InputStream> LJIILL(InterceptContext<HttpURLConnection, InputStream> interceptContext) {
        String string;
        URL url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oaferstr1", "java/lang/Exception", ProfileManager.VERSION);
            HttpURLConnection request = interceptContext.getRequest();
            if (request != null && (url = request.getURL()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onAfterErrorStream", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJ() && interceptContext.getRequest() != null) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1293150jeA) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((InterfaceC1293150jeA) next2).LIZLLL()) {
                    HttpURLConnection request2 = interceptContext.getRequest();
                    Intrinsics.checkNotNull(request2);
                    String simpleName = request2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!C1293120je7.LIZIZ(simpleName)) {
                    }
                }
                arrayList2.add(next2);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                interceptContext = ((InterfaceC1293150jeA) it3.next()).LJIILL(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }

    @Override // X.InterfaceC1278800jH1
    public InterceptContext<WebResourceRequest, WebResourceResponse> onShouldInterceptRequest(InterceptContext<WebResourceRequest, WebResourceResponse> interceptContext) {
        String string;
        Uri url;
        Intrinsics.checkNotNullParameter(interceptContext, "interceptContext");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.net3", "oshointre", "java/lang/Exception", ProfileManager.VERSION);
            WebResourceRequest request = interceptContext.getRequest();
            if (request != null && (url = request.getUrl()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            C1293120je7.LIZJ(string, "onShouldInterceptRequest", e);
        }
        if (LIZJ && C01YW.LIZ().LIZIZ() && C01YW.LIZ().LJFF()) {
            CopyOnWriteArrayList<Object> copyOnWriteArrayList = LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof InterfaceC1278800jH1) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interceptContext = ((InterfaceC1278800jH1) it2.next()).onShouldInterceptRequest(interceptContext);
                if (interceptContext.getAction() == InterceptActionEnum.INTERCEPT || interceptContext.getAction() == InterceptActionEnum.EXCEPTION) {
                }
            }
            return interceptContext;
        }
        return interceptContext;
    }
}
