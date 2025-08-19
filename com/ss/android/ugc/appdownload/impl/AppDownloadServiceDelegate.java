package com.ss.android.ugc.appdownload.impl;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.AbstractC19578111c0;
import X.C1122070fCE;
import X.C19578011bz;
import X.C19578811c7;
import X.C19765112Es;
import X.InterfaceC19579511cE;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.appdownload.impl.method.AbilityAppDownloadListener;
import com.ss.android.ugc.appdownload.impl.method.AbilityCancelDownloadAppMethod;
import com.ss.android.ugc.appdownload.impl.method.AbilityDownloadAppMethod;
import com.ss.android.ugc.appdownload.impl.method.AbilityGetDownloadAppListMethodIDL;
import com.ss.android.ugc.appdownload.impl.method.AbilityPauseDownloadAppMethod;
import com.ss.android.ugc.appdownload.impl.method.AbilityRestartDownloadAppMethod;
import com.ss.android.ugc.appdownload.impl.method.AbilityResumeDownloadAppMethod;
import com.ss.android.ugc.appdownload.impl.settings.DownloaderControllerConfig;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AppDownloadServiceDelegate implements IAppDownloadService {
    public static volatile AppDownloadServiceDelegate LIZJ;
    public Context LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(318));

    public static AppDownloadServiceDelegate LJIILIIL() {
        if (LIZJ == null) {
            synchronized (AppDownloadServiceDelegate.class) {
                if (LIZJ == null) {
                    LIZJ = new AppDownloadServiceDelegate();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final InterfaceC19579511cE LJIIJJI() {
        return (DownloadMonitorLogSender) this.LIZIZ.getValue();
    }

    public static IAppDownloadService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppDownloadService.class, false);
        if (serviceFromMap != null) {
            return (IAppDownloadService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final List<Class<? extends IDLXBridgeMethod>> provideIDLMethods() {
        return CollectionsKt__CollectionsKt.mutableListOf(AbilityDownloadAppMethod.class, AbilityPauseDownloadAppMethod.class, AbilityResumeDownloadAppMethod.class, AbilityCancelDownloadAppMethod.class, C1122070fCE.class, AbilityRestartDownloadAppMethod.class, AbilityGetDownloadAppListMethodIDL.class);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final IDownloadListener LJIIIIZZ(final AbilityAppDownloadListener abilityAppDownloadListener) {
        return new IDownloadListener() { // from class: X.11e0
            public Float a;

            public final void LIZ(DownloadInfo downloadInfo) {
                if (this.a == null && downloadInfo != null && downloadInfo.getExtra() != null) {
                    Float fLIZ = C1122090fCG.LIZ(downloadInfo);
                    if (fLIZ == null) {
                        fLIZ = Float.valueOf(-1.0f);
                    }
                    this.a = fLIZ;
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onCanceled(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                LIZ(downloadInfo);
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onFirstStart(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onFirstSuccess(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                LIZ(downloadInfo);
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onPrepare(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                LIZ(downloadInfo);
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onStart(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onSuccessed(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                Integer numValueOf2;
                Long lValueOf;
                LIZ(downloadInfo);
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                float fLIZ = C19590711e2.LIZ(downloadInfo);
                Long lValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                jSONObject.put("progress", (int) fLIZ);
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("status", numValueOf2);
                if (downloadInfo != null) {
                    lValueOf = Long.valueOf(downloadInfo.getCurBytes());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("current_bytes", lValueOf);
                if (downloadInfo != null) {
                    lValueOf2 = Long.valueOf(downloadInfo.getTotalBytes());
                }
                jSONObject.put("total_bytes", lValueOf2);
                Object[] objArr = new Object[1];
                Float f = this.a;
                if (f != null && f.floatValue() >= 0.0f) {
                    fLIZ = C19590611e1.LIZ(fLIZ, f.floatValue());
                }
                objArr[0] = Float.valueOf(fLIZ);
                String str = String.format("%.6f", Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                jSONObject.put("float_progress", str);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onPause(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) throws JSONException {
                Integer numValueOf;
                Integer numValueOf2;
                Long lValueOf;
                Long lValueOf2;
                long curBytes;
                long realDownloadTime;
                LIZ(downloadInfo);
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                float fLIZ = C19590711e2.LIZ(downloadInfo);
                Integer numValueOf3 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                } else {
                    numValueOf2 = null;
                }
                jSONObject.put("status", numValueOf2);
                jSONObject.put("progress", (int) fLIZ);
                if (downloadInfo != null) {
                    lValueOf = Long.valueOf(downloadInfo.getCurBytes());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("current_bytes", lValueOf);
                if (downloadInfo != null) {
                    lValueOf2 = Long.valueOf(downloadInfo.getTotalBytes());
                } else {
                    lValueOf2 = null;
                }
                jSONObject.put("total_bytes", lValueOf2);
                if (downloadInfo != null) {
                    long totalBytes = 1;
                    if (downloadInfo.getCurBytes() > 0) {
                        curBytes = downloadInfo.getCurBytes();
                    } else {
                        curBytes = 1;
                    }
                    if (downloadInfo.getRealDownloadTime() > 0) {
                        realDownloadTime = downloadInfo.getRealDownloadTime();
                    } else {
                        realDownloadTime = 1;
                    }
                    if (downloadInfo.getTotalBytes() - downloadInfo.getCurBytes() > 0) {
                        totalBytes = downloadInfo.getTotalBytes() - downloadInfo.getCurBytes();
                    }
                    int i = (int) ((totalBytes * realDownloadTime) / (curBytes * 1000));
                    if (i < 0) {
                        i = -1;
                    }
                    numValueOf3 = Integer.valueOf(i);
                }
                jSONObject.put("remain_time", numValueOf3);
                Object[] objArr = new Object[1];
                Float f = this.a;
                if (f != null && f.floatValue() >= 0.0f) {
                    fLIZ = C19590611e1.LIZ(fLIZ, f.floatValue());
                }
                objArr[0] = Float.valueOf(fLIZ);
                String str = String.format("%.6f", Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                jSONObject.put("float_progress", str);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onProgress(downloadInfo);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onFailed(downloadInfo, baseException);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onRetry(downloadInfo, baseException);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                Integer numValueOf;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                Integer numValueOf2 = null;
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("id", String.valueOf(numValueOf));
                if (downloadInfo != null) {
                    numValueOf2 = Integer.valueOf(downloadInfo.getStatus());
                }
                jSONObject.put("status", numValueOf2);
                EventCenter.enqueueEvent(new Event("ability_download_controller_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                IDownloadListener iDownloadListener = abilityAppDownloadListener;
                if (iDownloadListener != null) {
                    iDownloadListener.onRetryDelay(downloadInfo, baseException);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask getDownloadTask(int i) {
        return C19578811c7.LIZ().LIZ.get(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577611bv getPageLifeMonitor(int i) {
        getDownloadTask(i);
        return new AbstractC19577611bv() { // from class: X.11cD
        };
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        getDownloadTask(i);
        return new AbstractC19577011bp() { // from class: X.11cC
        };
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void startInstall(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        AppDownloader.startInstall(context, i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        return Downloader.getInstance(context).getDownloadInfo(i);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void pause(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Downloader.getInstance(context).pause(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void restart(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Downloader.getInstance(context).restart(i);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void resume(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Downloader.getInstance(context).resume(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void cancel(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Downloader.getInstance(context).cancel(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19578111c0 with(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        return LJFF(context, url);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final boolean LIZIZ(Map<String, String> map) {
        DownloaderControllerConfig downloaderControllerConfig = C19765112Es.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        DownloaderControllerConfig downloaderControllerConfig2 = C19765112Es.LIZ;
        DownloaderControllerConfig downloaderControllerConfig3 = (DownloaderControllerConfig) settingsManager.getValueSafely("downloader_controller_config", DownloaderControllerConfig.class, downloaderControllerConfig2);
        if (downloaderControllerConfig3 != null) {
            downloaderControllerConfig2 = downloaderControllerConfig3;
        }
        String url = downloaderControllerConfig2.getUrl();
        if (StringExtKt.isNotNullOrEmpty(url)) {
            Context context = this.LIZ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                smartRouteBuildRoute.withParam(entry.getKey(), entry.getValue());
            }
            smartRouteBuildRoute.open();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final AbstractC19578111c0 LJFF(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return new C19578011bz(context, url, null);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final void cancel(int i, boolean z) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Downloader.getInstance(context).cancel(i, z);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final int getDownloadId(String str, String str2) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        return Downloader.getInstance(context).getDownloadId(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19578111c0 with(String url, Object obj) {
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        return LIZLLL(context, obj, url);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        return Downloader.getInstance(context).getDownloadInfo(str, str2);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final AbstractC19578111c0 LIZLLL(Context context, Object obj, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return new C19578011bz(context, url, obj);
    }

    @Override // com.ss.android.ugc.appdownload.api.service.IAppDownloadService
    public final IAppDownloadEventListener LJII(final String url, final String savePath, final IAppDownloadEventListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new IAppDownloadEventListener(this, url, savePath, listener) { // from class: X.11dt
            public final String a;
            public final /* synthetic */ IAppDownloadEventListener b;

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final String getNotifyProcessName() {
                String notifyProcessName = this.b.getNotifyProcessName();
                Intrinsics.checkNotNullExpressionValue(notifyProcessName, "getNotifyProcessName(...)");
                return notifyProcessName;
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final boolean installIntercept(boolean z) {
                return this.b.installIntercept(z);
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
                this.b.onAppDownloadCancel(downloadInfo);
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstalled(Context context, String str) throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", this.a);
                jSONObject.put("pkg_name", str);
                jSONObject.put("status", "install_success");
                EventCenter.enqueueEvent(new Event("ability_install_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                this.b.onAppInstalled(context, str);
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public void onAppDownloadEvent(int i, String str, int i2, long j) {
                this.b.onAppDownloadEvent(i, str, i2, j);
            }

            {
                this.b = listener;
                Context context = this.LIZ;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                this.a = String.valueOf(Downloader.getInstance(context).getDownloadId(url, savePath));
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstallError(int i, String str, String str2, String str3) throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", this.a);
                jSONObject.put("pkg_name", str2);
                jSONObject.put("status", "install_error");
                EventCenter.enqueueEvent(new Event("ability_install_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                this.b.onAppInstallError(i, str, str2, str3);
            }
        };
    }
}
