package com.bytedance.android.shopping.inflow.common.viewmodel;

import X.C0DQM;
import X.C337620D5h;
import X.C342200DMx;
import X.C343040DQd;
import Y.AConsumerS95S0100000_7;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.model.FeedCardProduct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS57S0301000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class InFeedCardViewModel extends UselessJediViewModel {
    public InFeedParams b;
    public InFeedCardActionHelper c;
    public C342200DMx d;
    public long i;
    public long j;
    public InFeedCardRepository k;
    public final MutableLiveData e = new MutableLiveData(LoadStatus.IDLE);
    public final MutableLiveData f = new MutableLiveData(Boolean.TRUE);
    public final MutableLiveData g = new MutableLiveData(new ArrayList());
    public final MutableLiveData h = new MutableLiveData();
    public final AConsumerS95S0100000_7 l = new AConsumerS95S0100000_7(this, 75);

    /* renamed from: m, reason: collision with root package name */
    public int f7145m = -1;

    public final void cl1() {
        InFeedCardRepository inFeedCardRepository;
        T value = this.e.getValue();
        if (value != LoadStatus.LOADING && value != LoadStatus.FINISH_NO_MORE && (inFeedCardRepository = this.k) != null) {
            inFeedCardRepository.LJJI(true);
        }
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        InFeedParams inFeedParams = this.b;
        if (inFeedParams != null) {
            C343040DQd.LIZ(inFeedParams);
        }
        C342200DMx c342200DMx = this.d;
        if (c342200DMx != null) {
            c342200DMx.LJIJI(this.j, null);
        }
    }

    public final Integer bl1(FeedCard feedCard) {
        Integer numValueOf;
        List list = (List) this.g.getValue();
        if (list != null) {
            numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends FeedCard>) list, feedCard));
        } else {
            numValueOf = null;
        }
        int iLJFF = C337620D5h.LJFF(-1, numValueOf);
        if (iLJFF < 0) {
            return null;
        }
        return Integer.valueOf(iLJFF);
    }

    public final void Zk1(FeedCard feedCard, BtmItemBuilder btmItemBuilder) {
        Integer numBl1 = bl1(feedCard);
        if (numBl1 != null) {
            int iIntValue = numBl1.intValue();
            InFeedCardActionHelper inFeedCardActionHelper = this.c;
            if (inFeedCardActionHelper != null) {
                inFeedCardActionHelper.LIZLLL(feedCard, this.b, new ALambdaS480S0200000_7(this, feedCard, 114));
            }
            C342200DMx c342200DMx = this.d;
            if (c342200DMx != null) {
                c342200DMx.LJIIL(iIntValue, btmItemBuilder, null);
            }
        }
    }

    public final void Yk1(final FeedCard feedCard, final BtmItemBuilder btmItemBuilder) {
        FeedCardProduct product;
        final PromotionProductStruct product2;
        Integer numBl1;
        if (feedCard != null && (product = feedCard.getProduct()) != null && (product2 = product.getProduct()) != null && (numBl1 = bl1(feedCard)) != null) {
            final int iIntValue = numBl1.intValue();
            ALambdaS230S0300000_7 aLambdaS230S0300000_7 = new ALambdaS230S0300000_7(product2, this, feedCard, 23);
            ALambdaS57S0301000_7 aLambdaS57S0301000_7 = new ALambdaS57S0301000_7(this, feedCard, iIntValue, btmItemBuilder, 4);
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel$clickBuy$depositPresaleAppointSuccessCb$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    PromotionProductActivitiesStruct activities;
                    PromotionDepositPresaleActivity depositPresaleActivity;
                    PromotionProductPrivilegesStruct privilegeInfo = product2.getPrivilegeInfo();
                    if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
                        depositPresaleActivity.setAppointStatus(2);
                    }
                    MutableLiveData mutableLiveData = this.h;
                    Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
                    mutableLiveData.setValue(feedCard);
                    InFeedCardViewModel inFeedCardViewModel = this;
                    C342200DMx c342200DMx = inFeedCardViewModel.d;
                    if (c342200DMx != null) {
                        c342200DMx.LJIJJLI(feedCard, inFeedCardViewModel.b, iIntValue, btmItemBuilder);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (btmItemBuilder != null) {
                PageFinder pageFinder = btmItemBuilder.getPageFinder();
                Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
                EcomBcmTracker.setUnitParams(pageFinder, new BcmParams());
            }
            BcmParams bcmParams = new BcmParams();
            InFeedCardActionHelper inFeedCardActionHelper = this.c;
            if (inFeedCardActionHelper != null) {
                inFeedCardActionHelper.LIZJ(feedCard, this.b, iIntValue, aLambdaS230S0300000_7, aLambdaS57S0301000_7, function0, btmItemBuilder, bcmParams);
            }
            C342200DMx c342200DMx = this.d;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedCard, iIntValue, true, "", btmItemBuilder);
            }
        }
    }

    public final void dl1(InFeedParams params, InFeedCardActionHelper actionHelper) {
        String originLogExtra;
        C342200DMx c342200DMx;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(actionHelper, "actionHelper");
        this.b = params;
        this.c = actionHelper;
        C342200DMx c342200DMx2 = new C342200DMx();
        c342200DMx2.LIZJ(params.getTracker());
        c342200DMx2.initEventContext(TuplesKt.to("module_label", "guess_you_like_product"), TuplesKt.to("ecom_entrance_form", "guess_you_like"));
        this.d = c342200DMx2;
        Pair<String, ? extends Object>[] pairArr = new Pair[1];
        InFeedParams inFeedParams = this.b;
        if (inFeedParams == null || (originLogExtra = inFeedParams.getOriginLogExtra()) == null) {
            originLogExtra = "";
        }
        pairArr[0] = TuplesKt.to("label_info", originLogExtra);
        c342200DMx2.LIZ(pairArr);
        InFeedCardRepository inFeedCardRepositoryLIZLLL = C0DQM.LIZLLL(params);
        this.k = inFeedCardRepositoryLIZLLL;
        inFeedCardRepositoryLIZLLL.LJJII(this.l);
        if (params.getDisplay() == 0 && (c342200DMx = this.d) != null) {
            c342200DMx.LJIIJJI(new BtmItemBuilder("c9107.d72361", Boolean.FALSE));
        }
    }

    public final void al1(FeedCard feedCard, String clickArea, BtmItemBuilder btmItemBuilder) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Integer numBl1 = bl1(feedCard);
        if (numBl1 != null) {
            int iIntValue = numBl1.intValue();
            BcmParams bcmParams = new BcmParams();
            InFeedCardActionHelper inFeedCardActionHelper = this.c;
            if (inFeedCardActionHelper != null) {
                inFeedCardActionHelper.LJFF(feedCard, iIntValue, this.b, btmItemBuilder, bcmParams);
            }
            C342200DMx c342200DMx = this.d;
            if (c342200DMx != null) {
                c342200DMx.LJIL(feedCard, iIntValue, false, clickArea, btmItemBuilder);
            }
        }
    }
}
