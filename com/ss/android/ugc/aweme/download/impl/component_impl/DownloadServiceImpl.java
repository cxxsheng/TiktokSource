package com.ss.android.ugc.aweme.download.impl.component_impl;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.C1239540iFh;
import X.C19578511c4;
import X.C19578911c8;
import X.C19584611d3;
import X.InterfaceC19579511cE;
import X.InterfaceC19584711d4;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.ugc.appdownload.impl.settings.ABDownloadTaskManagerBugfix;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class DownloadServiceImpl implements IDownloadService {
    public static IDownloadConfigDepend LIZIZ;
    public static volatile DownloadServiceImpl LIZJ;
    public Context LIZ;

    public static DownloadServiceImpl LJIIL() {
        if (LIZJ == null) {
            synchronized (DownloadServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new DownloadServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final boolean LJ(int i) {
        DownloadInfo downloadInfo = getDownloadInfo(i);
        if (downloadInfo != null) {
            return downloadInfo.isDownloaded();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void cancel(int i) {
        Downloader.getInstance(this.LIZ).cancel(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(int i) {
        return Downloader.getInstance(this.LIZ).getDownloadInfo(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577611bv getPageLifeMonitor(int i) {
        getDownloadTask(i);
        return new AbstractC19577611bv() { // from class: X.11cB
        };
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        getDownloadTask(i);
        return new AbstractC19577011bp() { // from class: X.11cA
        };
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final boolean isDownloading(int i) {
        return Downloader.getInstance(this.LIZ).isDownloading(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void pause(int i) {
        Downloader.getInstance(this.LIZ).pause(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void restart(int i) {
        Downloader.getInstance(this.LIZ).restart(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void resume(int i) {
        Downloader.getInstance(this.LIZ).resume(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void cancelAll(List<Integer> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            cancel(it.next().intValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void pauseAll(List<Integer> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            pause(it.next().intValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void LIZ(final C1239540iFh sdkMonitorDepend) {
        Intrinsics.checkNotNullParameter(sdkMonitorDepend, "sdkMonitorDepend");
        try {
            C19584611d3 c19584611d3LIZ = C19584611d3.LIZ();
            InterfaceC19584711d4 interfaceC19584711d4 = new InterfaceC19584711d4() { // from class: X.0iFg
                @Override // X.InterfaceC19584711d4
                public final void LIZ() {
                    sdkMonitorDepend.getClass();
                }

                @Override // X.InterfaceC19584711d4
                public final String getAppVersionName() {
                    sdkMonitorDepend.getClass();
                    String bussinessVersionName = AppContextManager.INSTANCE.getBussinessVersionName();
                    if (bussinessVersionName == null) {
                        return "";
                    }
                    return bussinessVersionName;
                }

                @Override // X.InterfaceC19584711d4
                public final String getChannel() {
                    sdkMonitorDepend.getClass();
                    String channel = AppContextManager.INSTANCE.getChannel();
                    if (channel == null) {
                        return "";
                    }
                    return channel;
                }

                @Override // X.InterfaceC19584711d4
                public final Context getContext() {
                    sdkMonitorDepend.getClass();
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext);
                    return applicationContext;
                }

                @Override // X.InterfaceC19584711d4
                public final String getDeviceId() {
                    sdkMonitorDepend.getClass();
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    if (deviceId == null) {
                        return "";
                    }
                    return deviceId;
                }

                @Override // X.InterfaceC19584711d4
                public final long getUpdateVersionCode() {
                    sdkMonitorDepend.getClass();
                    return AppContextManager.INSTANCE.getUpdateVersionCode();
                }

                @Override // X.InterfaceC19584711d4
                public final String getAid() {
                    sdkMonitorDepend.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(AppContextManager.INSTANCE.getAppId());
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease == null) {
                        return "";
                    }
                    return strRelease;
                }

                @Override // X.InterfaceC19584711d4
                public final String getPackageName() {
                    sdkMonitorDepend.getClass();
                    String packageName = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
                    Intrinsics.checkNotNull(packageName);
                    return packageName;
                }
            };
            if (c19584611d3LIZ.LIZ == null) {
                c19584611d3LIZ.LIZ = interfaceC19584711d4;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.do.im.com92.dow53", "inslamo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask getDownloadTask(int i) {
        C19578911c8 c19578911c8LIZIZ = C19578911c8.LIZIZ();
        c19578911c8LIZIZ.getClass();
        if (((Boolean) ABDownloadTaskManagerBugfix.LIZ.getValue()).booleanValue()) {
            return (AbsDownloadTask) ((ConcurrentHashMap) c19578911c8LIZIZ.LIZIZ).get(Integer.valueOf(i));
        }
        return c19578911c8LIZIZ.LIZ.get(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask with(String str) {
        if (this.LIZ == null) {
            this.LIZ = AppContextManager.INSTANCE.getApplicationContext();
        }
        return new C19578511c4(this.LIZ, str);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final int getDownloadId(String str, String str2) {
        return Downloader.getInstance(this.LIZ).getDownloadId(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        return Downloader.getInstance(this.LIZ).getDownloadInfo(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask with(String str, Object obj) {
        if (this.LIZ == null) {
            this.LIZ = AppContextManager.INSTANCE.getApplicationContext();
        }
        return new C19578511c4(this.LIZ, str);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IDownloadService
    public final void LJI(Context context, InterfaceC19579511cE interfaceC19579511cE, DownloadConfigDepend downloadConfigDepend) {
        this.LIZ = context;
        LIZIZ = downloadConfigDepend;
    }
}
