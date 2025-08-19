package com.ss.android.ugc.aweme.search.components.media.longvideo;

import X.C01G0;
import X.C02FE;
import X.C0LOC;
import X.C0XNL;
import X.C0Y11;
import X.C0Y3G;
import X.C0Y4L;
import X.C0YVD;
import X.C13ZT;
import X.C1690690tzM;
import X.C2019507os;
import X.C878690YSi;
import X.C883120Ydv;
import X.C883160Ydz;
import X.C883170Ye0;
import X.C883200Ye3;
import X.C883220Ye5;
import X.C883240Ye7;
import X.InterfaceC1992507kW;
import X.InterfaceC20176913qO;
import X.InterfaceC872110Y3a;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.InterfaceC883210Ye4;
import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.longvideo.SearchLongVideoPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.longvideo.api.LongVideoApi;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.EpisodeInfo;
import com.ss.android.ugc.aweme.search.components.media.longvideo.model.LongAweme;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchLongVideoPlayerCore extends KeepSurfaceTextureView implements InterfaceC873680Y9b {
    public final Lazy g;
    public C883200Ye3 h;
    public C883220Ye5 i;
    public boolean j;
    public Function0<C883220Ye5> k;
    public InterfaceC883210Ye4 l;

    /* renamed from: m, reason: collision with root package name */
    public final C883160Ydz f12097m;
    public C13ZT n;
    public final Lazy o;
    public int p;
    public final Lazy q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public long f12098t;
    public final Lazy u;
    public boolean v;

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        LJIIIZ();
    }

    public final int getFitType() {
        return this.p;
    }

    public final boolean getHasReady() {
        return this.j;
    }

    public final C883200Ye3 getMobEventHelper() {
        return this.h;
    }

    public final C883220Ye5 getPlayInfo() {
        return this.i;
    }

    public final Function0<C883220Ye5> getPlayInfoProvider() {
        return this.k;
    }

    public final InterfaceC883210Ye4 getSimplePlayerListener() {
        return this.l;
    }

    public final long getStartTime() {
        return this.f12098t;
    }

    public final boolean getUseFitType() {
        return this.v;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJIIJJI();
    }

    private final boolean getAttached() {
        return getDataProvider().LJIIL;
    }

    private final IPlayerManager getMPlayer() {
        return getDataProvider().LJIILIIL;
    }

    public final String getAid() {
        return getDataProvider().LJII;
    }

    public final String getEid() {
        return getDataProvider().LJIIIIZZ;
    }

    public final LongAweme getLongAweme() {
        return getDataProvider().LJFF;
    }

    public final C0Y11 getMPlayVideoObserver() {
        return getDataProvider().LIZ;
    }

    public final a0 getMScrollStateManager() {
        return getDataProvider().LIZIZ;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        return getDataProvider().LIZJ;
    }

    public final int getSeq() {
        return getDataProvider().LJIIIZ;
    }

    public final Video getVideo() {
        return getDataProvider().LJI;
    }

    private final C883170Ye0 getMPlayVideoHelper() {
        return (C883170Ye0) this.o.getValue();
    }

    private final InterfaceC20176913qO getVideoSurfaceLifecycleListener() {
        return (InterfaceC20176913qO) this.u.getValue();
    }

    public final C883120Ydv getDataProvider() {
        return (C883120Ydv) this.g.getValue();
    }

    public final VideoSurfaceHolder getSurfaceHolder() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (VideoSurfaceHolder) value;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        IPlayerManager mPlayer;
        if (LJII() && (mPlayer = getMPlayer()) != null && !mPlayer.isPlaying()) {
            getMPlayVideoHelper().LIZ();
        }
    }

    public final boolean LJII() {
        InterfaceC872300Y3t interfaceC872300Y3t;
        InterfaceC872300Y3t interfaceC872300Y3t2;
        if (!getAttached() || (interfaceC872300Y3t = getDataProvider().LJIIZILJ) == null || !interfaceC872300Y3t.isActive() || ((interfaceC872300Y3t2 = getDataProvider().LJIIZILJ) != null && !interfaceC872300Y3t2.M())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        a0 mScrollStateManager;
        super.onAttachedToWindow();
        if (getDataProvider().LJIILL && (mScrollStateManager = getMScrollStateManager()) != null) {
            mScrollStateManager.LJIJI(getMScrollStateObserver());
        }
        EventBusWrapper.register(this);
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        setAttached(true);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        EventBusWrapper.unregister(this);
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
        LJIIIZ();
        LJIIJJI();
        SearchMediaCenter.LIZ.LJIJ(this);
    }

    public final void LJIIJJI() {
        this.j = false;
        if (getLongAweme() == null) {
            return;
        }
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.LJLJJI();
        }
        C883170Ye0 mPlayVideoHelper = getMPlayVideoHelper();
        IPlayerManager iPlayerManager = mPlayVideoHelper.LIZLLL;
        if (iPlayerManager != null && iPlayerManager.LJIL(mPlayVideoHelper.LIZIZ)) {
            mPlayVideoHelper.LIZLLL.setOnUIPlayListener(null);
        }
        getSurfaceHolder().LJII(getVideoSurfaceLifecycleListener());
        this.k = null;
        try {
            IPlayerManager mPlayer2 = getMPlayer();
            if (mPlayer2 != null) {
                mPlayer2.stopPlay();
                mPlayer2.LJLJJI();
                mPlayer2.release();
                int i = C0YVD.LIZJ;
                C0LOC.LIZ.LIZIZ(mPlayer2);
                getMPlayVideoHelper().LIZLLL = null;
            }
            setMPlayer(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com7.med.lon10.sea440", "dodes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        if (!LJII()) {
            return;
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this);
        searchMediaCenter.LJIIL();
        if (getMPlayer() == null) {
            setMPlayer(C1690690tzM.LIZ(true, true));
            C883220Ye5 c883220Ye5 = this.i;
            if (c883220Ye5 != null) {
                c883220Ye5.LIZIZ = getMPlayer();
            }
            this.k = new ALambdaS852S0100000_21(this, 918);
            C2019507os.LIZ(getAid(), getEid(), this.k);
            getMPlayVideoHelper().LIZLLL = getMPlayer();
        }
        getMPlayVideoHelper().LIZ();
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.startSamplePlayProgress();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        String percentage;
        String str;
        String str2;
        String str3;
        Map<String, String> mapEmptyMap;
        Map<String, Object> mapLIZ;
        Video video;
        IPlayerManager iPlayerManager = getMPlayVideoHelper().LIZLLL;
        if (iPlayerManager != null && iPlayerManager.isPlaying()) {
            IPlayerManager iPlayerManager2 = getMPlayVideoHelper().LIZLLL;
            if (iPlayerManager2 != null) {
                iPlayerManager2.LJIIIZ();
            }
            LJIIL("pause", new HashMap());
            IPlayerManager mPlayer = getMPlayer();
            if (mPlayer != null) {
                long currentPosition = mPlayer.getCurrentPosition();
                Keva keva = C02FE.LIZ;
                String aid = getAid();
                String eid = getEid();
                int seq = getSeq();
                Intrinsics.checkNotNullParameter(aid, "aid");
                Intrinsics.checkNotNullParameter(eid, "eid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aid);
                sb.append('/');
                sb.append(eid);
                String strRelease = StringBuilderCache.release(sb);
                Keva keva2 = C02FE.LIZ;
                C02FE.LIZ(keva2);
                Keva keva3 = C02FE.LIZIZ;
                C02FE.LIZ(keva3);
                keva2.storeLong(strRelease, currentPosition);
                keva3.storeString(aid, GsonUtil.toJson(new C01G0(currentPosition, seq)));
            }
            if (this.f12098t == -1) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f12098t;
            this.f12098t = -1L;
            LongAweme longAweme = getLongAweme();
            if (longAweme != null && (video = longAweme.getVideo()) != null) {
                percentage = String.valueOf((jCurrentTimeMillis * 1.0f) / video.getDuration());
            } else {
                percentage = "0";
            }
            C883200Ye3 c883200Ye3 = this.h;
            if (c883200Ye3 != null) {
                Intrinsics.checkNotNullParameter(percentage, "percentage");
                VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(c883200Ye3.LIZ.LJIIJ);
                videoPlayTimeMobEvent.LLIIJLIL(Integer.valueOf(c883200Ye3.LIZ.LJ));
                ItemMobParam itemMobParam = c883200Ye3.LIZ.LJIIJ;
                if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
                    str = "general_search";
                }
                videoPlayTimeMobEvent.LIZJ = str;
                String str4 = null;
                if (itemMobParam != null) {
                    str2 = itemMobParam.LJIIL;
                } else {
                    str2 = null;
                }
                videoPlayTimeMobEvent.LJJIL = str2;
                videoPlayTimeMobEvent.LJJIIZI = c883200Ye3.LIZIZ;
                videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                videoPlayTimeMobEvent.LJJL = 0;
                if (itemMobParam != null) {
                    str3 = itemMobParam.LJIILJJIL;
                } else {
                    str3 = null;
                }
                videoPlayTimeMobEvent.LLIIL = str3;
                if (itemMobParam != null) {
                    str4 = itemMobParam.LJFF;
                }
                videoPlayTimeMobEvent.LJLL = str4;
                videoPlayTimeMobEvent.LJ("percentage", percentage, InterfaceC1992507kW.LIZ);
                ItemMobParam itemMobParam2 = c883200Ye3.LIZ.LJIIJ;
                if (itemMobParam2 == null || (mapEmptyMap = itemMobParam2.LJJIIJZLJL) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                videoPlayTimeMobEvent.appendExtraParams(mapEmptyMap);
                C0Y4L c0y4l = c883200Ye3.LIZ.LJIJ;
                if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                    videoPlayTimeMobEvent.LIZIZ(mapLIZ);
                }
                videoPlayTimeMobEvent.post();
            }
        }
    }

    public final void setHasReady(boolean z) {
        this.j = z;
    }

    public final void setMobEventHelper(C883200Ye3 c883200Ye3) {
        this.h = c883200Ye3;
    }

    public final void setPlayInfo(C883220Ye5 c883220Ye5) {
        this.i = c883220Ye5;
    }

    public final void setPlayInfoProvider(Function0<C883220Ye5> function0) {
        this.k = function0;
    }

    public final void setSimplePlayerListener(InterfaceC883210Ye4 interfaceC883210Ye4) {
        this.l = interfaceC883210Ye4;
    }

    public final void setStartTime(long j) {
        this.f12098t = j;
    }

    public final void setUseFitType(boolean z) {
        this.v = z;
    }

    private final void setAttached(boolean z) {
        getDataProvider().LJIIL = z;
    }

    private final void setMPlayer(IPlayerManager iPlayerManager) {
        getDataProvider().LJIILIIL = iPlayerManager;
    }

    @Subscribe
    public final void onUpdateVideoInfo(C883240Ye7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final void setMPlayVideoObserver(C0Y11 c0y11) {
        getDataProvider().LIZ = c0y11;
    }

    public final void setMScrollStateManager(a0 a0Var) {
        getDataProvider().LIZIZ = a0Var;
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        getDataProvider().LIZJ = scrollStateObserver;
    }

    public final void setSeq(int i) {
        getDataProvider().LJIIIZ = i;
    }

    public final void setVideo(Video video) {
        getDataProvider().LJI = video;
    }

    private final void setAid(String str) {
        C883120Ydv dataProvider = getDataProvider();
        dataProvider.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dataProvider.LJII = str;
    }

    private final void setEid(String str) {
        C883120Ydv dataProvider = getDataProvider();
        dataProvider.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        dataProvider.LJIIIIZZ = str;
    }

    public final void setFitType(int i) {
        if (i >= 0 && i <= 1) {
            this.p = i;
            LJIIZILJ(this.r, this.s);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.med.lon10.sea440", "com_ss_android_ugc_aweme_search_components_media_longvideo_SearchLongVideoPlayerCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLongAweme(LongAweme longAweme) {
        String eid;
        EpisodeInfo episodeInfo;
        String albumId;
        EpisodeInfo episodeInfo2;
        String str = "";
        if (longAweme == null || (episodeInfo2 = longAweme.getEpisodeInfo()) == null || (eid = episodeInfo2.getEid()) == null) {
            eid = "";
        }
        setEid(eid);
        if (longAweme != null && (episodeInfo = longAweme.getEpisodeInfo()) != null && (albumId = episodeInfo.getAlbumId()) != null) {
            str = albumId;
        }
        setAid(str);
        getDataProvider().LJFF = longAweme;
    }

    public final void LJFF(LongAweme longAweme) {
        Intrinsics.checkNotNullParameter(longAweme, "longAweme");
        Video video = longAweme.getVideo();
        if (video != null) {
            video.setSourceId(video.getVideoId());
        }
        setLongAweme(longAweme);
        LJIIZILJ(this.r, this.s);
        getMPlayVideoHelper().LIZLLL = getMPlayer();
        C883220Ye5 c883220Ye5 = this.i;
        if (c883220Ye5 == null) {
            this.i = new C883220Ye5(getMPlayer());
            this.k = new ALambdaS852S0100000_21(this, 917);
        } else {
            c883220Ye5.LIZIZ = getMPlayer();
        }
        getMPlayVideoHelper().LJ = longAweme.getVideo();
    }

    public final void LJIIL(String str, Map<String, Object> map) {
        map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = getDataProvider().LJIIJJI;
        if (function2 != null) {
            function2.invoke(str, map);
        }
    }

    public final void LJIILLIIL(float f, boolean z) {
        if (z) {
            IPlayerManager mPlayer = getMPlayer();
            if (mPlayer != null) {
                mPlayer.seek(f);
            }
            InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().LIZLLL;
            if (interfaceC872110Y3a != null) {
                interfaceC872110Y3a.LJLJLLL(50L);
                return;
            }
            return;
        }
        IPlayerManager mPlayer2 = getMPlayer();
        if (mPlayer2 == null) {
            return;
        }
        mPlayer2.seek(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Ydz] */
    public SearchLongVideoPlayerCore(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(497));
        this.f12097m = new C0Y3G() { // from class: X.0Ydz
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final OnUIPlayListener getWrapperedListener() {
                return null;
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedTimeMs(String str, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onBuffering(boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onDecoderBuffering(boolean z) {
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

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayProgressChange(float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreRenderSessionMissed(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPreparePlay(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str, PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderReady(PlayerEvent playerEvent) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRetryOnError(MediaError mediaError) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(String str, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str, int i, float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoSizeChanged(String str, int i, int i2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                InterfaceC883210Ye4 simplePlayerListener = this.a.getSimplePlayerListener();
                if (simplePlayerListener != null) {
                    simplePlayerListener.LIZ();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                this.a.setStartTime(System.currentTimeMillis());
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                this.a.LJIIL("play", new HashMap());
                InterfaceC883210Ye4 simplePlayerListener = this.a.getSimplePlayerListener();
                if (simplePlayerListener != null) {
                    simplePlayerListener.LIZJ();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                String str2;
                String str3;
                String str4;
                Map<String, String> mapEmptyMap;
                Map<String, Object> mapLIZ;
                Integer numValueOf;
                this.a.LJIIL("ended", new HashMap());
                if (!this.a.getDataProvider().LJIILJJIL) {
                    this.a.LJIIIZ();
                }
                C883200Ye3 mobEventHelper = this.a.getMobEventHelper();
                if (mobEventHelper != null) {
                    VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(mobEventHelper.LIZ.LJIIJ);
                    ItemMobParam itemMobParam = mobEventHelper.LIZ.LJIIJ;
                    String str5 = null;
                    if (itemMobParam != null && (numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ)) != null) {
                        numValueOf.intValue();
                        videoPlayFinishMobEvent.LJIIJJI = String.valueOf(numValueOf);
                    }
                    ItemMobParam itemMobParam2 = mobEventHelper.LIZ.LJIIJ;
                    if (itemMobParam2 == null || (str2 = itemMobParam2.LJII) == null) {
                        str2 = "general_search";
                    }
                    videoPlayFinishMobEvent.LIZJ = str2;
                    if (itemMobParam2 != null) {
                        str3 = itemMobParam2.LJIIL;
                    } else {
                        str3 = null;
                    }
                    videoPlayFinishMobEvent.LJJIL = str3;
                    videoPlayFinishMobEvent.LJJIIZI = mobEventHelper.LIZIZ;
                    videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
                    if (itemMobParam2 != null) {
                        str4 = itemMobParam2.LJIILJJIL;
                    } else {
                        str4 = null;
                    }
                    videoPlayFinishMobEvent.LJLJJLL = str4;
                    if (itemMobParam2 != null) {
                        str5 = itemMobParam2.LJFF;
                    }
                    videoPlayFinishMobEvent.LJLJL = str5;
                    if (itemMobParam2 == null || (mapEmptyMap = itemMobParam2.LJJIIJZLJL) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    videoPlayFinishMobEvent.appendExtraParams(mapEmptyMap);
                    C0Y4L c0y4l = mobEventHelper.LIZ.LJIJ;
                    if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                        videoPlayFinishMobEvent.LIZIZ(mapLIZ);
                    }
                    videoPlayFinishMobEvent.post();
                }
                InterfaceC883210Ye4 simplePlayerListener = this.a.getSimplePlayerListener();
                if (simplePlayerListener != null) {
                    simplePlayerListener.onPlayCompleted();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str, boolean z) {
                if (this.a.getHasReady() && z) {
                    this.a.LJIIL("loading", new HashMap());
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                this.a.LJIIL("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", String.valueOf(mediaError))));
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                String str2;
                String str3;
                String str4;
                Map<String, String> mapEmptyMap;
                Map<String, Object> mapLIZ;
                final SearchLongVideoPlayerCore searchLongVideoPlayerCore = this.a;
                C883220Ye5 c883220Ye5 = searchLongVideoPlayerCore.i;
                String str5 = null;
                if (c883220Ye5 == null || c883220Ye5.LIZ == null) {
                    LongVideoApi.LIZ.getLongVideoDetail("", searchLongVideoPlayerCore.getAid(), searchLongVideoPlayerCore.getEid(), Integer.valueOf(searchLongVideoPlayerCore.getSeq())).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribeWith(new AbstractC1630430sQA<LongVideoApi.LongVideoDetailResponse>() { // from class: X.0Ye1
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(Object obj) {
                            LongVideoApi.LongVideoDetailResponse t2 = (LongVideoApi.LongVideoDetailResponse) obj;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            C883220Ye5 playInfo = searchLongVideoPlayerCore.getPlayInfo();
                            if (playInfo != null) {
                                playInfo.LIZ = t2;
                            }
                            Function0<C883220Ye5> playInfoProvider = searchLongVideoPlayerCore.getPlayInfoProvider();
                            if (playInfoProvider != null) {
                                SearchLongVideoPlayerCore searchLongVideoPlayerCore2 = searchLongVideoPlayerCore;
                                C2019507os.LIZ(searchLongVideoPlayerCore2.getAid(), searchLongVideoPlayerCore2.getEid(), playInfoProvider);
                            }
                        }
                    });
                }
                this.a.setStartTime(System.currentTimeMillis());
                if (!this.a.getHasReady()) {
                    this.a.setHasReady(true);
                }
                C883200Ye3 mobEventHelper = this.a.getMobEventHelper();
                if (mobEventHelper != null) {
                    VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(mobEventHelper.LIZ.LJIIJ);
                    videoPlayMobEvent.LJJJJZI(Integer.valueOf(mobEventHelper.LIZ.LJ));
                    ItemMobParam itemMobParam = mobEventHelper.LIZ.LJIIJ;
                    if (itemMobParam == null || (str2 = itemMobParam.LJII) == null) {
                        str2 = "general_search";
                    }
                    videoPlayMobEvent.LIZJ = str2;
                    if (itemMobParam != null) {
                        str3 = itemMobParam.LJIIL;
                    } else {
                        str3 = null;
                    }
                    videoPlayMobEvent.LJJIL = str3;
                    videoPlayMobEvent.LJJLIIJ = 0;
                    if (itemMobParam != null) {
                        str4 = itemMobParam.LJIILJJIL;
                    } else {
                        str4 = null;
                    }
                    videoPlayMobEvent.LJJIJL = str4;
                    if (itemMobParam != null) {
                        str5 = itemMobParam.LJFF;
                    }
                    videoPlayMobEvent.LJJLIIIJLLLLLLLZ = str5;
                    if (itemMobParam == null || (mapEmptyMap = itemMobParam.LJJIIJZLJL) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    videoPlayMobEvent.appendExtraParams(mapEmptyMap);
                    C0Y4L c0y4l = mobEventHelper.LIZ.LJIJ;
                    if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                        videoPlayMobEvent.LIZIZ(mapLIZ);
                    }
                    videoPlayMobEvent.post();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                C0Y3I.onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                this.a.getDataProvider().getClass();
                this.a.LJIIL("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Long.valueOf(j))));
            }
        };
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 919));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 920));
        this.f12098t = -1L;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 921));
        this.v = true;
        this.h = new C883200Ye3(getDataProvider());
        getSurfaceHolder().LJ(getVideoSurfaceLifecycleListener());
    }

    public final void LJIIZILJ(int i, int i2) {
        Video video;
        Video video2;
        Video video3;
        Video video4;
        if (i > 0 && i2 > 0) {
            this.r = i;
            this.s = i2;
            float f = 1.0f;
            if (this.v) {
                int i3 = this.p;
                LongAweme longAweme = getLongAweme();
                if (longAweme != null && (video3 = longAweme.getVideo()) != null) {
                    int width = video3.getWidth();
                    LongAweme longAweme2 = getLongAweme();
                    if (longAweme2 != null && (video4 = longAweme2.getVideo()) != null) {
                        int height = video4.getHeight();
                        if (width > 0 && height > 0) {
                            float f2 = height / width;
                            if (i3 == 0) {
                                C878690YSi.LIZIZ(f2, i, i2, this);
                                return;
                            }
                            float f3 = i2 / i;
                            float f4 = f2 / f3;
                            if (f3 <= f2) {
                                f = f4;
                                f4 = 1.0f;
                            }
                            Matrix matrix = new Matrix();
                            matrix.setScale(f, f4, i / 2, i2 / 2);
                            setTransform(matrix);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            LongAweme longAweme3 = getLongAweme();
            if (longAweme3 == null || (video = longAweme3.getVideo()) == null) {
                return;
            }
            int width2 = video.getWidth();
            LongAweme longAweme4 = getLongAweme();
            if (longAweme4 == null || (video2 = longAweme4.getVideo()) == null) {
                return;
            }
            int height2 = video2.getHeight();
            if (width2 <= 0 || height2 <= 0) {
                return;
            }
            Matrix matrix2 = new Matrix();
            matrix2.setScale(1.0f, (height2 / width2) / (i2 / i), i / 2, i2 / 2);
            setTransform(matrix2);
        }
    }
}
