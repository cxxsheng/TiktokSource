package com.bytedance.bdp.app.miniapp.business.security;

import X.C474850Icy;
import X.C474950Id8;
import X.C475180IdV;
import X.C475200IdX;
import X.C475220IdZ;
import X.C475230Ida;
import X.C475280Idf;
import X.C475290Idg;
import X.C475450Idw;
import X.C475520Ie3;
import X.C475530Ie4;
import X.InterfaceC475250Idc;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.PageShieldConfigAB;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.security.FrodoRulesManager;
import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.app.miniapp.business.security.SecurityImageTaskManager;
import com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.business.smartclient.PictureUploaderWithCache;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.strategy.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector$netRecords$1;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.netapi.apt.strategy.service.AbsImageXCertificateApi;
import com.bytedance.bdp.netapi.apt.strategy.service.ImageXCertificateApiModel;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.util.DiagnoseUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecurityCheckServiceImpl implements SecurityCheckService {
    public final HashSet<String> d;
    public final SecurityImageTaskManager f;
    public final HashMap<Integer, C475180IdV> g;
    public final AtomicBoolean h;
    public final FeatureCenterService i;
    public final C475290Idg j;
    public final PictureUploaderWithCache k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C474950Id8 f7417m;
    public final Lazy a = LazyKt__LazyJVMKt.lazy((SecurityCheckServiceImpl$application$2) new Function0<Application>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl$application$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        }
    });
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(64));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 51));
    public final SecurityPageCacheManager e = new SecurityPageCacheManager();

    @Override // com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService
    public final void setHadNotRequested() {
        this.h.set(false);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Idg] */
    public SecurityCheckServiceImpl() {
        SecurityImageTaskManager securityImageTaskManager = new SecurityImageTaskManager();
        this.f = securityImageTaskManager;
        this.h = new AtomicBoolean(false);
        this.i = (FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class);
        this.j = new AbsNetRequester() { // from class: X.0Idg
        };
        this.k = new PictureUploaderWithCache();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(65));
        SecuritySensitiveWordCheck securitySensitiveWordCheck = new SecuritySensitiveWordCheck();
        HashMap<Integer, C475180IdV> map = new HashMap<>();
        C475180IdV c475180IdV = new C475180IdV();
        c475180IdV.LIZIZ.add(securitySensitiveWordCheck);
        c475180IdV.LIZIZ.add(new PageConsistencyCheck());
        map.put(1, c475180IdV);
        this.g = map;
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("sensitive_word");
        this.d = hashSet;
        String str = NetInfoCollector.LIZ;
        boolean z = securityImageTaskManager.LIZ().LIZJ;
        boolean z2 = securityImageTaskManager.LIZ().LIZ;
        int i = securityImageTaskManager.LIZ().LIZIZ;
        NetInfoCollector.LJIIIIZZ.set(z);
        NetInfoCollector.LJIIIZ.set(z2);
        NetInfoCollector.LJIIJ = i;
        this.f7417m = new C474950Id8(this);
    }

    public final String LIZIZ(String str) {
        if (str.length() != 0 && ((String) this.l.getValue()).length() != 0) {
            return SafetyUtil.AESEncrypt((String) this.l.getValue(), (String) this.l.getValue(), str);
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService
    public final void onRenderViewReady(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C474950Id8 c474950Id8 = this.f7417m;
        c474950Id8.getClass();
        if (c474950Id8.LIZIZ) {
            c474950Id8.LIZ();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.runnable(new ALambdaS285S0300000_11(c474950Id8, appContext, c474950Id8.LIZLLL, 4));
            builder.delayed(c474950Id8.LIZJ, TimeUnit.SECONDS);
            builder.taskType(BdpTask.TaskType.MAIN);
            BdpTask bdpTaskBuild = builder.build();
            c474950Id8.LIZ = Integer.valueOf(bdpTaskBuild.taskId);
            bdpTaskBuild.start();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开启延时请求 rules 任务，id = ");
            sb.append(c474950Id8.LIZ);
            BdpLogger.i("SecurityCheckService", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService
    public final void uploadImage(final Bitmap bitmap, final BdpHostImageXUploadListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        new AbsImageXCertificateApi().requestImageXCertificateApi(new RequestCallback<ImageXCertificateApiModel>() { // from class: X.0IdK
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<ImageXCertificateApiModel> result) {
                ImageXCertificateApiModel.DataModel dataModel;
                String str;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(result, "result");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ImageXCertificateApiModel imageXCertificateApiModel = result.data;
                String str4 = null;
                if (imageXCertificateApiModel != null) {
                    dataModel = imageXCertificateApiModel.data;
                } else {
                    dataModel = null;
                }
                HashMap map = new HashMap();
                if (dataModel != null) {
                    str = dataModel.accesskeyid;
                } else {
                    str = null;
                }
                map.put("access_key_id", str);
                if (dataModel != null) {
                    str2 = dataModel.secretaccesskey;
                } else {
                    str2 = null;
                }
                map.put("secret_access_key", str2);
                if (dataModel != null) {
                    str3 = dataModel.sessiontoken;
                } else {
                    str3 = null;
                }
                map.put("session_token", str3);
                if (dataModel != null) {
                    str4 = dataModel.serviceid;
                }
                map.put("service_id", str4);
                map.put("imagex_certificate_duration", Long.valueOf(jCurrentTimeMillis2));
                map.put("image_upload_start_time", Long.valueOf(System.currentTimeMillis()));
                SecurityCheckServiceImpl securityCheckServiceImpl = this;
                PictureUploaderWithCache pictureUploaderWithCache = securityCheckServiceImpl.k;
                Object value = securityCheckServiceImpl.a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-application>(...)");
                pictureUploaderWithCache.LIZIZ((Context) value, bitmap, callback, map);
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService
    public final void requestSecurityRulesOnRoute(final MiniAppContext appContext, final PageRouteParams pageParams) {
        final boolean z;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        BdpLogger.i("SecurityCheckService", "requestSecurityRulesOnRoute");
        final SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return;
        }
        final String str = pageParams.url;
        final String strLIZ = C475220IdZ.LIZ(appContext, str);
        if (DiagnoseUtils.Companion.isFirstPage(appContext, pageParams.getPath()) == 1) {
            z = true;
        } else {
            z = false;
        }
        Policy policyLIZ = C475200IdX.LIZ(strLIZ);
        if (policyLIZ != null) {
            if (policyLIZ.LJIIIIZZ) {
                ((BlockPageManager) appContext.getService(BlockPageManager.class)).handleShieldPage(pageParams.routeId, "request_shield");
            }
            if (DebugUtil.DEBUG) {
                BdpLogger.i("SecurityCheckService", "has cache policy");
                return;
            }
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("requestSecurityRulesOnRoute");
        chainCreate.postOnIO();
        chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl.requestSecurityRulesOnRoute.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj) throws JSONException {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                SecurityCheckServiceImpl.this.LIZ(appContext, schemeInfo, strLIZ, str, z, null, null, pageParams, 1);
                return Unit.INSTANCE;
            }
        }).start();
    }

    public final void LIZJ(BdpAppEvent.Builder builder, String str, boolean z) {
        Boolean boolValueOf;
        JSONObject jSONObjectOptJSONObject;
        if (builder != null) {
            Policy policyLIZ = C475200IdX.LIZ(str);
            String strOptString = null;
            if (policyLIZ != null) {
                boolValueOf = Boolean.valueOf(policyLIZ.LIZLLL);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                policyLIZ.getClass();
                JSONObject jSONObject = policyLIZ.LJI;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("sc_clt")) != null) {
                    strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_EXTRA);
                }
                builder.kv(MiPushMessage.KEY_EXTRA, strOptString);
                builder.build().flush();
                return;
            }
            if (boolValueOf == null) {
                if (!z) {
                    return;
                }
                BdpPool.postLogic(5000L, new ALambdaS140S1200000_11(this, builder, str, 1));
                return;
            }
            Intrinsics.areEqual(boolValueOf, Boolean.FALSE);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService
    public final void checkSecuritySceneLeavePage(final MiniAppContext appContext, AppbrandSinglePage page, long j) throws JSONException {
        HashSet hashSet;
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        this.f7417m.LIZ();
        final String pageId = C475220IdZ.LIZ(appContext, page.getPageUrl());
        C475180IdV c475180IdV = this.g.get(1);
        if (c475180IdV != null) {
            SecurityPageCacheManager cacheManager = this.e;
            Intrinsics.checkNotNullParameter(pageId, "pageId");
            Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
            synchronized (c475180IdV.LIZ) {
                if (C475200IdX.LIZ(pageId) == null) {
                    Iterator<InterfaceC475250Idc> it = c475180IdV.LIZIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC475250Idc next = it.next();
                        if (next instanceof SecurityPornCheck) {
                            if (((SecurityPornCheck) next).LIZJ(appContext)) {
                                c475180IdV.LIZ(CollectionsKt__CollectionsJVMKt.listOf(next.LIZ()));
                            }
                        } else if (next instanceof SecuritySensitiveWordCheck) {
                            c475180IdV.LIZ(CollectionsKt__CollectionsJVMKt.listOf(next.LIZ()));
                        }
                    }
                }
                c475180IdV.LIZIZ(pageId, cacheManager);
                hashSet = new HashSet();
                hashSet.addAll(c475180IdV.LIZ);
            }
        } else {
            hashSet = null;
        }
        final Policy policyLIZ = C475200IdX.LIZ(pageId);
        if ((hashSet == null || hashSet.isEmpty()) && policyLIZ != null && !policyLIZ.LIZLLL) {
            return;
        }
        final HashMap map = new HashMap();
        map.put("page", page);
        if (policyLIZ != null) {
            map.put("policy", policyLIZ);
        }
        map.put("page_stay_duration", Long.valueOf(j));
        final JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectPut = jSONObject.put("schema", String.valueOf(appContext.getAppInfo().getSchemeInfo())).put("cold_launch", !((LaunchScheduler) appContext.getService(LaunchScheduler.class)).isHotLaunch() ? 1 : 0).put("exist_duration", ((LoadStateManager) appContext.getService(LoadStateManager.class)).getTotalDuration()).put("page_show_time", page.getPageShowTime()).put("page_url", page.getPageUrl()).put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, page.getPagePath()).put("path_query", page.getPageQuery());
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-deviceInfo>(...)");
        JSONObject jSONObjectPut2 = jSONObjectPut.put("device_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) value));
        String pageUrl = page.getPageUrl();
        String appId = appContext.getAppInfo().getAppId();
        if (pageUrl != null && !StringsKt__StringsKt.isBlank(pageUrl)) {
            z = false;
        } else {
            z = true;
        }
        if (z || appId == null || StringsKt__StringsKt.isBlank(appId)) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            try {
                Uri uri = Uri.parse(pageUrl);
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
                for (String str : queryParameterNames) {
                    jSONObject3.put(str, uri.getQueryParameter(str));
                }
                jSONObject2.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
                jSONObject2.put(Constants.APP_ID, appId);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.sec15", "gpagent1", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SecurityCheckService", e);
            }
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
        }
        jSONObjectPut2.put("page_entry", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        final HashSet hashSet2 = hashSet;
        Chain.Companion.create().join(new ALambdaS331S0300000_11(this, appContext, page, 7)).map(new Function2<Flow, C474850Icy, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl.checkSecuritySceneLeavePage.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Finally extract failed */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, C474850Icy c474850Icy) throws JSONException {
                long jLongValue;
                String str2;
                int readHoldCount;
                BdpAppEvent.Builder builder;
                C475230Ida c475230Ida;
                String str3;
                Long l;
                Flow map2 = flow;
                C474850Icy c474850Icy2 = c474850Icy;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                HashMap<String, Object> map3 = map;
                if (c474850Icy2 != null && (l = c474850Icy2.LIZIZ) != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                map3.put("extract_duration", Long.valueOf(jLongValue));
                if (c474850Icy2 != null && (str3 = c474850Icy2.LIZ) != null) {
                    map.put("page_hash", str3);
                }
                JSONObject jSONObject4 = jSONObject;
                if (c474850Icy2 == null || (str2 = c474850Icy2.LIZ) == null) {
                    str2 = "";
                }
                jSONObject4.put("page_hash", str2);
                map.put("common_params", jSONObject);
                Policy policy = policyLIZ;
                if (policy == null || policy.LIZLLL) {
                    String str4 = NetInfoCollector.LIZ;
                    MiniAppContext appContext2 = appContext;
                    String pageId2 = pageId;
                    JSONObject params = jSONObject;
                    Intrinsics.checkNotNullParameter(appContext2, "appContext");
                    Intrinsics.checkNotNullParameter(pageId2, "pageId");
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (!NetInfoCollector.LJIIIIZZ.get() && !NetInfoCollector.LJIIIZ.get()) {
                        builder = null;
                        this.LIZJ(builder, pageId, true);
                    } else {
                        ReentrantReadWriteLock reentrantReadWriteLock = NetInfoCollector.LJII;
                        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                            for (int i = 0; i < readHoldCount; i++) {
                                lock.unlock();
                            }
                        } else {
                            readHoldCount = 0;
                        }
                        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                        writeLock.lock();
                        try {
                            NetInfoCollector.LJFF.clear();
                            for (int i2 = 0; i2 < readHoldCount; i2++) {
                                lock.lock();
                            }
                            writeLock.unlock();
                            NetInfoCollector$netRecords$1 netInfoCollector$netRecords$1 = NetInfoCollector.LIZIZ;
                            synchronized (netInfoCollector$netRecords$1) {
                                C475450Idw c475450Idw = (C475450Idw) netInfoCollector$netRecords$1.get((Object) pageId2);
                                if (c475450Idw != null) {
                                    netInfoCollector$netRecords$1.remove((Object) pageId2);
                                    if (c475450Idw.LIZIZ.size() + c475450Idw.LIZJ.size() + c475450Idw.LIZLLL.size() != 0) {
                                        builder = new BdpAppEvent.Builder("mp_page_net", appContext2.getAppInfo());
                                        builder.kv("urls", c475450Idw.LIZ());
                                        builder.addKVJsonObject(params);
                                    }
                                }
                                builder = null;
                            }
                            this.LIZJ(builder, pageId, true);
                        } catch (Throwable th) {
                            for (int i3 = 0; i3 < readHoldCount; i3++) {
                                lock.lock();
                            }
                            writeLock.unlock();
                            throw th;
                        }
                    }
                }
                Set<InterfaceC475250Idc> set = hashSet2;
                if (set != null) {
                    MiniAppContext miniAppContext = appContext;
                    HashMap<String, Object> map4 = map;
                    SecurityCheckServiceImpl securityCheckServiceImpl = this;
                    String str5 = pageId;
                    for (InterfaceC475250Idc interfaceC475250Idc : set) {
                        interfaceC475250Idc.LIZIZ(miniAppContext, map4);
                        if (!securityCheckServiceImpl.d.contains(interfaceC475250Idc.LIZ())) {
                            SecurityPageCacheManager securityPageCacheManager = securityCheckServiceImpl.e;
                            String taskType = interfaceC475250Idc.LIZ();
                            securityPageCacheManager.getClass();
                            Intrinsics.checkNotNullParameter(taskType, "taskType");
                            if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
                                if (securityPageCacheManager.LIZJ.containsKey(taskType)) {
                                    SimpleLruCache<String, Long> simpleLruCache = securityPageCacheManager.LIZJ.get(taskType);
                                    if (simpleLruCache != null) {
                                        simpleLruCache.put(str5, Long.valueOf(System.currentTimeMillis()));
                                    }
                                } else {
                                    ConcurrentHashMap<String, SimpleLruCache<String, Long>> concurrentHashMap = securityPageCacheManager.LIZJ;
                                    SimpleLruCache<String, Long> simpleLruCache2 = new SimpleLruCache<>(((Number) securityPageCacheManager.LIZ.getValue()).intValue(), false);
                                    simpleLruCache2.put(str5, Long.valueOf(System.currentTimeMillis()));
                                    concurrentHashMap.putIfAbsent(taskType, simpleLruCache2);
                                }
                            }
                        }
                    }
                }
                SecurityImageTaskManager securityImageTaskManager = this.f;
                Policy policy2 = policyLIZ;
                MiniAppContext appContext3 = appContext;
                JSONObject params2 = jSONObject;
                securityImageTaskManager.getClass();
                Intrinsics.checkNotNullParameter(appContext3, "appContext");
                Intrinsics.checkNotNullParameter(params2, "params");
                if (securityImageTaskManager.LIZ().LIZLLL && policy2 != null && (c475230Ida = policy2.LJII) != null) {
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnIO();
                    chainCreate.map(new ALambdaS71S0500000_11(c475230Ida, securityImageTaskManager, appContext3, policy2, params2, 1)).start();
                }
                return Unit.INSTANCE;
            }
        }).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService
    public final void requestSecurityRules(final MiniAppContext appContext, AppbrandSinglePage page, final boolean z, boolean z2) {
        final SchemaInfo schemeInfo;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!z2 && !this.h.compareAndSet(false, true)) {
            return;
        }
        this.f7417m.LIZ();
        final String pageUrl = page.getPageUrl();
        if (pageUrl == null) {
            return;
        }
        final String strLIZ = C475220IdZ.LIZ(appContext, pageUrl);
        final PageRouteParams mParams = page.getMParams();
        if (mParams == null || (schemeInfo = appContext.getAppInfo().getSchemeInfo()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSecurityRules for ");
        sb.append(strLIZ);
        BdpLogger.i("SecurityCheckService", StringBuilderCache.release(sb));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("requestSecurityRules");
        Chain chainJoin = chainCreate.join(new ALambdaS109S1300000_11(this, appContext, strLIZ, page, 2)).join(new ALambdaS172S0400000_11(objectRef, (Ref.ObjectRef<String>) this, (SecurityCheckServiceImpl) appContext, (MiniAppContext) page, (AppbrandSinglePage) 6));
        chainJoin.postOnIO();
        chainJoin.map(new Function2<Flow, C474850Icy, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl.requestSecurityRules.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, C474850Icy c474850Icy) throws JSONException {
                String str;
                Flow map = flow;
                C474850Icy c474850Icy2 = c474850Icy;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                BlockPageManager blockPageManager = (BlockPageManager) appContext.getService(BlockPageManager.class);
                String str2 = mParams.routeId;
                String str3 = null;
                if (c474850Icy2 != null) {
                    str = c474850Icy2.LIZ;
                } else {
                    str = null;
                }
                if (!blockPageManager.handlePageHashBlock(str2, str)) {
                    SimpleLruCache<String, Policy> simpleLruCache = C475200IdX.LIZ;
                    Policy policyLIZ = C475200IdX.LIZ(strLIZ);
                    if (policyLIZ != null) {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.i("SecurityCheckService", "has cache Policy");
                        }
                        if (policyLIZ.LJIIIIZZ && ((Number) PageShieldConfigAB.LIZIZ.getValue()).intValue() != 0) {
                            ((BlockPageManager) appContext.getService(BlockPageManager.class)).handleShieldPage(mParams.routeId, "request_shield");
                        }
                    } else {
                        SecurityCheckServiceImpl securityCheckServiceImpl = this;
                        MiniAppContext miniAppContext = appContext;
                        SchemaInfo schemaInfo = schemeInfo;
                        String str4 = strLIZ;
                        String str5 = pageUrl;
                        boolean z3 = z;
                        String str6 = objectRef.element;
                        if (c474850Icy2 != null) {
                            str3 = c474850Icy2.LIZ;
                        }
                        securityCheckServiceImpl.LIZ(miniAppContext, schemaInfo, str4, str5, z3, str6, str3, mParams, 2);
                    }
                }
                return Unit.INSTANCE;
            }
        }).start();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [X.0IdW] */
    public final void LIZ(final MiniAppContext miniAppContext, SchemaInfo schemaInfo, final String str, String str2, boolean z, String str3, String str4, final PageRouteParams pageRouteParams, int i) throws JSONException {
        String str5;
        String str6;
        if (DebugUtil.DEBUG) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callApi, routeId: ");
            sb.append(pageRouteParams.routeId);
            sb.append(" requestFrom: ");
            if (i == 2) {
                str6 = "LCP";
            } else {
                str6 = "route";
            }
            sb.append(str6);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("SecurityCheckService", objArr);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_hash", str4);
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            try {
                Uri uri = Uri.parse(str2);
                JSONObject jSONObject2 = new JSONObject();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
                for (String str7 : queryParameterNames) {
                    jSONObject2.put(Uri.encode(str7), Uri.encode(uri.getQueryParameter(str7)));
                }
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                jSONObject.put("start_path", path);
                jSONObject.put("querys", jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.sec15", "apagpatandq", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SecurityCheckService", e);
            }
        }
        jSONObject.put(MiPushMessage.KEY_EXTRA, new JSONObject());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …t())\n        }.toString()");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("user_id", ((HostInfoService) miniAppContext.getService(HostInfoService.class)).getHostAppUserInfo().getUserId());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("schema", schemaInfo.toSchema());
        jSONObject4.put("valid", z);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "JSONObject().apply {\n   …age)\n        }.toString()");
        JSONObject jSONObject5 = new JSONObject();
        if (str3 != null) {
            jSONObject5.put("webview_url", str3);
        }
        jSONObject5.put("word_file", ((SensitiveService) BdpManager.getInst().getService(SensitiveService.class)).getWordFileInfo());
        String strLIZIZ = LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strLIZIZ2 = LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        if (strLIZIZ != null && strLIZIZ2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strLIZIZ;
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = strLIZIZ2;
        }
        String appId = schemaInfo.getAppId();
        String appId2 = ((BdpHostInfo) this.b.getValue()).getAppId();
        Intrinsics.checkNotNullExpressionValue(appId2, "hostInfo.appId");
        String versionName = ((BdpHostInfo) this.b.getValue()).getVersionName();
        Intrinsics.checkNotNullExpressionValue(versionName, "hostInfo.versionName");
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-deviceInfo>(...)");
        C475530Ie4 c475530Ie4 = new C475530Ie4(appId, appId2, versionName, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, (JSONObject) value, jSONObject3, jSONObject5);
        synchronized (FrodoRulesManager.INSTANCE) {
            str5 = FrodoRulesManager.LIZIZ.LIZIZ;
        }
        if (str5 == null) {
            str5 = "";
        }
        c475530Ie4.LJIIIIZZ = str5;
        final C475290Idg c475290Idg = this.j;
        final C475520Ie3 c475520Ie3 = new C475520Ie3(c475530Ie4);
        final ?? r3 = new RequestCallback<C475280Idf>() { // from class: X.0IdW
            /* JADX WARN: Finally extract failed */
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C475280Idf> result) {
                C475260Idd c475260Idd;
                JSONArray jSONArrayOptJSONArray;
                int readHoldCount;
                JSONObject jSONObject6;
                JSONObject jSONObjectOptJSONObject;
                Intrinsics.checkNotNullParameter(result, "result");
                C475280Idf c475280Idf = result.data;
                if (c475280Idf != null && (c475260Idd = c475280Idf.LIZ) != null) {
                    String str8 = str;
                    final MiniAppContext miniAppContext2 = miniAppContext;
                    PageRouteParams pageRouteParams2 = pageRouteParams;
                    final SecurityCheckServiceImpl securityCheckServiceImpl = this;
                    Policy policy = new Policy(str8, c475260Idd.LIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("「安全治理」检测规则请求返回结果 ");
                    sb2.append(policy.LIZ(true));
                    sb2.append(" isShield: ");
                    sb2.append(policy.LJIIIIZZ);
                    int i2 = 0;
                    BdpLogger.i("SecurityCheckService", StringBuilderCache.release(sb2));
                    SimpleLruCache<String, Policy> simpleLruCache = C475200IdX.LIZ;
                    C475200IdX.LIZ.put(policy.LIZ, policy);
                    if (policy.LJIIIIZZ && ((Number) PageShieldConfigAB.LIZIZ.getValue()).intValue() != 0) {
                        ((BlockPageManager) miniAppContext2.getService(BlockPageManager.class)).handleShieldPage(pageRouteParams2.routeId, "request_shield");
                        return;
                    }
                    C475180IdV c475180IdV = securityCheckServiceImpl.g.get(1);
                    if (c475180IdV != null) {
                        synchronized (c475180IdV.LIZ) {
                            c475180IdV.LIZ.clear();
                        }
                        c475180IdV.LIZ(policy.LIZ(false));
                        HashSet<InterfaceC475250Idc> hashSet = c475180IdV.LIZIZ;
                        ArrayList arrayList = new ArrayList();
                        Iterator<InterfaceC475250Idc> it = hashSet.iterator();
                        while (it.hasNext()) {
                            InterfaceC475250Idc next = it.next();
                            if (next instanceof SecuritySensitiveWordCheck) {
                                arrayList.add(next);
                            }
                        }
                        SecuritySensitiveWordCheck securitySensitiveWordCheck = (SecuritySensitiveWordCheck) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        if (securitySensitiveWordCheck != null && (jSONObject6 = policy.LJI) != null && (jSONObjectOptJSONObject = jSONObject6.optJSONObject("sensitive_word")) != null) {
                            securitySensitiveWordCheck.LIZIZ.updateSalt(jSONObjectOptJSONObject.optString("salt"), jSONObjectOptJSONObject.optString("user_id"));
                            if (jSONObjectOptJSONObject.optBoolean("force_update", false)) {
                                securitySensitiveWordCheck.LIZIZ.updateCorpus();
                            }
                        }
                    }
                    final C475230Ida c475230Ida = policy.LJII;
                    if (c475230Ida != null) {
                        String str9 = NetInfoCollector.LIZ;
                        HashSet<String> urls = c475230Ida.LIZ;
                        ValueCallback<String> valueCallback = new ValueCallback() { // from class: X.0Idj
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                String url = (String) obj;
                                SecurityImageTaskManager securityImageTaskManager = securityCheckServiceImpl.f;
                                Intrinsics.checkNotNullExpressionValue(url, "url");
                                MiniAppContext appContext = miniAppContext2;
                                EnumMap<Policy.ImgTask, Double> models = c475230Ida.LIZIZ;
                                securityImageTaskManager.getClass();
                                Intrinsics.checkNotNullParameter(appContext, "appContext");
                                Intrinsics.checkNotNullParameter(models, "models");
                                if (securityImageTaskManager.LIZ().LIZLLL) {
                                    if (securityImageTaskManager.LIZJ.containsKey(url)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("图片检测过了 ");
                                        sb3.append(url);
                                        BdpLogger.i("SecurityImageTaskManager", StringBuilderCache.release(sb3));
                                        return;
                                    }
                                    if (securityImageTaskManager.LIZJ.size() >= securityImageTaskManager.LIZ().LJFF) {
                                        BdpLogger.i("SecurityImageTaskManager", "超过检测上限");
                                        return;
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("检测模型：");
                                    sb4.append(models);
                                    BdpLogger.i("SecurityImageTaskManager", StringBuilderCache.release(sb4));
                                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    Chain<Object> chainCreate = Chain.Companion.create();
                                    chainCreate.runOnIO();
                                    Chain map = chainCreate.map(new ALambdaS180S1200000_11(objectRef, (Ref.ObjectRef<Bitmap>) securityImageTaskManager, (SecurityImageTaskManager) url, (String) 5)).nullJoin(new ALambdaS180S1200000_11(securityImageTaskManager, url, appContext, 6)).map(new ALambdaS180S1200000_11(objectRef, (Ref.ObjectRef<Bitmap>) securityImageTaskManager, (SecurityImageTaskManager) url, (String) 7)).asList(new ALambdaS587S0200000_11((EnumMap) models, (EnumMap<Policy.ImgTask, Double>) securityImageTaskManager, (SecurityImageTaskManager) 33)).eachJoin(new ALambdaS587S0200000_11(appContext, (MiniAppContext) objectRef, (Ref.ObjectRef<Bitmap>) 34)).map(new ALambdaS180S1200000_11(securityImageTaskManager, (SecurityImageTaskManager) objectRef, (Ref.ObjectRef<Bitmap>) url, (String) 8));
                                    final ALambdaS230S1100000_11 aLambdaS230S1100000_11 = new ALambdaS230S1100000_11(securityImageTaskManager, url, 5);
                                    map.catchJava(ErrorCodeEvent.class, new ICnCall() { // from class: X.0Ho6
                                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                                        public final Object call(Object param, Flow flow) {
                                            Function2 function2 = aLambdaS230S1100000_11;
                                            Intrinsics.checkNotNullExpressionValue(flow, "flow");
                                            Intrinsics.checkNotNullExpressionValue(param, "param");
                                            return function2.invoke(flow, param);
                                        }
                                    }).start();
                                }
                            }
                        };
                        Intrinsics.checkNotNullParameter(urls, "urls");
                        ReentrantReadWriteLock reentrantReadWriteLock = NetInfoCollector.LJII;
                        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                            for (int i3 = 0; i3 < readHoldCount; i3++) {
                                lock.unlock();
                            }
                        } else {
                            readHoldCount = 0;
                        }
                        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                        writeLock.lock();
                        try {
                            HashSet<String> hashSet2 = NetInfoCollector.LJFF;
                            hashSet2.clear();
                            hashSet2.addAll(urls);
                            NetInfoCollector.LJI = valueCallback;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("发布图片素材通缉令: ");
                            sb3.append(urls);
                            BdpLogger.i("NetInfoCollector", StringBuilderCache.release(sb3));
                            while (i2 < readHoldCount) {
                                lock.lock();
                                i2++;
                            }
                            writeLock.unlock();
                            C475450Idw c475450Idw = (C475450Idw) NetInfoCollector.LIZIZ.get((Object) NetInfoCollector.LIZ);
                            if (c475450Idw != null) {
                                NetInfoCollector.LIZIZ(c475450Idw);
                            }
                        } catch (Throwable th) {
                            while (i2 < readHoldCount) {
                                lock.lock();
                                i2++;
                            }
                            writeLock.unlock();
                            throw th;
                        }
                    }
                    JSONObject jSONObject7 = policy.LJFF;
                    if (jSONObject7 != null && (jSONArrayOptJSONArray = jSONObject7.optJSONArray("rules")) != null) {
                        FrodoRulesManager frodoRulesManager = FrodoRulesManager.INSTANCE;
                        String strOptString = jSONObject7.optString("scene_version");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(StrategyConstants.SCENE_VERSION)");
                        String strOptString2 = jSONObject7.optString("scene_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(StrategyConstants.SCENE_ID)");
                        String strOptString3 = jSONObject7.optString("workflow_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(StrategyConstants.WORKFLOW_ID)");
                        String strOptString4 = jSONObject7.optString("event_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "it.optString(StrategyConstants.EVENT_ID)");
                        frodoRulesManager.LIZLLL(strOptString, strOptString2, strOptString3, strOptString4, jSONArrayOptJSONArray, jSONObject7.optJSONArray("forbidden_versions"));
                    }
                }
            }
        };
        c475290Idg.getClass();
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("securityCheckApi");
        c475290Idg.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Ie1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C475280Idf> netResult;
                String quicUrl;
                String strLIZ;
                try {
                    quicUrl = getQuicUrl("securityCheckApi");
                    stageStartUp(reqInfoCollect, quicUrl, "/microapp/security/rules");
                    strLIZ = c475520Ie3.LIZ();
                } finally {
                    try {
                        stageFinish(reqInfoCollect, netResult, "");
                        r3.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (strLIZ == null) {
                    HashMap map = new HashMap();
                    Uri.Builder builderPath = Uri.parse(quicUrl).buildUpon().path("/microapp/security/rules");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("POST");
                    bdpRequest.setNeedAddCommonParam(true);
                    bdpRequest.setDyeTagType(Boolean.FALSE);
                    bdpRequest.addHeader("Content-Type", "application/json");
                    bdpRequest.setData(postJsonToBytes(c475520Ie3.LIZ.LIZ(), bdpRequest));
                    C475290Idg c475290Idg2 = c475290Idg;
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    c475290Idg2.getClass();
                    stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = doRequest("securityCheckApi", bdpRequest);
                    stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject6 = new JSONObject(bdpResponseDoRequest.getStringBody());
                        C475280Idf data = C475270Ide.LIZ(jSONObject6);
                        C475290Idg c475290Idg3 = c475290Idg;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        c475290Idg3.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(data, jSONObject6, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        C475290Idg c475290Idg4 = c475290Idg;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c475290Idg4.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    stageFinish(reqInfoCollect, netResult, "");
                    r3.onResult(netResult);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("API : securityCheckApi request param ");
                sb2.append(strLIZ);
                throw new ReqParamError(StringBuilderCache.release(sb2));
            }
        };
        BdpTask.Builder builderBuildTask = c475290Idg.buildTask("securityCheckApi");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
