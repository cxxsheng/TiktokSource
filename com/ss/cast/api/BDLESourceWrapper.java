package com.ss.cast.api;

import X.C21758119yq;
import X.C2211511BaE;
import X.C2211531BaG;
import X.C2211611BaO;
import X.C2211651BaS;
import X.C2211741Bab;
import X.C2211811Bai;
import X.InterfaceC2211691BaW;
import android.content.Context;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.IPlayerListener;
import com.byted.cast.common.api.IRegisterResultListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.api.ISurfaceListener;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.StatusInfo;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.common.utils.CommandUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.command.bean.impl.request.AddDramaListRequest;
import com.ss.cast.command.bean.impl.request.AddVolumeRequest;
import com.ss.cast.command.bean.impl.request.ClearDramaListRequest;
import com.ss.cast.command.bean.impl.request.DeleteDramaListRequest;
import com.ss.cast.command.bean.impl.request.GetDeviceInfoRequest;
import com.ss.cast.command.bean.impl.request.GetMediaInfoRequest;
import com.ss.cast.command.bean.impl.request.GetStatusInfoRequest;
import com.ss.cast.command.bean.impl.request.GetVolumeRequest;
import com.ss.cast.command.bean.impl.request.PauseRequest;
import com.ss.cast.command.bean.impl.request.PlayDramaIdRequest;
import com.ss.cast.command.bean.impl.request.PlayDramaListRequest;
import com.ss.cast.command.bean.impl.request.PlayNextDramaRequest;
import com.ss.cast.command.bean.impl.request.PlayPreDramaRequest;
import com.ss.cast.command.bean.impl.request.ResumeRequest;
import com.ss.cast.command.bean.impl.request.SeekRequest;
import com.ss.cast.command.bean.impl.request.SetDanmakuRequest;
import com.ss.cast.command.bean.impl.request.SetInheritConfigRequest;
import com.ss.cast.command.bean.impl.request.SetLoopModeRequest;
import com.ss.cast.command.bean.impl.request.SetResolutionRequest;
import com.ss.cast.command.bean.impl.request.SetSkipInfoRequest;
import com.ss.cast.command.bean.impl.request.SetSpeedRequest;
import com.ss.cast.command.bean.impl.request.SetStretchModeRequest;
import com.ss.cast.command.bean.impl.request.SetSubtitleRequest;
import com.ss.cast.command.bean.impl.request.SetVolumeRequest;
import com.ss.cast.command.bean.impl.request.StopRequest;
import com.ss.cast.command.bean.impl.request.SubVolumeRequest;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLESourceWrapper implements ICastSource {
    public C2211651BaS impl;

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void addOutputSurface(Surface surface) {
        ICastSource.CC.$default$addOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void changeCameraID(int i) {
        ICastSource.CC.$default$changeCameraID(this, i);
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
    public final /* synthetic */ void getMsg(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        ICastSource.CC.$default$getMsg(this, serviceInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ Object getOption(int i, Object... objArr) {
        return ICastSource.CC.$default$getOption(this, i, objArr);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ ServiceInfo getServiceInfo() {
        return ICastSource.CC.$default$getServiceInfo(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ DeviceInfo getSinkDeviceInfo(String str, int i) {
        return ICastSource.CC.$default$getSinkDeviceInfo(this, str, i);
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
    public String getVersion() {
        return "";
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onNetworkChangeReady() {
        ICastSource.CC.$default$onNetworkChangeReady(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void onSsdpDeviceOffline(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onSsdpDeviceOffline(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ boolean ping(String str, int i) {
        return ICastSource.CC.$default$ping(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void play(ServiceInfo serviceInfo, Uri uri, int i) {
        ICastSource.CC.$default$play(this, serviceInfo, uri, i);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void register(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        ICastSource.CC.$default$register(this, serviceInfo, iRegisterResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void removeOutputSurface(Surface surface) {
        ICastSource.CC.$default$removeOutputSurface(this, surface);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void send(ServiceInfo serviceInfo, String str, ISendResultListener iSendResultListener) {
        ICastSource.CC.$default$send(this, serviceInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        ICastSource.CC.$default$sendData(this, i, bArr, j, j2, j3, j4);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ String sendSync(ServiceInfo serviceInfo, String str) {
        return ICastSource.CC.$default$sendSync(this, serviceInfo, str);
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
    public final /* synthetic */ void setInputSurfaceCallback(ISurfaceListener iSurfaceListener) {
        ICastSource.CC.$default$setInputSurfaceCallback(this, iSurfaceListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setLibraryLoader(ILibraryLoader iLibraryLoader) {
        ICastSource.CC.$default$setLibraryLoader(this, iLibraryLoader);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setLogger(ILogger iLogger) {
        ICastSource.CC.$default$setLogger(this, iLogger);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMediaProjection(MediaProjection mediaProjection) {
        ICastSource.CC.$default$setMediaProjection(this, mediaProjection);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setMessageListener(IMessageListener iMessageListener) {
        ICastSource.CC.$default$setMessageListener(this, iMessageListener);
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
    public final /* synthetic */ void setOption(int i, Object... objArr) {
        ICastSource.CC.$default$setOption(this, i, objArr);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPlayerListener(IPlayerListener iPlayerListener) {
        ICastSource.CC.$default$setPlayerListener(this, iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void setPrivateChannel(String str) {
        ICastSource.CC.$default$setPrivateChannel(this, str);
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
    public final /* synthetic */ void setShouldRestartBrowse(boolean z) {
        ICastSource.CC.$default$setShouldRestartBrowse(this, z);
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
    public final /* synthetic */ void setSurfaceFillType(int i) {
        ICastSource.CC.$default$setSurfaceFillType(this, i);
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
    public final /* synthetic */ void startSsdpBrowse() {
        ICastSource.CC.$default$startSsdpBrowse(this);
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
    public final /* synthetic */ void stopSsdpBrowse() {
        ICastSource.CC.$default$stopSsdpBrowse(this);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public final /* synthetic */ void unregister(ServiceInfo serviceInfo, IRegisterResultListener iRegisterResultListener) {
        ICastSource.CC.$default$unregister(this, serviceInfo, iRegisterResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void destroy() {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startBrowse() {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopBrowse() {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stopServer() {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void addVolume() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "addVolume");
        c2211651BaS.LJIILIIL(new AddVolumeRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void clearDramaList() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "ClearDramaList");
        c2211651BaS.LJIILIIL(new ClearDramaListRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void pause() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "pause");
        c2211651BaS.LJIILIIL(new PauseRequest(null), null);
        c2211651BaS.LIZ.LJ = false;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playNextDrama() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "PlayNextDrama");
        c2211651BaS.LJIILIIL(new PlayNextDramaRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playPreDrama() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "PlayPreDrama");
        c2211651BaS.LJIILIIL(new PlayPreDramaRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void resume() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "resume");
        c2211651BaS.LJIILIIL(new ResumeRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void stop() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "stop");
        c2211651BaS.LJIILIIL(new StopRequest(null), null);
        c2211651BaS.LIZ.LJ = false;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void subVolume() {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "subVolume");
        c2211651BaS.LJIILIIL(new SubVolumeRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void onDiskCacheFoundService(ServiceInfo serviceInfo) {
        ICastSource.CC.$default$onDiskCacheFoundService(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void connect(ServiceInfo serviceInfo) {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public boolean disConnect(ServiceInfo serviceInfo) {
        this.impl.getClass();
        return false;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setBrowseResultListener(IBrowseListener iBrowseListener) {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setConnectListener(IConnectListener iConnectListener) {
        this.impl.LJIILLIIL = iConnectListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.impl.LJ = iMediaInfoListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSinkRuntimeInfoListener(ISinkRuntimeInfoListener iSinkRuntimeInfoListener) {
        this.impl.LJJI = iSinkRuntimeInfoListener;
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void startServer(String str) {
        this.impl.getClass();
    }

    public BDLESourceWrapper(ContextManager.CastContext castContext) {
        this.impl = new C2211651BaS(castContext);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getVolume(IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        c2211651BaS.LJIILIIL(new GetVolumeRequest(null), iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setPlayerListener(com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        c2211651BaS.LJIILL = new C2211811Bai(iPlayerListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeDanmakuSetting(DanmakuBean danmakuBean) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.i("AbstractSourceControl", "changeDanmakuSetting");
        c2211651BaS.LJIILIIL(new SetDanmakuRequest(null, danmakuBean), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void deleteDramaList(List<String> list) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "DeleteDramaList");
        c2211651BaS.LJIILIIL(new DeleteDramaListRequest(null, list), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeResolution(Resolution resolution) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "changeResolution");
        if (resolution == null) {
            c2211651BaS.LJIIJ.w("AbstractSourceControl", "changeResolution fail, resolution is null.");
            if (TextUtils.equals("BDLE", "SmartView")) {
                c2211651BaS.LJ(29100902, "SmartView resolution error invalid info");
                return;
            }
            return;
        }
        c2211651BaS.LJIILIIL(new SetResolutionRequest(null, resolution), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void changeSpeed(Speed speed) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "changeSpeed");
        if (speed == null) {
            c2211651BaS.LJIIJ.w("AbstractSourceControl", "changeSpeed fail, speed is null.");
            if (TextUtils.equals("BDLE", "SmartView")) {
                c2211651BaS.LJ(29101002, "SmartView speed error invalid info");
                return;
            }
            return;
        }
        c2211651BaS.LJIILIIL(new SetSpeedRequest(null, speed.getSpeed()), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getMediaInfo(ServiceInfo serviceInfo) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.i("AbstractSourceControl", "getMediaInfo");
        if (serviceInfo != null) {
            String string = UUID.randomUUID().toString();
            GetMediaInfoRequest getMediaInfoRequest = new GetMediaInfoRequest(string);
            C2211511BaE c2211511BaE = new C2211511BaE(getMediaInfoRequest, null);
            c2211511BaE.LIZJ = serviceInfo;
            ((ConcurrentHashMap) c2211651BaS.LJIJ).put(string, c2211511BaE);
            c2211651BaS.LJIILJJIL(string);
            c2211651BaS.LJIIL(serviceInfo, getMediaInfoRequest, false);
            return;
        }
        c2211651BaS.LJIILIIL(new GetMediaInfoRequest(null), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void play(PlayerInfo playerInfo) {
        C2211651BaS c2211651BaS = this.impl;
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play playerInfo:");
        sb.append(playerInfo);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        c2211651BaS.LJIIIIZZ = playerInfo.getServiceInfo();
        c2211651BaS.LJJIFFI = 0;
        c2211651BaS.LJFF(playerInfo, null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setVolume(int i) {
        C2211651BaS c2211651BaS = this.impl;
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVolume volume:");
        sb.append(i);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        c2211651BaS.LJIILIIL(new SetVolumeRequest(null, i), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSkip(int i, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        c2211651BaS.LJIILIIL(new SetSkipInfoRequest(null, i), iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setStretchMode(int i, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        c2211651BaS.LJIILIIL(new SetStretchModeRequest(null, i), iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setRepeatMode(int i, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        if (iResultListener != null) {
            c2211651BaS.LJIILIIL(new SetLoopModeRequest(null, i, 0), iResultListener);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setSubtitle(Subtitle subtitle, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        if (subtitle != null) {
            c2211651BaS.LJIILIIL(new SetSubtitleRequest(null, subtitle), iResultListener);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getSinkDeviceInfo(ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.i("AbstractSourceControl", "getSinkDeviceInfo");
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serviceInfo: ");
        sb.append(serviceInfo);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        c2211651BaS.LJIIZILJ = iSinkDeviceInfoListener;
        c2211651BaS.LIZIZ(iSinkDeviceInfoListener, serviceInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        String string;
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        if (iResultListener != null) {
            if (serviceInfo != null) {
                string = UUID.randomUUID().toString();
            } else {
                string = null;
            }
            GetMediaInfoRequest getMediaInfoRequest = new GetMediaInfoRequest(string);
            C2211611BaO c2211611BaO = new C2211611BaO(c2211651BaS, iResultListener, serviceInfo);
            if (serviceInfo != null) {
                C2211511BaE c2211511BaE = new C2211511BaE(getMediaInfoRequest, c2211611BaO);
                c2211511BaE.LIZJ = serviceInfo;
                ((ConcurrentHashMap) c2211651BaS.LJIJ).put(string, c2211511BaE);
                c2211651BaS.LJIILJJIL(string);
                c2211651BaS.LJIIL(serviceInfo, getMediaInfoRequest, false);
                return;
            }
            c2211651BaS.LJIILIIL(getMediaInfoRequest, c2211611BaO);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.i("AbstractSourceControl", "getStatusInfo");
        if (serviceInfo != null) {
            String string = UUID.randomUUID().toString();
            GetStatusInfoRequest getStatusInfoRequest = new GetStatusInfoRequest(string);
            C2211511BaE c2211511BaE = new C2211511BaE(getStatusInfoRequest, iResultListener);
            c2211511BaE.LIZJ = serviceInfo;
            ((ConcurrentHashMap) c2211651BaS.LJIJ).put(string, c2211511BaE);
            c2211651BaS.LJIILJJIL(string);
            c2211651BaS.LJIIL(serviceInfo, getStatusInfoRequest, false);
            return;
        }
        c2211651BaS.LJIILIIL(new GetStatusInfoRequest(null), iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playDramaId(String str, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayDramaId, dramaId: ");
        sb.append(str);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        if (ContextManager.getConfigManager(c2211651BaS.LJIIIZ).getInitConfig().isEnablePrivateProtPlayOpt()) {
            c2211651BaS.LJIJJLI = null;
        }
        c2211651BaS.LJIILIIL(new PlayDramaIdRequest(null, c2211651BaS.LJIILIIL, str), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setInheritConfig(int i, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInheritConfig inheritConfig:");
        sb.append(i);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        c2211651BaS.LJIILIIL(new SetInheritConfigRequest(null, i), null);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void play(PlayerInfo playerInfo, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play playerInfo:");
        sb.append(playerInfo);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        c2211651BaS.LJIIIIZZ = playerInfo.getServiceInfo();
        c2211651BaS.LJJIFFI = 0;
        c2211651BaS.LJFF(playerInfo, iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void resetConnect(ServiceInfo serviceInfo, final IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        if (serviceInfo != null) {
            if (c2211651BaS.LJIIIIZZ != null) {
                if (!TextUtils.equals(c2211651BaS.LJIIIIZZ.serviceIdentifierUDN, serviceInfo.serviceIdentifierUDN)) {
                    if (iResultListener != null) {
                        iResultListener.onFail(31000001, "not same device");
                        return;
                    }
                    return;
                }
                C2211741Bab c2211741Bab = c2211651BaS.LJJIII;
                if (c2211741Bab == null) {
                    if (iResultListener == null) {
                        return;
                    }
                    iResultListener.onFail(31000002, "socket manager is null");
                    return;
                }
                if (!c2211741Bab.LIZJ() && iResultListener != null) {
                    iResultListener.onFail(31000002, "socket is not connected");
                }
                c2211651BaS.LJIIIIZZ.ip = serviceInfo.ip;
                c2211651BaS.LJIIIIZZ.port = serviceInfo.port;
                c2211651BaS.LJIIZILJ(new InterfaceC2211691BaW() { // from class: X.1Bad
                    @Override // X.InterfaceC2211691BaW
                    public final void onDisconnected() {
                    }

                    @Override // X.InterfaceC2211691BaW
                    public final void onConnected() {
                        IResultListener iResultListener2 = iResultListener;
                        if (iResultListener2 != null) {
                            iResultListener2.onSuccess();
                        }
                    }

                    @Override // X.InterfaceC2211691BaW
                    public final void onError(int i, String str) {
                        IResultListener iResultListener2 = iResultListener;
                        if (iResultListener2 != null) {
                            iResultListener2.onFail(i, str);
                        }
                    }
                });
                return;
            }
        } else {
            c2211651BaS.getClass();
        }
        if (iResultListener == null) {
            return;
        }
        iResultListener.onFail(31000000, "service info is null");
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void seekTo(long j, int i) {
        C2211651BaS c2211651BaS = this.impl;
        CastLogger castLogger = c2211651BaS.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo progress:");
        sb.append(j);
        sb.append(", tag:");
        sb.append(i);
        castLogger.d("AbstractSourceControl", StringBuilderCache.release(sb));
        c2211651BaS.LJIILIIL(new SeekRequest(null, j), null);
        StatusInfo statusInfo = new StatusInfo();
        statusInfo.setStatus("PLAYING");
        statusInfo.setDuration(c2211651BaS.LIZ.LIZLLL);
        statusInfo.setPosition(j);
        c2211651BaS.LJII(statusInfo);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void init(Context context, Config config, IInitListener iInitListener) {
        this.impl.getClass();
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void setLoopMode(int i, int i2, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        c2211651BaS.LJIILIIL(new SetLoopModeRequest(null, i, i2), iResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.getClass();
        if (dramaBeanArr != null && dramaBeanArr.length != 0 && iResultListener != null) {
            c2211651BaS.LJIILIIL(new AddDramaListRequest(null, Arrays.asList(dramaBeanArr), str), iResultListener);
        }
    }

    @Override // com.byted.cast.common.api.ICastSource
    public int detect(ServiceInfo serviceInfo, int i, int i2) throws InterruptedException {
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "detectDevice");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final int[] iArr = {-1};
        SourceDeviceInfo sourceDeviceInfo = (SourceDeviceInfo) ContextManager.getDeviceInfoManager(c2211651BaS.LJIIIZ).getLocalDeviceInfo();
        if (TextUtils.equals("BDLE", "DIAL")) {
            sourceDeviceInfo.deviceId = null;
            sourceDeviceInfo.userId = null;
            sourceDeviceInfo.appId = null;
        }
        sourceDeviceInfo.copyright = "BDLE/1.0";
        if (C2211531BaG.LIZIZ(c2211651BaS.LJIIIZ)) {
            C21758119yq.LIZIZ(c2211651BaS.LJIIIZ, sourceDeviceInfo);
        }
        String string = UUID.randomUUID().toString();
        GetDeviceInfoRequest getDeviceInfoRequest = new GetDeviceInfoRequest(string, sourceDeviceInfo);
        C2211511BaE c2211511BaE = new C2211511BaE(getDeviceInfoRequest, new IResultListener() { // from class: X.1Bah
            @Override // com.byted.cast.common.api.IResultListener
            public final /* synthetic */ void onSuccess(Object obj) {
                IResultListener.CC.$default$onSuccess(this, obj);
            }

            @Override // com.byted.cast.common.api.IResultListener
            public final void onSuccess() {
                iArr[0] = 0;
                countDownLatch.countDown();
            }

            @Override // com.byted.cast.common.api.IResultListener
            public final void onFail(int i3, String str) {
                iArr[0] = i3;
                countDownLatch.countDown();
            }
        });
        c2211511BaE.LIZJ = serviceInfo;
        ((ConcurrentHashMap) c2211651BaS.LJIJ).put(string, c2211511BaE);
        c2211651BaS.LJIIL(serviceInfo, getDeviceInfoRequest, false);
        try {
            countDownLatch.await(15L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.com9.api.AbstractSourceControl", "det1", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return iArr[0];
    }

    @Override // com.byted.cast.common.api.ICastSource
    public void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener) throws JSONException {
        String str2;
        String str3;
        C2211651BaS c2211651BaS = this.impl;
        c2211651BaS.LJIIJ.d("AbstractSourceControl", "playDramaList");
        if (serviceInfo != null) {
            str2 = serviceInfo.connectID;
        } else {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = c2211651BaS.LJIIJJI.sourceConnectID;
        }
        c2211651BaS.LJIILIIL = str2;
        if (TextUtils.isEmpty(str)) {
            if (!list.isEmpty() && list.get(0) != null) {
                str = list.get(0).getDramaId();
            } else {
                str = null;
            }
        }
        c2211651BaS.LJIILIIL(new PlayDramaListRequest(null, str2, list, str), iResultListener);
        C2211811Bai c2211811Bai = c2211651BaS.LJIILL;
        if (c2211811Bai != null) {
            c2211811Bai.onDramaId(serviceInfo, str);
            c2211651BaS.LJIILL.onDramaList(serviceInfo, CommandUtils.transferDramaListToArray(list));
        }
        CastMonitor castMonitor = c2211651BaS.LJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartView play Drama set list:");
        sb.append(list);
        String strRelease = StringBuilderCache.release(sb);
        String str4 = c2211651BaS.LJIIJJI.sourceConnectID;
        if (c2211651BaS.LJIIIIZZ != null && (str3 = c2211651BaS.LJIIIIZZ.connectID) != null) {
            str4 = str3;
        }
        castMonitor.sendSourceEvent("bytecast_drama_set_url", strRelease, str4);
        SourceMonitor sourceMonitor = c2211651BaS.LJIIL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SmartView play Drama set list:");
        sb2.append(list);
        sourceMonitor.LJIIL("SmartView", "set_url", StringBuilderCache.release(sb2));
    }
}
