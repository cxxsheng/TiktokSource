package com.ss.android.ugc.aweme.playlet.tab;

import X.C1008830cFa;
import X.C1009230cGE;
import X.C1297240jkl;
import X.C1297660jlR;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC1659530tB6;
import X.InterfaceC933910aIk;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletTabPageExtensionsFactory implements FullFeedExtensionsFactory {
    public final SharedPrefHelper a;
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>(Boolean.FALSE);
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public PlayletXTabSkyLightView g;
    public InterfaceC1659530tB6 h;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "homepage_playlet_stream";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        return new FeedDataPresenterProvider() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabPageExtensionsFactory$getDataFetcher$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJ(FeedItemList feedItemList, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJIILJJIL(FeedItemList feedItemList) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJJIII(C1008830cFa request) {
                Intrinsics.checkNotNullParameter(request, "request");
                request.LIZJ = "/aweme/v1/series/aweme/feed/";
                request.LIZLLL.put("count", "12");
                request.LJFF.putLong("start_request_time", System.currentTimeMillis());
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
                PlayletTabRequestType playletTabRequestType;
                Intrinsics.checkNotNullParameter(request, "request");
                PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
                PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
                boolean z = playletTabPageExtensionsFactory.d;
                if (playletTabPageExtensionsFactory.f) {
                    playletTabRequestType = PlayletTabRequestType.INIT;
                } else if (request.LIZIZ() == 1) {
                    playletTabRequestType = PlayletTabRequestType.REFRESH;
                } else {
                    playletTabRequestType = PlayletTabRequestType.NORMAL;
                }
                Observable<FeedItemList> observableLIZ = PlayletTabDataPreload.LIZ(z, request, "PlayletTabPage", playletTabRequestType);
                this.a.f = false;
                return observableLIZ;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJFF(FeedItemList feedItemList) {
                List<Aweme> items;
                String str;
                if (this.a.d) {
                    if (feedItemList != null) {
                        items = feedItemList.getItems();
                    } else {
                        items = null;
                    }
                    if (!CollectionUtils.isEmpty(items)) {
                        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (c1297660jlRLIZIZ.LJIIIIZZ == 0) {
                            c1297660jlRLIZIZ.LJIIIIZZ = jCurrentTimeMillis;
                        }
                        this.a.LJJIIJ();
                        PlayletTabPageExtensionsFactory playletTabPageExtensionsFactory = this.a;
                        boolean z = false;
                        playletTabPageExtensionsFactory.d = false;
                        MutableLiveData<Boolean> mutableLiveData = playletTabPageExtensionsFactory.c;
                        if (mutableLiveData != null) {
                            mutableLiveData.postValue(Boolean.TRUE);
                        }
                        if (System.currentTimeMillis() <= PlayletTabDataPreload.LIZLLL) {
                            z = true;
                        }
                        int playletTabCacheDuration = PlayletTabColdStartFetchExp.LIZ().getPlayletTabCacheDuration();
                        int playletTabRequestDelay = PlayletTabColdStartFetchExp.LIZ().getPlayletTabRequestDelay();
                        HashMap map = new HashMap();
                        map.put("enter_from", "homepage_playlet_stream");
                        if (z) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        map.put("is_cache", str);
                        map.put("cache_duration", String.valueOf(playletTabCacheDuration));
                        map.put("delay_duration", String.valueOf(playletTabRequestDelay));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_tab_has_cache_data", map, "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "monitorPlayletTabFeedCacheDataStatus", "(Ljava/lang/String;ZII)V", "0");
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return new PlayletTabPageExtensionsFactory$getSkyViewProvider$1(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new FeedMobDataContributor() { // from class: com.ss.android.ugc.aweme.playlet.tab.PlayletTabPageExtensionsFactory$getMobDataContributor$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final String getEventType() {
                return "homepage_playlet_stream";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final int getPageType() {
                return 79;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new InterfaceC1009080cFz() { // from class: X.1B1M
            @Override // X.InterfaceC1009080cFz, X.InterfaceC994470bsQ
            public final String getChannelName() {
                return "playlet";
            }

            @Override // X.InterfaceC994470bsQ
            public final /* synthetic */ boolean isDarkMode() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final boolean l3() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final void s(String str, String str2) {
            }
        };
    }

    public final Map<String, String> LJJIIJZLJL() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "homepage_playlet_stream"));
        mapMutableMapOf.putAll(PlayletTabLogger.LIZ());
        return mapMutableMapOf;
    }

    public final void LJJIIJ() {
        Boolean value;
        Boolean value2;
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LIZJ;
        if (mutableLiveData != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && this.d) {
            PlayletXTabSkyLightView playletXTabSkyLightView = this.g;
            if (playletXTabSkyLightView != null) {
                Map<String, String> mapLJJIIJZLJL = LJJIIJZLJL();
                if (mutableLiveData != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                MutableLiveData<Boolean> mutableLiveData2 = PlayletTabLogger.LJ;
                if (mutableLiveData2 != null) {
                    value2 = mutableLiveData2.getValue();
                } else {
                    value2 = null;
                }
                playletXTabSkyLightView.LJ(mapLJJIIJZLJL, value, value2, null);
            }
            new LinkedHashMap();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }

    public PlayletTabPageExtensionsFactory(SharedPrefHelper sharedPrefHelper) {
        this.a = sharedPrefHelper;
    }
}
