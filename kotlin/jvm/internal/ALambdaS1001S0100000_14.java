package kotlin.jvm.internal;

import X.AbstractC281970Aue;
import X.C0NBR;
import X.C0NL9;
import X.C0NLT;
import X.C0NMQ;
import X.C0NVU;
import X.C0O0W;
import X.C0OM5;
import X.C0OO9;
import X.C0OV6;
import X.C0OXX;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C357850Dtk;
import X.C586550Msk;
import X.C587130Mtg;
import X.C599400NWd;
import X.C599500NWn;
import X.C603390Neo;
import X.C606710NkA;
import X.C611540Nrx;
import X.C611980Nsf;
import X.C611990Nsg;
import X.C622230OLy;
import X.C623610ORg;
import X.C625320OXv;
import X.InterfaceC586220MsD;
import X.InterfaceC611630Ns6;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.IBottomRightCardBtmInfo;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.prebind.ECHybridRecyclerViewPreBindHelper;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECVirtualLayoutManager;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.ExplainCardPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabPerfAbility;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.ECMallFeed$reportPendingEvent$1;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabPresenter;
import com.bytedance.android.shopping.store.hybrid.jsbcheck.SecurityIntercept;
import com.bytedance.android.shopping.store.hybrid.jsbcheck.StorePreviewPerfChecker;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopSlcProductCardGroupPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.mall.follows.PageLoadStatus;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter;
import com.bytedance.android.shopping.store.mall.follows.presenter.FollowStorePresenter;
import com.bytedance.android.shopping.store.product.presenter.aggregate.ECFullDiscountProductCardGroupPresenter;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixEnginePresenter;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.presenter.ECWindowLinkageHeaderLivePresenter;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenter;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenterDeprecated;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowMixListComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ALambdaS1001S0100000_14 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(C0NLT c0nlt, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0nlt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ExplainCardPresenter explainCardPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = explainCardPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECMallFeed eCMallFeed, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCMallFeed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECMallFragment eCMallFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECStoreHybridTabPresenter eCStoreHybridTabPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCStoreHybridTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECShopSlcProductCardGroupPresenter eCShopSlcProductCardGroupPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCShopSlcProductCardGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ShopSlicedProductCardPresenterV2 shopSlicedProductCardPresenterV2, int i) {
        super(3);
        this.$t = i;
        this.l0 = shopSlicedProductCardPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1001S0100000_14(BaseFollowStorePresenter baseFollowStorePresenter, BaseFollowStorePresenter<T> baseFollowStorePresenter2) {
        super(3);
        this.$t = baseFollowStorePresenter2;
        this.l0 = baseFollowStorePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(FollowStorePresenter followStorePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = followStorePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECFullDiscountProductCardGroupPresenter eCFullDiscountProductCardGroupPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCFullDiscountProductCardGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECTabKitMixEnginePresenter eCTabKitMixEnginePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCTabKitMixEnginePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECWindowLinkageHeaderLivePresenter eCWindowLinkageHeaderLivePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCWindowLinkageHeaderLivePresenter;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(C611540Nrx c611540Nrx, int i) {
        super(3);
        this.$t = i;
        this.l0 = c611540Nrx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECWindowTabPresenter eCWindowTabPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCWindowTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(C0OO9 c0oo9, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0oo9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(MallFollowMixListComponent mallFollowMixListComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = mallFollowMixListComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(C606710NkA c606710NkA, int i) {
        super(3);
        this.$t = i;
        this.l0 = c606710NkA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(C0NMQ c0nmq, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0nmq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(C623610ORg c623610ORg, int i) {
        super(3);
        this.$t = i;
        this.l0 = c623610ORg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1001S0100000_14(ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated, int i) {
        super(3);
        this.$t = i;
        this.l0 = eCWindowTabPresenterDeprecated;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((ECShopSlcProductCardGroupPresenter) aLambdaS1001S0100000_14.l0).LLJZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((ShopSlicedProductCardPresenterV2) aLambdaS1001S0100000_14.l0).LLJJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String title = (String) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        ((C606710NkA) aLambdaS1001S0100000_14.l0).LIZLLL(((Number) obj).longValue(), (Boolean) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        Function1<? super Integer, Unit> function1 = ((ECFullDiscountProductCardGroupPresenter) aLambdaS1001S0100000_14.l0).LLJZ().k;
        if (function1 != null) {
            function1.invoke(Integer.valueOf((int) jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        C587130Mtg jobResult = (C587130Mtg) obj;
        int iIntValue = ((Number) obj2).intValue();
        JSONObject eventParams = (JSONObject) obj3;
        Intrinsics.checkNotNullParameter(jobResult, "jobResult");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS1001S0100000_14.l0;
        ECMallFeed.LJJJJJL(eCMallFeed, new ALambdaS62S0301000_14(eCMallFeed, iIntValue, jobResult, eventParams, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String jsbName = (String) obj;
        String key = (String) obj2;
        String value = (String) obj3;
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        StorePreviewPerfChecker storePreviewPerfChecker = ((ECStoreHybridTabPresenter) aLambdaS1001S0100000_14.l0).n;
        if (storePreviewPerfChecker != null) {
            storePreviewPerfChecker.LJ.getJsb().getSecurityIntercept().add(new SecurityIntercept(jsbName, key, value));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        ECHybridRecyclerView recyclerView;
        ((Number) obj).longValue();
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter((ECFMPLynxLoadResult) obj3, "<unused var>");
        ECHybridListEngine eCHybridListEngine = ((C0NMQ) aLambdaS1001S0100000_14.l0).j;
        VirtualLayoutManager layoutManager = null;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof ECVirtualLayoutManager) && layoutManager != null) {
            layoutManager.scrollToPositionWithOffset(0, 0);
        }
        TimonTransmit.android_view_View_post(((C0NMQ) aLambdaS1001S0100000_14.l0).getView(), new Runnable() { // from class: X.0NJO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new C0NJP());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        ECFMPLynxLoadResult loadResult = (ECFMPLynxLoadResult) obj3;
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        C0NL9 c0nl9 = ((BaseFollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
        if (c0nl9 != null) {
            c0nl9.LJI = Long.valueOf(System.currentTimeMillis());
        }
        if (loadResult.isFromCache()) {
            C0NL9 c0nl92 = ((BaseFollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
            if (c0nl92 != null) {
                c0nl92.LJFF = Long.valueOf(jLongValue);
            }
        } else {
            C0NL9 c0nl93 = ((BaseFollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
            if (c0nl93 != null) {
                c0nl93.LJI = Long.valueOf(jLongValue);
            }
            C0NL9 c0nl94 = ((BaseFollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
            if (c0nl94 != null) {
                c0nl94.LIZ(true, PageLoadStatus.SUCCESS, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String str;
        Long l;
        Long l2;
        ((Number) obj).longValue();
        ((Number) obj2).longValue();
        ECFMPLynxLoadResult loadResult = (ECFMPLynxLoadResult) obj3;
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        IECMultiTabPerfAbility iECMultiTabPerfAbilityTabTabPerfAbility = EzMallMultiTab.INSTANCE.tabTabPerfAbility();
        if (iECMultiTabPerfAbilityTabTabPerfAbility != null) {
            Object obj4 = ((LinkedHashMap) ((FollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().k).get("tab_id");
            Long l3 = null;
            if (obj4 instanceof String) {
                str = (String) obj4;
            } else {
                str = null;
            }
            C0NL9 c0nl9 = ((FollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
            if (c0nl9 == null || (l = c0nl9.LIZIZ) == null) {
                C0NL9 c0nl92 = ((FollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
                if (c0nl92 != null) {
                    l = c0nl92.LIZJ;
                } else {
                    l = null;
                }
            }
            C0NL9 c0nl93 = ((FollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
            if (c0nl93 != null) {
                l2 = c0nl93.LIZJ;
            } else {
                l2 = null;
            }
            C0NL9 c0nl94 = ((FollowStorePresenter) aLambdaS1001S0100000_14.l0).LLJJL().n;
            if (c0nl94 != null) {
                l3 = c0nl94.LJI;
            }
            iECMultiTabPerfAbilityTabTabPerfAbility.trackerTabFirstScreenWithTabId(str, l, l2, 0L, l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        C599400NWd c599400NWd;
        ((Number) obj).longValue();
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter((ECFMPLynxLoadResult) obj3, "<unused var>");
        ECStoreParam eCStoreParam = ((C0NLT) aLambdaS1001S0100000_14.l0).LLJJL().a;
        if (eCStoreParam != null) {
            C0NLT c0nlt = (C0NLT) aLambdaS1001S0100000_14.l0;
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParam.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LJJIJLIJ(c0nlt.a, c0nlt.b, eCStoreParam, null, null, false);
            }
        }
        ECStorePerfMonitor eCStorePerfMonitor = ((C0NLT) aLambdaS1001S0100000_14.l0).a.L4;
        if (eCStorePerfMonitor != null && (c599400NWd = eCStorePerfMonitor.LJIIJ) != null) {
            c599400NWd.LIZJ(100, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String str;
        Map<String, String> mapLJII;
        Map<String, String> mapLJII2;
        ((Number) obj).longValue();
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter((ECFMPLynxLoadResult) obj3, "<unused var>");
        ((ECTabKitMixEnginePresenter) aLambdaS1001S0100000_14.l0).LLJLIL().cl1(1);
        MixFrameViewModel mixFrameViewModelLLJLIL = ((ECTabKitMixEnginePresenter) aLambdaS1001S0100000_14.l0).LLJLIL();
        Pair<String, String>[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        C603390Neo c603390Neo = ((ECTabKitMixEnginePresenter) aLambdaS1001S0100000_14.l0).a;
        String str2 = null;
        if (c603390Neo != null && (mapLJII2 = c603390Neo.LJII()) != null) {
            str = mapLJII2.get("entrance_location");
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("entrance_location", str);
        C603390Neo c603390Neo2 = ((ECTabKitMixEnginePresenter) aLambdaS1001S0100000_14.l0).a;
        if (c603390Neo2 != null && (mapLJII = c603390Neo2.LJII()) != null) {
            str2 = mapLJII.get("biz_tag");
        }
        pairArr[2] = TuplesKt.to("biz_tag", str2);
        mixFrameViewModelLLJLIL.doEventAction("page_visit", pairArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        C611990Nsg c611990Nsg;
        float f;
        InterfaceC611630Ns6 uiElement = (InterfaceC611630Ns6) obj;
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        Intrinsics.checkNotNullParameter((RitTagUI.RitTagUIItem) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((RitTagUI) obj3, "<unused var>");
        View view = uiElement.view();
        if ((view instanceof C611990Nsg) && (c611990Nsg = (C611990Nsg) view) != null) {
            C611540Nrx c611540Nrx = (C611540Nrx) aLambdaS1001S0100000_14.l0;
            int i = c611540Nrx.LIZIZ;
            int i2 = c611540Nrx.LIZ;
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, 1.0f);
            c611990Nsg.setTextSize(1, fCoerceAtLeast);
            int i3 = (int) fCoerceAtLeast;
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            if (i3 == 16) {
                f = 3.0f;
            } else {
                f = i3 / 7.0f;
            }
            c611990Nsg.a = RangesKt___RangesKt.coerceAtLeast(eCDensityUtil.getDp(Float.valueOf((float) Math.ceil(f))), 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c611990Nsg, new ViewGroup.MarginLayoutParams(-2, C357850Dtk.LIZIZ(Integer.valueOf(i2))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        ExplainCardViewModel vm = (ExplainCardViewModel) obj;
        String trackName = (String) obj2;
        ECUIPromotion promotion = (ECUIPromotion) obj3;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_");
        sb.append(((C623610ORg) aLambdaS1001S0100000_14.l0).LIZ());
        sb.append("_show");
        C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), vm.al1(promotion));
        c622230OLy.LIZLLL(((C623610ORg) aLambdaS1001S0100000_14.l0).LIZIZ());
        c622230OLy.LJII("c2627.d4434");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        ExplainCardViewModel vm = (ExplainCardViewModel) obj;
        String trackName = (String) obj2;
        ECUIPromotion promotion = (ECUIPromotion) obj3;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_");
        sb.append(((C623610ORg) aLambdaS1001S0100000_14.l0).LIZ());
        sb.append("_click");
        C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), vm.al1(promotion));
        c622230OLy.LIZLLL(((C623610ORg) aLambdaS1001S0100000_14.l0).LIZIZ());
        c622230OLy.LJII("c2627.d4434");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String btmParam = (String) obj;
        String schemaParam = (String) obj2;
        String actionType = (String) obj3;
        Intrinsics.checkNotNullParameter(btmParam, "btmParam");
        Intrinsics.checkNotNullParameter(schemaParam, "schemaParam");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", "xtab_homepage");
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("enter_from", "homepage_bottom_tab");
            jSONObject.put("previous_page", "homepage_bottom_tab");
            jSONObject.put("action_type", actionType);
            jSONObject.put("schema", schemaParam);
            jSONObject.put("btm", btmParam);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_popup_action", jSONObject, "com.bytedance.android.shopping.mall.homepage.ECMallFragment", "com.bytedance.android.shopping.mall.homepage.ECMallFragment$initPopupManager$reportPopupHideByDrift$1", "invoke", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ECMallFragment$initPopupManager$reportPopupHideByDrift$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String str;
        ExplainCardViewModel vm = (ExplainCardViewModel) obj;
        ECUIPromotion uiPromotion = (ECUIPromotion) obj2;
        ILiveRoomInfo liveRoomInfo = (ILiveRoomInfo) obj3;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        if (!Intrinsics.areEqual(vm.f6870t, uiPromotion.getPromotionId())) {
            String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(((ExplainCardPresenter) aLambdaS1001S0100000_14.l0).getQuery().view()));
            if (uiPromotion.isAuctionV2()) {
                str = "live_auction_card";
            } else {
                str = "live_popup_card";
            }
            BstItemBuilder bstItemBuilder = new BstItemBuilder(((ExplainCardPresenter) aLambdaS1001S0100000_14.l0).getView());
            bstItemBuilder.setBtm(vm.f.getItemBtm());
            bstItemBuilder.setEvent("livesdk_show_product");
            bstItemBuilder.setRuleKey("live_shopping");
            bstItemBuilder.setUniqueKey(uiPromotion);
            bstItemBuilder.setReporter(new LiveBstReport(new ALambdaS20S2300000_14(uiPromotion, liveRoomInfo, vm, pageId, str, 2), null));
            BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        int iIntValue;
        Integer numValueOf;
        int iLIZIZ;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer height;
        InterfaceC611630Ns6 uiElement = (InterfaceC611630Ns6) obj;
        RitTagUI.RitTagUIItem uiItem = (RitTagUI.RitTagUIItem) obj2;
        RitTagUI ritTagUI = (RitTagUI) obj3;
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        Intrinsics.checkNotNullParameter(uiItem, "uiItem");
        Intrinsics.checkNotNullParameter(ritTagUI, "ritTagUI");
        View view = uiElement.view();
        Float fValueOf = null;
        if ((view instanceof C611980Nsf) && view != null) {
            C611540Nrx c611540Nrx = (C611540Nrx) aLambdaS1001S0100000_14.l0;
            c611540Nrx.getClass();
            RitTagUI.RitTagUIBackground background = ritTagUI.getBackground();
            if (background != null && (height = background.getHeight()) != null) {
                iIntValue = height.intValue();
            } else {
                iIntValue = c611540Nrx.LIZ;
            }
            int iLIZIZ2 = C357850Dtk.LIZIZ(Integer.valueOf(iIntValue));
            ECUrlModel image = uiItem.getImage();
            if (image != null) {
                numValueOf = Integer.valueOf(image.getHeight());
                if (numValueOf != null) {
                    fValueOf = Float.valueOf(RangesKt___RangesKt.coerceAtLeast(numValueOf.intValue() / iLIZIZ2, 1.0f));
                }
            } else {
                numValueOf = null;
            }
            ECUrlModel image2 = uiItem.getImage();
            if (image2 != null && (numValueOf3 = Integer.valueOf(image2.getWidth())) != null && numValueOf != null && fValueOf != null) {
                iLIZIZ = C357850Dtk.LIZIZ(Float.valueOf(numValueOf3.intValue() / fValueOf.floatValue()));
            } else {
                iLIZIZ = -2;
            }
            ECUrlModel image3 = uiItem.getImage();
            if (image3 != null) {
                numValueOf2 = Integer.valueOf(RangesKt___RangesKt.coerceAtMost(image3.getHeight(), iLIZIZ2));
            } else {
                numValueOf2 = Integer.valueOf(iLIZIZ2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.MarginLayoutParams(iLIZIZ, C357850Dtk.LIZIZ(numValueOf2)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String str;
        String strRelease;
        final long j;
        final long jLongValue = ((Number) obj).longValue();
        Boolean bool = (Boolean) obj2;
        final String title = (String) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Function1<? super AbstractC281970Aue, Boolean> function1 = ((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).LLJLIL().Q;
        if (function1 != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                j = 1;
            } else {
                j = 0;
            }
            function1.invoke(new AbstractC281970Aue(jLongValue, j, title) { // from class: X.0Aud
                public final long LIZIZ;
                public final long LIZJ;
                public final String LIZLLL;

                @Override // X.AbstractC281970Aue
                public final Map<String, Object> LIZ() {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("sort_type", Long.valueOf(this.LIZIZ)), TuplesKt.to("sort", Long.valueOf(this.LIZJ)), TuplesKt.to("name", this.LIZLLL));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("sortBarClicked");
                    Intrinsics.checkNotNullParameter(title, "name");
                    this.LIZIZ = jLongValue;
                    this.LIZJ = j;
                    this.LIZLLL = title;
                }
            });
        }
        View view = ((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).getView();
        ECWindowViewModel eCWindowViewModelLLJLIL = ((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).LLJLIL();
        ECWindowParam eCWindowParam = ((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).LLJLIL().i;
        ((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).getClass();
        if (bool == null) {
            strRelease = title;
        } else {
            if (bool.booleanValue()) {
                str = "升序";
            } else {
                str = "降序";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(title);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        WindowTabEventReporter.LIZLLL(view, eCWindowViewModelLLJLIL, eCWindowParam, strRelease);
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[sortBarClickCallback]sortType:");
        sb2.append(title);
        eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[sortBarClickCallback]secAuthorId:");
        sb3.append(((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).LLJLIL().i.getSecAuthorId());
        eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb3));
        ((ECWindowTabPresenter) aLambdaS1001S0100000_14.l0).LLJL().o.LIZIZ(WindowTypeSeparatedAdapter.f7355t, Boolean.FALSE);
        ECWindowTabPresenter eCWindowTabPresenter = (ECWindowTabPresenter) aLambdaS1001S0100000_14.l0;
        Long lValueOf = Long.valueOf(jLongValue);
        eCWindowTabPresenter.getClass();
        eCWindowTabPresenter.LLJZIJLIL(FooterStatus.NOTHING);
        WindowTabViewModel windowTabViewModelLLJLILLLLZIIL = eCWindowTabPresenter.LLJLILLLLZIIL();
        WindowLayoutType layoutType = eCWindowTabPresenter.LLJL().k;
        windowTabViewModelLLJLILLLLZIIL.getClass();
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        windowTabViewModelLLJLILLLLZIIL.fl1(lValueOf, bool, windowTabViewModelLLJLILLLLZIIL.g, layoutType, null);
        if (jLongValue == 2) {
            C0O0W.LIZJ("window_sort_prefer_newer_product", PostActionType.DO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        String str;
        String strRelease;
        long jLongValue = ((Number) obj).longValue();
        Boolean bool = (Boolean) obj2;
        String title = (String) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        View view = ((ECWindowTabPresenterDeprecated) aLambdaS1001S0100000_14.l0).getView();
        ECWindowViewModel eCWindowViewModelLLJLIL = ((ECWindowTabPresenterDeprecated) aLambdaS1001S0100000_14.l0).LLJLIL();
        ECWindowParam eCWindowParam = ((ECWindowTabPresenterDeprecated) aLambdaS1001S0100000_14.l0).LLJLIL().i;
        ((ECWindowTabPresenterDeprecated) aLambdaS1001S0100000_14.l0).getClass();
        if (bool == null) {
            strRelease = title;
        } else {
            if (bool.booleanValue()) {
                str = "升序";
            } else {
                str = "降序";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(title);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        WindowTabEventReporter.LIZLLL(view, eCWindowViewModelLLJLIL, eCWindowParam, strRelease);
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("WINDOW");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[sortBarClickCallback]sortType:");
        sb2.append(title);
        eCLoggerTag.i(StringBuilderCache.release(sb2));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("WINDOW");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[sortBarClickCallback]secAuthorId:");
        sb3.append(((ECWindowTabPresenterDeprecated) aLambdaS1001S0100000_14.l0).LLJLIL().i.getSecAuthorId());
        eCLoggerTag2.i(StringBuilderCache.release(sb3));
        ECWindowTabPresenterDeprecated eCWindowTabPresenterDeprecated = (ECWindowTabPresenterDeprecated) aLambdaS1001S0100000_14.l0;
        Long lValueOf = Long.valueOf(jLongValue);
        eCWindowTabPresenterDeprecated.getClass();
        eCWindowTabPresenterDeprecated.LLL(FooterStatus.NOTHING);
        eCWindowTabPresenterDeprecated.LLJLILLLLZIIL().dl1(lValueOf, bool, null, eCWindowTabPresenterDeprecated.LLJL().k, null);
        if (jLongValue == 2) {
            C0O0W.LIZJ("window_sort_prefer_newer_product", PostActionType.DO);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        boolean z;
        EventActionImpl eventActionImpl;
        String tabId;
        ((Number) obj).longValue();
        ((Number) obj2).longValue();
        ECFMPLynxLoadResult lynxLoadResult = (ECFMPLynxLoadResult) obj3;
        Intrinsics.checkNotNullParameter(lynxLoadResult, "lynxLoadResult");
        if (!Intrinsics.areEqual(lynxLoadResult.LIZ, "cache")) {
            ((MallFollowContext) ((MallFollowMixListComponent) aLambdaS1001S0100000_14.l0).LIZLLL()).LJ = true;
            z = false;
        } else {
            z = true;
        }
        MCTFMiddleware mCTFMiddleware = ((MallFollowContext) ((MallFollowMixListComponent) aLambdaS1001S0100000_14.l0).LIZLLL()).LIZJ;
        if (mCTFMiddleware != null && (eventActionImpl = mCTFMiddleware.LJIILJJIL) != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("btm", "c0.d0");
            MallCategoryTab value = ((MallFollowContext) ((MallFollowMixListComponent) aLambdaS1001S0100000_14.l0).LIZLLL()).LJII.getValue();
            String name = null;
            if (value != null) {
                tabId = value.getTabId();
            } else {
                tabId = null;
            }
            pairArr[1] = TuplesKt.to("tab_id", String.valueOf(tabId));
            MallCategoryTab value2 = ((MallFollowContext) ((MallFollowMixListComponent) aLambdaS1001S0100000_14.l0).LIZLLL()).LJII.getValue();
            if (value2 != null) {
                name = value2.getName();
            }
            pairArr[2] = TuplesKt.to("tab_name", String.valueOf(name));
            pairArr[3] = TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - ((MallFollowContext) ((MallFollowMixListComponent) aLambdaS1001S0100000_14.l0).LIZLLL()).LIZIZ));
            pairArr[4] = TuplesKt.to("is_cache", Boolean.valueOf(z));
            eventActionImpl.LIZ("multi_mall_tab_first_screen", MapsKt__MapsKt.mapOf(pairArr), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        String buttonBtm;
        IBottomRightCardBtmInfo iBottomRightCardBtmInfo;
        C0OV6 c0ov6;
        RealRoomController realRoomControllerLJJIIJ;
        EntryController entryControllerLJJIIJZLJL;
        C625320OXv c625320OXvLJJJJ;
        View view = (View) obj;
        Query query = (Query) obj2;
        Query reserveButtonQuery = (Query) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(reserveButtonQuery, "reserveButtonQuery");
        ExplainCardViewModel explainCardViewModel = ((C0OO9) aLambdaS1001S0100000_14.l0).b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null && (value = qLiveData.getValue()) != null) {
            C0OO9 c0oo9 = (C0OO9) aLambdaS1001S0100000_14.l0;
            ExplainCardViewModel explainCardViewModel2 = c0oo9.b;
            C0OXX c0oxxLIZ = null;
            if (explainCardViewModel2 != null && (c0ov6 = explainCardViewModel2.g) != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (entryControllerLJJIIJZLJL = realRoomControllerLJJIIJ.LJJIIJZLJL()) != null && (c625320OXvLJJJJ = entryControllerLJJIIJZLJL.LJJJJ()) != null) {
                c0oxxLIZ = c625320OXvLJJJJ.LIZ("livesdk_live_room", null);
            }
            ExplainCardViewModel explainCardViewModel3 = c0oo9.b;
            if (explainCardViewModel3 == null || (iBottomRightCardBtmInfo = explainCardViewModel3.f) == null || (buttonBtm = iBottomRightCardBtmInfo.getButtonBtm()) == null) {
                buttonBtm = "";
            }
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(buttonBtm, Boolean.TRUE);
            btmItemBuilder.withView(view);
            PageFinder pageFinderVia = PageFinder.via(view);
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("bst_group_type", "live");
            EcomBcmTracker.setUnitParams(pageFinderVia, bcmParams);
            ECPromotion.ReservationInfo reservationInfo = value.reservationInfo;
            if (reservationInfo != null && reservationInfo.hasReserved != 1) {
                ECNetImageView eCNetImageView = (ECNetImageView) reserveButtonQuery.view();
                ExplainCardViewModel explainCardViewModel4 = c0oo9.b;
                if (explainCardViewModel4 != null) {
                    ExplainCardViewModel.cl1(explainCardViewModel4, explainCardViewModel4, c0oo9.getQContext().context(), "button", buttonBtm, btmItemBuilder, BtmSDK.INSTANCE.getPageId(PageFinder.via(query.view())), view, c0oxxLIZ, new ALambdaS288S0300000_14(eCNetImageView, value, query, 15), 8);
                }
            } else {
                ExplainCardViewModel explainCardViewModel5 = c0oo9.b;
                if (explainCardViewModel5 != null) {
                    ExplainCardViewModel.cl1(explainCardViewModel5, explainCardViewModel5, c0oo9.getQContext().context(), "button", buttonBtm, btmItemBuilder, BtmSDK.INSTANCE.getPageId(PageFinder.via(query.view())), view, c0oxxLIZ, null, 520);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) {
        final Map<String, ? extends Map<String, String>> mapInvoke;
        final String ifClearModeValueWithClick;
        final Map<String, ? extends Map<String, String>> mapInvoke2;
        ExplainCardViewModel vm = (ExplainCardViewModel) obj;
        final ECUIPromotion uiPromotion = (ECUIPromotion) obj2;
        final ILiveRoomInfo liveRoomInfo = (ILiveRoomInfo) obj3;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        if (!Intrinsics.areEqual(vm.f6870t, uiPromotion.getPromotionId())) {
            vm.f6870t = uiPromotion.getPromotionId();
            final boolean z = vm.q;
            final FromType fromType = vm.c;
            Function0<? extends Map<String, ? extends Map<String, String>>> function0 = vm.i;
            if (function0 != null) {
                mapInvoke = function0.invoke();
            } else {
                mapInvoke = null;
            }
            final String itemBtm = vm.f.getItemBtm();
            final String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(((ExplainCardPresenter) aLambdaS1001S0100000_14.l0).getQuery().view()));
            final C0OV6 roomContextController = vm.g;
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
            String strRoomId = liveRoomInfo.roomId();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (fromType.isFromLive()) {
                objectRef.element = Boolean.valueOf(C0OM5.LIZIZ(roomContextController, strRoomId));
                objectRef2.element = C0OM5.LIZJ(roomContextController, strRoomId);
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService == null || (ifClearModeValueWithClick = iAdapterService.getIfClearModeValueWithClick()) == null) {
                    ifClearModeValueWithClick = "0";
                }
            } else {
                ifClearModeValueWithClick = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            C0OM5.LIZ("ExplainProductEntranceShowEvent", new Runnable() { // from class: X.0OQf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C623350OQg c623350OQg = new C623350OQg(liveRoomInfo.broadcastId(), liveRoomInfo.roomId(), "live_popup_card", roomContextController);
                    c623350OQg.LJIILIIL(uiPromotion.getPromotionId(), uiPromotion.getEventItemType(), uiPromotion.getProductId(), uiPromotion.getEventParams(), uiPromotion.getExtraEventParams());
                    c623350OQg.LIZLLL("label_name", uiPromotion.getTrackLabelName());
                    c623350OQg.LIZIZ(z ? 1 : 0, "has_flash_notice");
                    c623350OQg.LIZLLL("label_name_live", uiPromotion.getLabelNameLive());
                    c623350OQg.LIZLLL("base_verified_category", uiPromotion.getBaseVerifiedCategory());
                    if (fromType.isFromLive()) {
                        Boolean bool = objectRef.element;
                        if (bool != null) {
                            c623350OQg.LJIILJJIL(bool.booleanValue());
                        }
                        c623350OQg.LJIIL(objectRef2.element);
                        c623350OQg.LIZLLL("is_preview", String.valueOf(roomContextController.LJIL()));
                        roomContextController.LJIILJJIL().sendLogger("livesdk_preview_guide_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "ecommerce_info_card")));
                    }
                    String str = ifClearModeValueWithClick;
                    if (!c623350OQg.LIZJ.LJI("if_clear_mode").booleanValue()) {
                        c623350OQg.LIZLLL("if_clear_mode", str);
                    }
                    c623350OQg.LJIIJ(pageId);
                    c623350OQg.LJIIIZ(mapInvoke);
                    c623350OQg.LJIIIIZZ(itemBtm, pageId);
                }
            });
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("promotion_id", uiPromotion.getPromotionId());
            c2214471Bf0LIZ.LJIIIZ(linkedHashMap, "explain_card", "explain_card");
            if (uiPromotion.isInsuranceOrSaveRoom() && !uiPromotion.isActivity() && uiPromotion.isNormalProduct()) {
                Function0<? extends Map<String, ? extends Map<String, String>>> function02 = vm.i;
                if (function02 != null) {
                    mapInvoke2 = function02.invoke();
                } else {
                    mapInvoke2 = null;
                }
                final C0OV6 c0ov6LIZLLL = vm.g;
                if (!ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                    c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                }
                C0OM5.LIZ("ExplainShowInsurance", new Runnable() { // from class: X.0OJL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        long j = uiPromotion.liveRoomType;
                        if (j == 1) {
                            str = "anchor_insurance";
                        } else if (j == 2) {
                            str = "save_insurance";
                        } else {
                            str = "error_insurance";
                        }
                        AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(str, c0ov6LIZLLL) { // from class: X.0OJJ
                            /* JADX WARN: Illegal instructions before constructor call */
                            {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("livesdk_show_");
                                sb.append(str);
                                super(c0ov6, StringBuilderCache.release(sb));
                                LIZLLL("room_id", C622130OLo.LJIIJJI("room_id"));
                                LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
                                LIZLLL("enter_from_merge", C622130OLo.LJFF());
                                LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
                                LIZLLL("ecom_group_type", C622130OLo.LJIIJJI("ecom_group_type"));
                                LIZLLL("action_type", C622130OLo.LJIIJJI("action_type"));
                                LIZLLL("label_type", "label");
                                LIZLLL("ecom_entrance_form", "live_popup_card");
                            }
                        };
                        abstractC621950OKw.LJIIIZ(mapInvoke2);
                        abstractC621950OKw.LJII();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1001S0100000_14 aLambdaS1001S0100000_14, Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z;
        ECHybridRecyclerViewPreBindHelper eCHybridRecyclerViewPreBindHelper;
        IHybridHostABService hostAB;
        Object value;
        IHybridHostABService hostAB2;
        Object value2;
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        ECFMPLynxLoadResult lynxLoadResult = (ECFMPLynxLoadResult) obj3;
        Intrinsics.checkNotNullParameter(lynxLoadResult, "lynxLoadResult");
        InterfaceC586220MsD interfaceC586220MsD = ((ECMallFeed) aLambdaS1001S0100000_14.l0).LJIILIIL;
        if (interfaceC586220MsD != null) {
            interfaceC586220MsD.LIZ(jLongValue, jLongValue2, lynxLoadResult);
        }
        if (!Intrinsics.areEqual(lynxLoadResult.LIZ, "cache")) {
            ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS1001S0100000_14.l0;
            eCMallFeed.LJJLIIIJLJLI = true;
            boolean z2 = false;
            Integer num = 0;
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB2 = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value2 = hostAB2.getValue("mall_tab_opt_async_or_disperse", num)) != 0) {
                num = value2;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_tab_opt_async_or_disperse");
            sb.append(", Value: ");
            sb.append(num);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            if (num.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            ECMallFeed.LJJJJJL(eCMallFeed, new ECMallFeed$reportPendingEvent$1(eCMallFeed, z));
            ECMallFeed eCMallFeed2 = (ECMallFeed) aLambdaS1001S0100000_14.l0;
            if (eCMallFeed2.LIZJ.LJIILJJIL) {
                eCMallFeed2.LIZJ();
            }
            if (((Number) ((ECMallFeed) aLambdaS1001S0100000_14.l0).LJLLI.getValue()).intValue() != 0 && (eCHybridRecyclerViewPreBindHelper = ((ECMallFeed) aLambdaS1001S0100000_14.l0).LJLJLLL) != null) {
                Integer num2 = 0;
                IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
                if (iHybridHostServiceObtainECHostService2 != null && (hostAB = iHybridHostServiceObtainECHostService2.getHostAB()) != null && (value = hostAB.getValue("mall_tab_opt_async_or_disperse", num2)) != 0) {
                    num2 = value;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Key : ");
                sb2.append("mall_tab_opt_async_or_disperse");
                sb2.append(", Value: ");
                sb2.append(num2);
                ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb2));
                if (num2.intValue() == 1) {
                    z2 = true;
                }
                eCHybridRecyclerViewPreBindHelper.LIZJ(Boolean.valueOf(z2), null, null, null, true);
            }
            final ECMallFeed eCMallFeed3 = (ECMallFeed) aLambdaS1001S0100000_14.l0;
            eCMallFeed3.LJIIZILJ.post(new Runnable() { // from class: X.0MpH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Unit unit;
                    Set<String> setKeySet;
                    long jLongValue3;
                    ECHybridListEngine eCHybridListEngine;
                    ECHybridRecyclerView recyclerView;
                    ECMallFeed eCMallFeed4 = eCMallFeed3;
                    eCMallFeed4.getClass();
                    C584380MpF c584380MpF = C584380MpF.LIZLLL;
                    if (c584380MpF.LIZ(eCMallFeed4.LIZJ.LIZJ) && (eCHybridListEngine = eCMallFeed4.LJJIL) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                        eCMallFeed4.LJLL = new C590020MyL(recyclerView);
                    }
                    try {
                        Map<String, Integer> mapLIZJ = c584380MpF.LIZJ();
                        if (mapLIZJ != null && (setKeySet = mapLIZJ.keySet()) != null) {
                            for (String str : setKeySet) {
                                Integer num3 = c584380MpF.LIZJ().get(str);
                                if (str != null && num3 != null) {
                                    int iIntValue = num3.intValue();
                                    C590020MyL c590020MyL = eCMallFeed4.LJLL;
                                    if (c590020MyL != null) {
                                        int i = Integer.parseInt(str);
                                        Long lLIZIZ = c584380MpF.LIZIZ();
                                        if (lLIZIZ != null) {
                                            jLongValue3 = lLIZIZ.longValue();
                                        } else {
                                            jLongValue3 = 0;
                                        }
                                        c590020MyL.LIZ(i, iIntValue, jLongValue3);
                                    }
                                }
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm2", "trstpre1chol", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
            Function0<Unit> function0 = ((ECMallFeed) aLambdaS1001S0100000_14.l0).LLIIIL;
            if (function0 != null) {
                function0.invoke();
            }
            ECMallFeed eCMallFeed4 = (ECMallFeed) aLambdaS1001S0100000_14.l0;
            eCMallFeed4.LLIIIL = null;
            C586550Msk c586550Msk = (C586550Msk) eCMallFeed4.LJJLJLI.getValue();
            if (c586550Msk != null) {
                c586550Msk.LIZIZ(true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0158 A[PHI: r1
      0x0158: PHI (r1v50 java.lang.String) = (r1v8 java.lang.String), (r1v8 java.lang.String), (r1v51 java.lang.String) binds: [B:18:0x011a, B:20:0x0120, B:32:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS1001S0100000_14 r15, java.lang.Object r16, java.lang.Object r17, java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1001S0100000_14.invoke$19(kotlin.jvm.internal.ALambdaS1001S0100000_14, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
