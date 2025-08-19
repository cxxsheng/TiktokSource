package kotlin.jvm.internal;

import X.AnonymousClass0630;
import X.C06PH;
import X.C1510005ot;
import X.C1GTQ;
import X.InterfaceC2345501Gkr;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.dispatch.instance.generated.AnchorPerfWidgetInstanceProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.StatusPanelProxy;
import com.bytedance.android.livesdk.dispatch.instance.generated.TestProxy;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.ss.android.ugc.aweme.openplatform.livejsb.OpenAuthPageMethodLive;
import com.ss.android.ugc.aweme.openplatform.webjsb.OpenAuthPageMethod;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes48.dex */
public class ALambdaS1033S0100000_51 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(LivePromotionListRepository livePromotionListRepository, int i) {
        super(3);
        this.$t = i;
        this.l0 = livePromotionListRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(OpenAuthPageMethodLive openAuthPageMethodLive, int i) {
        super(3);
        this.$t = i;
        this.l0 = openAuthPageMethodLive;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(TestProxy testProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = testProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(LynxViewNavigationDataManager lynxViewNavigationDataManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = lynxViewNavigationDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(StatusPanelProxy statusPanelProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = statusPanelProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(AnchorPerfWidgetInstanceProxy anchorPerfWidgetInstanceProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = anchorPerfWidgetInstanceProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(OpenAuthPageMethod openAuthPageMethod, int i) {
        super(3);
        this.$t = i;
        this.l0 = openAuthPageMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenAuthPageMethod openAuthPageMethod, int i) {
        super(3);
        this.$t = i;
        this.l0 = openAuthPageMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1033S0100000_51(NavigationDataManager navigationDataManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = navigationDataManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        List<String> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        UpdateLocalViewType updateType = (UpdateLocalViewType) obj3;
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        InterfaceC2345501Gkr interfaceC2345501Gkr = ((LivePromotionListRepository) aLambdaS1033S0100000_51.l0).LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.lY(list, zBooleanValue, updateType);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        List<String> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        UpdateLocalViewType updateType = (UpdateLocalViewType) obj3;
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        InterfaceC2345501Gkr interfaceC2345501Gkr = ((LivePromotionListRepository) aLambdaS1033S0100000_51.l0).LJIILIIL;
        if (interfaceC2345501Gkr != null) {
            interfaceC2345501Gkr.lY(list, zBooleanValue, updateType);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        String code = (String) obj;
        String msg = (String) obj2;
        String auto = (String) obj3;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(auto, "auto");
        ((com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenAuthPageMethod) aLambdaS1033S0100000_51.l0).onError(code, msg, auto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        String code = (String) obj;
        String msg = (String) obj2;
        String auto = (String) obj3;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(auto, "auto");
        ((OpenAuthPageMethodLive) aLambdaS1033S0100000_51.l0).onError(code, msg, auto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        String code = (String) obj;
        String msg = (String) obj2;
        String auto = (String) obj3;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(auto, "auto");
        ((OpenAuthPageMethod) aLambdaS1033S0100000_51.l0).onError(code, msg, auto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((AnchorPerfWidgetInstanceProxy) aLambdaS1033S0100000_51.l0).LIZ.getClass();
        RxBus.LIZJ().LIZ(new C06PH());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        C1GTQ c1gtq = ((StatusPanelProxy) aLambdaS1033S0100000_51.l0).LIZ;
        c1gtq.getClass();
        String str = entry.LIZ.get("tab_key");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = entry.LIZ.get("source");
        if (str3 != null) {
            str2 = str3;
        }
        AnonymousClass0630 anonymousClass0630 = c1gtq.LIZ;
        if (anonymousClass0630 != null) {
            anonymousClass0630.LJIILJJIL(str2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((TestProxy) aLambdaS1033S0100000_51.l0).LIZ.getClass();
        ToastUtil.centerToast("success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        String bid = (String) obj;
        BidInfo.BidConfig bidConfig = (BidInfo.BidConfig) obj2;
        String bidSource = (String) obj3;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(bidConfig, "bidConfig");
        Intrinsics.checkNotNullParameter(bidSource, "bidSource");
        ((LynxViewNavigationDataManager) aLambdaS1033S0100000_51.l0).l = bid;
        LynxViewNavigationDataManager lynxViewNavigationDataManager = (LynxViewNavigationDataManager) aLambdaS1033S0100000_51.l0;
        lynxViewNavigationDataManager.f6994m = bidConfig;
        lynxViewNavigationDataManager.getClass();
        ((LynxViewNavigationDataManager) aLambdaS1033S0100000_51.l0).n = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1033S0100000_51 aLambdaS1033S0100000_51, Object obj, Object obj2, Object obj3) {
        String bid = (String) obj;
        BidInfo.BidConfig bidConfig = (BidInfo.BidConfig) obj2;
        String bidSource = (String) obj3;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(bidConfig, "bidConfig");
        Intrinsics.checkNotNullParameter(bidSource, "bidSource");
        ((NavigationDataManager) aLambdaS1033S0100000_51.l0).LJIIJJI = bid;
        NavigationDataManager navigationDataManager = (NavigationDataManager) aLambdaS1033S0100000_51.l0;
        navigationDataManager.LJIIL = bidConfig;
        navigationDataManager.getClass();
        ((NavigationDataManager) aLambdaS1033S0100000_51.l0).LJIILIIL = true;
        return Unit.INSTANCE;
    }
}
