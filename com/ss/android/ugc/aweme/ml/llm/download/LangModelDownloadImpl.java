package com.ss.android.ugc.aweme.ml.llm.download;

import X.C13B5;
import X.C13JS;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.llm.ab.SmartClientLLMConfig;
import com.ss.android.ugc.aweme.ml.llm.download.LangDownloadMetricUtil;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LangModelDownloadImpl implements LangResourceDownloadSpi {
    public static volatile LangModelDownloadImpl LJ;
    public final ConcurrentHashMap<String, DownloadTask> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Integer> LIZJ = new ConcurrentHashMap<>();
    public Context LIZLLL;

    public static LangModelDownloadImpl LJFF() {
        if (LJ == null) {
            synchronized (LangModelDownloadImpl.class) {
                if (LJ == null) {
                    LJ = new LangModelDownloadImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi
    public final boolean LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZIZ.containsKey(scene);
    }

    @Override // com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi
    public final void LIZJ(String scene) {
        Integer num;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Context context = this.LIZLLL;
        if (context != null && (num = this.LIZJ.get(scene)) != null) {
            int iIntValue = num.intValue();
            if (Downloader.getInstance(context).isDownloading(iIntValue)) {
                Downloader.getInstance(context).pause(iIntValue);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi
    public final void LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Context context = this.LIZLLL;
        if (context != null) {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C13JS.LIZJ(scene, absolutePath);
            try {
                if (C13JS.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C13JS.LIZ);
                    sb.append(C13JS.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(File.separator);
                        sb2.append(scene);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        FilesKt__UtilsKt.deleteRecursively(new File(strRelease2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("delete model file for ");
                        sb3.append(scene);
                        sb3.append(" path:");
                        sb3.append(strRelease2);
                        StringBuilderCache.release(sb3);
                    }
                }
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.llm.do.LangModelDownloadImpl", "cleanModelResource", "java/lang/SecurityException", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("删除目录时出现安全异常: ");
                sb4.append(e.getMessage());
                StringBuilderCache.release(sb4);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.llm.do.LangModelDownloadImpl", "cleanModelResource", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("删除目录时出现异常: ");
                sb5.append(e2.getMessage());
                StringBuilderCache.release(sb5);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi
    public final void LIZ(final String scene, SmartClientLLMConfig.SceneConfig sceneConfig) {
        String strRelease;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene.length() != 0 && !this.LIZIZ.containsKey(scene)) {
            Application application = ApplicationHolder.getApplication();
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C13JS.LIZ = absolutePath;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C13JS.LIZ);
                sb.append(C13JS.LIZIZ);
                new File(StringBuilderCache.release(sb)).mkdirs();
            } catch (SecurityException unused) {
            }
            if (C13JS.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C13JS.LIZ);
                sb2.append(C13JS.LIZIZ);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = null;
            }
            if (this.LIZLLL == null) {
                this.LIZLLL = application.getApplicationContext();
            }
            SmartClientLLMConfig.ResourceConfig resourceConfig = sceneConfig.getResourceConfig();
            if (resourceConfig == null) {
                return;
            }
            String modelName = resourceConfig.getModelName();
            final String str = "";
            if (modelName == null) {
                modelName = "";
            }
            if (C13JS.LIZLLL(scene, modelName)) {
                return;
            }
            String absolutePath2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            C13JS.LIZJ(scene, absolutePath2);
            if (application != null) {
                String modelName2 = resourceConfig.getModelName();
                if (modelName2 != null) {
                    str = modelName2;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(File.separator);
                sb3.append(scene);
                String strRelease2 = StringBuilderCache.release(sb3);
                resourceConfig.getModelSize();
                IDownloadListener iDownloadListener = new IDownloadListener(scene, str) { // from class: X.13Jm
                    public final String a;
                    public final String b;

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstStart(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstSuccess(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    @Deprecated(message = "Deprecated in Java")
                    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        String name;
                        StringBuilder sb4 = StringBuilderCache.get();
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        } else {
                            name = null;
                        }
                        sb4.append(name);
                        sb4.append(" scene:");
                        sb4.append(this.a);
                        sb4.append(" modelName:");
                        sb4.append(this.b);
                        sb4.append(" onCanceled");
                        StringBuilderCache.release(sb4);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        String name;
                        StringBuilder sb4 = StringBuilderCache.get();
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        } else {
                            name = null;
                        }
                        sb4.append(name);
                        sb4.append(" scene:");
                        sb4.append(this.a);
                        sb4.append(" modelName:");
                        sb4.append(this.b);
                        sb4.append(" onPause");
                        StringBuilderCache.release(sb4);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPrepare(DownloadInfo downloadInfo) {
                        String name;
                        StringBuilder sb4 = StringBuilderCache.get();
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        } else {
                            name = null;
                        }
                        sb4.append(name);
                        sb4.append(" scene:");
                        sb4.append(this.a);
                        sb4.append(" modelName:");
                        sb4.append(this.b);
                        sb4.append(" onPrepare");
                        StringBuilderCache.release(sb4);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        String name;
                        StringBuilder sb4 = StringBuilderCache.get();
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        } else {
                            name = null;
                        }
                        sb4.append(name);
                        sb4.append(" scene:");
                        sb4.append(this.a);
                        sb4.append(" modelName:");
                        sb4.append(this.b);
                        sb4.append(" onStart");
                        StringBuilderCache.release(sb4);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        Long lValueOf;
                        long jLongValue;
                        File fileLIZIZ = C13JS.LIZIZ(this.a, this.b);
                        String name = null;
                        if (fileLIZIZ != null) {
                            lValueOf = Long.valueOf(fileLIZIZ.length());
                        } else {
                            lValueOf = null;
                        }
                        Lazy lazy = LangDownloadMetricUtil.LIZ;
                        String modelName3 = this.b;
                        if (lValueOf != null) {
                            jLongValue = lValueOf.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        Intrinsics.checkNotNullParameter(modelName3, "modelName");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("event_llm_download_success", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("model", modelName3), TuplesKt.to("model_size", String.valueOf(jLongValue)), TuplesKt.to("storage_space", String.valueOf(DeviceInfo.getAvailableInternalStorageSize()))), "com.ss.android.ugc.aweme.ml.llm.download.LangDownloadMetricUtil", "com.ss.android.ugc.aweme.ml.llm.download.LangDownloadMetricUtil", "downloadSuccess", "(Ljava/lang/String;J)V", "0");
                        StringBuilder sb4 = StringBuilderCache.get();
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        }
                        sb4.append(name);
                        sb4.append(" scene:");
                        sb4.append(this.a);
                        sb4.append(" modelName:");
                        sb4.append(this.b);
                        sb4.append(" onSuccessed fileSize:");
                        sb4.append(lValueOf);
                        StringBuilderCache.release(sb4);
                    }

                    {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(str, "modelName");
                        this.a = scene;
                        this.b = str;
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        String name;
                        Lazy lazy = LangDownloadMetricUtil.LIZ;
                        LangDownloadMetricUtil.LIZ(false, this.b, "download on failed", 2, 32);
                        StringBuilder sb4 = StringBuilderCache.get();
                        if (downloadInfo != null) {
                            name = downloadInfo.getName();
                        } else {
                            name = null;
                        }
                        sb4.append(name);
                        sb4.append(" scene:");
                        sb4.append(this.a);
                        sb4.append(" modelName:");
                        sb4.append(this.b);
                        sb4.append(" onFailed");
                        StringBuilderCache.release(sb4);
                    }
                };
                ConcurrentHashMap<String, DownloadTask> concurrentHashMap = this.LIZIZ;
                DownloadTask downloadTaskWith = BaseDownloader.with(application);
                downloadTaskWith.url(resourceConfig.getModelUrl());
                downloadTaskWith.name(str);
                downloadTaskWith.savePath(strRelease2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("client_ai_lang_resource_manager_");
                sb4.append(str);
                downloadTaskWith.monitorScene(StringBuilderCache.release(sb4));
                downloadTaskWith.setCacheLifeTimeMax(604800L);
                downloadTaskWith.retryCount(2);
                downloadTaskWith.force(true);
                downloadTaskWith.autoSetHashCodeForSameTask(true);
                downloadTaskWith.subThreadListener(iDownloadListener);
                concurrentHashMap.put(scene, downloadTaskWith);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("init download task for ");
                sb5.append(scene);
                sb5.append(" path:");
                sb5.append(strRelease2);
                StringBuilderCache.release(sb5);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi
    public final void LJ(String scene, SmartClientLLMConfig.ResourceConfig resourceConfig) {
        Integer numValueOf;
        int i;
        String strRelease;
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        SmartClientLLMConfig.DownloadConfig downloadConfig = resourceConfig.getDownloadConfig();
        if (downloadConfig != null) {
            String modelName = resourceConfig.getModelName();
            if (modelName == null) {
                modelName = "";
            }
            String modelName2 = resourceConfig.getModelName();
            if (modelName2 == null) {
                modelName2 = "";
            }
            boolean zLIZLLL = C13JS.LIZLLL(scene, modelName2);
            if (modelName.length() == 0) {
                strRelease = "model name is empty";
                z = true;
                i = 0;
            } else {
                i = -1;
                strRelease = "";
                z = false;
            }
            if (zLIZLLL) {
                strRelease = "model is ready";
                i = 6;
                z = true;
            } else if (!z) {
                String str = C13B5.LIZ;
                if (!NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext())) {
                    strRelease = "network type is not wifi";
                    i = 3;
                    z = true;
                } else {
                    int iLIZIZ = C13B5.LIZIZ();
                    List<Integer> networkLevelCheck = downloadConfig.getNetworkLevelCheck();
                    if (networkLevelCheck == null || !networkLevelCheck.contains(Integer.valueOf(iLIZIZ))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("network type is ");
                        sb.append(iLIZIZ);
                        strRelease = StringBuilderCache.release(sb);
                        i = 1;
                        z = true;
                    }
                }
            }
            if (!z) {
                if (DeviceInfo.getAvailableInternalStorageSize() < downloadConfig.getStorageSize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("storage size is not enough(");
                    sb2.append(downloadConfig.getStorageSize());
                    sb2.append("K at least)");
                    strRelease = StringBuilderCache.release(sb2);
                    i = 4;
                } else if (DeviceInfo.LJIJ(ApplicationHolder.getApplication()) < downloadConfig.getMemorySize()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("memory size is not enough(");
                    sb3.append(downloadConfig.getMemorySize());
                    sb3.append("K at least)");
                    strRelease = StringBuilderCache.release(sb3);
                    i = 5;
                }
            }
            Lazy lazy = LangDownloadMetricUtil.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("block as ");
            sb4.append(strRelease);
            LangDownloadMetricUtil.LIZ(false, modelName, StringBuilderCache.release(sb4), i, 32);
            return;
        }
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApplicationHolder.getApplication()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        C13JS.LIZJ(scene, absolutePath);
        Context context = this.LIZLLL;
        if (context != null) {
            Integer num = this.LIZJ.get(scene);
            if (num != null) {
                if (Downloader.getInstance(context).getStatus(num.intValue()) == -2) {
                    Downloader.getInstance(context).resume(num.intValue());
                    return;
                }
                return;
            }
            DownloadTask downloadTask = this.LIZIZ.get(scene);
            if (downloadTask != null) {
                numValueOf = Integer.valueOf(downloadTask.download());
            } else {
                numValueOf = null;
            }
            Lazy lazy2 = LangDownloadMetricUtil.LIZ;
            String modelName3 = resourceConfig.getModelName();
            if (modelName3 == null) {
                modelName3 = "";
            }
            LangDownloadMetricUtil.LIZ(true, modelName3, "", 0, 48);
            if (numValueOf == null || this.LIZJ.containsKey(scene)) {
                return;
            }
            this.LIZJ.put(scene, numValueOf);
        }
    }
}
