package kotlin.jvm.internal;

import X.C2340201GcJ;
import X.C2342921Ggh;
import X.C2342951Ggk;
import X.C2345431Gkk;
import X.InterfaceC2362161HRz;
import Y.AConsumerS135S0100000_48;
import Y.AConsumerS138S0100000_51;
import Y.AConsumerS29S1300000_51;
import Y.AConsumerS78S1200000_51;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.ies.ugc.aweme.classroom.player.EPPlayController;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.locallife.live.api.Api;
import com.bytedance.locallife.live.goodsshelves.bean.DrawTicketParamsInfo;
import com.ss.android.ugc.aweme.live.api.GroupPurchaseApi;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS107S1300000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS107S1300000_51 aLambdaS107S1300000_51) {
        EPPlayController ePPlayController = (EPPlayController) aLambdaS107S1300000_51.l3;
        CopyOnWriteArraySet<InterfaceC2362161HRz> copyOnWriteArraySet = ePPlayController.c;
        String str = aLambdaS107S1300000_51.s0;
        EPPlayerState ePPlayerState = (EPPlayerState) aLambdaS107S1300000_51.l1;
        EPPlayerState ePPlayerState2 = (EPPlayerState) aLambdaS107S1300000_51.l2;
        Iterator<InterfaceC2362161HRz> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().onPlayStateChange(ePPlayController.d, str, ePPlayerState, ePPlayerState2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S1300000_51 aLambdaS107S1300000_51) {
        Disposable disposable = ((LivePromotionListRepository) aLambdaS107S1300000_51.l3).LJIIL;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        LivePromotionListRepository livePromotionListRepository = (LivePromotionListRepository) aLambdaS107S1300000_51.l3;
        Disposable disposableSubscribe = livePromotionListRepository.LJIIJJI.LJI((C2345431Gkk) aLambdaS107S1300000_51.l2, aLambdaS107S1300000_51.s0, (Map) aLambdaS107S1300000_51.l1, 21).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51((LivePromotionListRepository) aLambdaS107S1300000_51.l3, 93), 18), new AConsumerS138S0100000_51((Function1) AFLambdaS407S0000000_48.get$arr$(0), 18));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        livePromotionListRepository.LJIIL = DisposableScopeKt.addTo(disposableSubscribe, ((LivePromotionListRepository) aLambdaS107S1300000_51.l3).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS107S1300000_51 aLambdaS107S1300000_51) {
        String drawTicketParams;
        Api api = C2340201GcJ.LIZ;
        String str = ((C2342951Ggk) aLambdaS107S1300000_51.l3).a;
        DrawTicketParamsInfo drawTicketParamsInfo = (DrawTicketParamsInfo) aLambdaS107S1300000_51.l1;
        if (drawTicketParamsInfo != null) {
            drawTicketParams = drawTicketParamsInfo.getDrawTicketParams();
        } else {
            drawTicketParams = null;
        }
        Single singleLIZ = C2340201GcJ.LIZ(str, "", null, null, null, null, null, null, null, null, drawTicketParams, 1020);
        C2342951Ggk c2342951Ggk = (C2342951Ggk) aLambdaS107S1300000_51.l3;
        String str2 = aLambdaS107S1300000_51.s0;
        Map map = (Map) aLambdaS107S1300000_51.l2;
        singleLIZ.subscribe(new AConsumerS78S1200000_51(c2342951Ggk, str2, map, 0), new AConsumerS29S1300000_51(c2342951Ggk, (DrawTicketParamsInfo) aLambdaS107S1300000_51.l1, str2, map, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS107S1300000_51 aLambdaS107S1300000_51) {
        String drawTicketParams;
        com.ss.android.ugc.aweme.live.api.Api api = GroupPurchaseApi.LIZ;
        String str = ((C2342921Ggh) aLambdaS107S1300000_51.l3).a;
        com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo drawTicketParamsInfo = (com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo) aLambdaS107S1300000_51.l1;
        if (drawTicketParamsInfo != null) {
            drawTicketParams = drawTicketParamsInfo.getDrawTicketParams();
        } else {
            drawTicketParams = null;
        }
        GroupPurchaseApi.LIZ(str, "", null, null, null, null, null, null, null, null, drawTicketParams, 1020).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS131S1200000_51((C2342921Ggh) aLambdaS107S1300000_51.l3, (C2342921Ggh) aLambdaS107S1300000_51.s0, (String) aLambdaS107S1300000_51.l2, (Map<String, String>) 5), 45), new AConsumerS135S0100000_48((Function1) new ALambdaS74S1300000_51((C2342921Ggh) aLambdaS107S1300000_51.l3, (C2342921Ggh) aLambdaS107S1300000_51.s0, (String) aLambdaS107S1300000_51.l2, (Map<String, String>) aLambdaS107S1300000_51.l1, (com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo) 4), 45));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1300000_51(C2342921Ggh c2342921Ggh, C2342921Ggh c2342921Ggh2, com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo drawTicketParamsInfo, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = c2342921Ggh;
        this.l1 = c2342921Ggh2;
        this.s0 = drawTicketParamsInfo;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1300000_51(LivePromotionListRepository livePromotionListRepository, LivePromotionListRepository livePromotionListRepository2, C2345431Gkk c2345431Gkk, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = livePromotionListRepository;
        this.l2 = livePromotionListRepository2;
        this.s0 = c2345431Gkk;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S1300000_51(C2342951Ggk c2342951Ggk, C2342951Ggk c2342951Ggk2, DrawTicketParamsInfo drawTicketParamsInfo, String str, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l3 = c2342951Ggk;
        this.l1 = c2342951Ggk2;
        this.s0 = drawTicketParamsInfo;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S1300000_51(EPPlayController ePPlayController, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2, int i) {
        super(0);
        this.$t = i;
        this.l3 = ePPlayController;
        this.s0 = str;
        this.l1 = ePPlayerState;
        this.l2 = ePPlayerState2;
    }
}
