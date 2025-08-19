package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C03FK;
import X.C1678740tg5;
import X.C1691750u14;
import X.C1695010u6K;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C1697370uA8;
import X.C1697440uAF;
import X.C1697670uAc;
import X.C1697690uAe;
import X.C1697700uAf;
import X.C1697740uAj;
import X.C1697750uAk;
import X.InterfaceC1659530tB6;
import Y.AConsumerS120S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.exp.AdInsertRollback;
import com.ss.android.ugc.aweme.exp.PlayletBtnEnableExp;
import com.ss.android.ugc.aweme.exp.PlayletContinueInsertAdStrategyExp;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.local_test.services.entertainment.DebugInsertAdEvent;
import com.ss.android.ugc.aweme.local_test.services.entertainment.IEntertainmentDebugUIService;
import com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.api.PlayletFeedInsertAdApi;
import com.ss.android.ugc.aweme.playlet.api.PlayletResponse;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$startInsertProgress$1;
import com.ss.android.ugc.aweme.playlet.exp.PlayletContinueInsertAdInteractExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletFeedInsertAdBtnFixExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletFeedInsertAdGuideExp;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class PlayletFeedInsertAdComponent extends AbsFeedComponent {
    public boolean A;
    public final C1697670uAc B;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C1697740uAj f11621m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11622t;
    public final List<Integer> u;
    public float v;
    public Job w;
    public boolean x;
    public Disposable y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletFeedInsertAdComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final C1697370uA8 LJL() {
        return (C1697370uA8) this.o.getValue();
    }

    public final C1695010u6K LJLJL() {
        return (C1695010u6K) this.n.getValue();
    }

    public final boolean LJLL() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.y = null;
        LJZI();
    }

    public final boolean LJJZ() {
        if (this.x) {
            return true;
        }
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_playlet_stream", "playlet_center_page_stream"}).contains(getEventType()) && C1678740tg5.LIZIZ()) {
            this.x = true;
            return true;
        }
        return false;
    }

    public final void LJZI() {
        boolean z = false;
        this.z = false;
        this.A = false;
        ((ArrayList) this.u).clear();
        this.v = 1.0f;
        Job job = this.w;
        if (job != null) {
            if (job.isActive()) {
                z = true;
            }
            if (z) {
                Log.i("PlayletFeedInsertAdComponent", "cancel current active insertAdJob");
                Job job2 = this.w;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
            }
            this.w = null;
        }
    }

    public final String LJLJJLL() {
        String eventType = getEventType();
        int iHashCode = eventType.hashCode();
        if (iHashCode != -1901757666) {
            if (iHashCode != 1077888201) {
                if (iHashCode == 1691937916 && eventType.equals("homepage_hot")) {
                    return "feed_continue";
                }
            } else if (eventType.equals("homepage_playlet_stream")) {
                return "series_tab_continue";
            }
        } else if (eventType.equals("playlet_center_page_stream")) {
            return "series_center_continue";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getEventType());
        sb.append("_continue");
        return StringBuilderCache.release(sb);
    }

    public final String LJLJI() {
        Map linkedHashMap;
        int iIntValue;
        Map<String, Integer> map;
        Integer num;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return null;
        }
        if (((Boolean) AdInsertRollback.LIZ.getValue()).booleanValue()) {
            Map<String, String> mapLJII = C1697090u9g.LJII(getEventType(), "insertAdGetMob", null, currentAweme, null, Boolean.FALSE);
            if (mapLJII == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLJII)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getEventType());
            sb.append('_');
            sb.append(currentAweme.getSeriesId());
            String strRelease = StringBuilderCache.release(sb);
            linkedHashMap.put("playlet_id", C1695730u7U.LJJJIL(currentAweme));
            String aid = currentAweme.getAid();
            if (aid == null) {
                aid = "";
            }
            linkedHashMap.put("playlet_item_id", aid);
            linkedHashMap.put("playlet_author_id", C1695730u7U.LJJJI(currentAweme));
            linkedHashMap.put("playlet_scene", LJLJJLL());
            C1691750u14 c1691750u14 = (C1691750u14) this.p.getValue();
            if (c1691750u14 != null && (map = c1691750u14.k) != null && (num = (Integer) ((LinkedHashMap) map).get(strRelease)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap.put("ad_rank_idx", String.valueOf(iIntValue));
            return Json.INSTANCE.toJson(linkedHashMap);
        }
        C1697740uAj c1697740uAj = this.f11621m;
        String eventType = getEventType();
        c1697740uAj.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return Json.INSTANCE.toJson(new C1697440uAF(eventType, currentAweme).LIZ((C1691750u14) this.p.getValue()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ba, code lost:
    
        if (com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp.LIZIZ().LIZ() == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01bc, code lost:
    
        r0 = (X.C1697700uAf) ((java.util.LinkedHashMap) X.C1697690uAe.LIZ).get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c6, code lost:
    
        if (r0 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c8, code lost:
    
        r6 = r0.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ca, code lost:
    
        if (r6 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01cc, code lost:
    
        r7 = r6.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01d2, code lost:
    
        if (r7 != null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01d4, code lost:
    
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdUtil", "checkInsertAd, no seriesId record, init record");
        r6.put(r10, kotlin.collections.CollectionsKt__CollectionsKt.mutableListOf(new X.C1697720uAh(r9, com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp.LIZIZ().LIZ() - 1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01f2, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f3, code lost:
    
        r17.z = r4;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("onCurrentPageDataChange() --> needRequestAd: ");
        r1.append(r17.z);
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdComponent", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x020b, code lost:
    
        r1 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0213, code lost:
    
        if (r1.hasNext() == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0215, code lost:
    
        r6 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x021e, code lost:
    
        if (((X.C1697720uAh) r6).LIZ != r9) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0220, code lost:
    
        r6 = (X.C1697720uAh) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0222, code lost:
    
        if (r6 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0224, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("checkInsertAd, remain to ad: ");
        r1.append(r6.LIZIZ);
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdUtil", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x023b, code lost:
    
        if (r6.LIZIZ > 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x023e, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0240, code lost:
    
        r10 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0248, code lost:
    
        if (r10.hasNext() == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        r6 = r10.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0255, code lost:
    
        if (((X.C1697720uAh) r6).LIZ != (r9 + 1)) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0257, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0258, code lost:
    
        r5 = (X.C1697720uAh) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x025a, code lost:
    
        if (r5 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x025c, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("checkInsertAd, index-1 record, remain to ad: ");
        r1.append(r5.LIZIZ);
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdUtil", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0273, code lost:
    
        if (r5.LIZIZ > 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0277, code lost:
    
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdUtil", "checkInsertAd, target pos no record, init record");
        r7.add(new X.C1697720uAh(r9, com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp.LIZIZ().LIZ() - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0137, code lost:
    
        if (r6 >= r0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0144, code lost:
    
        if (r1 != null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0152, code lost:
    
        if (r0.nextItemEpisode > 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0155, code lost:
    
        r0 = LJLJL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0159, code lost:
    
        if (r0 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015b, code lost:
    
        r0 = r0.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0167, code lost:
    
        if (X.C1692520u2J.LIZIZ.LJ(LJLIL(r0)) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0169, code lost:
    
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdComponent", "onCurrentPageDataChange() --> next episode is not paid, return");
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x016e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0175, code lost:
    
        if (com.ss.android.ugc.aweme.exp.PlayletContinueInsertAdStrategyExp.LIZ() == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0177, code lost:
    
        r17.z = true;
        ((java.util.ArrayList) r17.u).addAll(((X.C793702we) com.ss.android.ugc.aweme.exp.PlayletContinueInsertAdStrategyExp.LIZIZ.getValue()).LIZIZ());
        kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sort(r17.u);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("onCurrentPageDataChange() --> targetProgressList: ");
        r1.append(r17.u);
        com.bytedance.android.ug.Log.i("PlayletFeedInsertAdComponent", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a7, code lost:
    
        r1 = getEventType();
        r9 = LJJLIL();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "eventType");
     */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent.LJIIIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(DebugInsertAdEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = getFragment();
        if (fragment != null && fragment.isResumed()) {
            LJZ("debug");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1697750uAk event) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1697370uA8 c1697370uA8LJL = LJL();
        if (c1697370uA8LJL != null) {
            c1697370uA8LJL.e = "dislike";
        }
        C1697370uA8 c1697370uA8LJL2 = LJL();
        if (c1697370uA8LJL2 != null && (mutableLiveData2 = c1697370uA8LJL2.d) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        C1697370uA8 c1697370uA8LJL3 = LJL();
        if (c1697370uA8LJL3 != null && (mutableLiveData = c1697370uA8LJL3.a) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public final Aweme LJLIL(SeriesFlowVM seriesFlowVM) {
        Aweme currentAweme;
        Integer numGl1;
        long j;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        if (seriesFlowVM == null || (currentAweme = getCurrentAweme()) == null) {
            return null;
        }
        if (currentAweme.isSeriesContinueAdAweme() && (currentAweme = C1697690uAe.LIZIZ(currentAweme)) == null) {
            return null;
        }
        SeriesPlayDetailInfo seriesPlayDetailInfo = currentAweme.seriesPlayInfo;
        if (seriesPlayDetailInfo == null) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null && (seriesStructV2 = currentAweme2.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                j = seriesStatsStruct.currentEpisode;
            } else {
                j = Long.MAX_VALUE;
            }
            Integer numGl12 = seriesFlowVM.Gl1(j);
            if (numGl12 == null) {
                return null;
            }
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(seriesFlowVM.nl1(), Math.abs(numGl12.intValue() + 1));
        }
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo;
        if (seriesOutflowContinuePlayInfo == null || (numGl1 = seriesFlowVM.Gl1(seriesOutflowContinuePlayInfo.nextItemEpisode)) == null) {
            return null;
        }
        return (Aweme) CollectionsKt___CollectionsKt.getOrNull(seriesFlowVM.nl1(), Math.abs(numGl1.intValue()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0uAc] */
    public PlayletFeedInsertAdComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(770));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(771));
        this.l = LazyKt__LazyJVMKt.lazy((PlayletFeedInsertAdComponent$rit$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$rit$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 40138;
                }
                return (Integer) callScope.getCallResult().value;
            }
        });
        this.f11621m = new C1697740uAj();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 916));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 915));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 914));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(765));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(710));
        this.f11622t = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 654));
        this.u = new ArrayList();
        this.v = 1.0f;
        this.B = new FeedPlayContextObserver() { // from class: X.0uAc
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.N0;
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
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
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
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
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
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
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
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                float fLIZJ;
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                PlayletFeedInsertAdComponent playletFeedInsertAdComponent = this.a;
                if (feedSpeedChangedParam != null) {
                    fLIZJ = feedSpeedChangedParam.LIZJ();
                } else {
                    fLIZJ = 1.0f;
                }
                playletFeedInsertAdComponent.v = fLIZJ;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                C1695010u6K c1695010u6KLJLJL;
                SeriesFlowVM seriesFlowVM;
                float duration;
                float f;
                float fLJFF;
                int i;
                Video video;
                LifecycleCoroutineScope lifecycleScope;
                SeriesFlowVM seriesFlowVM2;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                Aweme currentAweme = this.a.getCurrentAweme();
                if (currentAweme != null && currentAweme.isSeriesAweme()) {
                    PlayletFeedInsertAdComponent playletFeedInsertAdComponent = this.a;
                    if (playletFeedInsertAdComponent.z && (c1695010u6KLJLJL = playletFeedInsertAdComponent.LJLJL()) != null && (seriesFlowVM = c1695010u6KLJLJL.a) != null && seriesFlowVM.Ml1(currentAweme)) {
                        if (PlayletContinueInsertAdStrategyExp.LIZ()) {
                            if (!((ArrayList) this.a.u).isEmpty()) {
                                Job job = this.a.w;
                                if (job != null && job.isActive()) {
                                    return;
                                }
                                C1695010u6K c1695010u6KLJLJL2 = this.a.LJLJL();
                                Job jobLaunch$default = null;
                                if (c1695010u6KLJLJL2 != null && (seriesFlowVM2 = c1695010u6KLJLJL2.a) != null && seriesFlowVM2.K != null) {
                                    return;
                                }
                                ArrayList arrayList = (ArrayList) this.a.u;
                                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                                while (listIterator.hasPrevious()) {
                                    if (((Number) listIterator.previous()).intValue() < ((int) param.LJFF())) {
                                        int iNextIndex = listIterator.nextIndex();
                                        if (iNextIndex < 0 || iNextIndex >= ((ArrayList) this.a.u).size()) {
                                            return;
                                        }
                                        int iIntValue = ((Number) ((ArrayList) this.a.u).get(iNextIndex)).intValue();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onPlayProgressChanged() --> on target progress: ");
                                        sb.append(iIntValue);
                                        Log.i("PlayletFeedInsertAdComponent", StringBuilderCache.release(sb));
                                        ((ArrayList) this.a.u).subList(0, iNextIndex + 1).clear();
                                        PlayletFeedInsertAdComponent playletFeedInsertAdComponent2 = this.a;
                                        Job job2 = playletFeedInsertAdComponent2.w;
                                        if (job2 != null && job2.isActive()) {
                                            Log.i("PlayletFeedInsertAdComponent", "startInsertProgress() --> current video has a job, return");
                                            return;
                                        }
                                        Fragment fragment = playletFeedInsertAdComponent2.getFragment();
                                        if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                                            jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new PlayletFeedInsertAdComponent$startInsertProgress$1(playletFeedInsertAdComponent2, iIntValue, currentAweme, null), 3, null);
                                        }
                                        playletFeedInsertAdComponent2.w = jobLaunch$default;
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        Aweme currentAweme2 = this.a.getCurrentAweme();
                        if (currentAweme2 != null && (video = currentAweme2.getVideo()) != null) {
                            duration = video.getDuration();
                            f = 1;
                            fLJFF = param.LJFF();
                        } else {
                            duration = feedContext.feedPlayerContext().LJIIJJI().getVideoInfoProvider().getDuration();
                            f = 1;
                            fLJFF = param.LJFF();
                        }
                        float f2 = duration * (f - (fLJFF / 100));
                        int iLIZLLL = PlayletFeedInsertAdExp.LIZIZ().LIZLLL() * 1000;
                        int iLIZJ = PlayletFeedInsertAdExp.LIZIZ().LIZJ() * 1000;
                        PlayletFeedInsertAdComponent playletFeedInsertAdComponent3 = this.a;
                        if (!playletFeedInsertAdComponent3.A && iLIZLLL <= (i = (int) f2) && i <= iLIZJ) {
                            playletFeedInsertAdComponent3.A = true;
                            playletFeedInsertAdComponent3.LJZ("fix_interval");
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public final void LJZ(String adSource) {
        Intrinsics.checkNotNullParameter(adSource, "adSource");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        String strLJJJIL = C1695730u7U.LJJJIL(currentAweme);
        if (strLJJJIL.length() > 0) {
            Disposable disposableSubscribe = null;
            if (1 != 0) {
                if (LJL() != null) {
                    String scene = LJLJJLL();
                    String strLJLJI = LJLJI();
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    PlayletFeedInsertAdApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletFeedInsertAdApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    Observable<PlayletResponse> observableObserveOn = ((PlayletFeedInsertAdApi) objCreate).getPlayletAd(strLJJJIL, scene, strLJLJI).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS158S1100000_33(this, adSource, 6), 73), new AConsumerS120S0100000_33((Function1) new ALambdaS897S0100000_13(this, 606), 73));
                }
                this.y = disposableSubscribe;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Long lValueOf;
        LifecycleCoroutineScope lifecycleScope;
        Aweme currentAweme;
        Aweme currentAweme2;
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo;
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo2;
        super.onPageSelected(i);
        if (((Boolean) PlayletFeedInsertAdBtnFixExp.LIZ.getValue()).booleanValue() && PlayletBtnEnableExp.LIZ() && (currentAweme = getCurrentAweme()) != null && currentAweme.isSeriesAweme() && (currentAweme2 = getCurrentAweme()) != null && (feedAdForcePlayletExtraInfo = currentAweme2.getFeedAdForcePlayletExtraInfo()) != null && feedAdForcePlayletExtraInfo.getNeedCompensateVHSelected()) {
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if (currentViewHolderP != null) {
                currentViewHolderP.onViewHolderSelected(i);
            }
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null && (feedAdForcePlayletExtraInfo2 = currentAweme3.getFeedAdForcePlayletExtraInfo()) != null) {
                feedAdForcePlayletExtraInfo2.setNeedCompensateVHSelected(false);
            }
        }
        if (((Boolean) PlayletContinueInsertAdInteractExp.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryDeletePrevAdIfNeed() --> currentIndex: ");
            sb.append(LJJLIL());
            sb.append(", currentEpisodeRank: ");
            Aweme currentAweme4 = getCurrentAweme();
            if (currentAweme4 != null) {
                lValueOf = Long.valueOf(currentAweme4.getSeriesCurrentEpisode());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            Log.i("PlayletFeedInsertAdComponent", StringBuilderCache.release(sb));
            Fragment fragment = getFragment();
            if (fragment == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1(this, null), 2, null);
        }
    }

    public final void LJLLLL(String str, String str2) {
        IEntertainmentDebugUIService iEntertainmentDebugUIService;
        if (PlayletContinueInsertAdStrategyExp.LIZ()) {
            PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
            boolean zLJLL = LJLL();
            String eventType = getEventType();
            Aweme currentAweme = getCurrentAweme();
            playletInsertAdUnionHelper.getClass();
            PlayletInsertAdUnionHelper.LIZIZ(currentAweme, eventType, zLJLL, str2);
        }
        if (Intrinsics.areEqual(str, "debug") && (iEntertainmentDebugUIService = (IEntertainmentDebugUIService) this.r.getValue()) != null) {
            iEntertainmentDebugUIService.updateMockInsertResult(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLLJ(com.ss.android.ugc.aweme.feed.model.Aweme r14, kotlin.coroutines.Continuation<? super X.C1697780uAn> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$predictInsert$1
            if (r0 == 0) goto L65
            r3 = r15
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$predictInsert$1 r3 = (com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$predictInsert$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 1
            if (r0 == 0) goto L30
            if (r0 != r2) goto L6b
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L2f
        L24:
            X.0uAn r1 = new X.0uAn
            java.lang.String r4 = "feipan"
            r5 = 0
            r2 = -1
            r6 = 1
            r3 = r2
            r1.<init>(r2, r3, r4, r5, r6)
        L2f:
            return r1
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy r0 = r13.q
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.smart.IPlayletInsertAdPredictService r1 = (com.ss.android.ugc.aweme.smart.IPlayletInsertAdPredictService) r1
            if (r1 == 0) goto L24
            X.12nK r5 = new X.12nK
            float r6 = r13.v
            r7 = 0
            com.ss.android.ugc.aweme.feed.model.Aweme[] r0 = new com.ss.android.ugc.aweme.feed.model.Aweme[r2]
            r0[r7] = r14
            java.util.List r8 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r9 = r13.getEventType()
            java.lang.String r10 = r13.LJLJI()
            if (r10 != 0) goto L56
            java.lang.String r10 = ""
        L56:
            r11 = 0
            r12 = 32
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r3.label = r2
            java.lang.Object r1 = r1.LIZ(r5, r3)
            if (r1 != r4) goto L22
            return r4
        L65:
            com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$predictInsert$1 r3 = new com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$predictInsert$1
            r3.<init>(r13, r15)
            goto L12
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent.LJLLJ(com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Aweme> mutableLiveData3;
        if (LJJZ()) {
            Log.i("PlayletFeedInsertAdComponent", "onViewCreated() --> free watch, return");
            return;
        }
        Map<String, C1697700uAf> map = C1697690uAe.LIZ;
        String eventType = getEventType();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1697690uAe.LIZ.put(eventType, new C1697700uAf(new LinkedHashMap()));
        Fragment fragment = getFragment();
        if (fragment != null) {
            this.a.feedPlayerContext().observer(fragment, this.B);
            C1697370uA8 c1697370uA8LJL = LJL();
            if (c1697370uA8LJL != null && (mutableLiveData3 = c1697370uA8LJL.b) != null) {
                mutableLiveData3.observe(fragment, new C03FK(new ALambdaS897S0100000_13(this, 605)));
            }
            if (((Boolean) PlayletContinueInsertAdInteractExp.LIZ.getValue()).booleanValue()) {
                C1697370uA8 c1697370uA8LJL2 = LJL();
                if (c1697370uA8LJL2 != null && (mutableLiveData2 = c1697370uA8LJL2.c) != null) {
                    mutableLiveData2.observe(fragment, new C03FK(new ALambdaS917S0100000_33(this, 549)));
                }
                C1697370uA8 c1697370uA8LJL3 = LJL();
                if (c1697370uA8LJL3 != null && (mutableLiveData = c1697370uA8LJL3.d) != null) {
                    mutableLiveData.observe(fragment, new C03FK(new ALambdaS917S0100000_33(this, 550)));
                }
                if (((Boolean) PlayletFeedInsertAdGuideExp.LIZ.getValue()).booleanValue()) {
                    this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playlet_feed_insert_ad_guide_shown", 1).getBoolean("has_guide_shown", false);
                }
            }
        }
    }

    public final void LJLLI(Aweme aweme, String str) {
        SeriesFlowVM seriesFlowVM;
        String aid;
        Long lValueOf;
        IEntertainmentDebugUIService iEntertainmentDebugUIService;
        String str2;
        SeriesFlowVM seriesFlowVM2;
        List<Aweme> list;
        SeriesFlowVM seriesFlowVM3;
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo;
        String str3;
        if (PlayletContinueInsertAdStrategyExp.LIZ()) {
            PlayletInsertAdUnionHelper playletInsertAdUnionHelper = PlayletInsertAdUnionHelper.LIZ;
            boolean zLJLL = LJLL();
            String eventType = getEventType();
            Aweme currentAweme = getCurrentAweme();
            playletInsertAdUnionHelper.getClass();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (zLJLL) {
                str3 = "playlet_adinsert_insert_start";
            } else {
                str3 = "playlet_insert_frisbee_start";
            }
            C1697090u9g.LJIILJJIL(eventType, str3, MapsKt__MapsKt.emptyMap(), currentAweme, null);
        }
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 == null) {
            Log.i("PlayletFeedInsertAdComponent", "insertAd() --> current aweme is null, return");
            LJLLLL(str, "current_aweme_is_null");
            return;
        }
        String seriesId = currentAweme2.getSeriesId();
        Intrinsics.checkNotNull(seriesId);
        if (seriesId.length() > 0) {
            String aid2 = null;
            if (1 != 0) {
                List<BottomBarInfo> list2 = aweme.commonBarInfo;
                if (list2 == null || list2.isEmpty()) {
                    aweme.commonBarInfo = currentAweme2.commonBarInfo;
                }
                C1695010u6K c1695010u6KLJLJL = LJLJL();
                if (c1695010u6KLJLJL != null) {
                    seriesFlowVM = c1695010u6KLJLJL.a;
                } else {
                    seriesFlowVM = null;
                }
                Aweme awemeLJLIL = LJLIL(seriesFlowVM);
                FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = new FeedAdPlayletExtraInfo(null, null, null, null, null);
                feedAdPlayletExtraInfo.setSeriesId(seriesId);
                feedAdPlayletExtraInfo.setPrevAid(currentAweme2.getAid());
                if (awemeLJLIL != null) {
                    aid = awemeLJLIL.getAid();
                } else {
                    aid = null;
                }
                feedAdPlayletExtraInfo.setNextAid(aid);
                feedAdPlayletExtraInfo.setPrevEpisodeRank(Long.valueOf(currentAweme2.getSeriesCurrentEpisode()));
                SeriesPlayDetailInfo seriesPlayDetailInfo = currentAweme2.seriesPlayInfo;
                if (seriesPlayDetailInfo != null && (seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo) != null) {
                    lValueOf = Long.valueOf(seriesOutflowContinuePlayInfo.nextItemEpisode);
                } else {
                    lValueOf = null;
                }
                feedAdPlayletExtraInfo.setNextEpisodeRank(lValueOf);
                aweme.setFeedAdPlayletExtraInfo(feedAdPlayletExtraInfo);
                AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
                if (adPlayletExtraInfo == null) {
                    adPlayletExtraInfo = new AdPlayletExtraInfo(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
                }
                adPlayletExtraInfo.setCeAdSource(str);
                aweme.setAdPlayletExtraInfo(adPlayletExtraInfo);
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    aid2 = currentAweme3.getAid();
                }
                if (!Intrinsics.areEqual(aid2, currentAweme2.getAid())) {
                    Log.i("PlayletFeedInsertAdComponent", "insertAd() --> currentAweme?.aid != aweme.aid, return");
                    LJLLLL(str, "currentAweme?.aid != aweme.aid");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertAd() --> insert ad aweme: ");
                sb.append(aweme.getAid());
                sb.append(", ");
                sb.append(aweme.getDesc());
                Log.i("PlayletFeedInsertAdComponent", StringBuilderCache.release(sb));
                C1695010u6K c1695010u6KLJLJL2 = LJLJL();
                if (c1695010u6KLJLJL2 != null && (seriesFlowVM3 = c1695010u6KLJLJL2.a) != null) {
                    seriesFlowVM3.K = aweme;
                }
                this.z = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long seriesCurrentEpisode = currentAweme2.getSeriesCurrentEpisode();
                C1695010u6K c1695010u6KLJLJL3 = LJLJL();
                if (c1695010u6KLJLJL3 != null && (seriesFlowVM2 = c1695010u6KLJLJL3.a) != null && (list = seriesFlowVM2.f11640J) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Aweme aweme2 = (Aweme) it.next();
                        AdPlayletExtraInfo adPlayletExtraInfo2 = aweme2.getAdPlayletExtraInfo();
                        if (adPlayletExtraInfo2 == null) {
                            adPlayletExtraInfo2 = new AdPlayletExtraInfo(-1, -1, -1L, -1L, -1L, -1L, 0L, false, "", 0L, 0L);
                        }
                        adPlayletExtraInfo2.setLastContinueAdRequestTime(jCurrentTimeMillis);
                        adPlayletExtraInfo2.setLastContinueAdRequestIndex(seriesCurrentEpisode);
                        aweme2.setAdPlayletExtraInfo(adPlayletExtraInfo2);
                    }
                }
                if (PlayletContinueInsertAdStrategyExp.LIZ()) {
                    PlayletInsertAdUnionHelper playletInsertAdUnionHelper2 = PlayletInsertAdUnionHelper.LIZ;
                    boolean zLJLL2 = LJLL();
                    String eventType2 = getEventType();
                    Aweme currentAweme4 = getCurrentAweme();
                    playletInsertAdUnionHelper2.getClass();
                    Intrinsics.checkNotNullParameter(eventType2, "eventType");
                    if (zLJLL2) {
                        str2 = "playlet_adinsert_insert_success";
                    } else {
                        str2 = "playlet_insert_frisbee_success";
                    }
                    C1697090u9g.LJIILJJIL(eventType2, str2, MapsKt__MapsKt.emptyMap(), currentAweme4, null);
                }
                if (Intrinsics.areEqual(str, "debug") && (iEntertainmentDebugUIService = (IEntertainmentDebugUIService) this.r.getValue()) != null) {
                    iEntertainmentDebugUIService.updateMockInsertResult("插入成功！");
                    return;
                }
                return;
            }
        }
        Log.i("PlayletFeedInsertAdComponent", "insertAd() --> series id is empty, return");
        LJLLLL(str, "series_id_is_empty");
    }
}
