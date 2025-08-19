package com.ss.android.ugc.aweme.video.simplayer;

import X.C1312000k8Z;
import X.C137N;
import X.C13MG;
import X.C13NO;
import X.C13R3;
import X.C13VJ;
import X.C13XM;
import X.C13Y1;
import X.C13YC;
import X.C13ZK;
import X.C13ZO;
import X.C13ZS;
import X.C13ZV;
import X.C1685810trU;
import X.C1685820trV;
import X.C20059413Tx;
import X.C20073213Zf;
import X.C20079013ab;
import X.C20079913ak;
import X.C20080113am;
import X.C20080313ao;
import X.C20082813bD;
import X.C20084113bQ;
import X.C20091113cY;
import X.C20092513cm;
import X.C20094413d5;
import X.C20097913de;
import X.C20112813g3;
import X.C20124813hz;
import X.InterfaceC1310080k5T;
import X.InterfaceC20065613Wh;
import X.InterfaceC20078013aR;
import X.InterfaceC20097713dc;
import X.InterfaceC20106313f0;
import Y.ARunnableS376S0100000_40;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import com.ss.android.ugc.playerkit.radar.UnknownError;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public abstract class SimPlayer implements ISimPlayer {
    public IMonitor LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;
    public SimVideoUrlModel LIZLLL;
    public SimVideoUrlModel LJ;
    public DashPlayInfo LJFF;
    public C13R3 LJI;
    public C13R3 LJII;
    public IVideoThumbInfo LJIIIIZZ;
    public IVideoThumbInfo LJIIIZ;
    public PrepareData LJIIJ;
    public PrepareData LJIIJJI;
    public Session LJIIL;
    public Session LJIILIIL;
    public Session LJIILJJIL;
    public final VideoInfoProvider LJIILL;
    public final C20112813g3 LJIILLIIL;
    public final C20082813bD LJIIZILJ;
    public C1312000k8Z LJIJ;
    public final boolean LJIJI;
    public final C13MG LJIJJ;
    public final C20079013ab LJIJJLI;
    public final C20079013ab LJIL;
    public final LinkedHashMap<String, SimVideoUrlModel> LJJ;
    public final LinkedHashMap<String, PlayerConfig> LJJI;
    public final LinkedHashMap<String, C20091113cY> LJJIFFI;
    public final C20080113am LJJII;
    public boolean LJJIII;
    public final List<Runnable> LJJIIJ;
    public KeepState mKeepState;
    public ISimplifyPlayer mPlayer;

    public abstract PrepareData LIZ(PrepareDataParams prepareDataParams);

    public abstract PrepareData LIZIZ(C20079913ak c20079913ak);

    public abstract C13VJ LIZJ(boolean z);

    public abstract C20073213Zf LJI();

    public abstract C20092513cm LJII(InterfaceC20078013aR interfaceC20078013aR);

    public abstract C20092513cm LJIIIIZZ(SimVideo simVideo);

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    public abstract void LJIILLIIL();

    public abstract boolean LJJI(C13ZO c13zo, boolean z, boolean z2, boolean z3);

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public ISimPlayer.IConfigSetter getConfigSetter() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final ISimPlayer.IPlayState getPlayState() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public ISimPlayer.IVideoInfoProvider getVideoInfoProvider() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final boolean hasReleased() {
        return this.LJJIII;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final boolean isEnableTextureRender() {
        return this.LIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e9  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void prepare(com.ss.android.ugc.aweme.video.PlayRequest r31) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simplayer.SimPlayer.prepare(com.ss.android.ugc.aweme.video.PlayRequest):void");
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void resetAcceleratePlaySession() {
        this.mPlayer.resetAcceleratePlaySession();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final InterfaceC1310080k5T getLegacy() {
        if (this.LJIJ == null) {
            this.LJIJ = new C1312000k8Z(this);
        }
        return this.LJIJ;
    }

    public final String LJIILIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimPlayer@");
        sb.append(Integer.toHexString(hashCode()));
        return StringBuilderCache.release(sb);
    }

    public final void finalize() throws Throwable {
        super.finalize();
        if (!this.LJJIII && PlayerSettingCenter.isSimPlayerAutoReleaseWhenFinalize()) {
            release();
            SimRadar.keyScan("SimPlayer", "finalize", "call Release");
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void sleep() {
        if (!PlayerSettingCenter.INSTANCE.getSLEEP_CALLBACK_RETAIN().booleanValue()) {
            C20080313ao.LIZ = true;
        }
        this.mPlayer.sleep();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void clearMidRollAd() {
        String str;
        Session session = this.LJIILJJIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        SimRadar.keyScan("SimPlayer", "clearMidRollAd", str, LJIILIIL());
        this.LJIIJJI = null;
        this.LJ = null;
        this.LJII = null;
        this.LJIIIZ = null;
        this.mPlayer.clearMidRollAd();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final OnUIPlayListener getOnUIPlayListener() {
        if (this.mPlayer.getOnUIPlayListener() != null && (this.mPlayer.getOnUIPlayListener() instanceof C20079013ab)) {
            return ((C20124813hz) this.mPlayer.getOnUIPlayListener()).getWrapperedListener();
        }
        return this.mPlayer.getOnUIPlayListener();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void release() {
        String str;
        Object[] objArr = new Object[2];
        PrepareData prepareData = this.LJIIJ;
        if (prepareData != null) {
            str = prepareData.LJI;
        } else {
            str = null;
        }
        objArr[0] = str;
        objArr[1] = LJIILIIL();
        SimRadar.keyScan("SimPlayer", BuildConfig.BUILD_TYPE, objArr);
        this.LJIIJJI = null;
        this.LJ = null;
        this.LJII = null;
        this.LJIIIZ = null;
        this.mPlayer.release();
        this.LJJ.clear();
        this.LJJIII = true;
        this.LIZIZ.post(new ARunnableS376S0100000_40(this, 27));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void releaseCurrentPlayerManually() {
        String str;
        Object[] objArr = new Object[2];
        PrepareData prepareData = this.LJIIJ;
        if (prepareData != null) {
            str = prepareData.LJI;
        } else {
            str = null;
        }
        objArr[0] = str;
        objArr[1] = LJIILIIL();
        SimRadar.keyScan("SimPlayer", "releaseLastPlayerManualy", objArr);
        this.mPlayer.releaseCurrentPlayerManually();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void reset() {
        SimRadar.warnScan("SimPlayer", "reset", LJIILIIL());
        this.LJIIJJI = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.mKeepState.LIZ = 1.0f;
        this.mPlayer.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void stop() {
        String str;
        PrepareData prepareData = this.LJIIJ;
        if (prepareData != null) {
            str = prepareData.LJI;
        } else {
            str = null;
        }
        SimRadar.keyScan("SimPlayer", "stop", str, LJIILIIL());
        SimRadar.analyzer().getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJ();
        }
        this.LJIIJJI = null;
        this.LJ = null;
        this.LJII = null;
        this.LJIIIZ = null;
        this.mPlayer.stop();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void pause() {
        String str;
        PrepareData prepareData = this.LJIIJ;
        if (prepareData != null) {
            str = prepareData.LJI;
        } else {
            str = null;
        }
        SimRadar.keyScan("SimPlayer", "pause", str, LJIILIIL(), ISimplifyPlayer.CC.stateToString(getPlayState().getState()));
        SimRadar.analyzer().getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJFF();
        }
        this.mPlayer.pause();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void resume() {
        String str;
        String sourceId;
        Object[] objArr = new Object[2];
        PrepareData prepareData = this.LJIIJ;
        if (prepareData != null) {
            str = prepareData.LJI;
        } else {
            str = null;
        }
        objArr[0] = str;
        objArr[1] = LJIILIIL();
        SimRadar.keyScan("SimPlayer", "resume", objArr);
        IALog iALogLIZ = C20059413Tx.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumePlay aid:");
        SimVideoUrlModel simVideoUrlModel = this.LIZLLL;
        if (simVideoUrlModel != null) {
            sourceId = simVideoUrlModel.getSourceId();
        } else {
            sourceId = "null";
        }
        sb.append(sourceId);
        iALogLIZ.e("SimPlayer", StringBuilderCache.release(sb));
        DashPlayInfo dashPlayInfo = this.LJFF;
        if (dashPlayInfo != null && !TextUtils.isEmpty(dashPlayInfo.LJ)) {
            this.mPlayer.resume(this.LJFF.LJ);
            return;
        }
        if (this.LIZLLL != null && !this.mPlayer.LJIL(null)) {
            this.mPlayer.resume(this.LIZLLL.getSourceId());
        } else if (this.LJIIJ != null) {
            this.mPlayer.resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void setEnableTextureRender(boolean z) {
        this.LIZJ = z;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void configGaussianParams(Bundle bundle) {
        ISimplifyPlayer iSimplifyPlayer = this.mPlayer;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.configGaussianParams(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final C20091113cY getPrepareTimeInfo(String str) {
        return LJIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void seek(float f) {
        this.mPlayer.seekTo(f);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setEffectInfo(EffectInfo effectInfo) {
        this.mPlayer.LJIILL(effectInfo);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setLoop(boolean z) {
        this.mPlayer.setLoop(z);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc) {
        this.mPlayer.setOnSurfaceSwitchListener(interfaceC20097713dc);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setRadioModeEnable(boolean z) {
        this.mPlayer.setRadioModeEnable(z);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void simSeek(float f) {
        this.mPlayer.seekTo(f);
    }

    public SimPlayer(ISimplifyPlayer iSimplifyPlayer) {
        this(iSimplifyPlayer, false, PlayerCreateConfig.Companion.generateDefaultConfig());
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void playAdWithInitialStart(int i) {
        if (this.LJIIJJI != null) {
            this.mPlayer.playAdWithInitialStart(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void prepareNext(PrepareData prepareData) {
        LJJ(prepareData, false);
        this.mPlayer.LJJIJIIJIL(prepareData);
        LJIIZILJ(prepareData, false);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        ((C1312000k8Z) getLegacy()).LIZ.mPlayer.setAudioProcessorListener(interfaceC20065613Wh);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setMonitor(IMonitor iMonitor) {
        ISimplifyPlayer iSimplifyPlayer;
        this.LIZ = iMonitor;
        if (iMonitor != null && (iSimplifyPlayer = this.mPlayer) != null) {
            iSimplifyPlayer.LJJJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setSpeed(float f) {
        this.mPlayer.setPlaySpeed(f);
        this.mKeepState.LIZ = f;
    }

    public final boolean LJIIIZ(C13ZS c13zs) {
        if (this.LIZJ) {
            c13zs.LIZIZ.getClass();
            if (Config.getInstance().isUseVideoTextureRenderer()) {
                return true;
            }
        }
        if (!c13zs.LIZIZ.LJIIIIZZ) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJ(PlayRequest playRequest) {
        if ((!this.LIZJ || playRequest.LJJIZ || !Config.getInstance().isUseVideoTextureRenderer()) && !playRequest.LJJJ) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJJI(C13ZO c13zo) {
        if (this.LIZJ) {
            c13zo.getClass();
            if (Config.getInstance().isUseVideoTextureRenderer()) {
                return true;
            }
        }
        if (!c13zo.LIZJ.LJJIJIIJIL) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void pause(boolean z) {
        SimRadar.warnScan("SimPlayer", "pause", new UnknownError("Illegal function call."));
        this.mPlayer.pause();
    }

    public final C20091113cY LJIIL(String str) {
        LinkedHashMap<String, C20091113cY> linkedHashMap;
        if (!TextUtils.isEmpty(str) && (linkedHashMap = this.LJJIFFI) != null && linkedHashMap.containsKey(str)) {
            C20091113cY c20091113cY = this.LJJIFFI.get(str);
            if (c20091113cY == null) {
                return new C20091113cY();
            }
            return c20091113cY;
        }
        return new C20091113cY();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        if (playerCommand instanceof C1685820trV) {
            ((CopyOnWriteArrayList) this.LJJIIJ).add(((C1685820trV) playerCommand).d);
            return null;
        }
        if (playerCommand instanceof C1685810trU) {
            ((CopyOnWriteArrayList) this.LJJIIJ).remove(((C1685810trU) playerCommand).d);
            return null;
        }
        ISimplifyPlayer iSimplifyPlayer = this.mPlayer;
        if (iSimplifyPlayer != null) {
            return (T) iSimplifyPlayer.execCommand(playerCommand);
        }
        return (T) playerCommand.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void setMidRollSurface(Surface surface) {
        String str;
        Session session = this.LJIILJJIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        if (surface != null && !surface.isValid()) {
            SimRadar.errorScan("SimPlayer", "setSurface", new UnknownError("Surface is invalid"), str);
        }
        SimRadar.keyScan("SimPlayer", "setSurface", str, surface, LJIILIIL());
        this.mPlayer.setMidRollSurface(surface);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void setSurface(Surface surface) {
        String str;
        Session session = this.LJIIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        if (surface != null && !surface.isValid()) {
            SimRadar.errorScan("SimPlayer", "setSurface", new UnknownError("Surface is invalid"), str);
        }
        SimRadar.keyScan("SimPlayer", "setSurface", str, surface, LJIILIIL());
        this.mPlayer.setSurface(surface);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final C20084113bQ getFirstFrameTimePeriod(String str) {
        C13MG c13mg = this.LJIJJ;
        if (c13mg != null) {
            JSONObject jSONObjectLJ = c13mg.LJ(str);
            C20084113bQ c20084113bQ = new C20084113bQ();
            if (jSONObjectLJ != null) {
                c20084113bQ.LIZ = jSONObjectLJ.optLong("format_open_input", 0L);
                c20084113bQ.LIZIZ = jSONObjectLJ.optLong("tran_connect", 0L);
                c20084113bQ.LIZJ = jSONObjectLJ.optLong("http_response", 0L);
                c20084113bQ.LIZLLL = jSONObjectLJ.optLong("receive_first_video_frame", 0L);
                c20084113bQ.LJ = jSONObjectLJ.optLong("decode_first_video_frame", 0L);
                c20084113bQ.LJFF = jSONObjectLJ.optLong("render_first_video_frame", 0L);
                c20084113bQ.LJI = jSONObjectLJ.optLong("prepared", 0L);
            }
            return c20084113bQ;
        }
        return new C20084113bQ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void prepare(PrepareData prepareData) {
        boolean z = false;
        SimRadar.keyScan("SimPlayer", "prepare-PrepareData", LJIILIIL());
        this.LJFF = null;
        this.LJI = null;
        this.LJIIIIZZ = null;
        if (prepareData != null) {
            prepareData.LLF = 0;
            C13XM c13xmAnalyzer = SimRadar.analyzer();
            String str = prepareData.LJI;
            if (prepareData.LJIIJJI || !prepareData.LJIILIIL) {
                z = true;
            }
            c13xmAnalyzer.getClass();
            C13XM.LIZJ(str, z);
            LJIJJLI(this.LJJII, prepareData.LJI, SystemClock.elapsedRealtime());
            LJJ(prepareData, true);
            this.mPlayer.prepare(prepareData);
            LJIIZILJ(prepareData, true);
        } else {
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-DataNull6");
            SimRadar.errorScan("SimPlayer", "prepare-PrepareData", new StartFailed("SF-DataNull6"), new Object[0]);
        }
        this.LJIIJ = prepareData;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        String str;
        String strRelease;
        Session session = this.LJIILJJIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        Object[] objArr = new Object[3];
        objArr[0] = str;
        if (onUIPlayListener == null) {
            strRelease = null;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(onUIPlayListener.getClass().getSimpleName());
            sb.append("@");
            sb.append(onUIPlayListener.hashCode());
            strRelease = StringBuilderCache.release(sb);
        }
        objArr[1] = strRelease;
        objArr[2] = LJIILIIL();
        SimRadar.keyScan("SimPlayer", "setAdOnUIPlayListener", objArr);
        C20079013ab c20079013ab = this.LJIL;
        if (onUIPlayListener != null) {
            c20079013ab.b.a = onUIPlayListener;
        } else {
            c20079013ab.b.a = OnUIPlayListener.Empty;
        }
        this.mPlayer.setAdOnUIPlayListener(c20079013ab);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        String str;
        String strRelease;
        Session session = this.LJIIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        Object[] objArr = new Object[3];
        objArr[0] = str;
        if (onUIPlayListener == null) {
            strRelease = null;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(onUIPlayListener.getClass().getSimpleName());
            sb.append("@");
            sb.append(onUIPlayListener.hashCode());
            strRelease = StringBuilderCache.release(sb);
        }
        objArr[1] = strRelease;
        objArr[2] = LJIILIIL();
        SimRadar.keyScan("SimPlayer", "setOnUIPlayListener", objArr);
        C20079013ab c20079013ab = this.LJIJJLI;
        if (onUIPlayListener != null) {
            c20079013ab.b.a = onUIPlayListener;
        } else {
            c20079013ab.b.a = OnUIPlayListener.Empty;
        }
        this.mPlayer.setOnUIPlayListener(c20079013ab);
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [X.13de] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.13de] */
    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final C20097913de getOutSyncInfo(String str) {
        HashMap map;
        C13MG c13mg = this.LJIJJ;
        if (c13mg != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.ino", "getVideoAudioNotSyncInfo", "java/lang/Exception", ProfileManager.VERSION);
                if (C20059413Tx.LIZIZ() != null && C20059413Tx.LIZIZ().isDebug()) {
                    throw new RuntimeException(e);
                }
            }
            synchronized (c13mg.LIZIZ) {
                if (!TextUtils.isEmpty(str) && !c13mg.LIZLLL.isEmpty()) {
                    Iterator<Pair<String, Map<String, Object>>> it = c13mg.LIZLLL.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (TextUtils.equals(str, (CharSequence) it.next().first)) {
                            map = (HashMap) c13mg.LIZLLL.get(i).second;
                            break;
                        }
                        i++;
                    }
                }
                map = null;
            }
            ?? r3 = new Object() { // from class: X.13de
            };
            if (map != null) {
                if (map.get("out_sync_total_count") instanceof Integer) {
                    ((Integer) map.get("out_sync_total_count")).intValue();
                }
                if (map.get("min_out_sync_begin_pos") instanceof Integer) {
                    ((Integer) map.get("min_out_sync_begin_pos")).intValue();
                }
                if (map.get("min_out_sync_end_pos") instanceof Integer) {
                    ((Integer) map.get("min_out_sync_end_pos")).intValue();
                }
                if (map.get("out_sync_video_origin_fps") instanceof Float) {
                    ((Float) map.get("out_sync_video_origin_fps")).floatValue();
                }
                if (map.get("out_sync_video_render_fps") instanceof Float) {
                    ((Float) map.get("out_sync_video_render_fps")).floatValue();
                }
                if (map.get("out_sync_video_total_drop_count") instanceof Integer) {
                    ((Integer) map.get("out_sync_video_total_drop_count")).intValue();
                }
                if (map.get("out_sync_total_duration") instanceof Long) {
                    ((Long) map.get("out_sync_total_duration")).longValue();
                }
                if (map.get("out_sync_max_decode_time") instanceof Long) {
                    ((Long) map.get("out_sync_max_decode_time")).longValue();
                }
                if (map.get("out_sync_clock_diff") instanceof Long) {
                    ((Long) map.get("out_sync_clock_diff")).longValue();
                }
            }
            return r3;
        }
        return new Object() { // from class: X.13de
        };
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void prepareNext(PlayRequest playRequest) {
        PrepareData prepareDataLIZJ;
        boolean z;
        boolean z2;
        MetaInfo metaInfo;
        LJIILL();
        if (playRequest.LIZJ == null) {
            SimRadar.errorScan("SimPlayer", "prepareNext-PlayRequest", new StartFailed("playRequest.getVideo() is null."), new Object[0]);
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-PDataNull2");
            return;
        }
        ManualResolution manualResolution = playRequest.LJFF;
        if (manualResolution != null) {
            SessionManager.LJJIIZ.LJJIZ(manualResolution);
        } else {
            SessionManager.LJJIIZ.LJJIZ(ManualResolution.Manual_Auto);
        }
        SimRadar.keyScan("SimPlayer", "prepareNext-PlayRequest", playRequest.LIZJ.getSourceId(), LJIILIIL());
        LJ(playRequest, true);
        PrepareConfig normalConfig = playRequest.LJIJJ;
        if (normalConfig == null) {
            normalConfig = PrepareConfig.getNormalConfig();
        }
        normalConfig.setLoop(playRequest.LJIILL);
        SimVideo simVideo = playRequest.LIZJ;
        LJIILLIIL();
        if (simVideo != null && !TextUtils.isEmpty(simVideo.getVideoId())) {
            prepareDataLIZJ = C13ZK.LIZLLL(simVideo, playRequest.LJIIIZ, normalConfig, playRequest.LJIIJ, playRequest.LJIIZILJ, playRequest.LJIJ, playRequest.LJ, LJIIJ(playRequest), playRequest.LJJLIIIIJ);
            if (!TextUtils.isEmpty(playRequest.LJIILLIIL)) {
                prepareDataLIZJ.LJJJLIIL = playRequest.LJIILLIIL;
            }
            this.LJFF = prepareDataLIZJ.LJJJJLL;
            Session sessionLIZ = SessionManager.LJJIIZ.LIZ(prepareDataLIZJ.LJJ);
            this.LJIIL = sessionLIZ;
            if (sessionLIZ != null) {
                sessionLIZ.sourceId = prepareDataLIZJ.LJI;
                sessionLIZ.setCodecType(prepareDataLIZJ.LJIIJ);
            }
        } else if (playRequest.LIZJ.hasValidDash()) {
            PrepareDataParams prepareDataParams = new PrepareDataParams();
            prepareDataParams.LIZ = playRequest.LIZJ;
            prepareDataParams.LIZIZ = playRequest.LJIIIZ;
            prepareDataParams.LIZJ = true;
            prepareDataParams.LIZLLL = playRequest.LJIIJ;
            prepareDataParams.LJ = playRequest.LJIILLIIL;
            prepareDataParams.LJFF = playRequest.LJIIZILJ;
            prepareDataParams.LJI = LJIIJ(playRequest);
            prepareDataParams.LJII = normalConfig;
            prepareDataParams.LJIIIIZZ = playRequest;
            if (!PlayerSettingCenter.isJingXuanEnableManualSelect() && this.mPlayer.getOption() != 1) {
                z = false;
            } else {
                z = true;
            }
            prepareDataParams.LJIIIZ = z;
            prepareDataLIZJ = LIZ(prepareDataParams);
            if (prepareDataLIZJ == null) {
                return;
            }
            ManualResolution manualResolution2 = playRequest.LJFF;
            if (manualResolution2 != null && manualResolution2 != ManualResolution.Manual_Auto) {
                z2 = true;
            } else {
                z2 = false;
            }
            prepareDataLIZJ.LJJJJLI = z2;
        } else {
            SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ(playRequest.LIZJ);
            if (simVideoUrlModelLJIIIZ != null) {
                simVideoUrlModelLJIIIZ.setSubTag(playRequest.LJIIZILJ);
            }
            prepareDataLIZJ = C13ZK.LIZJ(simVideoUrlModelLJIIIZ, playRequest.LJIIIZ, true, false, false, playRequest.LJIJJLI, playRequest.LJIIJ, playRequest.LJII, playRequest.LJIILLIIL, playRequest.LJIIZILJ, playRequest.LJIILJJIL, LJIIJ(playRequest), playRequest.LJJ, normalConfig, playRequest);
            if (prepareDataLIZJ == null) {
                return;
            }
        }
        prepareDataLIZJ.LL = playRequest.LJJLIIIJ;
        prepareDataLIZJ.LLD = playRequest.LJJLIIIJJIZ;
        prepareDataLIZJ.LLFII = playRequest.LJJLIIIJLLLLLLLZ;
        prepareDataLIZJ.LLFFF = false;
        SimUrlModel simUrlModel = playRequest.LJJLIIJ;
        if (simUrlModel != null && simUrlModel.getUrlList() != null) {
            prepareDataLIZJ.LLFZ = playRequest.LJJLIIJ.getUrlList();
        }
        prepareDataLIZJ.LLIFFJFJJ = playRequest.LJJLIL;
        prepareDataLIZJ.LIZIZ = playRequest.LIZ;
        prepareDataLIZJ.LJIJI = playRequest.LJIILIIL;
        prepareDataLIZJ.LJIJ = true;
        SimVideo simVideo2 = playRequest.LIZJ;
        if (simVideo2 == null) {
            metaInfo = MetaInfo.from(null);
        } else {
            metaInfo = simVideo2.getMetaInfo();
        }
        prepareDataLIZJ.LJIIZILJ = metaInfo;
        Session session = this.LJIILIIL;
        if (session == null || !TextUtils.equals(session.sourceId, prepareDataLIZJ.LJI)) {
            Session sessionLIZ2 = SessionManager.LJJIIZ.LIZ(prepareDataLIZJ.LJJ);
            this.LJIILIIL = sessionLIZ2;
            if (sessionLIZ2 != null) {
                sessionLIZ2.sourceId = prepareDataLIZJ.LJI;
                sessionLIZ2.setCodecType(prepareDataLIZJ.LJIIJ);
                ManualResolution manualResolution3 = playRequest.LJFF;
                if (manualResolution3 == null) {
                    manualResolution3 = ManualResolution.Manual_Auto;
                }
                sessionLIZ2.manualResolutionWhenPrepare = manualResolution3;
            }
        }
        prepareDataLIZJ.LJIJJ = playRequest.LJJJLIIL;
        prepareDataLIZJ.LJLJJL = playRequest.LJJLIIIJL;
        prepareDataLIZJ.LJIIL = playRequest.LJJJJZ;
        LJIJI(playRequest, prepareDataLIZJ);
        prepareDataLIZJ.LJIIJJI = playRequest.LJJJJL;
        prepareDataLIZJ.LJZL = playRequest.LJJLIIIJLJLI;
        prepareNext(prepareDataLIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x025d  */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void prepare(X.C13ZS r22) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simplayer.SimPlayer.prepare(X.13ZS):void");
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void prepareMidRoll(PlayRequest playRequest) {
        SimVideo simVideo;
        PrepareData prepareDataLIZJ;
        boolean z;
        boolean z2;
        boolean z3;
        MetaInfo metaInfo;
        float f;
        JSONObject jSONObjectLJ;
        boolean z4;
        SimVideo simVideo2 = playRequest.LIZJ;
        if (simVideo2 != null) {
            String sourceId = simVideo2.getSourceId();
            C13XM c13xmAnalyzer = SimRadar.analyzer();
            if (!playRequest.LJJJJL && playRequest.LJJJJLI) {
                z4 = false;
            } else {
                z4 = true;
            }
            c13xmAnalyzer.getClass();
            C13XM.LIZJ(sourceId, z4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requireSurface:");
            sb.append(playRequest.LJJJJLI);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audioOnly:");
            sb2.append(playRequest.LJJJJL);
            SimRadar.keyScan("SimPlayer", "prepareMidRoll-PlayRequest", LJIILIIL(), StringBuilderCache.release(sb), StringBuilderCache.release(sb2), sourceId, playRequest.LIZJ);
        } else {
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-VideoNull");
            SimRadar.errorScan("SimPlayer", "prepareMidRoll-PlayRequest", new StartFailed("Video-Null"), LJIILIIL());
        }
        LJ(playRequest, false);
        String str = null;
        this.LJII = null;
        this.LJIIIZ = null;
        SimVideo simVideo3 = playRequest.LIZJ;
        PrepareConfig normalConfig = playRequest.LJIJJ;
        if (normalConfig == null) {
            normalConfig = PrepareConfig.getNormalConfig();
        }
        normalConfig.setLoop(playRequest.LJIILL);
        if (simVideo3 != null) {
            LJIJJLI(this.LJJII, simVideo3.getSourceId(), SystemClock.elapsedRealtime());
        }
        LJIILLIIL();
        if (simVideo3 != null && !TextUtils.isEmpty(simVideo3.getVideoId())) {
            simVideo = simVideo3;
            prepareDataLIZJ = C13ZK.LIZLLL(simVideo3, playRequest.LJIIIZ, normalConfig, playRequest.LJIIJ, playRequest.LJIIZILJ, playRequest.LJIJ, playRequest.LJ, LJIIJ(playRequest), playRequest.LJJLIIIIJ);
            Session sessionLIZ = SessionManager.LJJIIZ.LIZ(prepareDataLIZJ.LJJ);
            this.LJIILJJIL = sessionLIZ;
            if (sessionLIZ != null) {
                sessionLIZ.sourceId = prepareDataLIZJ.LJI;
                sessionLIZ.setCodecType(prepareDataLIZJ.LJIIJ);
            }
        } else {
            simVideo = simVideo3;
            LJIILJJIL();
            if (simVideo3 != null && simVideo3.hasValidDash() && playRequest.LJIJI) {
                PrepareDataParams prepareDataParams = new PrepareDataParams();
                prepareDataParams.LIZ = simVideo3;
                prepareDataParams.LIZIZ = playRequest.LJIIIZ;
                prepareDataParams.LIZJ = false;
                prepareDataParams.LIZLLL = playRequest.LJIIJ;
                prepareDataParams.LJ = playRequest.LJIILLIIL;
                prepareDataParams.LJFF = playRequest.LJIIZILJ;
                prepareDataParams.LJI = LJIIJ(playRequest);
                prepareDataParams.LJII = normalConfig;
                prepareDataParams.LJIIIIZZ = playRequest;
                if (!PlayerSettingCenter.isJingXuanEnableManualSelect() && this.mPlayer.getOption() != 1) {
                    z = false;
                } else {
                    z = true;
                }
                prepareDataParams.LJIIIZ = z;
                prepareDataLIZJ = LIZ(prepareDataParams);
                this.LJIIIZ = LJIIIIZZ(simVideo);
                if (prepareDataLIZJ != null) {
                    ManualResolution manualResolution = playRequest.LJFF;
                    if (manualResolution != null && manualResolution != ManualResolution.Manual_Auto) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    prepareDataLIZJ.LJJJJLI = z2;
                    this.LJII = this.LJFF.LIZIZ;
                    SimVideoUrlModel playAddr = simVideo.getPlayAddr();
                    this.LJ = playAddr;
                    if (playAddr != null) {
                        this.LJJ.put(playAddr.getSourceId(), this.LJ);
                    }
                    boolean openSrForAllScene = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
                    PlayRequest playRequest2 = prepareDataParams.LJIIIIZZ;
                    if (playRequest2 != null) {
                        openSrForAllScene = playRequest2.LJIILJJIL;
                        ManualResolution manualResolution2 = playRequest2.LJFF;
                        if (PlayerSettingCenter.isJingXuanEnableManualSelect() && manualResolution2 != null && manualResolution2 != ManualResolution.Manual_Auto) {
                            openSrForAllScene &= prepareDataParams.LJIIIZ;
                        }
                    }
                    Session session = this.LJIILJJIL;
                    if (session != null) {
                        session.urlModel = simVideo.getPlayAddr();
                        Session session2 = this.LJIILJJIL;
                        session2.dashVideoModel = prepareDataLIZJ.LJJJJLL.LIZIZ;
                        if (simVideo.getPlayAddr() != null && simVideo.getPlayAddr().isSupportManualResolution()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        session2.isSupportManualResolution = z3;
                        this.LJIILJJIL.isUserSetSuperResolution = openSrForAllScene;
                    }
                }
            } else {
                SimVideoUrlModel videoUrlModel = playRequest.getVideoUrlModel();
                if (simVideo != null) {
                    this.LJIIIZ = LJIIIIZZ(simVideo);
                    if (videoUrlModel == null) {
                        videoUrlModel = C13ZK.LJIIIZ(simVideo);
                    }
                }
                if (videoUrlModel == null) {
                    SimRadar.errorScan("SimPlayer", "prepareMidRoll", new StartFailed("PlayAddress is null."), new Object[0]);
                    SimRadar.analyzer().getClass();
                    C13XM.LIZIZ("SF-DataNull4");
                    return;
                }
                videoUrlModel.setSubTag(playRequest.LJIIZILJ);
                this.LJ = videoUrlModel;
                this.LJJ.put(videoUrlModel.getSourceId(), this.LJ);
                SimVideoUrlModel simVideoUrlModel = videoUrlModel;
                str = null;
                prepareDataLIZJ = C13ZK.LIZJ(simVideoUrlModel, playRequest.LJIIIZ, false, playRequest.LJJI, playRequest.LJIL, playRequest.LJIJJLI, playRequest.LJIIJ, playRequest.LJII, playRequest.LJIILLIIL, playRequest.LJIIZILJ, playRequest.LJIILJJIL, LJIIJ(playRequest), playRequest.LJJ, normalConfig, playRequest);
                if (prepareDataLIZJ != null) {
                    Session sessionLIZ2 = SessionManager.LJJIIZ.LIZ(simVideoUrlModel.getUri());
                    this.LJIILJJIL = sessionLIZ2;
                    if (sessionLIZ2 != null) {
                        sessionLIZ2.sourceId = prepareDataLIZJ.LJI;
                        sessionLIZ2.setCodecType(prepareDataLIZJ.LJIIJ);
                    }
                }
                Session session3 = this.LJIILJJIL;
                if (session3 != null) {
                    session3.urlModel = simVideoUrlModel;
                }
            }
        }
        if (prepareDataLIZJ != null) {
            String str2 = prepareDataLIZJ.LJJI;
            if (str2 != null && str2.contains("/")) {
                C13XM c13xmAnalyzer2 = SimRadar.analyzer();
                String str3 = prepareDataLIZJ.LJI;
                c13xmAnalyzer2.getClass();
                C13XM.LIZLLL(str3);
            }
            prepareDataLIZJ.LLF = playRequest.LJJLIIIJJI;
            prepareDataLIZJ.LL = playRequest.LJJLIIIJ;
            prepareDataLIZJ.LLD = playRequest.LJJLIIIJJIZ;
            prepareDataLIZJ.LJIIL = playRequest.LJJJJZ;
            prepareDataLIZJ.LJZL = playRequest.LJJLIIIJLJLI;
            prepareDataLIZJ.LLFII = playRequest.LJJLIIIJLLLLLLLZ;
            prepareDataLIZJ.LLFFF = false;
            SimUrlModel simUrlModel = playRequest.LJJLIIJ;
            if (simUrlModel != null && simUrlModel.getUrlList() != null) {
                prepareDataLIZJ.LLFZ = playRequest.LJJLIIJ.getUrlList();
            }
            prepareDataLIZJ.LLIFFJFJJ = playRequest.LJJLIL;
            prepareDataLIZJ.LJIJI = playRequest.LJIILIIL;
            LJIJI(playRequest, prepareDataLIZJ);
            C13MG c13mg = this.LJIJJ;
            if (c13mg != null && (jSONObjectLJ = c13mg.LJ(prepareDataLIZJ.LJI)) != null) {
                try {
                    jSONObjectLJ.put("simplayer_prepare_begin", System.currentTimeMillis());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim12", "prepareMidRoll", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            prepareDataLIZJ.LJIIJJI = playRequest.LJJJJL;
            prepareDataLIZJ.LJIILIIL = playRequest.LJJJJLI;
            if (simVideo == null) {
                metaInfo = MetaInfo.from(str);
            } else {
                metaInfo = simVideo.getMetaInfo();
            }
            prepareDataLIZJ.LJIIZILJ = metaInfo;
            Session session4 = this.LJIILJJIL;
            if (session4 != null && metaInfo != null) {
                session4.vqsOrigin = metaInfo.getVqsOrigin();
            }
            prepareDataLIZJ.LJIJJ = playRequest.LJJJLIIL;
            LJJ(prepareDataLIZJ, true);
            this.mPlayer.LJJIL(prepareDataLIZJ);
            if (playRequest.LJJJJLL) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.mPlayer.setVolume(f, f);
            prepareDataLIZJ.LJLZ = playRequest.LJJJLL;
            C20059413Tx.LIZLLL.execute(new C13YC(this, prepareDataLIZJ));
            LJIIZILJ(prepareDataLIZJ, true);
        } else {
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-DataNull5");
            SimRadar.errorScan("SimPlayer", "prepare-PlayRequest", new StartFailed("SF-DataNull5"), new Object[0]);
        }
        this.LJIIJJI = prepareDataLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void prepareNext(InterfaceC20106313f0 interfaceC20106313f0) {
        boolean z;
        MetaInfo metaInfo;
        C13ZO c13zo = (C13ZO) interfaceC20106313f0;
        LJIILL();
        PrepareData prepareData = c13zo.LIZJ;
        boolean z2 = false;
        if (c13zo.LIZLLL == null) {
            SimRadar.errorScan("SimPlayer", "prepareNext-PlayRequest", new StartFailed("playData.getVideo() is null."), new Object[0]);
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-PDataNull2");
            return;
        }
        ManualResolution manualResolution = c13zo.LJI;
        if (manualResolution != null) {
            SessionManager.LJJIIZ.LJJIZ(manualResolution);
        } else {
            SessionManager.LJJIIZ.LJJIZ(ManualResolution.Manual_Auto);
        }
        SimRadar.keyScan("SimPlayer", "prepareNext-PlayRequest", c13zo.LIZLLL.getSourceId(), LJIILIIL());
        LJFF(c13zo, true);
        c13zo.LJIIJ.setLoop(c13zo.LIZJ.LJJL);
        SimVideo simVideo = c13zo.LIZLLL;
        LJIILLIIL();
        if (simVideo != null && !TextUtils.isEmpty(simVideo.getVideoId())) {
            if (!C13ZK.LJIILL(c13zo, LJIIJJI(c13zo))) {
                return;
            }
            this.LJFF = prepareData.LJJJJLL;
            Session sessionLIZ = SessionManager.LJJIIZ.LIZ(prepareData.LJJ);
            this.LJIIL = sessionLIZ;
            if (sessionLIZ != null) {
                sessionLIZ.sourceId = prepareData.LJI;
                sessionLIZ.setCodecType(prepareData.LJIIJ);
            }
        } else if (c13zo.LIZLLL.hasValidDash()) {
            if (!PlayerSettingCenter.isJingXuanEnableManualSelect() && this.mPlayer.getOption() != 1) {
                z = false;
            } else {
                z = true;
            }
            if (!LJJI(c13zo, true, LJIIJJI(c13zo), z)) {
                return;
            }
            ManualResolution manualResolution2 = c13zo.LJI;
            if (manualResolution2 != null && manualResolution2 != ManualResolution.Manual_Auto) {
                z2 = true;
            }
            prepareData.LJJJJLI = z2;
        } else {
            SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ(c13zo.LIZLLL);
            if (simVideoUrlModelLJIIIZ != null) {
                simVideoUrlModelLJIIIZ.setSubTag(c13zo.LIZJ.LJJJLL);
            }
            if (!C13ZK.LJIILJJIL(c13zo, simVideoUrlModelLJIIIZ, true, false, LJIIJJI(c13zo))) {
                return;
            }
        }
        prepareData.LJIJ = true;
        SimVideo simVideo2 = c13zo.LIZLLL;
        if (simVideo2 == null) {
            metaInfo = MetaInfo.from(null);
        } else {
            metaInfo = simVideo2.getMetaInfo();
        }
        prepareData.LJIIZILJ = metaInfo;
        Session session = this.LJIILIIL;
        if (session == null || !TextUtils.equals(session.sourceId, prepareData.LJI)) {
            Session sessionLIZ2 = SessionManager.LJJIIZ.LIZ(prepareData.LJJ);
            this.LJIILIIL = sessionLIZ2;
            if (sessionLIZ2 != null) {
                sessionLIZ2.sourceId = prepareData.LJI;
                sessionLIZ2.setCodecType(prepareData.LJIIJ);
                ManualResolution manualResolution3 = c13zo.LJI;
                if (manualResolution3 == null) {
                    manualResolution3 = ManualResolution.Manual_Auto;
                }
                sessionLIZ2.manualResolutionWhenPrepare = manualResolution3;
            }
        }
        LJIJJ(c13zo, prepareData);
        prepareNext(prepareData);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0199, code lost:
    
        if (r12 != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0205  */
    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepare(X.InterfaceC20106313f0 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.simplayer.SimPlayer.prepare(X.13f0):void");
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void prepareNext(C13ZS c13zs) {
        PrepareData prepareDataLIZIZ;
        boolean z;
        boolean z2;
        MetaInfo metaInfoLIZIZ;
        LJIILL();
        if (c13zs.LIZ.getPlayVideo() == null) {
            SimRadar.errorScan("SimPlayer", "prepareNext-PlayRequest", new StartFailed("playRequest.getVideo() is null."), new Object[0]);
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-PDataNull2");
            return;
        }
        ManualResolution manualResolution = c13zs.LJFF;
        if (manualResolution != null) {
            SessionManager.LJJIIZ.LJJIZ(manualResolution);
        } else {
            SessionManager.LJJIIZ.LJJIZ(ManualResolution.Manual_Auto);
        }
        SimRadar.keyScan("SimPlayer", "prepareNext-PlayRequest", c13zs.LIZ.getSourceId(), LJIILIIL());
        LIZLLL(c13zs, true);
        PrepareConfig normalConfig = c13zs.LIZIZ.LJJIII;
        if (normalConfig == null) {
            normalConfig = PrepareConfig.getNormalConfig();
        }
        normalConfig.setLoop(c13zs.LIZIZ.LJIILJJIL);
        InterfaceC20078013aR playVideo = c13zs.LIZ.getPlayVideo();
        LJIILLIIL();
        if (playVideo != null && !TextUtils.isEmpty(playVideo.getVideoId())) {
            C13ZV c13zv = c13zs.LIZIZ;
            prepareDataLIZIZ = C13ZK.LJ(c13zs, c13zv.LJIIL, normalConfig, c13zv.LIZIZ, c13zv.LJIIZILJ, c13zv.LJIIJJI, c13zv.LIZ, LJIIIZ(c13zs), c13zs.LIZIZ.LJJIJIL);
            if (!TextUtils.isEmpty(c13zs.LIZIZ.LJIILLIIL)) {
                prepareDataLIZIZ.LJJJLIIL = c13zs.LIZIZ.LJIILLIIL;
            }
            this.LJFF = prepareDataLIZIZ.LJJJJLL;
            Session sessionLIZ = SessionManager.LJJIIZ.LIZ(prepareDataLIZIZ.LJJ);
            this.LJIIL = sessionLIZ;
            if (sessionLIZ != null) {
                sessionLIZ.sourceId = prepareDataLIZIZ.LJI;
                sessionLIZ.setCodecType(prepareDataLIZIZ.LJIIJ);
            }
        } else if (c13zs.LIZ.getPlayVideo().LJIIIIZZ()) {
            C20079913ak c20079913ak = new C20079913ak();
            c20079913ak.LIZ = c13zs;
            c20079913ak.LIZIZ = c13zs.LIZ.getPlayVideo();
            C13ZV c13zv2 = c13zs.LIZIZ;
            c20079913ak.LIZJ = c13zv2.LJIIL;
            c20079913ak.LIZLLL = true;
            c20079913ak.LJ = c13zv2.LIZIZ;
            c20079913ak.LJFF = c13zv2.LJIILLIIL;
            c20079913ak.LJI = c13zv2.LJIIZILJ;
            c20079913ak.LJII = LJIIIZ(c13zs);
            c20079913ak.LJIIIIZZ = normalConfig;
            if (!PlayerSettingCenter.isJingXuanEnableManualSelect() && this.mPlayer.getOption() != 1) {
                z = false;
            } else {
                z = true;
            }
            c20079913ak.LJIIIZ = z;
            prepareDataLIZIZ = LIZIZ(c20079913ak);
            if (prepareDataLIZIZ == null) {
                return;
            }
            ManualResolution manualResolution2 = c13zs.LJFF;
            if (manualResolution2 != null && manualResolution2 != ManualResolution.Manual_Auto) {
                z2 = true;
            } else {
                z2 = false;
            }
            prepareDataLIZIZ.LJJJJLI = z2;
        } else {
            SimVideoUrlModel simVideoUrlModelLJIIIIZZ = C13ZK.LJIIIIZZ(c13zs);
            if (simVideoUrlModelLJIIIIZZ != null) {
                simVideoUrlModelLJIIIIZZ.setSubTag(c13zs.LIZIZ.LJIIZILJ);
            }
            C13ZV c13zv3 = c13zs.LIZIZ;
            boolean z3 = c13zv3.LJIIL;
            boolean z4 = c13zv3.LJJJJIZL;
            int i = c13zv3.LIZIZ;
            String str = c13zv3.LJIILLIIL;
            String str2 = c13zv3.LJIIZILJ;
            boolean z5 = c13zv3.LJIILL;
            boolean zLJIIIZ = LJIIIZ(c13zs);
            c13zs.LIZIZ.getClass();
            prepareDataLIZIZ = C13ZK.LIZIZ(simVideoUrlModelLJIIIIZZ, z3, true, false, z4, i, str, str2, z5, zLJIIIZ, normalConfig, c13zs);
            if (prepareDataLIZIZ == null) {
                return;
            }
        }
        c13zs.LIZIZ.getClass();
        prepareDataLIZIZ.LL = null;
        c13zs.LIZIZ.getClass();
        prepareDataLIZIZ.LLD = false;
        c13zs.LIZIZ.getClass();
        prepareDataLIZIZ.LIZIZ = null;
        c13zs.LIZIZ.getClass();
        prepareDataLIZIZ.LJIJI = null;
        prepareDataLIZIZ.LJIJ = true;
        if (c13zs.LIZ.getPlayVideo() == null) {
            metaInfoLIZIZ = MetaInfo.from(null);
        } else {
            metaInfoLIZIZ = c13zs.LIZIZ();
        }
        prepareDataLIZIZ.LJIIZILJ = metaInfoLIZIZ;
        Session session = this.LJIILIIL;
        if (session == null || !TextUtils.equals(session.sourceId, prepareDataLIZIZ.LJI)) {
            Session sessionLIZ2 = SessionManager.LJJIIZ.LIZ(prepareDataLIZIZ.LJJ);
            this.LJIILIIL = sessionLIZ2;
            if (sessionLIZ2 != null) {
                sessionLIZ2.sourceId = prepareDataLIZIZ.LJI;
                sessionLIZ2.setCodecType(prepareDataLIZIZ.LJIIJ);
                ManualResolution manualResolution3 = c13zs.LJFF;
                if (manualResolution3 == null) {
                    manualResolution3 = ManualResolution.Manual_Auto;
                }
                sessionLIZ2.manualResolutionWhenPrepare = manualResolution3;
            }
        }
        C13ZV c13zv4 = c13zs.LIZIZ;
        prepareDataLIZIZ.LJIJJ = c13zv4.LJJJJ;
        prepareDataLIZIZ.LJLJJL = c13zv4.LJJIFFI;
        prepareDataLIZIZ.LJIIL = false;
        LJIJ(c13zs, prepareDataLIZIZ);
        c13zs.LIZIZ.getClass();
        prepareDataLIZIZ.LJIIJJI = false;
        C13ZV c13zv5 = c13zs.LIZIZ;
        prepareDataLIZIZ.LJZL = c13zv5.LJJI;
        prepareDataLIZIZ.LLFII = false;
        c13zv5.getClass();
        prepareDataLIZIZ.LLFFF = false;
        c13zs.LIZIZ.getClass();
        prepareDataLIZIZ.LLIFFJFJJ = c13zs.LIZIZ.LJJJJJ;
        prepareNext(prepareDataLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void configCropParams(boolean z, Bundle bundle) {
        ISimplifyPlayer iSimplifyPlayer = this.mPlayer;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.configCropParams(z, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final void configLayoutParams(int i, Bundle bundle) {
        ISimplifyPlayer iSimplifyPlayer = this.mPlayer;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.configLayoutParams(i, bundle);
        }
    }

    public final void LJIIZILJ(final PrepareData prepareData, final boolean z) {
        SimRadar.eventScan("scalpel_cache_info", new C137N() { // from class: X.13QT
            @Override // X.C137N
            public final JSONObject write() throws JSONException {
                SimPlayer simPlayer = this.LIZ;
                PrepareData prepareData2 = prepareData;
                boolean z2 = z;
                simPlayer.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    C13QJ c13qjLIZLLL = C20044713Og.LIZ().LIZLLL(simPlayer.LIZLLL, ICacheManager.CacheMode.FirstMemoryThenDisk);
                    jSONObject.put("cache_progress", c13qjLIZLLL.LIZLLL());
                    jSONObject.put("is_cached", c13qjLIZLLL.isCached());
                    jSONObject.put("cache_size", c13qjLIZLLL.LIZIZ());
                    jSONObject.put("file_size", c13qjLIZLLL.LIZJ());
                    jSONObject.put("children_size", c13qjLIZLLL.children().size());
                    jSONObject.put("source_id", prepareData2.LJI);
                    jSONObject.put("is_play", z2);
                    boolean z3 = TraceDumpManager.LIZ;
                    TraceDumpManager.LJFF(Float.valueOf(c13qjLIZLLL.LIZLLL()), prepareData2.LJI, "cache_progress");
                    TraceDumpManager.LJFF(Boolean.valueOf(c13qjLIZLLL.isCached()), prepareData2.LJI, "is_cached");
                    TraceDumpManager.LJFF(Long.valueOf(c13qjLIZLLL.LIZIZ()), prepareData2.LJI, "cache_size");
                    return jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim12", "lam6pre2cainf12", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z4 = TraceDumpManager.LIZ;
                    TraceDumpManager.LJFF(e.toString(), prepareData2.LJI, "error");
                    return jSONObject;
                }
            }
        });
    }

    public final void LJIL(String str, C20091113cY c20091113cY) {
        LinkedHashMap<String, C20091113cY> linkedHashMap;
        if (!TextUtils.isEmpty(str) && (linkedHashMap = this.LJJIFFI) != null) {
            linkedHashMap.put(str, c20091113cY);
        }
    }

    public static void LIZLLL(C13ZS c13zs, boolean z) {
        String sourceId;
        if (!PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2() || c13zs == null) {
            return;
        }
        if (c13zs.LIZ.getPlayVideo() != null) {
            sourceId = c13zs.LIZ.getSourceId();
        } else {
            sourceId = null;
        }
        if (TextUtils.isEmpty(sourceId)) {
            return;
        }
        SessionManager.LJJIIZ.LIZIZ(sourceId, z);
    }

    public static void LJ(PlayRequest playRequest, boolean z) {
        String sourceId;
        if (!PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2() || playRequest == null) {
            return;
        }
        SimVideo simVideo = playRequest.LIZJ;
        if (simVideo != null) {
            sourceId = simVideo.getSourceId();
        } else {
            SimVideoUrlModel videoUrlModel = playRequest.getVideoUrlModel();
            if (videoUrlModel != null) {
                sourceId = videoUrlModel.getSourceId();
            } else {
                sourceId = null;
            }
        }
        if (TextUtils.isEmpty(sourceId)) {
            return;
        }
        SessionManager.LJJIIZ.LIZIZ(sourceId, z);
    }

    public static void LJFF(C13ZO c13zo, boolean z) {
        String sourceId;
        if (!PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2() || c13zo == null) {
            return;
        }
        SimVideo simVideo = c13zo.LIZLLL;
        if (simVideo != null) {
            sourceId = simVideo.getSourceId();
        } else {
            SimVideoUrlModel simVideoUrlModel = c13zo.LJ;
            if (simVideoUrlModel != null) {
                sourceId = simVideoUrlModel.getSourceId();
            } else {
                sourceId = null;
            }
        }
        if (TextUtils.isEmpty(sourceId)) {
            return;
        }
        SessionManager.LJJIIZ.LIZIZ(sourceId, z);
    }

    public static void LJJ(PrepareData prepareData, boolean z) {
        C13NO c13noLJIILLIIL;
        int engine_reuse_opt_codec_adjust_v2 = PlayerSettingCenter.INSTANCE.getENGINE_REUSE_OPT_CODEC_ADJUST_V2();
        if (engine_reuse_opt_codec_adjust_v2 <= 0 || prepareData == null || (c13noLJIILLIIL = SessionManager.LJJIIZ.LJIILLIIL(prepareData.LJI)) == null) {
            return;
        }
        if (z) {
            if (engine_reuse_opt_codec_adjust_v2 == 1 || engine_reuse_opt_codec_adjust_v2 == 2) {
                prepareData.LJIIJ = c13noLJIILLIIL.isBytevc1();
                return;
            }
            return;
        }
        if (engine_reuse_opt_codec_adjust_v2 == 1 || engine_reuse_opt_codec_adjust_v2 == 3) {
            prepareData.LJIIJ = c13noLJIILLIIL.isBytevc1();
        }
    }

    public final void LJIJJ(C13ZO c13zo, PrepareData prepareData) {
        if (this.LJIJI) {
            if (c13zo.LJIILIIL) {
                this.mKeepState.LIZ = c13zo.LIZJ.LJJLIIIJ;
            }
            prepareData.LJJLIIIJ = this.mKeepState.LIZ;
        } else {
            PrepareData prepareData2 = c13zo.LIZJ;
            prepareData.LJJLIIIJ = prepareData2.LJJLIIIJ;
            this.mKeepState.LIZ = prepareData2.LJJLIIIJ;
        }
        SimVideo simVideo = c13zo.LIZLLL;
        if (simVideo != null) {
            prepareData.LJJJJZ = simVideo.getWidth();
            prepareData.LJJJJZI = c13zo.LIZLLL.getHeight();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final <T> T execCommand(String str, PlayerCommand<T> playerCommand) {
        if (playerCommand instanceof C1685820trV) {
            ((CopyOnWriteArrayList) this.LJJIIJ).add(((C1685820trV) playerCommand).d);
            return null;
        }
        if (playerCommand instanceof C1685810trU) {
            ((CopyOnWriteArrayList) this.LJJIIJ).remove(((C1685810trU) playerCommand).d);
            return null;
        }
        ISimplifyPlayer iSimplifyPlayer = this.mPlayer;
        if (iSimplifyPlayer != null) {
            return (T) iSimplifyPlayer.execCommand(str, playerCommand);
        }
        return (T) playerCommand.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void setMidRollSurface(Surface surface, boolean z) {
        String str;
        Session session = this.LJIILJJIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("directly:");
        sb.append(z);
        SimRadar.keyScan("SimPlayer", "setSurface", str, surface, StringBuilderCache.release(sb), LJIILIIL());
        if (z) {
            this.mPlayer.LJJIJLIJ(surface);
        } else {
            this.mPlayer.setMidRollSurface(surface);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void setSurface(Surface surface, boolean z) {
        String str;
        Session session = this.LJIIL;
        if (session != null) {
            str = session.sourceId;
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("directly:");
        sb.append(z);
        SimRadar.keyScan("SimPlayer", "setSurface", str, surface, StringBuilderCache.release(sb), LJIILIIL());
        if (z) {
            this.mPlayer.LJIIJ(surface);
        } else {
            this.mPlayer.setSurface(surface);
        }
    }

    public final void LJIJ(C13ZS c13zs, PrepareData prepareData) {
        if (this.LJIJI) {
            c13zs.LIZIZ.getClass();
            prepareData.LJJLIIIJ = this.mKeepState.LIZ;
        } else {
            float f = c13zs.LIZIZ.LJJIZ;
            prepareData.LJJLIIIJ = f;
            this.mKeepState.LIZ = f;
        }
        C13ZV c13zv = c13zs.LIZIZ;
        prepareData.LJJIJ = c13zv.LIZLLL;
        prepareData.LJJIJIIJI = c13zv.LJ;
        prepareData.LJJLIL = c13zv.LJJIIJZLJL;
        prepareData.LJJLJ = c13zv.LJIJ;
        prepareData.LJJLJLI = Long.valueOf(c13zv.LJIJI);
        C13ZV c13zv2 = c13zs.LIZIZ;
        prepareData.LJJLL = c13zv2.LJIJJ;
        prepareData.LJJZ = c13zv2.LJJ;
        prepareData.LLIIII = c13zv2.LJIJJLI;
        prepareData.LJJZZI = c13zv2.LJIL;
        prepareData.LJJZZIII = false;
        prepareData.LJL = c13zv2.LJJIIZ;
        prepareData.LJLI = false;
        if (c13zs.LIZ.getPlayVideo() != null) {
            prepareData.LJJJJZ = c13zs.LIZ.getPlayVideo().getWidth();
            prepareData.LJJJJZI = c13zs.LIZ.getPlayVideo().getHeight();
        }
        c13zs.LIZIZ.getClass();
        C13ZV c13zv3 = c13zs.LIZIZ;
        prepareData.LJLLI = c13zv3.LJJJ;
        prepareData.LJLLILLLL = c13zv3.LJJJI;
        prepareData.LJJIJLIJ = c13zv3.LJJIIZI;
        prepareData.LJJIL = c13zv3.LJJIJIIJI;
        prepareData.LJJJ = c13zv3.LJJIJ;
        prepareData.LJLLJ = c13zv3.LJJJIL;
        prepareData.LJLLL = c13zv3.LJFF;
        prepareData.LJLLLL = c13zv3.LJI;
        prepareData.LJJJJ = c13zv3.LJIIJ;
        prepareData.LJJJJI = c13zv3.LJJIJL;
        prepareData.LIZJ = null;
        if (c13zv3.LJIIIIZZ) {
            prepareData.LJJIJIIJIL = true;
        }
    }

    public final void LJIJI(PlayRequest playRequest, PrepareData prepareData) {
        if (this.LJIJI) {
            if (playRequest.LJJII) {
                this.mKeepState.LIZ = playRequest.LJJIFFI;
            }
            prepareData.LJJLIIIJ = this.mKeepState.LIZ;
        } else {
            float f = playRequest.LJJIFFI;
            prepareData.LJJLIIIJ = f;
            this.mKeepState.LIZ = f;
        }
        prepareData.LJJIJ = playRequest.LJIIJJI;
        prepareData.LJJIJIIJI = playRequest.LJIIL;
        prepareData.LJJLIL = playRequest.LJIIIIZZ;
        prepareData.LJJLJ = playRequest.LJJIIJ;
        prepareData.LJJLJLI = Long.valueOf(playRequest.LJJIIJZLJL);
        prepareData.LJJLL = playRequest.LJJIIZ;
        prepareData.LJJZ = playRequest.LJJIIZI;
        prepareData.LLIIII = playRequest.LJJIJ;
        prepareData.LJJZZI = playRequest.LJJIJIIJI;
        prepareData.LJJZZIII = playRequest.LJJIJIIJIL;
        prepareData.LJL = playRequest.LJJIJIL;
        prepareData.LJLI = playRequest.LJJIJL;
        SimVideo simVideo = playRequest.LIZJ;
        if (simVideo != null) {
            prepareData.LJJJJZ = simVideo.getWidth();
            prepareData.LJJJJZI = playRequest.LIZJ.getHeight();
        }
        prepareData.LJLLI = playRequest.LJJJIL;
        prepareData.LJLLILLLL = playRequest.LJJJJ;
        prepareData.LJJIJLIJ = playRequest.LJJIJLIJ;
        prepareData.LJJIL = playRequest.LJJIL;
        prepareData.LJJJ = playRequest.LJJJI;
        prepareData.LJLLJ = playRequest.LIZLLL;
        prepareData.LJLLL = playRequest.LJJJJI;
        prepareData.LJLLLL = playRequest.LJJJJIZL;
        prepareData.LJJJJ = playRequest.LJJL;
        prepareData.LJJJJI = playRequest.LJJLI;
        prepareData.LIZJ = playRequest.LIZIZ;
        if (playRequest.LJJJ) {
            prepareData.LJJIJIIJIL = true;
        }
    }

    public static void LJIJJLI(C20080113am c20080113am, String str, long j) {
        if (c20080113am != null && !TextUtils.isEmpty(str) && j > 0) {
            c20080113am.LIZ(1, j, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.13bD] */
    public SimPlayer(ISimplifyPlayer iSimplifyPlayer, boolean z, PlayerCreateConfig playerCreateConfig) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimPlayer_<init>_mainhandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = true;
        this.mKeepState = new KeepState();
        this.LJJ = new LinkedHashMap<String, SimVideoUrlModel>() { // from class: com.ss.android.ugc.aweme.video.simplayer.SimPlayer.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, SimVideoUrlModel> entry) {
                if (size() > 30) {
                    return true;
                }
                return false;
            }
        };
        this.LJJI = new LinkedHashMap<String, PlayerConfig>() { // from class: com.ss.android.ugc.aweme.video.simplayer.SimPlayer.2
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, PlayerConfig> entry) {
                if (size() > 32) {
                    return true;
                }
                return false;
            }
        };
        this.LJJIFFI = new LinkedHashMap<String, C20091113cY>() { // from class: com.ss.android.ugc.aweme.video.simplayer.SimPlayer.3
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, C20091113cY> entry) {
                if (size() > 20) {
                    return true;
                }
                return false;
            }
        };
        C20080113am c20080113am = new C20080113am(this);
        this.LJJII = c20080113am;
        this.LJJIII = false;
        this.LJJIIJ = new CopyOnWriteArrayList();
        this.mPlayer = iSimplifyPlayer;
        iSimplifyPlayer.LJIJJ(new IEventListener() { // from class: X.13YB
            @Override // com.ss.android.ugc.playerkit.api.IEventListener
            public void onEvent(JSONArray jSONArray) {
                if (jSONArray != null) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            if (C20059413Tx.LIZIZ().isDebug() || SimPlayerConfigCenter.instance().LIZ().playEventLogEnabled()) {
                                SimPlayerConfigCenter.instance().playerConfig().recordMiscLog(C20059413Tx.LIZ, "video_playq", JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.iev", "oe", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.playerkit.api.IEventListener
            public final void onEvent2(JSONArray jSONArray, String str) {
                if (jSONArray != null && !TextUtils.isEmpty(str) && Config.getInstance().isEnablePlayerLogV2()) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            C20059413Tx.LIZJ().onEvent(str, JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.iev", "oeve8", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        });
        this.mPlayer.LJJIZ(new C20094413d5());
        this.mPlayer.LJJJIL(LIZJ(playerCreateConfig != null && playerCreateConfig.LIZ));
        C13MG c13mg = new C13MG();
        this.LJIJJ = c13mg;
        this.mPlayer.LJIJ(c13mg);
        C20073213Zf c20073213ZfLJI = LJI();
        this.LJIILL = c20073213ZfLJI;
        final ISimplifyPlayer iSimplifyPlayer2 = this.mPlayer;
        C20112813g3 c20112813g3 = new C20112813g3(iSimplifyPlayer2);
        this.LJIILLIIL = c20112813g3;
        this.LJIIZILJ = new ISimPlayer.IPlayState(iSimplifyPlayer2) { // from class: X.13bD
            public final ISimplifyPlayer LIZ;

            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IPlayState
            public final boolean LIZJ() {
                return this.LIZ.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IPlayState
            public final int getState() {
                return this.LIZ.getState();
            }

            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IPlayState
            public final boolean isLoading() {
                return this.LIZ.isLoading();
            }

            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IPlayState
            public final boolean isPaused() {
                return this.LIZ.isPaused();
            }

            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IPlayState
            public final boolean isPlaying() {
                return this.LIZ.isPlaying();
            }

            {
                this.LIZ = iSimplifyPlayer2;
            }

            @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IPlayState
            public final int LJ(String str) {
                return this.LIZ.LJ(str);
            }
        };
        this.LJIJI = z;
        this.LJIJJLI = new C20079013ab(c20073213ZfLJI, c20112813g3);
        this.LJIL = new C20079013ab(c20073213ZfLJI, c20112813g3);
        this.mPlayer.LJJJJJ(c20080113am);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public final int getWaterLevelOfStartPlaying(PlayerConfig.Type type, boolean z, boolean z2, boolean z3) {
        PlayerConfig playerConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type.toString());
        sb.append("_");
        sb.append(z);
        sb.append("_");
        sb.append(z2);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null || !this.LJJI.containsKey(strRelease) || (playerConfig = this.LJJI.get(strRelease)) == null) {
            playerConfig = SimPlayerConfigCenter.instance().playerConfig().getPlayerConfig(type, z, z2);
            if (strRelease != null) {
                if (playerConfig != null) {
                    this.LJJI.put(strRelease, playerConfig);
                } else {
                    return 0;
                }
            } else if (playerConfig == null) {
                return 0;
            }
        }
        if (playerConfig.getBufferConfig() != null) {
            PlayerConfig.BufferConfig bufferConfig = playerConfig.getBufferConfig();
            if (z3) {
                return bufferConfig.mInteractionBlockDurationPreloaded;
            }
            return bufferConfig.mInteractionBlockDurationNonPreloaded;
        }
        return 0;
    }
}
