package kotlin.jvm.internal;

import X.C583200MnL;
import X.C603290Nee;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data.ExplainCardPopStrategyConfig;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.impl.ECMallHomepageService;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.bytedance.android.shopping.store.moments.dto.ItemDTO;
import com.bytedance.android.shopping.store.moments.dto.SectionDTO;
import com.bytedance.android.shopping.store.tabkit.mixframe.BizConfig;
import com.bytedance.android.shopping.store.tabkit.mixframe.ECTabKitMixFrameResponse;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS42S0210000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0210000_14 aLambdaS42S0210000_14, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS42S0210000_14.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS42S0210000_14.l1;
        eCMallFragment.p4 = false;
        Lazy<String> lazy = ECMallHomepageService.LJIIIZ;
        C583200MnL.LIZIZ(eCMallFragment, aLambdaS42S0210000_14.z2, zBooleanValue);
        if (zBooleanValue) {
            IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS42S0210000_14.l1).V0;
            if (iECNativeHomeHost != null) {
                iECNativeHomeHost.v5();
            }
        } else {
            IECNativeHomeHost iECNativeHomeHost2 = ((ECMallFragment) aLambdaS42S0210000_14.l1).V0;
            if (iECNativeHomeHost2 != null) {
                iECNativeHomeHost2.Jw();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S0210000_14 aLambdaS42S0210000_14, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS42S0210000_14.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS42S0210000_14.l1;
        eCMallFragment.p4 = false;
        Lazy<String> lazy = ECMallHomepageService.LJIIIZ;
        C583200MnL.LIZIZ(eCMallFragment, aLambdaS42S0210000_14.z2, zBooleanValue);
        if (zBooleanValue) {
            IECNativeHomeHost iECNativeHomeHost = ((ECMallFragment) aLambdaS42S0210000_14.l1).V0;
            if (iECNativeHomeHost != null) {
                iECNativeHomeHost.v5();
            }
        } else {
            IECNativeHomeHost iECNativeHomeHost2 = ((ECMallFragment) aLambdaS42S0210000_14.l1).V0;
            if (iECNativeHomeHost2 != null) {
                iECNativeHomeHost2.Jw();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0210000_14 aLambdaS42S0210000_14, Object obj) {
        Integer numValueOf;
        String str;
        ECUIPromotion eCUIPromotion = (ECUIPromotion) obj;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5});
        ExplainCardPopStrategyConfig ec_live_card_popup_strategy = ECLiveABUtils.INSTANCE.getEC_LIVE_CARD_POPUP_STRATEGY();
        if (ec_live_card_popup_strategy != null) {
            numValueOf = Integer.valueOf(ec_live_card_popup_strategy.getCardPopupType());
        } else {
            numValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
            str = "first_auto_host";
        } else {
            str = "first_explain";
        }
        ((ExplainCardWidgetController) aLambdaS42S0210000_14.l1).LJFF(eCUIPromotion, aLambdaS42S0210000_14.z2, false, true, str, (Function1) aLambdaS42S0210000_14.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S0210000_14 aLambdaS42S0210000_14, Object obj) {
        HybridListDTO hybridList;
        List<SectionDTO> sections;
        SectionDTO sectionDTO;
        ArrayList<ItemDTO> items;
        TabkitFirstFramePref tabkitFirstFramePref;
        ECTabKitMixFrameResponse eCTabKitMixFrameResponse = (ECTabKitMixFrameResponse) obj;
        ((Function1) aLambdaS42S0210000_14.l0).invoke(Boolean.TRUE);
        MixFrameViewModel mixFrameViewModel = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
        String noMoreText = null;
        if (!mixFrameViewModel.p) {
            if (mixFrameViewModel.n) {
                C603290Nee c603290Nee = mixFrameViewModel.f7283m;
                if (c603290Nee != null && (tabkitFirstFramePref = c603290Nee.LIZIZ) != null) {
                    TabkitFramePref.recordTime$default(tabkitFirstFramePref, "t_tab_request_end", null, 2, null);
                }
            } else {
                C603290Nee c603290Nee2 = mixFrameViewModel.f7283m;
                if (c603290Nee2 != null) {
                    TabkitFramePref.recordTime$default(c603290Nee2.LIZJ(mixFrameViewModel.o), "t_tab_request_end", null, 2, null);
                }
            }
            ((MixFrameViewModel) aLambdaS42S0210000_14.l1).p = true;
        }
        if (eCTabKitMixFrameResponse.getStatusCode() != 0) {
            ((MixFrameViewModel) aLambdaS42S0210000_14.l1).j.setValue(LoadStatus.InitializeError);
            ((MixFrameViewModel) aLambdaS42S0210000_14.l1).cl1(2);
        } else {
            MixFrameViewModel mixFrameViewModel2 = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
            mixFrameViewModel2.h = mixFrameViewModel2.h;
            if (!aLambdaS42S0210000_14.z2 || ((hybridList = eCTabKitMixFrameResponse.getHybridList()) != null && (sections = hybridList.getSections()) != null && (!sections.isEmpty()) && (sectionDTO = sections.get(0)) != null && (items = sectionDTO.getItems()) != null && !items.isEmpty())) {
                MixFrameViewModel mixFrameViewModel3 = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
                mixFrameViewModel3.q = true;
                mixFrameViewModel3.j.setValue(LoadStatus.InitializeSuccess);
                ((MixFrameViewModel) aLambdaS42S0210000_14.l1).h = eCTabKitMixFrameResponse.getCursor();
                ((MixFrameViewModel) aLambdaS42S0210000_14.l1).i = eCTabKitMixFrameResponse.getHasMore();
                ((MixFrameViewModel) aLambdaS42S0210000_14.l1).f.setValue(eCTabKitMixFrameResponse);
                MixFrameViewModel mixFrameViewModel4 = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
                BizConfig bizConfig = eCTabKitMixFrameResponse.getBizConfig();
                if (bizConfig != null) {
                    noMoreText = bizConfig.getNoMoreText();
                }
                mixFrameViewModel4.r = noMoreText;
                ((MixFrameViewModel) aLambdaS42S0210000_14.l1).d = eCTabKitMixFrameResponse.getPassThroughParams();
                MixFrameViewModel mixFrameViewModel5 = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
                if (!mixFrameViewModel5.i) {
                    mixFrameViewModel5.j.setValue(LoadStatus.LoadMoreEnd);
                }
            } else {
                MixFrameViewModel mixFrameViewModel6 = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
                mixFrameViewModel6.k = false;
                mixFrameViewModel6.j.setValue(LoadStatus.InitializeEmpty);
                ((MixFrameViewModel) aLambdaS42S0210000_14.l1).cl1(5);
                MixFrameViewModel mixFrameViewModel7 = (MixFrameViewModel) aLambdaS42S0210000_14.l1;
                BizConfig bizConfig2 = eCTabKitMixFrameResponse.getBizConfig();
                if (bizConfig2 != null) {
                    noMoreText = bizConfig2.getNoMoreText();
                }
                mixFrameViewModel7.r = noMoreText;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0210000_14(Function1 function1, Function1<? super Boolean, Unit> function12, MixFrameViewModel mixFrameViewModel, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function1;
        this.l1 = function12;
        this.z2 = mixFrameViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0210000_14(Function1 function1, Function1<? super Boolean, Unit> function12, ECMallFragment eCMallFragment, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function1;
        this.l1 = function12;
        this.z2 = eCMallFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S0210000_14(ExplainCardWidgetController explainCardWidgetController, ExplainCardWidgetController explainCardWidgetController2, boolean z, Function1<? super ECUIPromotion, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = explainCardWidgetController;
        this.z2 = explainCardWidgetController2;
        this.l0 = z;
    }
}
