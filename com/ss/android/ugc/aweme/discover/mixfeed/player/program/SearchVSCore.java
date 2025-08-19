package com.ss.android.ugc.aweme.discover.mixfeed.player.program;

import X.C09E0;
import X.C0XNL;
import X.C0Y11;
import X.C0YD3;
import X.C941620aVB;
import X.C942940aXJ;
import X.C943140aXd;
import X.InterfaceC2362341HSr;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.InterfaceC942950aXK;
import X.InterfaceC942990aXO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.vsplayer.IVSVideoPlayerHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSCore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePaidInfo;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SearchVSCore extends FrameLayout implements InterfaceC873680Y9b, C0YD3 {
    public final Lazy a;
    public FrameLayout b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public Long k;
    public boolean l;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        LJFF();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        LJFF();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        LJI();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LJI();
    }

    public final boolean getEnteredVsRoom() {
        return this.l;
    }

    public final int getFitType() {
        return this.g;
    }

    public final Long getMInitPosition() {
        return this.k;
    }

    public final boolean getMute() {
        return this.e;
    }

    public final boolean getRepeat() {
        return this.f;
    }

    private final boolean getAttached() {
        return getDataProvider().j;
    }

    private final InterfaceC872300Y3t getContainerStatusProvider() {
        return getDataProvider().f2745m;
    }

    private final Aweme getMAweme() {
        return getDataProvider().f;
    }

    private final boolean getMLiveStarted() {
        return getDataProvider().i;
    }

    private final IVSVideoPlayerHelper getMVSPlayerHelper() {
        return getDataProvider().h;
    }

    @Override // android.view.View, android.view.ViewParent, X.C0YD3
    public InterfaceC873680Y9b getParent() {
        return getDataProvider().l;
    }

    public final long getPlayPosition() {
        return getDataProvider().k;
    }

    private final SearchVSPaidListenerDelegate getMPaidDelegate() {
        return (SearchVSPaidListenerDelegate) this.d.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVSStreamContainer");
            return null;
        }
        return frameLayout;
    }

    public final C942940aXJ getDataProvider() {
        return (C942940aXJ) this.a.getValue();
    }

    public final SearchVSStatusListenerDelegate getStatusDelegate() {
        return (SearchVSStatusListenerDelegate) this.c.getValue();
    }

    public final void LJ() {
        getStatusDelegate().onFinish();
        setPlayPosition(0L);
        this.l = false;
        setMLiveStarted(false);
    }

    public final void LJFF() {
        getStatusDelegate().onPause();
        setMLiveStarted(false);
        IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
        if (mVSPlayerHelper != null) {
            mVSPlayerHelper.pause();
        }
        setKeepScreenOn(false);
    }

    public final void LJIIJ() {
        if (!getMLiveStarted()) {
            LJFF();
        }
        if (!getAttached()) {
            releaseMedia();
        }
    }

    public final void LIZJ() {
        Episode episode;
        List<String> urlList;
        VSEpisodeStruct episodeStruct;
        Aweme aweme = getDataProvider().f;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null) {
            episode = episodeStruct.episode;
        } else {
            episode = null;
        }
        if (this.j && episode != null) {
            IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
            if (mVSPlayerHelper != null) {
                UrlModel urlModel = episode.cover;
                if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
                    CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                }
                mVSPlayerHelper.LIZJ();
            }
            this.j = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
        getStatusDelegate().LJFF();
        IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
        if (mVSPlayerHelper != null) {
            Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
            mVSPlayerHelper.LIZ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = true;
        setAttached(false);
        getStatusDelegate().LJ();
        releaseMedia();
        IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
        if (mVSPlayerHelper != null) {
            Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
            mVSPlayerHelper.LIZIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJFF();
        IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
        if (mVSPlayerHelper != null) {
            mVSPlayerHelper.release();
        }
        getStatusDelegate().onDestroy();
        setMLiveStarted(false);
        this.j = true;
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVSStreamContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
    }

    public final void LJI() {
        InterfaceC872300Y3t containerStatusProvider;
        IVSVideoPlayerHelper mVSPlayerHelper;
        long playPosition;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        EpisodePaidInfo episodePaidInfo;
        if (getAttached() && (containerStatusProvider = getContainerStatusProvider()) != null && containerStatusProvider.isActive()) {
            InterfaceC872300Y3t containerStatusProvider2 = getContainerStatusProvider();
            if ((containerStatusProvider2 != null && !containerStatusProvider2.M()) || getMLiveStarted()) {
                return;
            }
            setMLiveStarted(true);
            if (C941620aVB.LIZLLL(getDataProvider().f) != null && (mVSPlayerHelper = getMVSPlayerHelper()) != null) {
                mVSPlayerHelper.resume();
                if (!mVSPlayerHelper.isPlaying()) {
                    mVSPlayerHelper.setTag("vs_long_video", "vs_video_search");
                    mVSPlayerHelper.setMute(this.e);
                    mVSPlayerHelper.setLoop(this.f);
                    synchronized (this) {
                        Long l = this.k;
                        if (l != null) {
                            this.k = null;
                            playPosition = l.longValue();
                        } else if (this.l) {
                            this.l = false;
                            playPosition = C941620aVB.LJ(getDataProvider().f);
                        } else {
                            playPosition = getPlayPosition();
                        }
                    }
                    setPlayPosition(playPosition);
                    getPlayPosition();
                    C941620aVB.LIZIZ(getDataProvider().f);
                    Aweme aweme = getDataProvider().f;
                    if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null && (episodePaidInfo = episode.paidInfo) != null) {
                        GsonProtectorUtils.toJson(C09E0.LIZ(), episodePaidInfo);
                    }
                    mVSPlayerHelper.play();
                }
            }
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LIZLLL(this);
            C0Y11 c0y11 = getDataProvider().a;
            if (c0y11 != null) {
                c0y11.IU(getMAweme());
            }
            setKeepScreenOn(true);
            getStatusDelegate().LIZJ();
        }
    }

    public final void setEnteredVsRoom(boolean z) {
        this.l = z;
    }

    public final void setMInitPosition(Long l) {
        this.k = l;
    }

    private final void setAttached(boolean z) {
        getDataProvider().j = z;
    }

    private final void setMAweme(Aweme aweme) {
        getDataProvider().f = aweme;
    }

    private final void setMLiveStarted(boolean z) {
        getDataProvider().i = z;
    }

    @Override // X.C0YD3
    public void setParent(InterfaceC873680Y9b interfaceC873680Y9b) {
        getDataProvider().l = interfaceC873680Y9b;
    }

    public final void setPlayPosition(long j) {
        getDataProvider().k = j;
    }

    public final void setStartPosition(long j) {
        this.k = Long.valueOf(j);
    }

    private final void setMVSPlayerHelper(IVSVideoPlayerHelper iVSVideoPlayerHelper) {
        if (iVSVideoPlayerHelper != null) {
            getDataProvider().h = iVSVideoPlayerHelper;
        }
    }

    public final void setMute(boolean z) {
        this.e = z;
        IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
        if (mVSPlayerHelper != null) {
            mVSPlayerHelper.setMute(this.e);
        }
    }

    public final void setRepeat(boolean z) {
        this.f = z;
        IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
        if (mVSPlayerHelper != null) {
            mVSPlayerHelper.setLoop(this.f);
        }
    }

    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        releaseMedia();
        this.h = true;
        setMAweme(aweme);
        setTag(aweme);
        getStatusDelegate().onBind();
    }

    public final void LJII(boolean z) {
        if (this.h) {
            this.h = false;
            IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
            if (mVSPlayerHelper != null) {
                mVSPlayerHelper.hideCover();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.073H] */
    public final void setFitType(int i) {
        if (i >= 0 && i <= 1) {
            this.g = i;
            IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
            if (mVSPlayerHelper != 0) {
                ?? r3 = new InterfaceC2362341HSr() { // from class: X.073H
                    @Override // X.InterfaceC2362341HSr
                    public final boolean interceptPlay(NetworkUtils.NetworkType networkType) {
                        return false;
                    }

                    @Override // X.InterfaceC2362341HSr
                    public final boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
                        return false;
                    }

                    @Override // X.InterfaceC2362341HSr
                    public final VideoInfo selectVideoInfoToPlay(VideoRef videoRef) {
                        return null;
                    }

                    @Override // X.InterfaceC2362341HSr
                    public final VideoInfo selectVideoInfoToPlay(VideoModel videoModel) {
                        if (videoModel == null) {
                            return null;
                        }
                        VideoInfo videoInfo = videoModel.getVideoInfo((Resolution) null, (Map<Integer, String>) null);
                        if (videoInfo == null) {
                            return videoModel.getVideoInfo(TTVideoEngine.findDefaultResolution(videoModel, null), (Map<Integer, String>) null);
                        }
                        return videoInfo;
                    }
                };
                SettingsManager.getInstance().getIntValue("search_vs_video_use_surface", 0);
                mVSPlayerHelper.setPlayerConfiger(r3);
            }
        }
    }

    public final void LIZ(Function0<? extends InterfaceC942990aXO> listenerProvider) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listenerProvider, "listenerProvider");
        InterfaceC942990aXO interfaceC942990aXOInvoke = listenerProvider.invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" addVSPaidListener : ");
        if (interfaceC942990aXOInvoke != null) {
            numValueOf = Integer.valueOf(interfaceC942990aXOInvoke.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        SearchVSPaidListenerDelegate mPaidDelegate = getMPaidDelegate();
        if (interfaceC942990aXOInvoke == null) {
            return;
        }
        mPaidDelegate.LIZIZ(interfaceC942990aXOInvoke);
    }

    public final void LIZIZ(Function0<? extends InterfaceC942950aXK> listenerProvider) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(listenerProvider, "listenerProvider");
        InterfaceC942950aXK interfaceC942950aXKInvoke = listenerProvider.invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" addLiveStatusListener : ");
        if (interfaceC942950aXKInvoke != null) {
            numValueOf = Integer.valueOf(interfaceC942950aXKInvoke.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        SearchVSStatusListenerDelegate statusDelegate = getStatusDelegate();
        if (interfaceC942950aXKInvoke == null) {
            return;
        }
        statusDelegate.LIZ(interfaceC942950aXKInvoke);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.pro107.SearchVSCore", "com_ss_android_ugc_aweme_discover_mixfeed_player_program_SearchVSCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(long j, boolean z) {
        this.i = z;
        if (C941620aVB.LIZLLL(getDataProvider().f) != null) {
            setPlayPosition(j);
            IVSVideoPlayerHelper mVSPlayerHelper = getMVSPlayerHelper();
            if (mVSPlayerHelper != null) {
                mVSPlayerHelper.seek(getPlayPosition());
            }
        }
        getStatusDelegate().LJIIL(j, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVSCore(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 647));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(732));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(731));
        new C943140aXd() { // from class: X.0aXB
            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.LJ();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.LJFF();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                SearchVSCore searchVSCore = this.a;
                searchVSCore.getStatusDelegate().LIZIZ();
                searchVSCore.LJIIJ();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                SearchVSCore searchVSCore = this.a;
                searchVSCore.getStatusDelegate().onFirstFrame();
                searchVSCore.LJIIJ();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                SearchVSCore searchVSCore = this.a;
                searchVSCore.getStatusDelegate().onPlaying();
                searchVSCore.LJIIJ();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onVideoSeekComplete(videoStateInquirer, playEntity, z);
                SearchVSCore searchVSCore = this.a;
                if (searchVSCore.i) {
                    searchVSCore.LJI();
                } else {
                    searchVSCore.LJFF();
                }
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                String str;
                String str2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError, ");
                if (error != null) {
                    str = error.description;
                } else {
                    str = null;
                }
                sb.append(str);
                StringBuilderCache.release(sb);
                if (error != null && (str2 = error.description) != null) {
                    this.a.getStatusDelegate().onError(str2);
                }
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i2) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            this.a.getStatusDelegate().onPause();
                            return;
                        }
                        return;
                    } else {
                        this.a.getClass();
                        this.a.getStatusDelegate().onPlaying();
                        return;
                    }
                }
                this.a.getClass();
                this.a.getStatusDelegate().onStop();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i2, int i3) {
                this.a.getStatusDelegate().LJII(i2, i3);
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i2, int i3) {
                SearchVSCore searchVSCore = this.a;
                searchVSCore.LJII(true);
                long j = i2;
                searchVSCore.getStatusDelegate().LIZLLL(j, i3);
                this.a.setPlayPosition(j);
            }
        };
        this.f = true;
        this.g = 1;
        this.h = true;
        this.i = true;
        this.j = true;
        getStatusDelegate().onIdle();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        addView(frameLayout);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (this.b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVSStreamContainer");
        }
        iLiveOuterServiceLLLLLLIL.LJJJJLL();
        setMVSPlayerHelper(null);
        setMLiveStarted(false);
        getStatusDelegate().onInit();
    }
}
