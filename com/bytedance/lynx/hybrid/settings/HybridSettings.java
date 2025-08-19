package com.bytedance.lynx.hybrid.settings;

import X.AbstractC2306191F8s;
import X.C1562830qf8;
import X.C1564480qhn;
import X.C1F95;
import X.C1F96;
import X.C1F97;
import X.C2306141F8n;
import X.C2306241F8x;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.settings.HybridSettings;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class HybridSettings {
    public static final HybridSettings INSTANCE = new HybridSettings();
    public static final C2306241F8x hybridSettings;
    public static final ConcurrentHashMap<String, C1F95> settingsMap;

    public final void fetchOnce() {
        C2306241F8x.LIZIZ(hybridSettings, false, 3);
    }

    public final void startFetch() {
        C2306241F8x c2306241F8x = hybridSettings;
        if (!c2306241F8x.LJI) {
            c2306241F8x.LJI = true;
            c2306241F8x.LIZ(0L);
        }
    }

    static {
        C2306241F8x c2306241F8x;
        ConcurrentHashMap<String, WeakReference<C2306241F8x>> concurrentHashMap = C2306241F8x.LJIILJJIL;
        WeakReference<C2306241F8x> weakReference = concurrentHashMap.get("SparkContainerSpace");
        if (weakReference == null || (c2306241F8x = weakReference.get()) == null) {
            synchronized (concurrentHashMap) {
                WeakReference<C2306241F8x> weakReference2 = concurrentHashMap.get("SparkContainerSpace");
                if (weakReference2 == null || (c2306241F8x = weakReference2.get()) == null) {
                    c2306241F8x = new C2306241F8x();
                    concurrentHashMap.put("SparkContainerSpace", new WeakReference<>(c2306241F8x));
                }
            }
        }
        hybridSettings = c2306241F8x;
        settingsMap = new ConcurrentHashMap<>();
        c2306241F8x.LJFF.add(new C1F96() { // from class: X.1F8w
            @Override // X.C1F96
            public final void LIZ(String str) {
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.E, "hybrid settings fetch failed", "Hybrid Settings");
                HybridSettings hybridSettings2 = HybridSettings.INSTANCE;
                Iterator it = HybridSettings.settingsMap.entrySet().iterator();
                while (it.hasNext()) {
                    C1F96 c1f96 = ((C1F95) ((Map.Entry) it.next()).getValue()).LIZ;
                    if (c1f96 != null) {
                        c1f96.LIZ(str);
                    }
                }
            }

            @Override // X.C1F96
            public final void LIZIZ(JSONObject jSONObject) {
                HybridSettings hybridSettings2 = HybridSettings.INSTANCE;
                for (Map.Entry entry : HybridSettings.settingsMap.entrySet()) {
                    HybridSettings hybridSettings3 = HybridSettings.INSTANCE;
                    Object key = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                    Pair<JSONObject, String> pairExtractConfig = hybridSettings3.extractConfig(jSONObject, (String) key);
                    C1F96 c1f96 = ((C1F95) entry.getValue()).LIZ;
                    if (c1f96 != null) {
                        JSONObject first = pairExtractConfig.getFirst();
                        pairExtractConfig.getSecond();
                        c1f96.LIZIZ(first);
                    }
                    synchronized (this) {
                        ((C1F95) entry.getValue()).LIZIZ = pairExtractConfig.getFirst();
                    }
                }
            }

            @Override // X.C1F96
            public final void LIZJ(String str, JSONObject jSONObject) {
                HybridSettings hybridSettings2 = HybridSettings.INSTANCE;
                for (Map.Entry entry : HybridSettings.settingsMap.entrySet()) {
                    if (jSONObject != null && str != null) {
                        HybridSettings hybridSettings3 = HybridSettings.INSTANCE;
                        Object key = entry.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                        Pair<JSONObject, String> pairExtractConfig = hybridSettings3.extractConfig(jSONObject, (String) key);
                        C1F96 c1f96 = ((C1F95) entry.getValue()).LIZ;
                        if (c1f96 != null) {
                            c1f96.LIZJ(pairExtractConfig.getSecond(), pairExtractConfig.getFirst());
                        }
                        synchronized (this) {
                            ((C1F95) entry.getValue()).LIZIZ = pairExtractConfig.getFirst();
                        }
                    } else {
                        C1F96 c1f962 = ((C1F95) entry.getValue()).LIZ;
                        if (c1f962 != null) {
                            c1f962.LIZJ(null, null);
                            return;
                        }
                        return;
                    }
                }
            }
        });
    }

    public final JSONObject getConfig(String str) {
        C1F95 c1f95 = settingsMap.get(str);
        JSONObject jSONObjectLIZ = null;
        if (c1f95 != null) {
            synchronized (INSTANCE) {
                JSONObject jSONObject = c1f95.LIZIZ;
                if (jSONObject != null) {
                    jSONObjectLIZ = jSONObject;
                } else {
                    AbstractC2306191F8s abstractC2306191F8s = hybridSettings.LIZ;
                    if (abstractC2306191F8s == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsData");
                    }
                    JSONObject jSONObjectLIZ2 = abstractC2306191F8s.LIZ();
                    if (jSONObjectLIZ2 != null) {
                        jSONObjectLIZ = C1564480qhn.LIZ(str, jSONObjectLIZ2);
                    }
                }
                c1f95.LIZIZ = jSONObjectLIZ;
            }
            return jSONObjectLIZ;
        }
        AbstractC2306191F8s abstractC2306191F8s2 = hybridSettings.LIZ;
        if (abstractC2306191F8s2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsData");
        }
        JSONObject jSONObjectLIZ3 = abstractC2306191F8s2.LIZ();
        if (jSONObjectLIZ3 == null) {
            return null;
        }
        return C1564480qhn.LIZ(str, jSONObjectLIZ3);
    }

    public final void registerSettings(String str, C1F96 c1f96) {
        settingsMap.putIfAbsent(str, new C1F95(c1f96));
    }

    public final Pair<JSONObject, String> extractConfig(JSONObject jSONObject, String str) {
        Object objCreateFailure;
        JSONObject jSONObjectLIZ = C1564480qhn.LIZ(str, jSONObject);
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
            objCreateFailure = "";
        } else {
            try {
                objCreateFailure = JSONObjectProtectorUtils.getString(jSONObject, str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.HybridSettings", "extractConfig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                Intrinsics.checkExpressionValueIsNotNull(objCreateFailure, "result.toString()");
            }
        }
        return new Pair<>(jSONObjectLIZ, objCreateFailure);
    }

    public final void init(SettingsConfig settingsConfig, AbstractC2306191F8s abstractC2306191F8s, C1F97 c1f97) {
        String str;
        ConcurrentHashMap<String, WeakReference<AbstractC2306191F8s>> concurrentHashMap;
        WeakReference<AbstractC2306191F8s> weakReference;
        C2306241F8x c2306241F8x = hybridSettings;
        HybridEnvironment.LJI.getClass();
        Application applicationLIZ = C1562830qf8.LIZ().LIZ();
        if (!c2306241F8x.LJIIIIZZ) {
            c2306241F8x.LJIIIIZZ = true;
            if (settingsConfig == null) {
                settingsConfig = c2306241F8x.LIZJ;
            }
            c2306241F8x.LIZJ = settingsConfig;
            if (abstractC2306191F8s == null && ((weakReference = (concurrentHashMap = AbstractC2306191F8s.LIZJ).get((str = c2306241F8x.LJIIL))) == null || (abstractC2306191F8s = weakReference.get()) == null)) {
                synchronized (concurrentHashMap) {
                    WeakReference<AbstractC2306191F8s> weakReference2 = concurrentHashMap.get(str);
                    if (weakReference2 == null || (abstractC2306191F8s = weakReference2.get()) == null) {
                        abstractC2306191F8s = new C2306141F8n(str);
                        concurrentHashMap.put(str, new WeakReference<>(abstractC2306191F8s));
                    }
                }
            }
            c2306241F8x.LIZ = abstractC2306191F8s;
            abstractC2306191F8s.LIZ = c2306241F8x.LJIIJJI;
            abstractC2306191F8s.LIZJ();
            if (c1f97 == null) {
                c1f97 = new C1F97() { // from class: X.0qer
                    public static String LIZ;

                    @Override // X.C1F97
                    public final void init(Context context) {
                        StringBuilder sb = StringBuilderCache.get();
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
                        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
                        sb.append("/");
                        sb.append("hybrid_settings_downloader");
                        LIZ = StringBuilderCache.release(sb);
                    }

                    @Override // X.C1F97
                    public final void LIZ(String str2, final C2306211F8u c2306211F8u) throws NoSuchAlgorithmException {
                        String strLIZ = C0HGF.LIZ(str2);
                        if (strLIZ != null) {
                            String str3 = LIZ;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("downloaderDir");
                            }
                            final File file = new File(str3, strLIZ);
                            AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0qet
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onCanceled(DownloadInfo downloadInfo) {
                                    super.onCanceled(downloadInfo);
                                    InterfaceC1563520qgF interfaceC1563520qgF = c2306211F8u;
                                    if (interfaceC1563520qgF != null) {
                                        interfaceC1563520qgF.LIZ("canceled");
                                    }
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) throws IOException {
                                    super.onSuccessed(downloadInfo);
                                    if (file.exists() && file.isFile()) {
                                        StringBuilder sb = new StringBuilder();
                                        FileReader fileReader = null;
                                        try {
                                            FileReader fileReader2 = new FileReader(file);
                                            try {
                                                for (int i = fileReader2.read(); i != -1; i = fileReader2.read()) {
                                                    sb.append((char) i);
                                                }
                                                fileReader2.close();
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                                String string = sb.toString();
                                                Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
                                                InterfaceC1563520qgF interfaceC1563520qgF = c2306211F8u;
                                                if (interfaceC1563520qgF != null) {
                                                    interfaceC1563520qgF.LIZIZ(string);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                fileReader = fileReader2;
                                                try {
                                                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.DownloadFetcher$fetch$downloadListener$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                                                    InterfaceC1563520qgF interfaceC1563520qgF2 = c2306211F8u;
                                                    if (interfaceC1563520qgF2 != null) {
                                                        String message = th.getMessage();
                                                        if (message == null) {
                                                            message = "read content error";
                                                        }
                                                        interfaceC1563520qgF2.LIZ(message);
                                                    }
                                                } finally {
                                                    if (fileReader != null) {
                                                        fileReader.close();
                                                    }
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } else {
                                        InterfaceC1563520qgF interfaceC1563520qgF3 = c2306211F8u;
                                        if (interfaceC1563520qgF3 != null) {
                                            interfaceC1563520qgF3.LIZ("download succeeded but file not exists");
                                        }
                                    }
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                    String errorMessage;
                                    super.onFailed(downloadInfo, baseException);
                                    InterfaceC1563520qgF interfaceC1563520qgF = c2306211F8u;
                                    if (interfaceC1563520qgF != null) {
                                        if (baseException == null || (errorMessage = baseException.getErrorMessage()) == null) {
                                            errorMessage = "download failed";
                                        }
                                        interfaceC1563520qgF.LIZ(errorMessage);
                                    }
                                }
                            };
                            HybridEnvironment.LJI.getClass();
                            DownloadTask downloadTaskWith = BaseDownloader.with(C1562830qf8.LIZ().LIZ());
                            downloadTaskWith.url(str2);
                            downloadTaskWith.name(strLIZ);
                            String str4 = LIZ;
                            if (str4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("downloaderDir");
                            }
                            downloadTaskWith.savePath(str4);
                            downloadTaskWith.addListenerToSameTask(true);
                            downloadTaskWith.deleteCacheIfCheckFailed(true);
                            downloadTaskWith.retryCount(2);
                            downloadTaskWith.autoSetHashCodeForSameTask(true);
                            downloadTaskWith.ttnetProtectTimeout(20000L);
                            downloadTaskWith.subThreadListener(absDownloadListener);
                            downloadTaskWith.setCacheLifeTimeMax(1209600L);
                            downloadTaskWith.monitorScene("HybridKit");
                            downloadTaskWith.download();
                        }
                    }
                };
            }
            c2306241F8x.LIZIZ = c1f97;
            c1f97.init(applicationLIZ);
            c2306241F8x.LJIIIZ = true;
        }
        registerSettings("templateResData_denyList", new C1F96() { // from class: X.0qgg
            @Override // X.C1F96
            public final void LIZ(String str2) {
            }

            @Override // X.C1F96
            public final void LIZJ(String str2, JSONObject jSONObject) {
            }

            @Override // X.C1F96
            public final void LIZIZ(JSONObject jSONObject) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "denyList");
                Intrinsics.checkExpressionValueIsNotNull(jSONArray, "config.getJSONArray(\"denyList\")");
                C1562430qeU.LIZ = jSONArray;
            }
        });
    }

    public static /* synthetic */ void registerSettings$default(HybridSettings hybridSettings2, String str, C1F96 c1f96, int i, Object obj) {
        if ((i & 2) != 0) {
            c1f96 = null;
        }
        hybridSettings2.registerSettings(str, c1f96);
    }

    public static /* synthetic */ void init$default(HybridSettings hybridSettings2, SettingsConfig settingsConfig, AbstractC2306191F8s abstractC2306191F8s, C1F97 c1f97, int i, Object obj) {
        if ((i & 1) != 0) {
            settingsConfig = null;
        }
        if ((i & 2) != 0) {
            abstractC2306191F8s = null;
        }
        if ((i & 4) != 0) {
            c1f97 = null;
        }
        hybridSettings2.init(settingsConfig, abstractC2306191F8s, c1f97);
    }
}
