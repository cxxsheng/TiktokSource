package kotlin.jvm.internal;

import X.C0Y11;
import X.C0ZC0;
import X.C861140XjZ;
import X.C866380Xs1;
import X.C873210Y7g;
import X.C885400Yhb;
import X.C895760YyJ;
import X.C896070Yyo;
import X.C898510Z6o;
import X.C898700Z7h;
import X.InterfaceC1168100gOT;
import X.InterfaceC1168590gPG;
import X.InterfaceC872300Y3t;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionCollectPresenter;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.LiveDeleteCardUseIndex;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchGeneralForceOnlyLynxTemplatePreloadExp;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.SearchPreloadForecastOptimize;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.preload.SearchPreloadForecastModel;
import com.ss.android.ugc.aweme.utils.EmptySpannable;
import com.ss.android.ugc.aweme.xsearch.horizontal.SearchVideoHorizontalViewHolder;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes15.dex */
public class ALambdaS140S0400000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        ContainerIntermediateFragment containerIntermediateFragment = (ContainerIntermediateFragment) aLambdaS140S0400000_21.l3;
        return C895760YyJ.LIZ(containerIntermediateFragment, (Context) aLambdaS140S0400000_21.l0, (C896070Yyo) aLambdaS140S0400000_21.l2, (InterfaceC1168590gPG) aLambdaS140S0400000_21.l1, ((InterfaceC1168100gOT) containerIntermediateFragment.f.getValue()).LJJ((Context) aLambdaS140S0400000_21.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        if (((SearchPreloadForecastModel) aLambdaS140S0400000_21.l1).getOnlyPreloadTemplate() != 1) {
            Lazy lazy = SearchGeneralForceOnlyLynxTemplatePreloadExp.LIZ;
            if (!((Boolean) SearchGeneralForceOnlyLynxTemplatePreloadExp.LIZ.getValue()).booleanValue()) {
                ((SearchPreloadForecastOptimize) aLambdaS140S0400000_21.l3).LIZLLL(new Pair<>((SearchPreloadForecastModel) aLambdaS140S0400000_21.l1, aLambdaS140S0400000_21.l0), (C898700Z7h) aLambdaS140S0400000_21.l2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        FeedStructModel anchor;
        FeedStructModel feedStructModelM1036getParent;
        CopyOnWriteArrayList<FeedStructModel> children;
        if (((Boolean) LiveDeleteCardUseIndex.LIZ.getValue()).booleanValue()) {
            List list = (List) aLambdaS140S0400000_21.l3;
            BusinessDataItem businessDataItem = (BusinessDataItem) aLambdaS140S0400000_21.l0;
            Intrinsics.checkNotNull(businessDataItem);
            list.add(businessDataItem);
        } else {
            ((ListIterator) aLambdaS140S0400000_21.l2).remove();
        }
        String dataId = ((BusinessDataItem) aLambdaS140S0400000_21.l0).getDataId();
        if (dataId != null && (anchor = FlatFeedModelToListHelperKt.LJIIIIZZ((C898510Z6o) aLambdaS140S0400000_21.l1).LJ(dataId).getAnchor()) != null && (feedStructModelM1036getParent = anchor.m1036getParent()) != null && (children = feedStructModelM1036getParent.getChildren()) != null) {
            return Boolean.valueOf(children.remove(anchor));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
        int i;
        if (((Aweme) aLambdaS140S0400000_21.l0).isCollected()) {
            CollectHelper.sendUnCollectEvent$default((CollectHelper) aLambdaS140S0400000_21.l2, null, null, 3, null);
        } else {
            CollectHelper.sendCollectEvent$default((CollectHelper) aLambdaS140S0400000_21.l2, null, null, 3, null);
        }
        if (((Aweme) aLambdaS140S0400000_21.l0).isCollected()) {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
            i = 0;
        } else {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
            i = 1;
        }
        ((C866380Xs1) aLambdaS140S0400000_21.l3).getMAwemeService().LJIILL((Aweme) aLambdaS140S0400000_21.l0, i, collectEventReason);
        ((CollectActionPresenter) aLambdaS140S0400000_21.l1).sendRequest(2, ((Aweme) aLambdaS140S0400000_21.l0).getAid(), Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        if (C0ZC0.LIZ[((EmptySpannable.EmptyType) aLambdaS140S0400000_21.l3).ordinal()] == 1) {
            Context context = (Context) aLambdaS140S0400000_21.l0;
            final Function2 function2 = (Function2) aLambdaS140S0400000_21.l2;
            final FilterOption filterOption = (FilterOption) aLambdaS140S0400000_21.l1;
            OnActivityResultCallback onActivityResultCallback = new OnActivityResultCallback() { // from class: X.0ZC1
                @Override // com.bytedance.router.OnActivityResultCallback
                public final void onActivityResult(int i, int i2, Intent intent) {
                    if (i == 312 && C2397761Imx.LIZIZ.hasViewHistoryPermission()) {
                        function2.invoke(0, filterOption);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(context, "context");
            SmartRouter.buildRoute(context, "//setting/common").open(312, onActivityResultCallback);
        } else {
            Context context2 = (Context) aLambdaS140S0400000_21.l0;
            Intrinsics.checkNotNullParameter(context2, "context");
            SmartRouter.buildRoute(context2, "//setting/common").open(312, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((SearchVideoHorizontalViewHolder) aLambdaS140S0400000_21.l3).l);
        View view = (View) aLambdaS140S0400000_21.l1;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup parent = (ViewGroup) view;
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) aLambdaS140S0400000_21.l0;
        C0Y11 c0y11 = (C0Y11) aLambdaS140S0400000_21.l2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d324c, parent);
        TextView textView = new C885400Yhb(viewLIZJ).a;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C873210Y7g c873210Y7g = new C873210Y7g(new C885400Yhb(viewLIZJ), interfaceC872300Y3t, c0y11);
        ((SearchVideoHorizontalViewHolder) aLambdaS140S0400000_21.l3).l.addView(c873210Y7g.LJIILL());
        ((SearchVideoHorizontalViewHolder) aLambdaS140S0400000_21.l3).Qf(c873210Y7g);
        c873210Y7g.LJIJ().k = (SearchVideoHorizontalViewHolder) aLambdaS140S0400000_21.l3;
        ((SearchVideoHorizontalViewHolder) aLambdaS140S0400000_21.l3).n = true;
        return c873210Y7g;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S0400000_21 aLambdaS140S0400000_21) {
        Map mapYk1;
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
        HotListStruct hotListStruct;
        HashMap<String, String> extra;
        boolean zIsCollected = ((Aweme) aLambdaS140S0400000_21.l0).isCollected();
        if (((InteractionCollectPresenter) aLambdaS140S0400000_21.l3).getQContext().vmOfManager(C861140XjZ.class) != null) {
            mapYk1 = C861140XjZ.Yk1((SearchCardParams) aLambdaS140S0400000_21.l2, (Aweme) aLambdaS140S0400000_21.l0, ((SearchCardParams) aLambdaS140S0400000_21.l2).LIZJ());
        } else {
            mapYk1 = null;
        }
        EventTrackingUtils.mergeBtmReportParams(mapYk1, SearchBtmProvider.INSTANCE.getCardCollectButtonBtm((Aweme) aLambdaS140S0400000_21.l0), ((CollectView) aLambdaS140S0400000_21.l1).getRootView());
        EventTrackingUtils.mergeSearchParamsFromDcm(mapYk1, ((Aweme) aLambdaS140S0400000_21.l0).getDcmInfo(), Boolean.FALSE);
        Aweme aweme = ((SearchCardParams) aLambdaS140S0400000_21.l2).f8617m;
        if (aweme != null && (hotListStruct = aweme.getHotListStruct()) != null && (extra = hotListStruct.getExtra()) != null && mapYk1 != null) {
            mapYk1.putAll(extra);
        }
        if (zIsCollected) {
            CollectHelper collectHelper = ((InteractionCollectPresenter) aLambdaS140S0400000_21.l3).j;
            if (collectHelper != null) {
                CollectHelper.sendUnCollectEvent$default(collectHelper, null, mapYk1, 1, null);
            }
        } else {
            CollectHelper collectHelper2 = ((InteractionCollectPresenter) aLambdaS140S0400000_21.l3).j;
            if (collectHelper2 != null) {
                CollectHelper.sendCollectEvent$default(collectHelper2, null, mapYk1, 1, null);
            }
        }
        IAwemeService iAwemeService = ((InteractionCollectPresenter) aLambdaS140S0400000_21.l3).l;
        Aweme aweme2 = (Aweme) aLambdaS140S0400000_21.l0;
        int i = !zIsCollected ? 1 : 0;
        if (zIsCollected) {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
        } else {
            collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
        }
        iAwemeService.LJIILL(aweme2, i, collectEventReason);
        CollectActionPresenter collectActionPresenter = ((InteractionCollectPresenter) aLambdaS140S0400000_21.l3).k;
        if (collectActionPresenter != null) {
            collectActionPresenter.sendRequest(2, ((Aweme) aLambdaS140S0400000_21.l0).getAid(), Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0400000_21(Aweme aweme, InteractionCollectPresenter interactionCollectPresenter, SearchCardParams searchCardParams, CollectView collectView, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l3 = interactionCollectPresenter;
        this.l2 = searchCardParams;
        this.l1 = collectView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0400000_21(List list, List<BusinessDataItem> list2, BusinessDataItem businessDataItem, ListIterator<BusinessDataItem> listIterator, C898510Z6o c898510Z6o) {
        super(0);
        this.$t = c898510Z6o;
        this.l3 = list;
        this.l0 = list2;
        this.l2 = businessDataItem;
        this.l1 = listIterator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS140S0400000_21(EmptySpannable.EmptyType emptyType, EmptySpannable.EmptyType emptyType2, Context context, Function2<? super Integer, ? super FilterOption, Unit> function2, FilterOption filterOption) {
        super(0);
        this.$t = filterOption;
        this.l3 = emptyType;
        this.l0 = emptyType2;
        this.l2 = context;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0400000_21(ContainerIntermediateFragment containerIntermediateFragment, Context context, C896070Yyo c896070Yyo, InterfaceC1168590gPG interfaceC1168590gPG, int i) {
        super(0);
        this.$t = i;
        this.l3 = containerIntermediateFragment;
        this.l0 = context;
        this.l2 = c896070Yyo;
        this.l1 = interfaceC1168590gPG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0400000_21(Aweme aweme, CollectHelper collectHelper, C866380Xs1 c866380Xs1, CollectActionPresenter collectActionPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l2 = collectHelper;
        this.l3 = c866380Xs1;
        this.l1 = collectActionPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0400000_21(SearchPreloadForecastModel searchPreloadForecastModel, SearchPreloadForecastOptimize searchPreloadForecastOptimize, Object obj, C898700Z7h c898700Z7h, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchPreloadForecastModel;
        this.l3 = searchPreloadForecastOptimize;
        this.l0 = obj;
        this.l2 = c898700Z7h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0400000_21(SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder, View view, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, int i) {
        super(0);
        this.$t = i;
        this.l3 = searchVideoHorizontalViewHolder;
        this.l1 = view;
        this.l0 = interfaceC872300Y3t;
        this.l2 = c0y11;
    }
}
