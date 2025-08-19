package com.ss.android.ugc.aweme.xsearch.livereplay;

import X.C073G;
import X.C09E0;
import X.C0XNL;
import X.C0Y11;
import X.C0YD3;
import X.C513350Jxy;
import X.C620150ODy;
import X.C937500aOX;
import X.C941390aUo;
import X.C941620aVB;
import X.C942820aX7;
import X.C942930aXI;
import X.C943140aXd;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.InterfaceC942950aXK;
import X.InterfaceC942990aXO;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSPaidListenerDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSStatusListenerDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.xsearch.abtest.FixSearchLiveReplay;
import com.ss.android.ugc.aweme.xsearch.livereplay.SearchLiveReplayCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class SearchLiveReplayCore extends FrameLayout implements InterfaceC873680Y9b, C0YD3 {
    public FrameLayout a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public Long i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13724m;
    public boolean n;
    public boolean o;
    public long p;
    public final C942820aX7 q;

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

    public final boolean getEnteredRoom() {
        return this.k;
    }

    public final int getFitType() {
        return this.g;
    }

    public final Long getMInitPosition() {
        return this.i;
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
        return getDataProvider().f2744m;
    }

    private final Aweme getMAweme() {
        return getDataProvider().f;
    }

    private final IReplayPlayerHelper getMLiveReplayPlayerHelper() {
        return getDataProvider().h;
    }

    private final boolean getMLiveStarted() {
        return getDataProvider().i;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LJI(false);
    }

    @Override // android.view.View, android.view.ViewParent, X.C0YD3
    public InterfaceC873680Y9b getParent() {
        return getDataProvider().l;
    }

    public final long getPlayPosition() {
        return getDataProvider().k;
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        FrameLayout frameLayout = this.a;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveReplayStreamContainer");
            return null;
        }
        return frameLayout;
    }

    public final C942930aXI getDataProvider() {
        return (C942930aXI) this.b.getValue();
    }

    public final SearchVSPaidListenerDelegate getPaidDelegate() {
        return (SearchVSPaidListenerDelegate) this.d.getValue();
    }

    public final SearchVSStatusListenerDelegate getStatusDelegate() {
        return (SearchVSStatusListenerDelegate) this.c.getValue();
    }

    private final C073G getPlayerConfiger() {
        int i;
        C073G c073g = new C073G();
        if (this.g == 0) {
            i = 0;
        } else {
            i = 2;
        }
        c073g.b = i;
        c073g.c = SettingsManager.getInstance().getIntValue("search_vs_video_use_surface", 0);
        c073g.d = this.h;
        return c073g;
    }

    public final void LJ() {
        getStatusDelegate().onFinish();
        setPlayPosition(0L);
        this.k = false;
        setMLiveStarted(false);
    }

    public final void LJFF() {
        IReplayPlayerHelper mLiveReplayPlayerHelper;
        getStatusDelegate().onPause();
        setMLiveStarted(false);
        if (!this.k && (mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper()) != null) {
            mLiveReplayPlayerHelper.pause();
        }
        setKeepScreenOn(false);
    }

    public final void LJIIL() {
        if (!getMLiveStarted()) {
            LJFF();
        }
        if (!getAttached()) {
            releaseMedia();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        if (this.k && !this.o) {
            IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
            if (mLiveReplayPlayerHelper != null) {
                mLiveReplayPlayerHelper.showCover();
            }
            this.o = true;
        }
        LJI(true);
        this.k = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
        getStatusDelegate().LJFF();
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mLiveReplayPlayerHelper.LLIIIL(context, this.q);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJFF();
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null) {
            mLiveReplayPlayerHelper.release();
        }
        getStatusDelegate().onDestroy();
        setMLiveStarted(false);
        this.n = true;
        FrameLayout frameLayout = this.a;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveReplayStreamContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
    }

    private final Map<String, String> getMobParams() {
        long j;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        VSEpisodeStruct episodeStruct2;
        Episode episode2;
        Map<String, String> map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ItemMobParam itemMobParam = getDataProvider().g;
        if (itemMobParam != null && (map = itemMobParam.LJJIIJZLJL) != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.putAll(C941620aVB.LJFF(getDataProvider().f));
        Aweme aweme = getDataProvider().f;
        long j2 = 0;
        if (aweme != null && (episodeStruct2 = aweme.getEpisodeStruct()) != null && (episode2 = episodeStruct2.episode) != null) {
            j = episode2.id;
        } else {
            j = 0;
        }
        linkedHashMap.put("from_content_id", String.valueOf(j));
        Aweme aweme2 = getDataProvider().f;
        if (aweme2 != null && (episodeStruct = aweme2.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null) {
            j2 = episode.ownerUserId;
        }
        linkedHashMap.put("from_author_id", String.valueOf(j2));
        return linkedHashMap;
    }

    public final void LIZJ() {
        Episode episode;
        String str;
        List<String> urlList;
        VSEpisodeStruct episodeStruct;
        Aweme aweme = getDataProvider().f;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null) {
            episode = episodeStruct.episode;
        } else {
            episode = null;
        }
        if (this.n && episode != null) {
            IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
            if (mLiveReplayPlayerHelper != null) {
                UrlModel urlModel = episode.cover;
                if (urlModel == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str = "";
                }
                mLiveReplayPlayerHelper.LLIIII(str, R.drawable.__res_0x7f08423b, ImageView.ScaleType.CENTER_CROP);
            }
            this.n = false;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0aX8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewParent parent = this.a.getParent();
                if (parent != null) {
                    parent.requestLayout();
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ILive live;
        super.onDetachedFromWindow();
        Aweme mAweme = getMAweme();
        long playPosition = getPlayPosition();
        List<String> list = C941620aVB.LIZ;
        try {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                live.saveProgressToLocal(C941620aVB.LIZIZ(mAweme), playPosition);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.pro107.sea171", "saplpos", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.o = true;
        setAttached(false);
        getStatusDelegate().LJ();
        releaseMedia();
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mLiveReplayPlayerHelper.LLIIIZ(context, this.q);
        }
    }

    public final void setEnteredRoom(boolean z) {
        this.k = z;
    }

    public final void setMInitPosition(Long l) {
        this.i = l;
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

    private final void setMLiveReplayPlayerHelper(IReplayPlayerHelper iReplayPlayerHelper) {
        if (iReplayPlayerHelper != null) {
            getDataProvider().h = iReplayPlayerHelper;
        }
    }

    public final void setMute(boolean z) {
        this.e = z;
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null) {
            mLiveReplayPlayerHelper.setMute(this.e);
        }
    }

    public final void setRepeat(boolean z) {
        this.f = z;
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null) {
            mLiveReplayPlayerHelper.setLoop(this.f);
        }
    }

    public final void setZoomingEnable$search_release(boolean z) {
        this.h = z;
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null) {
            mLiveReplayPlayerHelper.setPlayerConfiger(getPlayerConfiger());
        }
    }

    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.j = true;
        releaseMedia();
        this.o = true;
        setMAweme(aweme);
        setTag(aweme);
        getStatusDelegate().onBind();
    }

    public final void LJIIJJI(boolean z) {
        if (this.o) {
            this.o = false;
            IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
            if (mLiveReplayPlayerHelper != null) {
                mLiveReplayPlayerHelper.hideCover();
            }
        }
    }

    public final void setFitType(int i) {
        if (i >= 0 && i <= 1) {
            this.g = i;
            IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
            if (mLiveReplayPlayerHelper != null) {
                mLiveReplayPlayerHelper.setPlayerConfiger(getPlayerConfiger());
            }
        }
    }

    public final void LIZ(Function0<? extends InterfaceC942950aXK> listenerProvider) {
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

    public final void LIZIZ(Function0<? extends InterfaceC942990aXO> listenerProvider) {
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
        SearchVSPaidListenerDelegate paidDelegate = getPaidDelegate();
        if (interfaceC942990aXOInvoke == null) {
            return;
        }
        paidDelegate.LIZIZ(interfaceC942990aXOInvoke);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.liv101.SearchLiveReplayCore", "com_ss_android_ugc_aweme_xsearch_livereplay_SearchLiveReplayCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStartPosition(long j) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStartPosition=");
        sb.append(j);
        sb.append(", aid=");
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        this.i = Long.valueOf(j);
    }

    public final void LJI(boolean z) {
        InterfaceC872300Y3t containerStatusProvider;
        IReplayPlayerHelper mLiveReplayPlayerHelper;
        long j;
        long jLJ;
        long j2;
        String json;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        ReplayPaidInfo replayPaidInfo;
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        Integer value;
        ScrollStateObserver scrollStateObserver;
        if (getAttached() && (containerStatusProvider = getContainerStatusProvider()) != null && containerStatusProvider.isActive()) {
            InterfaceC872300Y3t containerStatusProvider2 = getContainerStatusProvider();
            if (containerStatusProvider2 != null && !containerStatusProvider2.M()) {
                return;
            }
            if ((z && ((scrollStateObserver = getDataProvider().c) == null || scrollStateObserver.a != 16)) || getMLiveStarted()) {
                return;
            }
            IReplayPlayerHelper mLiveReplayPlayerHelper2 = getMLiveReplayPlayerHelper();
            Long lValueOf = null;
            if (mLiveReplayPlayerHelper2 != null && (mutableLiveDataLLIIIILZ = mLiveReplayPlayerHelper2.LLIIIILZ()) != null && (value = mutableLiveDataLLIIIILZ.getValue()) != null && (value.intValue() == 2 || value.intValue() == 3)) {
                return;
            }
            setMLiveStarted(true);
            this.k = false;
            String strLIZLLL = C941620aVB.LIZLLL(getDataProvider().f);
            if (strLIZLLL != null && (mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper()) != null) {
                mLiveReplayPlayerHelper.resume();
                if (!mLiveReplayPlayerHelper.isPlaying()) {
                    mLiveReplayPlayerHelper.setTag("live_replay_video", "live_replay_search");
                    mLiveReplayPlayerHelper.setMute(this.e);
                    mLiveReplayPlayerHelper.setLoop(this.f);
                    synchronized (this) {
                        j = 0;
                        if (this.j) {
                            this.j = false;
                            Long l = this.i;
                            if (l != null) {
                                jLJ = l.longValue();
                            } else {
                                jLJ = 0;
                            }
                        } else {
                            jLJ = C941620aVB.LJ(getDataProvider().f);
                        }
                    }
                    setPlayPosition(jLJ);
                    this.p = System.currentTimeMillis();
                    Episode episodeLIZ = C941620aVB.LIZ(getDataProvider().f);
                    if (episodeLIZ != null) {
                        j2 = episodeLIZ.id;
                    } else {
                        j2 = 0;
                    }
                    C941390aUo.LIZIZ(j2, "replay", true);
                    long playPosition = getPlayPosition();
                    Episode episodeLIZ2 = C941620aVB.LIZ(getDataProvider().f);
                    if (episodeLIZ2 != null) {
                        j = episodeLIZ2.roomId;
                    }
                    long jLIZIZ = C941620aVB.LIZIZ(getDataProvider().f);
                    Episode episodeLIZ3 = C941620aVB.LIZ(getDataProvider().f);
                    if (episodeLIZ3 != null) {
                        lValueOf = Long.valueOf(episodeLIZ3.ownerUserId);
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    Aweme aweme = getDataProvider().f;
                    if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null && (replayPaidInfo = episode.replayPaidInfo) != null) {
                        json = GsonProtectorUtils.toJson(C09E0.LIZ(), replayPaidInfo);
                    } else {
                        json = "";
                    }
                    mLiveReplayPlayerHelper.LLII("search_card", strLIZLLL, playPosition, j, jLIZIZ, strValueOf, null, json, getMobParams(), false);
                    MutableLiveData<Integer> mutableLiveDataLLIIIILZ2 = mLiveReplayPlayerHelper.LLIIIILZ();
                    if (mutableLiveDataLLIIIILZ2 != null) {
                        mutableLiveDataLLIIIILZ2.observeForever(new C513350Jxy(new ALambdaS906S0100000_22(this, 680)));
                    }
                    mLiveReplayPlayerHelper.LLIFFJFJJ(new ALambdaS853S0100000_22(this, 785));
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

    public final void LJIILIIL(long j, boolean z) {
        this.f13724m = z;
        if (C941620aVB.LIZLLL(getDataProvider().f) != null) {
            setPlayPosition(j);
            IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
            if (mLiveReplayPlayerHelper != null) {
                mLiveReplayPlayerHelper.seek(getPlayPosition());
            }
        }
        getStatusDelegate().LJIIL(j, z);
    }

    public final void LJII(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Aweme aweme;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        long jLongValue;
        IReplayPlayerHelper mLiveReplayPlayerHelper = getMLiveReplayPlayerHelper();
        if (mLiveReplayPlayerHelper != null && (aweme = getDataProvider().f) != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null) {
            long j = episode.id;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Long lValueOf = Long.valueOf(j);
            ALambdaS495S0200000_22 aLambdaS495S0200000_22 = new ALambdaS495S0200000_22(this, mLiveReplayPlayerHelper, 124);
            ALambdaS245S0300000_22 aLambdaS245S0300000_22 = new ALambdaS245S0300000_22((Map) map, (Map<String, ? extends Object>) this, (SearchLiveReplayCore) map2, (Map<String, ? extends Object>) 40);
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            C937500aOX c937500aOX = new C937500aOX(context, jLongValue);
            Bundle bundle = new Bundle();
            aLambdaS495S0200000_22.invoke(c937500aOX);
            aLambdaS245S0300000_22.invoke(bundle);
            c937500aOX.LJFF = bundle;
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LJIIIIZZ(c937500aOX, bundle);
            this.k = true;
        }
    }

    public static void LJIIJ(Bundle bundle, Map map) {
        String string;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Map) {
                    bundle.putString((String) entry.getKey(), GsonUtil.toJson(entry.getValue()));
                } else if (value instanceof Collection) {
                    bundle.putString((String) entry.getKey(), GsonUtil.toJson(entry.getValue()));
                } else if (value instanceof Short) {
                    String str = (String) entry.getKey();
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Short");
                    bundle.putShort(str, ((Short) value2).shortValue());
                } else if (value instanceof Integer) {
                    String str2 = (String) entry.getKey();
                    Object value3 = entry.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Int");
                    bundle.putInt(str2, ((Integer) value3).intValue());
                } else if (value instanceof Long) {
                    String str3 = (String) entry.getKey();
                    Object value4 = entry.getValue();
                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Long");
                    bundle.putLong(str3, ((Long) value4).longValue());
                } else if (value instanceof Boolean) {
                    String str4 = (String) entry.getKey();
                    Object value5 = entry.getValue();
                    Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Boolean");
                    bundle.putBoolean(str4, ((Boolean) value5).booleanValue());
                } else if (value instanceof Float) {
                    String str5 = (String) entry.getKey();
                    Object value6 = entry.getValue();
                    Intrinsics.checkNotNull(value6, "null cannot be cast to non-null type kotlin.Float");
                    bundle.putFloat(str5, ((Float) value6).floatValue());
                } else if (value instanceof Double) {
                    String str6 = (String) entry.getKey();
                    Object value7 = entry.getValue();
                    Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type kotlin.Double");
                    bundle.putDouble(str6, ((Double) value7).doubleValue());
                } else {
                    String str7 = (String) entry.getKey();
                    Object value8 = entry.getValue();
                    if (value8 == null || (string = value8.toString()) == null) {
                        string = "";
                    }
                    bundle.putString(str7, string);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0aX7] */
    public SearchLiveReplayCore(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 784));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(995));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(994));
        this.f = true;
        this.g = 1;
        this.h = true;
        this.f13724m = true;
        this.n = true;
        this.o = true;
        this.q = new C943140aXd() { // from class: X.0aX7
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
                SearchLiveReplayCore searchLiveReplayCore = this.a;
                searchLiveReplayCore.getStatusDelegate().LIZIZ();
                searchLiveReplayCore.LJIIL();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                SearchLiveReplayCore searchLiveReplayCore = this.a;
                searchLiveReplayCore.getStatusDelegate().onPlaying();
                searchLiveReplayCore.LJIIL();
                searchLiveReplayCore.LJIIJJI(true);
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                long j;
                SearchLiveReplayCore searchLiveReplayCore = this.a;
                searchLiveReplayCore.LJIIJJI(true);
                if (searchLiveReplayCore.p > 0) {
                    Episode episodeLIZ = C941620aVB.LIZ(searchLiveReplayCore.getDataProvider().f);
                    if (episodeLIZ != null) {
                        j = episodeLIZ.id;
                    } else {
                        j = 0;
                    }
                    C941390aUo.LIZ(j, System.currentTimeMillis() - searchLiveReplayCore.p, "replay", true);
                }
                searchLiveReplayCore.p = 0L;
                searchLiveReplayCore.getStatusDelegate().onFirstFrame();
                searchLiveReplayCore.LJIIL();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                if (((Boolean) FixSearchLiveReplay.LIZ.getValue()).booleanValue()) {
                    this.a.LJI(false);
                    SearchLiveReplayCore searchLiveReplayCore = this.a;
                    searchLiveReplayCore.getStatusDelegate().onPlaying();
                    searchLiveReplayCore.LJIIL();
                    searchLiveReplayCore.LJIIJJI(true);
                }
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onVideoSeekComplete(videoStateInquirer, playEntity, z);
                SearchLiveReplayCore searchLiveReplayCore = this.a;
                if (searchLiveReplayCore.f13724m) {
                    searchLiveReplayCore.LJI(false);
                } else {
                    searchLiveReplayCore.LJFF();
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
                        SearchLiveReplayCore searchLiveReplayCore = this.a;
                        searchLiveReplayCore.l = true;
                        searchLiveReplayCore.getStatusDelegate().onPlaying();
                        return;
                    }
                }
                SearchLiveReplayCore searchLiveReplayCore2 = this.a;
                searchLiveReplayCore2.l = false;
                searchLiveReplayCore2.getStatusDelegate().onStop();
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i2, int i3) {
                this.a.getStatusDelegate().LJII(i2, i3);
            }

            @Override // X.C943140aXd, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i2, int i3) {
                long j = i2;
                this.a.getStatusDelegate().LIZLLL(j, i3);
                this.a.setPlayPosition(j);
            }
        };
        getStatusDelegate().onIdle();
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.a = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        addView(frameLayout);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveReplayStreamContainer");
            frameLayout2 = null;
        }
        setMLiveReplayPlayerHelper(iLiveOuterServiceLLLLLLIL.LIZ(frameLayout2));
        setMLiveStarted(false);
        getStatusDelegate().onInit();
    }
}
