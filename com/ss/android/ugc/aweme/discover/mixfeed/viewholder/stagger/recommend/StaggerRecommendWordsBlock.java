package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend;

import X.C1176270gbe;
import X.C1184410gom;
import X.C1975207hj;
import X.C513780Jyf;
import X.C882040YcB;
import X.C883290YeC;
import X.C883320YeF;
import X.C886040Yid;
import X.C886100Yij;
import X.C886190Yis;
import X.C886340Yj7;
import X.C886430YjG;
import X.C886510YjO;
import X.C886870Yjy;
import X.C887790YlS;
import X.InterfaceC886080Yih;
import X.InterfaceC886170Yiq;
import Y.ACallableS28S0400000_21;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.absettings.SearchStaggerRecomCardEnableExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchStaggerRecomCardExperiment;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchPopularRecommendTriggerLocalToastExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchStage;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordFetchState;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ShowSource;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class StaggerRecommendWordsBlock {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final View LIZ;
    public final SearchRecomWordModel LIZIZ;
    public final InterfaceC886080Yih LIZJ;
    public C886040Yid LIZLLL;
    public int LJ;
    public InterfaceC886170Yiq LJFF;
    public Map<?, ?> LJI;
    public Map<?, ?> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final AObjectS159S0100000_21 LJIIJ;

    public final String LIZJ() {
        Object obj;
        Map<?, ?> map = this.LJI;
        if (map != null && (obj = map.get("from_group_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String LIZLLL() {
        Object obj;
        Map<?, ?> map = this.LJI;
        if (map != null) {
            obj = map.get("query");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public final void LJII() {
        ViewTreeObserver viewTreeObserver;
        final C886040Yid c886040Yid = this.LIZLLL;
        if (c886040Yid != null && (viewTreeObserver = c886040Yid.LJI.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Yic
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    TypeWords typeWords;
                    final List<Word> listLIZLLL;
                    ViewTreeObserver viewTreeObserver2 = c886040Yid.LJI.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    C886040Yid c886040Yid2 = c886040Yid;
                    final RecomWordData recomWordData = c886040Yid2.LJIIJ;
                    if (recomWordData == null || (typeWords = c886040Yid2.LJIJ) == null || (listLIZLLL = typeWords.LIZLLL()) == null) {
                        return;
                    }
                    if (c886040Yid.LIZ.getVisibility() == 0) {
                        Pair<Integer, Integer> pairLJII = c886040Yid.LJII();
                        final int iIntValue = pairLJII.getFirst().intValue();
                        final int iIntValue2 = pairLJII.getSecond().intValue();
                        final C886040Yid c886040Yid3 = c886040Yid;
                        Task.callInBackground(new Callable() { // from class: X.0Yib
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                int i;
                                List<Word> list = listLIZLLL;
                                RecomWordData recomWordData2 = recomWordData;
                                int i2 = iIntValue2 + 1;
                                C886040Yid c886040Yid4 = c886040Yid3;
                                C886050Yie.LIZLLL(list, recomWordData2, i2, c886040Yid4.LJFF, c886040Yid4.LJIJI);
                                int i3 = iIntValue2;
                                if (i3 >= 0 && (i = iIntValue) >= 0 && i3 >= i && i <= i3) {
                                    while (true) {
                                        Word word = listLIZLLL.get(i);
                                        RecomWordData recomWordData3 = recomWordData;
                                        C886040Yid c886040Yid5 = c886040Yid3;
                                        C886050Yie.LIZJ(word, i, recomWordData3, c886040Yid5.LJIJI, c886040Yid5.LJFF, false, null);
                                        if (i == iIntValue2) {
                                            break;
                                        }
                                        i++;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    if (!c886040Yid.LIZLLL()) {
                        return;
                    }
                    Task.callInBackground(new ACallableS28S0400000_21(c886040Yid, listLIZLLL, recomWordData, typeWords, 0));
                }
            });
        }
    }

    public final boolean LIZIZ() {
        C886040Yid c886040Yid = this.LIZLLL;
        if (c886040Yid != null) {
            Intrinsics.checkNotNull(c886040Yid);
            if (c886040Yid.LIZ.getVisibility() == 0) {
                return true;
            }
            C886040Yid c886040Yid2 = this.LIZLLL;
            Intrinsics.checkNotNull(c886040Yid2);
            if (c886040Yid2.LIZLLL()) {
                return true;
            }
        }
        if (this.LJ != this.LIZJ.LLLLLL()) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL() {
        if (this.LIZIZ.i > 0) {
            C886040Yid c886040Yid = this.LIZLLL;
            if (c886040Yid != null) {
                Intrinsics.checkNotNull(c886040Yid);
                if (c886040Yid.LIZ.getVisibility() != 0) {
                    C886040Yid c886040Yid2 = this.LIZLLL;
                    Intrinsics.checkNotNull(c886040Yid2);
                    if (c886040Yid2.LIZLLL()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.LIZIZ.eU0(new ALambdaS905S0100000_21(this, 77));
        }
    }

    public final void LJIIIZ() {
        int iLLLLLL = this.LIZJ.LLLLLL();
        this.LJ = iLLLLLL;
        SearchRecomWordModel searchRecomWordModel = this.LIZIZ;
        ((LiveData) searchRecomWordModel.d.getValue()).setValue(Boolean.TRUE);
        searchRecomWordModel.bl1().setValue(new RecomWordFetchState(iLLLLLL, RecomWordFetchStage.TIMING, 0L, 4, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRecomWordModel.expandDetailPage: index=");
        sb.append(iLLLLLL);
        sb.append(", stage=TIMING");
        C886510YjO.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LJI(C886100Yij c886100Yij) {
        SearchRecomWordModel searchRecomWordModel = this.LIZIZ;
        ALambdaS494S0200000_21 aLambdaS494S0200000_21 = new ALambdaS494S0200000_21(this, c886100Yij, 24);
        searchRecomWordModel.getClass();
        aLambdaS494S0200000_21.invoke(searchRecomWordModel.cl1().getValue());
    }

    public final void LJ(boolean z) {
        C886040Yid c886040Yid = this.LIZLLL;
        if (c886040Yid != null) {
            c886040Yid.LIZJ(z);
        }
        if (this.LJIIIIZZ && !this.LJIIIZ) {
            this.LIZLLL = null;
        }
        InterfaceC886170Yiq interfaceC886170Yiq = this.LJFF;
        if (interfaceC886170Yiq != null) {
            interfaceC886170Yiq.LIZ(this.LIZJ.LLLLLL(), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b A[PHI: r2
      0x005b: PHI (r2v2 android.view.ViewStub) = (r2v1 android.view.ViewStub), (r2v8 android.view.ViewStub), (r2v8 android.view.ViewStub) binds: [B:3:0x0013, B:5:0x0023, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0YiV] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.view.View r9) {
        /*
            r8 = this;
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 2131368029(0x7f0a185d, float:1.8355996E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            r0 = 0
            r8.LJIIIZ = r0
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment.LIZJ
            if (r0 == 0) goto L5b
            r0 = 1
            r8.LJIIIZ = r0
            r0 = 2131400977(0x7f0a9911, float:1.8422823E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            boolean r0 = r8.LJIIIIZZ
            if (r0 == 0) goto L5b
            java.lang.Class r0 = com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi.LJFF()
            java.lang.Object r0 = X.C0YN2.LIZIZ(r9, r0)
            if (r0 != 0) goto L5b
        L2f:
            X.0Yid r0 = r8.LIZLLL
            if (r0 == 0) goto L5a
            android.view.View r4 = r0.LIZ
            java.lang.String r0 = "recomWordsViewHolderView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 2131402656(0x7f0a9fa0, float:1.8426228E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.content.res.Resources r1 = r4.getResources()
            r0 = 2131851221(0x7f1177d5, float:1.9336026E38)
            java.lang.String r2 = r1.getString(r0)
            android.content.res.Resources r1 = r4.getResources()
            r0 = 2131850171(0x7f1173bb, float:1.9333897E38)
            java.lang.String r0 = r1.getString(r0)
            X.C1199890hDk.LIZJ(r3, r2, r0)
        L5a:
            return
        L5b:
            if (r2 == 0) goto L2f
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto L2f
            boolean r0 = r8.LJIIIZ
            if (r0 == 0) goto Le9
            r0 = 2131570872(0x7f0d30b8, float:1.876741E38)
        L6a:
            r2.setLayoutResource(r0)
            X.0Yid r0 = r8.LIZLLL
            if (r0 != 0) goto La9
            X.0Yih r0 = r8.LIZJ
            boolean r6 = r0.LJJLIIJ()
            if (r6 == 0) goto Le1
            X.0YiF r3 = new X.0YiF
            boolean r0 = r8.LJIIIZ
            r3.<init>(r0)
        L80:
            com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1 r4 = new com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1
            r4.<init>()
            X.0YiV r5 = new X.0YiV
            android.content.Context r1 = r2.getContext()
            r0 = 1090519040(0x41000000, float:8.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r5.<init>(r0)
            boolean r1 = r8.LJIIIZ
            java.lang.String r0 = "inflate(...)"
            if (r1 == 0) goto Ld3
            X.0Yh4 r1 = new X.0Yh4
            android.view.View r2 = r2.inflate()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r2, r3, r4, r5, r6)
        La7:
            r8.LIZLLL = r1
        La9:
            X.0Yid r0 = r8.LIZLLL
            if (r0 == 0) goto Lb6
            android.view.View r1 = r0.LIZ
            if (r1 == 0) goto Lb6
            r0 = 8
            r1.setVisibility(r0)
        Lb6:
            X.0Yid r0 = r8.LIZLLL
            if (r0 == 0) goto L2f
            android.view.View r1 = r0.LIZ
            if (r1 == 0) goto L2f
            r0 = 2131367184(0x7f0a1510, float:1.8354283E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r2 == 0) goto L2f
            Y.ACListenerS58S0100000_21 r1 = new Y.ACListenerS58S0100000_21
            r0 = 50
            r1.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            goto L2f
        Ld3:
            X.0Yid r1 = new X.0Yid
            android.view.View r2 = r2.inflate()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto La7
        Le1:
            X.0YiE r3 = new X.0YiE
            boolean r0 = r8.LJIIIZ
            r3.<init>(r0)
            goto L80
        Le9:
            r0 = 2131570873(0x7f0d30b9, float:1.8767413E38)
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock.LJFF(android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(final TrendingSource trendingSource) {
        Object obj;
        String string;
        Object obj2;
        String str;
        Object obj3;
        String str2;
        String string2;
        String string3;
        String string4;
        String asString;
        String str3;
        String str4;
        C886340Yj7<TypeWords> c886340Yj7LJI;
        TypeWords typeWords;
        List<Word> listLIZLLL;
        C887790YlS c887790YlS;
        C886870Yjy c886870YjyLJIILIIL;
        C886430YjG c886430YjGLIZ;
        JsonObject jsonObjectLIZLLL;
        JsonElement jsonElement;
        String string5;
        final Aweme aweme = this.LIZJ.getAweme();
        final Integer docType = this.LIZJ.getDocType();
        final String alaSrc = this.LIZJ.getAlaSrc();
        final String cardIdInOut = this.LIZJ.getCardIdInOut();
        final SearchResultParam searchResultParamLJJ = this.LIZJ.LJJ();
        String key = null;
        if (searchResultParamLJJ != null && this.LIZIZ.i > 0 && aweme != null) {
            if (LIZIZ()) {
                return;
            }
            String keyword = searchResultParamLJJ.getKeyword();
            String str5 = "";
            if (keyword == null) {
                keyword = "";
            }
            if (docType != null) {
                string4 = docType.toString();
            } else {
                string4 = null;
            }
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (!LIZ(cardIdInOut, string4, aid, keyword, trendingSource)) {
                return;
            }
            this.LIZIZ.f70(this.LJ);
            LJFF(this.LIZ);
            if (((Boolean) SearchPopularRecommendTriggerLocalToastExp.LIZ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.getContext(), "大家都在搜触发", 0));
            }
            final SearchRecomWordModel searchRecomWordModel = this.LIZIZ;
            final int i = this.LJ;
            Integer numValueOf = Integer.valueOf(C883290YeC.LIZJ(this.LIZ));
            final ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(this.LIZ);
            searchRecomWordModel.getClass();
            if (searchRecomWordModel.Yk1(aweme.getAid(), i, 3, 2, docType)) {
                if (docType != null) {
                    string5 = docType.toString();
                } else {
                    string5 = null;
                }
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                String keyword2 = searchResultParamLJJ.getKeyword();
                if (keyword2 != null) {
                    str5 = keyword2;
                }
                if (trendingSource != null) {
                    key = trendingSource.getKey();
                }
                C886190Yis.LIZ(cardIdInOut, "dual", string5, aid2, str5, null, itemMobParamLIZ, "5", key, "next_item_is_related_search_card", null, null, null, "a1128.b9768.c743664.d0");
                return;
            }
            searchRecomWordModel.bl1().setValue(new RecomWordFetchState(i, RecomWordFetchStage.DATA_FETCHING, 0L, 4, null));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchRecomWordModel.fetchData 非容器化: index=");
            sb.append(i);
            sb.append(", stage=DATA_FETCHING");
            C886510YjO.LIZIZ(StringBuilderCache.release(sb));
            String keyword3 = searchResultParamLJJ.getKeyword();
            if (keyword3 == null) {
                keyword3 = "";
            }
            String aid3 = aweme.getAid();
            if (aid3 == null) {
                aid3 = "";
            }
            AwemeVideoType.Companion.getClass();
            final AwemeVideoType awemeVideoTypeLIZ = AwemeVideoType.Companion.LIZ(aweme);
            RecomWordData value = searchRecomWordModel.cl1().getValue();
            if (!Intrinsics.areEqual((Object) null, "toutiao_web") || !(numValueOf instanceof C887790YlS) || (c887790YlS = (C887790YlS) numValueOf) == null || (c886870YjyLJIILIIL = c887790YlS.LJIILIIL()) == null || (c886430YjGLIZ = c886870YjyLJIILIIL.LIZ()) == null || (jsonObjectLIZLLL = c886430YjGLIZ.LIZLLL()) == null || (jsonElement = jsonObjectLIZLLL.get("text")) == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            if (value == null || (((c886340Yj7LJI = value.LJI()) != null && (typeWords = c886340Yj7LJI.LIZ) != null && (listLIZLLL = typeWords.LIZLLL()) != null && listLIZLLL.isEmpty()) || value.LIZJ() != i)) {
                if (trendingSource != null) {
                    if (C1975207hj.LIZ(aweme)) {
                        str3 = "30021";
                    } else {
                        str3 = "30003";
                    }
                    String str6 = itemMobParamLIZ.LJIIJ;
                    if (str6 == null) {
                        str6 = "general";
                    }
                    String strAl1 = SearchRecomWordModel.al1(searchRecomWordModel, searchResultParamLJJ, null, 4);
                    SuggestWordsApi.LIZ.getClass();
                    SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
                    String str7 = "aweme_video";
                    if (Intrinsics.areEqual(str6, UGCMonitor.TYPE_VIDEO)) {
                        str4 = "aweme_video";
                    } else {
                        str4 = "aweme_general";
                    }
                    if (!Intrinsics.areEqual(str6, UGCMonitor.TYPE_VIDEO)) {
                        str7 = "aweme_general";
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        key = awemeRawAdLIZIZ.getCreativeIdStr();
                    }
                    Task<SuggestWordResponse> recommendWords = suggestWordsApiLIZ.getRecommendWords(aid3, keyword3, str4, str7, str3, key, asString, strAl1);
                    final String str8 = null;
                    final String str9 = str6;
                    final String str10 = aid3;
                    final String str11 = keyword3;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    recommendWords.continueWith(new Continuation() { // from class: X.0Yj3
                        public final /* synthetic */ int c = 3;
                        public final /* synthetic */ int d = 2;

                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            TypeWords typeWords2;
                            if (task.isCompleted()) {
                                if (searchRecomWordModel.Yk1(aweme.getAid(), i, this.c, this.d, docType) && VideoSearchCardRevisionVideo.LIZ() && Intrinsics.areEqual(str9, UGCMonitor.TYPE_VIDEO)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("SearchRecomWordModel.fetchData: 129  return@Continuation columnType=");
                                    sb2.append(this.d);
                                    sb2.append(" docType=");
                                    sb2.append(docType);
                                    sb2.append(" searchParam=");
                                    sb2.append(searchResultParamLJJ);
                                    C1181130gjU.LIZ("VideoSearchDoubleVideoCard", StringBuilderCache.release(sb2));
                                } else {
                                    SuggestWordResponse suggestWordResponse = (SuggestWordResponse) task.getResult();
                                    if (suggestWordResponse != null) {
                                        List<TypeWords> listLIZ = suggestWordResponse.LIZ();
                                        String strLIZLLL = suggestWordResponse.LIZLLL();
                                        SearchRecomWordModel searchRecomWordModel2 = searchRecomWordModel;
                                        int i2 = i;
                                        String str12 = str10;
                                        String str13 = str11;
                                        if (listLIZ != null) {
                                            typeWords2 = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
                                        } else {
                                            typeWords2 = null;
                                        }
                                        SearchRecomWordModel.fl1(searchRecomWordModel2, i2, str12, str13, new C886340Yj7(typeWords2), trendingSource, awemeVideoTypeLIZ, this.d, null, null, docType, str8, objArr, Boolean.valueOf(C1975207hj.LIZ(aweme)), cardIdInOut, strLIZLLL, 33152);
                                    }
                                    SearchRecomWordModel searchRecomWordModel3 = searchRecomWordModel;
                                    Intrinsics.checkNotNull(task);
                                    String str14 = str10;
                                    Integer num = docType;
                                    String str15 = cardIdInOut;
                                    String str16 = str11;
                                    ItemMobParam itemMobParam = itemMobParamLIZ;
                                    TrendingSource trendingSource2 = trendingSource;
                                    searchRecomWordModel3.getClass();
                                    SearchRecomWordModel.el1(task, str14, num, str15, str16, null, itemMobParam, "dual", trendingSource2);
                                }
                            } else {
                                SearchRecomWordModel searchRecomWordModel32 = searchRecomWordModel;
                                Intrinsics.checkNotNull(task);
                                String str142 = str10;
                                Integer num2 = docType;
                                String str152 = cardIdInOut;
                                String str162 = str11;
                                ItemMobParam itemMobParam2 = itemMobParamLIZ;
                                TrendingSource trendingSource22 = trendingSource;
                                searchRecomWordModel32.getClass();
                                SearchRecomWordModel.el1(task, str142, num2, str152, str162, null, itemMobParam2, "dual", trendingSource22);
                            }
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return;
                }
                if (docType != null) {
                    key = docType.toString();
                }
                String aid4 = aweme.getAid();
                if (aid4 == null) {
                    aid4 = "";
                }
                String keyword4 = searchResultParamLJJ.getKeyword();
                if (keyword4 != null) {
                    str5 = keyword4;
                }
                C886190Yis.LIZ(cardIdInOut, "dual", key, aid4, str5, null, itemMobParamLIZ, "5", null, "trending_source_is_null", null, null, null, "a1128.b9768.c743664.d0");
                return;
            }
            SearchRecomWordModel.fl1(searchRecomWordModel, i, aid3, keyword3, value.LJI(), value.LJIIIIZZ(), awemeVideoTypeLIZ, 2, null, null, value.getDocType(), value.getAlaSrc(), value.getAdStyleType(), Boolean.valueOf(C1975207hj.LIZ(aweme)), value.LIZ(), value.LJFF(), 33152);
            return;
        }
        Map<?, ?> map = this.LJI;
        if (map != null) {
            obj = map.get("business_id");
        } else {
            obj = null;
        }
        if (!(obj instanceof String) || obj == null || LIZJ() == null || LIZLLL() == null || LIZIZ()) {
            return;
        }
        if (docType != null) {
            string = docType.toString();
        } else {
            string = null;
        }
        if (!LIZ(cardIdInOut, string, LIZJ(), LIZLLL(), trendingSource)) {
            return;
        }
        if (SearchStaggerRecommendQuickExp.LIZ() && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS852S0100000_21(this, 489));
        } else {
            this.LIZIZ.f70(this.LJ);
        }
        LJFF(this.LIZ);
        if (((Boolean) SearchPopularRecommendTriggerLocalToastExp.LIZ.getValue()).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.getContext(), "大家都在搜触发", 0));
        }
        final SearchRecomWordModel searchRecomWordModel2 = this.LIZIZ;
        final String strLIZJ = LIZJ();
        final String strLIZLLL = LIZLLL();
        Map<?, ?> map2 = this.LJI;
        if (map2 != null) {
            obj2 = map2.get("business_id");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        final int i2 = this.LJ;
        Map<?, ?> map3 = this.LJII;
        if (map3 != null) {
            obj3 = map3.get("enter_group_type");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        final ItemMobParam itemMobParamLIZ2 = C1184410gom.LIZ(this.LIZ);
        final String str12 = "";
        final Integer num = null;
        searchRecomWordModel2.getClass();
        if (searchRecomWordModel2.Yk1(strLIZJ, i2, 3, 2, docType)) {
            if (docType != null) {
                string3 = docType.toString();
            } else {
                string3 = null;
            }
            if (trendingSource != null) {
                key = trendingSource.getKey();
            }
            C886190Yis.LIZ(cardIdInOut, "dual", string3, strLIZJ, strLIZLLL, null, itemMobParamLIZ2, "5", key, "next_item_is_related_search_card", null, null, null, "a1128.b9768.c743664.d0");
            return;
        }
        if (strLIZJ != null && strLIZLLL != null && str != null) {
            searchRecomWordModel2.bl1().setValue(new RecomWordFetchState(i2, RecomWordFetchStage.DATA_FETCHING, 0L, 4, null));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SearchRecomWordModel.fetchDataWithoutAweme 非容器化: index=");
            sb2.append(i2);
            sb2.append(", stage=DATA_FETCHING");
            C886510YjO.LIZIZ(StringBuilderCache.release(sb2));
            final AwemeVideoType awemeVideoType = AwemeVideoType.AWEME_CUSTOM;
            RecomWordData value2 = searchRecomWordModel2.cl1().getValue();
            if (value2 != null && value2.LIZJ() == i2) {
                SearchRecomWordModel.fl1(searchRecomWordModel2, i2, strLIZJ, strLIZLLL, value2.LJI(), value2.LJIIIIZZ(), awemeVideoType, 2, str2, "", value2.getDocType(), value2.getAlaSrc(), value2.getAdStyleType(), null, value2.LIZ(), value2.LJFF(), 36864);
                return;
            }
            if (trendingSource != null) {
                String strAl12 = SearchRecomWordModel.al1(searchRecomWordModel2, searchResultParamLJJ, null, 6);
                SuggestWordsApi.LIZ.getClass();
                SuggestWordsApi suggestWordsApiLIZ2 = SuggestWordsApi.Companion.LIZ();
                SuggestWordsApi.LIZ.getClass();
                Task<SuggestWordResponse> recommendWords2 = suggestWordsApiLIZ2.getRecommendWords(strLIZJ, strLIZLLL, "aweme_general", "aweme_general", str, null, null, strAl12);
                final String str13 = str2;
                recommendWords2.continueWith(new Continuation() { // from class: X.0Yj5
                    public final /* synthetic */ int g = 2;

                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        SuggestWordResponse suggestWordResponse;
                        TypeWords typeWords2;
                        if (task.isCompleted() && (suggestWordResponse = (SuggestWordResponse) task.getResult()) != null) {
                            List<TypeWords> listLIZ = suggestWordResponse.LIZ();
                            String strLIZLLL2 = suggestWordResponse.LIZLLL();
                            SearchRecomWordModel searchRecomWordModel3 = searchRecomWordModel2;
                            int i3 = i2;
                            String str14 = strLIZJ;
                            String str15 = strLIZLLL;
                            if (listLIZ != null) {
                                typeWords2 = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
                            } else {
                                typeWords2 = null;
                            }
                            SearchRecomWordModel.fl1(searchRecomWordModel3, i3, str14, str15, new C886340Yj7(typeWords2), trendingSource, awemeVideoType, this.g, str13, str12, docType, alaSrc, num, null, cardIdInOut, strLIZLLL2, 36864);
                        }
                        SearchRecomWordModel searchRecomWordModel4 = searchRecomWordModel2;
                        Intrinsics.checkNotNull(task);
                        String str16 = strLIZJ;
                        Integer num2 = docType;
                        String str17 = cardIdInOut;
                        String str18 = strLIZLLL;
                        ItemMobParam itemMobParam = itemMobParamLIZ2;
                        TrendingSource trendingSource2 = trendingSource;
                        searchRecomWordModel4.getClass();
                        SearchRecomWordModel.el1(task, str16, num2, str17, str18, null, itemMobParam, "dual", trendingSource2);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            if (docType != null) {
                key = docType.toString();
            }
            C886190Yis.LIZ(cardIdInOut, "dual", key, strLIZJ, strLIZLLL, null, itemMobParamLIZ2, "5", null, "trending_source_is_null", null, null, null, "a1128.b9768.c743664.d0");
            return;
        }
        if (docType != null) {
            string2 = docType.toString();
        } else {
            string2 = null;
        }
        if (trendingSource != null) {
            key = trendingSource.getKey();
        }
        C886190Yis.LIZ(cardIdInOut, "dual", string2, strLIZJ, strLIZLLL, null, itemMobParamLIZ2, "5", key, "gid_or_query_or_businessId_is_null", null, null, null, "a1128.b9768.c743664.d0");
    }

    public final void LJIIIIZZ(String str, boolean z) {
        if (((Boolean) SearchPopularRecommendTriggerLocalToastExp.LIZ.getValue()).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.getContext(), "触发重构 点击返回（监听到数据改变）", 0));
        }
        if (Intrinsics.areEqual(str, ShowSource.FROM_STAGGER_VIDEO_INNER.getFrom())) {
            LJIIJJI(this.LIZJ.LLLLLL(), null, null, z);
        }
    }

    public StaggerRecommendWordsBlock(View itemView, SearchRecomWordModel searchRecomWordModel, InterfaceC886080Yih videoViewHolder) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
        this.LIZ = itemView;
        this.LIZIZ = searchRecomWordModel;
        this.LIZJ = videoViewHolder;
        this.LJ = -1;
        final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 488);
        if (C882040YcB.LIZ.getEnableAsyncCreate()) {
            TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.0Jbq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS852S0100000_21.invoke();
                }
            });
        } else {
            aLambdaS852S0100000_21.invoke();
        }
        Context context = itemView.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ((MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class)).fl1().observe(fragmentActivity, new C513780Jyf(new ALambdaS905S0100000_21(this, 76)));
        }
        this.LJIIJ = new AObjectS159S0100000_21(this, 228);
    }

    public final void LJIIJJI(int i, Map<?, ?> map, Map<?, ?> map2, boolean z) {
        this.LJ = i;
        this.LJI = map;
        this.LJII = map2;
        this.LJIIIIZZ = z;
        Lazy lazy = SearchTools.LIZ;
        SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0Yil
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.a;
                staggerRecommendWordsBlock.getClass();
                staggerRecommendWordsBlock.LJIIJ(TrendingSource.CLICK_VIDEO_BACK);
            }
        });
    }

    public final void LJIILIIL(C886040Yid c886040Yid, View view, TypeWords typeWords, RecomWordData recomWordData) {
        if (c886040Yid != null) {
            c886040Yid.LIZ(view, typeWords, recomWordData, recomWordData.LIZJ());
        }
        EventBusWrapper.post(new C883320YeF(3, "show_recom_words_root", this.LIZJ.LLLLLL()));
        EventBusWrapper.post(new C883320YeF(2, "show_recom_words_root", 0));
    }

    public final boolean LIZ(String str, String str2, String str3, String str4, TrendingSource trendingSource) {
        int iHashCode;
        long jLongValue;
        String key;
        String key2 = null;
        if (!((Boolean) SearchStaggerRecomCardEnableExperiment.LIZ.getValue()).booleanValue()) {
            ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(this.LIZ);
            if (trendingSource != null) {
                key2 = trendingSource.getKey();
            }
            C886190Yis.LIZ(str, "dual", str2, str3, str4, null, itemMobParamLIZ, "5", key2, "reversal_experiment", null, null, null, "a1128.b9768.c743664.d0");
            return false;
        }
        PopularRecommendConfig popularRecommendConfigLJJJJZ = this.LIZJ.LJJJJZ();
        if (popularRecommendConfigLJJJJZ != null && popularRecommendConfigLJJJJZ.getPopularRecommendStrategy() == 1) {
            ItemMobParam itemMobParamLIZ2 = C1184410gom.LIZ(this.LIZ);
            if (trendingSource != null) {
                key = trendingSource.getKey();
            } else {
                key = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server shield by recom_extra_info.suggest_words_config,reason is ");
            if (popularRecommendConfigLJJJJZ != null) {
                key2 = popularRecommendConfigLJJJJZ.getBlockReason();
            }
            sb.append(key2);
            C886190Yis.LIZ(str, "dual", str2, str3, str4, null, itemMobParamLIZ2, "5", key, StringBuilderCache.release(sb), null, null, null, "a1128.b9768.c743664.d0");
            return false;
        }
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ != null) {
            iHashCode = activityLIZ.hashCode();
        } else {
            iHashCode = 0;
        }
        Long l = (Long) ((LinkedHashMap) C1176270gbe.LJIIIIZZ).get(Integer.valueOf(iHashCode));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (System.currentTimeMillis() - jLongValue >= ((Number) SearchStaggerRecomCardExperiment.LIZ.getValue()).intValue() * 1000) {
            return true;
        }
        ItemMobParam itemMobParamLIZ3 = C1184410gom.LIZ(this.LIZ);
        if (trendingSource != null) {
            key2 = trendingSource.getKey();
        }
        C886190Yis.LIZ(str, "dual", str2, str3, str4, null, itemMobParamLIZ3, "5", key2, "appearance_timing_experiment_interception", null, null, null, "a1128.b9768.c743664.d0");
        return false;
    }
}
