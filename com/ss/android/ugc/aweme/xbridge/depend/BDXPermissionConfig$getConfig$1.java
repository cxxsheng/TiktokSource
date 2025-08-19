package com.ss.android.ugc.aweme.xbridge.depend;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.ILocalStorage;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.crossplatform.CrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BDXPermissionConfig$getConfig$1 implements IPermissionConfigProvider {
    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final int provideCacheConfigPermissionCapacity() {
        return 128;
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final String provideRemoteConfigUrl() {
        return "https://jsb.snssdk.com/src/server/v2/package";
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final String provideAppVersion() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final ILocalStorage provideLocalStorage() {
        return new ILocalStorage() { // from class: X.0ilP
            public final Keva LIZ = Keva.getRepo("BDXBridge_Repo");

            public final Keva LIZ() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.auth.ILocalStorage
            public String read(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.LIZ.getString(key, null);
            }

            @Override // com.bytedance.sdk.xbridge.cn.auth.ILocalStorage
            public JSONObject readObject(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Keva keva = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(key);
                sb.append("-byte");
                byte[] bytes = keva.getBytes(StringBuilderCache.release(sb), new byte[0]);
                Intrinsics.checkNotNull(bytes);
                if (bytes.length == 0) {
                    return null;
                }
                return C284700Az3.LIZ(bytes);
            }

            @Override // com.bytedance.sdk.xbridge.cn.auth.ILocalStorage
            public void write(String key, String value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                this.LIZ.storeString(key, value);
            }

            @Override // com.bytedance.sdk.xbridge.cn.auth.ILocalStorage
            public void writeObject(String key, JSONObject value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                byte[] bArrLIZIZ = C284700Az3.LIZIZ(value);
                Intrinsics.checkNotNull(bArrLIZIZ);
                if (bArrLIZIZ.length != 0) {
                    Keva keva = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(key);
                    sb.append("-byte");
                    keva.storeBytes(StringBuilderCache.release(sb), bArrLIZIZ);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final String provideDeviceId() {
        String serverDeviceId = TeaAgent.getServerDeviceId();
        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
        return serverDeviceId;
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final String provideGeckoAccessKey() {
        String geckoAccessKey = CrossPlatformServiceImpl.LIZIZ().getGeckoAccessKey();
        Intrinsics.checkNotNullExpressionValue(geckoAccessKey, "getGeckoAccessKey(...)");
        return geckoAccessKey;
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final List<String> provideNamespaces() {
        LinkedList linkedList = new LinkedList();
        linkedList.add("webcast");
        return linkedList;
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final Executor provideWorkerExecutor() {
        ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
        Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
        return defaultExecutor;
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final int provideAppId() {
        try {
            return AppContextManager.INSTANCE.getAppId();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.BDXPermissionConfig$getConfig$1", "provideAppId", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final String provideBuiltInPermissionConfig() throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDXPermissionConfig");
        sb.append(": provideBuiltInPermissionConfig");
        XBridge.LIZ(StringBuilderCache.release(sb));
        try {
            StringBuilder sb2 = new StringBuilder();
            InputStream inputStreamOpen = AppContextManager.INSTANCE.getApplicationContext().getAssets().open("jsb_whitelist.zip");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpen);
            if (zipInputStream.getNextEntry() != null) {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = zipInputStream.read(bArr, 0, 1024);
                    if (i < 0) {
                        break;
                    }
                    sb2.append(new String(bArr, 0, i, Charsets.UTF_8));
                }
            }
            zipInputStream.close();
            String string = sb2.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.BDXPermissionConfig$getConfig$1", "provideBuiltInPermissionConfig", "java/io/IOException", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final void doRequestRemoteConfigAsync(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDXPermissionConfig");
        sb.append(": trigger requestRemoteConfigAsync");
        XBridge.LIZ(StringBuilderCache.release(sb));
        Executor bDXPermissionRequestExecutor = PerfServiceImpl.LIZ().getBDXPermissionRequestExecutor();
        if (bDXPermissionRequestExecutor != null) {
            bDXPermissionRequestExecutor.execute(runnable);
        } else {
            ThreadMethodProxy.start(new TransmitThread(runnable));
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider
    public final String doPost(String str, Map<String, String> map, String str2, byte[] bArr) {
        SsResponse<String> ssResponseExecute;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("Content-Type", str2);
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.xbridge.depend.BDXPermissionConfig$getConfig$1$doPost$newHeader$1$netTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        linkedHashMap.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
        try {
            Call<String> callDoPost = ((BridgePermissionAPI) RetrofitUtils.createSsService(str, BridgePermissionAPI.class)).doPost(str, linkedHashMap, new TypedByteArray(str2, bArr, new String[0]));
            if (callDoPost != null && (ssResponseExecute = callDoPost.execute()) != null) {
                return ssResponseExecute.body();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.BDXPermissionConfig$getConfig$1", "dopo", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
