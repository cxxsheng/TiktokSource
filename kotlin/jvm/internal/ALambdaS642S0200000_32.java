package kotlin.jvm.internal;

import X.AbstractC1625090sHY;
import X.AbstractC1652570szs;
import X.AbstractC21117617dj;
import X.C04YG;
import X.C07YS;
import X.C07YY;
import X.C1604930rl2;
import X.C1623960sFj;
import X.C1624040sFr;
import X.C1624050sFs;
import X.C1646440spz;
import X.C1649480sut;
import X.C1650320swF;
import X.C1650530swa;
import X.C1651550syE;
import X.C1651970syu;
import X.C1652300szR;
import X.C1652520szn;
import X.C21109417cP;
import X.C21120317eA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1604950rl4;
import X.InterfaceC1623900sFd;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.messagewindow.framework.container.AbsMsgWindowContainer;
import com.bytedance.android.live.messagewindow.preview.widget.PreviewMsgWinCommonWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.TabChangeSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMVICarnivalViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBannerContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCarouselViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCollectionViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopDIYContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopGroupContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicLabelStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITabViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBannerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardContainerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarnivalTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarouselViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICollectionViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIDIYCardContainerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIDIYTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIGroupCardViewModel;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes27.dex */
public class ALambdaS642S0200000_32 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(PreviewMsgWinCommonWidget previewMsgWinCommonWidget, AbstractC1625090sHY abstractC1625090sHY, int i) {
        super(3);
        this.$t = i;
        this.l1 = previewMsgWinCommonWidget;
        this.l0 = abstractC1625090sHY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVICarnivalViewState giftMVICarnivalViewState, GiftMVICarnivalTopViewModel giftMVICarnivalTopViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftMVICarnivalViewState;
        this.l1 = giftMVICarnivalTopViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftTabViewState giftTabViewState, GiftMVITabViewModel giftMVITabViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftTabViewState;
        this.l1 = giftMVITabViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftVerticalState giftVerticalState, GiftMVIVerticalListViewModel giftMVIVerticalListViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftVerticalState;
        this.l1 = giftMVIVerticalListViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIVerticalListViewModel giftMVIVerticalListViewModel, GiftVerticalState giftVerticalState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIVerticalListViewModel;
        this.l0 = giftVerticalState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIBannerViewModel giftMVIBannerViewModel, GiftTopBannerContainerViewState giftTopBannerContainerViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIBannerViewModel;
        this.l0 = giftTopBannerContainerViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVICollectionViewModel giftMVICollectionViewModel, GiftTopCollectionViewState giftTopCollectionViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVICollectionViewModel;
        this.l0 = giftTopCollectionViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIDIYTopViewModel giftMVIDIYTopViewModel, GiftDIYViewState giftDIYViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIDIYTopViewModel;
        this.l0 = giftDIYViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIGroupCardViewModel giftMVIGroupCardViewModel, GiftTopGroupContainerViewState giftTopGroupContainerViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIGroupCardViewModel;
        this.l0 = giftTopGroupContainerViewState;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS642S0200000_32(AbsMsgWindowContainer absMsgWindowContainer, AbsMsgWindowContainer<T> absMsgWindowContainer2, AbstractC1625090sHY abstractC1625090sHY) {
        super(3);
        this.$t = abstractC1625090sHY;
        this.l1 = absMsgWindowContainer;
        this.l0 = absMsgWindowContainer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIDIYCardContainerViewModel giftMVIDIYCardContainerViewModel, GiftTopDIYContainerViewState giftTopDIYContainerViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIDIYCardContainerViewModel;
        this.l0 = giftTopDIYContainerViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIBuffCardContainerViewModel giftMVIBuffCardContainerViewModel, GiftTopBuffContainerViewState giftTopBuffContainerViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIBuffCardContainerViewModel;
        this.l0 = giftTopBuffContainerViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVISearchViewModel giftMVISearchViewModel, GiftSearchViewState giftSearchViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVISearchViewModel;
        this.l0 = giftSearchViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(RoomContext roomContext, InterfaceC1604950rl4 interfaceC1604950rl4, int i) {
        super(3);
        this.$t = i;
        this.l1 = roomContext;
        this.l0 = interfaceC1604950rl4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVITopViewModel giftMVITopViewModel, GiftTopViewState giftTopViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVITopViewModel;
        this.l0 = giftTopViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVICarouselViewModel giftMVICarouselViewModel, GiftTopCarouselViewState giftTopCarouselViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVICarouselViewModel;
        this.l0 = giftTopCarouselViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS642S0200000_32(GiftMVIBuffCardViewModel giftMVIBuffCardViewModel, GiftBuffCardViewState giftBuffCardViewState, int i) {
        super(3);
        this.$t = i;
        this.l1 = giftMVIBuffCardViewModel;
        this.l0 = giftBuffCardViewState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        AbstractC1625090sHY card = (AbstractC1625090sHY) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        Map<AbstractC1625090sHY, C1624040sFr> map = ((AbsMsgWindowContainer) aLambdaS642S0200000_32.l1).p;
        C1624040sFr c1624040sFr = new C1624040sFr((AbstractC1625090sHY) aLambdaS642S0200000_32.l0);
        c1624040sFr.LIZ = (ViewGroup) obj2;
        c1624040sFr.LIZIZ = (WidgetElement) obj3;
        ((ConcurrentHashMap) map).put(card, c1624040sFr);
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_container_load");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP selectGift = (C21109417cP) obj2;
        C21109417cP selectPageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectGift, "selectGift");
        Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
        GiftMVIBannerViewModel giftMVIBannerViewModel = (GiftMVIBannerViewModel) aLambdaS642S0200000_32.l1;
        GiftTopBannerContainerViewState giftTopBannerContainerViewState = (GiftTopBannerContainerViewState) aLambdaS642S0200000_32.l0;
        IGift iGift = (IGift) selectGift.LIZ();
        ((GiftMVIBannerViewModel) aLambdaS642S0200000_32.l1).u.LJIILIIL();
        giftMVIBannerViewModel.LJJIJIL(select, giftTopBannerContainerViewState, iGift);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu<GiftTopBuffContainerViewState> select = (C1651970syu) obj;
        C21109417cP selectGift = (C21109417cP) obj2;
        C21109417cP selectPageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectGift, "selectGift");
        Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
        ((GiftMVIBuffCardContainerViewModel) aLambdaS642S0200000_32.l1).LJJIJIL(select, (GiftTopBuffContainerViewState) aLambdaS642S0200000_32.l0, (IGift) selectGift.LIZ(), ((GiftMVIBuffCardContainerViewModel) aLambdaS642S0200000_32.l1).v.LJIILIIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP selectGift = (C21109417cP) obj2;
        C21109417cP selectPageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectGift, "selectGift");
        Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
        GiftMVICarouselViewModel giftMVICarouselViewModel = (GiftMVICarouselViewModel) aLambdaS642S0200000_32.l1;
        GiftTopCarouselViewState giftTopCarouselViewState = (GiftTopCarouselViewState) aLambdaS642S0200000_32.l0;
        IGift iGift = (IGift) selectGift.LIZ();
        ((GiftMVICarouselViewModel) aLambdaS642S0200000_32.l1).u.LJIILIIL();
        giftMVICarouselViewModel.LJJIJIL(select, giftTopCarouselViewState, iGift);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP selectGift = (C21109417cP) obj2;
        C21109417cP selectPageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectGift, "selectGift");
        Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
        GiftMVICollectionViewModel giftMVICollectionViewModel = (GiftMVICollectionViewModel) aLambdaS642S0200000_32.l1;
        GiftTopCollectionViewState giftTopCollectionViewState = (GiftTopCollectionViewState) aLambdaS642S0200000_32.l0;
        IGift iGift = (IGift) selectGift.LIZ();
        ((GiftMVICollectionViewModel) aLambdaS642S0200000_32.l1).u.LJIILIIL();
        giftMVICollectionViewModel.LJJIJIL(select, giftTopCollectionViewState, iGift);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP selectedGift = (C21109417cP) obj2;
        C21109417cP selectPageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectedGift, "selectedGift");
        Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
        GiftMVIDIYCardContainerViewModel giftMVIDIYCardContainerViewModel = (GiftMVIDIYCardContainerViewModel) aLambdaS642S0200000_32.l1;
        GiftTopDIYContainerViewState giftTopDIYContainerViewState = (GiftTopDIYContainerViewState) aLambdaS642S0200000_32.l0;
        IGift iGift = (IGift) selectedGift.LIZ();
        ((GiftMVIDIYCardContainerViewModel) aLambdaS642S0200000_32.l1).v.LJIILIIL();
        giftMVIDIYCardContainerViewModel.LJJIJIL(select, giftTopDIYContainerViewState, iGift);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu<GiftDIYViewState> select = (C1651970syu) obj;
        C21109417cP gift = (C21109417cP) obj2;
        C21109417cP marketingInfo = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(marketingInfo, "marketingInfo");
        ((GiftMVIDIYTopViewModel) aLambdaS642S0200000_32.l1).LJJJJJ(select, (GiftDIYViewState) aLambdaS642S0200000_32.l0, (IGift) gift.LIZ(), (IGiftMarketingInfo) ((Pair) marketingInfo.LIZ()).getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP selectGift = (C21109417cP) obj2;
        C21109417cP selectPageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectGift, "selectGift");
        Intrinsics.checkNotNullParameter(selectPageType, "selectPageType");
        GiftMVIGroupCardViewModel giftMVIGroupCardViewModel = (GiftMVIGroupCardViewModel) aLambdaS642S0200000_32.l1;
        GiftTopGroupContainerViewState giftTopGroupContainerViewState = (GiftTopGroupContainerViewState) aLambdaS642S0200000_32.l0;
        IGift iGift = (IGift) selectGift.LIZ();
        ((GiftMVIGroupCardViewModel) aLambdaS642S0200000_32.l1).u.LJIILIIL();
        giftMVIGroupCardViewModel.getClass();
        GiftMVIGroupCardViewModel.LJJIJIL(select, giftTopGroupContainerViewState, iGift);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        AbstractC1625090sHY card = (AbstractC1625090sHY) obj;
        Intrinsics.checkNotNullParameter(card, "card");
        Map<AbstractC1625090sHY, C1624050sFs> map = ((PreviewMsgWinCommonWidget) aLambdaS642S0200000_32.l1).b;
        C1624050sFs c1624050sFs = new C1624050sFs((AbstractC1625090sHY) aLambdaS642S0200000_32.l0);
        c1624050sFs.LIZ = (ViewGroup) obj2;
        c1624050sFs.LIZIZ = (WidgetElement) obj3;
        ((ConcurrentHashMap) map).put(card, c1624050sFs);
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_container_load");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP selectedGiftExtra = (C21109417cP) obj2;
        C21109417cP pageType = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(selectedGiftExtra, "selectedGiftExtra");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (selectedGiftExtra.LIZJ && ((Number) pageType.LIZ()).intValue() == 23) {
            InterfaceC21118517ds<GiftMVICarnivalViewState, Map<String, Object>> lynxParams = ((GiftMVICarnivalViewState) aLambdaS642S0200000_32.l0).getLynxParams();
            GiftMVICarnivalTopViewModel giftMVICarnivalTopViewModel = (GiftMVICarnivalTopViewModel) aLambdaS642S0200000_32.l1;
            String metaInfo = ((GiftExtraInfo) selectedGiftExtra.LIZ()).getMetaInfo();
            if (metaInfo == null) {
                metaInfo = "";
            }
            Map<String, Object> mapLJJIJIL = giftMVICarnivalTopViewModel.LJJIJIL(null, metaInfo);
            select.getClass();
            C1651970syu.LJIIIZ(lynxParams, mapLJJIJIL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        InterfaceC1162704Zy<RoomRankMessage> interfaceC1162704ZyRl1;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyPl1;
        RoomRankMessage roomRankMessage = (RoomRankMessage) obj;
        if (roomRankMessage != null) {
            RoomContext roomContext = (RoomContext) aLambdaS642S0200000_32.l1;
            int i = 0;
            if (roomContext == null || (interfaceC1162704ZyPl1 = roomContext.Pl1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyPl1.getValue(), Boolean.TRUE)) {
                ArrayList arrayList = new ArrayList();
                List<RoomRankMessage.IRoomRank> ranks = roomRankMessage.getRanks();
                if (ranks != null && (!ranks.isEmpty())) {
                    for (Object obj4 : ranks) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RoomRankMessage.IRoomRank iRoomRank = (RoomRankMessage.IRoomRank) obj4;
                        arrayList.add(new C1604930rl2(iRoomRank.getUser(), i2, iRoomRank.getProfileHidden(), iRoomRank.getScoreStr()));
                        i = i2;
                    }
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyRl1 = roomContextLIZLLL.rl1()) != null) {
                    interfaceC1162704ZyRl1.setValue(roomRankMessage);
                }
                ((InterfaceC1604950rl4) aLambdaS642S0200000_32.l0).LIZ(arrayList);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        GiftExtraInfo giftExtraInfoLJIIJ;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP gift = (C21109417cP) obj2;
        C21109417cP marketingInfo = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(gift, "gift");
        Intrinsics.checkNotNullParameter(marketingInfo, "marketingInfo");
        GiftMVIBuffCardViewModel giftMVIBuffCardViewModel = (GiftMVIBuffCardViewModel) aLambdaS642S0200000_32.l1;
        GiftBuffCardViewState giftBuffCardViewState = (GiftBuffCardViewState) aLambdaS642S0200000_32.l0;
        IGift iGift = (IGift) gift.LIZ();
        IGiftMarketingInfo iGiftMarketingInfo = (IGiftMarketingInfo) ((Pair) marketingInfo.LIZ()).getFirst();
        giftMVIBuffCardViewModel.getClass();
        if (iGift != null && iGiftMarketingInfo != null) {
            GiftExtraRepo giftExtraRepo = giftMVIBuffCardViewModel.v;
            if (giftExtraRepo != null) {
                giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(iGift.getId());
            } else {
                giftExtraInfoLJIIJ = null;
            }
            if (C1651550syE.LJ(iGiftMarketingInfo) && giftExtraInfoLJIIJ != null && iGiftMarketingInfo.getBuffMergeType() == IGiftMarketingInfo.BuffMergeType.Both.getValue() && Lists.notEmpty(giftExtraInfoLJIIJ.getGiftBuffInfos())) {
                Map mapLIZIZ = C1651550syE.LIZIZ(iGift, iGiftMarketingInfo, null, null, null, null);
                InterfaceC21118517ds<GiftBuffCardViewState, Map<String, Object>> giftMarketingInfo = giftBuffCardViewState.getGiftMarketingInfo();
                select.getClass();
                C1651970syu.LJIIIZ(giftMarketingInfo, mapLIZIZ);
            } else {
                InterfaceC21118517ds<GiftBuffCardViewState, Map<String, Object>> giftMarketingInfo2 = giftBuffCardViewState.getGiftMarketingInfo();
                Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                select.getClass();
                C1651970syu.LJIIIZ(giftMarketingInfo2, mapEmptyMap);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        DIYGiftCardInfo dIYGiftCardInfo;
        long id;
        C1652300szR c1652300szR;
        boolean z;
        String cellText;
        int totalDiamonds;
        DIYGiftCardInfo dIYGiftCardInfo2;
        DIYGiftCardInfo dIYGiftCardInfo3;
        CardLockInfo lockInfo;
        DIYGiftCardInfo dIYGiftCardInfo4;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP diyCard = (C21109417cP) obj2;
        C21109417cP selectPosition = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(diyCard, "diyCard");
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        ((GiftMVISearchViewModel) aLambdaS642S0200000_32.l1).f6495X = GiftBuffCardHelper.Companion.LJIIIIZZ((DIYGiftCardInfo) diyCard.LIZ(), ((GiftMVISearchViewModel) aLambdaS642S0200000_32.l1).D.LJIIJ());
        GiftMVISearchViewModel giftMVISearchViewModel = (GiftMVISearchViewModel) aLambdaS642S0200000_32.l1;
        C1650530swa c1650530swa = giftMVISearchViewModel.M;
        C1652520szn c1652520szn = giftMVISearchViewModel.f6495X;
        DIYGiftCardInfo dIYGiftCardInfo5 = null;
        if (c1652520szn != null) {
            dIYGiftCardInfo = c1652520szn.LIZ;
        } else {
            dIYGiftCardInfo = null;
        }
        c1650530swa.b = dIYGiftCardInfo;
        IGift iGiftLJIIJ = giftMVISearchViewModel.D.LJIIJ();
        if (iGiftLJIIJ != null) {
            iGiftLJIIJ.getId();
        }
        GiftMVISearchViewModel giftMVISearchViewModel2 = (GiftMVISearchViewModel) aLambdaS642S0200000_32.l1;
        GiftExtraRepo giftExtraRepo = giftMVISearchViewModel2.w;
        IGift iGiftLJIIJ2 = giftMVISearchViewModel2.D.LJIIJ();
        if (iGiftLJIIJ2 != null) {
            id = iGiftLJIIJ2.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ != null && giftExtraInfoLJIIJ.getDiyGiftToolbarInfo() != null) {
            GiftMVISearchViewModel giftMVISearchViewModel3 = (GiftMVISearchViewModel) aLambdaS642S0200000_32.l1;
            GiftSearchViewState giftSearchViewState = (GiftSearchViewState) aLambdaS642S0200000_32.l0;
            C1652520szn c1652520szn2 = giftMVISearchViewModel3.f6495X;
            if (c1652520szn2 != null) {
                c1652300szR = c1652520szn2.LIZIZ;
            } else {
                c1652300szR = null;
            }
            int iIntValue = ((Number) selectPosition.LIZ()).intValue();
            C1652520szn c1652520szn3 = ((GiftMVISearchViewModel) aLambdaS642S0200000_32.l1).f6495X;
            if (c1652520szn3 != null && (dIYGiftCardInfo4 = c1652520szn3.LIZ) != null && !C1649480sut.LIZJ(dIYGiftCardInfo4)) {
                z = true;
            } else {
                z = false;
            }
            C1652520szn c1652520szn4 = ((GiftMVISearchViewModel) aLambdaS642S0200000_32.l1).f6495X;
            if (c1652520szn4 != null && (dIYGiftCardInfo3 = c1652520szn4.LIZ) != null && (lockInfo = dIYGiftCardInfo3.getLockInfo()) != null) {
                cellText = lockInfo.getCellText();
            } else {
                cellText = null;
            }
            C1652520szn c1652520szn5 = ((GiftMVISearchViewModel) aLambdaS642S0200000_32.l1).f6495X;
            if (c1652520szn5 != null && (dIYGiftCardInfo2 = c1652520szn5.LIZ) != null) {
                totalDiamonds = (int) dIYGiftCardInfo2.getTotalDiamonds();
            } else {
                totalDiamonds = 0;
            }
            C1652520szn c1652520szn6 = ((GiftMVISearchViewModel) aLambdaS642S0200000_32.l1).f6495X;
            if (c1652520szn6 != null) {
                dIYGiftCardInfo5 = c1652520szn6.LIZ;
            }
            GiftMVISearchViewModel.LJJIJIL(giftMVISearchViewModel3, select, giftSearchViewState, c1652300szR, iIntValue, z, cellText, totalDiamonds, null, dIYGiftCardInfo5, 64);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) throws Throwable {
        C1651970syu select = (C1651970syu) obj;
        C21109417cP scrollGuideInfo = (C21109417cP) obj2;
        C21109417cP showStatus = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(scrollGuideInfo, "scrollGuideInfo");
        Intrinsics.checkNotNullParameter(showStatus, "showStatus");
        if (showStatus.LIZ() != showStatus.LIZIZ() || !Intrinsics.areEqual(scrollGuideInfo.LIZ(), scrollGuideInfo.LIZIZ())) {
            InterfaceC21117017dd giftTabItemList = ((GiftTabViewState) aLambdaS642S0200000_32.l0).getGiftTabItemList();
            GiftMVITabViewModel giftMVITabViewModel = (GiftMVITabViewModel) aLambdaS642S0200000_32.l1;
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftTabItemList;
            int i = 0;
            int i2 = 0;
            for (Object obj4 : (Iterable) abstractC21117617dj.LIZJ()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MVIState mVIState = (MVIState) obj4;
                if (giftMVITabViewModel.LJJIZ(i2) == 15) {
                    try {
                        new C1651970syu(i);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        C1651970syu.LJIIIZ(((GiftTabItem) mVIState).getScrollGuideState(), new ScrollGuideState((ScrollGuideStatus) showStatus.LIZ(), (IScrollPageNameInfo) scrollGuideInfo.LIZ(), Long.valueOf(giftMVITabViewModel.F.w)));
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                        }
                        throw th;
                    }
                }
                i2 = i3;
                i = 0;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        UpdateTopViewSource updateTopViewSource;
        int iIntValue;
        InterfaceC21118517ds<GiftTabViewState, Integer> tabType;
        C1651970syu<GiftTopViewState> select = (C1651970syu) obj;
        C21109417cP isFirstScreen = (C21109417cP) obj2;
        C21109417cP selectedGiftIsShow = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(isFirstScreen, "isFirstScreen");
        Intrinsics.checkNotNullParameter(selectedGiftIsShow, "selectedGiftIsShow");
        ((GiftMVITopViewModel) aLambdaS642S0200000_32.l1).P0 = (HashMap) isFirstScreen.LIZ();
        ((GiftMVITopViewModel) aLambdaS642S0200000_32.l1).V0 = ((Boolean) selectedGiftIsShow.LIZ()).booleanValue();
        if (!((GiftMVITopViewModel) aLambdaS642S0200000_32.l1).L.LJIILIIL()) {
            GiftMVITopViewModel giftMVITopViewModel = (GiftMVITopViewModel) aLambdaS642S0200000_32.l1;
            GiftTopViewState giftTopViewState = (GiftTopViewState) aLambdaS642S0200000_32.l0;
            if (Intrinsics.areEqual(giftMVITopViewModel.P0.get(Integer.valueOf(giftMVITopViewModel.V)), Boolean.FALSE) && !giftMVITopViewModel.V0) {
                giftMVITopViewModel.LJJJJJL(false, UpdateTopViewSource.SCROLL, giftMVITopViewModel.Z);
            } else {
                GiftListBusinessState.GiftSelected giftSelected = giftMVITopViewModel.H0;
                if (giftSelected != null) {
                    GiftTabViewState giftTabViewState = giftMVITopViewModel.f6500X;
                    if (giftTabViewState != null && (tabType = giftTabViewState.getTabType()) != null) {
                        select.getClass();
                        iIntValue = ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
                    } else {
                        iIntValue = 0;
                    }
                    giftMVITopViewModel.LJJJJ(select, giftSelected, giftTopViewState, giftTabViewState, iIntValue, UpdateTopViewSource.SCROLL, false);
                } else {
                    GiftTabViewState giftTabViewState2 = giftMVITopViewModel.f6500X;
                    Pair<Long, ? extends IGiftTopic> pair = giftMVITopViewModel.f6501Y;
                    if (giftMVITopViewModel.M.LJIIJJI()) {
                        updateTopViewSource = UpdateTopViewSource.SCROLL;
                    } else {
                        updateTopViewSource = null;
                    }
                    giftMVITopViewModel.LJJIL(select, giftTabViewState2, giftTopViewState, pair, false, updateTopViewSource);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) throws Throwable {
        int i;
        C1651970syu<GiftVerticalState> select = (C1651970syu) obj;
        C21109417cP tab = (C21109417cP) obj2;
        C21109417cP orderRule = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(orderRule, "orderRule");
        C1650320swF c1650320swF = (C1650320swF) tab.LIZIZ();
        C1650320swF c1650320swF2 = (C1650320swF) tab.LIZ();
        int iIntValue = ((Number) orderRule.LIZ()).intValue();
        if (c1650320swF2 != null) {
            if (((Number) orderRule.LIZ()).intValue() != ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).LJJJIL(c1650320swF2.LIZ)) {
                ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).LJLJJI(c1650320swF2.LIZ, iIntValue);
                boolean z = !C1646440spz.LJIILIIL().LJ();
                GiftMVIVerticalListViewModel giftMVIVerticalListViewModel = (GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1;
                giftMVIVerticalListViewModel.LJJLIIJ(select, (GiftVerticalState) aLambdaS642S0200000_32.l0, giftMVIVerticalListViewModel.N.Wh1(giftMVIVerticalListViewModel.V0.i), ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).V0.i, z, true);
            }
            if ((c1650320swF == null || c1650320swF.LIZ != c1650320swF2.LIZ) && (i = c1650320swF2.LIZ) != -1 && c1650320swF2.LIZJ != TabChangeSource.Slide) {
                GiftMVIVerticalListViewModel giftMVIVerticalListViewModel2 = (GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1;
                GiftVerticalState giftVerticalState = (GiftVerticalState) aLambdaS642S0200000_32.l0;
                InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
                select.getClass();
                giftMVIVerticalListViewModel2.LJJLIIIJJI(select, giftVerticalState, i, ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue(), true, "click");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        DIYGiftCardInfo dIYGiftCardInfo;
        long id;
        C1652300szR c1652300szR;
        boolean z;
        String cellText;
        int totalDiamonds;
        Boolean boolValueOf;
        DIYGiftCardInfo dIYGiftCardInfo2;
        CardLockInfo lockInfo;
        DIYGiftCardInfo dIYGiftCardInfo3;
        DIYGiftCardInfo dIYGiftCardInfo4;
        CardLockInfo lockInfo2;
        DIYGiftCardInfo dIYGiftCardInfo5;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP diyCard = (C21109417cP) obj2;
        C21109417cP selectPosition = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(diyCard, "diyCard");
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).b2 = GiftBuffCardHelper.Companion.LJIIIIZZ((DIYGiftCardInfo) diyCard.LIZ(), ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).Q.LJIIJ());
        GiftMVIVerticalListViewModel giftMVIVerticalListViewModel = (GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1;
        C1650530swa c1650530swa = giftMVIVerticalListViewModel.K;
        C1652520szn c1652520szn = giftMVIVerticalListViewModel.b2;
        DIYGiftCardInfo dIYGiftCardInfo6 = null;
        if (c1652520szn != null) {
            dIYGiftCardInfo = c1652520szn.LIZ;
        } else {
            dIYGiftCardInfo = null;
        }
        c1650530swa.b = dIYGiftCardInfo;
        IGift iGiftLJIIJ = giftMVIVerticalListViewModel.Q.LJIIJ();
        if (iGiftLJIIJ != null) {
            iGiftLJIIJ.getId();
        }
        GiftMVIVerticalListViewModel giftMVIVerticalListViewModel2 = (GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1;
        GiftExtraRepo giftExtraRepo = giftMVIVerticalListViewModel2.I;
        IGift iGiftLJIIJ2 = giftMVIVerticalListViewModel2.Q.LJIIJ();
        if (iGiftLJIIJ2 != null) {
            id = iGiftLJIIJ2.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ != null && giftExtraInfoLJIIJ.getDiyGiftToolbarInfo() != null) {
            GiftMVIVerticalListViewModel giftMVIVerticalListViewModel3 = (GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1;
            GiftVerticalState giftVerticalState = (GiftVerticalState) aLambdaS642S0200000_32.l0;
            C1652520szn c1652520szn2 = giftMVIVerticalListViewModel3.b2;
            if (c1652520szn2 != null) {
                c1652300szR = c1652520szn2.LIZIZ;
            } else {
                c1652300szR = null;
            }
            int iIntValue = ((Number) selectPosition.LIZ()).intValue();
            C1652520szn c1652520szn3 = ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).b2;
            if (c1652520szn3 != null && (dIYGiftCardInfo5 = c1652520szn3.LIZ) != null && !C1649480sut.LIZJ(dIYGiftCardInfo5)) {
                z = true;
            } else {
                z = false;
            }
            C1652520szn c1652520szn4 = ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).b2;
            if (c1652520szn4 != null && (dIYGiftCardInfo4 = c1652520szn4.LIZ) != null && (lockInfo2 = dIYGiftCardInfo4.getLockInfo()) != null) {
                cellText = lockInfo2.getCellText();
            } else {
                cellText = null;
            }
            C1652520szn c1652520szn5 = ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).b2;
            if (c1652520szn5 != null && (dIYGiftCardInfo3 = c1652520szn5.LIZ) != null) {
                totalDiamonds = (int) dIYGiftCardInfo3.getTotalDiamonds();
            } else {
                totalDiamonds = 0;
            }
            C1652520szn c1652520szn6 = ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).b2;
            if (c1652520szn6 != null && (dIYGiftCardInfo2 = c1652520szn6.LIZ) != null && (lockInfo = dIYGiftCardInfo2.getLockInfo()) != null) {
                boolValueOf = Boolean.valueOf(lockInfo.getUseCustomButtonColor());
            } else {
                boolValueOf = null;
            }
            C1652520szn c1652520szn7 = ((GiftMVIVerticalListViewModel) aLambdaS642S0200000_32.l1).b2;
            if (c1652520szn7 != null) {
                dIYGiftCardInfo6 = c1652520szn7.LIZ;
            }
            GiftMVIVerticalListViewModel.LJJIJL(giftMVIVerticalListViewModel3, select, giftVerticalState, c1652300szR, iIntValue, z, cellText, totalDiamonds, boolValueOf, null, dIYGiftCardInfo6, 128);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS642S0200000_32 aLambdaS642S0200000_32, Object obj, Object obj2, Object obj3) {
        AbstractC21117617dj abstractC21117617dj;
        int i;
        MVIState mVIState;
        TopicLabelStatus topicLabelStatus;
        TopicLabelStatus topicLabelStatus2;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP status = (C21109417cP) obj2;
        C21109417cP topic = (C21109417cP) obj3;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Pair pair = (Pair) topic.LIZIZ();
        if (pair != null) {
            GiftTabViewState giftTabViewState = (GiftTabViewState) aLambdaS642S0200000_32.l0;
            GiftMVITabViewModel giftMVITabViewModel = (GiftMVITabViewModel) aLambdaS642S0200000_32.l1;
            if (((Number) pair.getFirst()).longValue() != ((Number) ((Pair) topic.LIZ()).getFirst()).longValue()) {
                abstractC21117617dj = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
                i = 0;
                for (Object obj4 : (Iterable) abstractC21117617dj.LIZJ()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    mVIState = (MVIState) obj4;
                    if (giftMVITabViewModel.LJJIZ(i) == ((Number) pair.getFirst()).longValue()) {
                        try {
                            new C1651970syu(0);
                            InterfaceC21118517ds<GiftTabItem, TopicLabelStatus> topicLabelIconStatus = ((GiftTabItem) mVIState).getTopicLabelIconStatus();
                            if (!((Collection) pair.getSecond()).isEmpty()) {
                                topicLabelStatus2 = TopicLabelStatus.ARROW_DOWN;
                            } else {
                                topicLabelStatus2 = TopicLabelStatus.ARROW_GONE;
                            }
                            C1651970syu.LJIIIZ(topicLabelIconStatus, topicLabelStatus2);
                            if (!mVIState.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                            }
                        } finally {
                        }
                    }
                    i = i2;
                }
            }
        }
        if (!Intrinsics.areEqual(status.LIZ(), status.LIZIZ())) {
            InterfaceC21117017dd giftTabItemList = ((GiftTabViewState) aLambdaS642S0200000_32.l0).getGiftTabItemList();
            GiftMVITabViewModel giftMVITabViewModel2 = (GiftMVITabViewModel) aLambdaS642S0200000_32.l1;
            abstractC21117617dj = (AbstractC21117617dj) giftTabItemList;
            int i3 = 0;
            for (Object obj5 : (Iterable) abstractC21117617dj.LIZJ()) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                mVIState = (MVIState) obj5;
                if (giftMVITabViewModel2.LJJIZ(i) == ((Number) ((Pair) topic.LIZ()).getFirst()).longValue()) {
                    try {
                        new C1651970syu(0);
                        InterfaceC21118517ds<GiftTabItem, TopicLabelStatus> topicLabelIconStatus2 = ((GiftTabItem) mVIState).getTopicLabelIconStatus();
                        if (((Boolean) status.LIZ()).booleanValue()) {
                            topicLabelStatus = TopicLabelStatus.ARROW_UP;
                        } else if (!((Collection) ((Pair) topic.LIZ()).getSecond()).isEmpty()) {
                            topicLabelStatus = TopicLabelStatus.ARROW_DOWN;
                        } else {
                            topicLabelStatus = TopicLabelStatus.ARROW_GONE;
                        }
                        C1651970syu.LJIIIZ(topicLabelIconStatus2, topicLabelStatus);
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                        }
                    } finally {
                    }
                }
                i3 = i4;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x05f6, code lost:
    
        new X.C1651970syu(0);
        r0 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0631, code lost:
    
        if ((!r5.modifiedProperties.isEmpty()) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0633, code lost:
    
        ((X.C21120317eA) r4.LIZJ()).LJ(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x063c, code lost:
    
        if (r8 < 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x063e, code lost:
    
        ((com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel) r56.l1).LJLIIIL(r7, (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState) r56.l0, r3, r8, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE, -1, "", r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0681, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x068a, code lost:
    
        if ((!r12.modifiedProperties.isEmpty()) != false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x068c, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r11).LIZJ()).LJ(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0697, code lost:
    
        throw r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS642S0200000_32 r56, java.lang.Object r57, java.lang.Object r58, java.lang.Object r59) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS642S0200000_32.invoke$9(kotlin.jvm.internal.ALambdaS642S0200000_32, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
