package com.ss.android.ugc.aweme.player.sdk.impl;

import X.AbstractC20074613Zt;
import X.C13O3;
import X.C13OG;
import X.C13QC;
import X.C13R3;
import X.C13XM;
import X.C13XX;
import X.C13Y0;
import X.C13YM;
import X.C13YV;
import X.C13ZG;
import X.C13ZH;
import X.C13ZI;
import X.C1685790trS;
import X.C20044713Og;
import X.C20044813Oh;
import X.C20058513To;
import X.C20070613Yf;
import X.C20073113Ze;
import X.C20076813aF;
import X.C20079513ag;
import X.C20080113am;
import X.C20080213an;
import X.C20080313ao;
import X.C20080513aq;
import X.C20081813b3;
import X.C20086713bq;
import X.C20086813br;
import X.C20087013bt;
import X.C20091113cY;
import X.C20091713ce;
import X.C20091813cf;
import X.C20091913cg;
import X.C20101313eC;
import X.C20110613fh;
import X.C20177013qP;
import X.InterfaceC20045313Om;
import X.InterfaceC20065613Wh;
import X.InterfaceC20089313cG;
import X.InterfaceC20093213ct;
import X.InterfaceC20093713cy;
import X.InterfaceC20097713dc;
import X.InterfaceC20099213dr;
import X.InterfaceC20176913qO;
import X.InterfaceC470030IOo;
import X.InterfaceC788800UqB;
import Y.ARunnableS0S0300200_40;
import Y.ARunnableS0S1100200_40;
import Y.ARunnableS43S1200000_40;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ILogObtainListener;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoDecoderBufferListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnPlayerPreparedListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.PreparingResumePageConfig;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.PlayFailed;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimplifyPlayerImpl implements ISimplifyPlayer, InterfaceC788800UqB {
    public static final IBusinessPlayInterceptor P0 = (IBusinessPlayInterceptor) InjectedConfigManager.getConfig(IBusinessPlayInterceptor.class, IBusinessPlayInterceptor.DEF);
    public static final IEventBusinessParamsSupplier V0 = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class, IEventBusinessParamsSupplier.DEF);
    public static final AtomicInteger b1 = new AtomicInteger(0);
    public static int g1 = 0;
    public static boolean p1 = false;
    public static int u1 = 0;
    public final C20073113Ze A;
    public TransmitHandler B;
    public OnUIPlayListener C;
    public OnPreRenderListener D;
    public OnPlayerPreparedListener E;
    public IPlayInfoCallback F;
    public InterfaceC20099213dr G;
    public InterfaceC20089313cG H;
    public final C20076813aF H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f11604J;
    public long K;
    public boolean L;
    public boolean L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11605O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public long T;
    public boolean U;
    public int V;
    public final C13ZG W;

    /* renamed from: X, reason: collision with root package name */
    public long f11606X;

    /* renamed from: Y, reason: collision with root package name */
    public final C20079513ag f11607Y;
    public final String Z;
    public final int a;
    public IPlayer b;
    public final AtomicReference<IPlayer> c;
    public final PlayerConfig.Type d;
    public PrepareData e;
    public volatile Surface f;
    public String g;
    public String h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11608m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public int r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f11609t;
    public long u;
    public final AtomicBoolean v;
    public IEventListener w;
    public IPrePrepareEventTimeListener x;
    public INorPrepareEventTimeListener y;
    public ILogObtainListener z;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LIZIZ(int i) {
        ISimplifyPlayer.CC.$default$startSamplePlayProgress(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ int LJ(String str) {
        return ISimplifyPlayer.CC.$default$getPreRenderState(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ IPlayer.VideoInfo LJIIIIZZ(String str) {
        return getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ float LJIIIZ(int i, String str) {
        return LJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ boolean LJIILIIL(String str) {
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ PrepareData LJJII() {
        return ISimplifyPlayer.CC.$default$getInnerMidrollPrepareData(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIIZ(int i, String str) {
        LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJIIJIL(PrepareData prepareData) {
        ISimplifyPlayer.CC.$default$nextPrepare(this, prepareData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ float LJJIJIL(float f) {
        ISimplifyPlayer.CC.$default$getSinglePlayerProgress(this, f);
        return f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJLIJ(Surface surface) {
        ISimplifyPlayer.CC.$default$setMidRollSurfaceDirectly(this, surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIL(PrepareData prepareData) {
        ISimplifyPlayer.CC.$default$prepareMidRollAd(this, prepareData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ boolean LJJJI(float f) {
        return ISimplifyPlayer.CC.$default$isMidrollAdPlayerHit(this, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ boolean LJJJJ() {
        return ISimplifyPlayer.CC.$default$isMidRollPlayerMode(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJJJIZL(C20110613fh c20110613fh) {
        ISimplifyPlayer.CC.$default$preCreateAheadSession(this, c20110613fh);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ String LJJJJJL(String str) {
        return LJJIII();
    }

    public void LJJLIIIJL(int i) {
    }

    public void LJJLIIIJLJLI(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void clearMidRollAd() {
        ISimplifyPlayer.CC.$default$clearMidRollAd(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ long getCurrentPosition(String str) {
        return getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ long getDuration(String str) {
        return getDuration();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void playAdWithInitialStart(int i) {
        ISimplifyPlayer.CC.$default$playAdWithInitialStart(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void resetAcceleratePlaySession() {
        ISimplifyPlayer.CC.$default$resetAcceleratePlaySession(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        ISimplifyPlayer.CC.$default$setAdOnUIPlayListener(this, onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void setMidRollSurface(Surface surface) {
        ISimplifyPlayer.CC.$default$setMidRollSurface(this, surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc) {
        ISimplifyPlayer.CC.$default$setOnSurfaceSwitchListener(this, interfaceC20097713dc);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void startSamplePlayProgress() {
        LIZIZ(300);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void stopSamplePlayProgress() {
        ISimplifyPlayer.CC.$default$stopSamplePlayProgress(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int LJIILJJIL() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PrepareData LJIIZILJ() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return this.Z;
    }

    public final void finalize() {
        LJJZZIII();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final OnUIPlayListener getOnUIPlayListener() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PlayerConfig.Type getPlayerType() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(com.ss.android.ugc.playerkit.model.PrepareData r29, java.lang.String r30, boolean r31, long r32, boolean r34) {
        /*
            Method dump skipped, instructions count: 2294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl.LJJLIL(com.ss.android.ugc.playerkit.model.PrepareData, java.lang.String, boolean, long, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution[] LIZ() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZJ() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.LIZJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZLLL() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null && iPlayerLJJJZ.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoMediaMeta LJFF() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.LJFF();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution LJI() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.LJI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution[] LJII() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int[] LJIIL() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.LJIIL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIILLIIL() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.LJIILLIIL();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String LJJIII() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.LJJIII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getCurrentPosition() {
        IPlayer iPlayer;
        if (!this.q && (iPlayer = this.b) != null) {
            return iPlayer.getCurrentPosition();
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution getCurrentResolution() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.getCurrentResolution();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getDuration() {
        IPlayer iPlayer;
        if (!this.q && (iPlayer = this.b) != null) {
            return iPlayer.getDuration();
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float getPlayerVolume() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.getPlayerVolume();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String getVersion() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.getVersion();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float getVolume() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.getVolume();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getWatchedDuration() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.getWatchedDuration();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isLoading() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.isLoading();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPaused() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.isPaused();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPlaying() {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            return iPlayer.isPlaying();
        }
        return false;
    }

    public static void LJLIL() {
        if (PlayerSettingCenter.INSTANCE.getPlayerFirstFrameDegrade2() > 0) {
            try {
                Thread.sleep(r1.getPlayerFirstFrameDegrade2());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.im.sim6", "slewhhad1pre8", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJIIJI() {
        if (this.b != null) {
            SimRadar.keyScan(this, "initDecoder", this);
            this.b.LJJIIZ();
        }
    }

    public final IPlayer LJJJZ() {
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        if (PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_PLAYER_LOCK_DEGRADE() && !Cbof.LJI) {
            return this.b;
        }
        return this.c.get();
    }

    public final boolean LJJLIIIJILLIZJL() {
        PrepareData prepareData = this.e;
        if (prepareData == null) {
            return true;
        }
        if (prepareData.LJJJJLL != null) {
            return false;
        }
        C13O3 c13o3 = prepareData.LJJIIJZLJL;
        if (c13o3 != null) {
            Object obj = c13o3.LIZ;
            if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJJLIIIJJI() {
        if (this.r != 1) {
            return false;
        }
        if (this.e == null || PlayerSettingCenter.isCallStartForResumeWhenPreparing().booleanValue()) {
            return true;
        }
        return !PreparingResumePageConfig.isPageEnable(r1.LJJJLL);
    }

    public final void LJJZZIII() {
        C20076813aF c20076813aF = this.H0;
        if (c20076813aF != null) {
            CopyOnWriteArrayList<InterfaceC20176913qO> copyOnWriteArrayList = C20177013qP.b;
            if (copyOnWriteArrayList.contains(c20076813aF)) {
                copyOnWriteArrayList.remove(c20076813aF);
                return;
            }
            return;
        }
        C20177013qP c20177013qP = C20177013qP.a;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getOption() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (!this.q && iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.getOption();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoInfo getVideoInfo() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            IPlayer.VideoInfo videoInfo = iPlayerLJJJZ.getVideoInfo();
            if (videoInfo != null) {
                videoInfo.LJIIJ = this.f11606X;
            }
            return videoInfo;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void init() {
        if (this.b == null) {
            LJJLIIIIJ();
            IPlayer iPlayer = this.b;
            if (iPlayer != null) {
                iPlayer.init();
            }
            this.L = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isMute() {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            if (iPlayerLJJJZ.isMute() || iPlayerLJJJZ.getPlayerVolume() <= 0.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void releaseCurrentPlayerManually() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, releaseCurrentPlayerManually(), no need to call here");
            sb.append(LJJJLL());
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.Z);
        sb.append("{");
        sb.append(LJJJLL());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJI() {
        this.r = 0;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, clearStatus, mStatus:");
            sb.append(this.r);
            sb.append(", prepareOnly:");
            sb.append(this.M);
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJL() {
        String str;
        if (!isPlaying()) {
            return;
        }
        long currentPosition = getCurrentPosition();
        long duration = getDuration();
        String str2 = this.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20080513aq c20080513aq = new C20080513aq(str, currentPosition, duration);
        C20091713ce.LJIJI.LJIILJJIL.onEvent$playerkit_simapicommon_release(c20080513aq);
        C20091813cf.LJIJI.LJIILJJIL.onEvent$playerkit_simapicommon_release(c20080513aq);
        C20091913cg.LJIJI.LJIILJJIL.onEvent$playerkit_simapicommon_release(c20080513aq);
        this.A.LIZJ(new C20087013bt(str2, new ARunnableS0S1100200_40(this, currentPosition, duration, str2, 1)));
        LJJJLIIL();
    }

    public final PlayerEvent LJJJLIIL() {
        long duration;
        boolean z;
        String str = this.g;
        if (str == null) {
            str = "";
        }
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            duration = iPlayer.getDuration();
        } else {
            duration = -1;
        }
        PrepareData prepareData = this.e;
        if (prepareData != null && prepareData.LJLLLLLL) {
            z = true;
        } else {
            z = false;
        }
        PlayerEvent playerEvent = new PlayerEvent(this.i, duration, str, z);
        playerEvent.LJII = isMute();
        PrepareData prepareData2 = this.e;
        if (prepareData2 != null) {
            C13O3 c13o3LIZJ = prepareData2.LIZJ();
            if (c13o3LIZJ != null) {
                Object obj = c13o3LIZJ.LIZ;
                if (obj instanceof String) {
                    playerEvent.LJIIIZ = Math.max(C13ZH.LIZ((String) obj), -1);
                }
            }
            MetaInfo metaInfo = this.e.LJIIZILJ;
            if (metaInfo != null) {
                String strategyTokens = metaInfo.getStrategyTokens();
                if (!TextUtils.isEmpty(strategyTokens)) {
                    playerEvent.LIZ("strategy_tokens", strategyTokens);
                }
            }
        }
        return playerEvent;
    }

    public final String LJJJLL() {
        String strLJIIIIZZ;
        String name = ThreadMethodProxy.currentThread().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ");
        Object obj = this.b;
        if (obj == null) {
            obj = "mPlayer = null";
        }
        sb.append(obj);
        sb.append(", ");
        if (this.f == null) {
            strLJIIIIZZ = "mSurface = null";
        } else {
            strLJIIIIZZ = C13XX.LJIIIIZZ(this.f);
        }
        sb.append(strLJIIIIZZ);
        sb.append(", ");
        sb.append(ISimplifyPlayer.CC.stateToString(this.r));
        sb.append(", ");
        String str = this.g;
        if (str == null) {
            str = "mSourceId = null";
        }
        sb.append(str);
        sb.append(", mUrlKey=");
        sb.append(this.I);
        sb.append(", mThreadName = ");
        sb.append(name);
        return StringBuilderCache.release(sb);
    }

    public final void LJJLIIIIJ() {
        IPlayInfoCallback iPlayInfoCallback = this.F;
        if (iPlayInfoCallback != null) {
            this.b = iPlayInfoCallback.LIZ(this.d);
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(", initPlayer, create mPlayer = ");
                sb.append(this.b);
                sb.append(", mSurface = ");
                sb.append(C13Y0.LJ(this.f));
                PlayerLog.LIZIZ("SimplifyPlayerImpl", StringBuilderCache.release(sb));
            }
            this.c.set(this.b);
        }
        this.b.LJIJJ(this.w);
        this.b.LJIIJJI(this.x);
        this.b.LJIJ(this.y);
        this.b.LJJIJL(new IVideoDecoderBufferListener(this) { // from class: X.13ad
            public final WeakReference<SimplifyPlayerImpl> LIZ;

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoDecoderBufferListener
            public final void LIZ() {
                SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ.get();
                if (simplifyPlayerImpl != null) {
                    final String str = simplifyPlayerImpl.g;
                    PlayerEvent playerEventLJJJLIIL = simplifyPlayerImpl.LJJJLIIL();
                    C20073113Ze c20073113Ze = simplifyPlayerImpl.A;
                    final ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(simplifyPlayerImpl, str, playerEventLJJJLIIL, 6);
                    c20073113Ze.LIZJ(new C20087713c0(str, aRunnableS43S1200000_40) { // from class: X.13c3
                        {
                            Intrinsics.checkNotNullParameter(aRunnableS43S1200000_40, "runnable");
                        }
                    });
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoDecoderBufferListener
            public final void LIZIZ() {
                SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ.get();
                if (simplifyPlayerImpl != null) {
                    final String str = simplifyPlayerImpl.g;
                    PlayerEvent playerEventLJJJLIIL = simplifyPlayerImpl.LJJJLIIL();
                    C20073113Ze c20073113Ze = simplifyPlayerImpl.A;
                    final ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(simplifyPlayerImpl, str, playerEventLJJJLIIL, 5);
                    c20073113Ze.LIZJ(new C20087713c0(str, aRunnableS43S1200000_40) { // from class: X.13c2
                        {
                            Intrinsics.checkNotNullParameter(aRunnableS43S1200000_40, "runnable");
                        }
                    });
                }
            }

            {
                this.LIZ = new WeakReference<>(this);
            }
        });
        this.b.LJJJZ(new C13ZI(this));
        this.r = -1;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void release() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, release()");
            sb.append(LJJJLL());
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        stop();
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            this.f11605O = false;
            this.q = true;
            iPlayer.release();
            this.q = false;
            LJJIIZI(false);
            this.b = null;
            this.c.set(null);
            this.r = 7;
            this.P = false;
            this.Q = false;
            this.D = null;
            PrepareData prepareData = this.e;
            if (prepareData != null) {
                prepareData.LIZIZ = null;
            }
            AtomicInteger atomicInteger = b1;
            atomicInteger.decrementAndGet();
            SessionManager sessionManager = SessionManager.LJJIIZ;
            atomicInteger.get();
            sessionManager.getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void sleep() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, sleep()");
            sb.append(LJJJLL());
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        this.L0 = false;
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            String str = this.g;
            long currentPosition = iPlayer.getCurrentPosition();
            if (str != null) {
                C20080313ao.LIZIZ.put(str, Long.valueOf(currentPosition));
            }
            pause();
            this.b.sleep();
            this.r = 6;
            this.D = null;
            PrepareData prepareData = this.e;
            if (prepareData != null) {
                prepareData.LIZIZ = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJ() {
        int i;
        boolean z;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, render(), mSurface = ");
            sb.append(C13Y0.LJ(this.f));
            sb.append(", mPlayer = ");
            sb.append(this.b);
            sb.append(" mStatus = ");
            sb.append(this.r);
            sb.append(", mPrepareOnly:");
            sb.append(this.M);
            sb.append("isRenderPrepareEnabled:");
            IPlayer iPlayer = this.b;
            if (iPlayer != null && iPlayer.LJJIJIIJIL()) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        if (this.M) {
            return;
        }
        this.l = true;
        IPlayer iPlayer2 = this.b;
        if (iPlayer2 != null && iPlayer2.LJJIJIIJIL() && (i = this.r) != 1 && i != 2 && i != 5 && i != 6 && i != 3) {
            LJJLIIJ(this.e, this.g, true, 0L, false);
        } else if (this.r == 2 || LJJLIIIJJIZ(this.e)) {
            start();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void pause() {
        int i;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, pause()");
            sb.append(LJJJLL());
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        this.L0 = false;
        IPlayer iPlayer = this.b;
        if (iPlayer != null && (i = this.r) <= 5 && i != 0) {
            PlayerConfig.Type type = this.d;
            if (((type != PlayerConfig.Type.Ijk && type != PlayerConfig.Type.IjkHardware) || iPlayer.isPlaying()) && (this.r != 5 || PlayerSettingCenter.isCallPauseWhenPaused().booleanValue())) {
                this.b.pause();
                int i2 = this.r;
                if (i2 < 5 || (i2 == 5 && !PlayerSettingCenter.isDisableDuplicatePauseCallback().booleanValue())) {
                    final String str = this.g;
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    final PlayerEvent playerEventLJJJLIIL = LJJJLIIL();
                    C20073113Ze c20073113Ze = this.A;
                    final Runnable runnable = new Runnable() { // from class: X.13b6
                        @Override // java.lang.Runnable
                        public final void run() {
                            SimplifyPlayerImpl simplifyPlayerImpl = this.a;
                            PlayerEvent playerEvent = playerEventLJJJLIIL;
                            long j = jCurrentTimeMillis;
                            long j2 = jElapsedRealtime;
                            String str2 = str;
                            IBusinessPlayInterceptor iBusinessPlayInterceptor = SimplifyPlayerImpl.P0;
                            simplifyPlayerImpl.getClass();
                            playerEvent.LIZLLL = j;
                            playerEvent.LJFF = j;
                            playerEvent.LJ = j2;
                            simplifyPlayerImpl.C.onPausePlay(str2);
                            simplifyPlayerImpl.C.onPausePlay(str2, playerEvent);
                        }
                    };
                    c20073113Ze.LIZJ(new AbstractC20074613Zt(str, runnable) { // from class: X.13bp
                        {
                            Intrinsics.checkNotNullParameter(runnable, "runnable");
                        }
                    });
                }
            }
            if (this.r == 1 && !this.L) {
                this.k = true;
            }
            this.r = 5;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void start() {
        PrepareData prepareData;
        IPlayer iPlayer;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, start()");
            sb.append(LJJJLL());
            sb.append(", mPrepareOnly:");
            sb.append(this.M);
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        if (this.M) {
            return;
        }
        SimRadar.keyScan(this, "start", new Object[0]);
        if (this.b != null) {
            if (this.r == 2 || LJJLIIIJJIZ(this.e)) {
                boolean z = true;
                if ((this.f != null && this.f.isValid()) || ((prepareData = this.e) != null && !prepareData.LJIILIIL)) {
                    if (PlayerLog.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SimplifyPlayerImpl, start surface = ");
                        sb2.append(C13XX.LJIIIIZZ(this.f));
                        sb2.append(", mSimplifyPlayer = ");
                        sb2.append(this.b);
                        PlayerLog.LIZ(StringBuilderCache.release(sb2));
                    }
                    PrepareData prepareData2 = this.e;
                    if (prepareData2 == null || !prepareData2.LJIILIIL) {
                        z = false;
                    }
                    if ((!PlayerSettingCenter.INSTANCE.getTryFixDuplicateSetSurface() || (iPlayer = this.b) == null || iPlayer.getSurface() == null || !this.b.getSurface().isValid() || this.b.getSurface() != this.f) && C13XX.LIZLLL(z)) {
                        this.b.setSurface(this.f);
                    }
                    IPlayInfoCallback iPlayInfoCallback = this.F;
                    if (iPlayInfoCallback != null) {
                        iPlayInfoCallback.LJ();
                    }
                    this.b.start();
                    this.r = 3;
                    this.L0 = false;
                    return;
                }
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZ("SimplifyPlayerImpl, call start later when surface is available");
                }
                SimRadar.warnScan(this, "start", "Surface-Invalid", this.g);
                this.L0 = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void stop() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, stop()");
            sb.append(LJJJLL());
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        LJJZZIII();
        this.L0 = false;
        if (this.r == 6) {
            return;
        }
        boolean z = true;
        if (PlayerSettingCenter.getUseCurrentPosOffset()) {
            String info = (String) execCommand(C20070613Yf.e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("savePosOffsetInfo ,sourceId = ");
            sb2.append(this.g);
            sb2.append(",uri = ");
            sb2.append(this.h);
            sb2.append(",posOffsetInfo = ");
            sb2.append(info);
            C20101313eC.LIZ("PosOffsetInfoCache", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(this.g) && !TextUtils.isEmpty(info)) {
                InterfaceC470030IOo interfaceC470030IOo = PosOffsetInfoCache.LIZ;
                String sourceId = this.g;
                Intrinsics.checkNotNullParameter(sourceId, "sourceId");
                Intrinsics.checkNotNullParameter(info, "info");
                List listLIZIZ = PosOffsetInfoCache.LIZIZ(info);
                if (!listLIZIZ.isEmpty()) {
                    PosOffsetInfoCache.LIZ().put(sourceId, listLIZIZ);
                    PosOffsetInfoCache.LIZ.putString(sourceId, info);
                }
            }
        }
        if (this.b != null) {
            pause();
            IPlayer iPlayer = this.b;
            if (!PlayerSettingCenter.getEngineReleaseSkipStop() || !this.v.get()) {
                z = false;
            }
            iPlayer.LJJIJIIJI(z);
            this.b.stop();
            this.r = 6;
            this.D = null;
            PrepareData prepareData = this.e;
            if (prepareData != null) {
                prepareData.LIZIZ = null;
            }
        }
        this.R = false;
        this.f11605O = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLI() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl.LJLI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resume() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl.resume():void");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIZ(ILogObtainListener iLogObtainListener) {
        this.z = iLogObtainListener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJIL(IPlayInfoCallback iPlayInfoCallback) {
        this.F = iPlayInfoCallback;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJJ(InterfaceC20099213dr interfaceC20099213dr) {
        this.G = interfaceC20099213dr;
    }

    public SimplifyPlayerImpl(PlayerConfig.Type type) {
        this(type, 0);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIILL(EffectInfo effectInfo) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.LJIILL(effectInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJJLI(int i) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.LJIJJLI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        return this.C.equals(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIIZI(boolean z) {
        this.v.getAndSet(z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configGaussianParams(Bundle bundle) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.configGaussianParams(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void seekTo(float f) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.seekTo(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.setAudioProcessorListener(interfaceC20065613Wh);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        this.x = iPrePrepareEventTimeListener;
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.LJIIJJI(iPrePrepareEventTimeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener) {
        this.y = iNorPrepareEventTimeListener;
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.LJIJ(iNorPrepareEventTimeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJJ(IEventListener iEventListener) {
        this.w = iEventListener;
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.LJIJJ(iEventListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configManualResolution(ManualResolution manualResolution) {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            iPlayerLJJJZ.configManualResolution(manualResolution);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configResolution(IResolution iResolution) {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            iPlayerLJJJZ.configResolution(iResolution);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setExternalLog(String str) {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            iPlayerLJJJZ.setExternalLog(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setLoop(boolean z) {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            iPlayerLJJJZ.setLooping(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJJI(int i) {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (!this.q && iPlayerLJJJZ != null) {
            return iPlayerLJJJZ.LJJI(i);
        }
        return -1.0f;
    }

    public final void LJJLJLI(Map<String, Object> map) {
        boolean z = true;
        if (1 != this.i) {
            z = false;
        }
        ((HashMap) map).put("bytevc1", Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        if (onUIPlayListener == null) {
            this.C = OnUIPlayListener.Empty;
        } else {
            this.C = onUIPlayListener;
            SimRadar.keyScan(this, "setOnUIPlayListener", onUIPlayListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setRadioModeEnable(boolean z) {
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            iPlayerLJJJZ.setRadioModeEnable(z);
        }
        if (this.e != null && PlayerSettingCenter.getRadioModeBugfix()) {
            this.e.LJLIIIL = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJ(Surface surface) {
        SimRadar.keyScan(this, "setSurfaceDirectly", surface, LJJJLL());
        String str = this.g;
        Surface surface2 = this.f;
        if (str == null) {
            str = "";
        }
        C13YM c13ym = new C13YM(str, surface2, surface, true);
        C20091713ce.LJIJI.LJIIZILJ.onEvent$playerkit_simapicommon_release(c13ym);
        C20091813cf.LJIJI.LJIIZILJ.onEvent$playerkit_simapicommon_release(c13ym);
        C20091913cg.LJIJI.LJIIZILJ.onEvent$playerkit_simapicommon_release(c13ym);
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.setSurface(surface);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJ(String str) {
        if (str != null && str.equals(this.g)) {
            String str2 = this.g;
            this.A.LIZJ(new C20086813br(str2, new ARunnableS43S1200000_40(this, str2, LJJJLIIL(), 0)));
        }
    }

    public final String LJJL(PrepareData prepareData) {
        C20044813Oh c20044813Oh;
        DashPlayInfo dashPlayInfo = prepareData.LJJJJLL;
        if (dashPlayInfo != null) {
            C13R3 c13r3 = dashPlayInfo.LIZIZ;
            if (c13r3 != null && c13r3.getVideoId() != null) {
                return prepareData.LJJJJLL.LIZIZ.getVideoId();
            }
            return prepareData.LJJJJLL.LJ;
        }
        if (prepareData.LIZJ() != null && (c20044813Oh = prepareData.LIZJ().LIZLLL) != null && !TextUtils.isEmpty(c20044813Oh.LJ)) {
            return c20044813Oh.LJ;
        }
        return this.h;
    }

    public final boolean LJJLIIIJJIZ(PrepareData prepareData) {
        if (PlayerSettingCenter.getSimPlayerOnPrepareOpt() && this.r == 1 && prepareData != null) {
            if (PlayerSettingCenter.getSimPlayerOnPrepareOptAfterColdboot()) {
                ArrayList<Runnable> arrayList = Cbof.LIZ;
                if (!Cbof.LJI) {
                    return false;
                }
            }
            if (C20044713Og.LIZ().LJFF(prepareData.LJJI).LIZIZ() > PlayerSettingCenter.getSimPlayerOnPrepareOptMinCacheSize()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        PrepareData prepareData;
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (!this.q && iPlayerLJJJZ != null) {
            if ((playerCommand instanceof C1685790trS) && (prepareData = this.e) != null) {
                prepareData.LJIILIIL = ((C1685790trS) playerCommand).d;
            }
            if (playerCommand instanceof C13QC) {
                PrepareData prepareData2 = this.e;
                if (prepareData2 == null) {
                    return null;
                }
                return (T) Boolean.valueOf(prepareData2.LJIILIIL);
            }
            return (T) iPlayerLJJJZ.execCommand(playerCommand);
        }
        return (T) playerCommand.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume(String str) {
        if (TextUtils.isEmpty(str) && PlayerSettingCenter.isFixEmptySourceIdResumeErr().booleanValue()) {
            resume();
        } else {
            if (TextUtils.isEmpty(str) || !str.equals(this.g)) {
                return;
            }
            resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setPlaySpeed(float f) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlaySpeed mPlayer = ");
            sb.append(this.b);
            sb.append(", playSpeed = ");
            sb.append(f);
            PlayerLog.LIZIZ("SimplifyPlayerImpl", StringBuilderCache.release(sb));
        }
        IPlayer iPlayerLJJJZ = LJJJZ();
        if (iPlayerLJJJZ != null) {
            iPlayerLJJJZ.setPlaySpeed(f);
        }
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        int i;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, pause() fromInternal");
            sb.append(LJJJLL());
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        this.L0 = false;
        IPlayer iPlayer = this.b;
        if (iPlayer != null && (i = this.r) <= 5 && i != 0) {
            PlayerConfig.Type type = this.d;
            if (((type != PlayerConfig.Type.Ijk && type != PlayerConfig.Type.IjkHardware) || iPlayer.isPlaying()) && (this.r != 5 || PlayerSettingCenter.isCallPauseWhenPaused().booleanValue())) {
                this.b.pause();
                int i2 = this.r;
                if (i2 < 5 || (i2 == 5 && !PlayerSettingCenter.isDisableDuplicatePauseCallback().booleanValue())) {
                    System.currentTimeMillis();
                    SystemClock.elapsedRealtime();
                }
            }
            if (this.r == 1 && !this.L) {
                this.k = true;
            }
            this.r = 5;
        }
    }

    public final void LJJLJ(PrepareData prepareData) {
        int i;
        C20044813Oh c20044813Oh;
        int iIsBytevc1;
        SimBitRate simBitRate;
        InterfaceC20093213ct interfaceC20093213ct;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getShouldAdjustToMdlUrl() && prepareData.LIZJ() != null) {
            String str = (String) prepareData.LIZJ().LIZ;
            if (!TextUtils.isEmpty(str) && str.contains("127.0.0.1") && !p1) {
                IPlayer iPlayer = this.b;
                if (iPlayer != null && !iPlayer.LJJJI()) {
                    this.b.LJJJJ();
                }
                C13O3 c13o3 = prepareData.LJJIIJZLJL;
                if (c13o3 != null && (interfaceC20093213ct = prepareData.LIZLLL) != null) {
                    prepareData.LJJIIJZLJL = interfaceC20093213ct.LIZIZ(c13o3);
                }
                p1 = true;
            }
        }
        this.i = prepareData.LJIIJ;
        if (prepareData.LJJJJLL == null && playerSettingCenter.getEngineReuseOptCodecAdjust().booleanValue()) {
            if (prepareData.LIZJ() != null) {
                this.i = prepareData.LIZJ().LIZJ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, adjust bytevc1 : ");
            sb.append(prepareData.LJIIJ);
            sb.append(" -> ");
            sb.append(this.i);
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        DashPlayInfo dashPlayInfo = prepareData.LJJJJLL;
        if (dashPlayInfo != null && dashPlayInfo.LIZ() != null) {
            C13OG c13ogLIZ = prepareData.LJJJJLL.LIZ();
            if (c13ogLIZ.LJIJ && (simBitRate = c13ogLIZ.LIZ) != null) {
                iIsBytevc1 = simBitRate.isBytevc1();
            } else {
                iIsBytevc1 = c13ogLIZ.LJIJI;
            }
            this.i = iIsBytevc1;
        }
        IPlayer iPlayer2 = this.b;
        if (iPlayer2 != null) {
            C13O3 c13o32 = prepareData.LJJIIJZLJL;
            if (c13o32 != null && (c20044813Oh = c13o32.LIZLLL) != null) {
                i = c20044813Oh.LIZJ;
            } else {
                i = -1;
            }
            iPlayer2.LJJLIIIJL(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void prepare(PrepareData prepareData) {
        Looper looperMyLooper;
        if (Looper.myLooper() == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperMyLooper = Looper.myLooper();
        }
        if (looperMyLooper != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler, "SimplifyPlayerImpl_prepare_playThreadHandler");
            this.B = transmitHandler;
        }
        if (PlayerSettingCenter.isEnableSetSurfaceCallbackForColdBoot().booleanValue() && prepareData != null && prepareData.LJJIZ && prepareData.LJIJI == null && this.f == null) {
            C20076813aF c20076813aF = this.H0;
            if (c20076813aF != null) {
                CopyOnWriteArrayList<InterfaceC20176913qO> copyOnWriteArrayList = C20177013qP.b;
                if (!copyOnWriteArrayList.contains(c20076813aF)) {
                    copyOnWriteArrayList.add(c20076813aF);
                }
            } else {
                C20177013qP c20177013qP = C20177013qP.a;
            }
        }
        if (prepareData == null) {
            SimRadar.errorScan(this, "prepare", new StartFailed("PrepareData-NULL"), new Object[0]);
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-DataNull1");
            return;
        }
        boolean z = TraceDumpManager.LIZ;
        TraceDumpManager.LJ(prepareData.LJI, "prepare_play", prepareData.LJIJ);
        this.H = prepareData.LJIIIIZZ;
        this.h = prepareData.LJJ;
        this.o = 0;
        LJJLIIJ(prepareData, prepareData.LJI, prepareData.LJII, 0L, false);
        TraceDumpManager.LIZLLL(prepareData.LJI, "prepare_play", prepareData.LJIJ);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setSurface(Surface surface) {
        boolean z;
        IPlayer iPlayer;
        if (this.L && surface != null) {
            this.p = false;
            this.L = false;
        } else {
            if (this.f != surface) {
                z = true;
            } else {
                z = false;
            }
            this.p = z;
        }
        if (this.f != surface) {
            String str = this.g;
            Surface surface2 = this.f;
            if (str == null) {
                str = "";
            }
            C13YM c13ym = new C13YM(str, surface2, surface, false);
            C20091713ce.LJIJI.LJIIZILJ.onEvent$playerkit_simapicommon_release(c13ym);
            C20091813cf.LJIJI.LJIIZILJ.onEvent$playerkit_simapicommon_release(c13ym);
            C20091913cg.LJIJI.LJIIZILJ.onEvent$playerkit_simapicommon_release(c13ym);
        }
        this.f = surface;
        if (PlayerSettingCenter.isEnableStateCheckBeforeCalling() && (iPlayer = this.b) != null) {
            iPlayer.setSurface(surface);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callStartAfterSetSurface: ");
        sb.append(this.L0);
        SimRadar.keyScan(this, "setSurface", LJJJLL(), StringBuilderCache.release(sb));
        if (this.L0 && PlayerSettingCenter.INSTANCE.getCALL_START_AFTER_SURFACE_WHEN_START_WITHOUT_SURFACE().booleanValue()) {
            if (PlayerLog.LIZ) {
                PlayerLog.LIZ("SimplifyPlayerImpl, call start when surface is available");
            }
            start();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIFFI(int i, int i2) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.LJJIFFI(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configCropParams(boolean z, Bundle bundle) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.configCropParams(z, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configLayoutParams(int i, Bundle bundle) {
        IPlayer iPlayer = this.b;
        if (iPlayer != null) {
            iPlayer.configLayoutParams(i, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(String str, PlayerCommand<T> playerCommand) {
        return (T) execCommand(playerCommand);
    }

    public static IPlayer.VideoInfo LJJLI(IPlayer iPlayer, IPlayer.VideoInfo videoInfo) {
        if (PlayerSettingCenter.INSTANCE.getEnableOddOpt()) {
            return videoInfo;
        }
        return iPlayer.getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJIIJ(String str, String str2) {
        String str3;
        String str4 = this.g;
        if (str4 != null && str4.equals(str) && (str3 = this.I) != null && str3.equals(str2)) {
            return true;
        }
        return false;
    }

    public final void LJJZ(PrepareData prepareData, Map<String, Object> map) {
        HashMap map2 = (HashMap) map;
        map2.put("key", this.I);
        if (prepareData.LLII && !TextUtils.isEmpty(prepareData.LJJIFFI)) {
            map2.put("header_check_sum", prepareData.LJJIFFI);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setVolume(float f, float f2) {
        if (this.b != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume:");
            sb.append(f);
            SimRadar.keyScan(this, StringBuilderCache.release(sb), new Object[0]);
            this.b.setVolume(f, f2);
        }
    }

    public static int LJJJJZ(int i, String str) {
        if (i <= 0) {
            return -1;
        }
        if (TextUtils.isEmpty(str)) {
            return -2;
        }
        List<SimBitRate> listLIZLLL = SessionManager.LJJIIZ.LIZLLL(str);
        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
            for (int i2 = 0; i2 < listLIZLLL.size(); i2++) {
                if (listLIZLLL.get(i2) != null && listLIZLLL.get(i2).getBitRate() == i) {
                    return i2;
                }
            }
            return -4;
        }
        return -3;
    }

    public final void LJJZZI(String str, PrepareData prepareData) {
        if (Config.getInstance().isCallbackCompletionFix()) {
            C13YV.LIZ(C20058513To.LIZIZ(this.g, prepareData, "prepareWhenResume"));
            if (prepareData != null && prepareData.LJJIIJ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                PlayerEvent playerEvent = new PlayerEvent(prepareData.LJI);
                MetaInfo metaInfo = prepareData.LJIIZILJ;
                if (metaInfo != null) {
                    String strategyTokens = metaInfo.getStrategyTokens();
                    if (!TextUtils.isEmpty(strategyTokens)) {
                        playerEvent.LIZ("strategy_tokens", strategyTokens);
                    }
                }
                playerEvent.LJII = isMute();
                playerEvent.LIZIZ(V0.getVideoPlayRequestInfo(prepareData.LJI, prepareData.LJZL.LJII));
                this.A.LIZJ(new C20086713bq(prepareData.LJI, new ARunnableS0S0300200_40(this, playerEvent, prepareData, jCurrentTimeMillis, jElapsedRealtime, 0)));
            }
        }
        LJJLIIJ(prepareData, str, true, 0L, false);
    }

    public SimplifyPlayerImpl(PlayerConfig.Type type, int i) {
        this.a = -1;
        this.g = "";
        this.f11609t = -1L;
        this.u = -1L;
        this.v = new AtomicBoolean(false);
        this.C = OnUIPlayListener.Empty;
        this.N = true;
        this.f11605O = false;
        this.S = false;
        this.T = -1L;
        this.f11606X = -1L;
        this.H0 = new C20076813aF(this);
        this.L0 = false;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(C20080213an.LIZIZ, C20080213an.LIZJ), C20080213an.LIZLLL), C20080213an.LJ);
        C20080213an.LIZIZ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplifyPlayer#");
        sb.append(C20080213an.LIZ(iCoerceAtLeast));
        this.Z = StringBuilderCache.release(sb);
        InterfaceC20093713cy.L2.getClass();
        this.A = C20073113Ze.a;
        this.d = type;
        this.c = new AtomicReference<>(null);
        this.W = new C13ZG();
        C20079513ag c20079513ag = new C20079513ag(this);
        this.f11607Y = c20079513ag;
        c20079513ag.LJIIIZ = PlayerSettingCenter.INSTANCE.getEnablePlayerInstanceMonitor();
        b1.incrementAndGet();
        int i2 = g1 + 1;
        g1 = i2;
        this.a = i2;
    }

    public static void LJJLL(PrepareData prepareData, Map map) {
        DashPlayInfo dashPlayInfo = prepareData.LJJJJLL;
        if (dashPlayInfo != null && dashPlayInfo.LIZ != null && dashPlayInfo.LIZ() != null) {
            HashMap map2 = (HashMap) map;
            map2.put("is_open_super_resolution", Boolean.valueOf(prepareData.LJJJJLL.LIZ().LJIIIZ));
            map2.put("super_resolution_sharpen_strength", Integer.valueOf(prepareData.LJJJJLL.LIZ().LJIIJ));
            map2.put("async_init_sr", Boolean.valueOf(prepareData.LJJJJLL.LIZ().LJIIZILJ));
            map2.put("header_enable_sharpen", Boolean.valueOf(prepareData.LJJJJLL.LIZ().LJIIL));
            map2.put("header_one_play_sr_algorithm", Integer.valueOf(prepareData.LJJJJLL.LIZ().LJIILJJIL));
            map2.put("header_one_play_sr_scale_type", Integer.valueOf(prepareData.LJJJJLL.LIZ().LJIILL));
            map2.put("header_one_play_sr_is_sharp", Boolean.valueOf(prepareData.LJJJJLL.LIZ().LJIILLIIL));
            return;
        }
        if (prepareData.LIZJ() == null) {
            return;
        }
        HashMap map3 = (HashMap) map;
        map3.put("is_open_super_resolution", Boolean.valueOf(prepareData.LIZJ().LJIIIZ));
        map3.put("super_resolution_sharpen_strength", Integer.valueOf(prepareData.LIZJ().LJIIJ));
        map3.put("async_init_sr", Boolean.valueOf(prepareData.LIZJ().LJIILJJIL));
        map3.put("header_enable_sharpen", Boolean.valueOf(prepareData.LIZJ().LJIIIIZZ));
        map3.put("header_one_play_sr_algorithm", Integer.valueOf(prepareData.LIZJ().LJIIJJI));
        map3.put("header_one_play_sr_scale_type", Integer.valueOf(prepareData.LIZJ().LJIIL));
        map3.put("header_one_play_sr_is_sharp", Boolean.valueOf(prepareData.LIZJ().LJIILIIL));
    }

    public final void LJJJJLL(PrepareData prepareData, boolean z) {
        boolean z2;
        InterfaceC20045313Om<Long, Long> interfaceC20045313Om;
        C13ZG c13zg = this.W;
        c13zg.LIZ = 0;
        c13zg.LIZIZ = 0;
        c13zg.LIZJ = false;
        c13zg.LIZLLL = false;
        c13zg.LJ.setLength(0);
        c13zg.LJFF.setLength(0);
        this.K = ThreadMethodProxy.currentThread().getId();
        this.i = 0;
        this.k = false;
        this.l = false;
        this.f11608m = false;
        this.n = 0;
        this.p = false;
        this.q = false;
        this.P = false;
        this.Q = false;
        this.L0 = false;
        LJJIIZI(false);
        this.e = prepareData;
        this.s = System.currentTimeMillis();
        if (prepareData.LJJJJLL != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        C20079513ag c20079513ag = this.f11607Y;
        if (c20079513ag.LIZ == -1) {
            c20079513ag.LIZ = SystemClock.elapsedRealtimeNanos();
        }
        if (this.b == null) {
            SimRadar.keyScan(this, "createPlayer: mPlayer = null, just call initPlayer().", new Object[0]);
            LJJLIIIIJ();
            return;
        }
        if (this.r == -1 && PlayerSettingCenter.isEnableCreatePlayerOpt().booleanValue()) {
            SimRadar.keyScan(this, "createPlayer: mStatus = STATE_INIT, do nothing.", new Object[0]);
            return;
        }
        if (!prepareData.LJJIL) {
            if (prepareData.LJJIJIL) {
                SimRadar.keyScan(this, "createPlayer: needSetCookieToken, so release and init", new Object[0]);
                this.b.pause();
                this.b.stop();
                this.b.release();
                this.b = null;
                this.c.set(null);
                LJJLIIIIJ();
                return;
            }
            SimRadar.keyScan(this, "createPlayer: reset", new Object[0]);
            this.f11607Y.LJIIIIZZ = 1;
            boolean z3 = prepareData.LJJJI;
            this.q = true;
            IPlayer iPlayer = this.b;
            if (iPlayer != null) {
                iPlayer.LIZIZ(z3);
            }
            this.q = false;
            LJJIIZI(false);
            this.r = 0;
            this.P = false;
            this.Q = false;
            if (PlayerLog.LIZ) {
                PlayerLog.LIZ("SimplifyPlayerImpl, resetPlayer()");
            }
            if (this.e != null && PlayerSettingCenter.INSTANCE.getUPDATE_AUDIO_ADDR_WHEN_PLAYER_RESET()) {
                PrepareData prepareData2 = this.e;
                if (prepareData2.LJJLJ && (interfaceC20045313Om = prepareData2.LLIIII) != null) {
                    prepareData2.LJJLJLI = interfaceC20045313Om.apply(prepareData2.LJJLJLI);
                }
            }
            if (!z) {
                return;
            }
            this.b.LJJLI();
            return;
        }
        SimRadar.keyScan(this, "createPlayer: do nothing", new Object[0]);
    }

    public final void LJJJJLI(PrepareData prepareData, Map<String, Object> map, boolean z) {
        int i;
        int i2;
        if (!z) {
            if (map != null) {
                HashMap map2 = (HashMap) map;
                map2.put("is_play_loop", Boolean.valueOf(prepareData.LJIIIIZZ.isPlayLoop()));
                int i3 = prepareData.LJJIJ;
                if (i3 > 0) {
                    map2.put("loop_start_time_ms", Integer.valueOf(i3));
                }
                int i4 = prepareData.LJJIJIIJI;
                if (i4 > 0) {
                    map2.put("loop_end_time_ms", Integer.valueOf(i4));
                }
                int i5 = prepareData.LJLLL;
                if (i5 >= 0 && (i2 = prepareData.LJLLLL) >= 0 && i2 >= i5) {
                    map2.put("play_loop_start_time", Integer.valueOf(i5));
                    map2.put("play_loop_end_time", Integer.valueOf(prepareData.LJLLLL));
                    return;
                }
                return;
            }
            return;
        }
        int i6 = prepareData.LJLLL;
        if (i6 < 0 || (i = prepareData.LJLLLL) < 0 || i < i6) {
            return;
        }
        this.b.LJJJLIIL(i6, i);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [X.13aK] */
    public final void LJLIIIL(final String str, final MediaError error, final String str2) {
        String str3 = this.g;
        Intrinsics.checkNotNullParameter(error, "error");
        if (str3 == null) {
            str3 = "";
        }
        C20081813b3 c20081813b3 = new C20081813b3(str3, error);
        C20091713ce.LJIJI.LJII.onEvent$playerkit_simapicommon_release(c20081813b3);
        C20091813cf.LJIJI.LJII.onEvent$playerkit_simapicommon_release(c20081813b3);
        C20091913cg.LJIJI.LJII.onEvent$playerkit_simapicommon_release(c20081813b3);
        final PlayerEvent playerEventLJJJLIIL = LJJJLIIL();
        PrepareData prepareData = this.e;
        if (prepareData != null) {
            playerEventLJJJLIIL.LIZIZ(V0.getVideoPlayFail(this.g, prepareData.LJZL.LJII));
            C13O3 c13o3 = prepareData.LJJIIJZLJL;
            if (c13o3 != null) {
                playerEventLJJJLIIL.LIZIZ(c13o3.LJJI.LIZ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this.T);
        playerEventLJJJLIIL.LIZ("cur_position", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        C20079513ag c20079513ag = this.f11607Y;
        c20079513ag.getClass();
        sb2.append(SystemClock.elapsedRealtimeNanos() - c20079513ag.LIZJ);
        playerEventLJJJLIIL.LIZ("time_since_prepare", StringBuilderCache.release(sb2));
        playerEventLJJJLIIL.LIZ(PushMessageHelper.ERROR_TYPE, str2);
        C20073113Ze c20073113Ze = this.A;
        final ?? r4 = new Runnable() { // from class: X.13aK
            @Override // java.lang.Runnable
            public final void run() {
                SimplifyPlayerImpl simplifyPlayerImpl = this.a;
                String str4 = str2;
                MediaError mediaError = error;
                String str5 = str;
                PlayerEvent playerEvent = playerEventLJJJLIIL;
                IBusinessPlayInterceptor iBusinessPlayInterceptor = SimplifyPlayerImpl.P0;
                simplifyPlayerImpl.getClass();
                SimRadar.errorScan(simplifyPlayerImpl, str4, new PlayFailed(mediaError.toString()), new Object[0]);
                SimRadar.analyzer().getClass();
                C13XM.LIZIZ(str4);
                simplifyPlayerImpl.C.onPlayFailed(mediaError);
                simplifyPlayerImpl.C.onPlayFailed(str5, mediaError);
                simplifyPlayerImpl.C.onPlayFailed(str5, mediaError, playerEvent);
            }
        };
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str, r4) { // from class: X.13bW
            {
                Intrinsics.checkNotNullParameter(r4, "runnable");
            }
        });
    }

    public static void LJLIIL(InterfaceC20099213dr interfaceC20099213dr, String str, int i, int i2) {
        if (interfaceC20099213dr != null && !TextUtils.isEmpty(str) && i2 >= 0) {
            C20080113am c20080113am = (C20080113am) interfaceC20099213dr;
            if (!TextUtils.isEmpty(str)) {
                if (i != 3) {
                    if (i == 4) {
                        C20091113cY c20091113cYLJIIL = c20080113am.LIZ.LJIIL(str);
                        c20091113cYLJIIL.LIZJ = i2;
                        c20080113am.LIZ.LJIL(str, c20091113cYLJIIL);
                        return;
                    }
                    return;
                }
                C20091113cY c20091113cYLJIIL2 = c20080113am.LIZ.LJIIL(str);
                c20091113cYLJIIL2.LIZLLL = i2;
                c20080113am.LIZ.LJIL(str, c20091113cYLJIIL2);
            }
        }
    }

    public final void LJJLIIIJ(PrepareData prepareData, Map<String, Object> map, long j, boolean z) {
        int iLongValue;
        Long l;
        if (this.S && this.T > 0 && PlayerSettingCenter.isEnableErrorRetryWithInitialTime()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initPlayerStartTime: isOnErrorRetry and curPositionForErrorRetry = ");
            sb.append(this.T);
            SimRadar.keyScan(this, StringBuilderCache.release(sb), new Object[0]);
            ((HashMap) map).put("init_start_time_ms", Long.valueOf(this.T));
            return;
        }
        if (this.U && this.V > 0 && prepareData.LJJIIZI <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initPlayerStartTime: isAutoReleased and posBeforeAutoRelease = ");
            sb2.append(this.V);
            SimRadar.keyScan(this, StringBuilderCache.release(sb2), new Object[0]);
            ((HashMap) map).put("init_start_time_ms", Integer.valueOf(this.V));
            return;
        }
        if (prepareData.LJJIIZI > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initPlayerStartTime: prepareData.initialStartTimeMs = ");
            sb3.append(prepareData.LJJIIZI);
            SimRadar.keyScan(this, StringBuilderCache.release(sb3), new Object[0]);
            ((HashMap) map).put("init_start_time_ms", Integer.valueOf(prepareData.LJJIIZI));
        }
        String str = this.g;
        if (str != null && (l = C20080313ao.LIZIZ.get(str)) != null) {
            iLongValue = (int) l.longValue();
        } else {
            iLongValue = 0;
        }
        C20080313ao.LIZIZ.clear();
        if (iLongValue > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("initPlayerStartTime: resumePosition = ");
            sb4.append(iLongValue);
            SimRadar.keyScan(this, StringBuilderCache.release(sb4), new Object[0]);
            ((HashMap) map).put("init_start_time_ms", Integer.valueOf(iLongValue));
        }
        if (z && j > 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("initPlayerStartTime: fromResume and position = ");
            sb5.append(j);
            SimRadar.keyScan(this, StringBuilderCache.release(sb5), new Object[0]);
            ((HashMap) map).put("init_start_time_ms", Integer.valueOf((int) j));
        }
        int initialStartTime = (int) P0.getInitialStartTime(this.g);
        if (initialStartTime > 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("initPlayerStartTime: interceptor.getInitialStartTime = ");
            sb6.append(initialStartTime);
            SimRadar.keyScan(this, StringBuilderCache.release(sb6), new Object[0]);
            ((HashMap) map).put("init_start_time_ms", Integer.valueOf(initialStartTime));
        }
    }

    public final void LJL(String str, int i, C13O3 c13o3, DashPlayInfo dashPlayInfo, boolean z) {
        boolean z2 = true;
        SimRadar.errorScan(this, "reportEmptyUrlPlayFailed", new PlayFailed("EmptyUrl"), str);
        SimRadar.analyzer().getClass();
        C13XM.LIZIZ("PF-1");
        if (PlayerSettingCenter.INSTANCE.getEnableEmptyUrlReportFailed() || z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("processUrlData", c13o3.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.im.sim6", "rempurplfai", "java/lang/Throwable", ProfileManager.VERSION);
            }
            MediaError mediaError = new MediaError(i, -203, -203, str, jSONObject);
            if (dashPlayInfo == null) {
                z2 = false;
            }
            mediaError.isDash = z2;
            mediaError.LIZIZ = LJJLIIIJILLIZJL() ? 1 : 0;
            LJLIIIL(this.g, mediaError, "PF-1");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x032e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(com.ss.android.ugc.playerkit.model.PrepareData r13, java.lang.String r14, boolean r15, long r16, boolean r18) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl.LJJLIIJ(com.ss.android.ugc.playerkit.model.PrepareData, java.lang.String, boolean, long, boolean):void");
    }
}
