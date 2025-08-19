package com.ss.android.ugc.aweme.base.card;

import X.AbstractC869170XwW;
import X.C09CR;
import X.C0Y1F;
import X.C0YYD;
import X.C1181120gjT;
import X.C1219990hkA;
import X.C860570Xie;
import X.C861150Xja;
import X.C862270XlO;
import X.C862290XlQ;
import X.C863600XnX;
import X.C864380Xon;
import X.C864720XpL;
import X.C864750XpO;
import X.C865370XqO;
import X.C865830Xr8;
import X.C868440XvL;
import X.C868960XwB;
import X.C869760XxT;
import X.C869770XxU;
import X.C886210Yiu;
import X.InterfaceC861170Xjc;
import X.InterfaceC863380XnB;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC887490Yky;
import X.InterfaceC887930Ylg;
import X.InterfaceC888890YnE;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.GsonKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.SearchVideoRootModule;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.experiment.SearchQuickFixPlay2;
import com.ss.android.ugc.aweme.base.experiment.SearchQuickViewCB;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoPlayWayWithAutoAfterPatchExp;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnTypeMobFixExp;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.TimeSource;

/* loaded from: classes15.dex */
public class SearchVideoVH extends AbstractC869170XwW implements InterfaceC887450Yku, InterfaceC887490Yky, InterfaceC888890YnE, IPatchSupportedViewHolder {
    public final Lazy c;
    public final Lazy d;
    public final QUIManager e;
    public final SearchVideoRootModule f;
    public final boolean g;

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLLLLLLZIL(BaseFlowFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ Boolean hasLynxLoaded() {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPatchDataMerged(int i, DynamicPatch dynamicPatch, Map map) {
        IPatchSupportedViewHolder.CC.$default$onPatchDataMerged(this, i, dynamicPatch, map);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPositionChanged(int i, DynamicPatch dynamicPatch) {
        IPatchSupportedViewHolder.CC.$default$onPositionChanged(this, i, dynamicPatch);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onSSRPatchUpdate(Map map) {
        IPatchSupportedViewHolder.CC.$default$onSSRPatchUpdate(this, map);
    }

    public boolean i2() {
        return this.g;
    }

    public QUIModule j2() {
        return this.f;
    }

    @Override // X.C0YVT
    public final InterfaceC887930Ylg LLIIIZ() {
        return this.a.r;
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        if (C862270XlO.LIZIZ) {
            return null;
        }
        return (IFeedbackEntrance) this.c.getValue();
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return (IFeedbackEntrance) this.d.getValue();
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        if (C862270XlO.LIZIZ) {
            C864380Xon c864380Xon = this.a.S;
            if (c864380Xon != null) {
                return c864380Xon.LJ;
            }
            return null;
        }
        return (IFeedbackEntrance) this.c.getValue();
    }

    public final void m2() {
        this.e.unbind(j2().getClass());
        KeyEvent.Callback callback = this.itemView;
        if (callback instanceof GraduallyRenderCard) {
            Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard");
            ((GraduallyRenderCard) callback).recycleViews();
        }
    }

    public final void o2() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(this.e, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH);
        }
        C868440XvL c868440XvLLIZ = C860570Xie.LIZ(this.e);
        if (c868440XvLLIZ != null) {
            c868440XvLLIZ.Zk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void resumePlayAfterPatch() {
        QLiveData<Unit> qLiveData;
        if (!SearchQuickFixPlay2.LIZIZ) {
            return;
        }
        String strLIZ = C0YYD.LIZ(this.a.f8617m);
        if (SearchVideoPlayWayWithAutoAfterPatchExp.isEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[resumePlayAfterPatch] super ");
            sb.append(strLIZ);
            C1181120gjT.LIZ("SearchVideoVH", StringBuilderCache.release(sb));
            IPatchSupportedViewHolder.CC.$default$resumePlayAfterPatch(this);
            return;
        }
        int i = this.a.p;
        C865370XqO c865370XqO = (C865370XqO) C09CR.LIZ(this.e, C865370XqO.class);
        Integer numValueOf = null;
        if (c865370XqO != null) {
            qLiveData = c865370XqO.A;
        } else {
            qLiveData = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[resumePlayAfterPatch] position:");
        sb2.append(i);
        sb2.append(" playVideoLv:");
        if (qLiveData != null) {
            numValueOf = Integer.valueOf(qLiveData.hashCode());
        }
        sb2.append(numValueOf);
        sb2.append(' ');
        sb2.append(strLIZ);
        C1181120gjT.LIZ("SearchVideoVH", StringBuilderCache.release(sb2));
        if (i != 0 || qLiveData == null) {
            return;
        }
        qLiveData.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        QLiveData<InterfaceC861170Xjc> qLiveData;
        C868440XvL c868440XvL = (C868440XvL) C09CR.LIZ(this.e, C868440XvL.class);
        if (c868440XvL != null && (qLiveData = c868440XvL.b) != null) {
            qLiveData.setValue(null);
        }
    }

    public static void l2(C869760XxT c869760XxT, FrameLayout frameLayout) {
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388629;
            ImageView imageViewLIZ = C869770XxU.LIZ(layoutParams, false);
            frameLayout.addView(imageViewLIZ);
            C869760XxT.LJFF(c869760XxT, imageViewLIZ, null, 6);
        }
    }

    public final void k2(C869760XxT c869760XxT, LinearLayout linearLayout) {
        if (linearLayout != null) {
            ImageView imageViewLIZ = C869770XxU.LIZ(new LinearLayout.LayoutParams(-2, -2), false);
            linearLayout.addView(imageViewLIZ);
            C869760XxT.LJFF(c869760XxT, imageViewLIZ, null, 6);
            c869760XxT.LJIIIZ(new WeakReference<>(linearLayout), new WeakReference<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.kor)), new WeakReference<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.tv_user_name)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoVH(View itemView, SearchCardParams params) {
        super(itemView, params);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 11));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 12));
        QUIManager qUIManager = new QUIManager();
        this.e = qUIManager;
        this.f = new SearchVideoRootModule(itemView, params);
        this.g = C862290XlQ.LIZIZ;
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            int i = C864720XpL.LJIJJ;
            C864750XpO.LIZ(itemView);
            params.f8615J = new C864720XpL(itemView);
        }
        qUIManager.setBindListener(new QIManagerBindListener() { // from class: X.0XwM
            @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
            public final void onBindInnerFinish() {
            }
        });
        long jM3480markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m3480markNowz9LOYto();
        QUIModule qUIModuleJ2 = j2();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(qUIModuleJ2, context, params.a.fragment(), i2());
        long jM3485elapsedNowUwyO8pc = TimeSource.Monotonic.ValueTimeMark.m3485elapsedNowUwyO8pc(jM3480markNowz9LOYto);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init time cost : ");
        sb.append(Duration.m3359getInWholeMillisecondsimpl(jM3485elapsedNowUwyO8pc));
        StringBuilderCache.release(sb);
        if (SearchQuickViewCB.LIZIZ || (this instanceof C868960XwB)) {
            itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XwA
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.a.o2();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
                    Intrinsics.checkNotNullParameter(v, "v");
                    CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(this.a.e, CardLifeCycle.class);
                    if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
                        qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
                    }
                }
            });
        }
    }

    public final void h2(SearchMixFeed data, int i) {
        GraduallyRenderCard graduallyRenderCard;
        Intrinsics.checkNotNullParameter(data, "data");
        System.currentTimeMillis();
        KeyEvent.Callback callback = this.itemView;
        C865830Xr8 config = null;
        if ((callback instanceof GraduallyRenderCard) && (graduallyRenderCard = (GraduallyRenderCard) callback) != null) {
            graduallyRenderCard.setShouldGraduallyRender(C1219990hkA.LIZ);
        }
        C868440XvL c868440XvLLIZ = C860570Xie.LIZ(this.e);
        if (c868440XvLLIZ != null) {
            ((HashSet) c868440XvLLIZ.c).clear();
        }
        this.a.f8618t.LIZ.clear();
        this.a.n = data.getCommentList();
        this.a.o = data.getLikeList();
        SearchCardParams searchCardParams = this.a;
        searchCardParams.D = data;
        searchCardParams.LJI(data.getAweme());
        SearchCardParams searchCardParams2 = this.a;
        searchCardParams2.p = i;
        String generalCardName = data.getGeneralCardName();
        if (generalCardName == null) {
            generalCardName = "";
        }
        searchCardParams2.A = generalCardName;
        if (SearchMultiColumnOptV1.LIZ()) {
            this.a.q = C0Y1F.LIZ(data.getCardUiInfo());
        } else if (SearchColumnTypeMobFixExp.LIZIZ) {
            this.a.q = "single";
        } else {
            SearchCardParams searchCardParams3 = this.a;
            Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
            searchCardParams3.q = C886210Yiu.LIZJ(data, C886210Yiu.LIZIZ(this.itemView.getContext()));
        }
        InterfaceC863380XnB interfaceC863380XnBLIZLLL = new C863600XnX().LIZ(this.a);
        SearchCardParams searchCardParams4 = this.a;
        if (interfaceC863380XnBLIZLLL != null) {
            config = interfaceC863380XnBLIZLLL.getConfig();
        }
        searchCardParams4.b = config;
        this.e.bind(j2().getClass(), this.a);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLILL(int i, BaseFlowFeed data, Map<Object, Set<String>> dirtyFields) {
        QLiveData<Pair<Map<Object, Set<String>>, Aweme>> qLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        System.currentTimeMillis();
        if (GsonKt.INSTANCE.isFieldDirty(dirtyFields, data.getAweme(), AFLambdaS356S0000000_4.get$arr$(182))) {
            this.a.LJI(data.getAweme());
            this.e.bind(j2().getClass(), this.a);
            return;
        }
        Set<String> set = dirtyFields.get(data.getAweme());
        Aweme aweme = data.getAweme();
        if (set != null && aweme != null) {
            this.a.LJI(aweme);
            QUIManager uimanager = this.e;
            Intrinsics.checkNotNullParameter(uimanager, "uimanager");
            C861150Xja c861150Xja = (C861150Xja) C09CR.LIZ(uimanager, C861150Xja.class);
            if (c861150Xja != null && (qLiveData = c861150Xja.a) != null) {
                qLiveData.postValue(new Pair<>(dirtyFields, aweme));
            }
            C0YYD.LIZ(aweme);
        }
    }
}
