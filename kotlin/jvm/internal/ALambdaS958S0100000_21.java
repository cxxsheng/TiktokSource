package kotlin.jvm.internal;

import X.C09CR;
import X.C0YGE;
import X.C0YK7;
import X.C0YK8;
import X.C0Z10;
import X.C0Z12;
import X.C0ZAP;
import X.C0ZAQ;
import X.C0ZC7;
import X.C1172030gUo;
import X.C1178790gfi;
import X.C1554270qRK;
import X.C1678580tfp;
import X.C861140XjZ;
import X.C861570XkG;
import X.C875110YEo;
import X.C875450YFw;
import X.InterfaceC2295641Emd;
import X.InterfaceC889820Yoj;
import X.InterfaceC898080Z4x;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchSlidesPhotosPresenter;
import com.ss.android.ugc.aweme.base.module.videoabstract.SearchVideoAbstractSummaryDelegate;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.LiveProductCard;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveDelegate;
import com.ss.android.ugc.aweme.commercialize.search.view.LiveMultiProductCardView;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter;
import com.ss.android.ugc.aweme.discover.discuss.module.GeneralCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.v;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalStatusViewModule;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchLiveShopCardViewHolder;
import com.ss.android.ugc.aweme.search.common.view.ECSearchLiveShopFlagShipRateView;
import com.ss.android.ugc.aweme.search.dynamic.ability.ad.AdDelegateAbility;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LiveReplayMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkEpisodeEndPageShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveWindowCoverClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveWindowDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveWindowShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.videoabstract.SearchVideoAbstractDialogFragment;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNoteEvent;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNotesDelegate;
import com.ss.android.ugc.aweme.super_brand.holder.SearchAdCommodityBrandGoodListViewHolder;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.ugc.android.cachalot.common.chunk2.PredictionManagerV2;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS958S0100000_21 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(C875110YEo c875110YEo, int i) {
        super(2);
        this.$t = i;
        this.l0 = c875110YEo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(C875450YFw c875450YFw, int i) {
        super(2);
        this.$t = i;
        this.l0 = c875450YFw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(C0YK7 c0yk7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0yk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(C0YK8 c0yk8, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0yk8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(C0ZAP c0zap, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0zap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(C0ZAQ c0zaq, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0zaq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(Fragment fragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchSlidesPhotosPresenter searchSlidesPhotosPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchSlidesPhotosPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchVideoAbstractSummaryDelegate searchVideoAbstractSummaryDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchVideoAbstractSummaryDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchAdLiveDelegate searchAdLiveDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAdLiveDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchGridCommodityAdapter searchGridCommodityAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchGridCommodityAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(GeneralCommentBottomBarModule generalCommentBottomBarModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = generalCommentBottomBarModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(DefaultBulletContainer defaultBulletContainer, int i) {
        super(2);
        this.$t = i;
        this.l0 = defaultBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchMixVideoViewHolder searchMixVideoViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchMixVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(StatusViewModule statusViewModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = statusViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchLiveReplayViewHolder searchLiveReplayViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchLiveReplayViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchLiveViewHolderV2 searchLiveViewHolderV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchLiveViewHolderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(v vVar, int i) {
        super(2);
        this.$t = i;
        this.l0 = vVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(LiveLogParam liveLogParam, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveLogParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchAiOriginalStatusViewModule searchAiOriginalStatusViewModule, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAiOriginalStatusViewModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(KiwiDefaultBulletContainer kiwiDefaultBulletContainer, int i) {
        super(2);
        this.$t = i;
        this.l0 = kiwiDefaultBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(ECSearchResultListPresenter eCSearchResultListPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCSearchResultListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(ECSearchLiveShopCardViewHolder eCSearchLiveShopCardViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCSearchLiveShopCardViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(ECSearchLiveShopFlagShipRateView eCSearchLiveShopFlagShipRateView, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCSearchLiveShopFlagShipRateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(LiveReplayMobEvent liveReplayMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveReplayMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(LivesdkLiveShowMobEvent livesdkLiveShowMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = livesdkLiveShowMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchResultShowMobEvent searchResultShowMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultShowMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(VsLiveSdkEpisodeEndPageShowMobEvent vsLiveSdkEpisodeEndPageShowMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = vsLiveSdkEpisodeEndPageShowMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(VsLiveSdkLiveWindowCoverClickMobEvent vsLiveSdkLiveWindowCoverClickMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = vsLiveSdkLiveWindowCoverClickMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(VsLiveSdkLiveWindowShowMobEvent vsLiveSdkLiveWindowShowMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = vsLiveSdkLiveWindowShowMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchVideoNotesDelegate searchVideoNotesDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchVideoNotesDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchAdCommodityBrandGoodListViewHolder searchAdCommodityBrandGoodListViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAdCommodityBrandGoodListViewHolder;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder searchAdCommodityBrandGoodListViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchAdCommodityBrandGoodListViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(PredictionManagerV2 predictionManagerV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = predictionManagerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(AdDelegateAbility adDelegateAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = adDelegateAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(SearchResultClickMobEvent searchResultClickMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultClickMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer kiwiDefaultBulletContainer, int i) {
        super(2);
        this.$t = i;
        this.l0 = kiwiDefaultBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(VsLiveSdkLiveWindowDurationMobEvent vsLiveSdkLiveWindowDurationMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = vsLiveSdkLiveWindowDurationMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS958S0100000_21(VsLiveSdkLiveShowMobEvent vsLiveSdkLiveShowMobEvent, int i) {
        super(2);
        this.$t = i;
        this.l0 = vsLiveSdkLiveShowMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS958S0100000_21(InterfaceC2295641Emd interfaceC2295641Emd, InterfaceC2295641Emd<T> interfaceC2295641Emd2) {
        super(2);
        this.$t = interfaceC2295641Emd2;
        this.l0 = interfaceC2295641Emd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((C875110YEo) aLambdaS958S0100000_21.l0).z2(((Number) obj).intValue(), (SearchCommodityAwemeExtra) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String name = (String) obj;
        JSONObject params = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer) aLambdaS958S0100000_21.l0).LJJIJL(name, params);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String name = (String) obj;
        JSONObject params = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((DefaultBulletContainer) aLambdaS958S0100000_21.l0).LJJZZI(name, params);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((LiveLogParam) aLambdaS958S0100000_21.l0).LIZJ(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultClickMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((LiveReplayMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((LiveReplayMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((VsLiveSdkLiveWindowDurationMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultClickMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((LivesdkLiveShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultClickMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((VsLiveSdkLiveWindowCoverClickMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((VsLiveSdkEpisodeEndPageShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultClickMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((VsLiveSdkLiveShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((VsLiveSdkLiveShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        LiveProductCard info = (LiveProductCard) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        SearchAdLiveDelegate searchAdLiveDelegate = (SearchAdLiveDelegate) aLambdaS958S0100000_21.l0;
        searchAdLiveDelegate.LJIIJJI = iIntValue;
        searchAdLiveDelegate.LJIIJ = info;
        LiveMultiProductCardView liveMultiProductCardView = searchAdLiveDelegate.LIZLLL;
        if (liveMultiProductCardView != null) {
            liveMultiProductCardView.performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((VsLiveSdkLiveWindowShowMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((SearchResultClickMobEvent) aLambdaS958S0100000_21.l0).LJJI(k, v);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String name = (String) obj;
        JSONObject params = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((KiwiDefaultBulletContainer) aLambdaS958S0100000_21.l0).LJII(name, params);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        SmartImageView smartImageView = ((ECSearchLiveShopCardViewHolder) aLambdaS958S0100000_21.l0).g;
        if (smartImageView != null && (layoutParams = smartImageView.getLayoutParams()) != null) {
            layoutParams.width = iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((ECSearchLiveShopFlagShipRateView) aLambdaS958S0100000_21.l0).getScoreBgDraweeView().getLayoutParams().width = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        SearchAggregateCommodity data = (SearchAggregateCommodity) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        return ((SearchGridCommodityAdapter) aLambdaS958S0100000_21.l0).LLZLLLL(data, iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
            FragmentBundleDataDelegateKt.put((Bundle) aLambdaS958S0100000_21.l0, str, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        FilterOption filterOption = (FilterOption) obj2;
        Fragment fragment = (Fragment) aLambdaS958S0100000_21.l0;
        if (fragment instanceof C0ZC7) {
            ((SearchFragment) fragment).kW(iIntValue, filterOption);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        return ((InterfaceC2295641Emd) aLambdaS958S0100000_21.l0).LJLJLLL(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(((C0YK7) aLambdaS958S0100000_21.l0).v2(), "good_supermarket_retail"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(((C0YK8) aLambdaS958S0100000_21.l0).v2(), "good_supermarket_retail"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        SearchCommodityAwemeExtra searchCommodityAwemeExtra;
        List list;
        int iIntValue = ((Number) obj).intValue();
        SearchUser searchUser = ((C875110YEo) aLambdaS958S0100000_21.l0).q;
        Object orNull = null;
        if (searchUser != null && (list = searchUser.commodityList) != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
        }
        if ((orNull instanceof SearchCommodityAwemeExtra) && (searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) orNull) != null) {
            ((C875110YEo) aLambdaS958S0100000_21.l0).z2(iIntValue, searchCommodityAwemeExtra);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        RequestType requestType = (RequestType) obj;
        ResponseType responseType = (ResponseType) obj2;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        if (responseType == ResponseType.CHUNK_STREAM) {
            C0Z10 c0z10 = (C0Z10) ((StatusViewModule) aLambdaS958S0100000_21.l0).j.getValue();
            if (c0z10 == null) {
                return null;
            }
            return c0z10.LLLLIIIILLL();
        }
        C0Z10 c0z102 = (C0Z10) ((StatusViewModule) aLambdaS958S0100000_21.l0).j.getValue();
        if (c0z102 == null) {
            return null;
        }
        return c0z102.m0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C0Z12 c0z12 = ((C0ZAQ) aLambdaS958S0100000_21.l0).f;
        if (c0z12 != null) {
            c0z12.c(new HashMap<>(), new C1172030gUo(SearchRequestTrigger.STATUS_VIEW_RETRY).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C0Z12 c0z12 = ((C0ZAQ) aLambdaS958S0100000_21.l0).f;
        if (c0z12 != null) {
            c0z12.c(new HashMap<>(), new C1172030gUo(SearchRequestTrigger.STATUS_VIEW_RETRY).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C0Z12 c0z12 = ((C0ZAP) aLambdaS958S0100000_21.l0).f;
        if (c0z12 != null) {
            c0z12.c(new HashMap<>(), new C1172030gUo(SearchRequestTrigger.STATUS_VIEW_RETRY).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C0Z12 c0z12 = ((C0ZAP) aLambdaS958S0100000_21.l0).f;
        if (c0z12 != null) {
            c0z12.c(new HashMap<>(), new C1172030gUo(SearchRequestTrigger.STATUS_VIEW_RETRY).LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SearchLiveReplayViewHolder searchLiveReplayViewHolder = (SearchLiveReplayViewHolder) aLambdaS958S0100000_21.l0;
        int i = SearchLiveReplayViewHolder.P;
        searchLiveReplayViewHolder.A2("live_replay_goods", (SearchCommodityAwemeExtra) obj2);
        SearchLiveReplayViewHolder searchLiveReplayViewHolder2 = (SearchLiveReplayViewHolder) aLambdaS958S0100000_21.l0;
        SearchLiveStruct searchLiveStruct = searchLiveReplayViewHolder2.o;
        if (searchLiveStruct != null) {
            searchLiveStruct.getLiveAweme();
        }
        searchLiveReplayViewHolder2.F2("click_live_replay_goods");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SearchLiveReplayViewHolder searchLiveReplayViewHolder = (SearchLiveReplayViewHolder) aLambdaS958S0100000_21.l0;
        int i = SearchLiveReplayViewHolder.P;
        searchLiveReplayViewHolder.A2("live_replay_goods", (SearchCommodityAwemeExtra) obj2);
        SearchLiveReplayViewHolder searchLiveReplayViewHolder2 = (SearchLiveReplayViewHolder) aLambdaS958S0100000_21.l0;
        SearchLiveStruct searchLiveStruct = searchLiveReplayViewHolder2.o;
        if (searchLiveStruct != null) {
            searchLiveStruct.getLiveAweme();
        }
        searchLiveReplayViewHolder2.F2("click_live_replay_goods");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SearchLiveReplayViewHolder searchLiveReplayViewHolder = (SearchLiveReplayViewHolder) aLambdaS958S0100000_21.l0;
        int i = SearchLiveReplayViewHolder.P;
        searchLiveReplayViewHolder.A2("live_replay_goods", (SearchCommodityAwemeExtra) obj2);
        SearchLiveReplayViewHolder searchLiveReplayViewHolder2 = (SearchLiveReplayViewHolder) aLambdaS958S0100000_21.l0;
        SearchLiveStruct searchLiveStruct = searchLiveReplayViewHolder2.o;
        if (searchLiveStruct != null) {
            searchLiveStruct.getLiveAweme();
        }
        searchLiveReplayViewHolder2.F2("click_live_replay_goods");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ScrollStateObserver o1 = (ScrollStateObserver) obj;
        ScrollStateObserver o2 = (ScrollStateObserver) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        Rect location = o1.getLocation();
        Rect location2 = o2.getLocation();
        if (((v) aLambdaS958S0100000_21.l0).c == 1) {
            return Integer.valueOf(location.right - location2.right);
        }
        return Integer.valueOf(location.bottom - location2.bottom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        RequestType requestType = (RequestType) obj;
        ResponseType responseType = (ResponseType) obj2;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        if (responseType == ResponseType.CHUNK_STREAM) {
            C0Z10 c0z10 = (C0Z10) ((SearchAiOriginalStatusViewModule) aLambdaS958S0100000_21.l0).l.getValue();
            if (c0z10 == null) {
                return null;
            }
            return c0z10.LLLLIIIILLL();
        }
        C0Z10 c0z102 = (C0Z10) ((SearchAiOriginalStatusViewModule) aLambdaS958S0100000_21.l0).l.getValue();
        if (c0z102 == null) {
            return null;
        }
        return c0z102.m0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String name = (String) obj;
        JSONObject params = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        if (((AdDelegateAbility) aLambdaS958S0100000_21.l0).LJIIJ() != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = ((AdDelegateAbility) aLambdaS958S0100000_21.l0).LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                interfaceC889820YojLJIIJ.sendEvent(name, params);
            }
            return Unit.INSTANCE;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        FeedStructModel i1 = (FeedStructModel) obj;
        FeedStructModel i2 = (FeedStructModel) obj2;
        Intrinsics.checkNotNullParameter(i1, "i1");
        Intrinsics.checkNotNullParameter(i2, "i2");
        Boolean boolValueOf = Boolean.valueOf(i1.equals(i2));
        PredictionManagerV2 predictionManagerV2 = (PredictionManagerV2) aLambdaS958S0100000_21.l0;
        boolean zBooleanValue = boolValueOf.booleanValue();
        String str = predictionManagerV2.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patchUpdateDate check is same, result: ");
        sb.append(zBooleanValue);
        CachalotALog.LIZIZ(str, StringBuilderCache.release(sb));
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        SearchCommodityAdGoodsInfo info = (SearchCommodityAdGoodsInfo) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        ((C875450YFw) aLambdaS958S0100000_21.l0).x2(info.getPromotionId());
        C875450YFw c875450YFw = (C875450YFw) aLambdaS958S0100000_21.l0;
        int i = iIntValue + 1;
        c875450YFw.A2(i, "click", "product_detail", true);
        c875450YFw.D2(true);
        c875450YFw.A2(i, "live_click_source", "product_detail", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        FragmentActivity fragmentActivity;
        Aweme aweme;
        View view = (View) obj;
        SearchCardParams searchCardParams = (SearchCardParams) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof MaxLinesEllipsizeEndTextView) && (maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) view) != null && maxLinesEllipsizeEndTextView.getMisLongDesc() && (fragmentActivity = ((SearchVideoAbstractSummaryDelegate) aLambdaS958S0100000_21.l0).LIZ) != null && searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            SearchVideoAbstractDialogFragment.Companion.getClass();
            SearchVideoAbstractDialogFragment searchVideoAbstractDialogFragment = new SearchVideoAbstractDialogFragment();
            searchVideoAbstractDialogFragment.setOutAweme(aweme);
            searchVideoAbstractDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "SearchVideoAbstractDialog");
            SearchVideoAbstractSummaryDelegate.LJI(searchCardParams, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        Aweme liveAweme;
        String productId;
        int iIntValue = ((Number) obj).intValue();
        SearchCommodityAwemeExtra searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) obj2;
        ((SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0).x2("live_goods", searchCommodityAwemeExtra, false);
        SearchLiveViewHolderV2 searchLiveViewHolderV2 = (SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0;
        SearchLiveStruct searchLiveStruct = searchLiveViewHolderV2.o;
        if (searchLiveStruct != null) {
            liveAweme = searchLiveStruct.getLiveAweme();
        } else {
            liveAweme = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_goods_rank", String.valueOf(iIntValue));
        if (searchCommodityAwemeExtra == null || (productId = searchCommodityAwemeExtra.getProductId()) == null) {
            productId = "";
        }
        linkedHashMap.put("clic_product_id", productId);
        searchLiveViewHolderV2.G2(liveAweme, "click_live_goods", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        Aweme liveAweme;
        String productId;
        int iIntValue = ((Number) obj).intValue();
        SearchCommodityAwemeExtra searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) obj2;
        ((SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0).x2("live_goods", searchCommodityAwemeExtra, false);
        SearchLiveViewHolderV2 searchLiveViewHolderV2 = (SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0;
        SearchLiveStruct searchLiveStruct = searchLiveViewHolderV2.o;
        if (searchLiveStruct != null) {
            liveAweme = searchLiveStruct.getLiveAweme();
        } else {
            liveAweme = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_goods_rank", String.valueOf(iIntValue));
        if (searchCommodityAwemeExtra == null || (productId = searchCommodityAwemeExtra.getProductId()) == null) {
            productId = "";
        }
        linkedHashMap.put("clic_product_id", productId);
        searchLiveViewHolderV2.G2(liveAweme, "click_live_goods", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String productId;
        int iIntValue = ((Number) obj).intValue();
        SearchCommodityAwemeExtra searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) obj2;
        ((SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0).x2("live_goods", searchCommodityAwemeExtra, true);
        Aweme liveAweme = null;
        if (iIntValue == -1) {
            SearchLiveViewHolderV2 searchLiveViewHolderV2 = (SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0;
            SearchLiveStruct searchLiveStruct = searchLiveViewHolderV2.o;
            if (searchLiveStruct != null) {
                liveAweme = searchLiveStruct.getLiveAweme();
            }
            searchLiveViewHolderV2.G2(liveAweme, "click_live_goods_more", new LinkedHashMap());
        } else {
            SearchLiveViewHolderV2 searchLiveViewHolderV22 = (SearchLiveViewHolderV2) aLambdaS958S0100000_21.l0;
            SearchLiveStruct searchLiveStruct2 = searchLiveViewHolderV22.o;
            if (searchLiveStruct2 != null) {
                liveAweme = searchLiveStruct2.getLiveAweme();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("click_goods_rank", String.valueOf(iIntValue));
            if (searchCommodityAwemeExtra == null || (productId = searchCommodityAwemeExtra.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("clic_product_id", productId);
            searchLiveViewHolderV22.G2(liveAweme, "click_live_goods", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((ECSearchLiveShopFlagShipRateView) aLambdaS958S0100000_21.l0).getShopTagDraweeView().getLayoutParams().width = iIntValue;
        SmartImageView scoreBgDraweeView = ((ECSearchLiveShopFlagShipRateView) aLambdaS958S0100000_21.l0).getScoreBgDraweeView();
        if (scoreBgDraweeView != null) {
            ViewGroup.LayoutParams layoutParams = scoreBgDraweeView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.leftMargin = iIntValue - DimensUtilKt.LIZIZ(2);
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scoreBgDraweeView, marginLayoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String microAppUrl;
        SearchCommodityAdGoodsInfo info = (SearchCommodityAdGoodsInfo) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        String strLIZ = C1678580tfp.LIZ(info.getMpUrl(), C1178790gfi.LIZ(((com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).J2().getContext()));
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJIJ(info.getOpenUrl());
        c1554270qRK.LJIILLIIL(strLIZ);
        C0YGE c0ygeLIZLLL = CommercialFlowFeedDependImpl.LIZ().LIZLLL(c1554270qRK.LIZ, ((com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).getContext());
        if (c0ygeLIZLLL != null) {
            c0ygeLIZLLL.execute();
        }
        ((com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).K2(iIntValue + 1);
        AwemeRawAd awemeRawAd = ((com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).y;
        if (awemeRawAd != null) {
            microAppUrl = awemeRawAd.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        C1678580tfp.LIZLLL(microAppUrl, "click", C1178790gfi.LIZ(((com.ss.android.ugc.aweme.discover.commodity.holder.commercialize.SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).J2().getContext()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String str;
        String aid;
        Boolean bool;
        Integer num = (Integer) obj;
        SearchSwipeBackViewModel searchSwipeBackViewModelO0 = ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).o0();
        Boolean boolValueOf = null;
        if (searchSwipeBackViewModelO0 != null) {
            str = searchSwipeBackViewModelO0.f;
        } else {
            str = null;
        }
        Aweme aweme = ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && num != null) {
            if (num.intValue() == 1) {
                SearchSwipeBackViewModel searchSwipeBackViewModelO02 = ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).o0();
                if (searchSwipeBackViewModelO02 != null) {
                    LongPressLayout longPressLayout = (LongPressLayout) ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).n.getValue();
                    if (longPressLayout != null) {
                        boolValueOf = Boolean.valueOf(longPressLayout.x);
                    }
                    searchSwipeBackViewModelO02.g = boolValueOf;
                }
                LongPressLayout longPressLayout2 = (LongPressLayout) ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).n.getValue();
                if (longPressLayout2 != null) {
                    longPressLayout2.setEnableLongClick(false);
                }
            } else if (num.intValue() == 0 || num.intValue() == 3) {
                SearchSwipeBackViewModel searchSwipeBackViewModelO03 = ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).o0();
                if (searchSwipeBackViewModelO03 != null && (bool = searchSwipeBackViewModelO03.g) != null) {
                    SearchSlidesPhotosPresenter searchSlidesPhotosPresenter = (SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0;
                    boolean zBooleanValue = bool.booleanValue();
                    LongPressLayout longPressLayout3 = (LongPressLayout) searchSlidesPhotosPresenter.n.getValue();
                    if (longPressLayout3 != null) {
                        longPressLayout3.setEnableLongClick(zBooleanValue);
                    }
                }
                SearchSwipeBackViewModel searchSwipeBackViewModelO04 = ((SearchSlidesPhotosPresenter) aLambdaS958S0100000_21.l0).o0();
                if (searchSwipeBackViewModelO04 != null) {
                    searchSwipeBackViewModelO04.f = null;
                    searchSwipeBackViewModelO04.g = null;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String str;
        String aid;
        Boolean bool;
        Integer num = (Integer) obj;
        SearchSwipeBackViewModel searchSwipeBackViewModelY5 = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).Y5();
        Boolean boolValueOf = null;
        if (searchSwipeBackViewModelY5 != null) {
            str = searchSwipeBackViewModelY5.f;
        } else {
            str = null;
        }
        Aweme aweme = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && num != null) {
            if (num.intValue() == 1) {
                SearchSwipeBackViewModel searchSwipeBackViewModelY52 = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).Y5();
                if (searchSwipeBackViewModelY52 != null) {
                    LongPressLayout longPressLayout = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).K;
                    if (longPressLayout != null) {
                        boolValueOf = Boolean.valueOf(longPressLayout.x);
                    }
                    searchSwipeBackViewModelY52.g = boolValueOf;
                }
                LongPressLayout longPressLayout2 = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).K;
                if (longPressLayout2 != null) {
                    longPressLayout2.setEnableLongClick(false);
                }
            } else if (num.intValue() == 0 || num.intValue() == 3) {
                SearchSwipeBackViewModel searchSwipeBackViewModelY53 = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).Y5();
                if (searchSwipeBackViewModelY53 != null && (bool = searchSwipeBackViewModelY53.g) != null) {
                    SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0;
                    boolean zBooleanValue = bool.booleanValue();
                    LongPressLayout longPressLayout3 = searchMixVideoViewHolder.K;
                    if (longPressLayout3 != null) {
                        longPressLayout3.setEnableLongClick(zBooleanValue);
                    }
                }
                SearchSwipeBackViewModel searchSwipeBackViewModelY54 = ((SearchMixVideoViewHolder) aLambdaS958S0100000_21.l0).Y5();
                if (searchSwipeBackViewModelY54 != null) {
                    searchSwipeBackViewModelY54.f = null;
                    searchSwipeBackViewModelY54.g = null;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        QLiveData<C861570XkG> qLiveData;
        String authorUid;
        String str;
        String str2;
        View view = (View) obj;
        SearchCardParams searchCardParams = (SearchCardParams) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        String aid = null;
        if (searchCardParams != null && searchCardParams.R != null) {
            Function0<Unit> function0 = searchCardParams.R;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            C861140XjZ c861140XjZ = (C861140XjZ) C09CR.LIZ(((SearchVideoNotesDelegate) aLambdaS958S0100000_21.l0).LIZ.getUiManager(), C861140XjZ.class);
            if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
                qLiveData.setValue(new C861570XkG(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("auto_open_video_notes_panel", 1)), 61439));
            }
        }
        ((SearchVideoNotesDelegate) aLambdaS958S0100000_21.l0).getClass();
        if (searchCardParams != null) {
            SearchVideoNoteEvent searchVideoNoteEvent = new SearchVideoNoteEvent("search_video_note_click");
            searchVideoNoteEvent.appendCustomParams("note_page", "search_result_page");
            searchVideoNoteEvent.enterFrom("general_search");
            SearchVideoNoteEvent searchVideoNoteEvent2 = searchVideoNoteEvent;
            Aweme aweme = searchCardParams.f8617m;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            searchVideoNoteEvent2.appendCustomParams("author_id", authorUid);
            searchVideoNoteEvent2.rank(Integer.valueOf(searchCardParams.p));
            ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
            if (itemMobParamLIZJ != null) {
                str = itemMobParamLIZJ.LJIIL;
            } else {
                str = null;
            }
            searchVideoNoteEvent2.LJIL(str);
            ItemMobParam itemMobParamLIZJ2 = searchCardParams.LIZJ();
            if (itemMobParamLIZJ2 != null) {
                str2 = itemMobParamLIZJ2.LJFF;
            } else {
                str2 = null;
            }
            searchVideoNoteEvent2.searchKeyword(str2);
            Aweme aweme2 = searchCardParams.f8617m;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            searchVideoNoteEvent2.LJJ(aid);
            searchVideoNoteEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        String microAppUrl;
        String creativeIdStr;
        String logExtra;
        SearchCommodityAdGoodsInfo info = (SearchCommodityAdGoodsInfo) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        AwemeRawAd awemeRawAd = ((SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).e;
        String microAppUrl2 = null;
        if (awemeRawAd != null) {
            microAppUrl = awemeRawAd.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        String strLIZ = C1678580tfp.LIZ(microAppUrl, ((SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).d);
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJIJ(info.getOpenUrl());
        c1554270qRK.LJIILLIIL(strLIZ);
        C0YGE c0ygeLIZLLL = CommercialFlowFeedDependImpl.LIZ().LIZLLL(c1554270qRK.LIZ, ((SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).getContext());
        if (c0ygeLIZLLL != null) {
            c0ygeLIZLLL.execute();
        }
        SearchAdCommodityBrandGoodListViewHolder searchAdCommodityBrandGoodListViewHolder = (SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0;
        int i = iIntValue + 1;
        AwemeRawAd awemeRawAd2 = searchAdCommodityBrandGoodListViewHolder.e;
        if (awemeRawAd2 != null && awemeRawAd2.getAdStyleType() == 15) {
            HashMap map = new HashMap();
            map.put("index", Integer.valueOf(i));
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = searchAdCommodityBrandGoodListViewHolder.getContext();
            AwemeRawAd awemeRawAd3 = searchAdCommodityBrandGoodListViewHolder.e;
            if (awemeRawAd3 != null) {
                creativeIdStr = awemeRawAd3.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            AwemeRawAd awemeRawAd4 = searchAdCommodityBrandGoodListViewHolder.e;
            if (awemeRawAd4 != null) {
                logExtra = awemeRawAd4.getLogExtra();
            } else {
                logExtra = null;
            }
            iFeedRawAdLogServiceLJLLI.LJIILLIIL(context, creativeIdStr, logExtra, map, searchAdCommodityBrandGoodListViewHolder.e);
        }
        AwemeRawAd awemeRawAd5 = ((SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).e;
        if (awemeRawAd5 != null) {
            microAppUrl2 = awemeRawAd5.getMicroAppUrl();
        }
        C1678580tfp.LIZLLL(microAppUrl2, "click", ((SearchAdCommodityBrandGoodListViewHolder) aLambdaS958S0100000_21.l0).d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS958S0100000_21 aLambdaS958S0100000_21, Object obj, Object obj2) {
        TreeEditApi treeEditApi;
        SearchMixFeed searchMixFeed;
        FeedModel feedModel = (FeedModel) obj;
        Aweme aweme = (Aweme) obj2;
        GeneralCommentBottomBarModule generalCommentBottomBarModule = (GeneralCommentBottomBarModule) aLambdaS958S0100000_21.l0;
        generalCommentBottomBarModule.getClass();
        if (feedModel != null && aweme != null) {
            BusinessDataItem businessDataItem = new BusinessDataItem();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fake_data_");
            sb.append(generalCommentBottomBarModule.T0().addAndGet(1));
            businessDataItem.setDataId(StringBuilderCache.release(sb));
            businessDataItem.setType(Integer.valueOf(Integer.parseInt("140160")));
            SearchMixFeed searchMixFeed2 = new SearchMixFeed();
            searchMixFeed2.setAweme(aweme);
            searchMixFeed2.setFeedType(65280);
            searchMixFeed2.setFullSpan(true);
            searchMixFeed2.setLayoutType(1);
            SearchCardTypeId searchCardTypeId = new SearchCardTypeId();
            searchCardTypeId.setCardName("fake_mix_video_card_by_interest_intention");
            searchMixFeed2.setCardExtra(searchCardTypeId);
            businessDataItem.setData(searchMixFeed2);
            businessDataItem.setModel(feedModel);
            if (generalCommentBottomBarModule.N0()) {
                Object data = businessDataItem.getData();
                if ((data instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data) != null) {
                    SearchCardUiInfo searchCardUiInfo = new SearchCardUiInfo();
                    searchCardUiInfo.setActivityCardBottom(1);
                    searchMixFeed.setCardUiInfo(searchCardUiInfo);
                }
            }
            RenderInfoItem renderInfoItem = new RenderInfoItem();
            renderInfoItem.LJFF("fake_render_" + generalCommentBottomBarModule.T0().addAndGet(1));
            renderInfoItem.LJI("0");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("card_type_name", "general_single_video");
            jsonObject.addProperty("type", Integer.valueOf(Integer.parseInt("140160")));
            renderInfoItem.LJ(jsonObject);
            FeedStructModel feedStructModel = new FeedStructModel();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fake_struct_");
            sb2.append(generalCommentBottomBarModule.T0().addAndGet(1));
            feedStructModel.setId(StringBuilderCache.release(sb2));
            feedStructModel.setLayoutType(1);
            feedStructModel.setDataId(businessDataItem.getDataId());
            feedStructModel.setRenderId(renderInfoItem.LIZIZ());
            feedStructModel.setBusinessDataItem(businessDataItem);
            feedStructModel.setRenderInfoItem(renderInfoItem);
            FeedStructModel struct = feedModel.getStruct();
            if (struct != null) {
                Pair<FeedStructModel, Integer> pairS0 = generalCommentBottomBarModule.S0(struct);
                FeedStructModel first = pairS0.getFirst();
                int iIntValue = pairS0.getSecond().intValue();
                if (first == null) {
                    iIntValue = 0;
                } else {
                    struct = first;
                }
                InterfaceC898080Z4x flatListHelper = feedModel.getFlatListHelper();
                if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null && treeEditApi.LIZ(struct).LJFF(feedStructModel, iIntValue)) {
                    Integer indexInFlatList = feedStructModel.getIndexInFlatList();
                    if (indexInFlatList != null) {
                        iIntValue = indexInFlatList.intValue();
                    }
                    if (iIntValue >= 0) {
                        generalCommentBottomBarModule.Q0(iIntValue);
                        generalCommentBottomBarModule.P0();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ba  */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$45(kotlin.jvm.internal.ALambdaS958S0100000_21 r30, java.lang.Object r31, java.lang.Object r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS958S0100000_21.invoke$45(kotlin.jvm.internal.ALambdaS958S0100000_21, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
