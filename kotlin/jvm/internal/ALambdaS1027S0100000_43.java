package kotlin.jvm.internal;

import X.AbstractC21065217Ot;
import X.C0AHM;
import X.C0AHN;
import X.C1443580nYn;
import X.C1485830oew;
import X.C1510005ot;
import X.C1566205xx;
import X.C1646760sqV;
import X.C17UW;
import X.C17UX;
import X.C21065117Os;
import X.C21072517Ro;
import X.C21074117Se;
import X.C21223317um;
import android.view.ViewGroup;
import com.bytedance.android.goldboxentrance.api.EntranceResult;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.fansclub.FansClubDataService;
import com.bytedance.android.live.profit.fansclub.FansClubRepository;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.live.profit.livepet.instance.LivePetInstance;
import com.bytedance.android.live.profit.lottery.IGetLotteryInfoResult;
import com.bytedance.android.live.profit.lottery.ILotteryInfo;
import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.profit.redpacket.RedPacketApiDataSource;
import com.bytedance.android.live.profit.redpacket.RedPacketIconModelLoadService;
import com.bytedance.android.live.profit.redpacket.RedPacketRepository;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dispatch.instance.generated.AnchorAnnouncementProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.StableModeContextProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.SubscribeAnchorProxy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIVerticalListView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftCounterPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTopicVerticalPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftVerticalPageItem;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.GiftMVITopicPageListView;
import io.reactivex.subjects.SingleSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes39.dex */
public class ALambdaS1027S0100000_43 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew, int i) {
        super(3);
        this.$t = i;
        this.l0 = goldCoinEntranceWidgetNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(RedPacketRepository redPacketRepository, int i) {
        super(3);
        this.$t = i;
        this.l0 = redPacketRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(AnchorAnnouncementProxy anchorAnnouncementProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = anchorAnnouncementProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(GiftMVIVerticalListView giftMVIVerticalListView, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftMVIVerticalListView;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(FansClubDataService fansClubDataService, int i) {
        super(3);
        this.$t = i;
        this.l0 = fansClubDataService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(SubscribeAnchorProxy subscribeAnchorProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = subscribeAnchorProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(StableModeContextProxy stableModeContextProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = stableModeContextProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(LotteryRepository lotteryRepository, int i) {
        super(3);
        this.$t = i;
        this.l0 = lotteryRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(LivePetInstance livePetInstance, int i) {
        super(3);
        this.$t = i;
        this.l0 = livePetInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(GiftMVITopicPageListView giftMVITopicPageListView, int i) {
        super(3);
        this.$t = i;
        this.l0 = giftMVITopicPageListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(GoldCoinEntranceWidget goldCoinEntranceWidget, int i) {
        super(3);
        this.$t = i;
        this.l0 = goldCoinEntranceWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1027S0100000_43(RedPacketIconModelLoadService redPacketIconModelLoadService, int i) {
        super(3);
        this.$t = i;
        this.l0 = redPacketIconModelLoadService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        ViewGroup viewGroup = (ViewGroup) obj;
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        GiftMVITopicPageListView giftMVITopicPageListView = (GiftMVITopicPageListView) aLambdaS1027S0100000_43.l0;
        return new GiftTopicVerticalPageItem(giftMVITopicPageListView.LJIIL, iIntValue, viewGroup, giftMVITopicPageListView.LJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((SubscribeAnchorProxy) aLambdaS1027S0100000_43.l0).LIZ.LIZ(entry, (IBaseCallbackSchemaHandler.SchemaCallback) obj2, fullSchema);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((SubscribeAnchorProxy) aLambdaS1027S0100000_43.l0).LIZ.LIZIZ(entry, (IBaseCallbackSchemaHandler.SchemaCallback) obj2, fullSchema);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        IGetFansclubHomepageResult iGetFansclubHomepageResult = (IGetFansclubHomepageResult) obj;
        if (iGetFansclubHomepageResult != null) {
            FansClubRepository fansClubRepository = ((FansClubDataService) aLambdaS1027S0100000_43.l0).b;
            fansClubRepository.getClass();
            fansClubRepository.LJIIIIZZ(iGetFansclubHomepageResult);
        } else {
            ((FansClubDataService) aLambdaS1027S0100000_43.l0).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        C0AHN c0ahnLIZ;
        String str;
        EntranceResult entranceResult = (EntranceResult) obj;
        String str2 = null;
        if (entranceResult != null && (c0ahnLIZ = C0AHM.LIZ(entranceResult)) != null && (str = c0ahnLIZ.LIZ) != null && str.length() != 0) {
            GoldCoinEntranceWidget goldCoinEntranceWidget = (GoldCoinEntranceWidget) aLambdaS1027S0100000_43.l0;
            DataCenter dataCenter = goldCoinEntranceWidget.dataCenter;
            if (c0ahnLIZ != null) {
                str2 = c0ahnLIZ.LIZ;
            }
            goldCoinEntranceWidget.Lg(dataCenter, str2, c0ahnLIZ);
        } else {
            ((GoldCoinEntranceWidget) aLambdaS1027S0100000_43.l0).Kg();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        C0AHN c0ahnLIZ;
        String str;
        EntranceResult entranceResult = (EntranceResult) obj;
        String str2 = null;
        if (entranceResult != null && (c0ahnLIZ = C0AHM.LIZ(entranceResult)) != null && (str = c0ahnLIZ.LIZ) != null && str.length() != 0) {
            GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew = (GoldCoinEntranceWidgetNew) aLambdaS1027S0100000_43.l0;
            DataCenter dataCenter = goldCoinEntranceWidgetNew.dataCenter;
            if (c0ahnLIZ != null) {
                str2 = c0ahnLIZ.LIZ;
            }
            goldCoinEntranceWidgetNew.Lg(dataCenter, str2, c0ahnLIZ);
        } else {
            ((GoldCoinEntranceWidgetNew) aLambdaS1027S0100000_43.l0).Kg();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        String str = (String) obj3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page load fail, url = ");
        sb.append((String) obj2);
        sb.append(", reason = ");
        sb.append(str);
        C21223317um.LIZJ(4, "LivePet/Instance", StringBuilderCache.release(sb), null);
        SingleSubject<AbstractC21065217Ot> singleSubject = ((LivePetInstance) aLambdaS1027S0100000_43.l0).LJFF;
        if (str == null) {
            str = "";
        }
        singleSubject.onSuccess(new C21065117Os(str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        ViewGroup viewGroup = (ViewGroup) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (iIntValue2 != 1) {
            if (iIntValue2 != 2) {
                return new GiftVerticalPageItem(iIntValue, viewGroup, ((GiftMVIVerticalListView) aLambdaS1027S0100000_43.l0).LJIIJJI);
            }
            if (C1646760sqV.LJI()) {
                GiftMVIVerticalListView giftMVIVerticalListView = (GiftMVIVerticalListView) aLambdaS1027S0100000_43.l0;
                return new GiftMVITopicPageListView(viewGroup, iIntValue, giftMVIVerticalListView.LJIILIIL, giftMVIVerticalListView.LJIIJJI);
            }
            return new GiftVerticalPageItem(iIntValue, viewGroup, ((GiftMVIVerticalListView) aLambdaS1027S0100000_43.l0).LJIIJJI);
        }
        return new GiftCounterPageItem(viewGroup);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        long jCurrentTimeMillis;
        ILotteryInfo lotteryInfo;
        C21072517Ro c21072517RoLIZIZ;
        IGetLotteryInfoResult iGetLotteryInfoResult = (IGetLotteryInfoResult) obj;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj2;
        BackendItem backendItem = (BackendItem) obj3;
        if (backendGeneratedData != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - backendGeneratedData.localBackendResponseTimeStamp;
        } else {
            jCurrentTimeMillis = 0;
        }
        if (backendItem != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - backendItem.localItemResponseTimeStamp;
        }
        if (iGetLotteryInfoResult != null && (lotteryInfo = iGetLotteryInfoResult.getLotteryInfo()) != null && (c21072517RoLIZIZ = C17UW.LIZIZ(lotteryInfo, jCurrentTimeMillis)) != null && c21072517RoLIZIZ.LIZIZ == 1 && c21072517RoLIZIZ != null) {
            LotteryRepository lotteryRepository = (LotteryRepository) aLambdaS1027S0100000_43.l0;
            if (lotteryRepository.g.c instanceof C1443580nYn) {
                lotteryRepository.LJII(new Lottery(new C1485830oew(c21072517RoLIZIZ)));
                LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_init_api_backend;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success lotteryid = ");
                sb.append(c21072517RoLIZIZ.LIZ);
                LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
                lotteryRepository.LIZ(c21072517RoLIZIZ);
                C17UX.LIZLLL(lotteryRepository, c21072517RoLIZIZ);
            }
            LotteryTraceMonitor.LIZ(LotteryTraceMonitor.EventName.lottery_init_api_backend, "fail lotteryid is null");
        } else {
            ((LotteryRepository) aLambdaS1027S0100000_43.l0).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list) {
                if (((ILuckyBoxResponseData) obj4).getBoxStatus() != 1) {
                    arrayList.add(obj4);
                }
            }
            RedPacketIconModelLoadService redPacketIconModelLoadService = (RedPacketIconModelLoadService) aLambdaS1027S0100000_43.l0;
            if (!arrayList.isEmpty()) {
                redPacketIconModelLoadService.LIZIZ(null);
            }
        } else {
            ((RedPacketIconModelLoadService) aLambdaS1027S0100000_43.l0).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list) {
                if (((ILuckyBoxResponseData) obj4).getBoxStatus() != 1) {
                    arrayList.add(obj4);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(RedPacketApiDataSource.LIZJ((ILuckyBoxResponseData) it.next()));
            }
            RedPacketRepository redPacketRepository = (RedPacketRepository) aLambdaS1027S0100000_43.l0;
            redPacketRepository.LJIIIZ(arrayList2);
            C21074117Se.LJFF(arrayList2, redPacketRepository);
        } else {
            ((RedPacketRepository) aLambdaS1027S0100000_43.l0).LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((AnchorAnnouncementProxy) aLambdaS1027S0100000_43.l0).LIZ.getClass();
        String str = entry.LIZ.get("type");
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, "list")) {
            ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(null, OpenAnnounceBaseConfig.LIZLLL.getLiveStartPage(), null, null, null, null, null, null, CameraPositionSearchWaitTime.DEFAULT));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1027S0100000_43 aLambdaS1027S0100000_43, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((StableModeContextProxy) aLambdaS1027S0100000_43.l0).LIZ.getClass();
        String str = entry.LIZ.get("btn_enable");
        if (str == null) {
            str = "";
        }
        boolean zAreEqual = Intrinsics.areEqual(str, ProfileManager.VERSION);
        if (zAreEqual) {
            IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
            if (iBaseBroadcastService != null) {
                iBaseBroadcastService.enterStableModel(false, "stable_mode_panel");
            }
        } else {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).exitStableModel("stable_mode_panel");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change stable mode stauts = ");
        sb.append(zAreEqual);
        ALogger.i("StableModeContextInstance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
