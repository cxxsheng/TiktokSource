package com.bytedance.lynx.service.adapter.common.resource;

import O.O;
import X.C1530560pp5;
import X.C1534230pv0;
import X.InterfaceC1534310pv8;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxResourceServiceRequestOperation;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import com.lynx.tasm.service.LynxResourceServiceCallback;
import com.lynx.tasm.service.LynxResourceServiceRequestParams;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LynxResourceServiceAdapter implements InterfaceC1534310pv8 {
    public static File appFileDir;
    public static ForestConfig forestConfig;
    public static Forest forestLoader;
    public static HashMap<String, Forest> forestLoaderMap;
    public static LynxServiceConfig lynxServiceConfig;
    public static final LynxResourceServiceAdapter INSTANCE = new LynxResourceServiceAdapter();
    public static final ReentrantReadWriteLock loaderMapLock = new ReentrantReadWriteLock();

    private final boolean isForestInitial() {
        if (forestLoader != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1534310pv8
    public boolean isInitial() {
        if (lynxServiceConfig != null && forestConfig != null && forestLoaderMap != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1534310pv8
    public void initForest() {
        if (!isInitial()) {
            LLog.e("LynxResourceServiceAdapter", "Please initialize before call initForest.");
            return;
        }
        LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
        if (lynxServiceConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig2 = null;
        }
        Application application = lynxServiceConfig2.LIZ;
        ForestConfig forestConfig2 = forestConfig;
        Intrinsics.checkNotNull(forestConfig2);
        forestLoader = new Forest(application, forestConfig2);
    }

    private final ForestConfig initForestConfig() throws NumberFormatException {
        LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
        LynxServiceConfig lynxServiceConfig3 = null;
        if (lynxServiceConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig2 = null;
        }
        String str = lynxServiceConfig2.LIZJ;
        LynxServiceConfig lynxServiceConfig4 = lynxServiceConfig;
        if (lynxServiceConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig4 = null;
        }
        long j = Long.parseLong(lynxServiceConfig4.LIZLLL);
        LynxServiceConfig lynxServiceConfig5 = lynxServiceConfig;
        if (lynxServiceConfig5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig5 = null;
        }
        String str2 = lynxServiceConfig5.LJ;
        LynxServiceConfig lynxServiceConfig6 = lynxServiceConfig;
        if (lynxServiceConfig6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig6 = null;
        }
        String str3 = lynxServiceConfig6.LJI;
        LynxServiceConfig lynxServiceConfig7 = lynxServiceConfig;
        if (lynxServiceConfig7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            lynxServiceConfig7 = null;
        }
        GeckoConfig geckoConfig = new GeckoConfig(j, "", str, str2, str3, lynxServiceConfig7.LJII, true);
        LynxServiceConfig lynxServiceConfig8 = lynxServiceConfig;
        if (lynxServiceConfig8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
        } else {
            lynxServiceConfig3 = lynxServiceConfig8;
        }
        ForestConfig forestConfig2 = new ForestConfig(lynxServiceConfig3.LIZIZ, geckoConfig, null, 4, null);
        forestConfig2.setEnableNegotiation(true);
        return forestConfig2;
    }

    @Override // X.InterfaceC1534310pv8
    public String getPrefixAsGeckoCDN(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return GeckoXAdapter.Companion.getPrefixAsGeckoCDN(path);
    }

    @Override // X.InterfaceC1534310pv8
    public void initLynxResourceServiceAdapter(LynxServiceConfig lynxServiceConfig2) {
        Intrinsics.checkNotNullParameter(lynxServiceConfig2, "lynxServiceConfig");
        lynxServiceConfig = lynxServiceConfig2;
        forestConfig = initForestConfig();
        forestLoaderMap = new HashMap<>();
    }

    private final RequestParams createRequestParams(LynxResourceServiceRequestParams lynxResourceServiceRequestParams) {
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.LJJIFFI = Scene.valueOf(lynxResourceServiceRequestParams.getResourceScene().toString());
        requestParams.setEnableMemoryCache(lynxResourceServiceRequestParams.getEnableMemoryCache());
        Boolean enableRequestReuse = lynxResourceServiceRequestParams.getEnableRequestReuse();
        Intrinsics.checkNotNullExpressionValue(enableRequestReuse, "lynxResourceRequestParams.enableRequestReuse");
        requestParams.LJIILIIL = enableRequestReuse.booleanValue();
        return requestParams;
    }

    private final Forest getLoader(String str) {
        Forest forest = null;
        if (!isInitial()) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = loaderMapLock;
        reentrantReadWriteLock.readLock().lock();
        HashMap<String, Forest> map = forestLoaderMap;
        if (map != null) {
            forest = map.get(str);
        }
        reentrantReadWriteLock.readLock().unlock();
        return forest;
    }

    private final void setLoader(String str, Forest forest) {
        if (!isInitial()) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = loaderMapLock;
        reentrantReadWriteLock.writeLock().lock();
        HashMap<String, Forest> map = forestLoaderMap;
        if (map != null) {
            map.put(str, forest);
        }
        reentrantReadWriteLock.writeLock().unlock();
    }

    @Override // X.InterfaceC1534310pv8
    public void addResourceLoader(Object loader, String templateUrl) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        if (loader instanceof Forest) {
            setLoader(templateUrl, (Forest) loader);
        } else {
            LLog.e("LynxResourceServiceAdapter", "resourceLoader is not forest instance, add resource loader failed.");
        }
    }

    public void preload(String url, LynxResourceServiceRequestParams lynxResourceRequestParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxResourceRequestParams, "lynxResourceRequestParams");
        if (!isInitial()) {
            LLog.e("LynxResourceServiceAdapter", "Please initialize before call preload.");
            return;
        }
        if (!isForestInitial()) {
            initForest();
        }
        Forest forest = forestLoader;
        Intrinsics.checkNotNull(forest);
        forest.preload(url, createRequestParams(lynxResourceRequestParams));
    }

    @Override // X.InterfaceC1534310pv8
    public ILynxResourceServiceResponse fetchResourceSync(String url, LynxResourceServiceRequestParams lynxResourceRequestParams) {
        Forest loader;
        Response responseExecute;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxResourceRequestParams, "lynxResourceRequestParams");
        if (!isInitial()) {
            LLog.e("LynxResourceServiceAdapter", "Please initialize before call fetchResourceSync.");
            return null;
        }
        if (!isForestInitial()) {
            initForest();
        }
        String templateUrl = lynxResourceRequestParams.getTemplateUrl();
        if (templateUrl == null || (loader = INSTANCE.getLoader(templateUrl)) == null) {
            loader = forestLoader;
        }
        Intrinsics.checkNotNull(loader);
        RequestOperation requestOperationCreateSyncRequest = loader.createSyncRequest(url, createRequestParams(lynxResourceRequestParams));
        if (requestOperationCreateSyncRequest == null || (responseExecute = new C1534230pv0(requestOperationCreateSyncRequest).LIZ.execute()) == null) {
            return null;
        }
        return new C1530560pp5(responseExecute);
    }

    @Override // X.InterfaceC1534310pv8
    public ILynxResourceServiceRequestOperation fetchResourceAsync(String url, LynxResourceServiceRequestParams lynxResourceRequestParams, final LynxResourceServiceCallback callback) {
        Forest loader;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxResourceRequestParams, "lynxResourceRequestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isInitial()) {
            LLog.e("LynxResourceServiceAdapter", "Please initialize before call fetchResourceAsync.");
            return null;
        }
        if (!isForestInitial()) {
            initForest();
        }
        String templateUrl = lynxResourceRequestParams.getTemplateUrl();
        if (templateUrl == null || (loader = INSTANCE.getLoader(templateUrl)) == null) {
            loader = forestLoader;
        }
        Intrinsics.checkNotNull(loader);
        RequestOperation requestOperationFetchResourceAsync = loader.fetchResourceAsync(url, createRequestParams(lynxResourceRequestParams), new Function1<Response, Unit>() { // from class: com.bytedance.lynx.service.adapter.common.resource.LynxResourceServiceAdapter$fetchResourceAsync$requestOperation$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                Response it = response;
                Intrinsics.checkNotNullParameter(it, "it");
                callback.onResponse(new C1530560pp5(it));
                return Unit.INSTANCE;
            }
        });
        if (requestOperationFetchResourceAsync == null) {
            return null;
        }
        return new C1534230pv0(requestOperationFetchResourceAsync);
    }

    public String parseChannelBundleByPrefix(String url, String prefix, String accessKey) {
        File file;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        if (!isInitial()) {
            LLog.e("LynxResourceServiceAdapter", "Please initialize before call parseChannelBundleByPrefix.");
            return null;
        }
        GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(url, prefix);
        if (channelBundleByPrefix != null) {
            if (appFileDir == null) {
                LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
                if (lynxServiceConfig2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                    lynxServiceConfig2 = null;
                }
                appFileDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(lynxServiceConfig2.LIZ);
            }
            LynxServiceConfig lynxServiceConfig3 = lynxServiceConfig;
            if (lynxServiceConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                lynxServiceConfig3 = null;
            }
            String str = lynxServiceConfig3.LIZJ;
            try {
                file = new File(appFileDir, str);
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.se.ada.com.res2.LynxResourceServiceAdapter", "parseChannelBundleByPrefix", "java/lang/Exception", ProfileManager.VERSION);
                file = new File(str);
            }
            String channelPath = ResLoadUtils.getChannelPath(file, accessKey, channelBundleByPrefix.getChannel());
            new StringBuilder();
            String strC = O.C(channelPath, File.separator, StringsKt__StringsKt.removePrefix(channelBundleByPrefix.getBundle(), (CharSequence) "/"));
            if (new File(strC).exists()) {
                return strC;
            }
        }
        return null;
    }
}
