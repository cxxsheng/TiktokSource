package com.ss.cast.source;

import O.O;
import X.C2212051Bb6;
import X.C2212081Bb9;
import X.C2212121BbD;
import X.C2212221BbN;
import X.C2212261BbR;
import X.C2212281BbT;
import X.C2212321BbX;
import X.C2212341BbZ;
import X.C2212471Bbm;
import Y.ARunnableS383S0100000_47;
import android.content.Context;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.DeviceInfoManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.MainThreadExecutor;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.common.api.IAppCommonDataListener;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.api.IHttpNetWork;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.IMonitor;
import com.byted.cast.common.api.IPlayerListener;
import com.byted.cast.common.api.IRegisterResultListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.api.ISurfaceListener;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.api.inner.ConnectCode;
import com.byted.cast.common.api.inner.ErrorCodeUtils;
import com.byted.cast.common.async.ConcurrentSubject;
import com.byted.cast.common.async.Observer;
import com.byted.cast.common.auth.ICastAuth;
import com.byted.cast.common.bean.BytecastBrowseType;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DeviceOfflineDetectSettings;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.ConfigManager;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.network.NetworkManager;
import com.byted.cast.common.source.IClient;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.common.utils.ServiceInfoUtils;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.cast.source.ByteCastSourceImpl;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ByteCastSourceImpl implements ICastSource {
    public static boolean LJJJLL;
    public final ConfigManager LIZ;
    public final CastLogger LIZIZ;
    public final CastMonitor LIZJ;
    public final SourceMonitor LIZLLL;
    public final TeaEventTrack LJ;
    public ICastSource LJFF;
    public ICastSource LJI;
    public ICastSource LJII;
    public ICastSource LJIIIIZZ;
    public final ICastSource LJIIIZ;
    public ICastSource LJIIJ;
    public ICastSource LJIIJJI;
    public ICastSource LJIIL;
    public ICastSource LJIILIIL;
    public ICastSource LJIILJJIL;
    public final IClient LJIILL;
    public final C2212221BbN LJIILLIIL;
    public C2212121BbD LJIJJLI;
    public ICastAuth LJJ;
    public boolean LJJII;
    public final DeviceInfoManager LJJIIZ;
    public ConcurrentSubject<C2212321BbX> LJJIIZI;
    public C2212051Bb6 LJJIJ;
    public IConnectListener LJJIJIL;
    public ScheduledExecutorService LJJJI;
    public final Experiment LJJJJJ;
    public final ContextManager.CastContext LJJJJJL;
    public final MirrorController LJJJJL;
    public final PlayerController LJJJJLI;
    public Long LJJJJLL;
    public IBrowseListener LJJJJZ;
    public Long LJJJJZI;
    public final Map<String, ICastSource> LJIIZILJ = Collections.synchronizedMap(new LinkedHashMap());
    public final Map<String, ICastSource> LJIJ = Collections.synchronizedMap(new LinkedHashMap());
    public final List<String> LJIJI = new CopyOnWriteArrayList();
    public List<String> LJIJJ = new CopyOnWriteArrayList();
    public final MainThreadExecutor LJIL = new MainThreadExecutor();
    public String LJJI = "ByteCast";
    public final Set<String> LJJIFFI = new ConcurrentSkipListSet();
    public final List<String> LJJIII = new CopyOnWriteArrayList();
    public boolean LJJIIJ = false;
    public boolean LJJIIJZLJL = false;
    public final Map<String, C2212471Bbm> LJJIJIIJI = new HashMap();
    public final Map<String, C2212321BbX> LJJIJIIJIL = new HashMap();
    public volatile boolean LJJIJL = false;
    public final List<IBindSdkInfoListener> LJJIJLIJ = new CopyOnWriteArrayList();
    public final ServiceInfo LJJIL = new ServiceInfo();
    public boolean LJJIZ = true;
    public boolean LJJJ = true;
    public final String LJJJIL = "0";
    public boolean LJJJJ = false;
    public boolean LJJJJI = false;
    public String LJJJJIZL = "";
    public ServiceInfo LJJJLIIL = null;

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        ICastSource.CC.$default$addDramaList(this, dramaBeanArr, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addOutputSurface(Surface surface) {
        ICastSource.CC.$default$addOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addVolume() {
        ICastSource.CC.$default$addVolume(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeCameraID(int i) {
        ICastSource.CC.$default$changeCameraID(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeDanmakuSetting(DanmakuBean danmakuBean) {
        ICastSource.CC.$default$changeDanmakuSetting(this, danmakuBean);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeResolution(Resolution resolution) {
        ICastSource.CC.$default$changeResolution(this, resolution);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeSpeed(Speed speed) {
        ICastSource.CC.$default$changeSpeed(this, speed);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void deleteDramaList(List list) {
        ICastSource.CC.$default$deleteDramaList(this, list);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void destroy() {
        ICastSource.CC.$default$destroy(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ int detect(ServiceInfo serviceInfo, int i, int i2) {
        return ICastSource.CC.$default$detect(this, serviceInfo, i, i2);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void disableQueryPlayState() {
        ICastSource.CC.$default$disableQueryPlayState(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void enableAudio(boolean z) {
        ICastSource.CC.$default$enableAudio(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void enableFlash(boolean z) {
        ICastSource.CC.$default$enableFlash(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void enableQueryPlayState() {
        ICastSource.CC.$default$enableQueryPlayState(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ ServiceInfo getCurrentPlayServiceInfo() {
        return ICastSource.CC.$default$getCurrentPlayServiceInfo(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getDeviceInfo(ServiceInfo serviceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        ICastSource.CC.$default$getDeviceInfo(this, serviceInfo, iGetDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final ServiceInfo getServiceInfo() {
        return null;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ DeviceInfo getSinkDeviceInfo(String str, int i) {
        return ICastSource.CC.$default$getSinkDeviceInfo(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getSinkDeviceInfo(ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        ICastSource.CC.$default$getSinkDeviceInfo(this, serviceInfo, iSinkDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ List getSsdpServiceInfoList() {
        return ICastSource.CC.$default$getSsdpServiceInfoList(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ Statistics getStatistics() {
        return ICastSource.CC.$default$getStatistics(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$getStatusAndMediaInfo(this, serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$getStatusInfo(this, serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void getVolume(IResultListener iResultListener) {
        ICastSource.CC.$default$getVolume(this, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onDiskCacheFoundService(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onDiskCacheFoundService(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void onNetworkChangeReady() {
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onSsdpDeviceOffline(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onSsdpDeviceOffline(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void pause() {
        ICastSource.CC.$default$pause(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ boolean ping(String str, int i) {
        return ICastSource.CC.$default$ping(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(PlayerInfo playerInfo) {
        ICastSource.CC.$default$play(this, playerInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(PlayerInfo playerInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$play(this, playerInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(ServiceInfo serviceInfo, Uri uri, int i) {
        ICastSource.CC.$default$play(this, serviceInfo, uri, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void playDramaList(ServiceInfo serviceInfo, List list, String str, IResultListener iResultListener) {
        ICastSource.CC.$default$playDramaList(this, serviceInfo, list, str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void removeOutputSurface(Surface surface) {
        ICastSource.CC.$default$removeOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void resetConnect(ServiceInfo serviceInfo, IResultListener iResultListener) {
        ICastSource.CC.$default$resetConnect(this, serviceInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void resume() {
        ICastSource.CC.$default$resume(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void seekTo(long j, int i) {
        ICastSource.CC.$default$seekTo(this, j, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        ICastSource.CC.$default$sendData(this, i, bArr, j, j2, j3, j4);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setAudioMixScale(int i) {
        ICastSource.CC.$default$setAudioMixScale(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setAuthorizationResult(int i) {
        ICastSource.CC.$default$setAuthorizationResult(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setInheritConfig(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setInheritConfig(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setInputSurfaceCallback(ISurfaceListener iSurfaceListener) {
        ICastSource.CC.$default$setInputSurfaceCallback(this, iSurfaceListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setLoopMode(int i, int i2, IResultListener iResultListener) {
        ICastSource.CC.$default$setLoopMode(this, i, i2, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMediaProjection(MediaProjection mediaProjection) {
        ICastSource.CC.$default$setMediaProjection(this, mediaProjection);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMirrorInfo(MirrorInfo mirrorInfo) {
        ICastSource.CC.$default$setMirrorInfo(this, mirrorInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMirrorListener(IMirrorListener iMirrorListener) {
        ICastSource.CC.$default$setMirrorListener(this, iMirrorListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPlayerListener(IPlayerListener iPlayerListener) {
        ICastSource.CC.$default$setPlayerListener(this, iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPlayerListener(com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        ICastSource.CC.$default$setPlayerListener(this, iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPrivateChannel(String str) {
        ICastSource.CC.$default$setPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setRepeatMode(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setRepeatMode(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setServerInfo(PlayerInfo playerInfo) {
        ICastSource.CC.$default$setServerInfo(this, playerInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setServerListener(IServerListener iServerListener) {
        ICastSource.CC.$default$setServerListener(this, iServerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSinkRuntimeInfoListener(ISinkRuntimeInfoListener iSinkRuntimeInfoListener) {
        ICastSource.CC.$default$setSinkRuntimeInfoListener(this, iSinkRuntimeInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSkip(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setSkip(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSsdpBrowseResultListener(IBrowseListener iBrowseListener) {
        ICastSource.CC.$default$setSsdpBrowseResultListener(this, iBrowseListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSsdpPrivateChannel(String str) {
        ICastSource.CC.$default$setSsdpPrivateChannel(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        ICastSource.CC.$default$setSsdpWriteCacheListener(this, iWriteCacheListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setStretchMode(int i, IResultListener iResultListener) {
        ICastSource.CC.$default$setStretchMode(this, i, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSubtitle(Subtitle subtitle, IResultListener iResultListener) {
        ICastSource.CC.$default$setSubtitle(this, subtitle, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setSurfaceFillType(int i) {
        ICastSource.CC.$default$setSurfaceFillType(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setVolume(int i) {
        ICastSource.CC.$default$setVolume(this, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startMirror(MirrorInfo mirrorInfo) {
        ICastSource.CC.$default$startMirror(this, mirrorInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startRecorder() {
        ICastSource.CC.$default$startRecorder(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startServer(String str) {
        ICastSource.CC.$default$startServer(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void startSsdpBrowse() {
        ICastSource.CC.$default$startSsdpBrowse(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stop() {
        ICastSource.CC.$default$stop(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopMirror() {
        ICastSource.CC.$default$stopMirror(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopRecorder() {
        ICastSource.CC.$default$stopRecorder(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopServer() {
        ICastSource.CC.$default$stopServer(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void stopSsdpBrowse() {
        ICastSource.CC.$default$stopSsdpBrowse(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void subVolume() {
        ICastSource.CC.$default$subVolume(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void clearDramaList() {
        this.LJJJJLI.clearDramaList();
    }

    public final void LIZLLL() {
        Set<String> set = this.LJJIFFI;
        if (set == null) {
            return;
        }
        set.clear();
        this.LJJIFFI.add("LeLink");
        this.LJJIFFI.add("BDDLNA");
        this.LJJIFFI.add("BDLink");
        this.LJJIFFI.add("ChromeCast");
        this.LJJIFFI.add("BDCloud");
        this.LJJIFFI.add("WebOSTV");
        this.LJJIFFI.add("ByteLink");
        this.LJJIFFI.add("WIFIP2P");
    }

    public final void LIZIZ() {
        if (this.LJFF != null && !((CopyOnWriteArrayList) this.LJIJI).contains("BDDLNA") && !((CopyOnWriteArrayList) this.LJIJI).contains("DIAL")) {
            this.LJFF.destroy();
            this.LJFF = null;
        }
        if (this.LJII != null && !((CopyOnWriteArrayList) this.LJIJI).contains("BDLink") && !((CopyOnWriteArrayList) this.LJIJI).contains("DIAL")) {
            this.LJII.destroy();
            this.LJII = null;
        }
        if (this.LJI != null && !((CopyOnWriteArrayList) this.LJIJI).contains("LeLink") && !this.LJIJJ.contains("LeLink")) {
            this.LJI.destroy();
            this.LJI = null;
        }
        if (this.LJIIIIZZ != null && !this.LJIJJ.contains("ByteLink")) {
            this.LJIIIIZZ.destroy();
            this.LJIIIIZZ = null;
        }
        if (this.LJIIJ != null && !((CopyOnWriteArrayList) this.LJIJI).contains("ChromeCast")) {
            this.LJIIJ.destroy();
            this.LJIIJ = null;
        }
        if (this.LJIIJJI != null && !((CopyOnWriteArrayList) this.LJIJI).contains("BDCloud")) {
            this.LJIIJJI.destroy();
            this.LJIIJJI = null;
        }
        if (this.LJIIL != null && !((CopyOnWriteArrayList) this.LJIJI).contains("SmartView")) {
            this.LJIIL.destroy();
            this.LJIIL = null;
        }
        if (this.LJIILIIL != null && !((CopyOnWriteArrayList) this.LJIJI).contains("DIAL")) {
            this.LJIILIIL.destroy();
            this.LJIILIIL = null;
        }
        if (this.LJIILJJIL != null && !((CopyOnWriteArrayList) this.LJIJI).contains("WebOSTV")) {
            this.LJIILJJIL.destroy();
            this.LJIILJJIL = null;
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final String getVersion() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("com.ss.cast:source-link", "6.72.0.17");
            jSONObject.put("com.ss.cast:source-bdlink", "6.72.0.17");
            jSONObject.put("com.ss.cast:source-bddlna", "6.72.0.17");
            ICastSource iCastSource = this.LJIIIIZZ;
            if (iCastSource != null) {
                jSONObject.put("com.ss.cast:source-mirror", iCastSource.getVersion());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            ICastSource iCastSource2 = this.LJI;
            if (iCastSource2 != null) {
                jSONObject.put("com.ss.cast:source-lelink", iCastSource2.getVersion());
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            ICastSource iCastSource3 = this.LJIIJ;
            if (iCastSource3 != null) {
                jSONObject.put("com.ss.cast:source-chromecast", iCastSource3.getVersion());
            }
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        try {
            if (this.LJI != null) {
                jSONObject.put("com.ss.cast:source-lelink-wrapper", "6.72.0.17");
            }
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        try {
            ICastSource iCastSource4 = this.LJIIIZ;
            if (iCastSource4 != null) {
                jSONObject.put("com.ss.cast:UsbCastSource", iCastSource4.getVersion());
            }
        } catch (JSONException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        try {
            ICastSource iCastSource5 = this.LJIIJJI;
            if (iCastSource5 != null) {
                jSONObject.put("com.ss.cast:source-bdcloud", iCastSource5.getVersion());
            }
        } catch (JSONException e6) {
            CatcherTrace.reportThrowable(e6, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
        }
        try {
            ICastSource iCastSource6 = this.LJIIL;
            if (iCastSource6 != null) {
                jSONObject.put("com.ss.cast:source-bdcloud", iCastSource6.getVersion());
            }
        } catch (JSONException e7) {
            CatcherTrace.reportThrowable(e7, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
        }
        try {
            ICastSource iCastSource7 = this.LJIILIIL;
            if (iCastSource7 != null) {
                jSONObject.put("com.ss.cast:source-bdcloud", iCastSource7.getVersion());
            }
        } catch (JSONException e8) {
            CatcherTrace.reportThrowable(e8, "c.s.cas.sou.byt2", "gve", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
        }
        this.LIZIZ.i("ByteCastSourceImpl", O.C("protocols version:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        this.LIZJ.sendSourceEvent("ByteCast_Source_Get_Protocols_Version", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void playNextDrama() {
        PlayerController playerController = this.LJJJJLI;
        playerController.LJIILJJIL.i("PlayerController", "start playNextDrama");
        if (!playerController.LIZIZ() && playerController.LJIILIIL != null) {
            synchronized (playerController.LJIIIIZZ) {
                for (String str : playerController.LJIIIIZZ.keySet()) {
                    if (TextUtils.equals(playerController.LJIILIIL.LIZJ, str)) {
                        playerController.LJIJ(str, "playNextDrama");
                        ICastSource iCastSource = playerController.LJIIIIZZ.get(str);
                        if (iCastSource != null) {
                            CastLogger castLogger = playerController.LJIILJJIL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("playNextDrama use ");
                            sb.append(str);
                            castLogger.i("PlayerController", StringBuilderCache.release(sb));
                            iCastSource.playNextDrama();
                            CastMonitor castMonitor = playerController.LJIILL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(" play Drama next");
                            castMonitor.sendSourceEvent("bytecast_drama_next", StringBuilderCache.release(sb2), playerController.LIZ());
                            playerController.LJIILLIIL.LJIIL(str, "next", "");
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void playPreDrama() {
        PlayerController playerController = this.LJJJJLI;
        playerController.LJIILJJIL.i("PlayerController", "start playPreDrama");
        if (!playerController.LIZIZ() && playerController.LJIILIIL != null) {
            synchronized (playerController.LJIIIIZZ) {
                for (String str : playerController.LJIIIIZZ.keySet()) {
                    if (TextUtils.equals(playerController.LJIILIIL.LIZJ, str)) {
                        playerController.LJIJ(str, "playPreDrama");
                        ICastSource iCastSource = playerController.LJIIIIZZ.get(str);
                        if (iCastSource != null) {
                            CastLogger castLogger = playerController.LJIILJJIL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("playPreDrama use ");
                            sb.append(str);
                            castLogger.i("PlayerController", StringBuilderCache.release(sb));
                            iCastSource.playPreDrama();
                            CastMonitor castMonitor = playerController.LJIILL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(" play Drama pre");
                            castMonitor.sendSourceEvent("bytecast_drama_pre", StringBuilderCache.release(sb2), playerController.LIZ());
                            playerController.LJIILLIIL.LJIIL(str, "pre", "");
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void stopBrowse() {
        ICastSource iCastSource;
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_SEARCH stopBrowse : authVerify=");
        sb.append(this.LJJII);
        castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
        if (!this.LJJII) {
            if (LJJJLL && (iCastSource = this.LJIIZILJ.get("LeLink")) != null) {
                ((ConcurrentSkipListSet) this.LJJIFFI).add("LeLink");
                iCastSource.stopBrowse();
                this.LIZLLL.LJIJI("LeLink");
                this.LJJJJ = false;
                this.LIZLLL.LJIILL(BytecastBrowseType.ALL);
                return;
            }
            return;
        }
        this.LJJJJ = false;
        this.LIZJ.sendSourceEvent("ByteCast_Stop_Browse_All", "");
        this.LIZLLL.LJIILL(BytecastBrowseType.ALL);
        synchronized (this.LJIIZILJ) {
            for (String str : this.LJIIZILJ.keySet()) {
                ICastSource iCastSource2 = this.LJIIZILJ.get(str);
                if (iCastSource2 != null) {
                    ((ConcurrentSkipListSet) this.LJJIFFI).add(str);
                    iCastSource2.stopBrowse();
                    this.LIZLLL.LJIJI(str);
                }
            }
        }
        synchronized (this.LJIJ) {
            for (String str2 : this.LJIJ.keySet()) {
                ICastSource iCastSource3 = this.LJIJ.get(str2);
                if (iCastSource3 != null) {
                    ((ConcurrentSkipListSet) this.LJJIFFI).add(str2);
                    iCastSource3.stopBrowse();
                    this.LIZLLL.LJIJI(str2);
                }
            }
        }
        C2212121BbD c2212121BbD = this.LJIJJLI;
        if (c2212121BbD != null) {
            ((CopyOnWriteArrayList) c2212121BbD.LIZJ).clear();
            ((CopyOnWriteArrayList) c2212121BbD.LIZLLL).clear();
        }
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.stopBrowse();
        }
        this.LJJIZ = true;
        this.LJJJ = true;
        C2212221BbN c2212221BbN = this.LJIILLIIL;
        if (c2212221BbN != null && c2212221BbN.LIZLLL()) {
            ((ConcurrentSkipListSet) this.LJJIFFI).add("WIFIP2P");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZJ() {
        ICastSource iCastSource;
        ICastSource iCastSource2;
        ICastSource iCastSource3;
        ICastSource iCastSource4;
        ICastSource iCastSource5;
        ICastSource iCastSource6;
        ICastSource iCastSource7;
        ICastSource iCastSource8;
        ICastSource iCastSource9;
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleModulePriorityImpl thread is ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        List<String> list = this.LJIJI;
        if (list != null && list.size() > 0) {
            for (String str : this.LJIJI) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case -2023507661:
                            if (!str.equals("LeLink") || (iCastSource9 = this.LJI) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("LeLink", iCastSource9);
                                break;
                            }
                        case -1407073126:
                            if (!str.equals("WebOSTV") || (iCastSource8 = this.LJIILJJIL) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("WebOSTV", iCastSource8);
                                break;
                            }
                            break;
                        case 2098032:
                            if (!str.equals("DIAL") || (iCastSource7 = this.LJIILIIL) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("DIAL", iCastSource7);
                                break;
                            }
                            break;
                        case 457686803:
                            if (!str.equals("BDCloud") || (iCastSource6 = this.LJIIJJI) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("BDCloud", iCastSource6);
                                break;
                            }
                        case 483315961:
                            if (!str.equals("ChromeCast") || (iCastSource5 = this.LJIIJ) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("ChromeCast", iCastSource5);
                                break;
                            }
                            break;
                        case 559962094:
                            if (!str.equals("SmartView") || (iCastSource4 = this.LJIIL) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("SmartView", iCastSource4);
                                break;
                            }
                        case 1954424701:
                            if (!str.equals("BDDLNA") || (iCastSource3 = this.LJFF) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("BDDLNA", iCastSource3);
                                break;
                            }
                        case 1954691932:
                            if (!str.equals("BDLink") || (iCastSource2 = this.LJII) == null) {
                                break;
                            } else {
                                this.LJIIZILJ.put("BDLink", iCastSource2);
                                break;
                            }
                            break;
                    }
                }
            }
            this.LIZJ.setProtocols(this.LJIJI.toString());
        }
        CastLogger castLogger2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("protocols enabled: link:");
        sb2.append(this.LJIIZILJ.keySet());
        castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
        List<String> list2 = this.LJIJJ;
        if (list2 != null && list2.size() > 0) {
            for (String str2 : this.LJIJJ) {
                if (str2 != null && str2.equals("ByteLink") && (iCastSource = this.LJIIIIZZ) != null) {
                    this.LJIJ.put("ByteLink", iCastSource);
                }
            }
        }
        CastLogger castLogger3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("protocols enabled: mirror:");
        sb3.append(this.LJIJ.keySet());
        castLogger3.i("ByteCastSourceImpl", StringBuilderCache.release(sb3));
        C2212121BbD c2212121BbD = new C2212121BbD(this.LJJJJJL, this.LJIJI, this.LJIJJ);
        this.LJIJJLI = c2212121BbD;
        this.LJJJJJ.LJI = c2212121BbD;
        this.LJJJJLI.LJII = c2212121BbD;
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.setOption(10011, this.LJIJI, this.LJIJJ);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void startBrowse() {
        boolean z;
        this.LIZIZ.i("ByteCastSourceImpl", "_SEARCH startBrowse");
        this.LJJJJLL = Long.valueOf(System.currentTimeMillis());
        if (!this.LJJII) {
            if (LJJJLL) {
                ((ConcurrentSkipListSet) this.LJJIFFI).remove("LeLink");
                ICastSource iCastSource = this.LJIIZILJ.get("LeLink");
                if (iCastSource != null) {
                    iCastSource.startBrowse();
                }
                this.LJJJJ = true;
                this.LIZLLL.LJIILJJIL(BytecastBrowseType.ALL);
                this.LIZLLL.LJIJ("LeLink");
            } else if (this.LJJJJZ != null) {
                SourceMonitor sourceMonitor = this.LIZLLL;
                sourceMonitor.LIZIZ.sendCustomEvent("ByteCast", "bytecast_browse_failed_auth_invalid", "", null, sourceMonitor.LIZLLL);
                this.LJJJJZ.onBrowse(-1, null);
            }
            this.LIZIZ.w("ByteCastSourceImpl", "_SEARCH startBrowse authVerify is false");
            return;
        }
        this.LIZJ.sendSourceEvent("ByteCast_Start_Browse_All", "");
        this.LJJJJ = true;
        this.LIZLLL.LJIILJJIL(BytecastBrowseType.ALL);
        Dispatcher.getInstance().printThreadPool(this.LJJJJJL, "source", "start browse before");
        C2212121BbD c2212121BbD = this.LJIJJLI;
        if (c2212121BbD != null) {
            c2212121BbD.LJI = null;
        }
        synchronized (this.LJIIZILJ) {
            z = false;
            for (String str : this.LJIIZILJ.keySet()) {
                ICastSource iCastSource2 = this.LJIIZILJ.get(str);
                if (iCastSource2 != null) {
                    if ("BDDLNA".equals(str)) {
                        iCastSource2.setOption(100039, this.LJJJJIZL);
                    }
                    iCastSource2.startBrowse();
                    ((ConcurrentSkipListSet) this.LJJIFFI).remove(str);
                    if (!"BDLink".equals(str)) {
                        this.LIZLLL.LJIJ(str);
                    }
                }
                if ("BDLink".equals(str)) {
                    z = true;
                }
            }
        }
        synchronized (this.LJIJ) {
            for (String str2 : this.LJIJ.keySet()) {
                ICastSource iCastSource3 = this.LJIJ.get(str2);
                if (iCastSource3 != null) {
                    iCastSource3.startBrowse();
                    ((ConcurrentSkipListSet) this.LJJIFFI).remove(str2);
                    if (!"ByteLink".equals(str2)) {
                        this.LIZLLL.LJIJ(str2);
                    }
                }
                if ("ByteLink".equals(str2)) {
                    this.LIZLLL.LJIJ("ByteLink_v2_deprecated");
                    z = true;
                }
            }
        }
        Dispatcher.getInstance().printThreadPool(this.LJJJJJL, "source", "start browse after");
        if (z) {
            if (this.LJIIZILJ.containsKey("BDLink")) {
                this.LJJIIJ = true;
                this.LIZLLL.LJIJ("BDLink");
            } else {
                this.LJJIIJ = false;
            }
            if (this.LJIJ.containsKey("ByteLink")) {
                this.LJJIIJZLJL = true;
                this.LIZLLL.LJIJ("ByteLink");
            } else {
                this.LJJIIJZLJL = false;
            }
            IClient iClient = this.LJIILL;
            if (iClient != null) {
                iClient.startBrowse();
            }
        }
        C2212221BbN c2212221BbN = this.LJIILLIIL;
        if (c2212221BbN != null && c2212221BbN.LIZJ()) {
            ((ConcurrentSkipListSet) this.LJJIFFI).remove("WIFIP2P");
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setConnectListener(IConnectListener iConnectListener) {
        if (iConnectListener == null) {
            return;
        }
        this.LJJIJIL = iConnectListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.LJJJJLI.setMediaInfoListener(iMediaInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setShouldRestartBrowse(boolean z) {
        ICastSource iCastSource = this.LJFF;
        if (iCastSource != null) {
            iCastSource.setShouldRestartBrowse(z);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        if (iLibraryLoader == null) {
            return;
        }
        ICastSource iCastSource = this.LJIIIIZZ;
        if (iCastSource != null) {
            iCastSource.setLibraryLoader(iLibraryLoader);
        }
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.setLibraryLoader(iLibraryLoader);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setLogger(ILogger iLogger) {
        if (iLogger == null) {
            return;
        }
        this.LIZIZ.setLogger(iLogger);
        ICastSource iCastSource = this.LJIIIIZZ;
        if (iCastSource != null) {
            iCastSource.setLogger(iLogger);
        }
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.setLogger(iLogger);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setMessageListener(IMessageListener iMessageListener) {
        ICastSource iCastSource = this.LJII;
        if (iCastSource != null) {
            iCastSource.setMessageListener(iMessageListener);
        }
        ICastSource iCastSource2 = this.LJIIIIZZ;
        if (iCastSource2 != null) {
            iCastSource2.setMessageListener(iMessageListener);
        }
        ICastSource iCastSource3 = this.LJIIIZ;
        if (iCastSource3 != null) {
            iCastSource3.setMessageListener(iMessageListener);
        }
        ICastSource iCastSource4 = this.LJFF;
        if (iCastSource4 != null) {
            iCastSource4.setMessageListener(iMessageListener);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final boolean disConnect(ServiceInfo serviceInfo) {
        String str;
        if (!this.LJJII) {
            return false;
        }
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disConnect, info:");
        sb.append(serviceInfo);
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        if (serviceInfo == null || (str = serviceInfo.protocols) == null) {
            return false;
        }
        if (this.LJIIIIZZ != null && (str.contains("ByteLink") || serviceInfo.protocols.contains("RtcLink"))) {
            if (Dispatcher.getInstance().taskIsAlive("ByteLink")) {
                Dispatcher.getInstance().shutdownScheduleService("ByteLink");
            }
            this.LJIIIIZZ.disConnect(serviceInfo);
        }
        if (this.LJII != null && serviceInfo.protocols.contains("BDLink")) {
            this.LJII.disConnect(serviceInfo);
            C2212121BbD c2212121BbD = this.LJIJJLI;
            if (c2212121BbD != null) {
                c2212121BbD.LJI = null;
            }
        }
        if (this.LJIIJ != null && serviceInfo.protocols.contains("ChromeCast")) {
            this.LJIIJ.disConnect(serviceInfo);
        }
        if (this.LJIIJJI != null && serviceInfo.protocols.contains("BDCloud")) {
            this.LJIIJJI.disConnect(serviceInfo);
            C2212121BbD c2212121BbD2 = this.LJIJJLI;
            if (c2212121BbD2 != null) {
                c2212121BbD2.LJI = null;
            }
        }
        if (this.LJIIL != null && serviceInfo.protocols.contains("SmartView")) {
            this.LJIIL.disConnect(serviceInfo);
            C2212121BbD c2212121BbD3 = this.LJIJJLI;
            if (c2212121BbD3 != null) {
                c2212121BbD3.LJI = null;
            }
        }
        if (this.LJIILIIL != null && serviceInfo.protocols.contains("DIAL")) {
            this.LJIILIIL.disConnect(serviceInfo);
            C2212121BbD c2212121BbD4 = this.LJIJJLI;
            if (c2212121BbD4 != null) {
                c2212121BbD4.LJI = null;
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void getMediaInfo(ServiceInfo serviceInfo) throws JSONException {
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        List<String> list5;
        if (!this.LJJII) {
            this.LIZIZ.w("ByteCastSourceImpl", "not verify auth.");
            return;
        }
        PlayerController playerController = this.LJJJJLI;
        playerController.LJIILJJIL.i("PlayerController", "getMediaInfo");
        if (serviceInfo != null && !TextUtils.isEmpty(serviceInfo.protocols)) {
            CastLogger castLogger = playerController.LJIILJJIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("linkProtocols: ");
            sb.append(playerController.LJIIIZ);
            castLogger.d("PlayerController", StringBuilderCache.release(sb));
            if (playerController.LIZ != null && serviceInfo.protocols.contains("BDLink") && (list5 = playerController.LJIIIZ) != null && list5.contains("BDLink")) {
                playerController.LJIILLIIL.LJIIIIZZ("BDLink");
                playerController.LIZ.getMediaInfo(serviceInfo);
            }
            if (playerController.LJ != null && serviceInfo.protocols.contains("BDCloud") && (list4 = playerController.LJIIIZ) != null && list4.contains("BDCloud")) {
                playerController.LJIILLIIL.LJIIIIZZ("BDCloud");
                playerController.LJ.getMediaInfo(serviceInfo);
            }
            if (playerController.LJFF != null && serviceInfo.protocols.contains("SmartView") && (list3 = playerController.LJIIIZ) != null && list3.contains("SmartView")) {
                playerController.LJIILLIIL.LJIIIIZZ("SmartView");
                playerController.LJFF.getMediaInfo(serviceInfo);
            }
            if (playerController.LJI != null && serviceInfo.protocols.contains("DIAL") && (list2 = playerController.LJIIIZ) != null && list2.contains("DIAL")) {
                playerController.LJIILLIIL.LJIIIIZZ("DIAL");
                playerController.LJI.getMediaInfo(serviceInfo);
            }
            if (playerController.LIZIZ != null && serviceInfo.protocols.contains("BDDLNA") && (list = playerController.LJIIIZ) != null && list.contains("BDDLNA")) {
                playerController.LJIILLIIL.LJIIIIZZ("BDDLNA");
                playerController.LIZIZ.getMediaInfo(serviceInfo);
                return;
            }
            return;
        }
        playerController.LJIILJJIL.w("PlayerController", "serviceInfo is null or protocols are null.");
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setBrowseResultListener(final IBrowseListener iBrowseListener) {
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBrowseResultListener listener:");
        sb.append(iBrowseListener);
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        this.LJJJJZ = iBrowseListener;
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbC
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                /* JADX WARN: Removed duplicated region for block: B:51:0x0172  */
                @Override // com.byted.cast.common.api.IBrowseListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onBrowse(int r15, java.util.List<com.byted.cast.common.source.ServiceInfo> r16) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 752
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2212111BbC.onBrowse(int, java.util.List):void");
                }
            });
        }
        ICastSource iCastSource = this.LJII;
        if (iCastSource != null) {
            iCastSource.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbH
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    List<ServiceInfo> listLJ;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("BDLink") && iBrowseListener != null && list != null) {
                        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                        C2212121BbD c2212121BbD = byteCastSourceImpl.LJIJJLI;
                        String string = null;
                        if (c2212121BbD != null) {
                            listLJ = c2212121BbD.LJ(i, "BDLink", list);
                        } else {
                            byteCastSourceImpl.LIZIZ.i("ByteCastSourceImpl", "bdlinkSource serviceInfoManager is null");
                            listLJ = null;
                        }
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("BDLink onBrowse code:");
                        sb2.append(i);
                        sb2.append(", serviceInfoList:");
                        sb2.append(listLJ);
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        CastMonitor castMonitor = this.LIZIZ.LIZJ;
                        if (listLJ != null) {
                            string = listLJ.toString();
                        }
                        castMonitor.sendSourceEvent("ByteCast_Browse_Result", string);
                        iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        this.LIZIZ.LJ("BDLink", listLJ, true);
                    }
                }
            });
        }
        ICastSource iCastSource2 = this.LJIIL;
        if (iCastSource2 != null) {
            iCastSource2.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbI
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    List<ServiceInfo> listLJ;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("SmartView") && iBrowseListener != null && list != null) {
                        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                        C2212121BbD c2212121BbD = byteCastSourceImpl.LJIJJLI;
                        String string = null;
                        if (c2212121BbD != null) {
                            listLJ = c2212121BbD.LJ(i, "SmartView", list);
                        } else {
                            byteCastSourceImpl.LIZIZ.i("ByteCastSourceImpl", "smartViewSource serviceInfoManager is null");
                            listLJ = null;
                        }
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SmartView onBrowse code:");
                        sb2.append(i);
                        sb2.append(", serviceInfoList:");
                        sb2.append(listLJ);
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        CastMonitor castMonitor = this.LIZIZ.LIZJ;
                        if (listLJ != null) {
                            string = listLJ.toString();
                        }
                        castMonitor.sendSourceEvent("ByteCast_Browse_Result", string);
                        iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        this.LIZIZ.LJ("SmartView", listLJ, true);
                    }
                }
            });
        }
        ICastSource iCastSource3 = this.LJIILIIL;
        if (iCastSource3 != null) {
            iCastSource3.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbJ
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    List<ServiceInfo> listLJ;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("DIAL") && iBrowseListener != null && list != null) {
                        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                        C2212121BbD c2212121BbD = byteCastSourceImpl.LJIJJLI;
                        String string = null;
                        if (c2212121BbD != null) {
                            listLJ = c2212121BbD.LJ(i, "DIAL", list);
                        } else {
                            byteCastSourceImpl.LIZIZ.i("ByteCastSourceImpl", "dial serviceInfoManager is null");
                            listLJ = null;
                        }
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dial onBrowse code:");
                        sb2.append(i);
                        sb2.append(", serviceInfoList:");
                        sb2.append(listLJ);
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        CastMonitor castMonitor = this.LIZIZ.LIZJ;
                        if (listLJ != null) {
                            string = listLJ.toString();
                        }
                        castMonitor.sendSourceEvent("ByteCast_Browse_Result", string);
                        iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        this.LIZIZ.LJ("DIAL", listLJ, true);
                    }
                }
            });
        }
        ICastSource iCastSource4 = this.LJFF;
        if (iCastSource4 != null) {
            iCastSource4.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbB
                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowseInvalidDevice(int i, List<ServiceInfo> list) throws JSONException {
                    if (((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("BDDLNA") && list != null && !list.isEmpty()) {
                        return;
                    }
                    if (iBrowseListener != null) {
                        if (list != null) {
                            CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("_DLNA_SEARCH onBrowseInvalidDevice onBrowse code:");
                            sb2.append(i);
                            sb2.append(", serviceInfoList:");
                            sb2.append(list);
                            castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                            iBrowseListener.onBrowseInvalidDevice(ErrorCodeUtils.generateBrowseErrorCode(i), list);
                            this.LIZIZ.LJ("BDDLNA", list, false);
                            return;
                        }
                        return;
                    }
                    this.LIZIZ.LIZIZ.d("ByteCastSourceImpl", "_DLNA_SEARCH onBrowseInvalidDevice browse result listener is null");
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onError(int i, String str) {
                    if (((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("BDDLNA")) {
                        return;
                    }
                    if (iBrowseListener != null) {
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("_DLNA_SEARCH onError onBrowse err:");
                        sb2.append(i);
                        sb2.append(", errMsg:");
                        sb2.append(str);
                        castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        iBrowseListener.onError(i, str);
                        return;
                    }
                    this.LIZIZ.LIZIZ.d("ByteCastSourceImpl", "_DLNA_SEARCH onError browse result listener is null");
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    List<ServiceInfo> listLJ;
                    if (((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("BDDLNA") && list != null && !list.isEmpty()) {
                        return;
                    }
                    String string = null;
                    if (iBrowseListener != null) {
                        if (list != null) {
                            ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                            if (byteCastSourceImpl.LJIJJLI != null) {
                                if (!list.isEmpty() && !TextUtils.isEmpty(list.get(0).dialServerUrl)) {
                                    listLJ = this.LIZIZ.LJIJJLI.LJ(i, "DIAL", list);
                                } else {
                                    listLJ = this.LIZIZ.LJIJJLI.LJ(i, "BDDLNA", list);
                                }
                            } else {
                                byteCastSourceImpl.LIZIZ.i("ByteCastSourceImpl", "_DLNA_SEARCH serviceInfoManager is null");
                                listLJ = null;
                            }
                            CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("_DLNA_SEARCH onBrowse code:");
                            sb2.append(i);
                            sb2.append(", serviceInfoList:");
                            sb2.append(listLJ);
                            castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                            CastMonitor castMonitor = this.LIZIZ.LIZJ;
                            if (listLJ != null) {
                                string = listLJ.toString();
                            }
                            castMonitor.sendSourceEvent("ByteCast_Browse_Result", string);
                            iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                            this.LIZIZ.LJ("BDDLNA", listLJ, true);
                            return;
                        }
                        return;
                    }
                    this.LIZIZ.LIZIZ.i("ByteCastSourceImpl", "_DLNA_SEARCH browse result listener is null");
                    this.LIZIZ.LIZJ.getSourceMonitor().sendDlnaBrowseError(22900005, "browse result listener is null", null);
                }
            });
        }
        if (this.LJI != null && this.LIZ.getInitConfig().getLocalProtocols() != null && this.LIZ.getInitConfig().getLocalProtocols().contains("LeLink")) {
            this.LJI.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbL
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    C2212121BbD c2212121BbD;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("LeLink") && iBrowseListener != null && list != null && (c2212121BbD = this.LIZIZ.LJIJJLI) != null) {
                        List<ServiceInfo> listLJ = c2212121BbD.LJ(i, "LeLink", list);
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LeLink onBrowse code:");
                        sb2.append(i);
                        sb2.append(", serviceInfoList:");
                        sb2.append(listLJ);
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        this.LIZIZ.LIZJ.sendSourceEvent("ByteCast_Browse_Result", listLJ.toString());
                        iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        this.LIZIZ.LJ("LeLink", listLJ, true);
                    }
                }
            });
        }
        ICastSource iCastSource5 = this.LJIIJ;
        if (iCastSource5 != null) {
            iCastSource5.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbK
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    C2212121BbD c2212121BbD;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("ChromeCast") && iBrowseListener != null && list != null && (c2212121BbD = this.LIZIZ.LJIJJLI) != null) {
                        List<ServiceInfo> listLJ = c2212121BbD.LJ(i, "ChromeCast", list);
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("chromecast onBrowse code:");
                        sb2.append(i);
                        sb2.append(", serviceInfoList:");
                        sb2.append(listLJ);
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        this.LIZIZ.LIZJ.sendSourceEvent("ByteCast_Browse_Result", listLJ.toString());
                        if (i == 6) {
                            iBrowseListener.onError(ErrorCodeUtils.generateBrowseErrorCode(i), ErrorCodeUtils.generateBrowseErrorMsg(i));
                        } else {
                            iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        }
                        this.LIZIZ.LJ("ChromeCast", listLJ, true);
                    }
                }
            });
        }
        ICastSource iCastSource6 = this.LJIIIIZZ;
        if (iCastSource6 != null) {
            iCastSource6.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbF
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    List<ServiceInfo> listLJ;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("ByteLink") && iBrowseListener != null && list != null) {
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("bytelink onBrowse:");
                        sb2.append(Arrays.toString(list.toArray()));
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                        C2212121BbD c2212121BbD = byteCastSourceImpl.LJIJJLI;
                        String string = null;
                        if (c2212121BbD != null) {
                            listLJ = c2212121BbD.LJ(i, "ByteLink", list);
                        } else {
                            byteCastSourceImpl.LIZIZ.i("ByteCastSourceImpl", "bytelinkSource serviceInfoManager is null");
                            listLJ = null;
                        }
                        CastLogger castLogger3 = this.LIZIZ.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ByteLink onBrowse code:");
                        sb3.append(i);
                        sb3.append(", serviceInfoList:");
                        sb3.append(listLJ);
                        castLogger3.d("ByteCastSourceImpl", StringBuilderCache.release(sb3));
                        CastMonitor castMonitor = this.LIZIZ.LIZJ;
                        if (listLJ != null) {
                            string = listLJ.toString();
                        }
                        castMonitor.sendSourceEvent("ByteCast_Browse_Result", string);
                        iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        this.LIZIZ.LJ("ByteLink_v2_deprecated", listLJ, true);
                    }
                }
            });
        }
        if (this.LJIILLIIL != null) {
            new Object() { // from class: X.1Bbp
            };
        }
        ICastSource iCastSource7 = this.LJIILJJIL;
        if (iCastSource7 != null) {
            iCastSource7.setBrowseResultListener(new IBrowseListener() { // from class: X.1BbG
                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final /* synthetic */ void onError(int i, String str) {
                    IBrowseListener.CC.$default$onError(this, i, str);
                }

                @Override // com.byted.cast.common.api.IBrowseListener
                public final void onBrowse(int i, List<ServiceInfo> list) throws JSONException {
                    List<ServiceInfo> listLJ;
                    if (!((ConcurrentSkipListSet) this.LIZIZ.LJJIFFI).contains("WebOSTV") && iBrowseListener != null && list != null) {
                        CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("webOSTVSource onBrowse:");
                        sb2.append(Arrays.toString(list.toArray()));
                        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                        ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                        C2212121BbD c2212121BbD = byteCastSourceImpl.LJIJJLI;
                        String string = null;
                        if (c2212121BbD != null) {
                            listLJ = c2212121BbD.LJ(i, "WebOSTV", list);
                        } else {
                            byteCastSourceImpl.LIZIZ.i("ByteCastSourceImpl", "webOSTVSource serviceInfoManager is null");
                            listLJ = null;
                        }
                        CastLogger castLogger3 = this.LIZIZ.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("webOSTVSource onBrowse code:");
                        sb3.append(i);
                        sb3.append(", serviceInfoList:");
                        sb3.append(listLJ);
                        castLogger3.d("ByteCastSourceImpl", StringBuilderCache.release(sb3));
                        CastMonitor castMonitor = this.LIZIZ.LIZJ;
                        if (listLJ != null) {
                            string = listLJ.toString();
                        }
                        castMonitor.sendSourceEvent("ByteCast_Browse_Result", string);
                        iBrowseListener.onBrowse(ErrorCodeUtils.generateBrowseErrorCode(i), listLJ);
                        this.LIZIZ.LJ("WebOSTV_v2_deprecated", listLJ, true);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [X.1Bb6] */
    @Override // com.byted.cast.common.api.ICastSource
    public final synchronized void connect(ServiceInfo serviceInfo) {
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        List<String> list5;
        List<String> list6;
        List<String> list7;
        if (serviceInfo == null) {
            this.LIZIZ.w("ByteCastSourceImpl", "serviceinfo is null");
            return;
        }
        if (!this.LJJII) {
            this.LIZIZ.w("ByteCastSourceImpl", "connect, not auth");
            this.LJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_TROUBLESHOOTING, new HashMap<String, String>(String.valueOf(ConnectCode.ERROR_CODE_BYTECAST_CONNECT_NOT_AUTH), "ByteCast connect not auth", serviceInfo.protocols) { // from class: com.ss.cast.source.ByteCastSourceImpl.13
                public final /* synthetic */ String val$castProtocol;
                public final /* synthetic */ String val$errCode;
                public final /* synthetic */ String val$errMsg;

                {
                    this.val$errCode = str;
                    this.val$errMsg = str;
                    this.val$castProtocol = str;
                    put("state", "start");
                    put("err_code", str);
                    put("err_msg", str);
                    put("cast_protocol", str);
                }
            });
            return;
        }
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connect:");
        sb.append(serviceInfo);
        sb.append(", gitInfo:");
        sb.append("1.448d9c5");
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        this.LJJJJZI = Long.valueOf(System.currentTimeMillis());
        this.LJJJLIIL = null;
        ConcurrentSubject<C2212321BbX> concurrentSubject = this.LJJIIZI;
        if (concurrentSubject != null) {
            concurrentSubject.clearObservers();
        }
        Iterator it = ((HashMap) this.LJJIJIIJI).values().iterator();
        while (it.hasNext()) {
            ((C2212471Bbm) it.next()).LIZIZ = false;
        }
        final boolean[] zArr = {false};
        this.LJJIJ = new Observer<C2212321BbX>() { // from class: X.1Bb6
            @Override // com.byted.cast.common.async.Observer
            public final void exception(Exception exc) {
                CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mConnectObserver exception: ");
                sb2.append(exc.toString());
                castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                if (exc instanceof TimeoutException) {
                    if (!zArr[0]) {
                        this.LIZIZ.getClass();
                        this.LIZIZ.getClass();
                    }
                    ((HashMap) this.LIZIZ.LJJIJIIJIL).clear();
                    ConcurrentSubject<C2212321BbX> concurrentSubject2 = this.LIZIZ.LJJIIZI;
                    if (concurrentSubject2 != null) {
                        concurrentSubject2.dispose();
                    }
                }
            }

            @Override // com.byted.cast.common.async.Observer
            public final void call(C2212321BbX c2212321BbX) {
                C2212321BbX c2212321BbX2 = c2212321BbX;
                if (c2212321BbX2 == null) {
                    this.LIZIZ.LIZIZ.w("ByteCastSourceImpl", "connect callback, callbackInfo is null");
                    return;
                }
                if (c2212321BbX2.LIZ != 1) {
                    return;
                }
                zArr[0] = true;
                CastLogger castLogger2 = this.LIZIZ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parseQRCodeToServiceInfo, onConnect handleConnectCallback success serviceInfo:");
                sb2.append(c2212321BbX2.LIZIZ);
                castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                ByteCastSourceImpl byteCastSourceImpl = this.LIZIZ;
                ServiceInfo serviceInfo2 = c2212321BbX2.LIZIZ;
                ServiceInfo serviceInfo3 = byteCastSourceImpl.LJJJLIIL;
                if (serviceInfo3 == null) {
                    byteCastSourceImpl.LJJJLIIL = serviceInfo2;
                } else if (TextUtils.equals(serviceInfo3.ip, serviceInfo2.ip) || TextUtils.equals(byteCastSourceImpl.LJJJLIIL.name, serviceInfo2.name)) {
                    if (!byteCastSourceImpl.LJJJLIIL.types.contains(serviceInfo2.types)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        ServiceInfo serviceInfo4 = byteCastSourceImpl.LJJJLIIL;
                        sb3.append(serviceInfo4.types);
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb3.append(serviceInfo2.types);
                        serviceInfo4.types = StringBuilderCache.release(sb3);
                        ServiceInfo serviceInfo5 = byteCastSourceImpl.LJJJLIIL;
                        serviceInfo5.protocols = serviceInfo5.types;
                    }
                    if (TextUtils.isEmpty(byteCastSourceImpl.LJJJLIIL.connectID)) {
                        byteCastSourceImpl.LJJJLIIL.connectID = serviceInfo2.connectID;
                    }
                    if (TextUtils.isEmpty(byteCastSourceImpl.LJJJLIIL.castId)) {
                        byteCastSourceImpl.LJJJLIIL.castId = serviceInfo2.castId;
                    }
                    ServiceInfo serviceInfo6 = byteCastSourceImpl.LJJJLIIL;
                    if (serviceInfo6.portMirror <= 0) {
                        serviceInfo6.portMirror = serviceInfo2.portMirror;
                    }
                    if (serviceInfo6.port <= 0) {
                        serviceInfo6.port = serviceInfo2.port;
                    }
                    if (serviceInfo6.deviceParams.isEmpty()) {
                        byteCastSourceImpl.LJJJLIIL.deviceParams = serviceInfo2.deviceParams;
                    }
                    if (!byteCastSourceImpl.LJJJLIIL.deviceParams.containsKey("sink-user-custom-info")) {
                        byteCastSourceImpl.LJJJLIIL.deviceParams.put("sink-user-custom-info", null);
                    }
                    if (TextUtils.isEmpty(byteCastSourceImpl.LJJJLIIL.data)) {
                        byteCastSourceImpl.LJJJLIIL.data = serviceInfo2.data;
                    }
                    if (TextUtils.isEmpty(byteCastSourceImpl.LJJJLIIL.manufacture)) {
                        byteCastSourceImpl.LJJJLIIL.manufacture = serviceInfo2.manufacture;
                    }
                    if (TextUtils.isEmpty(byteCastSourceImpl.LJJJLIIL.name)) {
                        byteCastSourceImpl.LJJJLIIL.name = serviceInfo2.name;
                    }
                    if (serviceInfo2.isSupportPlayList) {
                        ServiceInfo serviceInfo7 = byteCastSourceImpl.LJJJLIIL;
                        if (!serviceInfo7.isSupportPlayList) {
                            serviceInfo7.isSupportPlayList = true;
                        }
                    }
                    if (serviceInfo2.isSupportDetect() && !byteCastSourceImpl.LJJJLIIL.isSupportDetect()) {
                        byteCastSourceImpl.LJJJLIIL.setSupportDetect(true);
                    }
                    if (serviceInfo2.isSupportPing() && !byteCastSourceImpl.LJJJLIIL.isSupportPing()) {
                        byteCastSourceImpl.LJJJLIIL.setSupportPing(true);
                    }
                    serviceInfo2 = byteCastSourceImpl.LJJJLIIL;
                }
                IConnectListener iConnectListener = this.LIZIZ.LJJIJIL;
                if (iConnectListener != null) {
                    iConnectListener.onConnect(serviceInfo2, c2212321BbX2.LIZLLL);
                }
                this.LIZIZ.getClass();
                this.LIZIZ.getClass();
                this.LIZIZ.getClass();
                ByteCastSourceImpl byteCastSourceImpl2 = this.LIZIZ;
                synchronized (byteCastSourceImpl2) {
                    CastLogger castLogger3 = byteCastSourceImpl2.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("in handleConnectCallback:");
                    sb4.append(c2212321BbX2);
                    castLogger3.d("ByteCastSourceImpl", StringBuilderCache.release(sb4));
                    if (((HashMap) byteCastSourceImpl2.LJJIJIIJIL).containsKey(c2212321BbX2.LIZIZ.types)) {
                        CastLogger castLogger4 = byteCastSourceImpl2.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("for ");
                        sb5.append(c2212321BbX2.LIZIZ.types);
                        sb5.append(", already connected!");
                        castLogger4.d("ByteCastSourceImpl", StringBuilderCache.release(sb5));
                    } else {
                        ((HashMap) byteCastSourceImpl2.LJJIJIIJIL).put(c2212321BbX2.LIZIZ.types, c2212321BbX2);
                        Iterator it2 = ((HashMap) byteCastSourceImpl2.LJJIJIIJI).values().iterator();
                        long j = 0;
                        while (it2.hasNext()) {
                            if (((C2212471Bbm) it2.next()).LIZIZ) {
                                j++;
                            }
                        }
                        CastLogger castLogger5 = byteCastSourceImpl2.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("handleConnectCallback: mCachedServices.size:");
                        sb6.append(((HashMap) byteCastSourceImpl2.LJJIJIIJIL).size());
                        sb6.append(", thresholdSize:");
                        sb6.append(j);
                        castLogger5.d("ByteCastSourceImpl", StringBuilderCache.release(sb6));
                        if (((HashMap) byteCastSourceImpl2.LJJIJIIJIL).size() >= j && byteCastSourceImpl2.LJJIJIL != null && !byteCastSourceImpl2.LJJIL.protocols.equals("")) {
                            CastLogger castLogger6 = byteCastSourceImpl2.LIZIZ;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("handleConnectCallback, onConnect:");
                            sb7.append(byteCastSourceImpl2.LJJIL);
                            sb7.append(", extra:");
                            sb7.append(c2212321BbX2.LIZLLL);
                            castLogger6.d("ByteCastSourceImpl", StringBuilderCache.release(sb7));
                            ((HashMap) byteCastSourceImpl2.LJJIJIIJIL).clear();
                            ConcurrentSubject<C2212321BbX> concurrentSubject2 = byteCastSourceImpl2.LJJIIZI;
                            if (concurrentSubject2 != null) {
                                concurrentSubject2.dispose();
                            }
                        }
                    }
                }
                this.LIZIZ.LJIJJLI.LJI = serviceInfo2;
            }
        };
        if (this.LJJIIZI != null) {
            int connectTimeout = ContextManager.getConfigManager(this.LJJJJJL).getInitConfig().getConnectTimeout();
            ConcurrentSubject<C2212321BbX> concurrentSubject2 = this.LJJIIZI;
            concurrentSubject2.setTimeout(connectTimeout, TimeUnit.SECONDS);
            concurrentSubject2.addObserver(this.LJJIJ);
        }
        if (this.LJIIIIZZ != null && serviceInfo.protocols.contains("ByteLink") && (list7 = this.LJIJJ) != null && ((CopyOnWriteArrayList) list7).contains("ByteLink")) {
            C2212471Bbm c2212471Bbm = (C2212471Bbm) ((HashMap) this.LJJIJIIJI).get("ByteLink");
            Objects.requireNonNull(c2212471Bbm);
            c2212471Bbm.LIZIZ = true;
            this.LJIIIIZZ.connect(serviceInfo);
            this.LIZLLL.LJI(0, "ByteLink", "start", serviceInfo.castId, "");
        }
        if (this.LJII != null && serviceInfo.protocols.contains("BDLink") && (list6 = this.LJIJI) != null && ((CopyOnWriteArrayList) list6).contains("BDLink")) {
            C2212471Bbm c2212471Bbm2 = (C2212471Bbm) ((HashMap) this.LJJIJIIJI).get("BDLink");
            Objects.requireNonNull(c2212471Bbm2);
            c2212471Bbm2.LIZIZ = true;
            this.LJII.connect(serviceInfo);
            C2212121BbD c2212121BbD = this.LJIJJLI;
            if (c2212121BbD != null) {
                c2212121BbD.LJI = serviceInfo;
            }
            this.LIZLLL.LJI(0, "BDLink", "start", serviceInfo.castId, "");
        }
        if (this.LJIIJ != null && serviceInfo.protocols.contains("ChromeCast") && (list5 = this.LJIJI) != null && ((CopyOnWriteArrayList) list5).contains("ChromeCast")) {
            C2212471Bbm c2212471Bbm3 = (C2212471Bbm) ((HashMap) this.LJJIJIIJI).get("ChromeCast");
            Objects.requireNonNull(c2212471Bbm3);
            c2212471Bbm3.LIZIZ = true;
            this.LJIIJ.connect(serviceInfo);
            C2212121BbD c2212121BbD2 = this.LJIJJLI;
            if (c2212121BbD2 != null) {
                c2212121BbD2.LJI = serviceInfo;
            }
            this.LIZLLL.LJI(0, "ChromeCast", "start", serviceInfo.castId, "");
        }
        CastLogger castLogger2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("linkProtocols: ");
        sb2.append(this.LJIJI);
        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
        if (this.LJIIJJI != null && serviceInfo.protocols.contains("BDCloud") && (list4 = this.LJIJI) != null && ((CopyOnWriteArrayList) list4).contains("BDCloud")) {
            C2212471Bbm c2212471Bbm4 = (C2212471Bbm) ((HashMap) this.LJJIJIIJI).get("BDCloud");
            Objects.requireNonNull(c2212471Bbm4);
            c2212471Bbm4.LIZIZ = true;
            this.LJIIJJI.connect(serviceInfo);
            C2212121BbD c2212121BbD3 = this.LJIJJLI;
            if (c2212121BbD3 != null) {
                c2212121BbD3.LJI = serviceInfo;
            }
            this.LIZLLL.LJI(0, "BDCloud", "start", serviceInfo.castId, "");
        }
        if (this.LJIIL != null && serviceInfo.protocols.contains("SmartView") && (list3 = this.LJIJI) != null && ((CopyOnWriteArrayList) list3).contains("SmartView")) {
            C2212471Bbm c2212471Bbm5 = (C2212471Bbm) ((HashMap) this.LJJIJIIJI).get("SmartView");
            Objects.requireNonNull(c2212471Bbm5);
            c2212471Bbm5.LIZIZ = true;
            this.LJIIL.connect(serviceInfo);
            C2212121BbD c2212121BbD4 = this.LJIJJLI;
            if (c2212121BbD4 != null) {
                c2212121BbD4.LJI = serviceInfo;
            }
            this.LIZLLL.LJI(0, "SmartView", "start", serviceInfo.castId, "");
        }
        if (this.LJIILIIL != null && serviceInfo.protocols.contains("DIAL") && (list2 = this.LJIJI) != null && ((CopyOnWriteArrayList) list2).contains("DIAL")) {
            C2212471Bbm c2212471Bbm6 = (C2212471Bbm) ((HashMap) this.LJJIJIIJI).get("DIAL");
            Objects.requireNonNull(c2212471Bbm6);
            c2212471Bbm6.LIZIZ = true;
            this.LJIILIIL.connect(serviceInfo);
            C2212121BbD c2212121BbD5 = this.LJIJJLI;
            if (c2212121BbD5 != null) {
                c2212121BbD5.LJI = serviceInfo;
            }
            this.LIZLLL.LJI(0, "DIAL", "start", serviceInfo.castId, "");
        }
        CastLogger castLogger3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("webOSTVSource Connect info:");
        sb3.append(this.LJIJI);
        castLogger3.d("ByteCastSourceImpl", StringBuilderCache.release(sb3));
        if (this.LJIILJJIL != null && serviceInfo.protocols.contains("WebOSTV") && (list = this.LJIJI) != null && ((CopyOnWriteArrayList) list).contains("WebOSTV")) {
            this.LJIILJJIL.setConnectListener(new C2212341BbZ(this));
            this.LJIILJJIL.connect(serviceInfo);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(49:0|2|(2:101|3)|(2:103|4)|(2:115|9)|(2:109|12)|95|15|93|18|97|21|(2:113|24)|99|27|(4:117|30|91|31)|(2:107|36)|(2:105|39)|(2:111|42)|45|(1:47)|48|(1:50)|51|(1:53)|54|(1:56)|57|(1:59)|60|(1:62)|63|(1:65)|66|(1:68)|69|(1:71)|72|(1:74)|75|(1:77)|78|(1:80)|81|(1:83)|84|(1:86)|87|(2:89|90)(1:119)) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x01c4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x01c5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.cas.sou.byt2", "<i", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0202, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0203, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.cas.sou.byt2", "<i", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x024c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x024d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.cas.sou.byt2", "<i", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x02ae, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x02af, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.cas.sou.byt2", "<i", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x04e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ByteCastSourceImpl(com.byted.cast.common.ContextManager.CastContext r20) {
        /*
            Method dump skipped, instructions count: 1263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.cast.source.ByteCastSourceImpl.<init>(com.byted.cast.common.ContextManager$CastContext):void");
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void playDramaId(String str, IResultListener iResultListener) {
        this.LJJJJLI.LJIIZILJ(str, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final String sendSync(ServiceInfo serviceInfo, String str) {
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSync serviceInfo:");
        sb.append(serviceInfo);
        sb.append(", message:");
        sb.append(str);
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        ICastSource iCastSource = this.LJII;
        if (iCastSource != null) {
            return iCastSource.sendSync(serviceInfo, str);
        }
        return "";
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final Object getOption(int i, Object... objArr) {
        this.LIZIZ.d("ByteCastSourceImpl", "getOption");
        synchronized (this.LJIIZILJ) {
            for (String str : this.LJIIZILJ.keySet()) {
                ICastSource iCastSource = this.LJIIZILJ.get(str);
                if (iCastSource != null) {
                    CastLogger castLogger = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" getOption");
                    castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
                    return iCastSource.getOption(i, objArr);
                }
            }
            return null;
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void register(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        C2212261BbR c2212261BbRLIZJ;
        ICastSource iCastSource;
        C2212121BbD c2212121BbD = this.LJIJJLI;
        if (c2212121BbD != null && (c2212261BbRLIZJ = c2212121BbD.LIZJ(serviceInfo)) != null) {
            synchronized (this.LJIIZILJ) {
                for (String str : this.LJIIZILJ.keySet()) {
                    if (TextUtils.equals(str, "BDLink") && serviceInfo.protocols.contains(str) && (iCastSource = this.LJIIZILJ.get(str)) != null) {
                        CastLogger castLogger = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" subscribe serviceInfo:");
                        sb.append(c2212261BbRLIZJ.LJ);
                        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
                        iCastSource.register(c2212261BbRLIZJ.LJ, iRegisterResultListener);
                        return;
                    }
                }
                return;
            }
        }
        CastLogger castLogger2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subscribe we cannot find device:");
        sb2.append(serviceInfo);
        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void unregister(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        C2212261BbR c2212261BbRLIZJ;
        ICastSource iCastSource;
        C2212121BbD c2212121BbD = this.LJIJJLI;
        if (c2212121BbD != null && (c2212261BbRLIZJ = c2212121BbD.LIZJ(serviceInfo)) != null) {
            synchronized (this.LJIIZILJ) {
                for (String str : this.LJIIZILJ.keySet()) {
                    if (TextUtils.equals(str, "BDLink") && serviceInfo.protocols.contains(str) && (iCastSource = this.LJIIZILJ.get(str)) != null) {
                        CastLogger castLogger = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" unsubscribe serviceInfo:");
                        sb.append(c2212261BbRLIZJ.LJ);
                        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
                        iCastSource.unregister(c2212261BbRLIZJ.LJ, iRegisterResultListener);
                        return;
                    }
                }
                return;
            }
        }
        CastLogger castLogger2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unsubscribe we cannot find device:");
        sb2.append(serviceInfo);
        castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void setOption(int i, Object... objArr) {
        if (i == 100042) {
            Object obj = objArr[0];
            if (obj instanceof ILogger) {
                setLogger((ILogger) obj);
            }
        }
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOption, option:");
        sb.append(i);
        sb.append(", mirrorCastSourceMap.size:");
        sb.append(this.LJIJ.size());
        castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
        if (LIZ(i, objArr)) {
            return;
        }
        synchronized (this.LJIIZILJ) {
            for (String str : this.LJIIZILJ.keySet()) {
                ICastSource iCastSource = this.LJIIZILJ.get(str);
                if (iCastSource != null) {
                    CastLogger castLogger2 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" setOption");
                    castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                    iCastSource.setOption(i, objArr);
                }
            }
        }
        if (this.LJIIIIZZ != null) {
            CastLogger castLogger3 = this.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("bytelink setOption:");
            sb3.append(i);
            castLogger3.i("ByteCastSourceImpl", StringBuilderCache.release(sb3));
            this.LJIIIIZZ.setOption(i, objArr);
        }
        ICastSource iCastSource2 = this.LJIIIZ;
        if (iCastSource2 != null) {
            iCastSource2.setOption(i, objArr);
        }
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.setOption(i, objArr);
        }
    }

    public final boolean LIZ(int i, Object... objArr) {
        if (i != 10033) {
            if (i != 10034) {
                if (i != 10037) {
                    if (i != 10038) {
                        if (i != 10084 && i != 10085) {
                            if (i != 10087) {
                                if (i != 10088) {
                                    switch (i) {
                                        case 10000:
                                            Object obj = objArr[0];
                                            if (obj instanceof IBindSdkInfoListener) {
                                                IBindSdkInfoListener iBindSdkInfoListener = (IBindSdkInfoListener) obj;
                                                if (iBindSdkInfoListener != null) {
                                                    ((CopyOnWriteArrayList) this.LJJIJLIJ).add(new C2212281BbT(this, iBindSdkInfoListener));
                                                }
                                                ICastSource iCastSource = this.LJI;
                                                if (iCastSource != null) {
                                                    iCastSource.setOption(i, objArr);
                                                }
                                            }
                                            return true;
                                        case 10018:
                                            if (objArr[0] instanceof String) {
                                                this.LIZ.getInitConfig().setLocalProtocols(String.valueOf(objArr[0]));
                                            }
                                            return true;
                                        case 10020:
                                            if (objArr[0] instanceof Boolean) {
                                                this.LIZ.getInitConfig().setEnableBLE((Boolean) objArr[0]);
                                            }
                                            return true;
                                        case 10024:
                                            Object obj2 = objArr[0];
                                            if (obj2 instanceof Boolean) {
                                                ((Boolean) obj2).booleanValue();
                                                this.LIZ.getInitConfig().setStartUsbServer(true);
                                            }
                                            return true;
                                        case 10043:
                                            if (objArr[0] instanceof Boolean) {
                                                this.LIZ.getInitConfig().setEnableDLNABroadCast((Boolean) objArr[0]);
                                            }
                                            return true;
                                        case 10072:
                                            if (objArr[0] instanceof DeviceOfflineDetectSettings) {
                                                this.LIZ.getInitConfig().setDeviceOfflineDetectSettings((DeviceOfflineDetectSettings) objArr[0]);
                                            }
                                            return true;
                                        case 10074:
                                            if (objArr[0] instanceof Boolean) {
                                                this.LIZ.getInitConfig().setForceJmDNS((Boolean) objArr[0]);
                                            }
                                            return true;
                                        case 10090:
                                            if (objArr[0] instanceof Boolean) {
                                                this.LIZ.getInitConfig().setEnableDlnaNewDeviceOffline((Boolean) objArr[0]);
                                            }
                                            return true;
                                        case 100039:
                                            Object obj3 = objArr[0];
                                            if (obj3 instanceof String) {
                                                this.LJJJJIZL = String.valueOf(obj3);
                                            }
                                            return true;
                                        case 100042:
                                            Object obj4 = objArr[0];
                                            if (obj4 instanceof ILogger) {
                                                setLogger((ILogger) obj4);
                                            }
                                            return false;
                                        case 100073:
                                            Object obj5 = objArr[0];
                                            if (obj5 instanceof Boolean) {
                                                boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                                CastLogger castLogger = this.LIZIZ;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("isWriteLog: ");
                                                sb.append(zBooleanValue);
                                                castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
                                            }
                                            return true;
                                        default:
                                            switch (i) {
                                                case BuildConfig.VERSION_CODE /* 10002 */:
                                                    Object obj6 = objArr[0];
                                                    if (obj6 instanceof Integer) {
                                                        MirrorController mirrorController = this.LJJJJL;
                                                        ((Integer) obj6).intValue();
                                                        mirrorController.getClass();
                                                    }
                                                    return true;
                                                case 10003:
                                                    if (objArr[0] instanceof IHttpNetWork) {
                                                        this.LIZ.getInitConfig().setNetAdapter((IHttpNetWork) objArr[0]);
                                                    }
                                                    return true;
                                                case 10004:
                                                    if (objArr[0] instanceof IMonitor) {
                                                        this.LIZ.getInitConfig().setMonitor((IMonitor) objArr[0]);
                                                    }
                                                    return true;
                                                default:
                                                    switch (i) {
                                                        case 10058:
                                                            if (objArr[0] instanceof Object) {
                                                                this.LIZ.getInitConfig().setWsChannelService(objArr[0]);
                                                            }
                                                            return true;
                                                        case 10059:
                                                            if (objArr[0] instanceof Integer) {
                                                                this.LIZ.getInitConfig().setChannelId(((Integer) objArr[0]).intValue());
                                                            }
                                                            return true;
                                                        case 10060:
                                                            if (objArr[0] instanceof String) {
                                                                this.LIZ.getInitConfig().setaId((String) objArr[0]);
                                                            }
                                                            return true;
                                                        case 10061:
                                                            if (objArr[0] instanceof String) {
                                                                this.LIZ.getInitConfig().setInstallId((String) objArr[0]);
                                                            }
                                                            return true;
                                                        case 10062:
                                                            if (objArr[0] instanceof Integer) {
                                                                this.LIZ.getInitConfig().setServiceId(((Integer) objArr[0]).intValue());
                                                            }
                                                            return true;
                                                        case 10063:
                                                            if (objArr[0] instanceof Boolean) {
                                                                this.LIZ.getInitConfig().setHasInitByteSync(((Boolean) objArr[0]).booleanValue());
                                                            }
                                                            return true;
                                                        default:
                                                            switch (i) {
                                                                case 10080:
                                                                    if (objArr[0] instanceof Boolean) {
                                                                        this.LIZ.getInitConfig().setEnableBDLinkSSDPSwitch((Boolean) objArr[0]);
                                                                    }
                                                                    return true;
                                                                case 10081:
                                                                    if (objArr[0] instanceof Boolean) {
                                                                        this.LIZ.getInitConfig().setEnableBDLinkSSDPCycleSearch((Boolean) objArr[0]);
                                                                    }
                                                                    return true;
                                                                case 10082:
                                                                    break;
                                                                default:
                                                                    return false;
                                                            }
                                                    }
                                            }
                                    }
                                } else {
                                    if (objArr[0] instanceof Boolean) {
                                        this.LIZ.getInitConfig().setEnableBDLinkSourceBroadcast((Boolean) objArr[0]);
                                    }
                                    return true;
                                }
                            } else {
                                if (objArr[0] instanceof String) {
                                    this.LIZ.getInitConfig().setChromeCastId((String) objArr[0]);
                                }
                                return true;
                            }
                        }
                        this.LIZ.setOption(i, objArr);
                        return true;
                    }
                    if (objArr[0] instanceof Boolean) {
                        this.LIZ.getInitConfig().setEnableDLNASearch((Boolean) objArr[0]);
                    }
                    return true;
                }
                if (objArr[0] instanceof Boolean) {
                    this.LIZ.getInitConfig().setEnableDLNACache((Boolean) objArr[0]);
                }
                return true;
            }
            Object obj7 = objArr[0];
            if (obj7 instanceof IAppCommonDataListener) {
                this.LIZJ.setAppCommonDataListener((IAppCommonDataListener) obj7);
                this.LJ.setAppCommonDataListener((IAppCommonDataListener) objArr[0]);
            }
            return true;
        }
        if (objArr[0] instanceof Boolean) {
            this.LIZ.getInitConfig().setForceDnssd((Boolean) objArr[0]);
        }
        return true;
    }

    public final void LJ(String str, List list, boolean z) throws JSONException {
        if (list != null && !list.isEmpty()) {
            String string = list.toString();
            String deviceName = ServiceInfoUtils.getDeviceName(list);
            String manufacture = ServiceInfoUtils.getManufacture(list);
            if (this.LJJJJ) {
                this.LIZLLL.LJIILIIL(BytecastBrowseType.ALL, string, deviceName, manufacture, z, this.LJJJJLL);
            }
            if (this.LJJJJI) {
                this.LIZLLL.LJIILIIL(BytecastBrowseType.SELECTED, string, deviceName, manufacture, z, this.LJJJJLL);
            }
            this.LIZLLL.LJFF(this.LJJJJLL, str, string, deviceName, manufacture, z);
            this.LJJJJLL = null;
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void getMsg(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMsg serviceInfo:");
        sb.append(serviceInfo);
        sb.append(", message:");
        sb.append(str);
        castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
        ICastSource iCastSource = this.LJII;
        if (iCastSource != null) {
            iCastSource.getMsg(serviceInfo, str, iSendResultListener);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final void send(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        Iterator it = ((CopyOnWriteArrayList) this.LJIJI).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.isEmpty(serviceInfo.protocols) && serviceInfo.protocols.contains(str2)) {
                synchronized (this.LJIIZILJ) {
                    for (String str3 : this.LJIIZILJ.keySet()) {
                        ICastSource iCastSource = this.LJIIZILJ.get(str3);
                        if (iCastSource != null && TextUtils.equals(str2, str3)) {
                            CastLogger castLogger = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str3);
                            sb.append(" send");
                            castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
                            iCastSource.send(serviceInfo, str, iSendResultListener);
                            return;
                        }
                    }
                }
            }
        }
        for (String str4 : this.LJIJJ) {
            if (!TextUtils.isEmpty(serviceInfo.protocols) && serviceInfo.protocols.contains(str4)) {
                synchronized (this.LJIJ) {
                    for (String str5 : this.LJIJ.keySet()) {
                        ICastSource iCastSource2 = this.LJIJ.get(str5);
                        if (iCastSource2 != null && TextUtils.equals(str4, str5)) {
                            CastLogger castLogger2 = this.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str5);
                            sb2.append(" send");
                            castLogger2.d("ByteCastSourceImpl", StringBuilderCache.release(sb2));
                            iCastSource2.send(serviceInfo, str, iSendResultListener);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.byted.cast.common.api.ICastSource
    public final void init(Context context, Config config, final IInitListener iInitListener) {
        String[] strArrSplit;
        com.byted.cast.common.Constants.attachAppContext(context);
        if (config == null) {
            if (iInitListener != null) {
                iInitListener.onError(17010011, "Init with null config");
                return;
            }
            return;
        }
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: deviceId: ");
        sb.append(config.getDeviceId());
        sb.append(", originDeviceId: ");
        sb.append(config.getOriginDeviceId());
        castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
        this.LJJJJJL.setProjectId(config.getProjectId());
        this.LIZ.init(config);
        this.LIZJ.initSessionID(config.getDeviceId(), config.getAppId(), config.getProjectId(), "source");
        this.LIZJ.init(context, config.getDeviceId(), config.getMonitor());
        this.LJ.initSessionID(config.getProjectId());
        this.LIZJ.sendByteCastAuthEvent("start", -1);
        this.LJ.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH, new HashMap<String, String>() { // from class: com.ss.cast.source.ByteCastSourceImpl.1
            {
                put("state", "start");
                put("origin_from", "0");
            }
        });
        if (TextUtils.isEmpty(config.getProjectId())) {
            if (iInitListener != null) {
                iInitListener.onError(17010019, "Init with empty projectId");
                return;
            }
            return;
        }
        NetworkManager.start(com.byted.cast.common.Constants.sAppContext, this.LJJJJJL);
        if (!TextUtils.isEmpty(config.getChromeCastId())) {
            Utils.setChromeCastId(config.getChromeCastId());
        }
        boolean zIsEnableDebug = config.isEnableDebug();
        CastLogger castLogger2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Is debug open? ");
        sb2.append(zIsEnableDebug);
        castLogger2.i("ByteCastSourceImpl", StringBuilderCache.release(sb2));
        String serviceName = config.getServiceName();
        CastLogger castLogger3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("config serviceName is ");
        sb3.append(serviceName);
        castLogger3.d("ByteCastSourceImpl", StringBuilderCache.release(sb3));
        if (!TextUtils.isEmpty(serviceName)) {
            this.LJJI = serviceName;
        }
        com.byted.cast.common.Constants.isDebugMode = zIsEnableDebug;
        this.LIZIZ.setEnable(zIsEnableDebug);
        config.isStartUsbServer();
        String localProtocols = config.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols)) {
            CastLogger castLogger4 = this.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("parseProtocols: ");
            sb4.append(localProtocols);
            castLogger4.i("ByteCastSourceImpl", StringBuilderCache.release(sb4));
            if (!TextUtils.isEmpty(localProtocols) && (strArrSplit = localProtocols.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 1) {
                ((CopyOnWriteArrayList) this.LJJIII).clear();
                ((CopyOnWriteArrayList) this.LJIJI).clear();
                this.LJIJJ = new CopyOnWriteArrayList();
                for (String str : strArrSplit) {
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -2023507661:
                                if (str.equals("LeLink")) {
                                    ((CopyOnWriteArrayList) this.LJIJI).add(str);
                                    ((CopyOnWriteArrayList) this.LJIJJ).add(str);
                                    break;
                                } else {
                                    continue;
                                }
                            case -1803213502:
                                if (str.equals("ByteLink")) {
                                    ((CopyOnWriteArrayList) this.LJIJJ).add(str);
                                    break;
                                } else {
                                    continue;
                                }
                            case -1407073126:
                                if (!str.equals("WebOSTV")) {
                                    break;
                                }
                                break;
                            case 2098032:
                                if (!str.equals("DIAL")) {
                                    break;
                                }
                                break;
                            case 457686803:
                                if (!str.equals("BDCloud")) {
                                    break;
                                }
                                break;
                            case 483315961:
                                if (!str.equals("ChromeCast")) {
                                    break;
                                }
                                break;
                            case 559962094:
                                if (!str.equals("SmartView")) {
                                    break;
                                }
                                break;
                            case 1954424701:
                                if (!str.equals("BDDLNA")) {
                                    break;
                                }
                                break;
                            case 1954691932:
                                if (!str.equals("BDLink")) {
                                    break;
                                }
                                break;
                        }
                        ((CopyOnWriteArrayList) this.LJIJI).add(str);
                    }
                }
                ((CopyOnWriteArrayList) this.LJJIII).addAll(Arrays.asList(strArrSplit));
                CastLogger castLogger5 = this.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("parseProtocols: protocols: ");
                sb5.append(this.LJJIII);
                castLogger5.i("ByteCastSourceImpl", StringBuilderCache.release(sb5));
            }
        }
        if (!config.isInitialModeBind()) {
            setLogger(config.getLogger());
            setLibraryLoader(config.getLibraryLoader());
            IAppCommonDataListener commonDataListener = config.getCommonDataListener();
            if (commonDataListener != null) {
                this.LIZJ.setAppCommonDataListener(commonDataListener);
                this.LJ.setAppCommonDataListener(commonDataListener);
            }
            this.LJJJJIZL = config.getDlnaXMLParserKeys();
            if (!this.LJJIJL && config.getBindSdkInfoListeners() != null && config.getBindSdkInfoListeners().size() > 0) {
                for (IBindSdkInfoListener iBindSdkInfoListener : config.getBindSdkInfoListeners()) {
                    if (iBindSdkInfoListener != null) {
                        ((CopyOnWriteArrayList) this.LJJIJLIJ).add(new C2212281BbT(this, iBindSdkInfoListener));
                    }
                }
                this.LJJIJL = true;
            }
        }
        IClient iClient = this.LJIILL;
        if (iClient != null) {
            iClient.init(context);
        }
        this.LJJIIZI = new ConcurrentSubject<>();
        if (TextUtils.equals(this.LJJJIL, ProfileManager.VERSION) && this.LJJJI == null) {
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
            this.LJJJI = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.scheduleAtFixedRate(new ARunnableS383S0100000_47(this, 9), 0L, 1000L, TimeUnit.MILLISECONDS);
        }
        String localProtocols2 = config.getLocalProtocols();
        if (!TextUtils.isEmpty(localProtocols2)) {
            if (this.LJII != null && (localProtocols2.contains("BDLink") || localProtocols2.contains("DIAL"))) {
                this.LJII.init(context, config, iInitListener);
            }
            if (this.LJFF != null && (localProtocols2.contains("BDDLNA") || localProtocols2.contains("DIAL"))) {
                this.LJFF.init(context, config, iInitListener);
            }
            if (this.LJI != null && localProtocols2.contains("LeLink")) {
                this.LJI.init(context, config, new IInitListener() { // from class: X.1Bbb
                    @Override // com.byted.cast.common.config.IInitListener
                    public final void onFail(int i, String str2, Exception exc) {
                    }

                    @Override // com.byted.cast.common.config.IInitListener
                    public final void onSuccess() {
                        this.LIZ.LIZIZ.d("ByteCastSourceImpl", "lelink bind success");
                        ByteCastSourceImpl.LJJJLL = true;
                    }

                    @Override // com.byted.cast.common.config.IInitListener
                    public final void onError(int i, String str2) {
                        this.LIZ.LIZIZ.d("ByteCastSourceImpl", "lelink bind error");
                        ByteCastSourceImpl.LJJJLL = false;
                    }
                });
            }
            if (this.LJIIIIZZ != null && localProtocols2.contains("ByteLink")) {
                this.LJIIIIZZ.init(context, config, new IInitListener() { // from class: X.1Bbo
                    @Override // com.byted.cast.common.config.IInitListener
                    public final void onError(int i, String str2) {
                    }

                    @Override // com.byted.cast.common.config.IInitListener
                    public final void onFail(int i, String str2, Exception exc) {
                    }

                    @Override // com.byted.cast.common.config.IInitListener
                    public final void onSuccess() {
                    }
                });
            }
            if (this.LJIIJ != null && localProtocols2.contains("ChromeCast")) {
                this.LJIIJ.init(context, config, iInitListener);
            }
            if (this.LJIIJJI != null && localProtocols2.contains("BDCloud")) {
                this.LJIIJJI.init(context, config, iInitListener);
            }
            if (this.LJIIL != null && localProtocols2.contains("SmartView")) {
                this.LJIIL.init(context, config, iInitListener);
            }
            if (this.LJIILIIL != null && localProtocols2.contains("DIAL")) {
                this.LJIILIIL.init(context, config, iInitListener);
            }
            if (this.LJIILJJIL != null && localProtocols2.contains("WebOSTV")) {
                this.LJIILJJIL.init(context, config, iInitListener);
            }
        }
        ICastSource iCastSource = this.LJIIIZ;
        if (iCastSource != null) {
            iCastSource.init(context, config, iInitListener);
        }
        CastLogger castLogger6 = this.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("wifi-p2p isEnableWifiP2PSearch:");
        sb6.append(this.LIZ.getInitConfig().isEnableWifiP2PSearch());
        sb6.append("，wifiP2PManager：");
        sb6.append(this.LJIILLIIL);
        castLogger6.d("ByteCastSourceImpl", StringBuilderCache.release(sb6));
        C2212221BbN c2212221BbN = this.LJIILLIIL;
        if (c2212221BbN != null) {
            c2212221BbN.LIZIZ(context, this.LJIJJLI);
        }
        this.LJIIZILJ.clear();
        this.LJIJ.clear();
        if (config.isInitialModeBind()) {
            this.LIZIZ.i("ByteCastSourceImpl", "local verify");
            config.getDeviceId();
            this.LIZIZ.i("ByteCastSourceImpl", "setAuthByLocalOption");
            LIZIZ();
            LIZJ();
            CastLogger castLogger7 = this.LIZIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("set protocols by local protocols: ");
            sb7.append(this.LJJIII);
            castLogger7.d("ByteCastSourceImpl", StringBuilderCache.release(sb7));
            CastMonitor castMonitor = this.LIZJ;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("pkg:");
            sb8.append(context.getPackageName());
            sb8.append(",protocols:");
            sb8.append(this.LJJIII);
            castMonitor.sendSourceEvent("ByteCast_Source_Auth_LOCAL", StringBuilderCache.release(sb8));
            this.LJJII = true;
            this.LJIL.execute(new Runnable() { // from class: X.1BbP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CastLogger castLogger8 = this.b.LIZIZ;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("set Auth by local, bind sdk info listener size:");
                    sb9.append(((CopyOnWriteArrayList) this.b.LJJIJLIJ).size());
                    castLogger8.d("ByteCastSourceImpl", StringBuilderCache.release(sb9));
                    IInitListener iInitListener2 = iInitListener;
                    if (iInitListener2 != null) {
                        iInitListener2.onSuccess();
                    }
                    Iterator it = ((CopyOnWriteArrayList) this.b.LJJIJLIJ).iterator();
                    while (it.hasNext()) {
                        ((IBindSdkInfoListener) it.next()).onByteCastSuccess();
                    }
                }
            });
        } else {
            this.LIZIZ.i("ByteCastSourceImpl", "license verify");
            CastLogger castLogger8 = this.LIZIZ;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("authByLicense: projectId: ");
            sb9.append(config.getProjectId());
            castLogger8.i("ByteCastSourceImpl", StringBuilderCache.release(sb9));
            if (this.LJJ == null) {
                this.LJJ = ContextManager.getAuthManager(this.LJJJJJL);
            }
            this.LJJ.init(config.getProjectId());
            this.LJJ.verifyLicense(config.getLicensePath(), new C2212081Bb9(this, iInitListener));
        }
        getVersion();
        SourceDeviceInfo sourceDeviceInfo = new SourceDeviceInfo();
        sourceDeviceInfo.name = config.getServiceName();
        sourceDeviceInfo.deviceId = config.getDeviceId();
        sourceDeviceInfo.appId = config.getAppId();
        sourceDeviceInfo.userId = config.getUserId();
        sourceDeviceInfo.sessionId = this.LJ.sessionID;
        sourceDeviceInfo.version = "6.72.0.17";
        sourceDeviceInfo.ping = 1;
        sourceDeviceInfo.codecsDetection = config.getDisPlayTypes();
        this.LJJIIZ.saveLocalSourceDeviceInfo(context, sourceDeviceInfo);
    }
}
