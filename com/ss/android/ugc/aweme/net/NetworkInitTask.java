package com.ss.android.ugc.aweme.net;

import X.AbstractC1280880jKN;
import X.C01EQ;
import X.C01ER;
import X.C01HS;
import X.C01HT;
import X.C0HAL;
import X.C1257050ihw;
import X.C1275420jBZ;
import X.C1281050jKe;
import X.C1281060jKf;
import X.C1281090jKi;
import X.C1281100jKj;
import X.C1281140jKn;
import X.C1A6R;
import X.C818230VwY;
import X.InterfaceC1257060ihx;
import X.InterfaceC1279020jHN;
import X.InterfaceC1281080jKh;
import Y.ACallableS122S0200000_27;
import Y.AConsumerS114S0100000_27;
import Y.AObjectS311S0100000_20;
import Y.ARunnableS152S0000000_20;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.CookieManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.aweme.feedback.FeedbackEnvStore;
import com.bytedance.aweme.feedback.NetWorkProtocolFeedbackBystander;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkInject;
import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.partner.DevicesNonNullHandler;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.OptConfig;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.http.RequestContext;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.NetworkInitOpt;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.experiment.NetCookieBatchNotifyOptExp;
import com.ss.android.ugc.aweme.feed.experiment.NetCookieSetSyncOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.SingleFeatureUploadHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.network.CookieMonitor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.CookieWatchTask;
import com.ss.android.ugc.aweme.net.IIESNetworkApi;
import com.ss.android.ugc.aweme.net.experiment.DynamicPriorityThreadPoolExp;
import com.ss.android.ugc.aweme.net.interceptor.ApiCheckInterceptorTTNet;
import com.ss.android.ugc.aweme.net.legacy.IESCronetClient;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.net.partner.UrlTransformHandler;
import com.ss.android.ugc.aweme.network.INetwork;
import com.ss.android.ugc.aweme.network.NetworkConfigBuilder;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.SecUidHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.plugins.RxJavaPlugins;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.ByteString;
import org.apache.http.client.RedirectHandler;

/* loaded from: classes21.dex */
public final class NetworkInitTask implements Runnable {
    public CallbackRunnable _d_p;

    public static String LIZ() {
        String language = Locale.getDefault().getLanguage();
        if (language != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = language.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return "";
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        AppContextManager.INSTANCE.getApplicationContext();
        C1281090jKi.LIZ = new C1A6R() { // from class: X.0jc8
            /* JADX WARN: Type inference failed for: r3v0, types: [X.0jcA, X.1A6Q, com.ss.android.ugc.aweme.net.legacy.IESCronetClient] */
            @Override // X.C1A6R
            public final synchronized C1A6Q LJIIL() {
                C818230VwY.LIZ().LIZLLL();
                final ?? r3 = new IESCronetClient() { // from class: X.0jcA
                    static {
                        new HashMap();
                        new HashMap();
                    }
                };
                if (r3.LIZIZ == null) {
                    r3.LIZIZ = new RequestContext();
                }
                RequestContext requestContext = r3.LIZIZ;
                requestContext.timeout_connect = 60000L;
                requestContext.timeout_read = 60000L;
                requestContext.timeout_write = 60000L;
                ((ArrayList) r3.LIZ).add(new ApiCheckInterceptorTTNet());
                NetworkPartnerGroup networkPartnerGroup = new NetworkPartnerGroup();
                networkPartnerGroup.LIZ(DevicesNonNullHandler.LIZ);
                networkPartnerGroup.LIZ(UrlTransformHandler.LIZ);
                networkPartnerGroup.LIZ(SecUidHandler.LIZ);
                networkPartnerGroup.LIZ(SingleFeatureUploadHandler.LIZ);
                networkPartnerGroup.LIZ(ComplianceServiceProvider.netWorkControlService().LIZJ());
                ((ArrayList) r3.LIZ).add(new NetworkPartnerGroup.PartnerInterceptor(networkPartnerGroup));
                r3.LIZJ = new C2178111A6c();
                if (SettingsManager.getInstance().getIntValue("change_network_client", 1) == 0) {
                    return r3;
                }
                return new C1A6Q(r3) { // from class: X.1A6b
                    public final C1A6Q LIZ;
                    public final String LIZIZ;

                    public static HashMap LJIILJJIL(List list) {
                        HashMap map = new HashMap();
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                C2376871HuM c2376871HuM = (C2376871HuM) it.next();
                                map.put(c2376871HuM.a, c2376871HuM.b);
                            }
                        }
                        return map;
                    }

                    {
                        Intrinsics.checkNotNullParameter(r3, "abOriginClient");
                        this.LIZ = r3;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https://");
                        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
                        this.LIZIZ = StringBuilderCache.release(sb);
                    }

                    public static ArrayList LJIILIIL(List list) {
                        ArrayList arrayList = new ArrayList();
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                C1A6Y c1a6y = (C1A6Y) it.next();
                                String name = c1a6y.getName();
                                String value = c1a6y.getValue();
                                if (name != null && name.length() > 0) {
                                    arrayList.add(new Header(name, value));
                                }
                            }
                        }
                        return arrayList;
                    }

                    @Override // X.C1A6Q
                    public final byte[] LJ(int i, String str) {
                        byte[] bArrLJ = this.LIZ.LJ(i, str);
                        Intrinsics.checkNotNullExpressionValue(bArrLJ, "downloadFile(...)");
                        return bArrLJ;
                    }

                    public static void LJIIL(String str, String str2, ArrayList arrayList) {
                        if (str != null) {
                            arrayList.add(new Header("Content-Encoding", str));
                        }
                        if (str2 != null && str2.length() > 0) {
                            arrayList.add(new Header("Content-Type", str2));
                        }
                    }

                    @Override // X.C1A6Q
                    public final String LJFF(int i, int i2, String url, List<C1A6Y> list) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        return LJIILL(i2, url, new HashMap(), null, LJIILIIL(list), null);
                    }

                    @Override // X.C1A6Q
                    public final String LIZ(int i, String str, C1A6S c1a6s, long j, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
                        String strLIZ = this.LIZ.LIZ(i, str, c1a6s, j, interfaceC2178151A6gArr);
                        Intrinsics.checkNotNullExpressionValue(strLIZ, "uploadFile(...)");
                        return strLIZ;
                    }

                    @Override // X.C1A6Q
                    public final String LIZLLL(int i, int i2, String url, List list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List list2) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        return LJIILL(i2, url, LJIILJJIL(list), null, LJIILIIL(list2), interfaceC2178151A6gArr);
                    }

                    @Override // X.C1A6Q
                    public final String LJIIIIZZ(int i, int i2, String url, List list, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List list2) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        return LJIILL(i2, url, LJIILJJIL(list), null, LJIILIIL(list2), null);
                    }

                    @Override // X.C1A6Q
                    public final String LJIIJ(int i, int i2, String url, byte[] bArr, String str, String str2) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        return LJIIIZ(i, i2, url, bArr, str, str2, null);
                    }

                    @Override // X.C1A6Q
                    public final String LJI(int i, String url, byte[] bArr, String str, String str2, List list) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        ArrayList arrayListLJIILIIL = LJIILIIL(list);
                        LJIIL(str, str2, arrayListLJIILIIL);
                        return LJIILL(i, url, new HashMap(), new TypedByteArray(str2, bArr, new String[0]), arrayListLJIILIIL, null);
                    }

                    public static String LJIILL(int i, String str, Map map, TypedOutput typedOutput, List list, InterfaceC2178151A6g[] interfaceC2178151A6gArr) {
                        Call<String> callDoPost;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
                        String str2 = (String) url.first;
                        String str3 = (String) url.second;
                        IIESNetworkApi iIESNetworkApi = (IIESNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str2).build().create(IIESNetworkApi.class);
                        if (typedOutput != null) {
                            callDoPost = iIESNetworkApi.postBody(i, str3, linkedHashMap, typedOutput, list, null);
                        } else {
                            callDoPost = iIESNetworkApi.doPost(i, str3, linkedHashMap, map, list, null);
                        }
                        Intrinsics.checkNotNull(callDoPost);
                        if (interfaceC2178151A6gArr != null && interfaceC2178151A6gArr.length != 0) {
                            interfaceC2178151A6gArr[0] = new C2178131A6e(callDoPost);
                        }
                        String strBody = callDoPost.execute().body();
                        Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
                        return strBody;
                    }

                    @Override // X.C1A6Q
                    public final String LJII(int i, int i2, String url, C1A6S c1a6s, InterfaceC2178151A6g[] interfaceC2178151A6gArr, List list) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                C2376871HuM c2376871HuM = (C2376871HuM) it.next();
                                multipartTypedOutput.addPart(c2376871HuM.a, new TypedString(c2376871HuM.b));
                            }
                        }
                        if (c1a6s != null) {
                            Iterator it2 = ((HashSet) c1a6s.LIZ).iterator();
                            while (it2.hasNext()) {
                                InterfaceC2178121A6d interfaceC2178121A6d = (InterfaceC2178121A6d) it2.next();
                                if (interfaceC2178121A6d instanceof C1A6W) {
                                    C1A6W c1a6w = (C1A6W) interfaceC2178121A6d;
                                    String str = c1a6w.LIZIZ;
                                    Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                                    multipartTypedOutput.addPart(c1a6w.LIZ, new TypedString(str));
                                } else if (interfaceC2178121A6d instanceof C1A6X) {
                                    C1A6X c1a6x = (C1A6X) interfaceC2178121A6d;
                                    byte[] bArr = c1a6x.LIZIZ;
                                    Intrinsics.checkNotNull(bArr, "null cannot be cast to non-null type kotlin.ByteArray");
                                    multipartTypedOutput.addPart(c1a6x.LIZ, new TypedByteArray(null, bArr, c1a6x.LIZJ));
                                } else if (interfaceC2178121A6d instanceof C1A6U) {
                                    C1A6U c1a6u = (C1A6U) interfaceC2178121A6d;
                                    File file = c1a6u.LIZIZ;
                                    Intrinsics.checkNotNull(file, "null cannot be cast to non-null type java.io.File");
                                    multipartTypedOutput.addPart(c1a6u.LIZ, new TypedFile(null, file));
                                }
                            }
                        }
                        return LJIILL(i2, url, new HashMap(), multipartTypedOutput, null, interfaceC2178151A6gArr);
                    }

                    @Override // X.C1A6Q
                    public final String LJIIIZ(int i, int i2, String url, byte[] bArr, String str, String str2, List<C1A6Y> list) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        ArrayList arrayListLJIILIIL = LJIILIIL(list);
                        LJIIL(str, str2, arrayListLJIILIIL);
                        return LJIILL(i2, url, new HashMap(), new TypedByteArray(str2, bArr, new String[0]), arrayListLJIILIIL, null);
                    }

                    @Override // X.C1A6Q
                    public final String LJIIJJI(int i, int i2, String str, boolean z2, List list, C1292900jdl c1292900jdl, boolean z3) {
                        String strBody = ((IIESNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(this.LIZIZ).build().create(IIESNetworkApi.class)).doGet(true, i2, str, new HashMap(), LJIILIIL(list), null).execute().body();
                        Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
                        return strBody;
                    }

                    @Override // X.C1A6Q
                    public final boolean LIZIZ(int i, String str, String str2, String str3, String str4, InterfaceC1277660jFB interfaceC1277660jFB, String str5, List list, String[] strArr, int[] iArr) {
                        return this.LIZ.LIZIZ(i, str, str2, str3, str4, interfaceC1277660jFB, str5, list, strArr, iArr);
                    }

                    @Override // X.C1A6Q
                    public final boolean LIZJ(int i, String str, StringBuffer stringBuffer, StringBuffer stringBuffer2, StringBuffer stringBuffer3, InterfaceC1277660jFB interfaceC1277660jFB, String str2, List list, String[] strArr, int[] iArr, RedirectHandler redirectHandler) {
                        return this.LIZ.LIZJ(i, str, stringBuffer, stringBuffer2, stringBuffer3, interfaceC1277660jFB, str2, list, strArr, iArr, redirectHandler);
                    }
                };
            }
        };
        AbstractC1280880jKN.LIZ = new AbstractC1280880jKN() { // from class: X.0jKM
            @Override // X.AbstractC1280880jKN
            public final void LIZ() {
                C818230VwY.LIZ().LIZLLL();
            }
        };
        if (!C1281100jKj.LIZIZ) {
            C1281100jKj.LIZ = C1275420jBZ.LIZ;
            C1281100jKj.LIZIZ = true;
        }
        if (C1281100jKj.LIZ) {
            HashMap map = new HashMap();
            map.put("/tfe/api/request_combine/v1/", new C1281060jKf(2, new InterfaceC1279020jHN() { // from class: X.0jKl
                @Override // X.InterfaceC1279020jHN
                public final List LIZ(SsResponse ssResponse) {
                    String str = (String) ssResponse.body();
                    TimeManager timeManager = TimeManager.INSTANCE;
                    timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    return Collections.singletonList(new Pair(String.valueOf(timeManager.getCurrentTime()), ByteString.encodeUtf8(str)));
                }
            }));
            map.put("/aweme/v2/feed/", new C1281060jKf(10, new InterfaceC1279020jHN() { // from class: X.0jB9
                @Override // X.InterfaceC1279020jHN
                public final List LIZ(SsResponse ssResponse) {
                    List<Aweme> items;
                    Object objBody = ssResponse.body();
                    if (!(objBody instanceof FeedItemList) || (items = ((FeedItemList) objBody).getItems()) == null) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    int size = items.size();
                    for (int i = 0; i < size; i++) {
                        Aweme aweme = items.get(i);
                        if (aweme.isAd()) {
                            arrayList.add(new Pair(aweme.getAid(), ByteString.of(Aweme.ADAPTER.encode(aweme))));
                        }
                    }
                    return arrayList;
                }
            }));
            NetWorkProtocolFeedbackBystander.LIZ.getClass();
            NetWorkProtocolFeedbackBystander.LIZIZ = true;
            NetWorkProtocolFeedbackBystander.LIZJ = map;
            final FeedbackEnvStore feedbackEnvStoreLIZIZ = FeedbackEnvStore.LIZIZ();
            final LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), Integer.valueOf(((C1281060jKf) entry.getValue()).LIZ));
            }
            if (!feedbackEnvStoreLIZIZ.LIZJ) {
                feedbackEnvStoreLIZIZ.LIZJ = true;
                try {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(ApplicationHolder.getApplication(), null);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                        feedbackEnvStoreLIZIZ.LIZJ = false;
                    } else {
                        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "feedback_f");
                        feedbackEnvStoreLIZIZ.LIZ = new File(file, "r");
                        new File(file, "temp");
                        if (!linkedHashMap.isEmpty()) {
                            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0jKk
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strEncode;
                                    try {
                                        HashMap map2 = new HashMap();
                                        for (String str : linkedHashMap.keySet()) {
                                            try {
                                                strEncode = URLEncoder.encode(str, "UTF-8");
                                            } catch (UnsupportedEncodingException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.aw.fee2.fee29", "encuri", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                                strEncode = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
                                            }
                                            map2.put(strEncode, str);
                                            ((HashMap) feedbackEnvStoreLIZIZ.LIZLLL).put(strEncode, new C1281130jKm(((Integer) linkedHashMap.get(str)).intValue()));
                                        }
                                        if (!feedbackEnvStoreLIZIZ.LIZ.exists()) {
                                            feedbackEnvStoreLIZIZ.LIZ.mkdirs();
                                        } else {
                                            String[] list = feedbackEnvStoreLIZIZ.LIZ.list();
                                            if (list != null) {
                                                for (String str2 : list) {
                                                    if (((String) map2.get(str2)) == null) {
                                                        FileUtils.LJIIIZ(new File(feedbackEnvStoreLIZIZ.LIZ, str2).getAbsolutePath());
                                                    } else {
                                                        C1281130jKm c1281130jKm = (C1281130jKm) ((HashMap) feedbackEnvStoreLIZIZ.LIZLLL).get(str2);
                                                        if (c1281130jKm == null) {
                                                            break;
                                                        }
                                                        int i = c1281130jKm.LIZIZ;
                                                        File file2 = new File(feedbackEnvStoreLIZIZ.LIZ, str2);
                                                        String[] list2 = file2.list();
                                                        if (list2 == null || list2.length == 0) {
                                                            break;
                                                        }
                                                        List listAsList = Arrays.asList((String[]) list2.clone());
                                                        Collections.sort(listAsList);
                                                        c1281130jKm.LIZJ.addAll(listAsList);
                                                        int length = list2.length - i;
                                                        for (int i2 = 0; i2 < length; i2++) {
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(file2, c1281130jKm.LIZJ.removeFirst()));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.aw.fee2.FeedbackEnvStore$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    feedbackEnvStoreLIZIZ.LIZIZ.set(true);
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.aw.fee2.fee29", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    feedbackEnvStoreLIZIZ.LIZJ = false;
                }
            }
        }
        try {
            if (RxJavaPlugins.LIZIZ() == null) {
                RxJavaPlugins.LIZLLL(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 68), 65));
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ne.net35", "sedefrxerhan", "java/lang/Throwable", ProfileManager.VERSION);
            Task.callInBackground(new ACallableS122S0200000_27(th2, this, 10));
        }
        NetX netX = NetX.INSTANCE;
        NetX.NetXConfig netXConfig = new NetX.NetXConfig() { // from class: X.02Q5
            @Override // com.bytedance.frameworks.baselib.netx.NetX.NetXConfig
            public final void LIZ() {
            }

            @Override // com.bytedance.frameworks.baselib.netx.NetX.NetXConfig
            public final boolean LJ() {
                return C151400bF.LIZ;
            }

            @Override // com.bytedance.frameworks.baselib.netx.NetX.NetXConfig
            public final Gson gson() {
                Gson gson = GsonHolder.LIZIZ().getGson();
                Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                return gson;
            }

            @Override // com.bytedance.frameworks.baselib.netx.NetX.NetXConfig
            public final String LIZJ() {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    return currentActivity.getClass().getSimpleName();
                }
                return "";
            }

            @Override // com.bytedance.frameworks.baselib.netx.NetX.NetXConfig
            public final <T> T LIZIZ(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                if (Intrinsics.areEqual(clazz, NetXChunkInject.class)) {
                    return (T) new NetXChunkInject() { // from class: X.0jZa
                        @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkInject
                        public final C1290650ja8 LIZ(Type type, Annotation[] annotations, Retrofit retrofit, TypedInput value) {
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(annotations, "annotations");
                            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
                            Intrinsics.checkNotNullParameter(value, "value");
                            return new C1290650ja8(value);
                        }
                    };
                }
                return null;
            }

            @Override // com.bytedance.frameworks.baselib.netx.NetX.NetXConfig
            public final void LIZLLL(SsResponse response, String key, Object value) {
                BaseResponse baseResponse;
                Map<String, Object> localExtra;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                Object objBody = response.body();
                if ((objBody instanceof BaseResponse) && (baseResponse = (BaseResponse) objBody) != null && (localExtra = baseResponse.getLocalExtra()) != null) {
                    localExtra.put(key, value);
                }
            }
        };
        netX.getClass();
        if (NetX.LIZ) {
            synchronized (netX) {
                if (NetX.LIZ) {
                    NetX.LIZIZ = netXConfig;
                    NetX.LIZ = false;
                }
            }
        }
        C1257050ihw c1257050ihw = C1257050ihw.LIZ;
        C1257050ihw.LIZJ.add(new InterfaceC1257060ihx() { // from class: X.0jKB
            @Override // X.InterfaceC1257060ihx
            public final void onInitStart() {
                C997103oM.LIZ.LIZLLL("feed_network_init_to_init_ttnet", false);
                if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("honor_dns_opt_ab", "com/ss/android/ugc/aweme/experiment/NetNDSOptAB", "default", false)) {
                    this.LIZ.getClass();
                    NetworkDancer networkDancerLIZIZ = NetworkDancer.LIZIZ();
                    if (networkDancerLIZIZ != null) {
                        Iterator<InterfaceC1280800jKF> it = networkDancerLIZIZ.LJIIJ.iterator();
                        while (it.hasNext()) {
                            it.next().LJ();
                        }
                    }
                }
            }

            @Override // X.InterfaceC1257060ihx
            public final void LIZJ(C20213713wK config) {
                Intrinsics.checkNotNullParameter(config, "config");
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJI("feed_network_init_to_init_ttnet", false);
                c1259950imc.LIZLLL("feed_network_init_ttnet_duration", false);
                c1259950imc.LJI("feed_boot_to_init_ttnet", false);
                C1241500iIr.LJ("feed_boot_to_init_ttnet");
                C1241500iIr.LIZIZ("feed_network_init_ttnet_duration");
            }

            @Override // X.InterfaceC1257060ihx
            public final void LIZLLL(Set<String> saveCookieHosts) {
                Intrinsics.checkNotNullParameter(saveCookieHosts, "saveCookieHosts");
                if (NetCookieSetSyncOptExp.LIZ() && ((Boolean) NetCookieBatchNotifyOptExp.LIZ.getValue()).booleanValue()) {
                    AwemePaasTargetUtilsKt.call(new AObjectS311S0100000_20(saveCookieHosts, 5));
                }
            }

            @Override // X.InterfaceC1257060ihx
            public final void LIZIZ(C20213713wK config) {
                Intrinsics.checkNotNullParameter(config, "config");
                this.LIZ.getClass();
                AppConfig appConfig = AppConfig.getInstance(AppContextManager.INSTANCE.getApplicationContext());
                ArrayList arrayList = new ArrayList(Arrays.asList(C443560HKt.LIZ));
                appConfig.getClass();
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!StringUtils.isEmpty(str) && !C1280820jKH.LIZ(str, appConfig.u)) {
                            ((CopyOnWriteArrayList) appConfig.u).add(str.trim());
                        }
                    }
                }
                List<Interceptor> listAsList = Arrays.asList(new Interceptor() { // from class: X.0je9
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) {
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        Request request = chain.request();
                        NetWorkMonitorManager netWorkMonitorManager = NetWorkMonitorManager.instance;
                        InterceptContext<Request, Response> interceptContextLJIIJJI = netWorkMonitorManager.LJIIJJI(new InterceptContext<>(request, 62));
                        if (interceptContextLJIIJJI.getAction() == InterceptActionEnum.INTERCEPT && interceptContextLJIIJJI.getResponse() != null) {
                            Response response = interceptContextLJIIJJI.getResponse();
                            Intrinsics.checkNotNull(response);
                            return response;
                        }
                        InterceptActionEnum action = interceptContextLJIIJJI.getAction();
                        InterceptActionEnum interceptActionEnum = InterceptActionEnum.EXCEPTION;
                        if (action == interceptActionEnum && interceptContextLJIIJJI.getException() != null) {
                            RuntimeException exception = interceptContextLJIIJJI.getException();
                            Intrinsics.checkNotNull(exception);
                            throw exception;
                        }
                        Request request2 = interceptContextLJIIJJI.getRequest();
                        Intrinsics.checkNotNull(request2);
                        interceptContextLJIIJJI.LIZJ(chain.proceed(request2));
                        InterceptContext<Request, Response> interceptContextLJIIL = netWorkMonitorManager.LJIIL(interceptContextLJIIJJI);
                        if (interceptContextLJIIL.getAction() == interceptActionEnum && interceptContextLJIIL.getException() != null) {
                            RuntimeException exception2 = interceptContextLJIIL.getException();
                            Intrinsics.checkNotNull(exception2);
                            throw exception2;
                        }
                        Response response2 = interceptContextLJIIL.getResponse();
                        Intrinsics.checkNotNull(response2);
                        return response2;
                    }
                }, new Interceptor() { // from class: X.0jcP
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) {
                        String strEncodedPath;
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        Request request = chain.request();
                        HttpUrl httpUrlUrl = request.url();
                        if (httpUrlUrl != null) {
                            strEncodedPath = httpUrlUrl.encodedPath();
                        } else {
                            strEncodedPath = null;
                        }
                        if (Intrinsics.areEqual(strEncodedPath, "/aweme/v1/user/")) {
                            HttpUrl.Builder builderNewBuilder = httpUrlUrl.newBuilder();
                            builderNewBuilder.setQueryParameter("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
                            Request.Builder builderNewBuilder2 = request.newBuilder();
                            builderNewBuilder2.url(builderNewBuilder.build().toString());
                            request = builderNewBuilder2.build();
                        }
                        Response responseProceed = chain.proceed(request);
                        Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
                        return responseProceed;
                    }
                });
                if (!CollectionUtils.isEmpty(listAsList)) {
                    for (Interceptor interceptor : listAsList) {
                        C1280850jKK c1280850jKK = C1280850jKK.LIZLLL;
                        if (c1280850jKK.LIZ == null) {
                            c1280850jKK.LIZ();
                        }
                        OkHttpClient.Builder builderNewBuilder = c1280850jKK.LIZ.newBuilder();
                        builderNewBuilder.addNetworkInterceptor(interceptor);
                        c1280850jKK.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
                    }
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (!ProcessUtils.isMainProcess(appContextManager.getApplicationContext())) {
                    C818230VwY.LIZ().getInitConfig().getClass();
                    appContextManager.getApplicationContext();
                    NetworkParams.setMonitorProcessHook(new C1288960jXP());
                }
                if (CookieMonitor.isOpen() && ProcessUtils.isMainProcess(appContextManager.getApplicationContext())) {
                    Lego.INSTANCE.taskTransaction().addTask((LegoTask) new CookieWatchTask());
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0061  */
            @Override // X.InterfaceC1257060ihx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C20213713wK r28) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 259
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1280760jKB.LIZ(X.13wK):void");
            }

            @Override // X.InterfaceC1257060ihx
            public final void LJ(final String url, String setCookieLine) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(setCookieLine, "setCookieLine");
                if (NetCookieSetSyncOptExp.LIZ() && !((Boolean) NetCookieBatchNotifyOptExp.LIZ.getValue()).booleanValue()) {
                    AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0W6p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            final String str = url;
                            CallScope callScope = (CallScope) obj;
                            callScope.on(5, new Runnable() { // from class: X.0W6j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String cookie;
                                    IECMallBootService iECMallBootServiceLJI;
                                    String str2 = str;
                                    if (C0H7W.LJII(ApplicationHolder.getApplication()) && (iECMallBootServiceLJI = ECMallBootService.LJI()) != null) {
                                        iECMallBootServiceLJI.LJFF(str2);
                                    }
                                    if (C0H7W.LJII(ApplicationHolder.getApplication()) && C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && cookie != C826310WMw.LIZ()) {
                                        C826310WMw.LIZIZ(cookie);
                                    }
                                }
                            });
                            return callScope.onDefault(new ARunnableS152S0000000_20(2));
                        }
                    });
                }
            }
        });
        int i = C01EQ.LIZ;
        if ((i & 1) > 0) {
            C1281140jKn.LIZ = true;
            if ((i & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            C1281140jKn.LIZIZ = z;
            if ((i & 4) > 0) {
                C1281140jKn.LIZJ = new InterfaceC1281080jKh() { // from class: X.0jKg
                    @Override // X.InterfaceC1281080jKh
                    public final String LIZ(String str, String[] strArr) {
                        return C1290790jaM.LIZIZ(str, strArr);
                    }
                };
            }
        }
        if (C01ER.LIZ) {
            OptConfig.setEnableRequestOpt(true);
        }
        C01HT c01ht = C01HS.LIZIZ;
        C0HAL.LIZ = c01ht.LIZ;
        C0HAL.LIZIZ = c01ht.LIZIZ;
        INetwork iNetworkLIZ = C818230VwY.LIZ();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        NetworkConfigBuilder networkConfigBuilder = new NetworkConfigBuilder((Application) applicationContext, AFLambdaS398S0000000_40.get$arr$(90));
        C1281050jKe c1281050jKe = new C1281050jKe();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("net_disk_cache");
        c1281050jKe.LIZ = new File(StringBuilderCache.release(sb));
        c1281050jKe.LIZIZ = 10485760L;
        c1281050jKe.LIZJ = ThreadPoolHelper.getIOExecutor();
        c1281050jKe.LIZLLL = ((Number) NetworkInitOpt.LIZ.getValue()).intValue();
        iNetworkLIZ.LJFF(networkConfigBuilder, c1281050jKe, ThreadPoolService.INSTANCE.createPriorityThreadFactory(11));
        SsHttpCall.setPriorityControl(new SsHttpCall.IHttpCallPriorityControl() { // from class: X.0jKq
            @Override // com.bytedance.retrofit2.SsHttpCall.IHttpCallPriorityControl
            public final int getPriority(String path, int i2) {
                boolean z2;
                Intrinsics.checkNotNullParameter(path, "path");
                List<String> list = DynamicPriorityThreadPoolExp.LIZ;
                if (!TextUtils.isEmpty(path) && ((List) DynamicPriorityThreadPoolExp.LIZIZ.getValue()).contains(path)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return 3;
                }
                if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() && (!C965320b7P.LIZJ ? !(C1281190jKs.LIZJ != 1 || !((C1993907kk) C965320b7P.LIZIZ.getValue()).LIZ()) : !(C1281180jKr.LIZJ != 1 || !((C1993907kk) C965320b7P.LIZIZ.getValue()).LIZ())) && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/service/2/device_register/", false, 2, (Object) null)) {
                    return 3;
                }
                if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("feed_thread_priority_update_v3", "com/ss/android/ugc/aweme/net/experiment/FeedPriorityThreadV3Exp", "default", false) && i2 == 3) {
                    return 2;
                }
                return i2;
            }
        });
    }

    public static void LIZIZ(String str, Throwable th) {
        CrashlyticsWrapper.logException(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        sb.append(th.getMessage());
        Ensure.ensureNotReachHere(th, StringBuilderCache.release(sb));
    }
}
