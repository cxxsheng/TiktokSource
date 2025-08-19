package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget;

import X.AbstractC1023460cdB;
import X.AbstractC888220Ym9;
import X.C0Y06;
import X.C0Y1F;
import X.C0Y1L;
import X.C0Y88;
import X.C0YOB;
import X.C0YR2;
import X.C0YTJ;
import X.C0YWQ;
import X.C0YWY;
import X.C0YXW;
import X.C1074280dx9;
import X.C1163990gHq;
import X.C1168140gOX;
import X.C1178580gfN;
import X.C1181130gjU;
import X.C1675830tbO;
import X.C19893212lj;
import X.C1EAQ;
import X.C2359731HIq;
import X.C405220Fnx;
import X.C562600LvD;
import X.C860260Xi9;
import X.C865590Xqk;
import X.C867270XtS;
import X.C867320XtX;
import X.C867460Xtl;
import X.C867740XuD;
import X.C867820XuL;
import X.C871740Y1p;
import X.C878160YQh;
import X.C880790YaA;
import X.C881450YbE;
import X.C884030YfO;
import X.InterfaceC867500Xtp;
import X.InterfaceC867730XuC;
import X.InterfaceC867750XuE;
import X.InterfaceC868510XvS;
import X.InterfaceC871950Y2k;
import X.InterfaceC872300Y3t;
import Y.ACListenerS41S0100000_3;
import Y.ATListenerS627S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.discover.absettings.SearchInitIndexFixAB;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchUserGuide;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnInnerReRankExperiment;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.search.utils.channellog.handler.AnchorEntranceEventLogHandler;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.CloseInnerRerankInDeconstruct;
import com.ss.android.ugc.aweme.topic.ab.SearchTopicChain;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class StaggerVideoItemActionHelper implements InterfaceC871950Y2k, WeakHandler.IHandler {
    public static final /* synthetic */ int y = 0;
    public final View a;
    public final SearchVideoDataProvider b;
    public final View c;
    public final StaggerRecommendWordsBlock d;
    public final C867320XtX e;
    public final String f;
    public final InterfaceC872300Y3t g;
    public final C867740XuD h;
    public Aweme i;
    public String j;
    public ItemMobParam k;
    public InterfaceC868510XvS l;

    /* renamed from: m, reason: collision with root package name */
    public SearchResultParam f9475m;
    public long n;
    public InterfaceC867730XuC o;
    public int p;
    public LongPressLayout q;
    public final WeakHandler r;
    public MotionEvent s;

    /* renamed from: t, reason: collision with root package name */
    public MotionEvent f9476t;
    public InterfaceC867500Xtp u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
        LIZJ();
    }

    public final ItemMobParam LJI() {
        return this.k;
    }

    public final String LJFF() {
        String str;
        String str2;
        if (C1168140gOX.LJIJ(this.a.getContext())) {
            ItemMobParam itemMobParam = this.k;
            if (itemMobParam == null || (str2 = itemMobParam.LJII) == null) {
                return "";
            }
            return str2;
        }
        ItemMobParam itemMobParam2 = this.k;
        if (itemMobParam2 != null && (str = itemMobParam2.LJII) != null) {
            return str;
        }
        return "general_search";
    }

    public final String LJII() {
        String aid;
        Function1<? super Aweme, String> function1;
        String strInvoke;
        ItemMobParam itemMobParam = this.k;
        if (itemMobParam == null || (function1 = itemMobParam.LJIL) == null || (strInvoke = function1.invoke(this.i)) == null || strInvoke.length() == 0) {
            Aweme aweme = this.i;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                return "";
            }
            return aid;
        }
        return strInvoke;
    }

    public final boolean LJIIIIZZ() {
        String str;
        if (CloseInnerRerankInDeconstruct.LIZ() && (this.a.getContext() instanceof InterfaceC867750XuE)) {
            return false;
        }
        if (VideoSearchCardRevisionVideo.LIZ()) {
            ItemMobParam itemMobParam = this.k;
            if (itemMobParam != null) {
                str = itemMobParam.LJIIJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                C1181130gjU.LIZJ("VideoSearchDoubleVideoCard", "StaggerVideoItemActionHelper.isSupportInnerReRank false,becuase VideoSearchCardRevisionVideo enable and tab is VIDEO");
                return false;
            }
        }
        if ((!MultiColumnInnerReRankExperiment.LIZ() || !C0Y1F.LJ(this.i)) && (!MixSearchReRankExperiment.LIZ() || !C0Y1F.LJFF(this.i))) {
            return false;
        }
        return true;
    }

    public final String LJ() {
        String str;
        String str2;
        String str3;
        Pair[] pairArr = new Pair[11];
        ItemMobParam itemMobParam = this.k;
        String str4 = null;
        if (itemMobParam != null) {
            str = itemMobParam.LJIIL;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("search_id", str);
        ItemMobParam itemMobParam2 = this.k;
        if (itemMobParam2 != null) {
            str2 = itemMobParam2.LJFF;
        } else {
            str2 = null;
        }
        pairArr[1] = TuplesKt.to("search_keyword", str2);
        Lazy lazy = SearchCardMobHelper.LIZ;
        pairArr[2] = TuplesKt.to("search_result_id", SearchCardMobHelper.LIZJ(this.i));
        pairArr[3] = TuplesKt.to("column_type", "dual");
        pairArr[4] = TuplesKt.to("token_type", SearchCardMobHelper.LIZLLL(this.i));
        pairArr[5] = TuplesKt.to("column_type", "dual");
        pairArr[6] = TuplesKt.to("enter_from", "general_search");
        pairArr[7] = TuplesKt.to("is_fullscreen", ProfileManager.VERSION);
        ItemMobParam itemMobParam3 = this.k;
        if (itemMobParam3 != null) {
            str3 = itemMobParam3.LJIIL;
        } else {
            str3 = null;
        }
        pairArr[8] = TuplesKt.to("outer_search_id", str3);
        ItemMobParam itemMobParam4 = this.k;
        if (itemMobParam4 != null) {
            str4 = itemMobParam4.LJFF;
        }
        pairArr[9] = TuplesKt.to("outer_search_keyword", str4);
        pairArr[10] = TuplesKt.to("outer_search_result_id", SearchCardMobHelper.LIZJ(this.i));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1074280dx9.LIZIZ(mapMutableMapOf, this.a.getContext(), this.f9475m);
        String json = GsonUtil.toJson(mapMutableMapOf);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.search.mob.FeedEnterMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.FeedEnterMobEvent
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            r2.<init>(r0)
            java.lang.String r0 = r4.LJFF()
            r2.LJJIJIIJI(r0)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.LJIIIIZZ
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = ""
        L18:
            r2.LJJJLZIJ(r0)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            r3 = 0
            if (r0 == 0) goto Lc9
            java.lang.String r0 = r0.LJIILIIL
        L22:
            r2.LJJZZIII(r0)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto Lbe
            kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r1 = r0.LJIL
            if (r1 == 0) goto Lbe
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.i
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lbe
            int r0 = r0.length()
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto Lc7
            kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r1 = r0.LJIL
            if (r1 == 0) goto Lc7
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.i
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
        L4d:
            r2.LJLI(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.i
            r2.LJZI(r0)
            int r0 = r4.p
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LJJLIIJ(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.i
            java.lang.String r0 = X.C16EO.LIZJ(r0)
            r2.LJJIFFI(r0)
            java.lang.String r0 = "dual"
            r2.LJJIIZI(r0)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.LJIILJJIL
        L72:
            r2.LJJLIIIJ(r0)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.LJIIL
        L7b:
            r2.LJJLL(r0)
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.LJIILLIIL
        L84:
            r2.LJJLIIIJL(r0)
            com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils r1 = com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils.INSTANCE
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.i
            r1.appendAdParam(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo.LIZ()
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.k
            if (r0 == 0) goto L9a
            java.lang.String r3 = r0.LJIIJ
        L9a:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto La9
            java.lang.String r0 = r4.LJ()
            r2.LJJZZIII(r0)
        La9:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.i
            android.view.View r0 = r4.a
            java.util.Map r0 = com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper.LIZ(r0, r1)
            r2.appendExtraParams(r0)
            r2.post()
            return
        Lb8:
            r0 = r3
            goto L84
        Lba:
            r0 = r3
            goto L7b
        Lbc:
            r0 = r3
            goto L72
        Lbe:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.i
            if (r0 == 0) goto Lc7
            java.lang.String r0 = r0.getAid()
            goto L4d
        Lc7:
            r0 = r3
            goto L4d
        Lc9:
            r0 = r3
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper.LJIIIZ():void");
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZJ() {
        Aweme aweme;
        FragmentActivity fragmentActivity;
        AbstractC1023460cdB abstractC1023460cdBLJJIJIIJIL;
        ChannelLogData channelLogData;
        C1EAQ c1eaqLIZ;
        BottomBarConfig bottomBarConfigYk1;
        C884030YfO c884030YfO;
        BottomBarConfig bottomBarConfigYk12;
        Integer publishPageEnable;
        String keyword;
        String searchFrom;
        String str;
        String str2;
        String str3;
        String strValueOf;
        int iHashCode;
        FragmentActivity fragmentActivity2;
        SearchUserGuide searchUserGuide;
        int iIntValue;
        FragmentActivity fragmentActivity3;
        int iLJJIJIIJIL;
        Aweme aweme2;
        Function1<? super Aweme, String> function1;
        HashSet<String> hashSet;
        int searchPosition;
        AbstractC888220Ym9 abstractC888220Ym9;
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numValueOf;
        HashSet<String> hashSet2;
        HashMap<String, Integer> map;
        String aid;
        String aid2;
        ItemMobParam itemMobParam;
        if (this.c != null && (aweme = this.i) != null && this.k != null && !C0YTJ.LIZ(this.a.getContext(), aweme, "jump_to_detail") && System.currentTimeMillis() > this.n + 500) {
            this.n = System.currentTimeMillis();
            InterfaceC867730XuC interfaceC867730XuC = this.o;
            if (interfaceC867730XuC != null) {
                interfaceC867730XuC.LIZ();
            }
            SearchVideoDataProvider searchVideoDataProvider = this.b;
            Bundle bundle = null;
            if (searchVideoDataProvider != null) {
                p pVarLIZJ = searchVideoDataProvider.LIZJ();
                if (pVarLIZJ == null) {
                    return;
                }
                searchVideoDataProvider.f = true;
                C0Y1L.LIZIZ().LIZLLL(searchVideoDataProvider.r);
                C0Y1L.LIZIZ().LIZJ = pVarLIZJ.LIZLLL;
                C0Y1L.LIZIZ().LJII = true;
                searchVideoDataProvider.r = null;
                p pVarLIZJ2 = searchVideoDataProvider.LIZJ();
                if (pVarLIZJ2 != null) {
                    pVarLIZJ2.LJI = null;
                }
                C0YWY c0ywy = searchVideoDataProvider.g;
                if (c0ywy != null) {
                    c0ywy.LIZJ();
                }
                C0YWY c0ywy2 = searchVideoDataProvider.g;
                if (c0ywy2 != null) {
                    c0ywy2.LJIILJJIL(null);
                }
            }
            String str4 = this.f;
            Context context = this.a.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C865590Xqk.LIZ(fragmentActivity, str4).a = true;
                if (this.k != null) {
                    C878160YQh.LIZ.LIZ(this.k);
                }
                InterfaceC868510XvS interfaceC868510XvS = this.l;
                if (interfaceC868510XvS != null) {
                    abstractC1023460cdBLJJIJIIJIL = interfaceC868510XvS.LJJIJIIJIL();
                } else {
                    abstractC1023460cdBLJJIJIIJIL = null;
                }
                if (LJIIIIZZ()) {
                    SearchInnerReRankModel searchInnerReRankModel = new SearchInnerReRankModel();
                    Aweme aweme3 = this.i;
                    if (aweme3 != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    if (this.i != null && awemeRawAdLIZIZ == null && (itemMobParam = this.k) != null) {
                        itemMobParam.LJIL(AFLambdaS378S0000000_20.get$arr$(89));
                    }
                    ItemMobParam itemMobParam2 = this.k;
                    if (itemMobParam2 != null) {
                        numValueOf = Integer.valueOf(itemMobParam2.LJIIZILJ);
                    } else {
                        numValueOf = null;
                    }
                    MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) this.v.getValue();
                    if (multiColumnViewModel != null) {
                        hashSet2 = multiColumnViewModel.d;
                    } else {
                        hashSet2 = null;
                    }
                    MultiColumnViewModel multiColumnViewModel2 = (MultiColumnViewModel) this.v.getValue();
                    if (multiColumnViewModel2 != null) {
                        map = multiColumnViewModel2.e;
                    } else {
                        map = null;
                    }
                    if (abstractC1023460cdBLJJIJIIJIL instanceof C0YOB) {
                        C0YOB c0yob = (C0YOB) abstractC1023460cdBLJJIJIIJIL;
                        Aweme aweme4 = this.i;
                        if (aweme4 != null) {
                            aid2 = aweme4.getAid();
                        } else {
                            aid2 = null;
                        }
                        searchInnerReRankModel.LJLIIL(c0yob, hashSet2, map, aid2, numValueOf, "2");
                    } else if (abstractC1023460cdBLJJIJIIJIL instanceof AbstractC888220Ym9) {
                        AbstractC888220Ym9<?> abstractC888220Ym92 = (AbstractC888220Ym9) abstractC1023460cdBLJJIJIIJIL;
                        Aweme aweme5 = this.i;
                        if (aweme5 != null) {
                            aid = aweme5.getAid();
                        } else {
                            aid = null;
                        }
                        searchInnerReRankModel.LJLIIIL(abstractC888220Ym92, hashSet2, map, aid, this.i, numValueOf, "2");
                    }
                    abstractC1023460cdBLJJIJIIJIL = searchInnerReRankModel;
                }
                if (SearchInitIndexFixAB.LIZ() && (abstractC1023460cdBLJJIJIIJIL instanceof AbstractC888220Ym9) && (abstractC888220Ym9 = (AbstractC888220Ym9) abstractC1023460cdBLJJIJIIJIL) != null) {
                    abstractC888220Ym9.getAwemeList();
                }
                C562600LvD.LIZ = abstractC1023460cdBLJJIJIIJIL;
                boolean z = abstractC1023460cdBLJJIJIIJIL instanceof SearchInnerReRankModel;
                int iIntValue2 = -1;
                if (z) {
                    SearchInnerReRankModel searchInnerReRankModel2 = (SearchInnerReRankModel) abstractC1023460cdBLJJIJIIJIL;
                    String strLJII = LJII();
                    MultiColumnViewModel multiColumnViewModel3 = (MultiColumnViewModel) this.v.getValue();
                    if (multiColumnViewModel3 != null) {
                        hashSet = multiColumnViewModel3.d;
                    } else {
                        hashSet = null;
                    }
                    Aweme aweme6 = this.i;
                    if (aweme6 != null) {
                        searchPosition = aweme6.getSearchPosition();
                    } else {
                        searchPosition = -1;
                    }
                    searchInnerReRankModel2.LJLIL(strLJII, hashSet, searchPosition);
                }
                C880790YaA c880790YaA = (C880790YaA) this.w.getValue();
                if (c880790YaA != null) {
                    c880790YaA.Yk1(this.p);
                }
                C19893212lj.LJI("general_search");
                Bundle bundle2 = new Bundle();
                Aweme aweme7 = this.i;
                if (aweme7 != null) {
                    SearchResultParam searchResultParam = this.f9475m;
                    if (searchResultParam != null) {
                        keyword = searchResultParam.getKeyword();
                    } else {
                        keyword = null;
                    }
                    bundle2.putString("search_keyword", keyword);
                    bundle2.putString("id", aweme7.getAid());
                    SearchResultParam searchResultParam2 = this.f9475m;
                    if (searchResultParam2 != null) {
                        searchFrom = searchResultParam2.getSearchFrom();
                    } else {
                        searchFrom = null;
                    }
                    if (Intrinsics.areEqual(searchFrom, "comment_named_entity_search")) {
                        str = "comment_named_entity";
                    } else {
                        str = "";
                    }
                    bundle2.putString("structure_enter_method", str);
                    bundle2.putString("refer", this.f);
                    if (C1168140gOX.LJIJ(this.a.getContext())) {
                        str2 = "from_search_module_detail";
                    } else {
                        str2 = "from_search_mix";
                    }
                    bundle2.putString("video_from", str2);
                    bundle2.putInt("profile_enterprise_type", aweme7.getEnterpriseType());
                    bundle2.putInt("page_type", 9);
                    bundle2.putString("userid", null);
                    bundle2.putString("live_enter_method", "live_cell");
                    bundle2.putInt("search_result_level", 1);
                    ItemMobParam itemMobParam3 = this.k;
                    if (itemMobParam3 != null) {
                        str3 = itemMobParam3.LJIIL;
                    } else {
                        str3 = null;
                    }
                    bundle2.putString("search_id", str3);
                    ItemMobParam itemMobParam4 = this.k;
                    if (itemMobParam4 == null || (function1 = itemMobParam4.LJIL) == null || (strValueOf = function1.invoke(this.i)) == null) {
                        strValueOf = String.valueOf(aweme7.getAid());
                    }
                    bundle2.putString("search_result_id", strValueOf);
                    int i = this.p;
                    if (SearchInitIndexFixAB.LIZ() && (aweme2 = this.i) != null && aweme2.searchPositionToInternal >= 0 && aweme2 != null) {
                        i = aweme2.searchPositionToInternal;
                    }
                    bundle2.putInt("init_index", i);
                    bundle2.putBoolean("report_play_time_in_detail", true);
                    ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Activity activityByContext = activityUtilActivity.getActivityByContext(context2);
                    if (activityByContext != null) {
                        iHashCode = activityByContext.hashCode();
                    } else {
                        iHashCode = -1;
                    }
                    bundle2.putInt("enter_from_hash_code", iHashCode);
                    Map<String, String> mapLJ = C0YR2.LJ(aweme7, "pass_to_feed_inner", this.f, this.k);
                    Intrinsics.checkNotNull(mapLJ, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                    HashMap map2 = (HashMap) mapLJ;
                    map2.put("search_trace_button_type", "video_player");
                    map2.put("pipeline_version", ProfileManager.VERSION);
                    map2.put("enter_from", this.f);
                    map2.put("is_fullscreen", ProfileManager.VERSION);
                    bundle2.putString("search_params", GsonUtil.toJson(map2));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("search_result_id", "aweme_id");
                    bundle2.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    InterfaceC867730XuC interfaceC867730XuC2 = this.o;
                    if (interfaceC867730XuC2 != null) {
                        interfaceC867730XuC2.LIZIZ(bundle2);
                    }
                    Context context3 = this.a.getContext();
                    if (context3 != null && (context3 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context3) != null) {
                        String str5 = ((C867820XuL) ViewModelProviders.of(fragmentActivity2).get(C867820XuL.class)).a;
                        if (str5 == null) {
                            Context context4 = this.a.getContext();
                            if ((context4 instanceof FragmentActivity) && (fragmentActivity3 = (FragmentActivity) context4) != null) {
                                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity3);
                                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                                if (iSearchCommonMobParamProviderLIZ != null) {
                                    iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
                                } else {
                                    iLJJIJIIJIL = -1;
                                }
                                tabFeedManagerLIZ.al1(iLJJIJIIJIL);
                            }
                        } else {
                            GlobalDoodleConfig value = ((GlobalDoodleViewModel) ViewModelProviders.of((FragmentActivity) context3).get(str5, GlobalDoodleViewModel.class)).Yk1().getValue();
                            if (value != null && (searchUserGuide = value.userGuide) != null) {
                                bundle2.putBoolean("should_show_search_guide", searchUserGuide.showInflowGuide);
                                Integer num = searchUserGuide.inflowSecond;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                bundle2.putInt("search_guide_delay", iIntValue);
                                Integer num2 = searchUserGuide.inflowStop;
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                }
                                bundle2.putInt("search_guide_duration", iIntValue2);
                            }
                        }
                    }
                    C1074280dx9.LIZ(bundle2, this.a.getContext(), this.f9475m);
                    bundle2.putBoolean("needAutoRecordAnchorDuration", C405220Fnx.LIZIZ(aweme7));
                    bundle2.putInt("showInnerCommentStyle", 0);
                    bundle2.putBoolean("force_sync_player", true);
                    bundle2.putBoolean("search_inner_rerank", LJIIIIZZ());
                    Aweme aweme8 = this.i;
                    SearchBtmProvider.INSTANCE.getClass();
                    FragmentBundleDataDelegateKt.put(bundle2, "source_btm_token", SearchCardMobHelper.LJ(this.c, aweme8, SearchBtmProvider.LIZIZ(aweme8)));
                }
                ItemMobParam itemMobParam5 = this.k;
                if (itemMobParam5 != null) {
                    itemMobParam5.LJJIJL = true;
                }
                C0Y06 c0y06 = C0Y06.LIZ;
                if (itemMobParam5 != null) {
                    channelLogData = itemMobParam5.LJJJJI;
                } else {
                    channelLogData = null;
                }
                C0Y06.LJ(new AnchorEntranceEventLogHandler(new ChannelLogDataWrapper(channelLogData, (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ))));
                View view = this.c;
                Aweme aweme9 = this.i;
                if (aweme9 != null) {
                    if (view != null) {
                        VideoViewLocation videoViewLocationLIZ = C881450YbE.LIZ(view, aweme9, false);
                        if (videoViewLocationLIZ != null) {
                            bundle2.putSerializable("video_view_location", videoViewLocationLIZ);
                        }
                        c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                    }
                    c1eaqLIZ = null;
                } else if (view == null) {
                    c1eaqLIZ = null;
                } else {
                    c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                }
                if (z) {
                    bundle2.putString("column_type", "dual");
                }
                if (SearchTopicChain.LIZ() || ((c884030YfO = (C884030YfO) this.x.getValue()) != null && (bottomBarConfigYk12 = c884030YfO.Yk1()) != null && (publishPageEnable = bottomBarConfigYk12.getPublishPageEnable()) != null && publishPageEnable.intValue() == 1)) {
                    C2359731HIq c2359731HIq = C2359731HIq.LIZIZ;
                    ItemMobParam itemMobParam6 = this.k;
                    C884030YfO c884030YfO2 = (C884030YfO) this.x.getValue();
                    if (c884030YfO2 != null) {
                        bottomBarConfigYk1 = c884030YfO2.Yk1();
                    } else {
                        bottomBarConfigYk1 = null;
                    }
                    c2359731HIq.LJIIIZ(bundle2, aweme9, itemMobParam6, bottomBarConfigYk1);
                }
                SearchRouter searchRouter = SearchRouter.LIZ;
                Context context5 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                C0YXW c0yxwLIZIZ = SearchRouter.LIZIZ(searchRouter, context5);
                c0yxwLIZIZ.LIZIZ(bundle2);
                if (c1eaqLIZ != null) {
                    bundle = c1eaqLIZ.toBundle();
                }
                c0yxwLIZIZ.LIZLLL.withBundleAnimation(bundle);
                c0yxwLIZIZ.LIZ();
                LJIIIZ();
                C867270XtS.LIZ("click_video");
                C0YWQ.LIZIZ();
                this.h.a = this.p;
            }
        }
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        InterfaceC867500Xtp interfaceC867500Xtp;
        if (message != null && message.what == 0 && (interfaceC867500Xtp = this.u) != null) {
            interfaceC867500Xtp.h1();
        }
    }

    public final void LJIIJ(int i, boolean z) {
        String str;
        IPlayerManager iPlayerManager;
        String aid;
        QLiveData<Boolean> qLiveData;
        InterfaceC867730XuC interfaceC867730XuC = this.o;
        if (interfaceC867730XuC != null) {
            interfaceC867730XuC.LIZ();
        }
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            C867320XtX c867320XtX = this.e;
            if (c867320XtX != null && (qLiveData = c867320XtX.c) != null) {
                qLiveData.postValue(Boolean.TRUE);
            }
        } else {
            StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.d;
            if (staggerRecommendWordsBlock != null) {
                staggerRecommendWordsBlock.LJIIIZ();
            }
        }
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.f = true;
        }
        Aweme aweme = this.i;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            ItemMobParam itemMobParam = this.k;
            if (itemMobParam != null) {
                itemMobParam.LJIJJ(LJ());
            }
            ItemMobParam itemMobParam2 = this.k;
            if (itemMobParam2 != null) {
                String strLIZLLL = SearchCardMobHelper.LIZLLL(this.i);
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                itemMobParam2.LJJIIZI = strLIZLLL;
            }
            C878160YQh.LIZ.getClass();
            C878160YQh.LJJJJ.put(aid, new WeakReference<>(this.k));
            C878160YQh.LIZ.LIZ(this.k);
        }
        C1675830tbO c1675830tbOLIZ = C860260Xi9.LIZ(this.a.getContext());
        if (c1675830tbOLIZ != null) {
            c1675830tbOLIZ.LIZIZ = this.i;
            String strLJFF = LJFF();
            ItemMobParam itemMobParam3 = this.k;
            if (itemMobParam3 != null) {
                str = itemMobParam3.LJIIL;
            } else {
                str = null;
            }
            C1675830tbO.LJFF(c1675830tbOLIZ, strLJFF, "click", LJ(), 1424, str, null, BalanceExecutionNormalLow.ID);
            C1675830tbO.LJ(c1675830tbOLIZ, Boolean.TRUE, Boolean.FALSE, null, null, this.c, null, null, null, 236);
            if (searchVideoDataProvider != null) {
                iPlayerManager = searchVideoDataProvider.r;
            } else {
                iPlayerManager = null;
            }
            c1675830tbOLIZ.LJIILLIIL = i;
            c1675830tbOLIZ.LJIJI = iPlayerManager;
            c1675830tbOLIZ.LJIJJ = null;
            C1675830tbO.LIZIZ(c1675830tbOLIZ, this.f, false, false, true, new ALambdaS852S0100000_21(this, 502), 6);
        }
        if (z) {
            LJIIIZ();
        }
    }

    public final void LIZLLL(Aweme aweme, ItemMobParam itemMobParam, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i, String str, C867460Xtl c867460Xtl, InterfaceC867500Xtp interfaceC867500Xtp) {
        this.i = aweme;
        this.j = str;
        this.k = itemMobParam;
        this.l = interfaceC868510XvS;
        this.f9475m = searchResultParam;
        this.p = i;
        this.o = c867460Xtl;
        this.u = interfaceC867500Xtp;
    }

    public StaggerVideoItemActionHelper(View itemView, SearchVideoDataProvider searchVideoDataProvider, View view, StaggerRecommendWordsBlock staggerRecommendWordsBlock, C867320XtX c867320XtX, String mEventType, InterfaceC872300Y3t interfaceC872300Y3t, C867740XuD statusVM) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(statusVM, "statusVM");
        this.a = itemView;
        this.b = searchVideoDataProvider;
        this.c = view;
        this.d = staggerRecommendWordsBlock;
        this.e = c867320XtX;
        this.f = mEventType;
        this.g = interfaceC872300Y3t;
        this.h = statusVM;
        this.n = -1L;
        this.p = -1;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "StaggerVideoItemActionHelper_<init>_mHandler");
        this.r = weakHandler;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 415));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 416));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 501));
        ATListenerS627S0100000_21 aTListenerS627S0100000_21 = new ATListenerS627S0100000_21(this, 4);
        StaggerVideoItemActionHelper$onLongPressAwemeListener$1 staggerVideoItemActionHelper$onLongPressAwemeListener$1 = new StaggerVideoItemActionHelper$onLongPressAwemeListener$1(this);
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p25);
        this.q = longPressLayout;
        if (longPressLayout != null) {
            longPressLayout.setListener(staggerVideoItemActionHelper$onLongPressAwemeListener$1);
        }
        LongPressLayout longPressLayout2 = this.q;
        if (longPressLayout2 != null) {
            longPressLayout2.setTapListener(aTListenerS627S0100000_21);
        }
        LongPressLayout longPressLayout3 = this.q;
        if (longPressLayout3 != null) {
            longPressLayout3.setDisabilityOnClickListener(new ACListenerS41S0100000_3(this, 311));
        }
    }
}
