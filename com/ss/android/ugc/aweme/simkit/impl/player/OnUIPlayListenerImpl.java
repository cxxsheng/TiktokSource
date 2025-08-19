package com.ss.android.ugc.aweme.simkit.impl.player;

import X.C13U1;
import X.C13UG;
import X.C13Z5;
import X.C13ZA;
import X.C13ZX;
import X.C20059413Tx;
import X.C20074313Zq;
import X.C20074413Zr;
import X.C20089813cL;
import X.C20090013cN;
import X.InterfaceC1662260tFV;
import X.RunnableC20122313ha;
import Y.ACallableS0S1401000_40;
import Y.ACallableS24S1100000_40;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.api.ISimReporterListener;
import com.ss.android.ugc.aweme.simkit.impl.reporter.SimReporterImpl;
import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class OnUIPlayListenerImpl implements OnUIPlayListener, OnPreRenderListener {
    public static final ExecutorService k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static final LinkedHashMap<String, HashMap<String, Object>> l = new LinkedHashMap<String, HashMap<String, Object>>() { // from class: com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, HashMap<String, Object>> entry) {
            if (size() > 10) {
                return true;
            }
            return false;
        }
    };
    public int a;
    public HashMap<String, Object> b;
    public IPlayListener c;
    public final List<IPlayListener> d = new CopyOnWriteArrayList();
    public ISimReporterListener e;
    public final InterfaceC1662260tFV f;
    public final ISimPlayer g;
    public final ISimPlayer.IVideoInfoProvider h;
    public boolean i;
    public String j;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayRelease(str);
        }
    }

    public static HashMap LIZ(String str) {
        if (str == null) {
            return null;
        }
        return l.get(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onBuffering(z);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayCompletedFirstTime(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayPause(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayPause(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayProgressChange(f);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayProgressChange(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final void onPreRenderReady(String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPreRenderReady(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((OnPreRenderListener) it.next()).onPreRenderReady(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onRenderReady(playerEvent);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onRenderReady(playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onDecoderBuffering(z);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            iVideoInfoProvider.stopSamplePlayProgress();
        }
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPausePlay(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPausePlay(str);
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReport()) {
            C13UG.LIZ().reportVideoPause(str, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayCompleted(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            iVideoInfoProvider.stopSamplePlayProgress();
        }
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayFailed(mediaError);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayFailed(mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPrepare: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayPrepare(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlaying(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlaying(str);
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReport()) {
            C13UG.LIZ().reportVideoPlaying(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(final String str) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPreparePlay(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPreparePlay(str);
        }
        ExecutorService executorService = k;
        if (executorService != null && PlayerSettingCenter.INSTANCE.isAsyncReportEvent()) {
            executorService.execute(new Runnable() { // from class: X.13gE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZIZ(str);
                }
            });
        } else {
            LIZIZ(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            iVideoInfoProvider.startSamplePlayProgress();
        }
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onRenderFirstFrame(playerFirstFrameEvent);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onRenderFirstFrame(playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrameFromResume: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onRenderFirstFrameFromResume(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onRenderFirstFrameFromResume(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            iVideoInfoProvider.startSamplePlayProgress();
        }
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onResumePlay(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onResumePlay(str);
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReport()) {
            C13UG.LIZ().reportVideoOnResume(str, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onRetryOnError(mediaError);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onRetryOnError(mediaError);
        }
    }

    public final void LIZIZ(String str) {
        SimVideoUrlModel simVideoUrlModelLJJIFFI;
        int iLJJLIIJ;
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            SimVideoUrlModel simVideoUrlModelLJJIFFI2 = iVideoInfoProvider.LJJIFFI(str);
            if (C13U1.LIZ().isCache(simVideoUrlModelLJJIFFI2)) {
                iLJJLIIJ = C13U1.LIZ().LJJLIIJ(simVideoUrlModelLJJIFFI2);
            } else if (PreloadSessionManager.LIZIZ.LIZ(str) == null) {
                iLJJLIIJ = -2;
            } else {
                iLJJLIIJ = -1;
            }
            this.a = iLJJLIIJ;
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReportVideoPlayRequest()) {
            HashMap<String, Object> mapLIZ = LIZ(str);
            if (mapLIZ != null) {
                this.b = mapLIZ;
            }
            int i = this.a;
            HashMap<String, Object> map = this.b;
            try {
                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                SimReporterImpl.LIZ.put(str, lValueOf);
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = this.h;
                if (iVideoInfoProvider2 == null) {
                    simVideoUrlModelLJJIFFI = null;
                } else {
                    simVideoUrlModelLJJIFFI = iVideoInfoProvider2.LJJIFFI(str);
                }
                C13UG.LIZ().reportVideoPlayStart(str, new ACallableS0S1401000_40(lValueOf, str, simVideoUrlModelLJJIFFI, i, this, map, 1));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.rep7.sim8", "rviree", "java/lang/Exception", ProfileManager.VERSION);
                if (C13ZA.LIZ()) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(final String str) {
        final SimVideoUrlModel simVideoUrlModelLJJIFFI;
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayStop(str);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayStop(str);
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReportVideoPlayEnd() && TextUtils.equals(str, this.j) && !this.i) {
            HashMap<String, Object> mapLIZ = LIZ(str);
            if (mapLIZ != null) {
                this.b = mapLIZ;
            }
            final HashMap<String, Object> map = this.b;
            try {
                final C20090013cN c20090013cN = new C20090013cN();
                final Long l2 = SimReporterImpl.LIZ.get(str);
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
                if (iVideoInfoProvider == null) {
                    simVideoUrlModelLJJIFFI = null;
                } else {
                    simVideoUrlModelLJJIFFI = iVideoInfoProvider.LJJIFFI(str);
                }
                C13UG.LIZ().reportVideoStop(str, new Callable<C13ZX>() { // from class: X.13ZR
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final C13ZX call() {
                        int i;
                        int iLJIIIZ;
                        float fLJIIIZ;
                        JSONArray jSONArray;
                        IPlayer.VideoInfo videoInfoLJIIIIZZ;
                        C20094113d2 c20094113d2;
                        List<C20117813gr> listLIZ;
                        String strRelease;
                        List<SimBitRate> bitRate;
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = iVideoInfoProvider;
                        if (iVideoInfoProvider2 != null && iVideoInfoProvider2.LJIILIIL(str)) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider3 = iVideoInfoProvider;
                        int iLJJJJZI = -1;
                        if (iVideoInfoProvider3 == null) {
                            iLJIIIZ = -1;
                        } else {
                            iLJIIIZ = (int) iVideoInfoProvider3.LJIIIZ(11, str);
                        }
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider4 = iVideoInfoProvider;
                        if (iVideoInfoProvider4 == null) {
                            fLJIIIZ = 1.0f;
                        } else {
                            fLJIIIZ = iVideoInfoProvider4.LJIIIZ(12, str);
                        }
                        SimVideoUrlModel simVideoUrlModel = simVideoUrlModelLJJIFFI;
                        List<C13UU> listLJJJI = null;
                        if (simVideoUrlModel != null && (bitRate = simVideoUrlModel.getBitRate()) != null && bitRate.size() > 0) {
                            jSONArray = new JSONArray();
                            Iterator<SimBitRate> it2 = bitRate.iterator();
                            while (it2.hasNext()) {
                                jSONArray.put(it2.next().getGearName());
                            }
                        } else {
                            jSONArray = null;
                        }
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider5 = iVideoInfoProvider;
                        if (iVideoInfoProvider5 != null) {
                            videoInfoLJIIIIZZ = iVideoInfoProvider5.LJIIIIZZ(str);
                        } else {
                            videoInfoLJIIIIZZ = null;
                        }
                        C20084113bQ c20084113bQ = new C20084113bQ();
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider6 = this.h;
                        if (iVideoInfoProvider6 != null) {
                            c20084113bQ = iVideoInfoProvider6.LJJIL(str);
                        }
                        C20090013cN c20090013cN2 = c20090013cN;
                        LinkedHashMap<String, String> linkedHashMap = SimReporterImpl.LIZIZ;
                        c20090013cN2.LIZ.LIZ = linkedHashMap.containsKey(str) ? 1 : 0;
                        SimVideoUrlModel simVideoUrlModel2 = simVideoUrlModelLJJIFFI;
                        if (simVideoUrlModel2 != null) {
                            iLJJJJZI = C13U1.LIZ().LJJJJZI(simVideoUrlModel2);
                        }
                        long j = iLJJJJZI;
                        C13ZX c13zx = c20090013cN2.LIZ;
                        c13zx.LIZLLL = j;
                        c13zx.LJFF = i;
                        c13zx.LJIIIIZZ = iLJIIIZ;
                        c13zx.LJII = fLJIIIZ;
                        c20090013cN2.LIZ.LJIIJJI = C13U1.LIZ().LJJJJZ();
                        if (videoInfoLJIIIIZZ != null && videoInfoLJIIIIZZ.LIZLLL != null) {
                            c20094113d2 = new Object() { // from class: X.13d2
                            };
                        } else {
                            c20094113d2 = null;
                        }
                        c20090013cN2.LIZ.LJIILIIL = c20094113d2;
                        SimVideoUrlModel simVideoUrlModel3 = simVideoUrlModelLJJIFFI;
                        if (simVideoUrlModel3 != null) {
                            listLIZ = C13U1.LIZ().LIZ(simVideoUrlModel3);
                        } else {
                            listLIZ = null;
                        }
                        c20090013cN2.LIZ.LJIILJJIL = listLIZ;
                        if (PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2()) {
                            strRelease = SessionManager.LJJIIZ.LJIIJJI(str);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(l2);
                            sb.append("");
                            strRelease = StringBuilderCache.release(sb);
                        }
                        C13ZX c13zx2 = c20090013cN2.LIZ;
                        c13zx2.LJIIL = strRelease;
                        c13zx2.LJIILLIIL = jSONArray;
                        c13zx2.LJJIFFI = c20084113bQ.LIZIZ;
                        c13zx2.LJJIIJ = c20084113bQ.LJI;
                        c13zx2.LJJIIZI = c20084113bQ.LIZJ;
                        c13zx2.LJJIIZ = c20084113bQ.LIZ;
                        c13zx2.LJJIIJZLJL = c20084113bQ.LIZLLL;
                        c13zx2.LJJII = c20084113bQ.LJ;
                        c13zx2.LJJIII = c20084113bQ.LJFF;
                        SimVideoUrlModel simVideoUrlModel4 = simVideoUrlModelLJJIFFI;
                        if (simVideoUrlModel4 != null) {
                            listLJJJI = C13U1.LIZ().LJJJI(simVideoUrlModel4);
                        }
                        C13ZX c13zx3 = c20090013cN2.LIZ;
                        c13zx3.LJIILL = listLJJJI;
                        linkedHashMap.remove(str);
                        ISimReporterListener iSimReporterListener2 = this.e;
                        if (iSimReporterListener2 != null) {
                            c13zx3.LIZIZ(iSimReporterListener2.onReportPlayStop(str));
                        }
                        c13zx3.LIZIZ(map);
                        return c13zx3;
                    }
                }, map, new ACallableS24S1100000_40(this, str, 4), true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.rep7.sim8", "rvistoe", "java/lang/Exception", ProfileManager.VERSION);
                if (C13ZA.LIZ()) {
                    throw new RuntimeException(e);
                }
            }
            this.i = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onBufferedTimeMs(str, j);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onBufferedTimeMs(str, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onCompleteLoaded(str, z);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onCompleteLoaded(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onDecoderBuffering(str, z);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayCompleted(str, i);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayCompleted(str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayStop(str, jSONObject);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayStop(str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onRetryOnError(str, mediaError);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onRetryOnError(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onSeekEnd(str, z);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(final String str, boolean z) {
        final SimVideoUrlModel simVideoUrlModelLJJIFFI;
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onBuffering(str, z);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onBuffering(str, z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBuffering: ");
        sb.append(str);
        sb.append(", start:");
        sb.append(z);
        StringBuilderCache.release(sb);
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReportVideoPlayBuffering()) {
            HashMap<String, Object> mapLIZ = LIZ(str);
            if (mapLIZ != null) {
                this.b = mapLIZ;
            }
            final HashMap<String, Object> map = this.b;
            try {
                final Long l2 = SimReporterImpl.LIZ.get(str);
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
                if (iVideoInfoProvider == null) {
                    simVideoUrlModelLJJIFFI = null;
                } else {
                    simVideoUrlModelLJJIFFI = iVideoInfoProvider.LJJIFFI(str);
                }
                C13UG.LIZ().reportVideoBuffering(str, true, z, new Callable<C20074313Zq>() { // from class: X.13Zj
                    public final /* synthetic */ boolean b = true;

                    @Override // java.util.concurrent.Callable
                    public final C20074313Zq call() {
                        String strRelease;
                        C20059013Tt c20059013TtLJJLJLI = C13U1.LIZ().LJJLJLI(simVideoUrlModelLJJIFFI);
                        C20089713cK c20089713cK = new C20089713cK();
                        if (c20059013TtLJJLJLI != null) {
                            c20089713cK.LIZ.LJIIJJI = Double.valueOf((c20059013TtLJJLJLI.LIZ * 1.0f) / c20059013TtLJJLJLI.LIZJ);
                            c20089713cK.LIZ.LJIIL = Double.valueOf((c20059013TtLJJLJLI.LIZIZ * 1.0f) / c20059013TtLJJLJLI.LIZJ);
                            c20089713cK.LIZ.LJIIJ = Integer.valueOf(c20059013TtLJJLJLI.LIZJ);
                        }
                        c20089713cK.LIZ.LJII = this.b;
                        c20089713cK.LIZ.LJI = iVideoInfoProvider.LJIL();
                        if (PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2()) {
                            strRelease = SessionManager.LJJIIZ.LJIIJJI(str);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(l2);
                            sb2.append("");
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        c20089713cK.LIZ.LJIIIIZZ = strRelease;
                        c20089713cK.LIZ.LIZJ = iVideoInfoProvider.getCurrentPosition(str);
                        c20089713cK.LIZ.LIZIZ = iVideoInfoProvider.LJJIIJ(str);
                        c20089713cK.LIZ.LJ = C01VX.LIZ().getSpeedInKBps();
                        c20089713cK.LIZ.LJIIIZ = iVideoInfoProvider.getPlayerType().toString();
                        boolean zIsCache = C13U1.LIZ().isCache(simVideoUrlModelLJJIFFI);
                        C20074313Zq c20074313Zq = c20089713cK.LIZ;
                        c20074313Zq.LIZ = zIsCache ? 1 : 0;
                        ISimReporterListener iSimReporterListener2 = this.e;
                        if (iSimReporterListener2 != null) {
                            c20074313Zq.LIZIZ(iSimReporterListener2.onReportVideoBuffering(str, this.b));
                        }
                        c20074313Zq.LIZIZ(map);
                        return c20074313Zq;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.rep7.sim8", "rvibuf1e", "java/lang/Exception", ProfileManager.VERSION);
                if (C13ZA.LIZ()) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(final String str, final MediaError mediaError) {
        final SimVideoUrlModel simVideoUrlModelLJJIFFI;
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayFailed(str, mediaError);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayFailed(str, mediaError);
        }
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            iVideoInfoProvider.stopSamplePlayProgress();
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReportVideoPlayFailed()) {
            HashMap<String, Object> mapLIZ = LIZ(str);
            if (mapLIZ != null) {
                this.b = mapLIZ;
            }
            final HashMap<String, Object> map = this.b;
            try {
                final C20089813cL c20089813cL = new C20089813cL();
                final Long l2 = SimReporterImpl.LIZ.get(str);
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = this.h;
                if (iVideoInfoProvider2 == null) {
                    simVideoUrlModelLJJIFFI = null;
                } else {
                    simVideoUrlModelLJJIFFI = iVideoInfoProvider2.LJJIFFI(str);
                }
                C13UG.LIZ().reportPlayFailed(str, new Callable<C20074413Zr>() { // from class: X.13ZQ
                    /* JADX WARN: Removed duplicated region for block: B:48:0x017a  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0186  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x0197  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C20074413Zr call() {
                        /*
                            Method dump skipped, instructions count: 474
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C13ZQ.call():java.lang.Object");
                    }
                }, map, new ACallableS24S1100000_40(this, str, 2), true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.rep7.sim8", "rviplfae", "java/lang/Exception", ProfileManager.VERSION);
                if (C13ZA.LIZ()) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, final PlayerFirstFrameEvent playerFirstFrameEvent) {
        final SimVideoUrlModel simVideoUrlModelLJJIFFI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onRenderFirstFrame(str, playerFirstFrameEvent);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onRenderFirstFrame(str, playerFirstFrameEvent);
        }
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.h;
        if (iVideoInfoProvider != null) {
            iVideoInfoProvider.startSamplePlayProgress();
        }
        ISimReporterListener iSimReporterListener = this.e;
        if (iSimReporterListener != null && iSimReporterListener.canUseSimReportVideoPlayQuality()) {
            HashMap<String, Object> mapLIZ = LIZ(str);
            if (mapLIZ != null) {
                this.b = mapLIZ;
            }
            final int i = this.a;
            final HashMap<String, Object> map = this.b;
            try {
                final String id = playerFirstFrameEvent.getId();
                final int codecType = playerFirstFrameEvent.getCodecType();
                LinkedHashMap<String, Long> linkedHashMap = SimReporterImpl.LIZ;
                final Long lValueOf = linkedHashMap.get(id);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                    linkedHashMap.put(id, lValueOf);
                }
                SimReporterImpl.LIZIZ.put(id, id);
                C20059413Tx.LIZLLL.execute(new RunnableC20122313ha(true));
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = this.h;
                if (iVideoInfoProvider2 == null) {
                    simVideoUrlModelLJJIFFI = null;
                } else {
                    simVideoUrlModelLJJIFFI = iVideoInfoProvider2.LJJIFFI(id);
                }
                C13UG.LIZ().reportRenderFirstFrame(id, new Callable<C13Z5>() { // from class: X.13Z4
                    /* JADX WARN: Removed duplicated region for block: B:143:0x033d  */
                    /* JADX WARN: Removed duplicated region for block: B:156:0x0372  */
                    /* JADX WARN: Removed duplicated region for block: B:161:0x0392  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C13Z5 call() {
                        /*
                            Method dump skipped, instructions count: 937
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C13Z4.call():java.lang.Object");
                    }
                }, map, new ACallableS24S1100000_40(this, id, 3), true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.rep7.sim8", "rvifirfrae", "java/lang/Exception", ProfileManager.VERSION);
                if (C13ZA.LIZ()) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public OnUIPlayListenerImpl(IPlayListener iPlayListener, ISimPlayer iSimPlayer, InterfaceC1662260tFV interfaceC1662260tFV) {
        this.c = iPlayListener;
        this.g = iSimPlayer;
        this.f = interfaceC1662260tFV;
        if (iSimPlayer != null) {
            this.h = iSimPlayer.getVideoInfoProvider();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onSeekStart(str, i, f);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onSeekStart(str, i, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onVideoBitrateChanged(str, iResolution, i);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onVideoBitrateChanged(str, iResolution, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onVideoSizeChanged(str, i, i2);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onVideoSizeChanged(str, i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayProgressChange(str, j, j2);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerInternalEvent: ");
        sb.append(str);
        sb.append(", what:");
        sb.append(i);
        StringBuilderCache.release(sb);
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onPlayerInternalEvent(str, i, jSONObject);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onPlayerInternalEvent(str, i, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        if (i % 20 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBufferedPercent: ");
            sb.append(str);
            sb.append(", percent:");
            sb.append(i);
            StringBuilderCache.release(sb);
        }
        IPlayListener iPlayListener = this.c;
        if (iPlayListener != null) {
            iPlayListener.onBufferedPercent(str, j, i);
        }
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((IPlayListener) it.next()).onBufferedPercent(str, j, i);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBufferedPercent: ");
        sb2.append(str);
        sb2.append(", percent:");
        sb2.append(i);
        StringBuilderCache.release(sb2);
    }
}
