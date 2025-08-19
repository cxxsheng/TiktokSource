package com.bytedance.android.livesdk.player;

import X.C0ZNX;
import X.C0ZPO;
import X.C0ZVP;
import X.C0ZXR;
import X.C0ZXU;
import X.C0ZYK;
import X.C0ZYN;
import X.C0ZYR;
import X.C0ZZ2;
import X.C0ZZ9;
import X.C0ZZZ;
import X.C1659906Ve;
import X.C436960Gy3;
import X.C902970ZNs;
import X.C903470ZPq;
import X.C903530ZPw;
import X.C904920ZVf;
import X.C905330ZWu;
import X.C905350ZWw;
import X.C905480ZXj;
import X.C905700ZYf;
import X.C905720ZYh;
import X.C905780ZYn;
import X.C905790ZYo;
import X.C905900ZYz;
import X.C905920ZZb;
import X.C905960ZZf;
import X.C905970ZZg;
import X.C905990ZZi;
import X.C906000ZZj;
import X.C906010ZZk;
import X.C906020ZZl;
import X.C906030ZZm;
import X.C906060ZZp;
import X.C906070ZZq;
import X.C906080ZZr;
import X.C906090ZZs;
import X.C906100ZZt;
import X.C906110ZZu;
import X.C906120ZZv;
import X.C906130ZZw;
import X.C906140ZZx;
import X.C906150ZZy;
import X.C906160ZZz;
import X.C906190Za2;
import X.C906220Za5;
import X.C906240Za7;
import X.C906320ZaF;
import X.C906540Zab;
import X.HandlerThreadC906180Za1;
import X.InterfaceC903910ZRi;
import X.InterfaceC904460ZTl;
import X.InterfaceC906200Za3;
import X.InterfaceC906250Za8;
import X.RunnableC905910ZZa;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.player.LivePlayerAdapter;
import com.bytedance.android.livesdk.player.TTLivePlayer;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.model.P2PSuggestInfo;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;
import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.liveplayer.VeLivePlayerDef$VeLivePlayerAudioBufferType;
import com.ss.videoarch.liveplayer.VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.effect.VeLivePlayerVideoEffectManager;
import com.ss.videoarch.liveplayer.effect.a;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.log.VeLivePlayerLogConfig;
import com.ss.videoarch.liveplayer.v;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class TTLivePlayer implements ITTLivePlayer, Handler.Callback {
    public static WeakReference<TTLivePlayer> E;
    public boolean A;
    public final RunnableC905910ZZa B;
    public int C;
    public final C905970ZZg D;
    public final InterfaceC904460ZTl a;
    public final C905480ZXj b;
    public TransmitHandler c;
    public VideoLiveManager d;
    public TransmitHandler e;
    public final PthreadHandlerThreadV2 f;
    public final boolean g;
    public final boolean h;
    public final Lazy i;
    public final Lazy j;
    public final AtomicBoolean k;
    public final Map<String, Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final int f6894m;
    public boolean n;
    public final int o;
    public DataSource<CloseableReference<CloseableImage>> p;
    public JSONObject q;
    public ISetSurfaceInterceptor r;
    public C906080ZZr s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6895t;
    public final Lazy u;
    public final Lazy v;
    public final Map<Integer, Surface> w;
    public final Map<Integer, Surface> x;
    public final Map<Integer, Bundle> y;
    public C0ZZZ z;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LJJLJ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final ISetSurfaceInterceptor W() {
        return this.r;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final VideoLiveManager k0() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:456:0x0a9f, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L457;
     */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0ab9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLJ(android.os.Message r20) throws org.json.JSONException, java.lang.NumberFormatException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 2974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.TTLivePlayer.LJJLJ(android.os.Message):boolean");
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void D() {
        LJLI(LJJLL(38, null));
    }

    public final void LJ() {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 12, 1);
    }

    public final void LJIIL() {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.prePlaySwitchRes();
        }
    }

    public final void LJJLIIIJILLIZJL() {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.stopMuteIssueMonitoring();
        }
    }

    public final void LJJLIL() {
        ((LinkedHashMap) this.w).clear();
        ((LinkedHashMap) this.x).clear();
    }

    public final PlayerOptimizeConfig LJJZ() {
        return (PlayerOptimizeConfig) this.j.getValue();
    }

    public final boolean LJJZZI() {
        return ((Boolean) this.f6895t.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void N() {
        LJLI(LJJLL(49, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void T() {
        LJLI(LJJLL(48, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void U() {
        LJLI(LJJLL(309, Boolean.TRUE));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final int X() {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        return LivePlayerAdapter.LIZIZ(this.d, 1);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void c0() {
        LJLI(LJJLL(320, Boolean.TRUE));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final int d0() {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        return LivePlayerAdapter.LIZIZ(this.d, 137);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void f0() {
        LJLI(LJJLL(44, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Surface getActualPlayerSurface() throws JSONException {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        Object objectOption = null;
        if (videoLiveManager != null) {
            objectOption = videoLiveManager.getObjectOption(144, null);
        }
        return (Surface) objectOption;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Bitmap getBitmap() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.saveFrame();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final String getCurrentResolution() {
        String stringOption;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || (stringOption = videoLiveManager.getStringOption(58, "")) == null) {
            return "";
        }
        return stringOption;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Surface getCurrentSurface() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getCurrentSurface();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final JSONObject getFirstFrameBlockInfo() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getFirstFrameBlockInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Map<String, String> getLiveStreamBaseInfo() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getLiveStreamBaseInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final JSONObject getLiveStreamInfoForSlardarReport() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getLiveStreamInfoForSlardarReport();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final float getPlayerVolume() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getPlayerVolume();
        }
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final JSONObject getStaticLog() {
        JSONObject staticLog;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || (staticLog = videoLiveManager.getStaticLog()) == null) {
            return new JSONObject();
        }
        return staticLog;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final String getStreamFormat() {
        String stringOption;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || (stringOption = videoLiveManager.getStringOption(60, "")) == null) {
            return "";
        }
        return stringOption;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final SurfaceControl getSurfaceControl() {
        C906080ZZr c906080ZZr = this.s;
        if (c906080ZZr != null) {
            return c906080ZZr.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final int getVoiceDB() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getVoiceDB();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isOSPlayer() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.isOsPlayer();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isPlaying() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.isPlaying();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isSharpenUsed() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.isUsedSharpen();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isSrUsed() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return videoLiveManager.getSRUsed();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isTextureRender() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || videoLiveManager.getEnableTexturerender() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void prePlaySwitchRes() {
        LJLI(LJJLL(36, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void releaseEffect() {
        LJLI(LJJLL(302, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void resetLastSwitchResolutionOperation() throws JSONException {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(153, 1);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void stopMuteIssueMonitoring() {
        LJLI(LJJLL(324, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void unbindAudioProcessor() {
        LJLI(LJJLL(40, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean C() {
        VeLivePlayerVideoEffectManager effectManager;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            return effectManager.LIZIZ;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void E() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dynamicSwitchTextureRender: ");
        sb.append(true);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(37, Boolean.TRUE));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean L() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || videoLiveManager.getIntOption(78, 0L) != 1) {
            return false;
        }
        return true;
    }

    public final void LJJLIIIJLLLLLLLZ() {
        if (LJJZZI()) {
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                videoLiveManager.enableAudioFrameObserver(false, false, VeLivePlayerDef$VeLivePlayerAudioBufferType.VeLivePlayerAudioBufferTypeByteBuffer);
                return;
            }
            return;
        }
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 == null) {
            return;
        }
        videoLiveManager2.unbindAudioProcessor();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final String getLivePlayerState() {
        VideoLiveManager.LivePlayerState livePlayerState;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (livePlayerState = videoLiveManager.getLivePlayerState()) != null) {
            return livePlayerState.name();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final String getPlayerState() {
        VideoLiveManager.PlayerState playerState;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (playerState = videoLiveManager.getPlayerState()) != null) {
            return playerState.name();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Point getVideoSize() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            return new Point(videoLiveManager.getVideoWidth(), videoLiveManager.getVideoHeight());
        }
        return new Point(0, 0);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isEffectInited() {
        VeLivePlayerVideoEffectManager effectManager;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            return effectManager.LJFF;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isPrePrepare() {
        VideoLiveManager.PrepareFlvStatus prepareFlvStatus;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (prepareFlvStatus = videoLiveManager.getPrepareFlvStatus()) != null) {
            if (prepareFlvStatus == VideoLiveManager.PrepareFlvStatus.PREPARING || prepareFlvStatus == VideoLiveManager.PrepareFlvStatus.PREPARED) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Boolean isPreloading() {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            return Boolean.valueOf(videoLiveManager.isPreloading());
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void pause() {
        C0ZZ2.LIZ(hashCode(), "ttplayer-pause");
        LJLI(LJJLL(11, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void prepareAsync() {
        C0ZZ2.LIZ(hashCode(), "ttplayer-prepareAsync");
        LJLI(LJJLL(4, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void release() {
        C0ZZ2.LIZ(hashCode(), "ttplayer-release");
        LJLI(LJJLL(13, null));
        LJJLIL();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void releaseAsync() {
        C0ZZ2.LIZ(hashCode(), "ttplayer-releaseAsync");
        LJLI(LJJLL(14, null));
        LJJLIL();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void start() {
        C0ZZ2.LIZ(hashCode(), "ttplayer-start");
        LJLI(LJJLL(3, null));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void stop() {
        C0ZZ2.LIZ(hashCode(), "ttplayer-stop");
        LJLI(LJJLL(12, null));
        LJJLIL();
    }

    public final void LJIJI() throws JSONException {
        if (LJJZZI()) {
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                videoLiveManager.enableAudioFrameObserver(true, true, VeLivePlayerDef$VeLivePlayerAudioBufferType.VeLivePlayerAudioBufferTypeByteBuffer);
                return;
            }
            return;
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setIntOption(96, -1);
        }
        VideoLiveManager videoLiveManager3 = this.d;
        if (videoLiveManager3 == null) {
            return;
        }
        videoLiveManager3.setIntOption(97, 1);
    }

    public final void LJJLIIIJLJLI() throws JSONException {
        if (LJJZZI()) {
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                videoLiveManager.enableAudioFrameObserver(true, false, VeLivePlayerDef$VeLivePlayerAudioBufferType.VeLivePlayerAudioBufferTypeByteBuffer);
                return;
            }
            return;
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setIntOption(96, 2);
        }
        VideoLiveManager videoLiveManager3 = this.d;
        if (videoLiveManager3 == null) {
            return;
        }
        videoLiveManager3.setIntOption(97, 0);
    }

    public final void LJLIIL() throws JSONException {
        String str;
        LiveRequest liveRequest = this.b.i;
        if (liveRequest != null && (str = liveRequest.LIZJ) != null) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            VideoLiveManager videoLiveManager = this.d;
            Integer num = this.l.get(str);
            if (num == null) {
                num = 0;
            }
            LivePlayerAdapter.LJ(videoLiveManager, CameraPositionSearchWaitTime.DEFAULT, num.intValue());
            LJLJJLL();
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Boolean getMute() {
        Long lValueOf;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || (lValueOf = Long.valueOf(videoLiveManager.getIntOption(108, -1L))) == null) {
            return null;
        }
        if (lValueOf.longValue() == 1) {
            return Boolean.TRUE;
        }
        if (lValueOf.longValue() != 0) {
            return null;
        }
        return Boolean.FALSE;
    }

    public final void LJLIL() throws JSONException {
        boolean zBooleanValue;
        LiveStreamType liveStreamType;
        Boolean bool;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (bool = (Boolean) iLivePlayerHostServiceHostService.getSettingsValueForKey("live_player_pts_callback_enable", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C905480ZXj c905480ZXj = this.b;
        LiveRequest liveRequest = c905480ZXj.i;
        if (liveRequest != null) {
            liveStreamType = liveRequest.LIZLLL;
        } else {
            liveStreamType = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRenderMetaInfoCallbackEnable: enablePtsCallback = ");
        sb.append(zBooleanValue);
        sb.append(", streamType = ");
        sb.append(liveStreamType);
        c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
        if (!zBooleanValue) {
            return;
        }
        if (liveStreamType == LiveStreamType.VIDEO) {
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                videoLiveManager.setIntOption(219, 1);
                return;
            }
            return;
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 == null) {
            return;
        }
        videoLiveManager2.setIntOption(218, 1);
    }

    public final void LJLILLLLZI() {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        if (Build.VERSION.SDK_INT >= 24 && LJJZ().getEnableWifiCellularSwitch()) {
            this.b.B = C905780ZYn.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setUsingCellularNetworkParams ");
            sb.append(this.b.B);
            LJJZZIII(StringBuilderCache.release(sb));
            C905480ZXj c905480ZXj = this.b;
            if (c905480ZXj.B == 1) {
                LivePlayerClient livePlayerClient = c905480ZXj.g;
                if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
                    c905790ZYo.LIZJ = true;
                }
                LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
                VideoLiveManager videoLiveManager = this.d;
                int i = this.b.B;
                if (videoLiveManager != null) {
                    videoLiveManager.setUsingCellularNetwork(i);
                }
            }
        }
    }

    public final void LJLJJLL() throws JSONException {
        LiveRequest liveRequest;
        P2PSuggestInfo p2PSuggestInfo;
        C903530ZPw outerPlayerContext;
        String str;
        C905480ZXj c905480ZXj = this.b;
        if (c905480ZXj != null && (liveRequest = c905480ZXj.i) != null && (p2PSuggestInfo = liveRequest.LJJIZ) != null) {
            int i = 1;
            LivePlayerClient livePlayerClient = c905480ZXj.g;
            if (livePlayerClient == null || (outerPlayerContext = livePlayerClient.getOuterPlayerContext()) == null || (str = outerPlayerContext.LJIIJJI) == null || !str.equals("wormhole")) {
                i = -1;
            }
            p2PSuggestInfo.LIZ = i;
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trigger_type", p2PSuggestInfo.LIZ);
                jSONObject.put("suggest_p2p_status", p2PSuggestInfo.LIZIZ);
                videoLiveManager.setObjectOption(BalanceExecutionNormalLow.ID, jSONObject);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final String[] getComposerNodePaths() {
        VeLivePlayerVideoEffectManager effectManager;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null && effectManager.LJ && effectManager.LIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 21);
            bundle.putInt("action", 3);
            Object option = effectManager.LIZ.getOption(bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getComposerNodePaths, nodepaths: ");
            sb.append(option);
            MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
            if (option instanceof String) {
                return ((String) option).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            return null;
        }
        return null;
    }

    public final void LJIILL() {
        if (this.g) {
            if (this.h && (this.f instanceof HandlerThreadC906180Za1)) {
                InterfaceC906200Za3.LIZ.getClass();
                C905960ZZf c905960ZZf = C905960ZZf.LIZIZ;
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.f;
                Intrinsics.checkNotNull(pthreadHandlerThreadV2, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.performance.PlayerHandlerThread");
                HandlerThreadC906180Za1 handlerThread = (HandlerThreadC906180Za1) pthreadHandlerThreadV2;
                Intrinsics.checkNotNullParameter(handlerThread, "handlerThread");
                if (handlerThread.b) {
                    if (handlerThread.c != 0) {
                        handlerThread.c = 0;
                    }
                } else {
                    int i = handlerThread.c;
                    int i2 = i - 1;
                    if (i2 != i) {
                        handlerThread.c = i2;
                    }
                }
                ConcurrentLinkedQueue<HandlerThreadC906180Za1> concurrentLinkedQueue = C905960ZZf.LIZLLL;
                if (concurrentLinkedQueue.size() > C905960ZZf.LIZJ) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<HandlerThreadC906180Za1> it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        HandlerThreadC906180Za1 next = it.next();
                        if (next.c == 0) {
                            arrayList.add(next);
                        }
                    }
                    C905960ZZf.LIZLLL.removeAll(arrayList);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((HandlerThreadC906180Za1) it2.next()).exit();
                    }
                    InterfaceC906200Za3.LIZ.getClass();
                    List<HandlerThreadC906180Za1> list = CollectionsKt___CollectionsKt.toList(C905960ZZf.LIZLLL);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (HandlerThreadC906180Za1 handlerThreadC906180Za1 : list) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(handlerThreadC906180Za1.getName());
                        sb.append('#');
                        sb.append(handlerThreadC906180Za1.c);
                        arrayList2.add(StringBuilderCache.release(sb));
                    }
                    arrayList2.toString();
                    return;
                }
                return;
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.f;
            if (pthreadHandlerThreadV22 != null) {
                pthreadHandlerThreadV22.quit();
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV23 = this.f;
            if (pthreadHandlerThreadV23 != null) {
                pthreadHandlerThreadV23.interrupt();
            }
        }
    }

    public final void LJIIJ() throws JSONException {
        boolean z;
        Float fValueOf = Float.valueOf(this.b.F.LIZ.LIZIZ);
        float fFloatValue = fValueOf.floatValue();
        if (fFloatValue <= 0.0f && fFloatValue >= -96.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float fFloatValue2 = fValueOf.floatValue();
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                videoLiveManager.setFloatOption(143, fFloatValue2);
            }
        }
        C906000ZZj c906000ZZj = this.b.F.LIZJ;
        if (c906000ZZj != null && c906000ZZj.LIZ && c906000ZZj.LIZIZ >= 0) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LIZ(this.d, true, c906000ZZj.LIZIZ, c906000ZZj.LIZJ);
        }
        LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager2 = this.d;
        C0ZYK featureSwitch = this.b.F;
        Intrinsics.checkNotNullParameter(featureSwitch, "featureSwitch");
        Boolean boolValueOf = Boolean.valueOf(featureSwitch.LIZ.LJI);
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            if (videoLiveManager2 != null) {
                videoLiveManager2.setFloatOption(CameraPositionSearchWaitTime.DEFAULT, featureSwitch.LIZ.LIZJ);
                videoLiveManager2.setBoolOption(204, true);
            }
        }
        Boolean boolValueOf2 = Boolean.valueOf(featureSwitch.LIZ.LJIIIIZZ);
        if (boolValueOf2.booleanValue()) {
            boolValueOf2.booleanValue();
            if (videoLiveManager2 != null) {
                videoLiveManager2.setFloatOption(202, featureSwitch.LIZ.LJ);
                videoLiveManager2.setBoolOption(206, true);
            }
        }
        Boolean boolValueOf3 = Boolean.valueOf(featureSwitch.LIZ.LJII);
        if (boolValueOf3.booleanValue()) {
            boolValueOf3.booleanValue();
            if (videoLiveManager2 != null) {
                videoLiveManager2.setFloatOption(201, featureSwitch.LIZ.LIZLLL);
                videoLiveManager2.setBoolOption(205, true);
            }
        }
        Boolean boolValueOf4 = Boolean.valueOf(featureSwitch.LIZ.LJIIIZ);
        if (boolValueOf4.booleanValue()) {
            boolValueOf4.booleanValue();
            if (videoLiveManager2 != null) {
                videoLiveManager2.setFloatOption(203, featureSwitch.LIZ.LJFF);
                videoLiveManager2.setBoolOption(207, true);
                videoLiveManager2.setBoolOption(208, featureSwitch.LIZ.LIZ);
            }
        } else if (videoLiveManager2 != null) {
            videoLiveManager2.setBoolOption(208, featureSwitch.LIZ.LIZ);
        }
        C906070ZZq c906070ZZq = featureSwitch.LIZIZ;
        if (c906070ZZq != null) {
            boolean z2 = c906070ZZq.LIZ;
            int i = c906070ZZq.LIZIZ;
            if (videoLiveManager2 != null) {
                videoLiveManager2.setIntOption(223, z2 ? 1 : 0);
                videoLiveManager2.setIntOption(224, i);
            }
        }
        C905990ZZi c905990ZZi = featureSwitch.LIZLLL;
        if (c905990ZZi != null) {
            LivePlayerAdapter.LIZLLL(videoLiveManager2, c905990ZZi.LIZ, c905990ZZi.LIZIZ, c905990ZZi.LIZLLL, c905990ZZi.LIZJ);
        }
        LiveRequest liveRequest = this.b.i;
        if (liveRequest != null && liveRequest.LJJIJIL) {
            LivePlayerAdapter.LJ(this.d, 155, 1);
        }
        if (this.b.g.enableHardwareBufferOutput$live_player_impl_release()) {
            LivePlayerAdapter.LJ(this.d, 212, 1);
        }
    }

    public final void LJJLIIIIJ() throws JSONException {
        LiveRequest liveRequest;
        String str;
        Context context;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        VideoLiveManager videoLiveManager;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        C0ZZZ c0zzz = this.z;
        if (c0zzz != null && c0zzz.LIZJ) {
            return;
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        C906060ZZp c906060ZZp = (C906060ZZp) livePlayerService.getConfig(C906060ZZp.class);
        if (c906060ZZp.LIZ()) {
            VideoLiveManager videoLiveManager2 = this.d;
            if (videoLiveManager2 != null) {
                videoLiveManager2.setIntOption(18, 0);
            }
            VideoLiveManager videoLiveManager3 = this.d;
            if (videoLiveManager3 != null) {
                videoLiveManager3.setFloatOption(19, c906060ZZp.LIZIZ());
            }
            VideoLiveManager videoLiveManager4 = this.d;
            if (videoLiveManager4 != null) {
                videoLiveManager4.setIntOption(17, c906060ZZp.LIZJ());
            }
            VideoLiveManager videoLiveManager5 = this.d;
            if (videoLiveManager5 != null) {
                videoLiveManager5.setFloatOption(20, c906060ZZp.LIZLLL());
            }
            VideoLiveManager videoLiveManager6 = this.d;
            if (videoLiveManager6 != null) {
                videoLiveManager6.setIntOption(21, c906060ZZp.LJ());
            }
        }
        LJLIL();
        if (((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getJatoCpuBoost() && (iLivePlayerHostServiceHostService = livePlayerService.hostService()) != null) {
            iLivePlayerHostServiceHostService.doJatoBoostCpu(1000L);
        }
        LJLIIIL((C0ZZ9) livePlayerService.getConfig(C0ZZ9.class));
        LJLILLLLZI();
        try {
            ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
            if (iLivePlayerHostServiceHostService2 != null && (context = iLivePlayerHostServiceHostService2.context()) != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) != null && (videoLiveManager = this.d) != null) {
                videoLiveManager.setStringOption(72, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ttl", "st", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJIIJ();
        VideoLiveManager videoLiveManager7 = this.d;
        if (videoLiveManager7 != null) {
            videoLiveManager7.setIntOption(9, 2);
        }
        String str2 = this.b.E;
        if (str2.length() > 0) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            VideoLiveManager videoLiveManager8 = this.d;
            if (videoLiveManager8 != null) {
                videoLiveManager8.setBizSessionId(str2);
            }
        }
        LJLJI();
        LJLIIL();
        VideoLiveManager videoLiveManager9 = this.d;
        if (videoLiveManager9 != null) {
            videoLiveManager9.play();
        }
        C0ZZ2.LIZ(hashCode(), "ttplayer-play");
        C905480ZXj c905480ZXj = this.b;
        if (c905480ZXj != null && (liveRequest = c905480ZXj.i) != null && (str = liveRequest.LJFF) != null && str.length() == 0) {
            LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 14, 1);
        }
    }

    public final void LJLJI() {
        C0ZXU c0zxuLIZJ;
        boolean z;
        C905480ZXj c905480ZXj;
        LiveRequest liveRequest;
        LiveStreamData liveStreamData;
        C0ZXR c0zxr;
        LiveStreamData liveStreamData2 = this.b.y;
        if (liveStreamData2 != null && (c0zxr = liveStreamData2.LIZLLL) != null) {
            c0zxuLIZJ = c0zxr.LIZJ();
        } else {
            c0zxuLIZJ = null;
        }
        int i = 1;
        if (c0zxuLIZJ != null && c0zxuLIZJ.LIZIZ() == 2) {
            this.n = false;
        }
        LiveStreamData liveStreamData3 = this.b.y;
        if ((liveStreamData3 != null && !liveStreamData3.LIZJ()) || c0zxuLIZJ == null) {
            this.n = false;
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 2, 0);
            this.b.f.LJIJJLI.postValue(Boolean.FALSE);
            this.b.g.getEventHub().getVrBgLogUpdateOrSend().postValue(new C902970ZNs(false, false, true, null, 11));
            return;
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null && iLivePlayerHostServiceHostService.shouldResetVrEnable()) {
            this.b.f.LJIJJLI.postValue(Boolean.TRUE);
            this.n = true;
        }
        if (!this.n) {
            LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 2, 0);
        } else {
            LivePlayerAdapter livePlayerAdapter3 = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 2, 1);
        }
        LivePlayerAdapter livePlayerAdapter4 = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 3, 1);
        LivePlayerAdapter.LJ(this.d, 4, this.f6894m);
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setFloatOption(125, 2.0f);
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setFloatOption(126, 0.5f);
        }
        if (this.b.H == 0) {
            z = true;
        } else {
            z = false;
        }
        gyroEnable(z);
        PlayerVrConfig playerVrConfig = (PlayerVrConfig) livePlayerService.getConfig(PlayerVrConfig.class);
        if (playerVrConfig.LJ() && (liveRequest = (c905480ZXj = this.b).i) != null && liveRequest.LJJIJLIJ && (liveStreamData = c905480ZXj.y) != null && liveStreamData.LIZJ()) {
            LiveRequest liveRequest2 = this.b.i;
            if (liveRequest2 != null) {
                i = liveRequest2.LJJIFFI;
            }
            String strLIZJ = playerVrConfig.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            LJLJJI(this, i, strLIZJ, null, 4);
        } else {
            LiveRequest liveRequest3 = this.b.i;
            if (liveRequest3 != null) {
                i = liveRequest3.LJJIFFI;
            }
            LJLJJI(this, i, null, null, 6);
        }
        if (this.b.z) {
            LivePlayerAdapter.LJ(this.d, 5, c0zxuLIZJ.LIZLLL());
            LivePlayerAdapter.LJ(this.d, 6, this.o);
            LivePlayerAdapter.LJ(this.d, 7, c0zxuLIZJ.LIZJ());
            LivePlayerAdapter.LJ(this.d, 8, c0zxuLIZJ.LIZ());
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setSetSurfaceInterceptor(ISetSurfaceInterceptor iSetSurfaceInterceptor) {
        this.r = iSetSurfaceInterceptor;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void updatePicoInfo(JSONObject jSONObject) {
        this.q = jSONObject;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void F(C904920ZVf scale) {
        Intrinsics.checkNotNullParameter(scale, "scale");
        LJLI(LJJLL(54, scale));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void H(String wtnStreamID) {
        Intrinsics.checkNotNullParameter(wtnStreamID, "wtnStreamID");
        LJLI(LJJLL(319, wtnStreamID));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void J(C0ZYN params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJLI(LJJLL(45, params));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void K(float f) {
        LJLI(LJJLL(201, Float.valueOf(f)));
    }

    public final void LJFF(boolean z) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 13, z ? 1 : 0);
    }

    public final void LJII(int i) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, i);
    }

    public final void LJIJJLI(C436960Gy3 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LIZJ(this.d, request);
    }

    public final void LJJI(int i) throws JSONException {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(132, i);
        }
    }

    public final void LJJIFFI(boolean z) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(90, z ? 1 : 0);
        }
    }

    public final void LJJIIJ(boolean z) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 94, !z ? 1 : 0);
    }

    public final void LJJIJIIJIL(boolean z) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 154, z ? 1 : 0);
    }

    public final void LJJIJIL(boolean z) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(100, z ? 1 : 0);
        }
    }

    public final void LJJIJL(boolean z) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(212, z ? 1 : 0);
        }
    }

    public final void LJJIJLIJ(boolean z) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(88, z ? 1 : 0);
        }
    }

    public final void LJJIL(boolean z) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(76, z ? 1 : 0);
        }
    }

    public final void LJJJJIZL(int i) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(145, i);
        }
    }

    public final void LJJJJL(int i) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 142, i);
    }

    public final void LJJJZ(float f) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setFloatOption(146, f);
        }
    }

    public final void LJJLIIIJ(int i) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.startMuteIssueMonitoring(i);
        }
    }

    public final void LJJZZIII(String str) {
        IPlayerLogger iPlayerLoggerLogger = this.b.g.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logLivePlayer(str);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void O(boolean z) {
        LJLI(LJJLL(25, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void R(boolean z) {
        LJLI(LJJLL(27, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void S(int i) {
        LJLI(LJJLL(61, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void Y(boolean z) {
        LJLI(LJJLL(310, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void a0(int i) {
        LJLI(LJJLL(313, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void executeCommand(C906110ZZu executeCommandConfig) {
        Intrinsics.checkNotNullParameter(executeCommandConfig, "executeCommandConfig");
        LJLI(LJJLL(58, executeCommandConfig));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void forceDrawOnceWhenSwitchSurface(boolean z) {
        LJLI(LJJLL(60, Integer.valueOf(z ? 1 : 0)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void g0(C906120ZZv speedRangeParams) {
        Intrinsics.checkNotNullParameter(speedRangeParams, "speedRangeParams");
        LJLI(LJJLL(314, speedRangeParams));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final Object getObjectOption(int i) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (i != 225 || videoLiveManager == null) {
            return null;
        }
        return videoLiveManager.getObjectOption(225, null);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void h0(int i) {
        LJLI(LJJLL(316, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void j0(boolean z) {
        LJLI(LJJLL(163, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void l0(boolean z) {
        LJLI(LJJLL(162, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void n0(C905330ZWu svcParams) {
        Intrinsics.checkNotNullParameter(svcParams, "svcParams");
        LJLI(LJJLL(312, svcParams));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void r0(int i) {
        LJLI(LJJLL(311, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void resetSurface(Object surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        LJLI(LJJLL(51, surface));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void s0(boolean z) {
        LJLI(LJJLL(9, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setAudioChannelExpand(C905990ZZi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJLI(LJJLL(322, params));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setAudioStereo(C906000ZZj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJLI(LJJLL(321, params));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setEnableSr(boolean z) {
        LJLI(LJJLL(161, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setImageLayout(int i) {
        LJLI(LJJLL(17, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setPlayerVolume(float f) {
        LJLI(LJJLL(22, Float.valueOf(f)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setPreplayShow(int i) {
        LJLI(LJJLL(203, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setPreviewFlag(boolean z) {
        LJLI(LJJLL(19, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setProcessAudioAddr(long j) {
        LJLI(LJJLL(34, Long.valueOf(j)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setSurfaceControl(SurfaceControl surfaceControl) {
        LJLI(LJJLL(56, surfaceControl));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setVolumeGain(C906070ZZq params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJLI(LJJLL(317, params));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setVrDirectMode(int i) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 6, i);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setupWithConfig(VideoEffectInitConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LJLI(LJJLL(300, config));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void startMuteIssueMonitoring(int i) {
        LJLI(LJJLL(323, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void switchResolution(String resolutionKey) {
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        LJLI(LJJLL(10, resolutionKey));
    }

    public static void LJJJLL(int i) {
        try {
            Process.setThreadPriority(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.ttl", "set20", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void G(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDisableVideoRender: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(23, Boolean.valueOf(z)));
    }

    public final void LJJ(C906000ZZj c906000ZZj) {
        if (c906000ZZj.LIZ) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            VideoLiveManager videoLiveManager = this.d;
            String parameter = c906000ZZj.LIZJ;
            Intrinsics.checkNotNullParameter(parameter, "parameter");
            if (videoLiveManager != null) {
                videoLiveManager.updateAudioStereoPlaybackParameter(parameter);
                return;
            }
            return;
        }
        LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LIZ(this.d, false, 0, "");
    }

    public final void LJJII(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 19);
        bundle.putInt("effect_type", 10);
        bundle.putInt("int_value", z ? 1 : 0);
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setTextureRenderEffect(bundle);
        }
    }

    public final void LJJIII(float f) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 20);
        bundle.putInt("effect_type", 10);
        bundle.putFloat("float_value", f);
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setTextureRenderEffect(bundle);
        }
    }

    public final void LJJJI(boolean z) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIsPrePlay(z);
        }
        LivePlayerAdapter.LJ(this.d, CameraPositionSearchWaitTime.DEFAULT, 2);
    }

    public final void LJJJJ(P2PSuggestInfo p2PSuggestInfo) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger_type", p2PSuggestInfo.LIZ);
            jSONObject.put("suggest_p2p_status", p2PSuggestInfo.LIZIZ);
            videoLiveManager.setObjectOption(BalanceExecutionNormalLow.ID, jSONObject);
        }
    }

    public final void LJJJJI(C906120ZZv c906120ZZv) {
        float f = c906120ZZv.LIZ;
        int i = c906120ZZv.LIZIZ;
        float f2 = c906120ZZv.LIZJ;
        int i2 = c906120ZZv.LIZLLL;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setTTLivePlayerSpeedRange(f, i, f2, i2);
        }
    }

    public final void LJJJJJ(long j) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setLongOption(95, j);
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setIntOption(96, 2);
        }
        VideoLiveManager videoLiveManager3 = this.d;
        if (videoLiveManager3 != null) {
            videoLiveManager3.setIntOption(97, 0);
        }
    }

    public final boolean LJJJJJL(String str) throws JSONException, NumberFormatException {
        boolean pullControlMessageInfo;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            pullControlMessageInfo = videoLiveManager.setPullControlMessageInfo(str);
        } else {
            pullControlMessageInfo = false;
        }
        LivePlayerClient livePlayerClient = this.b.g;
        IPlayerFeature.LIZ.getClass();
        livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZ("cdn_disaster_tolerance"));
        return pullControlMessageInfo;
    }

    public final void LJJLIIJ(C905330ZWu svgParams) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        Intrinsics.checkNotNullParameter(svgParams, "svgParams");
        if (videoLiveManager != null) {
            videoLiveManager.updateSVCParams(svgParams.LIZ, svgParams.LIZIZ, svgParams.LIZJ);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void V(Function1<? super ITTLivePlayer, Boolean> function1) {
        C0ZZ2.LIZ(hashCode(), "ttplayer-tryStop");
        LJLI(LJJLL(315, function1));
        LJJLIL();
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void Z(JSONObject jSONObject) {
        int i;
        this.q = jSONObject;
        LiveRequest liveRequest = this.b.i;
        if (liveRequest != null) {
            i = liveRequest.LJJIFFI;
        } else {
            i = 1;
        }
        LJLJJI(this, i, null, jSONObject, 2);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void enableRTMPauseUseStop(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableRTMPauseUseStop: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(41, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void gyroEnable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gyroEnable: ");
        sb.append(z);
        LJJZZIII(StringBuilderCache.release(sb));
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 15, z ? 1 : 0);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJLI(LJJLL(33, MotionEvent.obtain(event)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void p0(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setQosConstraint ");
        sb.append(i);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(59, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void saveFrame(final Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        TransmitHandler transmitHandler = this.e;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0H0i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmapSaveFrame;
                    Function1<Bitmap, Unit> function1 = callback;
                    VideoLiveManager videoLiveManager = this.d;
                    if (videoLiveManager != null) {
                        bitmapSaveFrame = videoLiveManager.saveFrame();
                    } else {
                        bitmapSaveFrame = null;
                    }
                    function1.invoke(bitmapSaveFrame);
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void seekBy(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo: ");
        sb.append(i);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(24, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setAutoResolutionState(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAutoResolutionState=");
        sb.append(i);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(53, Integer.valueOf(i)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setIsPrePlay(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsPrePlay: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(35, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setLiveRoomState(boolean z) {
        if (z) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 122, 1);
        } else {
            LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 122, 2);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void updateVideoStreamTransmissionStateIfPossible(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVideoStreamTransmissionStateIfPossible: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(318, Boolean.valueOf(z)));
    }

    public final void LIZLLL(boolean z) throws JSONException {
        VideoLiveManager.LivePlayerState livePlayerState;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (z) {
            if (videoLiveManager != null) {
                livePlayerState = videoLiveManager.getLivePlayerState();
            } else {
                livePlayerState = null;
            }
            if (livePlayerState == VideoLiveManager.LivePlayerState.PLAYED) {
                if (videoLiveManager != null) {
                    videoLiveManager.setIntOption(109, 1);
                }
            } else {
                if (videoLiveManager == null) {
                    return;
                }
                videoLiveManager.setIntOption(69, 1);
            }
        }
    }

    public final void LJI(C906110ZZu c906110ZZu) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        int i = c906110ZZu.LIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c906110ZZu.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (videoLiveManager != null) {
            try {
                VideoLiveManager.executeCommand(i, videoLiveManager.getHashCode(), new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv232", "execom5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIJJI(MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTLivePlayer@{");
        sb.append(hashCode());
        sb.append("} , vr event:");
        sb.append(motionEvent);
        C0ZZ2.LIZJ("TTLivePlayer", StringBuilderCache.release(sb));
        LivePlayerAdapter.LIZ.onTouchEvent(this.d, motionEvent);
    }

    public final void LJIIZILJ(C905920ZZb c905920ZZb) throws JSONException {
        Surface surface;
        VideoLiveManager videoLiveManager = this.d;
        Surface surface2 = null;
        if (videoLiveManager != null) {
            if (c905920ZZb != null) {
                surface = c905920ZZb.LJ;
            } else {
                surface = null;
            }
            videoLiveManager.removeExtraSurface(surface);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_removeExtraSurface ");
        if (c905920ZZb != null) {
            surface2 = c905920ZZb.LJ;
        }
        sb.append(surface2);
        LJJZZIII(StringBuilderCache.release(sb));
    }

    public final void LJIJ(Object surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.resetSurface(surface);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTLivePlayer@{");
        sb.append(hashCode());
        sb.append("} , _resetSurface:");
        sb.append(surface);
        C0ZZ2.LIZJ("TTLivePlayer", StringBuilderCache.release(sb));
    }

    public final void LJJJ(C905920ZZb c905920ZZb) throws JSONException {
        SurfaceHolder surfaceHolder;
        VideoLiveManager videoLiveManager = this.d;
        Surface surface = null;
        if (videoLiveManager != null) {
            if (c905920ZZb != null) {
                surfaceHolder = c905920ZZb.LJFF;
            } else {
                surfaceHolder = null;
            }
            videoLiveManager.setExtraSurfaceHolder(surfaceHolder);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_setExtraSurfaceHolder ");
        if (c905920ZZb != null) {
            surface = c905920ZZb.LJ;
        }
        sb.append(surface);
        LJJZZIII(StringBuilderCache.release(sb));
    }

    public final void LJJJIL(C906190Za2 c906190Za2) {
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setStringOption(63, c906190Za2.LIZ);
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setStringOption(64, c906190Za2.LIZIZ);
        }
        VideoLiveManager videoLiveManager3 = this.d;
        if (videoLiveManager3 != null) {
            videoLiveManager3.setStringOption(141, c906190Za2.LIZJ);
        }
    }

    public final void LJJJJLL(int i) {
        VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        switch (i) {
            case -1:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelUnknown;
                break;
            case 0:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelVeryWeak;
                break;
            case 1:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelWeak;
                break;
            case 2:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelMedium;
                break;
            case 3:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelStrong;
                break;
            case 4:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelGAME1;
                break;
            case 5:
                veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel = VeLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel.VeLivePlayerSharpenLevelGAME2;
                break;
            default:
                return;
        }
        if (veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel == null || videoLiveManager == null) {
            return;
        }
        videoLiveManager.setProperty("VeLivePlayerKeySetSharpenLevel", veLivePlayerDef$VeLivePlayerVideoEffectSharpenLevel);
    }

    public final void LJJJJZ(C904920ZVf c904920ZVf) {
        int i = c904920ZVf.LIZ;
        if (i > 0) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 133, i);
        }
        int i2 = c904920ZVf.LIZIZ;
        if (i2 == 32769) {
            l0(false);
        } else {
            if (i2 <= 0) {
                return;
            }
            LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(this.d, 134, i2);
        }
    }

    public final void LJJJJZI(SurfaceControl surfaceControl) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.s == null) {
                this.s = new C906080ZZr();
            }
            C906080ZZr c906080ZZr = this.s;
            Intrinsics.checkNotNull(c906080ZZr);
            c906080ZZr.LIZ = surfaceControl;
            if (surfaceControl != null) {
                C906080ZZr c906080ZZr2 = this.s;
                Intrinsics.checkNotNull(c906080ZZr2);
                c906080ZZr2.LIZJ = new Surface(surfaceControl);
                VideoLiveManager videoLiveManager = this.d;
                if (videoLiveManager != null) {
                    C906080ZZr c906080ZZr3 = this.s;
                    Intrinsics.checkNotNull(c906080ZZr3);
                    videoLiveManager.setSurface(c906080ZZr3.LIZJ);
                }
            }
        }
    }

    public final void LJJJLIIL(Surface surface) {
        C0ZZZ c0zzz = this.z;
        if (c0zzz != null) {
            c0zzz.LJFF = surface;
            SurfaceHolder surfaceHolder = c0zzz.LJ;
            if (surfaceHolder != null) {
                surfaceHolder.removeCallback(c0zzz.LJIIIIZZ);
            }
            c0zzz.LJ = null;
            if (c0zzz.LJI) {
                c0zzz.LIZIZ();
            }
            if (c0zzz.LJI) {
                return;
            }
        }
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setSurface(surface);
        }
    }

    public final void LJJLIIIJJI(boolean z) throws JSONException {
        C0ZZZ c0zzz = this.z;
        if (c0zzz != null) {
            c0zzz.LIZLLL();
        }
        C0ZZZ c0zzz2 = this.z;
        if (c0zzz2 != null) {
            C905970ZZg callback = this.D;
            Intrinsics.checkNotNullParameter(callback, "callback");
            c0zzz2.LJII = null;
        }
        if (z) {
            LJJLIIIIJ();
            C905480ZXj c905480ZXj = this.b;
            if (c905480ZXj.x != null) {
                LJJIIJZLJL(c905480ZXj.x);
                return;
            }
            Surface surface = c905480ZXj.d;
            if (surface == null) {
                return;
            }
            LJJJLIIL(surface);
        }
    }

    public final void LJLIIIL(C0ZZ9 c0zz9) throws JSONException {
        VideoLiveManager videoLiveManager;
        if (c0zz9.LJIIIZ()) {
            VideoLiveManager videoLiveManager2 = this.d;
            if (videoLiveManager2 != null) {
                videoLiveManager2.setIntOption(35, 1);
            }
            VideoLiveManager videoLiveManager3 = this.d;
            if (videoLiveManager3 != null) {
                videoLiveManager3.setIntOption(33, 1);
            }
            VideoLiveManager videoLiveManager4 = this.d;
            if (videoLiveManager4 != null) {
                videoLiveManager4.setIntOption(34, 0);
            }
        }
        if (c0zz9.LIZ() && (videoLiveManager = this.d) != null) {
            videoLiveManager.setIntOption(36, 1);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void Q(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBlur:");
        sb.append(z);
        sb.append(' ');
        StringBuilderCache.release(sb);
        LJLI(LJJLL(28, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final C0ZPO b0(int i) {
        Bundle bundle = this.y.get(Integer.valueOf(i));
        if (bundle != null) {
            float f = bundle.getFloat("x");
            float f2 = bundle.getFloat("y");
            float f3 = bundle.getFloat("width");
            float f4 = bundle.getFloat("height");
            return new C0ZPO(f, LJJLJLI(f2, f4), f3, f4);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void e0(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blurStrength:");
        sb.append(f);
        sb.append(' ');
        StringBuilderCache.release(sb);
        LJLI(LJJLL(308, Float.valueOf(f)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean isSupportResolutionSwitch(String resolution) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (numValueOf = Integer.valueOf(videoLiveManager.isSupportResolutionSwitch(new v(resolution)))) != null && numValueOf.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void recenter(boolean z) throws JSONException {
        VideoLiveManager videoLiveManager;
        LJJZZIII("recenter vr touch director");
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 14, 1);
        if (z && (videoLiveManager = this.d) != null && videoLiveManager.isVRModeEnabled()) {
            videoLiveManager.setIntOption(124, 1);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setMute(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMute: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager == null || videoLiveManager.isMute() != z) {
            C0ZZ2.LIZ(hashCode(), "ttplayer-setMute");
        }
        LJLI(LJJLL(7, Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setSurfaceDisplay(Surface surface) {
        ISetSurfaceInterceptor.MODE modeLIZ;
        if (surface != null) {
            ISetSurfaceInterceptor iSetSurfaceInterceptor = this.r;
            if (iSetSurfaceInterceptor != null) {
                modeLIZ = iSetSurfaceInterceptor.LIZ(this.b.g);
            } else {
                modeLIZ = null;
            }
            if (modeLIZ == ISetSurfaceInterceptor.MODE.ADD) {
                LJLI(LJJLL(50, surface));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSurfaceDisplay: ");
        sb.append(surface);
        StringBuilderCache.release(sb);
        LJLI(LJJLL(5, surface));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void toggleVr(boolean z) {
        C0ZXU c0zxuLIZJ;
        C0ZXR c0zxr;
        this.n = z;
        LiveStreamData liveStreamData = this.b.y;
        if (liveStreamData != null && (c0zxr = liveStreamData.LIZLLL) != null) {
            c0zxuLIZJ = c0zxr.LIZJ();
        } else {
            c0zxuLIZJ = null;
        }
        LiveStreamData liveStreamData2 = this.b.y;
        if ((liveStreamData2 != null && !liveStreamData2.LIZJ()) || c0zxuLIZJ == null) {
            this.n = false;
        }
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        LivePlayerAdapter.LJ(this.d, 2, this.n ? 1 : 0);
    }

    public static void LJIIIZ(TTLivePlayer tTLivePlayer) {
        float fFloatValue;
        Float fValueOf;
        tTLivePlayer.getClass();
        if (!((C0ZZ9) LivePlayerService.INSTANCE.getConfig(C0ZZ9.class)).LJ()) {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 21);
            bundle.putInt("effect_type", 10);
            bundle.putInt("use_effect", tTLivePlayer.b.r ? 1 : 0);
            LiveRequest liveRequest = tTLivePlayer.b.i;
            if (liveRequest != null && (fValueOf = Float.valueOf(liveRequest.LJIIJJI)) != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 20.0f;
            }
            bundle.putFloat("strength", fFloatValue);
            VideoLiveManager videoLiveManager = tTLivePlayer.d;
            if (videoLiveManager != null) {
                videoLiveManager.setTextureRenderEffect(bundle);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x0005, B:6:0x000d, B:8:0x001a, B:17:0x002c, B:18:0x0030, B:20:0x0034, B:23:0x003a), top: B:34:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJL(org.json.JSONObject r6) {
        /*
            java.lang.String r5 = ""
            r3 = 0
            if (r6 == 0) goto L3a
            java.lang.String r0 = "image"
            java.lang.String r0 = r6.optString(r0)     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = "url_list"
            org.json.JSONArray r2 = r1.optJSONArray(r0)     // Catch: java.lang.Throwable -> L3e
            if (r2 == 0) goto L2a
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L3e
            r1 = 0
            if (r0 <= 0) goto L23
            r0 = 1
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 != 0) goto L27
            r2 = r3
        L27:
            if (r2 == 0) goto L2a
            goto L2c
        L2a:
            r1 = r3
            goto L30
        L2c:
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L3e
        L30:
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L37
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L3e
            r3 = r1
        L37:
            if (r3 != 0) goto L3a
            r3 = r5
        L3a:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L3e
            goto L51
        L3e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.pl.ttl"
            java.lang.String r2 = "optpic4bgimur"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L51:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r3)
            if (r0 == 0) goto L5d
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L5c
            return r3
        L5c:
            return r5
        L5d:
            kotlin.Result.m1869exceptionOrNullimpl(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.TTLivePlayer.LJL(org.json.JSONObject):java.lang.String");
    }

    public final void LIZ(Object surface) throws JSONException {
        Surface surface2;
        Intrinsics.checkNotNullParameter(surface, "surface");
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.addSurface(surface);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_addSurface:");
        sb.append(surface);
        LJJZZIII(StringBuilderCache.release(sb));
        Bundle bundle = this.y.get(0);
        if (bundle != null) {
            bundle.putInt("action", 35);
            if (surface instanceof SurfaceHolder) {
                surface2 = ((SurfaceHolder) surface).getSurface();
            } else {
                surface2 = (Surface) surface;
            }
            bundle.putParcelable("surface", surface2);
            VideoLiveManager videoLiveManager2 = this.d;
            if (videoLiveManager2 != null) {
                videoLiveManager2.setTextureRenderEffect(bundle);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setTextureRenderEffect: ");
            sb2.append(bundle);
            LJJZZIII(StringBuilderCache.release(sb2));
        }
    }

    public final void LJJIZ(C905920ZZb c905920ZZb) throws JSONException {
        Surface surface;
        Integer numValueOf;
        Integer numValueOf2;
        Surface surface2;
        VideoLiveManager videoLiveManager = this.d;
        Surface surface3 = null;
        if (videoLiveManager != null) {
            if (c905920ZZb != null) {
                surface2 = c905920ZZb.LJ;
            } else {
                surface2 = null;
            }
            videoLiveManager.setExtraSurface(surface2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_setExtraSurface ");
        if (c905920ZZb != null) {
            surface = c905920ZZb.LJ;
        } else {
            surface = null;
        }
        sb.append(surface);
        sb.append('_');
        if (c905920ZZb != null) {
            numValueOf = Integer.valueOf(c905920ZZb.LJI);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJZZIII(StringBuilderCache.release(sb));
        Map<Integer, Bundle> map = this.y;
        if (c905920ZZb != null) {
            numValueOf2 = Integer.valueOf(c905920ZZb.LJI);
        } else {
            numValueOf2 = null;
        }
        Bundle bundle = map.get(numValueOf2);
        if (bundle != null) {
            if (c905920ZZb != null) {
                surface3 = c905920ZZb.LJ;
            }
            bundle.putParcelable("surface", surface3);
            VideoLiveManager videoLiveManager2 = this.d;
            if (videoLiveManager2 != null) {
                videoLiveManager2.setTextureRenderEffect(bundle);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setExtraTextureRenderEffect:");
            sb2.append(bundle);
            LJJZZIII(StringBuilderCache.release(sb2));
        }
    }

    public final void LJJJLZIJ(int i) {
        VeLivePlayerVideoEffectManager effectManager;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoEffectSixDofLiteMode:");
            sb.append(i);
            sb.append(",streamLayout:");
            sb.append(1);
            MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
            if (effectManager.LJ && effectManager.LIZ != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("action", 13);
                bundle.putInt("effect_type", 21);
                bundle.putInt("int_value", i);
                bundle.putInt("six_dof_lite_stream_layout", 1);
                effectManager.LIZ.setEffect(bundle);
            }
        }
    }

    public final void LJLJJL(C906150ZZy c906150ZZy) {
        LivePlayerClient livePlayerClient;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        C905480ZXj c905480ZXj = this.b;
        if (c905480ZXj != null && (livePlayerClient = c905480ZXj.g) != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            c905790ZYo.LIZJ = true;
        }
        int i = c906150ZZy.LIZ;
        if (i != 0) {
            if (i == 1) {
                int i2 = c906150ZZy.LIZIZ;
                String detail = c906150ZZy.LIZJ;
                if (Build.VERSION.SDK_INT >= 24) {
                    LJJZZIII("_switchToCellularNetwork");
                    LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
                    VideoLiveManager videoLiveManager = this.d;
                    Intrinsics.checkNotNullParameter(detail, "detail");
                    if (videoLiveManager != null) {
                        videoLiveManager.switchToCellularNetwork(i2, detail);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int i3 = c906150ZZy.LIZIZ;
        String detail2 = c906150ZZy.LIZJ;
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        LJJZZIII("_switchToDefaultNetwork");
        LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager2 = this.d;
        Intrinsics.checkNotNullParameter(detail2, "detail");
        if (videoLiveManager2 == null) {
            return;
        }
        videoLiveManager2.switchToDefaultNetwork(i3, detail2);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final String getEffectTrackData(int i) {
        VeLivePlayerVideoEffectManager effectManager;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null && effectManager.LJ && effectManager.LIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 21);
            bundle.putInt("action", 9);
            bundle.putInt("event_type", i);
            Object option = effectManager.LIZ.getOption(bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEventData, dataType: ");
            sb.append(i);
            sb.append(", data: ");
            sb.append(option);
            MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
            if (option instanceof String) {
                return (String) option;
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void q0(C436960Gy3 adaptiveGradingRequest) {
        Intrinsics.checkNotNullParameter(adaptiveGradingRequest, "adaptiveGradingRequest");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAdaptiveGradingConfig: ");
        sb.append(adaptiveGradingRequest.LIZ);
        sb.append("; ");
        sb.append(adaptiveGradingRequest.LIZIZ);
        sb.append("; ");
        sb.append(adaptiveGradingRequest.LIZJ);
        sb.append("; ");
        sb.append(adaptiveGradingRequest.LIZLLL);
        sb.append("; ");
        sb.append(Arrays.toString(adaptiveGradingRequest.LJ));
        sb.append("; ");
        sb.append(Arrays.toString(adaptiveGradingRequest.LJFF));
        sb.append("; ");
        sb.append(Arrays.toString(adaptiveGradingRequest.LJI));
        StringBuilderCache.release(sb);
        LJLI(LJJLL(47, adaptiveGradingRequest));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(C905920ZZb c905920ZZb) {
        if (c905920ZZb == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putFloat("x", c905920ZZb.LIZ);
        bundle.putFloat("y", c905920ZZb.LIZIZ);
        bundle.putFloat("width", c905920ZZb.LIZJ);
        bundle.putFloat("height", c905920ZZb.LIZLLL);
        bundle.putInt("use_effect", 1);
        bundle.putInt("effect_type", 11);
        int i = c905920ZZb.LJI;
        if (i == 0) {
            bundle.putInt("action", 21);
            Map<Integer, Bundle> map = this.y;
            Object objClone = bundle.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type android.os.Bundle");
            map.put(0, objClone);
        } else {
            bundle.putInt("action", 35);
            Map<Integer, Bundle> map2 = this.y;
            Integer numValueOf = Integer.valueOf(i);
            Object objClone2 = bundle.clone();
            Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type android.os.Bundle");
            map2.put(numValueOf, objClone2);
            if (this.x.get(Integer.valueOf(i)) != null) {
                bundle.putParcelable("surface", this.x.get(Integer.valueOf(i)));
            }
            LJJZZIII("_cropSurfaceOrSurfaceHolder:" + bundle);
        }
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setTextureRenderEffect(bundle);
        }
        LJJZZIII("_cropSurfaceOrSurfaceHolder:" + bundle);
    }

    public final void LJIIIIZZ(LivePlayerBuilder livePlayerBuilder) throws JSONException {
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog2;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        String strCurrentUserId;
        try {
            this.d = livePlayerBuilder.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ttl", "in", "java/lang/Exception", ProfileManager.VERSION);
            IPlayerLogger iPlayerLoggerLogger = this.b.g.logger();
            if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
                HashMap map = new HashMap();
                map.put("create_live_player_failed", "true");
                interfaceC903910ZRiAppLog.LJI(map);
            }
            C0ZZ2.LIZLLL(e.toString());
        }
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.setIntOption(44, 0);
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setIntOption(222, ((PlayerFeatureConfig) LivePlayerService.INSTANCE.getConfig(PlayerFeatureConfig.class)).getEnableAudioWatermark());
        }
        VideoLiveManager videoLiveManager3 = this.d;
        if (videoLiveManager3 != null) {
            videoLiveManager3.setIntOption(221, 333);
        }
        VideoLiveManager videoLiveManager4 = this.d;
        if (videoLiveManager4 != null) {
            ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService2 == null || (strCurrentUserId = iLivePlayerHostServiceHostService2.currentUserId()) == null) {
                strCurrentUserId = "";
            }
            videoLiveManager4.setStringOption(220, strCurrentUserId);
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class)).getEnableWtnRtcPlayer()) {
            this.z = new C0ZZZ(this.b);
        }
        try {
            if (((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getJatoCpuBigCore() && (iLivePlayerHostServiceHostService = livePlayerService.hostService()) != null) {
                iLivePlayerHostServiceHostService.doJatoBigCore();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.ttl", "in", "java/lang/Exception", ProfileManager.VERSION);
            IPlayerLogger iPlayerLoggerLogger2 = this.b.g.logger();
            if (iPlayerLoggerLogger2 != null && (interfaceC903910ZRiAppLog2 = iPlayerLoggerLogger2.appLog()) != null) {
                HashMap map2 = new HashMap();
                map2.put("invoke_jato_action_failed", "true");
                interfaceC903910ZRiAppLog2.LJI(map2);
            }
            C0ZZ2.LIZLLL(e2.toString());
        }
    }

    public final void LJJIIJZLJL(SurfaceHolder surfaceHolder) {
        C906080ZZr c906080ZZr;
        Surface surface;
        C0ZZZ c0zzz = this.z;
        if (c0zzz != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveRTCPlayer:setDisplay:");
            if (surfaceHolder != null) {
                surface = surfaceHolder.getSurface();
            } else {
                surface = null;
            }
            sb.append(surface);
            StringBuilderCache.release(sb);
            c0zzz.LJFF = null;
            SurfaceHolder surfaceHolder2 = c0zzz.LJ;
            if (surfaceHolder2 != null) {
                surfaceHolder2.removeCallback(c0zzz.LJIIIIZZ);
            }
            c0zzz.LJ = surfaceHolder;
            if (c0zzz.LJI) {
                c0zzz.LIZIZ();
            }
            if (c0zzz.LJI) {
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && surfaceHolder != null && (c906080ZZr = this.s) != null && c906080ZZr.LIZ != null) {
            LJJLIIIJJIZ(null, null);
            return;
        }
        if (!LJJZ().getCloseAsyncSetSurface() && !this.A) {
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager == null) {
                return;
            }
            videoLiveManager.setSurfaceHolder(surfaceHolder);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        int iLIZIZ = LivePlayerAdapter.LIZIZ(this.d, 226);
        LivePlayerAdapter.LJ(this.d, 226, 0);
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setSurfaceHolder(surfaceHolder);
        }
        LivePlayerAdapter.LJ(this.d, 226, iLIZIZ);
        int iMax = Math.max((int) (SystemClock.uptimeMillis() - jUptimeMillis), this.C);
        this.C = iMax;
        this.b.g.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("set_surface_cost_max", 0, iMax));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_setDisplay: cost");
        sb2.append(SystemClock.uptimeMillis() - jUptimeMillis);
        LJJZZIII(StringBuilderCache.release(sb2));
    }

    public final void LJJL(VideoEffectInitConfig config) {
        VeLivePlayerLogConfig.VeLivePlayerLogLevel veLivePlayerLogLevel;
        VeLivePlayerVideoEffectManager effectManager;
        E = new WeakReference<>(this);
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(this, 250);
        Intrinsics.checkNotNullParameter(config, "config");
        a aVar = new a();
        aVar.LIZ = config.LIZ;
        aVar.LIZIZ = config.LIZIZ;
        aVar.LIZLLL = config.LIZJ;
        aVar.LIZJ = config.LIZLLL;
        aVar.LJ = config.LJ;
        aVar.LJFF = config.LJFF;
        aVar.LJI = config.LJI;
        switch (C906320ZaF.LIZ[config.LJII.ordinal()]) {
            case 1:
                veLivePlayerLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelVerbose;
                break;
            case 2:
                veLivePlayerLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelDebug;
                break;
            case 3:
                veLivePlayerLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelInfo;
                break;
            case 4:
                veLivePlayerLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelWarn;
                break;
            case 5:
                veLivePlayerLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelError;
                break;
            case 6:
                veLivePlayerLogLevel = VeLivePlayerLogConfig.VeLivePlayerLogLevel.VeLivePlayerLogLevelNone;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        aVar.LJII = veLivePlayerLogLevel;
        aVar.LJIIIZ = new C906020ZZl(aLambdaS906S0100000_22, config);
        aVar.LJIIJ = new C905700ZYf(aLambdaS906S0100000_22, config);
        aVar.LJIIIIZZ = new C906160ZZz(config);
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            effectManager.LIZIZ(aVar);
        }
    }

    public final void LJJLIIIJL(String wtnStreamID) {
        C0ZNX colorWeakModelEffectInfo;
        List<Bitmap> list;
        float fFloatValue;
        Float f;
        C0ZZZ c0zzz = this.z;
        if (c0zzz != null) {
            C905970ZZg callback = this.D;
            Intrinsics.checkNotNullParameter(callback, "callback");
            c0zzz.LJII = callback;
        }
        C0ZZZ c0zzz2 = this.z;
        if (c0zzz2 != null) {
            Intrinsics.checkNotNullParameter(wtnStreamID, "wtnStreamID");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveRTCPlayer:switchToWtnPlay: ");
            sb.append(wtnStreamID);
            c0zzz2.LIZ(StringBuilderCache.release(sb));
            if (!c0zzz2.LIZJ) {
                c0zzz2.LIZJ = true;
                c0zzz2.LIZLLL = false;
                c0zzz2.LIZIZ = wtnStreamID;
                ILiveRTCPlayerService iLiveRTCPlayerService = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class);
                if (iLiveRTCPlayerService == null) {
                    c0zzz2.LIZ.LIZIZ("LiveRTCPlayer:switchToWtnPlay plugin call error", true);
                } else {
                    iLiveRTCPlayerService.initRtcEngine(c0zzz2.LIZ.a);
                    iLiveRTCPlayerService.setRtcCallback(wtnStreamID, c0zzz2.LJIIIZ);
                    iLiveRTCPlayerService.playWtnStream(wtnStreamID, true, true);
                    ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                    if (iLivePlayerHostServiceHostService != null && (colorWeakModelEffectInfo = iLivePlayerHostServiceHostService.getColorWeakModelEffectInfo()) != null && colorWeakModelEffectInfo.LIZJ && (list = colorWeakModelEffectInfo.LIZIZ) != null && !list.isEmpty()) {
                        ILiveRTCPlayerService iLiveRTCPlayerService2 = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class);
                        if (iLiveRTCPlayerService2 != null) {
                            iLiveRTCPlayerService2.setWTNRemoteVideoRenderColorFilter(c0zzz2.LIZIZ, colorWeakModelEffectInfo.LIZIZ, colorWeakModelEffectInfo.LIZ);
                        } else {
                            c0zzz2.LIZ.LIZIZ("LiveRTCPlayer:initOption: call error", true);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LiveRTCPlayer:setWTNRemoteVideoRenderColorFilter ");
                        List<Float> list2 = colorWeakModelEffectInfo.LIZ;
                        if (list2 != null && (f = (Float) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        sb2.append(fFloatValue);
                        c0zzz2.LIZ(StringBuilderCache.release(sb2));
                    }
                    c0zzz2.LIZ.LIZIZ("LiveRTCPlayer:switchToWtnPlay plugin call OK", true);
                }
                C0ZZZ.LIZJ(c0zzz2, 1);
            }
        }
    }

    public final void LJIILJJIL(C0ZVP param) throws JSONException, NumberFormatException, SecurityException {
        Long l;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            Intrinsics.checkNotNullParameter(param, "param");
            LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
            C0ZZ9 c0zz9 = (C0ZZ9) livePlayerService.getConfig(C0ZZ9.class);
            if (c0zz9.LJIIIZ()) {
                videoLiveManager.setIntOption(35, 1);
            }
            if (c0zz9.LIZ()) {
                videoLiveManager.setIntOption(36, 1);
            }
            if (!c0zz9.LJIIIIZZ()) {
                videoLiveManager.setIntOption(40, 0);
            }
            if (c0zz9.LJIIJJI()) {
                videoLiveManager.setIntOption(42, 1);
            }
            videoLiveManager.setIntOption(44, 0);
            String str = param.LIZIZ;
            if (str != null) {
                videoLiveManager.setStringOption(43, str);
            }
            if (Intrinsics.areEqual(param.LIZJ, Boolean.FALSE)) {
                videoLiveManager.setIntOption(41, 0);
            }
            String str2 = param.LIZLLL;
            if (str2 != null) {
                videoLiveManager.setStringOption(63, str2);
            }
            String str3 = param.LJ;
            if (str3 != null) {
                videoLiveManager.setStringOption(64, str3);
            }
            if (Intrinsics.areEqual(param.LJFF, Boolean.TRUE)) {
                LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
                LivePlayerAdapter.LJ(videoLiveManager, 12, 1);
            }
            C436960Gy3 c436960Gy3 = param.LJI;
            if (c436960Gy3 != null) {
                LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
                LivePlayerAdapter.LIZJ(videoLiveManager, c436960Gy3);
            }
            Long l2 = param.LJII;
            if (l2 != null) {
                Intrinsics.checkNotNull(l2);
                if (l2.longValue() > 0 && (l = param.LJII) != null) {
                    videoLiveManager.setLongOption(95, l.longValue());
                    videoLiveManager.setIntOption(96, 2);
                    videoLiveManager.setIntOption(97, 0);
                }
            }
            String str4 = param.LJIIIIZZ;
            if (str4 != null && Intrinsics.areEqual(str4, "liveai_pre_pull_stream")) {
                LivePlayerAdapter livePlayerAdapter3 = LivePlayerAdapter.LIZ;
                LivePlayerAdapter.LJ(videoLiveManager, CameraPositionSearchWaitTime.DEFAULT, 3);
            }
            Integer num = param.LJIIJ;
            if (num != null) {
                videoLiveManager.setIntOption(69, num.intValue());
            }
            Boolean bool = param.LJIIIZ;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                videoLiveManager.setIntOption(90, zBooleanValue ? 1 : 0);
                if ((!zBooleanValue ? 1 : 0) != 0) {
                    LivePlayerAdapter livePlayerAdapter4 = LivePlayerAdapter.LIZ;
                    LivePlayerAdapter.LJ(videoLiveManager, 122, 1);
                } else {
                    LivePlayerAdapter livePlayerAdapter5 = LivePlayerAdapter.LIZ;
                    LivePlayerAdapter.LJ(videoLiveManager, 122, 2);
                }
            }
            C906540Zab c906540Zab = (C906540Zab) livePlayerService.getConfig(C906540Zab.class);
            if (c906540Zab.LJFF()) {
                videoLiveManager.setIntOption(100, 0);
            } else if (c906540Zab.LJ()) {
                videoLiveManager.setIntOption(100, c906540Zab.LIZIZ ? 1 : 0);
            }
            LivePlayerAdapter livePlayerAdapter6 = LivePlayerAdapter.LIZ;
            LivePlayerAdapter.LJ(videoLiveManager, 13, 0);
            VideoLiveManager videoLiveManager2 = this.d;
            String str5 = param.LIZ;
            if (videoLiveManager2 != null) {
                videoLiveManager2.preload(str5);
            }
        }
    }

    public final void LJLI(final Message message) {
        Integer numValueOf;
        boolean zIsAlive;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        boolean z;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog2;
        Integer numValueOf2;
        boolean zIsAlive2;
        boolean zIsInterrupted;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog3;
        boolean zIsAlive3;
        boolean zIsInterrupted2;
        VideoLiveManager videoLiveManager;
        message.arg1 = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send msg ");
        sb.append(message.what);
        LJJZZIII(StringBuilderCache.release(sb));
        if (this.A) {
            handleMessage(message);
            return;
        }
        boolean zIsInterrupted3 = false;
        if (LJJZ().getPlayerSendMsgSafely()) {
            if (LJJZ().getPlayerSendMsgDirectInMainThread()) {
                if (this.c == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "TTLivePlayer_checkUiHandler_uiHandler");
                    this.c = transmitHandler;
                }
                TransmitHandler transmitHandler2 = this.c;
                if (transmitHandler2 == null) {
                    return;
                }
                transmitHandler2.post(new Runnable() { // from class: X.0ZRE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC903910ZRi interfaceC903910ZRiAppLog4;
                        TTLivePlayer tTLivePlayer = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleMsgInMainThread ");
                        sb2.append(message.what);
                        tTLivePlayer.LJJZZIII(StringBuilderCache.release(sb2));
                        IPlayerLogger iPlayerLoggerLogger = this.a.b.g.logger();
                        if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog4 = iPlayerLoggerLogger.appLog()) != null) {
                            HashMap map = new HashMap();
                            map.put("player_send_msg_direct_run_in_main_thread", "true");
                            interfaceC903910ZRiAppLog4.LJI(map);
                        }
                        this.a.handleMessage(message);
                    }
                });
                return;
            }
            if (message.what == 13) {
                z = true;
            } else {
                z = false;
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.f;
            if (pthreadHandlerThreadV2 != null && ThreadMethodProxy.isAlive(pthreadHandlerThreadV2) && !pthreadHandlerThreadV2.isInterrupted()) {
                if (z && LJJZ().getPlayerMsgExecuteCheck() && (videoLiveManager = this.d) != null && videoLiveManager.isPlaying()) {
                    if (this.c == null) {
                        TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler3, "TTLivePlayer_checkUiHandler_uiHandler");
                        this.c = transmitHandler3;
                    }
                    this.k.set(false);
                    TransmitHandler transmitHandler4 = this.c;
                    if (transmitHandler4 != null) {
                        transmitHandler4.postDelayed(this.B, LJJZ().getPlayerMsgExecuteMaxInterval());
                    }
                }
                if (this.e == null) {
                    TransmitHandler transmitHandler5 = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
                    QmiHandler.setName2(transmitHandler5, "TTLivePlayer_sendMessageSafely_workHandler");
                    this.e = transmitHandler5;
                }
                TransmitHandler transmitHandler6 = this.e;
                if (transmitHandler6 != null && Boolean.valueOf(transmitHandler6.sendMessageDelayed(message, 0L)) != null) {
                    return;
                }
            }
            if (LJJZ().getPlayerSendMsgRunProtected()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("directRunInUiThread , playThread@");
                PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.f;
                if (pthreadHandlerThreadV22 != null) {
                    numValueOf2 = Integer.valueOf(pthreadHandlerThreadV22.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                sb2.append(" status -> isAlive : ");
                PthreadHandlerThreadV2 pthreadHandlerThreadV23 = this.f;
                if (pthreadHandlerThreadV23 != null) {
                    zIsAlive2 = ThreadMethodProxy.isAlive(pthreadHandlerThreadV23);
                } else {
                    zIsAlive2 = false;
                }
                sb2.append(zIsAlive2);
                sb2.append(", isInterrupted : ");
                PthreadHandlerThreadV2 pthreadHandlerThreadV24 = this.f;
                if (pthreadHandlerThreadV24 != null) {
                    zIsInterrupted = pthreadHandlerThreadV24.isInterrupted();
                } else {
                    zIsInterrupted = false;
                }
                sb2.append(zIsInterrupted);
                LJJZZIII(StringBuilderCache.release(sb2));
                IPlayerLogger iPlayerLoggerLogger = this.b.g.logger();
                if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog3 = iPlayerLoggerLogger.appLog()) != null) {
                    HashMap map = new HashMap();
                    map.put("player_send_msg_run_protected", "true");
                    PthreadHandlerThreadV2 pthreadHandlerThreadV25 = this.f;
                    if (pthreadHandlerThreadV25 != null) {
                        zIsAlive3 = ThreadMethodProxy.isAlive(pthreadHandlerThreadV25);
                    } else {
                        zIsAlive3 = false;
                    }
                    map.put("player_thread_is_alive", String.valueOf(zIsAlive3));
                    PthreadHandlerThreadV2 pthreadHandlerThreadV26 = this.f;
                    if (pthreadHandlerThreadV26 != null) {
                        zIsInterrupted2 = pthreadHandlerThreadV26.isInterrupted();
                    } else {
                        zIsInterrupted2 = false;
                    }
                    map.put("player_thread_is_interrupted", String.valueOf(zIsInterrupted2));
                    if (message.what == 13) {
                        map.put("player_send_msg_release_msg", "true");
                    }
                    interfaceC903910ZRiAppLog3.LJI(map);
                }
                if (this.c == null) {
                    TransmitHandler transmitHandler7 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler7, "TTLivePlayer_checkUiHandler_uiHandler");
                    this.c = transmitHandler7;
                }
                TransmitHandler transmitHandler8 = this.c;
                if (transmitHandler8 == null) {
                    return;
                }
                transmitHandler8.post(new Runnable() { // from class: X.0ZRE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC903910ZRi interfaceC903910ZRiAppLog4;
                        TTLivePlayer tTLivePlayer = this.a;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("handleMsgInMainThread ");
                        sb22.append(message.what);
                        tTLivePlayer.LJJZZIII(StringBuilderCache.release(sb22));
                        IPlayerLogger iPlayerLoggerLogger2 = this.a.b.g.logger();
                        if (iPlayerLoggerLogger2 != null && (interfaceC903910ZRiAppLog4 = iPlayerLoggerLogger2.appLog()) != null) {
                            HashMap map2 = new HashMap();
                            map2.put("player_send_msg_direct_run_in_main_thread", "true");
                            interfaceC903910ZRiAppLog4.LJI(map2);
                        }
                        this.a.handleMessage(message);
                    }
                });
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("msg");
            sb3.append(message.what);
            sb3.append(" run in player thread failed");
            LJJZZIII(StringBuilderCache.release(sb3));
            IPlayerLogger iPlayerLoggerLogger2 = this.b.g.logger();
            if (iPlayerLoggerLogger2 == null || (interfaceC903910ZRiAppLog2 = iPlayerLoggerLogger2.appLog()) == null) {
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("player_send_msg_run_protected", "false");
            if (z) {
                map2.put("player_send_msg_release_msg", "true");
            }
            interfaceC903910ZRiAppLog2.LJI(map2);
            return;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV27 = this.f;
        if (pthreadHandlerThreadV27 != null && ThreadMethodProxy.isAlive(pthreadHandlerThreadV27) && !pthreadHandlerThreadV27.isInterrupted()) {
            if (this.e == null) {
                TransmitHandler transmitHandler9 = new TransmitHandler(pthreadHandlerThreadV27.getLooper(), this);
                QmiHandler.setName2(transmitHandler9, "TTLivePlayer_sendMessage_workHandler");
                this.e = transmitHandler9;
            }
            TransmitHandler transmitHandler10 = this.e;
            if (transmitHandler10 != null && Boolean.valueOf(transmitHandler10.sendMessageDelayed(message, 0L)) != null) {
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("sendMessage failed! playThread@");
        PthreadHandlerThreadV2 pthreadHandlerThreadV28 = this.f;
        if (pthreadHandlerThreadV28 != null) {
            numValueOf = Integer.valueOf(pthreadHandlerThreadV28.hashCode());
        } else {
            numValueOf = null;
        }
        sb4.append(numValueOf);
        sb4.append(" status -> isAlive : ");
        PthreadHandlerThreadV2 pthreadHandlerThreadV29 = this.f;
        if (pthreadHandlerThreadV29 != null) {
            zIsAlive = ThreadMethodProxy.isAlive(pthreadHandlerThreadV29);
        } else {
            zIsAlive = false;
        }
        sb4.append(zIsAlive);
        sb4.append(", isInterrupted : ");
        PthreadHandlerThreadV2 pthreadHandlerThreadV210 = this.f;
        if (pthreadHandlerThreadV210 != null) {
            zIsInterrupted3 = pthreadHandlerThreadV210.isInterrupted();
        }
        sb4.append(zIsInterrupted3);
        LJJZZIII(StringBuilderCache.release(sb4));
        IPlayerLogger iPlayerLoggerLogger3 = this.b.g.logger();
        if (iPlayerLoggerLogger3 == null || (interfaceC903910ZRiAppLog = iPlayerLoggerLogger3.appLog()) == null) {
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("player_send_msg_run_protected", "false");
        interfaceC903910ZRiAppLog.LJI(map3);
    }

    public static Message LJJLL(int i, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = obj;
        Intrinsics.checkNotNull(messageObtain);
        return messageObtain;
    }

    public final void LJJLI(int i, String resolution) throws JSONException {
        VideoLiveManager videoLiveManager = this.d;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (videoLiveManager != null) {
            videoLiveManager.smoothSwitchResolution(resolution, i);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setRenderCacheStringValue(String str, String str2) {
        LJLI(LJJLL(306, new C906220Za5(str, str2)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void i0(C905900ZYz audioProcessor, boolean z) {
        Intrinsics.checkNotNullParameter(audioProcessor, "audioProcessor");
        LJLI(LJJLL(39, new C906130ZZw(audioProcessor, z)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void prePrepare(String streamData, String resolution) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        LJLI(LJJLL(202, new Pair(streamData, resolution)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void removeComposerNodes(String[] strArr, ComposerResult composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        LJLI(LJJLL(305, new C906090ZZs(strArr, null, composerResult)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void saveBytebuffer(Bundle bundle, VideoSurface.SaveFrameCallback callback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null) {
            videoLiveManager.saveBytebuffer(bundle, callback);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setEnable(boolean z, int i) {
        Message messageLJJLL = LJJLL(301, Boolean.valueOf(z));
        messageLJJLL.getData().putInt("type", i);
        LJLI(messageLJJLL);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setPullControlMessageInfo(String streamControl, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(streamControl, "streamControl");
        LJLI(LJJLL(42, new C906030ZZm(streamControl, function1)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void smoothSwitchResolution(String resolution, int i) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Message messageLJJLL = LJJLL(43, resolution);
        messageLJJLL.arg1 = i;
        Bundle bundle = new Bundle();
        bundle.putInt("switchReason", i);
        messageLJJLL.setData(bundle);
        LJLI(messageLJJLL);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void surfaceControlReparent(int i, int i2) {
        C906080ZZr c906080ZZr = this.s;
        if (c906080ZZr != null && c906080ZZr.LIZ != null) {
            LJLI(LJJLL(57, new Pair(Integer.valueOf(i), Integer.valueOf(i2))));
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void switchToCellularNetwork(int i, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        LJLI(LJJLL(52, new C906150ZZy(1, i, detail)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void switchToDefaultNetwork(int i, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        LJLI(LJJLL(52, new C906150ZZy(0, i, detail)));
    }

    public final void LJIL(final C0ZYR audioProcessorWrapper, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(audioProcessorWrapper, "audioProcessorWrapper");
        if (LJJZZI()) {
            VideoLiveManager videoLiveManager = this.d;
            if (videoLiveManager != null) {
                videoLiveManager.enableAudioFrameObserver(true, !z, VeLivePlayerDef$VeLivePlayerAudioBufferType.VeLivePlayerAudioBufferTypeByteBuffer);
                return;
            }
            return;
        }
        VideoLiveManager videoLiveManager2 = this.d;
        if (videoLiveManager2 != null) {
            videoLiveManager2.setAudioProcessor(new AudioProcessor(audioProcessorWrapper) { // from class: X.0ZZ0
                public final C0ZYR LIZ;

                @Override // com.ss.ttm.player.AudioProcessor
                public final void audioClose() {
                    this.LIZ.LIZJ();
                }

                @Override // com.ss.ttm.player.AudioProcessor
                public final void audioRelease(int i) {
                    this.LIZ.LJFF(i);
                }

                {
                    Intrinsics.checkNotNullParameter(audioProcessorWrapper, "audioProcessorWrapper");
                    this.LIZ = audioProcessorWrapper;
                }

                @Override // com.ss.ttm.player.AudioProcessor
                public final void audioProcess(ByteBuffer[] byteBufferArr, int i, long j) {
                    this.LIZ.LJ(byteBufferArr, i, j);
                }

                @Override // com.ss.ttm.player.AudioProcessor
                public final void audioOpen(int i, int i2, int i3, int i4) {
                    this.LIZ.LIZLLL(i, i2, i3, i4);
                }
            });
        }
        if (!z) {
            return;
        }
        VideoLiveManager videoLiveManager3 = this.d;
        if (videoLiveManager3 != null) {
            videoLiveManager3.setIntOption(96, 2);
        }
        VideoLiveManager videoLiveManager4 = this.d;
        if (videoLiveManager4 == null) {
            return;
        }
        videoLiveManager4.setIntOption(97, 0);
    }

    public final float LJJLJLI(float f, float f2) {
        if (((Boolean) this.v.getValue()).booleanValue()) {
            return BigDecimal.ONE.subtract(new BigDecimal(String.valueOf(f))).subtract(new BigDecimal(String.valueOf(f2))).setScale(7, RoundingMode.DOWN).floatValue();
        }
        return (1 - f) - f2;
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void P(String pullStreamData, String defaultResolution) {
        Intrinsics.checkNotNullParameter(pullStreamData, "pullStreamData");
        Intrinsics.checkNotNullParameter(defaultResolution, "defaultResolution");
        C0ZZ2.LIZ(hashCode(), "ttplayer-setDataSource");
        LJLI(LJJLL(1, new C906240Za7(pullStreamData, defaultResolution)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void preload(String streamInfoJson, C0ZVP preloadParam) {
        Intrinsics.checkNotNullParameter(streamInfoJson, "streamInfoJson");
        Intrinsics.checkNotNullParameter(preloadParam, "preloadParam");
        LivePlayerClient livePlayerClient = this.b.g;
        IPlayerFeature.LIZ.getClass();
        livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("rts_preload"));
        preloadParam.getClass();
        preloadParam.LIZ = streamInfoJson;
        LJLI(LJJLL(32, preloadParam));
    }

    public final void LJIILLIIL(String[] strArr, ComposerResult composerResult) {
        VeLivePlayerVideoEffectManager effectManager;
        int i;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            if (effectManager.LJ && effectManager.LIZ != null && strArr != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeComposerNodes, nodePaths: ");
                sb.append(Arrays.toString(strArr));
                MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
                Bundle bundle = new Bundle();
                bundle.putInt("effect_type", 21);
                bundle.putInt("action", 5);
                bundle.putStringArray("node_path", strArr);
                bundle.putStringArray("sticker_tags", null);
                effectManager.LIZ.setEffect(bundle);
                i = 0;
            } else {
                i = -1;
            }
            composerResult.onResult(i);
        }
    }

    public final void LJJIJ(String str, String str2) {
        VeLivePlayerVideoEffectManager effectManager;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null && effectManager.LJ && effectManager.LIZ != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 21);
            bundle.putInt("action", 7);
            bundle.putString("render_cache_key", str);
            bundle.putString("render_cache_value", str2);
            effectManager.LIZ.setEffect(bundle);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final boolean m0(String streamData, String other) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(other, "other");
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        try {
            if ((!Intrinsics.areEqual((Boolean) LivePlayerAdapter.LIZIZ.getValue(), Boolean.TRUE) || !Intrinsics.areEqual(streamData, other)) && videoLiveManager != null) {
                LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
                ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
                if (iLivePlayerHostServiceHostService == null || (jSONObject = iLivePlayerHostServiceHostService.getStreamDataJsonObject(streamData)) == null) {
                    jSONObject = new JSONObject(streamData);
                }
                ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
                if (iLivePlayerHostServiceHostService2 == null || (jSONObject2 = iLivePlayerHostServiceHostService2.getStreamDataJsonObject(other)) == null) {
                    jSONObject2 = new JSONObject(other);
                }
                return videoLiveManager.isSameStream(jSONObject, jSONObject2);
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv232", "issamstr1", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(android.view.SurfaceHolder r6, boolean r7) {
        /*
            r5 = this;
            r3 = 6
            r4 = 1
            if (r7 == 0) goto Le
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r5.e
            if (r0 == 0) goto L46
            boolean r0 = com.bytedance.qmi.handler.base.QmiHandler.hasMessages2(r0, r3)
            if (r0 != r4) goto L46
        Le:
            r0 = 0
        Lf:
            boolean r2 = r5.A
            if (r0 == 0) goto L15
            r5.A = r4
        L15:
            if (r6 == 0) goto L3e
            com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor r1 = r5.r
            if (r1 == 0) goto L3c
            X.0ZXj r0 = r5.b
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = r0.g
            com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor$MODE r1 = r1.LIZ(r0)
        L23:
            com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor$MODE r0 = com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor.MODE.ADD
            if (r1 != r0) goto L3e
            android.view.Surface r1 = r6.getSurface()
            java.lang.String r0 = "getSurface(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 50
            android.os.Message r0 = LJJLL(r0, r1)
            r5.LJLI(r0)
        L39:
            r5.A = r2
            return
        L3c:
            r1 = 0
            goto L23
        L3e:
            android.os.Message r0 = LJJLL(r3, r6)
            r5.LJLI(r0)
            goto L39
        L46:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r5.e
            if (r1 == 0) goto L52
            r0 = 5
            boolean r0 = com.bytedance.qmi.handler.base.QmiHandler.hasMessages2(r1, r0)
            if (r0 != r4) goto L52
            goto Le
        L52:
            r0 = 1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.TTLivePlayer.o0(android.view.SurfaceHolder, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setExtraSurface(Surface surface, int i) {
        C905920ZZb c905920ZZb = new C905920ZZb(-1.0f, -1.0f, -1.0f, -1.0f, surface, i, 32);
        if (((LinkedHashMap) this.x).get(Integer.valueOf(i)) != null) {
            Integer numValueOf = Integer.valueOf(i);
            this.w.put(numValueOf, ((LinkedHashMap) this.x).get(Integer.valueOf(i)));
        }
        this.x.put(Integer.valueOf(i), surface);
        LJLI(LJJLL(29, c905920ZZb));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExtraSurface:");
        sb.append(surface);
        LJJZZIII(StringBuilderCache.release(sb));
    }

    public final void LJJIJIIJI(int i, boolean z) {
        VeLivePlayerVideoEffectManager effectManager;
        boolean z2;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEnable isEnable: ");
            sb.append(z);
            sb.append(", mIsUseEffect: ");
            sb.append(effectManager.LIZIZ);
            MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
            if (effectManager.LJ && effectManager.LIZ != null) {
                if (i == 1) {
                    effectManager.LIZJ = z;
                } else if (i != 2) {
                    return;
                } else {
                    effectManager.LIZLLL = z;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("action", 12);
                bundle.putInt("effect_type", 21);
                bundle.putInt("ic_effect_video_effect_type", i);
                bundle.putInt("int_value", z ? 1 : 0);
                effectManager.LIZ.setEffect(bundle);
                if (!effectManager.LIZJ && !effectManager.LIZLLL) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    if (!effectManager.LIZIZ) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("action", 19);
                        bundle2.putInt("effect_type", 21);
                        bundle2.putInt("int_value", 1);
                        effectManager.LIZ.setEffect(bundle2);
                        effectManager.LIZIZ = true;
                        return;
                    }
                    return;
                }
                if (!effectManager.LIZIZ) {
                    return;
                }
                Bundle bundle3 = new Bundle();
                bundle3.putInt("action", 19);
                bundle3.putInt("effect_type", 21);
                bundle3.putInt("int_value", 0);
                effectManager.LIZ.setEffect(bundle3);
                effectManager.LIZIZ = false;
            }
        }
    }

    public final void LJJLIIIJJIZ(Integer num, Integer num2) {
        C906080ZZr c906080ZZr;
        int width;
        int height;
        SurfaceControl surfaceControl;
        Integer num3;
        VideoLiveManager videoLiveManager;
        Object objLIZ = this.b.LIZ();
        if (objLIZ != null && (objLIZ instanceof SurfaceView) && (c906080ZZr = this.s) != null) {
            Surface surface = c906080ZZr.LIZJ;
            if (surface != null && (videoLiveManager = this.d) != null) {
                videoLiveManager.setSurface(surface);
            }
            SurfaceView surfaceView = (SurfaceView) objLIZ;
            if (num != null) {
                width = num.intValue();
            } else {
                width = surfaceView.getWidth();
            }
            if (num2 != null) {
                height = num2.intValue();
            } else {
                height = surfaceView.getHeight();
            }
            SurfaceControl surfaceControl2 = surfaceView.getSurfaceControl();
            Integer num4 = c906080ZZr.LIZLLL;
            if (num4 == null || num4.intValue() != width || (num3 = c906080ZZr.LJ) == null || num3.intValue() != height || !Intrinsics.areEqual(c906080ZZr.LIZIZ, surfaceControl2)) {
                c906080ZZr.LIZLLL = Integer.valueOf(width);
                c906080ZZr.LJ = Integer.valueOf(height);
                c906080ZZr.LIZIZ = surfaceControl2;
                if (width > 0 && height > 0 && (surfaceControl = c906080ZZr.LIZ) != null) {
                    Intrinsics.checkNotNull(surfaceControl);
                    if (surfaceControl.isValid() && surfaceControl2 != null && surfaceControl2.isValid()) {
                        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                        SurfaceControl surfaceControl3 = c906080ZZr.LIZ;
                        Intrinsics.checkNotNull(surfaceControl3);
                        SurfaceControl.Transaction transactionReparent = transaction.reparent(surfaceControl3, surfaceControl2);
                        SurfaceControl surfaceControl4 = c906080ZZr.LIZ;
                        Intrinsics.checkNotNull(surfaceControl4);
                        SurfaceControl.Transaction bufferSize = transactionReparent.setBufferSize(surfaceControl4, width, height);
                        SurfaceControl surfaceControl5 = c906080ZZr.LIZ;
                        Intrinsics.checkNotNull(surfaceControl5);
                        bufferSize.setVisibility(surfaceControl5, true).apply();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void removeExtraSurface(Surface surface, int i) {
        C905920ZZb c905920ZZb = new C905920ZZb(-1.0f, -1.0f, -1.0f, -1.0f, surface, i, 32);
        if (Intrinsics.areEqual(((LinkedHashMap) this.x).get(Integer.valueOf(i)), surface)) {
            this.x.remove(Integer.valueOf(i));
        }
        if (Intrinsics.areEqual(((LinkedHashMap) this.w).get(Integer.valueOf(i)), surface)) {
            this.w.remove(Integer.valueOf(i));
        }
        if (((LinkedHashMap) this.w).get(Integer.valueOf(i)) != null) {
            Integer numValueOf = Integer.valueOf(i);
            this.x.put(numValueOf, ((LinkedHashMap) this.w).get(Integer.valueOf(i)));
            this.w.remove(Integer.valueOf(i));
        }
        LJLI(LJJLL(62, c905920ZZb));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeExtraSurface: ");
        sb.append(((LinkedHashMap) this.w).get(Integer.valueOf(i)));
        sb.append(", ");
        sb.append(((LinkedHashMap) this.x).get(Integer.valueOf(i)));
        LJJZZIII(StringBuilderCache.release(sb));
    }

    public final void LJIILIIL(String streamData, String resolution) throws JSONException, NumberFormatException, SecurityException {
        Context context;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        VideoLiveManager videoLiveManager;
        VideoLiveManager videoLiveManager2;
        VideoLiveManager videoLiveManager3;
        VideoLiveManager videoLiveManager4 = this.d;
        if (videoLiveManager4 != null) {
            videoLiveManager4.setIntOption(2, 0);
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        C906060ZZp c906060ZZp = (C906060ZZp) livePlayerService.getConfig(C906060ZZp.class);
        if (c906060ZZp.LIZ()) {
            VideoLiveManager videoLiveManager5 = this.d;
            if (videoLiveManager5 != null) {
                videoLiveManager5.setIntOption(18, 0);
            }
            VideoLiveManager videoLiveManager6 = this.d;
            if (videoLiveManager6 != null) {
                videoLiveManager6.setFloatOption(19, c906060ZZp.LIZIZ());
            }
            VideoLiveManager videoLiveManager7 = this.d;
            if (videoLiveManager7 != null) {
                videoLiveManager7.setIntOption(17, c906060ZZp.LIZJ());
            }
            VideoLiveManager videoLiveManager8 = this.d;
            if (videoLiveManager8 != null) {
                videoLiveManager8.setFloatOption(20, c906060ZZp.LIZLLL());
            }
            VideoLiveManager videoLiveManager9 = this.d;
            if (videoLiveManager9 != null) {
                videoLiveManager9.setIntOption(21, c906060ZZp.LJ());
            }
        }
        LJLIL();
        C0ZZ9 c0zz9 = (C0ZZ9) livePlayerService.getConfig(C0ZZ9.class);
        LJLIIIL(c0zz9);
        if (!c0zz9.LJIIIIZZ() && (videoLiveManager3 = this.d) != null) {
            videoLiveManager3.setIntOption(40, 0);
        }
        if (c0zz9.LJIIJJI() && (videoLiveManager2 = this.d) != null) {
            videoLiveManager2.setIntOption(42, 1);
        }
        LJLILLLLZI();
        try {
            ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
            if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) != null && (videoLiveManager = this.d) != null) {
                videoLiveManager.setStringOption(72, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ttl", "pre34", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        VideoLiveManager videoLiveManager10 = this.d;
        if (videoLiveManager10 != null) {
            videoLiveManager10.setIntOption(9, 2);
        }
        String str = this.b.E;
        if (str.length() > 0) {
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            VideoLiveManager videoLiveManager11 = this.d;
            if (videoLiveManager11 != null) {
                videoLiveManager11.setBizSessionId(str);
            }
        }
        LJIIJ();
        Integer num = C905350ZWw.LIZ;
        if (num != null && num.intValue() == 1) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EnablePreCreatedPlayer", C905350ZWw.LIZIZ);
            jSONObject.put("PreIOEnable", C905350ZWw.LIZJ);
            jSONObject.put("PreIOTimeout", C905350ZWw.LIZLLL);
            jSONObject.put("PreIOWinSize", C905350ZWw.LJ);
            jSONObject.put("PreIOTimeoutDur", C905350ZWw.LJFF);
            LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
            VideoLiveManager videoLiveManager12 = this.d;
            Intrinsics.checkNotNullParameter(streamData, "streamData");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            if (videoLiveManager12 != null) {
                videoLiveManager12.PreProcessor(streamData, resolution, jSONObject);
                return;
            }
            return;
        }
        LivePlayerAdapter livePlayerAdapter3 = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager13 = this.d;
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (videoLiveManager13 == null) {
            return;
        }
        videoLiveManager13.prePrepare(streamData, resolution);
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void M(String str, String str2, String str3) {
        LJLI(LJJLL(21, new C906190Za2(str, str2, str3)));
    }

    public final void LJJIIZ(int i, int i2, int i3) throws JSONException {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (i2 == -1) {
            if (videoLiveManager != null) {
                videoLiveManager.setIntOption(139, i2);
            }
        } else if (i2 >= 0 && videoLiveManager != null) {
            videoLiveManager.setIntOption(139, i2);
        }
        if (i3 >= 0 && videoLiveManager != null) {
            videoLiveManager.setIntOption(140, i3);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void appendComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        LJLI(LJJLL(304, new C906090ZZs(strArr, strArr2, composerResult)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        LJLI(LJJLL(303, new C906090ZZs(strArr, strArr2, composerResult)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void I(String url, Map<String, String> headers, LiveStreamType streamType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        C0ZZ2.LIZ(hashCode(), "ttplayer-setDataSource_url");
        LJLI(LJJLL(2, new C906010ZZk(url, headers, streamType)));
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void setDropFrame(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDropFrame,interval=");
        sb.append(i2);
        sb.append(",minFrame=");
        sb.append(i3);
        StringBuilderCache.release(sb);
        Message messageLJJLL = LJJLL(55, Integer.valueOf(i2));
        Bundle bundle = new Bundle();
        bundle.putInt("enable", i);
        bundle.putInt("minFrameRate", i3);
        messageLJJLL.setData(bundle);
        LJLI(messageLJJLL);
    }

    public final void LIZIZ(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        VeLivePlayerVideoEffectManager effectManager;
        int i;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            if (effectManager.LJ && effectManager.LIZ != null && strArr != null && strArr2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appendComposerNodes, nodepaths: ");
                sb.append(Arrays.toString(strArr));
                MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
                Bundle bundle = new Bundle();
                bundle.putInt("effect_type", 21);
                bundle.putInt("action", 4);
                bundle.putStringArray("node_path", strArr);
                bundle.putStringArray("sticker_tags", strArr2);
                effectManager.LIZ.setEffect(bundle);
                i = 0;
            } else {
                i = -1;
            }
            composerResult.onResult(i);
        }
    }

    public final void LJJIIZI(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        VeLivePlayerVideoEffectManager effectManager;
        int i;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null) {
            if (effectManager.LJ && effectManager.LIZ != null && strArr != null && strArr2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setComposerNodes, nodepaths: ");
                sb.append(Arrays.toString(strArr));
                MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
                Bundle bundle = new Bundle();
                bundle.putInt("effect_type", 21);
                bundle.putInt("action", 2);
                bundle.putStringArray("node_path", strArr);
                bundle.putStringArray("sticker_tags", strArr2);
                effectManager.LIZ.setEffect(bundle);
                i = 0;
            } else {
                i = -1;
            }
            composerResult.onResult(i);
        }
    }

    public final void LJJJJLI(boolean z, RectF region, long j) {
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        Intrinsics.checkNotNullParameter(region, "region");
        if (z) {
            Bundle bundle = new Bundle();
            bundle.putFloat("x", region.left);
            bundle.putFloat("y", region.top);
            bundle.putFloat("width", region.width());
            bundle.putFloat("height", region.height());
            bundle.putInt("roi_mode", 1);
            bundle.putLong("roi_background", j);
            bundle.putInt("action", 36);
            if (videoLiveManager != null) {
                videoLiveManager.setTextureRenderEffect(bundle);
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("x", 0.0f);
        bundle2.putFloat("y", 0.0f);
        bundle2.putFloat("width", 1.0f);
        bundle2.putFloat("height", 1.0f);
        bundle2.putInt("roi_mode", 0);
        bundle2.putInt("action", 36);
        if (videoLiveManager == null) {
            return;
        }
        videoLiveManager.setTextureRenderEffect(bundle2);
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.0ZZa] */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0ZZg] */
    public TTLivePlayer(LivePlayerBuilder builder, LivePlayerBuilder$eventNotifier$1 eventNotify, C905480ZXj playerContext) {
        TransmitHandler transmitHandler;
        Looper looper;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(eventNotify, "eventNotify");
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        this.a = eventNotify;
        this.b = playerContext;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        boolean zLIZ = ((C906100ZZt) livePlayerService.getConfig(C906100ZZt.class)).LIZ();
        this.h = zLIZ;
        this.i = LazyKt__LazyJVMKt.lazy((TTLivePlayer$imageScaleMap$2) new Function0<SparseIntArray>() { // from class: com.bytedance.android.livesdk.player.TTLivePlayer$imageScaleMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SparseIntArray invoke() {
                SparseIntArray sparseIntArray = new SparseIntArray(4);
                sparseIntArray.put(0, 0);
                sparseIntArray.put(1, 1);
                sparseIntArray.put(2, 2);
                sparseIntArray.put(3, 3);
                return sparseIntArray;
            }
        });
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(529));
        this.k = new AtomicBoolean(false);
        this.l = MapsKt__MapsKt.mapOf(TuplesKt.to("wormhole", 1), TuplesKt.to("inner_wormhole", 2), TuplesKt.to("liveai_skylight_pre_pull_stream", 3), TuplesKt.to("liveai_head_pre_pull_stream", 3));
        this.f6894m = 1;
        this.n = true;
        ILivePlayerVRController.LLLLIIL.getClass();
        this.o = C1659906Ve.LIZIZ;
        this.f6895t = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(530));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(528));
        final Object config = livePlayerService.getConfig(C903470ZPq.class);
        this.v = LazyKt__LazyJVMKt.lazy(new PropertyReference0Impl(config) { // from class: com.bytedance.android.livesdk.player.TTLivePlayer$decimalOpt$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((C903470ZPq) this.receiver).LIZIZ());
            }
        });
        this.w = new LinkedHashMap();
        this.x = new LinkedHashMap();
        this.y = new LinkedHashMap();
        int playerThreadPriority = ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getPlayerThreadPriority();
        playerThreadPriority = (playerThreadPriority < -19 || playerThreadPriority > 19) ? 10 : playerThreadPriority;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread priority: ");
        sb.append(playerThreadPriority);
        LJJZZIII(StringBuilderCache.release(sb));
        if (zLIZ) {
            InterfaceC906200Za3.LIZ.getClass();
            this.f = C905960ZZf.LIZIZ.LIZ(playerThreadPriority);
        } else {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("single-live-player-thread", playerThreadPriority);
            this.f = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        this.g = true;
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.f;
        if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(looper, this);
            QmiHandler.setName2(transmitHandler2, "TTLivePlayer_<init>");
            transmitHandler = transmitHandler2;
        } else {
            transmitHandler = null;
        }
        this.e = transmitHandler;
        LJLI(LJJLL(18, builder));
        this.B = new Runnable() { // from class: X.0ZZa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strJoinToString$default;
                LivePlayerExceptionLogger livePlayerExceptionLogger;
                StackTraceElement[] stackTrace;
                if (!this.a.k.get() && Intrinsics.areEqual(this.a.getMute(), Boolean.FALSE)) {
                    TransmitHandler transmitHandler3 = this.a.c;
                    if (transmitHandler3 != null) {
                        QmiHandler.removeCallbacks2(transmitHandler3, this);
                    }
                    PthreadHandlerThreadV2 pthreadHandlerThreadV23 = this.a.f;
                    if (pthreadHandlerThreadV23 == null || (stackTrace = pthreadHandlerThreadV23.getStackTrace()) == null || (strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) == null) {
                        strJoinToString$default = "";
                    }
                    C905720ZYh livePlayerLogger$live_player_impl_release = this.a.b.g.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                        HashMap map = new HashMap();
                        map.put("stacktrace", strJoinToString$default);
                        livePlayerExceptionLogger.LIZLLL("mixed_audio", "release_error", map);
                    }
                    TTLivePlayer tTLivePlayer = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("release time out ! stacktrace : ");
                    sb2.append(strJoinToString$default);
                    tTLivePlayer.LJJZZIII(StringBuilderCache.release(sb2));
                }
            }
        };
        this.D = new InterfaceC906250Za8() { // from class: X.0ZZg
            @Override // X.InterfaceC906250Za8
            public final void onFirstFrame() {
                final TTLivePlayer tTLivePlayer = this.LIZ;
                Message messageObtain = Message.obtain(tTLivePlayer.e, new Runnable() { // from class: X.0Gy5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
                        int iLIZIZ = LivePlayerAdapter.LIZIZ(tTLivePlayer.d, 226);
                        LivePlayerAdapter.LJ(tTLivePlayer.d, 226, 0);
                        VideoLiveManager videoLiveManager = tTLivePlayer.d;
                        if (videoLiveManager != null) {
                            videoLiveManager.stop();
                        }
                        VideoLiveManager videoLiveManager2 = tTLivePlayer.d;
                        if (videoLiveManager2 != null) {
                            videoLiveManager2.setSurfaceTexture(null);
                        }
                        VideoLiveManager videoLiveManager3 = tTLivePlayer.d;
                        if (videoLiveManager3 != null) {
                            videoLiveManager3.setSurfaceHolder(null);
                        }
                        VideoLiveManager videoLiveManager4 = tTLivePlayer.d;
                        if (videoLiveManager4 != null) {
                            videoLiveManager4.releaseTextureRenderRef();
                        }
                        LivePlayerAdapter.LJ(tTLivePlayer.d, 226, iLIZIZ);
                        C0ZZZ c0zzz = tTLivePlayer.z;
                        if (c0zzz != null) {
                            c0zzz.LIZIZ();
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(messageObtain, "obtain(...)");
                tTLivePlayer.LJLI(messageObtain);
            }

            @Override // X.InterfaceC906250Za8
            public final void onSeiUpdate(String seiStr) {
                Intrinsics.checkNotNullParameter(seiStr, "seiStr");
                this.LIZ.b.g.onSeiUpdate(seiStr);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void sendMessage(int i, int i2, int i3, String str) {
        LJLI(LJJLL(307, new C906140ZZx(i, i2, i3, str)));
    }

    public final void LJIJJ(int i, int i2, int i3, String str) {
        VeLivePlayerVideoEffectManager effectManager;
        LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
        VideoLiveManager videoLiveManager = this.d;
        if (videoLiveManager != null && (effectManager = videoLiveManager.getEffectManager()) != null && effectManager.LJ && effectManager.LIZ != null && i != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMessage, msgId: ");
            sb.append(i);
            sb.append(", param: ");
            sb.append(str);
            MyLog.i("VeLivePlayerVideoEffectManager", StringBuilderCache.release(sb));
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 21);
            bundle.putInt("action", 1);
            bundle.putInt("msg_id", i);
            bundle.putInt("msg_param1", i2);
            bundle.putInt("msg_param2", i3);
            bundle.putString("msg_param3", str);
            effectManager.LIZ.setEffect(bundle);
        }
    }

    @Override // com.bytedance.android.livesdk.player.api.ITTLivePlayer
    public final void cropSurfaceOrSurfaceHolder(float f, float f2, float f3, float f4, int i) {
        LJLI(LJJLL(31, new C905920ZZb(f, LJJLJLI(f2, f4), f3, f4, null, i, 48)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c3, code lost:
    
        if (r10 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ca, code lost:
    
        if (r10 == null) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0 A[PHI: r10
      0x00a0: PHI (r10v15 java.lang.String) = (r10v18 java.lang.String), (r10v20 java.lang.String) binds: [B:41:0x009e, B:52:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e1 A[Catch: all -> 0x0227, PHI: r7
      0x00e1: PHI (r7v7 org.json.JSONObject) = (r7v1 org.json.JSONObject), (r7v2 org.json.JSONObject), (r7v3 org.json.JSONObject) binds: [B:49:0x00bc, B:63:0x00dc, B:61:0x00d8] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0227, blocks: (B:65:0x00e1, B:67:0x00e9, B:69:0x00fc, B:70:0x0101, B:72:0x0107, B:74:0x010d, B:77:0x0114, B:79:0x011a, B:82:0x016e, B:84:0x0185, B:107:0x01ff, B:109:0x0205, B:110:0x0211, B:104:0x01e9, B:106:0x01ed, B:87:0x019d, B:89:0x01a7, B:96:0x01c9, B:92:0x01bd, B:97:0x01cc, B:101:0x01e0, B:103:0x01e4, B:111:0x0221, B:112:0x0223, B:58:0x00d0, B:60:0x00d6, B:62:0x00da), top: B:132:0x00d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019d A[Catch: all -> 0x0227, TryCatch #0 {all -> 0x0227, blocks: (B:65:0x00e1, B:67:0x00e9, B:69:0x00fc, B:70:0x0101, B:72:0x0107, B:74:0x010d, B:77:0x0114, B:79:0x011a, B:82:0x016e, B:84:0x0185, B:107:0x01ff, B:109:0x0205, B:110:0x0211, B:104:0x01e9, B:106:0x01ed, B:87:0x019d, B:89:0x01a7, B:96:0x01c9, B:92:0x01bd, B:97:0x01cc, B:101:0x01e0, B:103:0x01e4, B:111:0x0221, B:112:0x0223, B:58:0x00d0, B:60:0x00d6, B:62:0x00da), top: B:132:0x00d0 }] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v77, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJLJJI(final com.bytedance.android.livesdk.player.TTLivePlayer r13, int r14, java.lang.String r15, org.json.JSONObject r16, int r17) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.TTLivePlayer.LJLJJI(com.bytedance.android.livesdk.player.TTLivePlayer, int, java.lang.String, org.json.JSONObject, int):void");
    }
}
