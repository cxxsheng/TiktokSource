package com.bytedance.forest.chain.fetchers;

import X.C1530670ppG;
import X.C1530850ppY;
import X.C1531150pq2;
import X.C1531180pq5;
import X.InterfaceC1531170pq4;
import android.os.Handler;
import android.util.Pair;
import com.bytedance.forest.Forest;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.ResourceReporter;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class GeckoFetcher extends ResourceFetcher {
    public static final C1531180pq5 Companion = new Object() { // from class: X.0pq5
    };
    public static final String GECKO_SDK_INVOKE_ASYNC_TAG = "Forest";
    public static final String GECKO_SDK_INVOKE_SYNC_TAG = "Forest_Update";
    public static final String TAG = "GeckoFetcher";

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    /* renamed from: com.bytedance.forest.chain.fetchers.GeckoFetcher$fetchAsync$4, reason: invalid class name */
    public static final class AnonymousClass4 extends Lambda implements Function0<Unit> {
        public final /* synthetic */ String $accessKey;
        public final /* synthetic */ String $bundle;
        public final /* synthetic */ Function1 $callback;
        public final /* synthetic */ String $channel;
        public final /* synthetic */ GeckoConfig $loaderConfig;
        public final /* synthetic */ Request $request;
        public final /* synthetic */ Response $response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Response response, Function1 function1, Request request, String str, String str2, GeckoConfig geckoConfig, String str3) {
            super(0);
            this.$response = response;
            this.$callback = function1;
            this.$request = request;
            this.$accessKey = str;
            this.$channel = str2;
            this.$loaderConfig = geckoConfig;
            this.$bundle = str3;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            if (this.$response.isSucceed()) {
                this.$callback.invoke(this.$response);
                if (!this.$request.getDisableGeckoUpdate()) {
                    GeckoFetcher geckoFetcher = GeckoFetcher.this;
                    geckoFetcher.checkUpdate(geckoFetcher.getForest(), this.$accessKey, this.$channel, this.$request.getUseInteraction(), GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG, new AnonymousClass1());
                }
            } else if (this.$request.getDisableGeckoUpdate()) {
                C1530670ppG.LIZ(GeckoFetcher.this.getContext$forest_release().LJI, 6, GeckoFetcher.TAG, "disable gecko update and no file exists", true, null, "gecko_fetch_error", 16);
                this.$response.getErrorInfo().LIZJ(ErrorInfo.Type.Gecko, 6, "disable gecko update and no file exists");
                this.$callback.invoke(this.$response);
            } else if (this.$request.getWaitGeckoUpdate()) {
                GeckoFetcher.this.pullGeckoPackage(this.$request, this.$response, this.$callback, this.$loaderConfig);
            } else {
                this.$callback.invoke(this.$response);
            }
            return Unit.INSTANCE;
        }

        /* renamed from: com.bytedance.forest.chain.fetchers.GeckoFetcher$fetchAsync$4$1, reason: invalid class name */
        public static final class AnonymousClass1 implements InterfaceC1531170pq4 {
            public AnonymousClass1() {
            }

            @Override // X.InterfaceC1531170pq4
            public final void LIZ(Long l, String str) {
                GeckoFetcher.this.getContext$forest_release().LJI.LIZIZ(3, GeckoFetcher.TAG, false, null, "", new ALambdaS207S1100000_31(this, str, 5));
            }

            @Override // X.InterfaceC1531170pq4
            public final void onUpdateFailed(String str, Throwable th) {
                GeckoFetcher.this.getContext$forest_release().LJI.LIZIZ(6, GeckoFetcher.TAG, false, th, "", new ALambdaS207S1100000_31(this, str, 4));
            }
        }
    }

    public GeckoFetcher(Forest forest) {
        super(forest);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) throws InterruptedException {
        C1530670ppG.LIZ(getContext$forest_release().LJI, 3, TAG, "start to fetchSync from gecko", true, null, "gecko_total_start", 16);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        fetchAsync(request, response, new ALambdaS915S0100000_31(countDownLatch, 62));
        countDownLatch.await(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
    }

    /* renamed from: com.bytedance.forest.chain.fetchers.GeckoFetcher$pullGeckoPackage$1, reason: invalid class name */
    public static final class AnonymousClass1 implements InterfaceC1531170pq4 {
        public boolean LIZ;
        public final /* synthetic */ Request LIZJ;
        public final /* synthetic */ boolean LIZLLL;
        public final /* synthetic */ Response LJ;
        public final /* synthetic */ GeckoConfig LJFF;
        public final /* synthetic */ Function1 LJI;

        @Override // X.InterfaceC1531170pq4
        public final void LIZ(Long l, String str) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            GeckoFetcher.this.getContext$forest_release().LIZIZ(null, new String[]{"gecko_update_finish"});
            C1530670ppG c1530670ppG = GeckoFetcher.this.getContext$forest_release().LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download success with waitGeckoUpdate=");
            sb.append(this.LIZJ.getWaitGeckoUpdate());
            sb.append(" , channel=");
            sb.append(str);
            sb.append(",bundle=");
            sb.append(this.LIZJ.getGeckoModel().getBundle());
            C1530670ppG.LIZ(c1530670ppG, 3, GeckoFetcher.TAG, StringBuilderCache.release(sb), true, null, "gecko_update_finish", 16);
            if (this.LIZLLL) {
                C1530670ppG.LIZ(GeckoFetcher.this.getContext$forest_release().LJI, 3, GeckoFetcher.TAG, "success, skip callbacks when onlyLocal is true", false, null, null, 56);
            } else {
                GeckoFetcher.this.loadGeckoFile(this.LIZJ, this.LJ, false, l, this.LJFF, new ALambdaS862S0100000_31(this, 107));
            }
        }

        @Override // X.InterfaceC1531170pq4
        public final void onUpdateFailed(String str, Throwable th) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            GeckoFetcher.this.getContext$forest_release().LIZIZ(null, new String[]{"gecko_update_finish"});
            C1530670ppG c1530670ppG = GeckoFetcher.this.getContext$forest_release().LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download failed with waitGeckoUpdate=");
            sb.append(this.LIZJ.getWaitGeckoUpdate());
            sb.append(" ,channel = ");
            sb.append(str);
            sb.append(",bundle = ");
            sb.append(this.LIZJ.getGeckoModel().getBundle());
            sb.append(',');
            sb.append(th.getMessage());
            C1530670ppG.LIZ(c1530670ppG, 6, GeckoFetcher.TAG, StringBuilderCache.release(sb), true, null, "gecko_update_finish", 16);
            ErrorInfo errorInfo = this.LJ.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.Gecko;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CheckUpdate Failed:");
            sb2.append(th.getMessage());
            errorInfo.LIZJ(type, 5, StringBuilderCache.release(sb2));
            if (this.LIZLLL) {
                C1530670ppG.LIZ(GeckoFetcher.this.getContext$forest_release().LJI, 3, GeckoFetcher.TAG, "failed, skip callbacks when onlyLocal is true", false, null, null, 56);
            } else {
                GeckoFetcher.this.loadGeckoFile(this.LIZJ, this.LJ, false, null, this.LJFF, new ALambdaS862S0100000_31(this, 106));
            }
        }

        public AnonymousClass1(Request request, boolean z, Response response, GeckoConfig geckoConfig, Function1 function1) {
            this.LIZJ = request;
            this.LIZLLL = z;
            this.LJ = response;
            this.LJFF = geckoConfig;
            this.LJI = function1;
        }
    }

    private final boolean isPathTraversal(final String str, final String str2, final Response response) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "../", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "../", false, 2, (Object) null)) {
            return false;
        }
        C1530670ppG c1530670ppG = getContext$forest_release().LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("security check failed: gecko fetcher path traversal, channel = ");
        sb.append(str);
        sb.append(", bundle = ");
        sb.append(str2);
        C1530670ppG.LIZ(c1530670ppG, 6, TAG, StringBuilderCache.release(sb), true, null, null, 48);
        InternalReporter internalReporter = getContext$forest_release().LIZ;
        final C1530850ppY context$forest_release = getContext$forest_release();
        internalReporter.getClass();
        ((Handler) ThreadUtils.LIZJ.getValue()).post(new Runnable() { // from class: X.0ppb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("channel", str);
                jSONObject.put("bundle", str2);
                jSONObject.put("loader", GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG);
                jSONObject.put("mode", 2);
                ResourceReporter resourceReporter = ResourceReporter.INSTANCE;
                Response response2 = response;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                C1530850ppY c1530850ppY = context$forest_release;
                resourceReporter.getClass();
                ResourceReporter.LIZ(response2, "res_gecko_loader_secure", jSONObject, jSONObject2, jSONObject3, 0, c1530850ppY);
            }
        });
        return true;
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, Unit> function1) {
        getContext$forest_release().LIZIZ(null, new String[]{"gecko_total_start"});
        C1530670ppG.LIZ(getContext$forest_release().LJI, 3, TAG, "start to fetchAsync from gecko", true, null, "gecko_total_start", 16);
        final String channel = request.getGeckoModel().getChannel();
        final String bundle = request.getGeckoModel().getBundle();
        if (channel.length() != 0 && bundle.length() != 0) {
            String accessKey = request.getGeckoModel().getAccessKey();
            if (accessKey.length() == 0) {
                C1530670ppG.LIZ(getContext$forest_release().LJI, 4, TAG, "config accessKey not found, using default", true, null, "gecko_ak_empty_use_default", 16);
            }
            getContext$forest_release().LIZIZ(null, new String[]{"gecko_get_config_start"});
            final GeckoConfig geckoConfigLIZ = getForest().getConfig().LIZ(accessKey);
            getContext$forest_release().LIZIZ(null, new String[]{"gecko_get_config_finish"});
            if (geckoConfigLIZ == null) {
                response.getErrorInfo().LIZ = 4;
                ErrorInfo errorInfo = response.getErrorInfo();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not find offline root path for access key ");
                sb.append(accessKey);
                sb.append(". ");
                sb.append("Neither transmit related parameters of GeckoConfig in ForestConfig nor register access key to gecko sdk.");
                errorInfo.LJIIIIZZ = StringBuilderCache.release(sb);
                function1.invoke(response);
                return;
            }
            String accessKey2 = geckoConfigLIZ.getAccessKey();
            getContext$forest_release().LJI.LIZIZ(3, TAG, true, null, "gecko_config_get", new Function0<String>() { // from class: com.bytedance.forest.chain.fetchers.GeckoFetcher.fetchAsync.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("{ak:");
                    sb2.append(geckoConfigLIZ.getAccessKey());
                    sb2.append(", channel:");
                    sb2.append(channel);
                    sb2.append(", bundle=");
                    sb2.append(bundle);
                    sb2.append(", rootDir:");
                    sb2.append(geckoConfigLIZ.getOfflineDir());
                    sb2.append('}');
                    return StringBuilderCache.release(sb2);
                }
            });
            loadGeckoFile(request, response, true, null, geckoConfigLIZ, new AnonymousClass4(response, function1, request, accessKey2, channel, geckoConfigLIZ, bundle));
            return;
        }
        response.getErrorInfo().LIZJ(ErrorInfo.Type.Gecko, 3, "channel is empty for gecko");
        function1.invoke(response);
    }

    public final void pullGeckoPackage(Request request, Response response, Function1<? super Response, Unit> function1, GeckoConfig geckoConfig) {
        boolean onlyLocal = request.getOnlyLocal();
        if (onlyLocal) {
            response.getErrorInfo().LIZJ(ErrorInfo.Type.Gecko, 7, "gecko only local");
            function1.invoke(response);
        } else {
            request.setUseInteraction(true);
            getContext$forest_release().LIZIZ(null, new String[]{"gecko_update_start"});
            checkUpdate(getForest(), geckoConfig.getAccessKey(), request.getGeckoModel().getChannel(), request.getUseInteraction(), GECKO_SDK_INVOKE_SYNC_TAG, new AnonymousClass1(request, onlyLocal, response, geckoConfig, function1));
        }
    }

    private final OptionCheckUpdateParams buildChannelOptionParams(GeckoXAdapter geckoXAdapter, String str, boolean z, String str2, GeckoUpdateListener geckoUpdateListener) {
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setTag(str2);
        optionCheckUpdateParams.setRequestWhenHasLocalVersion(false);
        optionCheckUpdateParams.setCustomParam(geckoXAdapter.getCustomParams$forest_release(str));
        optionCheckUpdateParams.setListener(geckoUpdateListener);
        if (z) {
            optionCheckUpdateParams.setChannelUpdatePriority(3);
        }
        return optionCheckUpdateParams;
    }

    private final void geckoLoadOfflineFile(String str, String str2, Long l, Response response, GeckoConfig geckoConfig, Function1<? super C1531150pq2, Unit> function1) {
        getForest().getGeckoXAdapter().getGeckoResourceData(response, str, str2, l, geckoConfig, new ALambdaS254S0300000_31(this, geckoConfig, function1, 4));
    }

    public final void checkUpdate(Forest forest, final String str, final String str2, boolean z, String str3, final InterfaceC1531170pq4 interfaceC1531170pq4) {
        if (str2.length() == 0) {
            interfaceC1531170pq4.onUpdateFailed("", new Exception("update failed because channel is null"));
            return;
        }
        GeckoUpdateListener geckoUpdateListener = new GeckoUpdateListener() { // from class: com.bytedance.forest.chain.fetchers.GeckoFetcher$checkUpdate$updateListener$1
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                Long lValueOf;
                super.onLocalNewestVersion(localPackageModel);
                this.LIZ.getContext$forest_release().LJI.LIZIZ(6, GeckoXAdapter.TAG, false, null, "", new ALambdaS862S0100000_31(localPackageModel, 105));
                InterfaceC1531170pq4 interfaceC1531170pq42 = interfaceC1531170pq4;
                String str4 = str2;
                if (localPackageModel != null) {
                    localPackageModel.getChannelPath();
                    lValueOf = Long.valueOf(localPackageModel.getLatestVersion());
                } else {
                    lValueOf = null;
                }
                interfaceC1531170pq42.LIZ(lValueOf, str4);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                super.onUpdateFailed(updatePackage, th);
                InterfaceC1531170pq4 interfaceC1531170pq42 = interfaceC1531170pq4;
                String str4 = str2;
                if (th == null) {
                    th = new Throwable("geckox update failed", th);
                }
                interfaceC1531170pq42.onUpdateFailed(str4, th);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                Throwable th2 = th;
                this.LIZ.getContext$forest_release().LJI.LIZIZ(6, GeckoXAdapter.TAG, false, th2, "", new ALambdaS832S0100000_1(map, 63));
                InterfaceC1531170pq4 interfaceC1531170pq42 = interfaceC1531170pq4;
                String str4 = str2;
                if (th2 == null) {
                    th2 = new Throwable("geckox update failed", th2);
                }
                interfaceC1531170pq42.onUpdateFailed(str4, th2);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                List<UpdatePackage> list;
                List<Pair<String, Long>> list2;
                super.onCheckServerVersionSuccess(map, map2);
                this.LIZ.getContext$forest_release().LJI.LIZIZ(4, GeckoXAdapter.TAG, false, null, "", new ALambdaS526S0200000_1(map, map2, 10));
                if (map != null && (list2 = map.get(str)) != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((Pair) next).first, str2)) {
                            if (next != null) {
                                return;
                            }
                        }
                    }
                }
                if (map2 != null && (list = map2.get(str)) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((UpdatePackage) next2).getChannel(), str2)) {
                            if (next2 != null) {
                                return;
                            }
                        }
                    }
                }
                interfaceC1531170pq4.onUpdateFailed(str2, new Throwable("invalid channel"));
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                String channel;
                C1530670ppG c1530670ppG = this.LIZ.getContext$forest_release().LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateSuccess:channel:");
                if (updatePackage != null) {
                    channel = updatePackage.getChannel();
                } else {
                    channel = null;
                }
                sb.append(channel);
                sb.append(" version:");
                sb.append(j);
                C1530670ppG.LIZ(c1530670ppG, 4, GeckoXAdapter.TAG, StringBuilderCache.release(sb), false, null, null, 56);
                super.onUpdateSuccess(updatePackage, j);
                interfaceC1531170pq4.LIZ(Long.valueOf(j), str2);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckRequestIntercept(final int i, final Map<String, List<Pair<String, Long>>> map, Throwable th) {
                Throwable th2 = th;
                super.onCheckRequestIntercept(i, map, th2);
                this.LIZ.getContext$forest_release().LJI.LIZIZ(6, GeckoXAdapter.TAG, false, th2, "", new Function0<String>() { // from class: com.bytedance.forest.chain.fetchers.GeckoFetcher$checkUpdate$updateListener$1$onCheckRequestIntercept$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onCheckRequestIntercept:code:");
                        sb.append(i);
                        sb.append(" requestMap:");
                        sb.append(map);
                        return StringBuilderCache.release(sb);
                    }
                });
                InterfaceC1531170pq4 interfaceC1531170pq42 = interfaceC1531170pq4;
                String str4 = str2;
                if (th2 == null) {
                    th2 = new Throwable("geckox request intercept", th2);
                }
                interfaceC1531170pq42.onUpdateFailed(str4, th2);
            }
        };
        GeckoXAdapter geckoXAdapter = forest.getGeckoXAdapter();
        GeckoClient normalGeckoXClient$forest_release = geckoXAdapter.getNormalGeckoXClient$forest_release(str);
        if (normalGeckoXClient$forest_release != null) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CheckRequestBodyModel.TargetChannel(str2));
            map.put(str, arrayList);
            normalGeckoXClient$forest_release.checkUpdateMulti((String) null, map, buildChannelOptionParams(geckoXAdapter, str, z, str3, geckoUpdateListener));
            return;
        }
        interfaceC1531170pq4.onUpdateFailed(str2, new Throwable("GeckoXClient is null"));
    }

    public final void loadGeckoFile(final Request request, final Response response, final boolean z, final Long l, GeckoConfig geckoConfig, final Function0<Unit> function0) {
        final String accessKey = geckoConfig.getAccessKey();
        final String channel = request.getGeckoModel().getChannel();
        final String bundle = request.getGeckoModel().getBundle();
        if (isPathTraversal(channel, bundle, response)) {
            response.LJIILL(false);
            ErrorInfo errorInfo = response.getErrorInfo();
            ErrorInfo.Type type = ErrorInfo.Type.Gecko;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("security check failed: gecko fetcher path traversal, channel = ");
            sb.append(channel);
            sb.append(", bundle = ");
            sb.append(bundle);
            errorInfo.LIZJ(type, 8, StringBuilderCache.release(sb));
            function0.invoke();
            return;
        }
        getContext$forest_release().LIZIZ(null, new String[]{"gecko_start"});
        geckoLoadOfflineFile(channel, bundle, l, response, geckoConfig, new Function1<C1531150pq2, Unit>() { // from class: com.bytedance.forest.chain.fetchers.GeckoFetcher.loadGeckoFile.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:64:0x011c  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1531150pq2 r16) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 470
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.chain.fetchers.GeckoFetcher.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }
}
