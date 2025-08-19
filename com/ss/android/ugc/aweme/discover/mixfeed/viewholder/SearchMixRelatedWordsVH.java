package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C0Y1F;
import X.C0Z8X;
import X.C1168140gOX;
import X.C1169910gRO;
import X.C1192970h2a;
import X.C2146908Mm;
import X.C860170Xi0;
import X.C864730XpM;
import X.C869760XxT;
import X.C869770XxU;
import X.C869910Xxi;
import X.C885030Yh0;
import X.C885050Yh2;
import X.C885060Yh3;
import X.C887370Ykm;
import X.C888840Yn9;
import X.C893090Yu0;
import X.C893100Yu1;
import X.C938603ev;
import X.ViewTreeObserverOnDrawListenerC892550Yt8;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH;
import com.ss.android.ugc.aweme.discover.mob.SearchMaskVmParams;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.RsExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.utils.RsItemHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.search.SearchMaskMobParams;
import com.ss.android.ugc.aweme.search.abtest.experiment.ColorConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRSStyleExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRecomFeedbackExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.widget.BorderLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchMixRelatedWordsVH extends AbsSearchViewHolder {
    public static final /* synthetic */ int C = 0;
    public final String A;
    public final int B;
    public RecommendWordMob h;
    public SearchResultParam i;
    public final DmtTextView j;
    public final RecyclerView k;
    public C885030Yh0 l;

    /* renamed from: m, reason: collision with root package name */
    public final BorderLayout f9454m;
    public SearchMixRelatedWordsVH$setUpLayoutManager$1 n;
    public final LinearLayout o;
    public Boolean p;
    public boolean q;
    public final LinearLayout r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public SearchMixFeed f9455t;
    public boolean u;
    public final Lazy v;
    public final ViewTreeObserverOnDrawListenerC892550Yt8 w;
    public final Lazy x;
    public final Lazy y;
    public final String z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH$setUpLayoutManager$1] */
    public final void w2() {
        final Context context;
        if (this.n == null) {
            RecyclerView recyclerView = this.k;
            if (recyclerView != null) {
                context = recyclerView.getContext();
            } else {
                context = null;
            }
            ?? r1 = new GridLayoutManager(context) { // from class: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH$setUpLayoutManager$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            };
            r1.setOrientation(1);
            this.n = r1;
            RecyclerView recyclerView2 = this.k;
            if (recyclerView2 != 0) {
                recyclerView2.setLayoutManager(r1);
            }
        }
    }

    public final boolean t2() {
        SearchCardUiInfo searchCardUiInfo;
        SearchCardUiInfo searchCardUiInfo2;
        if (SearchMultiColumnOptV1.LIZ()) {
            SearchMixFeed searchMixFeed = this.f9455t;
            if (searchMixFeed != null) {
                searchCardUiInfo2 = searchMixFeed.uiInfo;
            } else {
                searchCardUiInfo2 = null;
            }
            return C0Y1F.LIZIZ(searchCardUiInfo2);
        }
        SearchMixFeed searchMixFeed2 = this.f9455t;
        if (searchMixFeed2 == null || (searchCardUiInfo = searchMixFeed2.uiInfo) == null || searchCardUiInfo.isWaterfallLayout() != 1) {
            return false;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (((MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context).get(MultiColumnViewModel.class)).al1() != 2) {
            return false;
        }
        return true;
    }

    public final void v2() {
        boolean z;
        boolean z2 = true;
        if (this.l == null) {
            this.l = new C885030Yh0(LJJJIL());
            RecyclerView recyclerView = this.k;
            if (recyclerView != null) {
                C888840Yn9 c888840Yn9 = new C888840Yn9();
                c888840Yn9.setMaxRecycledViews(1, 8);
                recyclerView.setRecycledViewPool(c888840Yn9);
            }
            RecyclerView recyclerView2 = this.k;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.l);
            }
        }
        RecyclerView recyclerView3 = this.k;
        if (recyclerView3 != null) {
            RecyclerView.ViewHolder recycledView = recyclerView3.getRecycledViewPool().getRecycledView(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createVhTask: holderPool = ");
            if (recycledView == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            if (recycledView == null) {
                int i = 0;
                do {
                    C885030Yh0 c885030Yh0 = this.l;
                    if (c885030Yh0 != null) {
                        recycledView = c885030Yh0.createViewHolder(recyclerView3, 1);
                    } else {
                        recycledView = null;
                    }
                    recyclerView3.getRecycledViewPool().putRecycledView(recycledView);
                    i++;
                } while (i < 8);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createVhTask: holderPool = ");
            if (recycledView != null) {
                z2 = false;
            }
            sb2.append(z2);
            StringBuilderCache.release(sb2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        C885030Yh0 c885030Yh0 = this.l;
        if (c885030Yh0 != null) {
            c885030Yh0.a = param;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) throws JSONException {
        SearchEnterParam searchEnterParam;
        LinearLayout linearLayout;
        String enterSearchFrom;
        String keyword;
        SearchEnterParam searchEnterParam2;
        SearchEnterParam searchEnterParam3;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C1192970h2a.LIZ(this.itemView, new Runnable() { // from class: X.0Ygp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String hideWords;
                List<RelatedSearchWordItem> relatedWordList;
                String id;
                String relatedWord;
                String queryId;
                String enterGroupId;
                SearchEnterParam searchEnterParam4;
                Word word;
                final List<String> hideRelatedWords;
                String maskType;
                final TrendingShowMaskedMobEvent trendingShowMaskedMobEvent;
                List<RelatedSearchWordItem> relatedWordList2;
                String id2;
                String queryId2;
                String enterGroupId2;
                String maskType2;
                String imprExtra;
                Data data;
                RsExtraInfo rsExtraInfo;
                Data data2;
                RsExtraInfo rsExtraInfo2;
                SearchEnterParam searchEnterParam5;
                Set mutableSet;
                String maskType3;
                String groupId;
                String imprExtra2;
                Data data3;
                RsExtraInfo rsExtraInfo3;
                SearchMaskVmParams searchMaskVmParams;
                Data data4;
                RsExtraInfo rsExtraInfo4;
                String maskType4;
                String imprExtra3;
                Data data5;
                RsExtraInfo rsExtraInfo5;
                Data data6;
                RsExtraInfo rsExtraInfo6;
                Data data7;
                RsExtraInfo rsExtraInfo7;
                Data data8;
                RsExtraInfo rsExtraInfo8;
                Data data9;
                RsExtraInfo rsExtraInfo9;
                SearchMixRelatedWordsVH searchMixRelatedWordsVH = this.a;
                SearchMixFeed searchMixFeed = searchMixRelatedWordsVH.f9455t;
                if (searchMixFeed != null && (data9 = searchMixFeed.getData()) != null && (rsExtraInfo9 = data9.getRsExtraInfo()) != null) {
                    hideWords = rsExtraInfo9.getHideWords();
                } else {
                    hideWords = null;
                }
                int i = 0;
                if (Intrinsics.areEqual(hideWords, ProfileManager.VERSION)) {
                    SearchMixFeed searchMixFeed2 = searchMixRelatedWordsVH.f9455t;
                    if (searchMixFeed2 != null && (data8 = searchMixFeed2.getData()) != null && (rsExtraInfo8 = data8.getRsExtraInfo()) != null) {
                        hideRelatedWords = rsExtraInfo8.getHideRelatedWords();
                    } else {
                        hideRelatedWords = null;
                    }
                    SearchMixFeed searchMixFeed3 = searchMixRelatedWordsVH.f9455t;
                    if (searchMixFeed3 != null && (data7 = searchMixFeed3.getData()) != null && (rsExtraInfo7 = data7.getRsExtraInfo()) != null) {
                        maskType = rsExtraInfo7.getMaskType();
                    } else {
                        maskType = null;
                    }
                    if (SearchMaskMobParams.LJFF(maskType)) {
                        trendingShowMaskedMobEvent = new TrendingShowMaskedMobEvent();
                        SearchMixFeed searchMixFeed4 = searchMixRelatedWordsVH.f9455t;
                        if (searchMixFeed4 != null && (data6 = searchMixFeed4.getData()) != null && (rsExtraInfo6 = data6.getRsExtraInfo()) != null) {
                            maskType4 = rsExtraInfo6.getMaskType();
                        } else {
                            maskType4 = null;
                        }
                        trendingShowMaskedMobEvent.LJJI("mask_type", maskType4);
                        SearchMixFeed searchMixFeed5 = searchMixRelatedWordsVH.f9455t;
                        if (searchMixFeed5 != null && (data5 = searchMixFeed5.getData()) != null && (rsExtraInfo5 = data5.getRsExtraInfo()) != null) {
                            imprExtra3 = rsExtraInfo5.getImprExtra();
                        } else {
                            imprExtra3 = null;
                        }
                        trendingShowMaskedMobEvent.LJJI("impr_extra", imprExtra3);
                    } else {
                        trendingShowMaskedMobEvent = new TrendingShowMaskedMobEvent();
                    }
                    searchMixRelatedWordsVH.u2(trendingShowMaskedMobEvent, new Runnable() { // from class: X.0Ygq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            trendingShowMaskedMobEvent.LJJI("hide_related_words", FormatExtensionKtKt.toJSONString(hideRelatedWords));
                        }
                    });
                    String str = searchMixRelatedWordsVH.LJJJIL().LJIIL;
                    if (hideRelatedWords != null && (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(hideRelatedWords)) != null) {
                        SearchMixFeed searchMixFeed6 = searchMixRelatedWordsVH.f9455t;
                        if (searchMixFeed6 != null && (data4 = searchMixFeed6.getData()) != null && (rsExtraInfo4 = data4.getRsExtraInfo()) != null) {
                            maskType3 = rsExtraInfo4.getMaskType();
                        } else {
                            maskType3 = null;
                        }
                        if (SearchMaskMobParams.LJFF(maskType3)) {
                            if (SearchMaskMobConfig.LIZJ()) {
                                C0ZDW c0zdw = (C0ZDW) searchMixRelatedWordsVH.v.getValue();
                                if (c0zdw != null && (searchMaskVmParams = c0zdw.h) != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("masked_related_search", mutableSet);
                                    searchMaskVmParams.LIZ(str, linkedHashMap);
                                }
                            } else {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("masked_related_search", mutableSet);
                                SearchMaskMobParams.LJIIIZ(str, linkedHashMap2, false);
                            }
                            SearchMixFeed searchMixFeed7 = searchMixRelatedWordsVH.f9455t;
                            if (searchMixFeed7 != null && (data3 = searchMixFeed7.getData()) != null && (rsExtraInfo3 = data3.getRsExtraInfo()) != null) {
                                imprExtra2 = rsExtraInfo3.getImprExtra();
                            } else {
                                imprExtra2 = null;
                            }
                            SearchMaskMobParams.LJII(str, imprExtra2);
                        } else {
                            SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
                            if (searchEnterParamLLIIIILZ != null) {
                                groupId = searchEnterParamLLIIIILZ.getGroupId();
                            } else {
                                groupId = null;
                            }
                            SearchMaskMobParams.LJIIJ(new Pair(str, mutableSet), groupId);
                        }
                    }
                    SearchMixFeed searchMixFeed8 = searchMixRelatedWordsVH.f9455t;
                    if (searchMixFeed8 != null && (relatedWordList2 = searchMixFeed8.getRelatedWordList()) != null) {
                        for (Object obj : relatedWordList2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            RelatedSearchWordItem relatedSearchWordItem = (RelatedSearchWordItem) obj;
                            TrendingWordsShowMaskedMobEvent trendingWordsShowMaskedMobEvent = new TrendingWordsShowMaskedMobEvent();
                            trendingWordsShowMaskedMobEvent.LJJIIJ("a1128.b9768.c84946.d0");
                            trendingWordsShowMaskedMobEvent.LLIIL("related_search");
                            trendingWordsShowMaskedMobEvent.LJZI("general");
                            Word word2 = relatedSearchWordItem.getWord();
                            if (word2 != null) {
                                id2 = word2.getId();
                            } else {
                                id2 = null;
                            }
                            trendingWordsShowMaskedMobEvent.LJJIJIL(id2);
                            trendingWordsShowMaskedMobEvent.LJJLIIIJ(searchMixRelatedWordsVH.LJJJIL().LJIILJJIL);
                            trendingWordsShowMaskedMobEvent.LJJLIIJ(Integer.valueOf(searchMixRelatedWordsVH.LJJJIL().LJIIZILJ));
                            trendingWordsShowMaskedMobEvent.LJZ(searchMixRelatedWordsVH.LJJJIL().LJFF);
                            trendingWordsShowMaskedMobEvent.LJJLL(str);
                            trendingWordsShowMaskedMobEvent.LLIIIZ(relatedSearchWordItem.getRelatedWord());
                            trendingWordsShowMaskedMobEvent.LLIIJLIL(Integer.valueOf(i));
                            trendingWordsShowMaskedMobEvent.LJLJLJ();
                            trendingWordsShowMaskedMobEvent.LJJLIIIJL(searchMixRelatedWordsVH.LJJJIL().LJIILLIIL);
                            RecommendWordMob recommendWordMob = searchMixRelatedWordsVH.h;
                            if (recommendWordMob != null) {
                                queryId2 = recommendWordMob.getQueryId();
                            } else {
                                queryId2 = null;
                            }
                            trendingWordsShowMaskedMobEvent.LJLLLLLL(queryId2);
                            SearchResultParam searchResultParam = searchMixRelatedWordsVH.i;
                            if (searchResultParam != null && (searchEnterParam5 = searchResultParam.getSearchEnterParam()) != null) {
                                enterGroupId2 = searchEnterParam5.getEnterGroupId();
                            } else {
                                enterGroupId2 = null;
                            }
                            trendingWordsShowMaskedMobEvent.LJJIJIIJIL(enterGroupId2);
                            SearchMixFeed searchMixFeed9 = searchMixRelatedWordsVH.f9455t;
                            if (searchMixFeed9 != null && (data2 = searchMixFeed9.getData()) != null && (rsExtraInfo2 = data2.getRsExtraInfo()) != null) {
                                maskType2 = rsExtraInfo2.getMaskType();
                            } else {
                                maskType2 = null;
                            }
                            trendingWordsShowMaskedMobEvent.LJJI("mask_type", maskType2);
                            SearchMixFeed searchMixFeed10 = searchMixRelatedWordsVH.f9455t;
                            if (searchMixFeed10 != null && (data = searchMixFeed10.getData()) != null && (rsExtraInfo = data.getRsExtraInfo()) != null) {
                                imprExtra = rsExtraInfo.getImprExtra();
                            } else {
                                imprExtra = null;
                            }
                            trendingWordsShowMaskedMobEvent.LJJI("impr_extra", imprExtra);
                            trendingWordsShowMaskedMobEvent.post();
                            i = i2;
                        }
                        return;
                    }
                    return;
                }
                searchMixRelatedWordsVH.u2(new TrendingShowMobEvent(), null);
                SearchMixFeed searchMixFeed11 = searchMixRelatedWordsVH.f9455t;
                if (searchMixFeed11 != null && (relatedWordList = searchMixFeed11.getRelatedWordList()) != null) {
                    for (Object obj2 : relatedWordList) {
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RelatedSearchWordItem relatedSearchWordItem2 = (RelatedSearchWordItem) obj2;
                        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                        trendingWordsShowMobEvent.LJJIIJ("a1128.b9768.c84946.d0");
                        trendingWordsShowMobEvent.LLIIL("related_search");
                        trendingWordsShowMobEvent.LJZI("general");
                        if (relatedSearchWordItem2 != null && (word = relatedSearchWordItem2.getWord()) != null) {
                            id = word.getId();
                        } else {
                            id = null;
                        }
                        trendingWordsShowMobEvent.LJJIJIL(id);
                        trendingWordsShowMobEvent.LJJLIIIJ(searchMixRelatedWordsVH.LJJJIL().LJIILJJIL);
                        trendingWordsShowMobEvent.LJJLIIJ(Integer.valueOf(searchMixRelatedWordsVH.LJJJIL().LJIIZILJ));
                        trendingWordsShowMobEvent.LJZ(searchMixRelatedWordsVH.LJJJIL().LJFF);
                        trendingWordsShowMobEvent.LJJLL(searchMixRelatedWordsVH.LJJJIL().LJIIL);
                        if (relatedSearchWordItem2 != null) {
                            relatedWord = relatedSearchWordItem2.getRelatedWord();
                        } else {
                            relatedWord = null;
                        }
                        trendingWordsShowMobEvent.LLIIIZ(relatedWord);
                        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
                        trendingWordsShowMobEvent.LJLJLJ();
                        trendingWordsShowMobEvent.LJJLIIIJL(searchMixRelatedWordsVH.LJJJIL().LJIILLIIL);
                        RecommendWordMob recommendWordMob2 = searchMixRelatedWordsVH.h;
                        if (recommendWordMob2 != null) {
                            queryId = recommendWordMob2.getQueryId();
                        } else {
                            queryId = null;
                        }
                        trendingWordsShowMobEvent.LJLLLLLL(queryId);
                        SearchResultParam searchResultParam2 = searchMixRelatedWordsVH.i;
                        if (searchResultParam2 != null && (searchEnterParam4 = searchResultParam2.getSearchEnterParam()) != null) {
                            enterGroupId = searchEnterParam4.getEnterGroupId();
                        } else {
                            enterGroupId = null;
                        }
                        trendingWordsShowMobEvent.LJJIJIIJIL(enterGroupId);
                        trendingWordsShowMobEvent.LJJIIZI("single");
                        if (C860170Xi0.LIZ) {
                            C1169910gRO.LIZIZ(new RunnableC884940Ygr(trendingWordsShowMobEvent));
                        } else {
                            trendingWordsShowMobEvent.post();
                        }
                        i = i3;
                    }
                }
            }
        });
        C885060Yh3 c885060Yh3 = SearchRecomFeedbackExperiment.LIZ;
        SearchResultParam searchResultParam = this.i;
        String enterGroupId = null;
        if (searchResultParam != null) {
            searchEnterParam = searchResultParam.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (((C885060Yh3) SearchRecomFeedbackExperiment.LIZIZ.getValue()).LIZIZ() && C1168140gOX.LJIIJJI(searchEnterParam) && (linearLayout = this.r) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.w8r) != null) {
            JSONObject jSONObject = new JSONObject();
            SearchResultParam searchResultParam2 = this.i;
            if (searchResultParam2 != null && (searchEnterParam3 = searchResultParam2.getSearchEnterParam()) != null) {
                enterSearchFrom = searchEnterParam3.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            jSONObject.put("enter_from", enterSearchFrom);
            SearchResultParam searchResultParam3 = this.i;
            if (searchResultParam3 != null && (searchEnterParam2 = searchResultParam3.getSearchEnterParam()) != null) {
                enterGroupId = searchEnterParam2.getEnterGroupId();
            }
            jSONObject.put("group_id", enterGroupId);
            jSONObject.put("page_name", this.A);
            SearchResultParam searchResultParam4 = this.i;
            if (searchResultParam4 == null || (keyword = searchResultParam4.getKeyword()) == null) {
                keyword = "";
            }
            jSONObject.put("query", keyword);
            jSONObject.put("search_id", LJJJIL().LJIIL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_recom_feedback_show", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH", "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH", "sendFeedBackShowEvent", "()V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Yt8] */
    public SearchMixRelatedWordsVH(final View itemView) {
        String light;
        String dark;
        int top;
        int bottom;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.q = true;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 410));
        this.w = new ViewTreeObserver.OnDrawListener() { // from class: X.0Yt8
            /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
            @Override // android.view.ViewTreeObserver.OnDrawListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onDraw() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
                /*
                    r7 = this;
                    android.view.View r0 = r1
                    android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
                    com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH r0 = r2
                    boolean r0 = r0.t2()
                    r6 = -1
                    if (r0 == 0) goto L3f
                    java.lang.Class r0 = r3.getClass()     // Catch: java.lang.Exception -> L2e
                    java.lang.Class r1 = r0.getSuperclass()     // Catch: java.lang.Exception -> L2e
                    java.lang.String r0 = "mDecorInsets"
                    java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Exception -> L2e
                    r0 = 1
                    r1.setAccessible(r0)     // Catch: java.lang.Exception -> L2e
                    java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Exception -> L2e
                    boolean r0 = r1 instanceof android.graphics.Rect     // Catch: java.lang.Exception -> L2e
                    if (r0 == 0) goto L3d
                    android.graphics.Rect r1 = (android.graphics.Rect) r1     // Catch: java.lang.Exception -> L2e
                    if (r1 == 0) goto L3d
                    goto L45
                L2e:
                    r5 = move-exception
                    java.lang.String r4 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.d.mix.vie.SearchMixRelatedWordsVH$listener$1"
                    java.lang.String r0 = "odra"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
                L3d:
                    r2 = 0
                    goto L4a
                L3f:
                    r3.width = r6
                    r0 = -2
                    r3.height = r0
                    goto L6e
                L45:
                    int r2 = r1.top
                    int r0 = r1.bottom
                    int r2 = r2 + r0
                L4a:
                    r3.width = r6
                    kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.f9482m
                    kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.n
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    int r0 = r0 * 4
                    float r1 = (float) r0
                    r0 = 1077936128(0x40400000, float:3.0)
                    float r1 = r1 / r0
                    r0 = 80
                    float r0 = X.C938603ev.LIZ(r0)
                    float r1 = r1 + r0
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r1)
                    int r0 = r0 + r2
                    r3.height = r0
                L6e:
                    android.view.View r0 = r1
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
                    android.view.View r1 = r1
                    X.0YtB r0 = new X.0YtB
                    r0.<init>()
                    t.TimonTransmit.android_view_View_post(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnDrawListenerC892550Yt8.onDraw():void");
            }
        };
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(110));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(271));
        this.y = lazy;
        this.z = "rs";
        this.A = "related_search";
        this.B = -2;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.j = dmtTextView;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4_1_res_0x7f0acafa);
        this.k = recyclerView;
        BorderLayout borderLayout = (BorderLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wio);
        this.f9454m = borderLayout;
        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vx1);
        this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ied);
        w2();
        v2();
        SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
        if (config != null) {
            if (borderLayout != null) {
                DistanceConfig cardMargin = config.getCardMargin();
                if (cardMargin != null) {
                    top = cardMargin.getTop();
                } else {
                    top = 16;
                }
                int iDp2px = DuxUnitExtensionKt.dp2px(top);
                DistanceConfig cardMargin2 = config.getCardMargin();
                if (cardMargin2 != null) {
                    bottom = cardMargin2.getBottom();
                } else {
                    bottom = 16;
                }
                int iDp2px2 = DuxUnitExtensionKt.dp2px(bottom - config.getCellRowSpace());
                int iDp2px3 = (int) DuxUnitExtensionKt.dp2px((config.getCardMargin() != null ? r0.getLeft() : 16) - (config.getCellColumSpace() / 2.0f));
                borderLayout.setPadding(iDp2px3, iDp2px, iDp2px3, iDp2px2);
            }
            if (dmtTextView != null) {
                dmtTextView.setTextSize(config.getTitleTextSize());
                C885050Yh2.LIZJ((int) config.getTitleTextSize(), dmtTextView);
                ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = DuxUnitExtensionKt.dp2px(config.getCellRowSpace()) / 2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
                if (C0Z8X.LIZ(getContext())) {
                    ColorConfig titleTextColor = config.getTitleTextColor();
                    if (titleTextColor != null && (dark = titleTextColor.getDark()) != null) {
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dark));
                    }
                } else {
                    ColorConfig titleTextColor2 = config.getTitleTextColor();
                    if (titleTextColor2 != null && (light = titleTextColor2.getLight()) != null) {
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light));
                    }
                }
                if (config.getTitleTextBold() == 1) {
                    dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    dmtTextView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
            if (recyclerView != null) {
                ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = DuxUnitExtensionKt.dp2px(config.getTitleWordsMargin());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams2);
                recyclerView.addItemDecoration((RecyclerView.ItemDecoration) lazy.getValue());
            }
        }
    }

    public final void u2(TrendingWordsMobEvent<?> event, final Runnable runnable) {
        Integer numValueOf;
        String wordsSource;
        String str;
        String enterGroupId;
        String queryId;
        String keyword;
        String searchFrom;
        SearchEnterParam searchEnterParam;
        List<RelatedSearchWordItem> relatedWordList;
        Intrinsics.checkNotNullParameter(event, "event");
        event.LJJIIJ("a1128.b9768.c84946.d0");
        SearchMixFeed searchMixFeed = this.f9455t;
        String info = null;
        if (searchMixFeed != null && (relatedWordList = searchMixFeed.getRelatedWordList()) != null) {
            numValueOf = Integer.valueOf(relatedWordList.size());
        } else {
            numValueOf = null;
        }
        event.LLIIJI(numValueOf);
        RecommendWordMob recommendWordMob = this.h;
        if (recommendWordMob != null) {
            wordsSource = recommendWordMob.getWordsSource();
        } else {
            wordsSource = null;
        }
        event.LLIIL(wordsSource);
        event.LJZI("general");
        event.LJLJLJ();
        if (this.u) {
            str = "dual";
        } else {
            str = "single";
        }
        event.LJJIIZI(str);
        event.LJJLIIIJL(LJJJIL().LJIILLIIL);
        event.LJZ(LJJJIL().LJFF);
        SearchResultParam searchResultParam = this.i;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
            enterGroupId = searchEnterParam.getEnterGroupId();
        } else {
            enterGroupId = null;
        }
        event.LJJIJIIJIL(enterGroupId);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("search_id", LJJJIL().LJIIL);
        RecommendWordMob recommendWordMob2 = this.h;
        if (recommendWordMob2 != null) {
            queryId = recommendWordMob2.getQueryId();
        } else {
            queryId = null;
        }
        eventMapBuilderNewBuilder.appendParam("query_id", queryId);
        SearchResultParam searchResultParam2 = this.i;
        if (searchResultParam2 != null) {
            keyword = searchResultParam2.getKeyword();
        } else {
            keyword = null;
        }
        eventMapBuilderNewBuilder.appendParam("query", keyword);
        eventMapBuilderNewBuilder.appendParam("rank", LJJJIL().LJIIZILJ);
        SearchResultParam searchResultParam3 = this.i;
        if (searchResultParam3 != null) {
            searchFrom = searchResultParam3.getSearchFrom();
        } else {
            searchFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("source", searchFrom);
        RecommendWordMob recommendWordMob3 = this.h;
        if (recommendWordMob3 != null) {
            info = recommendWordMob3.getInfo();
        }
        eventMapBuilderNewBuilder.appendParam("info", info);
        event.appendExtraParams(eventMapBuilderNewBuilder.builder());
        final TrendingWordsMobEvent<?> trendingWordsMobEvent = event;
        if (C860170Xi0.LIZ) {
            C1169910gRO.LIZIZ(new Runnable() { // from class: X.0Ygt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    TrendingWordsMobEvent<?> trendingWordsMobEvent2 = trendingWordsMobEvent;
                    trendingWordsMobEvent2.getClass();
                    C1169910gRO.LIZIZ(new RunnableC884940Ygr(trendingWordsMobEvent2));
                }
            });
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        trendingWordsMobEvent.post();
    }

    public final void s2(SearchMixFeed mixFeed, SearchResultParam searchResultParam) throws JSONException, Resources.NotFoundException {
        boolean zT2;
        String hideWords;
        List<RelatedSearchWordItem> list;
        SearchEnterParam searchEnterParam;
        C869910Xxi c869910Xxi;
        String strLIZ;
        String enterGroupId;
        String keyword;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        List<RelatedSearchWordItem> relatedWordList;
        String word;
        String id;
        SearchEnterParam searchEnterParam2;
        String enterSearchFrom;
        SearchEnterParam searchEnterParam3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RsExtraInfo rsExtraInfo;
        Intrinsics.checkNotNullParameter(mixFeed, "mixFeed");
        this.f9455t = mixFeed;
        this.h = mixFeed.getRecommendWordMob();
        this.i = searchResultParam;
        Boolean bool = this.p;
        if (bool != null && Intrinsics.areEqual(bool, Boolean.valueOf(t2()))) {
            this.q = false;
            zT2 = t2();
        } else {
            this.q = true;
            if (t2()) {
                BorderLayout borderLayout = this.f9454m;
                if (borderLayout != null) {
                    float fLIZ = C938603ev.LIZ(6);
                    float fLIZ2 = C938603ev.LIZ(1);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06001d);
                    borderLayout.b = fLIZ;
                    borderLayout.a = fLIZ2;
                    borderLayout.d = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                    borderLayout.postInvalidate();
                }
                BorderLayout borderLayout2 = this.f9454m;
                if (borderLayout2 != null) {
                    int i = RsItemHelper.LJI;
                    borderLayout2.setPadding(i, 0, i, 0);
                }
                DmtTextView dmtTextView = this.j;
                int i2 = RsItemHelper.LJII;
                C864730XpM.LJIIJ(i2, dmtTextView);
                C864730XpM.LJII(i2, this.j);
                DmtTextView dmtTextView2 = this.j;
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextSize(14.0f);
                }
                RecyclerView recyclerView = this.k;
                if (recyclerView != null) {
                    if (recyclerView.getItemDecorationCount() > 0) {
                        recyclerView.removeItemDecoration((RecyclerView.ItemDecoration) this.y.getValue());
                        recyclerView.removeItemDecoration((RecyclerView.ItemDecoration) this.x.getValue());
                    }
                    recyclerView.addItemDecoration((RecyclerView.ItemDecoration) this.x.getValue());
                    C864730XpM.LJII(0, recyclerView);
                }
                zT2 = true;
            } else {
                BorderLayout borderLayout3 = this.f9454m;
                if (borderLayout3 != null) {
                    borderLayout3.b = 0.0f;
                    borderLayout3.a = 0.0f;
                    borderLayout3.postInvalidate();
                }
                zT2 = false;
            }
        }
        this.u = zT2;
        Data data = mixFeed.getData();
        String strValueOf = null;
        if (data != null && (rsExtraInfo = data.getRsExtraInfo()) != null) {
            hideWords = rsExtraInfo.getHideWords();
        } else {
            hideWords = null;
        }
        if (Intrinsics.areEqual(hideWords, ProfileManager.VERSION)) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (C2146908Mm.LIZ(itemView) == null) {
                View view = this.itemView;
                if (view instanceof BorderLayout) {
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.widget.BorderLayout");
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3).setVisibility(8);
                    }
                }
                this.itemView.setVisibility(8);
                return;
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ViewGroup viewGroupLIZ = C2146908Mm.LIZ(itemView2);
            if (viewGroupLIZ != null && (viewGroupLIZ instanceof C887370Ykm)) {
                int childCount2 = viewGroupLIZ.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroupLIZ, i4);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BorderLayout) {
                        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        int childCount3 = viewGroup2.getChildCount();
                        for (int i5 = 0; i5 < childCount3; i5++) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i5).setVisibility(8);
                        }
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                }
                return;
            }
            return;
        }
        if (!SearchRequestLayoutOptimize.LIZ() && this.q) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(this.itemView.getViewTreeObserver(), this.w);
        }
        w2();
        v2();
        C885030Yh0 c885030Yh0 = this.l;
        if (c885030Yh0 != null) {
            RecommendWordMob recommendWordMob = this.h;
            SearchResultParam searchResultParam2 = this.i;
            c885030Yh0.c = recommendWordMob;
            c885030Yh0.d = searchResultParam2;
        }
        SearchMixFeed searchMixFeed = this.f9455t;
        if (searchMixFeed != null && (list = searchMixFeed.getRelatedWordList()) != null && (!this.u || list.size() >= 6)) {
            if (this.u && list.size() > 6) {
                list = list.subList(0, 6);
            }
            if (this.s == 0) {
                DmtTextView dmtTextView3 = this.j;
                if (dmtTextView3 != null) {
                    dmtTextView3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                }
                DmtTextView dmtTextView4 = this.j;
                if (dmtTextView4 != null) {
                    this.s = dmtTextView4.getMeasuredHeight();
                }
            }
            Integer numValueOf = Integer.valueOf(this.s);
            Intrinsics.checkNotNullParameter(list, "list");
            C885030Yh0 c885030Yh02 = this.l;
            if (c885030Yh02 != null) {
                c885030Yh02.b = list;
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (RsItemHelper.LJFF == 0.0f) {
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(((((ScreenUtils.getScreenWidth() - C938603ev.LIZ(24)) / 2) * 4) / 3) + C938603ev.LIZ(80));
                        if (iIntValue == 0) {
                            iIntValue = (int) C938603ev.LIZIZ(15);
                        }
                        RsItemHelper.LJFF = (((iRoundToInt - iIntValue) - (RsItemHelper.LJII * 2)) / 6) - C938603ev.LIZ(9);
                    }
                    Lazy<Float> lazy = RsItemHelper.LIZ;
                }
                c885030Yh02.notifyDataSetChanged();
            }
            C885060Yh3 c885060Yh3 = SearchRecomFeedbackExperiment.LIZ;
            SearchResultParam searchResultParam3 = this.i;
            if (searchResultParam3 != null) {
                searchEnterParam = searchResultParam3.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (((C885060Yh3) SearchRecomFeedbackExperiment.LIZIZ.getValue()).LIZIZ() && C1168140gOX.LJIIJJI(searchEnterParam)) {
                C869760XxT c869760XxT = new C869760XxT(this, "single_content");
                if (this.o != null) {
                    LinearLayout linearLayout = this.r;
                    if (linearLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                    }
                    SearchMixFeed searchMixFeed2 = this.f9455t;
                    if (searchMixFeed2 != null && (c869910Xxi = searchMixFeed2.feedback) != null && (strLIZ = c869910Xxi.LIZ()) != null && strLIZ.length() != 0) {
                        int i6 = this.B;
                        ImageView imageViewLIZ = C869770XxU.LIZ(new LinearLayout.LayoutParams(i6, i6), true);
                        imageViewLIZ.setId(R.id.w8r);
                        SceneContextHookUtil.setViewInvokePoint(imageViewLIZ, "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH.initFeedbackEntrance()");
                        ViewGroup.LayoutParams layoutParams = imageViewLIZ.getLayoutParams();
                        if ((layoutParams instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        LinearLayout linearLayout2 = this.r;
                        if (linearLayout2 != null) {
                            linearLayout2.addView(imageViewLIZ);
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                        builderBuildUpon.appendQueryParameter("rank", String.valueOf(LJJJIL().LJIIZILJ));
                        builderBuildUpon.appendQueryParameter("page_name", this.z);
                        SearchResultParam searchResultParam4 = this.i;
                        String str = "";
                        if (searchResultParam4 == null || (searchEnterParam3 = searchResultParam4.getSearchEnterParam()) == null || (enterGroupId = searchEnterParam3.getEnterGroupId()) == null) {
                            enterGroupId = "";
                        }
                        builderBuildUpon.appendQueryParameter("gid", enterGroupId);
                        builderBuildUpon.appendQueryParameter("logid", LJJJIL().LJIIL);
                        SearchResultParam searchResultParam5 = this.i;
                        if (searchResultParam5 == null || (keyword = searchResultParam5.getKeyword()) == null) {
                            keyword = "";
                        }
                        builderBuildUpon.appendQueryParameter("query", keyword);
                        SearchResultParam searchResultParam6 = this.i;
                        if (searchResultParam6 != null && (searchEnterParam2 = searchResultParam6.getSearchEnterParam()) != null && (enterSearchFrom = searchEnterParam2.getEnterSearchFrom()) != null) {
                            str = enterSearchFrom;
                        }
                        builderBuildUpon.appendQueryParameter("enter_from", str);
                        JSONArray jSONArray = new JSONArray();
                        SearchMixFeed searchMixFeed3 = this.f9455t;
                        if (searchMixFeed3 != null && (relatedWordList = searchMixFeed3.getRelatedWordList()) != null) {
                            for (RelatedSearchWordItem relatedSearchWordItem : relatedWordList) {
                                JSONObject jSONObject = new JSONObject();
                                Word word2 = relatedSearchWordItem.getWord();
                                if (word2 != null) {
                                    word = word2.getWord();
                                } else {
                                    word = null;
                                }
                                jSONObject.put("query", word);
                                Word word3 = relatedSearchWordItem.getWord();
                                if (word3 != null) {
                                    id = word3.getId();
                                } else {
                                    id = null;
                                }
                                jSONObject.put("query_id", id);
                                jSONArray.put(jSONObject);
                            }
                        }
                        String string = jSONArray.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        builderBuildUpon.appendQueryParameter("recom_words", string);
                        if (SearchAmbientRefactorAB.LIZ()) {
                            Context context = this.itemView.getContext();
                            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null) {
                                strValueOf = String.valueOf(UnitUtils.px2dp(C893090Yu0.LIZ(fragmentActivity2).ul1().LIZLLL()));
                            }
                        } else {
                            Context context2 = this.itemView.getContext();
                            if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                                int i7 = ScrollHeadBgHelper.N;
                                strValueOf = String.valueOf(UnitUtils.px2dp(C893100Yu1.LIZ(fragmentActivity).tl1().LIZLLL()));
                            }
                        }
                        builderBuildUpon.appendQueryParameter("immersive_header_height", strValueOf);
                        final String string2 = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        c869760XxT.LIZLLL(new SearchMixFeed() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH$initFeedbackEntrance$1$realMixFeed$1
                            @Override // com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed, com.ss.android.ugc.aweme.search.model.card.FeedbackData
                            public final String getFeedbackUrl() {
                                return string2;
                            }
                        });
                        C869760XxT.LJFF(c869760XxT, imageViewLIZ, new ALambdaS852S0100000_21(this, 409), 2);
                    }
                }
            }
        }
        this.p = Boolean.valueOf(this.u);
    }
}
