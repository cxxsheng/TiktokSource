package com.ss.android.ugc.aweme.search.visualsearch.container.card.factory;

import X.AbstractC878530YRs;
import X.C0YI6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowVideoMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.aweme.DcmInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile VideoCardFactory LIZJ;
    public final String LIZIZ = "6324736";

    public static VideoCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (VideoCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new VideoCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0YI6<SearchMixFeed>(parent, cachalotContext) { // from class: X.0Y5a
            public final VisualSearchViewModel g;
            public final Fragment h;
            public final C872640Y5b i;
            public final C1074360dxH j;
            public final C08LN k;
            public final String l;

            /* renamed from: m, reason: collision with root package name */
            public final C870530Xyi f2499m;
            public final C08LN n;
            public final /* synthetic */ CachalotContext o;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() {
                return this.n;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onViewRecycled() {
                super.onViewRecycled();
                C870530Xyi c870530Xyi = this.f2499m;
                if ((c870530Xyi instanceof C870530Xyi) && c870530Xyi != null) {
                    c870530Xyi.m2();
                    c870530Xyi.r.clear();
                }
            }

            @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onAttachedToWindow() {
                DcmInfo dcmInfo;
                String str2;
                super.onAttachedToWindow();
                C870530Xyi c870530Xyi = this.f2499m;
                String aid = null;
                if ((c870530Xyi instanceof C870530Xyi) && c870530Xyi != null) {
                    ItemMobParam itemMobParamLJJJIL = c870530Xyi.LJJJIL();
                    String str3 = itemMobParamLJJJIL.LJIILLIIL;
                    SearchResultShowVideoMobEvent searchResultShowVideoMobEvent = new SearchResultShowVideoMobEvent(c870530Xyi.p, itemMobParamLJJJIL);
                    searchResultShowVideoMobEvent.LJLIL(SearchAdDataService.LJI().getAdExtraData(C16EO.LIZIZ(c870530Xyi.p)));
                    searchResultShowVideoMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                    searchResultShowVideoMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                    searchResultShowVideoMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                    searchResultShowVideoMobEvent.LJJLIIIJL(str3);
                    searchResultShowVideoMobEvent.LJJIFFI(C16EO.LIZJ(c870530Xyi.p));
                    searchResultShowVideoMobEvent.LJJIJIL(C16EO.LIZIZ(c870530Xyi.p));
                    searchResultShowVideoMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                    searchResultShowVideoMobEvent.LJJIIZI("dual");
                    searchResultShowVideoMobEvent.LJJIIJZLJL(EventTrackingUtils.getBtmMobParam("c04001.d0", c870530Xyi.itemView));
                    Aweme aweme = c870530Xyi.p;
                    if (aweme != null) {
                        dcmInfo = aweme.getDcmInfo();
                    } else {
                        dcmInfo = null;
                    }
                    searchResultShowVideoMobEvent.LJJIJ(dcmInfo, false);
                    if (c870530Xyi.f) {
                        str2 = itemMobParamLJJJIL.LJJLIIIJL;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null && str2.length() != 0) {
                        try {
                            searchResultShowVideoMobEvent.LJIL((Map) JsonParseUtils.LIZJ(str2, Map.class), false);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mob.bas155", "atra5p", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    String strLIZJ = C874000YAh.LIZJ(c870530Xyi.p);
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    searchResultShowVideoMobEvent.LJ("mix_pic_type", strLIZJ, c8398039t);
                    searchResultShowVideoMobEvent.LJ("is_jump", C405220Fnx.LIZJ(c870530Xyi.p), c8398039t);
                    Aweme aweme2 = c870530Xyi.p;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    searchResultShowVideoMobEvent.LJ("search_result_id", aid, c8398039t);
                    searchResultShowVideoMobEvent.post();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                FragmentActivity fragmentActivity;
                FragmentActivity fragmentActivity2;
                String scanType;
                NextLiveData<VisualSearchParams> nextLiveDataAl1;
                VisualSearchParams value;
                NextLiveData<VisualSearchParams> nextLiveDataAl12;
                VisualSearchParams value2;
                super(cachalotContext);
                this.o = cachalotContext;
                Context context = parent.getContext();
                String enterFromSecond = null;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                VisualSearchViewModel visualSearchViewModelLIZ = C1194790h5W.LIZ(fragmentActivity);
                this.g = visualSearchViewModelLIZ;
                Context context2 = parent.getContext();
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) context2;
                } else {
                    fragmentActivity2 = null;
                }
                C837900WnB.LIZ(fragmentActivity2);
                Object objLIZLLL = getContext().LIZLLL(Fragment.class);
                Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                Fragment fragment = (Fragment) objLIZLLL;
                this.h = fragment;
                this.i = new C872640Y5b();
                C1074360dxH c1074360dxH = new C1074360dxH("general_search_scan", -1);
                this.j = c1074360dxH;
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C08LN c08ln = new C08LN(context3);
                this.k = c08ln;
                if (visualSearchViewModelLIZ != null && (nextLiveDataAl12 = visualSearchViewModelLIZ.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
                    scanType = value2.getScanType();
                } else {
                    scanType = null;
                }
                String str2 = Intrinsics.areEqual(scanType, "question") ? "search_question_scan" : "general_search_scan";
                this.l = str2;
                int i = C870530Xyi.v;
                if (visualSearchViewModelLIZ != null && (nextLiveDataAl1 = visualSearchViewModelLIZ.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                    enterFromSecond = value.getEnterFromSecond();
                }
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                new QUIManager().setFragment(fragment);
                this.f2499m = new C870530Xyi(c08ln, fragment, c1074360dxH, str2, enterFromSecond);
                this.n = c08ln;
            }

            /* JADX WARN: Removed duplicated region for block: B:62:0x014a  */
            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindData(java.lang.Object r8, org.json.JSONObject r9) {
                /*
                    Method dump skipped, instructions count: 425
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C872630Y5a.onBindData(java.lang.Object, org.json.JSONObject):void");
            }
        };
    }
}
