package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.SearchHotSpotDiscussViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.api.SearchCommentApi;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.data.SearchHotSpotCommentListModel;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view.AutoLooperRecyclerView;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.aweme.CommentStruct;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotDiscussCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile HotSpotDiscussCardFactory LIZIZ;

    public static HotSpotDiscussCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (HotSpotDiscussCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HotSpotDiscussCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "5116544";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0dvt
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                Aweme awemeLIZ;
                List<CommentStruct> list;
                Aweme awemeLIZ2;
                Integer numValueOf;
                Aweme aweme;
                List<Comment> spotDiscussList;
                Aweme awemeLIZ3;
                Aweme awemeLIZ4;
                List<CommentStruct> list2;
                C1073510dvu c1073510dvuLJIIIZ;
                String strLIZIZ;
                String string;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.SearchHotSpotDiscussViewHolder");
                final SearchHotSpotDiscussViewHolder searchHotSpotDiscussViewHolder = (SearchHotSpotDiscussViewHolder) holder;
                final C887790YlS searchCardInfo = searchMixFeed.getSearchCardInfo();
                if (searchCardInfo != null) {
                    searchHotSpotDiscussViewHolder.getClass();
                    if (searchCardInfo.LJIIIZ() != null) {
                        C1073510dvu c1073510dvuLJIIIZ2 = searchCardInfo.LJIIIZ();
                        List<CommentStruct> ori = null;
                        if (c1073510dvuLJIIIZ2 != null && (awemeLIZ = c1073510dvuLJIIIZ2.LIZ()) != null && (list = awemeLIZ.commentList) != null && !list.isEmpty()) {
                            TextView textView = searchHotSpotDiscussViewHolder.l;
                            if (textView != null) {
                                C1073510dvu c1073510dvuLJIIIZ3 = searchCardInfo.LJIIIZ();
                                if (c1073510dvuLJIIIZ3 == null || (string = c1073510dvuLJIIIZ3.LIZLLL()) == null) {
                                    string = searchHotSpotDiscussViewHolder.itemView.getContext().getString(R.string.__res_0x7f1178f7);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                }
                                textView.setText(string);
                            }
                            searchHotSpotDiscussViewHolder.itemView.setVisibility(0);
                            searchHotSpotDiscussViewHolder.o = searchCardInfo;
                            C1073510dvu c1073510dvuLJIIIZ4 = searchCardInfo.LJIIIZ();
                            if (c1073510dvuLJIIIZ4 != null) {
                                awemeLIZ2 = c1073510dvuLJIIIZ4.LIZ();
                            } else {
                                awemeLIZ2 = null;
                            }
                            searchHotSpotDiscussViewHolder.n = awemeLIZ2;
                            ArrayList<Comment> value = searchHotSpotDiscussViewHolder.r.b.getValue();
                            if (value != null) {
                                value.clear();
                            }
                            searchHotSpotDiscussViewHolder.r.a.setValue(searchHotSpotDiscussViewHolder.n);
                            DmtTextView dmtTextView = searchHotSpotDiscussViewHolder.j;
                            if (dmtTextView != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS61S0100000_24(searchHotSpotDiscussViewHolder, 77));
                            }
                            searchHotSpotDiscussViewHolder.i.setHasFixedSize(true);
                            HashMap<String, ArrayList<Comment>> map = C1073490dvs.LIZ;
                            map.clear();
                            C887790YlS c887790YlS = searchHotSpotDiscussViewHolder.o;
                            if (c887790YlS != null && (c1073510dvuLJIIIZ = c887790YlS.LJIIIZ()) != null && (strLIZIZ = c1073510dvuLJIIIZ.LIZIZ()) != null) {
                                map.put(strLIZIZ, new ArrayList<>());
                            }
                            C1073380dvh c1073380dvh = new C1073380dvh();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("bind data : ");
                            C1073510dvu c1073510dvuLJIIIZ5 = searchCardInfo.LJIIIZ();
                            if (c1073510dvuLJIIIZ5 != null && (awemeLIZ4 = c1073510dvuLJIIIZ5.LIZ()) != null && (list2 = awemeLIZ4.commentList) != null) {
                                numValueOf = Integer.valueOf(list2.size());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            StringBuilderCache.release(sb);
                            c1073380dvh.b = searchHotSpotDiscussViewHolder.LJJJIL();
                            c1073380dvh.c = searchCardInfo.LJFF();
                            C1073510dvu c1073510dvuLJIIIZ6 = searchCardInfo.LJIIIZ();
                            if (c1073510dvuLJIIIZ6 != null && (awemeLIZ3 = c1073510dvuLJIIIZ6.LIZ()) != null) {
                                ori = awemeLIZ3.commentList;
                            }
                            Intrinsics.checkNotNull(ori);
                            Intrinsics.checkNotNullParameter(ori, "ori");
                            ArrayList<Comment> arrayList = new ArrayList<>();
                            for (CommentStruct commentStruct : ori) {
                                Comment comment = new Comment();
                                comment.setCid(commentStruct.cid);
                                comment.setDiggCount(commentStruct.diggCount);
                                comment.setAwemeId(commentStruct.awemeId);
                                comment.setText(commentStruct.text);
                                comment.setUserDigged(commentStruct.userDigged);
                                comment.setUser(commentStruct.user);
                                arrayList.add(comment);
                            }
                            c1073380dvh.a = arrayList;
                            Aweme aweme2 = searchHotSpotDiscussViewHolder.n;
                            if ((aweme2 == null || (spotDiscussList = aweme2.getSpotDiscussList()) == null || spotDiscussList.isEmpty()) && (aweme = searchHotSpotDiscussViewHolder.n) != null) {
                                aweme.setSpotDiscussList(new ArrayList(arrayList));
                            }
                            searchHotSpotDiscussViewHolder.i.setAdapter(c1073380dvh);
                            searchHotSpotDiscussViewHolder.p = c1073380dvh;
                            AutoLooperRecyclerView autoLooperRecyclerView = searchHotSpotDiscussViewHolder.i;
                            autoLooperRecyclerView.c = autoLooperRecyclerView.d;
                            autoLooperRecyclerView.e = 0;
                            autoLooperRecyclerView.b = false;
                            autoLooperRecyclerView.setLoadmore(new InterfaceC1073540dvx() { // from class: X.0dvq
                                @Override // X.InterfaceC1073540dvx
                                public final void onLoadMore() throws Throwable {
                                    String strLIZJ;
                                    String strLIZIZ2;
                                    final C413180G1x c413180G1x = searchHotSpotDiscussViewHolder.r;
                                    C1073510dvu c1073510dvuLJIIIZ7 = searchCardInfo.LJIIIZ();
                                    Integer numValueOf2 = null;
                                    if (c1073510dvuLJIIIZ7 != null) {
                                        strLIZJ = c1073510dvuLJIIIZ7.LIZJ();
                                    } else {
                                        strLIZJ = null;
                                    }
                                    C1073510dvu c1073510dvuLJIIIZ8 = searchCardInfo.LJIIIZ();
                                    if (c1073510dvuLJIIIZ8 != null) {
                                        strLIZIZ2 = c1073510dvuLJIIIZ8.LIZIZ();
                                    } else {
                                        strLIZIZ2 = null;
                                    }
                                    C1073380dvh c1073380dvh2 = searchHotSpotDiscussViewHolder.p;
                                    if (c1073380dvh2 != null) {
                                        numValueOf2 = Integer.valueOf(c1073380dvh2.getRealItemCount());
                                    }
                                    c413180G1x.getClass();
                                    SearchCommentApi.LIZ.getClass();
                                    String API_URL_PREFIX_SI = Api.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
                                    Object objCreate = SearchApi.LIZJ(API_URL_PREFIX_SI).create(SearchCommentApi.SearchHotSpotDiscussApi.class);
                                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                                    Single.fromObservable(((SearchCommentApi.SearchHotSpotDiscussApi) objCreate).getCommentList(strLIZJ, strLIZIZ2, numValueOf2, 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<SearchHotSpotCommentListModel>() { // from class: X.0G1w
                                        @Override // io.reactivex.SingleObserver
                                        public final void onSubscribe(Disposable d) {
                                            Intrinsics.checkNotNullParameter(d, "d");
                                        }

                                        @Override // io.reactivex.SingleObserver
                                        public final void onError(Throwable e) {
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            c413180G1x.b.setValue(null);
                                        }

                                        @Override // io.reactivex.SingleObserver
                                        public final void onSuccess(SearchHotSpotCommentListModel searchHotSpotCommentListModel) {
                                            SearchHotSpotCommentListModel t2 = searchHotSpotCommentListModel;
                                            Intrinsics.checkNotNullParameter(t2, "t");
                                            List<Comment> commentList = t2.getCommentList();
                                            if (commentList != null) {
                                                Iterator<T> it = commentList.iterator();
                                                while (it.hasNext()) {
                                                    it.next();
                                                }
                                            }
                                            List<Comment> commentList2 = t2.getCommentList();
                                            if (commentList2 != null && !commentList2.isEmpty()) {
                                                c413180G1x.b.setValue(t2.getCommentList());
                                            }
                                        }
                                    });
                                }
                            });
                            searchHotSpotDiscussViewHolder.i.setLayoutManager(searchHotSpotDiscussViewHolder.q);
                            NextLiveData<Integer> nextLiveDataYl1 = searchHotSpotDiscussViewHolder.f9343m.yl1();
                            Context context = searchHotSpotDiscussViewHolder.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            nextLiveDataYl1.observe((ComponentActivity) context, (Observer) searchHotSpotDiscussViewHolder.s.getValue());
                            MutableLiveData<ArrayList<Comment>> mutableLiveData = searchHotSpotDiscussViewHolder.r.b;
                            Context context2 = searchHotSpotDiscussViewHolder.itemView.getContext();
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            mutableLiveData.observe((ComponentActivity) context2, new AObjectS162S0100000_24(searchHotSpotDiscussViewHolder, 59));
                            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(searchHotSpotDiscussViewHolder.LJJJIL());
                            searchResultShowMobEventLIZJ.LJZ("trending_topic");
                            searchResultShowMobEventLIZJ.LJLLJ("discussion");
                            searchResultShowMobEventLIZJ.LJLJLLL("normal_style");
                            searchResultShowMobEventLIZJ.LJLI(searchCardInfo.LJFF());
                            searchResultShowMobEventLIZJ.post();
                            return;
                        }
                    }
                    searchHotSpotDiscussViewHolder.itemView.setVisibility(8);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = SearchHotSpotDiscussViewHolder.u;
                Fragment fragment = LJJLJ().LIZIZ;
                ViewGroup parent2 = this.z;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                return new SearchHotSpotDiscussViewHolder(fragment, SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d30f8, parent2));
            }
        };
    }
}
