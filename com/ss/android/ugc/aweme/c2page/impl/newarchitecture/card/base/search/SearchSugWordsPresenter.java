package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.search;

import X.AbstractC2204171B8i;
import X.C041G;
import X.C1231890i3M;
import X.C1BB9;
import X.C1BBI;
import X.C1BBR;
import X.C1BCM;
import X.C2204521B9r;
import X.C2205621BDx;
import X.C507800Jp1;
import Y.ACListenerS57S0200000_46;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.search.SearchSugWordsPresenter;
import com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt;

/* loaded from: classes42.dex */
public final class SearchSugWordsPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 206));
    public long b = -1;
    public final StringBuilder c = new StringBuilder();

    public final ViewGroup LIZIZ() {
        return (ViewGroup) findViewById(R.id.cxh);
    }

    public final C2CardSuggestWordsVM LIZLLL() {
        return (C2CardSuggestWordsVM) this.a.getValue();
    }

    public final void LIZ() {
        ViewGroup viewGroupLIZIZ = LIZIZ();
        if (viewGroupLIZIZ != null && viewGroupLIZIZ.getVisibility() == 0) {
            ViewGroup viewGroupLIZIZ2 = LIZIZ();
            if (viewGroupLIZIZ2 != null) {
                viewGroupLIZIZ2.setVisibility(8);
            }
            LJFF();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ()) {
            LIZLLL().a.setValue(getAweme());
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ()) {
            LIZ();
        }
    }

    public final void LJ() {
        String str;
        String str2;
        this.b = System.currentTimeMillis();
        String strLIZJ = C1231890i3M.LIZJ(getAweme());
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (((Set) LIZLLL().e.getValue()).contains(strLIZJ)) {
            return;
        }
        ((Set) LIZLLL().e.getValue()).add(strLIZJ);
        C1BBI ctx = C1BBR.LJ(this);
        StringBuilder showQueryList = this.c;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(showQueryList, "showQueryList");
        Aweme aweme = ctx.LIZ;
        if (aweme != null) {
            boolean zLJIJ = C1BCM.LJIJ(aweme);
            String str3 = ProfileManager.VERSION;
            if (!zLJIJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (!C1BCM.LJIILL(aweme)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            if (!C1BCM.LJI(aweme)) {
                str3 = "0";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
            C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
            eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
            eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
            eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
            eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
            eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
            eventMapBuilderNewBuilder.appendParam("show_type", "detail_page_return");
            eventMapBuilderNewBuilder.appendParam("show_query_list", showQueryList);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_querys_after_feed_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobSugWordsShow", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Ljava/lang/CharSequence;)V", ProfileManager.VERSION);
        }
    }

    public final void LJFF() {
        String str;
        String str2;
        if (this.b <= 0) {
            return;
        }
        C1BBI ctx = C1BBR.LJ(this);
        StringBuilder showQueryList = this.c;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(showQueryList, "showQueryList");
        Aweme aweme = ctx.LIZ;
        if (aweme != null) {
            boolean zLJIJ = C1BCM.LJIJ(aweme);
            String str3 = ProfileManager.VERSION;
            if (!zLJIJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (!C1BCM.LJIILL(aweme)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            if (!C1BCM.LJI(aweme)) {
                str3 = "0";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
            C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
            eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
            eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
            eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
            eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
            eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
            eventMapBuilderNewBuilder.appendParam("show_query_list", showQueryList);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("show_type", "detail_page_return");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_querys_after_feed_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobSugWordsStayTime", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Ljava/lang/CharSequence;J)V", ProfileManager.VERSION);
        }
        this.b = -1L;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        ViewGroup viewGroupLIZIZ;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ() && (viewGroupLIZIZ = LIZIZ()) != null && viewGroupLIZIZ.getVisibility() == 0) {
            LJ();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        ViewGroup viewGroupLIZIZ;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ() && (viewGroupLIZIZ = LIZIZ()) != null && viewGroupLIZIZ.getVisibility() == 0) {
            LJFF();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        String aid;
        Aweme first;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ()) {
            Pair<Aweme, List<Word>> value = LIZLLL().c.getValue();
            if (value != null && (first = value.getFirst()) != null) {
                aid = first.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, aweme.getAid())) {
                Intrinsics.checkNotNull(value);
                if (LJI(value.getSecond())) {
                    return;
                }
            }
            LIZ();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C2205621BDx c2205621BDx = getCardConfig().LJIIZILJ;
        if (c2205621BDx != null && c2205621BDx.LIZ()) {
            LIZLLL().c.observe(getPageContext().getFragment(), new C507800Jp1(new ALambdaS930S0100000_46(this, 90)));
            LIZLLL().a.observe(getPageContext().getFragment(), new C507800Jp1(new ALambdaS930S0100000_46(this, 91)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJI(List<Word> list) {
        boolean z;
        int i;
        if (list.isEmpty()) {
            return false;
        }
        float fLIZJ = C2204521B9r.LIZJ(this, getAweme());
        if (0.0f <= fLIZJ && fLIZJ <= 0.75f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 1;
        } else if (fLIZJ > 0.75f && fLIZJ <= 1.0f) {
            i = 2;
        } else {
            i = 3;
        }
        if (list.size() < i) {
            return false;
        }
        View rootView = getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        if (ViewExtensionKt.LIZ(viewGroup).isEmpty()) {
            LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d10f6, viewGroup);
        }
        View viewFindViewById = findViewById(R.id.content_container);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: X.04fr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1199204fr.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1199204fr viewOnClickListenerC1199204fr, View view) {
                    String simpleName;
                    viewOnClickListenerC1199204fr.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1199204fr.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.car.ba.sea.SearchSugWordsPresenter$showCardSugWords$1$1", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_card_base_search_SearchSugWordsPresenter$showCardSugWords$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewFindViewById, new View.OnLongClickListener() { // from class: X.050e
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13245050e.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13245050e viewOnLongClickListenerC13245050e, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13245050e.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.car.ba.sea.SearchSugWordsPresenter$showCardSugWords$1$2", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_card_base_search_SearchSugWordsPresenter$showCardSugWords$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC13245050e.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        TextView[] textViewArr = {findViewById(R.id._3ci_res_0x7f0abebe), findViewById(R.id._3cj_res_0x7f0abebf), findViewById(R.id._3ck_res_0x7f0abec0)};
        StringsKt.clear(this.c);
        int i2 = 0;
        int i3 = 0;
        do {
            final C041G c041g = textViewArr[i2];
            int i4 = i3 + 1;
            if (i3 <= i - 1) {
                final Word word = list.get(i3);
                if (c041g != 0) {
                    c041g.setText(word.getWord());
                    final int i5 = i3;
                    final int i6 = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c041g, new View.OnClickListener() { // from class: X.1BDw
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC2205611BDw.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC2205611BDw viewOnClickListenerC2205611BDw, View view) {
                            String simpleName;
                            String aid;
                            String word2;
                            String id;
                            String imprId;
                            String str;
                            String str2;
                            if (!NoDoubleClickUtils.isDoubleClick(c041g)) {
                                C1BBI ctx = C1BBR.LJ(this);
                                StringBuilder showQueryList = this.c;
                                String word3 = word.getWord();
                                Intrinsics.checkNotNullParameter(ctx, "ctx");
                                Intrinsics.checkNotNullParameter(showQueryList, "showQueryList");
                                Aweme aweme = ctx.LIZ;
                                if (aweme != null) {
                                    String str3 = "0";
                                    if (!C1BCM.LJIJ(aweme)) {
                                        str = "0";
                                    } else {
                                        str = ProfileManager.VERSION;
                                    }
                                    if (!C1BCM.LJIILL(aweme)) {
                                        str2 = "0";
                                    } else {
                                        str2 = ProfileManager.VERSION;
                                    }
                                    if (C1BCM.LJI(aweme)) {
                                        str3 = ProfileManager.VERSION;
                                    }
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                                    C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
                                    C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
                                    eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                                    eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
                                    eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
                                    eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
                                    eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                                    eventMapBuilderNewBuilder.appendParam("show_query_list", showQueryList);
                                    eventMapBuilderNewBuilder.appendParam("query", word3);
                                    eventMapBuilderNewBuilder.appendParam("show_type", "detail_page_return");
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_querys_after_feed_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobSugWordsClick", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Ljava/lang/CharSequence;Ljava/lang/String;)V", ProfileManager.VERSION);
                                }
                                C1BBI ctx2 = C1BBR.LJ(this);
                                int i7 = i5;
                                int i8 = i6;
                                Word word4 = word;
                                Intrinsics.checkNotNullParameter(ctx2, "ctx");
                                Aweme aweme2 = ctx2.LIZ;
                                if (aweme2 != null) {
                                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
                                    C1BBR.LIZ(eventMapBuilderNewBuilder2, ctx2);
                                    C1BBR.LIZJ(eventMapBuilderNewBuilder2, ctx2);
                                    eventMapBuilderNewBuilder2.appendParam("client_rank", C1BB9.LIZ(ctx2, C1BCM.LJIILLIIL(aweme2)));
                                    eventMapBuilderNewBuilder2.appendParam("card_type", C1BB9.LIZIZ(ctx2.LIZJ));
                                    eventMapBuilderNewBuilder2.appendParam("words_source", "homepage_feed_client_query_after_feed");
                                    eventMapBuilderNewBuilder2.appendParam("words_position", String.valueOf(i7));
                                    if (word4 != null) {
                                        word2 = word4.getWord();
                                    } else {
                                        word2 = null;
                                    }
                                    eventMapBuilderNewBuilder2.appendParam("words_content", word2);
                                    eventMapBuilderNewBuilder2.appendParam("search_position", ctx2.LJI.getEventType());
                                    eventMapBuilderNewBuilder2.appendParam("enter_group_id", aweme2.getAid());
                                    if (word4 != null) {
                                        id = word4.getId();
                                    } else {
                                        id = null;
                                    }
                                    eventMapBuilderNewBuilder2.appendParam("group_id", id);
                                    if (word4 != null) {
                                        imprId = word4.getImprId();
                                    } else {
                                        imprId = null;
                                    }
                                    eventMapBuilderNewBuilder2.appendParam("impr_id", imprId);
                                    eventMapBuilderNewBuilder2.appendParam("words_num", String.valueOf(i8));
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobQueryClick", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;IILcom/ss/android/ugc/aweme/discover/model/suggest/Word;)V", ProfileManager.VERSION);
                                }
                                SearchSugWordsPresenter searchSugWordsPresenter = this;
                                Word word5 = word;
                                String value = searchSugWordsPresenter.getPageContext().getScene().getValue();
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(searchSugWordsPresenter.getPageContext().getContext(), "//search");
                                smartRouteBuildRoute.withParam("keyword", word5.getWord());
                                smartRouteBuildRoute.withParam("search_from", "homepage_feed_client_query_after_feed");
                                smartRouteBuildRoute.withParam("needBack2Origin", 1);
                                smartRouteBuildRoute.withParam("search_qrec_impr_id", word5.getImprId());
                                smartRouteBuildRoute.withParam("comment_word_query_id", word5.getId());
                                smartRouteBuildRoute.withParam("enter_from", value);
                                Aweme aweme3 = searchSugWordsPresenter.getAweme();
                                if (aweme3 != null) {
                                    aid = aweme3.getAid();
                                } else {
                                    aid = null;
                                }
                                smartRouteBuildRoute.withParam("group_id", aid);
                                smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                                smartRouteBuildRoute.open();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC2205611BDw.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.car.ba.sea.SearchSugWordsPresenter$showCardSugWords$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_card_base_search_SearchSugWordsPresenter$showCardSugWords$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    c041g.setVisibility(0);
                }
                if (this.c.length() > 0) {
                    this.c.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                this.c.append(String.valueOf(word.getWord()));
                C1BBI ctx = C1BBR.LJ(this);
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Aweme aweme = ctx.LIZ;
                if (aweme != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
                    C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
                    eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
                    eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                    eventMapBuilderNewBuilder.appendParam("words_source", "homepage_feed_client_query_after_feed");
                    eventMapBuilderNewBuilder.appendParam("words_position", String.valueOf(i3));
                    eventMapBuilderNewBuilder.appendParam("words_content", word.getWord());
                    eventMapBuilderNewBuilder.appendParam("search_position", ctx.LJI.getEventType());
                    eventMapBuilderNewBuilder.appendParam("enter_group_id", aweme.getAid());
                    eventMapBuilderNewBuilder.appendParam("group_id", word.getId());
                    eventMapBuilderNewBuilder.appendParam("impr_id", word.getImprId());
                    eventMapBuilderNewBuilder.appendParam("words_num", String.valueOf(i));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobQueryShow", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;IILcom/ss/android/ugc/aweme/discover/model/suggest/Word;)V", ProfileManager.VERSION);
                }
            } else if (c041g != 0) {
                c041g.setVisibility(8);
            }
            i2++;
            i3 = i4;
        } while (i2 < 3);
        View viewFindViewById2 = findViewById(R.id.nm4);
        C2ViewHelper.LIZ.getClass();
        C2ViewHelper.LJI(viewFindViewById2, 2);
        if (viewFindViewById2 != null) {
            ViewExtensionsKt.expandTouchArea(viewFindViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS57S0200000_46(viewFindViewById2, this, 1));
        }
        ViewGroup viewGroupLIZIZ = LIZIZ();
        if (viewGroupLIZIZ != null) {
            viewGroupLIZIZ.setVisibility(0);
        }
        C2CardSuggestWordsVM c2CardSuggestWordsVMLIZLLL = LIZLLL();
        String string = this.c.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c2CardSuggestWordsVMLIZLLL.getClass();
        c2CardSuggestWordsVMLIZLLL.h = string;
        LJ();
        return true;
    }
}
