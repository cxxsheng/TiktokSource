package com.module.effect_resource_downloader;

import X.C1278840jH5;
import X.C12MT;
import X.RunnableC2317421Fgf;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.algorithm.AlgorithmModelManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class EffectResourceDownloader {
    public static EffectResourceDownloader INST;
    public AlgorithmModelManager mAlgorithmModelManager;
    public Context mContext;
    public DownloadableModelSupport mDownloadableModelSupport;
    public File mEffectDirectory;
    public EffectManager mEffectManager;

    private native String getSDKVersion();

    public static EffectResourceDownloader getInstance() {
        return INST;
    }

    public long createNativeResourceFinder() {
        return AlgorithmResourceManager.getInstance().getResourceFinder().getNativeResourceFinder();
    }

    public AlgorithmModelResourceFinder createResourceFinder() {
        return AlgorithmResourceManager.getInstance().getResourceFinder();
    }

    public String cacheDirectory() {
        File file = new File(this.mEffectDirectory, "miniapp_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private void initEffectManager() {
        EffectConfiguration.Builder builder = new EffectConfiguration.Builder();
        builder.region("cn");
        builder.effectDir(this.mEffectDirectory);
        builder.accessKey("142710f02c3a11e8b42429f14557854a");
        builder.channel("online");
        builder.sdkVersion(getSDKVersion());
        builder.appVersion("17.1.0");
        builder.platform("android");
        builder.deviceType(Build.MODEL);
        builder.deviceId("31426589");
        builder.JsonConverter(new C1278840jH5());
        builder.effectNetWorker(new C12MT());
        builder.hosts(Arrays.asList((Object[]) new Host[]{new Host("https://effect.snssdk.com")}.clone()));
        builder.context(this.mContext);
        builder.retryCount(3);
        builder.effectFetcher(this.mDownloadableModelSupport.getEffectFetcher());
        EffectConfiguration effectConfigurationBuild = builder.build();
        EffectManager effectManager = new EffectManager();
        this.mEffectManager = effectManager;
        effectManager.init(effectConfigurationBuild);
    }

    private void initAlgorithmModelManager() {
        if (!AlgorithmModelManager.isInitialized()) {
            DownloadableModelConfig.Builder builder = new DownloadableModelConfig.Builder();
            builder.setAssetManager(this.mContext.getAssets());
            builder.setJsonConverter(new C1278840jH5());
            builder.setAppId("1128");
            builder.setAccessKey("142710f02c3a11e8b42429f14557854a");
            builder.setDeviceType(Build.MODEL);
            builder.setHosts(Arrays.asList((Object[]) new Host[]{new Host("https://effect.snssdk.com")}.clone()));
            builder.setSdkVersion(getSDKVersion());
            builder.setWorkspace(String.valueOf(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext), "model")));
            builder.setEffectNetWorker(new C12MT());
            builder.setExecutor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1));
            builder.setContext(this.mContext);
            builder.setModelFileEnv(DownloadableModelConfig.ModelFileEnv.TEST);
            AlgorithmModelManager.initialize(builder.build());
        }
        this.mAlgorithmModelManager = AlgorithmModelManager.getInstance();
    }

    private void initDownloadModelSupport() {
        if (!DownloadableModelSupport.isInitialized()) {
            DownloadableModelConfig.Builder builder = new DownloadableModelConfig.Builder();
            builder.setAssetManager(this.mContext.getAssets());
            builder.setJsonConverter(new C1278840jH5());
            builder.setAppId("1128");
            builder.setAccessKey("142710f02c3a11e8b42429f14557854a");
            builder.setDeviceType(Build.MODEL);
            builder.setHosts(Arrays.asList((Object[]) new Host[]{new Host("https://effect.snssdk.com")}.clone()));
            builder.setSdkVersion(getSDKVersion());
            builder.setWorkspace(String.valueOf(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext), "model")));
            builder.setEffectNetWorker(new C12MT());
            builder.setExecutor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1));
            builder.setContext(this.mContext);
            builder.setModelFileEnv(DownloadableModelConfig.ModelFileEnv.TEST);
            DownloadableModelSupport.initialize(builder.build());
        }
        this.mDownloadableModelSupport = DownloadableModelSupport.getInstance();
    }

    public EffectResourceDownloader(Context context) {
        this.mContext = context;
        this.mEffectDirectory = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext), "effect");
        initDownloadModelSupport();
        initAlgorithmModelManager();
        initEffectManager();
    }

    public static void init(Context context) {
        synchronized (EffectResourceDownloader.class) {
            if (INST == null) {
                INST = new EffectResourceDownloader(context);
            }
        }
    }

    public void downloadSticker(String str, final DownloadCallback downloadCallback) {
        new ArrayList().add(str);
        this.mEffectManager.fetchEffect(str, new IFetchEffectListener() { // from class: X.1Fgp
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                downloadCallback.onSuccess(effect.getUnzipPath());
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult exceptionResult) {
                downloadCallback.onFail(exceptionResult.getErrorCode(), exceptionResult.getMsg());
            }
        });
    }

    public void downloadModel(String[] strArr, String str, DownloadCallback downloadCallback) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, next);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                }
                map.put(next, arrayList);
            }
        } catch (Exception unused) {
        }
        ThreadMethodProxy.start(new TransmitThread(new RunnableC2317421Fgf(this, strArr, map, downloadCallback)));
    }
}
