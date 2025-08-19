package com.ss.android.ugc.aweme.bizmodule.common.detail;

import X.C08DM;
import X.C0LQI;
import X.C1002310c54;
import X.C1002590c5W;
import X.C2002107m4;
import X.C979750bUg;
import X.C997450bxE;
import X.C998170byO;
import X.C998180byP;
import X.C998830bzS;
import X.HandlerC276560Alv;
import X.InterfaceC1659530tB6;
import X.InterfaceC1688750twE;
import X.InterfaceC1700900uFp;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyInnerClientExtra;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyInnerFeedComponent extends AbsFeedComponent {
    public final IDetailFeedContext<DetailFeedParam> j;
    public Aweme k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8726m;
    public String n;
    public boolean o;
    public long p;
    public final Lazy q;
    public String r;
    public final HandlerC276560Alv s;

    /* renamed from: t, reason: collision with root package name */
    public int f8727t;
    public int u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "NearbyInnerFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        this.k = C2002107m4.al1(LJJLIIJ());
        ((C998830bzS) this.q.getValue()).LIZ(2);
    }

    public final NearbyPageType LJJZ() {
        GrouponTransStruct grouponTransStruct;
        if (this.j.LJJIL() instanceof NearbyInnerFeedParam) {
            FeedParam feedParamLJJIL = this.j.LJJIL();
            Intrinsics.checkNotNull(feedParamLJJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedParam");
            return ((NearbyInnerFeedParam) feedParamLJJIL).getNearbyPageType();
        }
        Aweme initAweme = ((DetailFeedParam) this.j.LJJIL()).getInitAweme();
        if (initAweme != null && (grouponTransStruct = initAweme.getGrouponTransStruct()) != null) {
            Map<String, NearbyPageType> map = C979750bUg.LIZ;
            int iLIZIZ = grouponTransStruct.LIZIZ();
            NearbyPageType nearbyPageType = NearbyPageType.PAGE_GROUP_BUY;
            if (iLIZIZ != nearbyPageType.getServerCode()) {
                NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                if (iLIZIZ != nearbyPageType2.getServerCode()) {
                    return NearbyPageType.TAB_NEARBY;
                }
                return nearbyPageType2;
            }
            return nearbyPageType;
        }
        return null;
    }

    public final void LJL() {
        String strLIZLLL;
        if (!this.o) {
            return;
        }
        int i = 0;
        this.o = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Aweme> it = this.a.feedDataContext().v3().iterator();
        while (it.hasNext()) {
            if (NearbyInnerCacheManager.a.LJI(it.next())) {
                i++;
            }
        }
        NearbyPageType nearbyPageTypeLJJZ = LJJZ();
        if (nearbyPageTypeLJJZ != null) {
            strLIZLLL = C979750bUg.LIZLLL(nearbyPageTypeLJJZ);
        } else {
            strLIZLLL = null;
        }
        linkedHashMap.put("page_type", strLIZLLL);
        linkedHashMap.put("cache_number", String.valueOf(i));
        linkedHashMap.put("data_list_count", String.valueOf(this.a.feedDataContext().getItemCount()));
        linkedHashMap.put("first_scroll_action_time", String.valueOf(SystemClock.elapsedRealtime() - this.p));
        C1002310c54.LIZJ("nearby_inner_scroll_state", linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:15:0x008a, B:17:0x0090, B:19:0x0096, B:20:0x009c), top: B:69:0x008a }] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedComponent.onDestroy():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        this.l = i;
        if (i == 0) {
            this.n = "NONE";
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        C997450bxE.LIZIZ = this.j.LJJIL().getEnterFrom();
        C997450bxE.LIZ = true;
        super.onCreate(bundle);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWatchLiveRoomEventWatch(C08DM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("直播数目：");
        sb.append(event.LIZIZ);
        C0LQI.LIZ(StringBuilderCache.release(sb));
        this.u += event.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Object obj;
        super.onPageSelected(i);
        NearbyInnerCacheManager nearbyInnerCacheManager = NearbyInnerCacheManager.a;
        final String str = this.r;
        if (str != null) {
            this.s.postDelayed(new Runnable() { // from class: X.0bza
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SmartRouter.buildRoute(this.a.getContext(), str).open();
                }
            }, 50L);
            this.r = null;
        }
        this.f8727t = Math.max(this.f8727t, LJJLIL());
        Aweme awemeAl1 = C2002107m4.al1(LJJLIIJ());
        if (awemeAl1 != null) {
            C998180byP c998180byPLIZIZ = C998170byO.LIZIZ("nearby_inner_feed");
            c998180byPLIZIZ.LIZ("inner_feed", "live_entrance", false);
            boolean zAreEqual = Intrinsics.areEqual(awemeAl1, NearbyInnerPageUtils.LIZ);
            String str2 = ProfileManager.VERSION;
            if (!zAreEqual) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            c998180byPLIZIZ.LIZ(obj, "first_inner_item", false);
            if (!awemeAl1.isAd()) {
                str2 = "0";
            }
            c998180byPLIZIZ.LIZ(str2, "life_is_ad", false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyInnerFeedComponent(InterfaceC1659530tB6 feedContext, IDetailFeedContext<DetailFeedParam> detailFeedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = detailFeedContext;
        this.l = -1;
        this.f8726m = -1;
        this.n = "NONE";
        this.o = true;
        this.p = -1L;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 256));
        FeedParam feedParamLJJIL = detailFeedContext.LJJIL();
        Intrinsics.checkNotNull(feedParamLJJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedParam");
        String schema = ((NearbyInnerFeedParam) feedParamLJJIL).getSchema();
        this.r = schema == null ? detailFeedContext.LJJIL().extra.get("life_mall_open_sub_page") : schema;
        HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(LJJLIIJ());
        QmiHandler.setName2(handlerC276560Alv, "NearbyInnerFeedComponent_<init>_safeHandler");
        this.s = handlerC276560Alv;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1688750twE interfaceC1688750twE;
        boolean z = NearbyInnerCacheManager.d;
        this.p = SystemClock.elapsedRealtime();
        C998830bzS c998830bzS = (C998830bzS) this.q.getValue();
        c998830bzS.getClass();
        c998830bzS.LIZLLL = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Fragment fragment = getFragment();
        if (fragment != null) {
            this.a.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mNA
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.I0 | FeedPlayContextObserver.G0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z2) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z2);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                    ((C998830bzS) this.a.q.getValue()).LIZ(1);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    ((C998830bzS) this.a.q.getValue()).LIZ(null);
                    if (!booleanRef.element) {
                        C1690690tzM.LIZJ().getClass();
                        DPlayerFeedUtilsKt.LJI().setLoop(true);
                        booleanRef.element = true;
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                    NearbyPageType nearbyPageTypeLJJZ = this.a.LJJZ();
                    if (nearbyPageTypeLJJZ != null) {
                        C979490bUG.LIZ(new C1000090c1U(new C1000110c1W(param.getId())), nearbyPageTypeLJJZ);
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z2) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        ActivityResultCaller fragment2 = getFragment();
        if ((fragment2 instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragment2) != null) {
            interfaceC1688750twE.xq(new InterfaceC1700900uFp() { // from class: X.0bzY
                @Override // X.InterfaceC1700900uFp
                public final void onShow() {
                    NearbyPageType pageType = this.LIZ.LJJZ();
                    if (pageType == null) {
                        pageType = NearbyPageType.TAB_NEARBY;
                    }
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("nearby_feed_in_show_loadmore", mapBuilder);
                    NearbyInnerFeedComponent nearbyInnerFeedComponent = this.LIZ;
                    if (nearbyInnerFeedComponent.l == -1) {
                        nearbyInnerFeedComponent.LJL();
                    }
                }
            });
        }
        if (LJJZ() != null) {
            NearbyPageType nearbyPageTypeLJJZ = LJJZ();
            Intrinsics.checkNotNull(nearbyPageTypeLJJZ);
            C1002590c5W.LIZ(nearbyPageTypeLJJZ).register(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        String str;
        Aweme item;
        NearbyInnerClientExtra nearbyInnerClientExtra;
        String nickname;
        if (this.l == 1) {
            LJL();
            if (i == LJJLIL() && f > 0.0f) {
                this.f8726m = i + 1;
                str = "DOWN";
                if (!Intrinsics.areEqual(this.n, "DOWN")) {
                    NearbyInnerCacheManager nearbyInnerCacheManager = NearbyInnerCacheManager.a;
                    if (NearbyInnerCacheManager.d && (item = this.a.feedDataContext().getItem(this.f8726m)) != null && (nearbyInnerClientExtra = item.getNearbyInnerClientExtra()) != null && nearbyInnerClientExtra.LIZ() == NearbyInnerClientExtra.CacheType.INNER_CACHE_UNCONSUMED) {
                        FunctoolsKt.LIZIZ(nearbyInnerCacheManager);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryConsumeCache:move down aweme=");
                        User author = item.getAuthor();
                        if (author != null) {
                            nickname = author.getNickname();
                        } else {
                            nickname = null;
                        }
                        sb.append(nickname);
                        sb.append(' ');
                        StringBuilderCache.release(sb);
                        nearbyInnerClientExtra.LIZLLL(NearbyInnerClientExtra.CacheType.INNER_CACHE_CONSUMED);
                    }
                }
            } else if (i < LJJLIL()) {
                this.f8726m = i;
                str = "UP";
            } else {
                this.f8726m = -1;
                str = "NONE";
            }
            this.n = str;
        }
    }
}
