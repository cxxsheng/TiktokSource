package kotlin.jvm.internal;

import X.AbstractC21088517Xs;
import X.C1641610siC;
import X.C1650630swk;
import X.C1651970syu;
import X.C17ZH;
import X.C21103217bP;
import X.C21109417cP;
import X.C21232417wF;
import X.C21236917wy;
import X.C284160AyB;
import X.InterfaceC21088017Xn;
import X.InterfaceC21118517ds;
import com.bytedance.android.live.profit.scoreboard.dto.GameRoundStartResponse;
import com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereDataStore;
import com.bytedance.android.livesdk.gift.platform.core.preview.InteractGiftRepository;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.scope.ScopeManager;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes39.dex */
public class ALambdaS619S0200000_43 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS619S0200000_43(AbstractC21088517Xs abstractC21088517Xs, InterfaceC21088017Xn interfaceC21088017Xn, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC21088517Xs;
        this.l1 = interfaceC21088017Xn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS619S0200000_43(Function2 function2, Function2<? super List<C21232417wF>, ? super List<C21232417wF>, Unit> function22, InteractGiftRepository interactGiftRepository) {
        super(2);
        this.$t = interactGiftRepository;
        this.l0 = function2;
        this.l1 = function22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS619S0200000_43 aLambdaS619S0200000_43, Object obj, Object obj2) {
        List saleList = (List) obj;
        List poolList = (List) obj2;
        Intrinsics.checkNotNullParameter(saleList, "saleList");
        Intrinsics.checkNotNullParameter(poolList, "poolList");
        ((Function2) aLambdaS619S0200000_43.l0).invoke(saleList, poolList);
        ((InteractGiftRepository) aLambdaS619S0200000_43.l1).LJII = 1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS619S0200000_43(C21103217bP c21103217bP, C17ZH c17zh, int i) {
        super(2);
        this.$t = i;
        this.l1 = c21103217bP;
        this.l0 = c17zh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS619S0200000_43 aLambdaS619S0200000_43, Object obj, Object obj2) {
        GameRoundStartResponse gameRoundStartResponse = (GameRoundStartResponse) obj;
        Throwable th = (Throwable) obj2;
        if (th != null) {
            AbstractC21088517Xs abstractC21088517Xs = (AbstractC21088517Xs) aLambdaS619S0200000_43.l0;
            abstractC21088517Xs.getClass();
            abstractC21088517Xs.LIZJ.onError(th);
            InterfaceC21088017Xn interfaceC21088017Xn = (InterfaceC21088017Xn) aLambdaS619S0200000_43.l1;
            int iLIZ = C21236917wy.LIZ(th);
            String strLIZ = C284160AyB.LIZ(th);
            if (strLIZ == null && (strLIZ = th.getMessage()) == null) {
                strLIZ = "";
            }
            interfaceC21088017Xn.onFailed(iLIZ, strLIZ);
        } else {
            ((AbstractC21088517Xs) aLambdaS619S0200000_43.l0).LIZJ.onSuccess(Long.valueOf(gameRoundStartResponse.getRoundId()));
            ((InterfaceC21088017Xn) aLambdaS619S0200000_43.l1).onSuccess(String.valueOf(gameRoundStartResponse.getRoundId()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS619S0200000_43 aLambdaS619S0200000_43, Object obj, Object obj2) {
        String str;
        Object objLJFF;
        C1651970syu select = (C1651970syu) obj;
        C21109417cP it = (C21109417cP) obj2;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) ((Pair) it.LIZ()).getFirst()).longValue() > 0 && ((CharSequence) ((Pair) it.LIZ()).getSecond()).length() > 0 && (str = ((C21103217bP) aLambdaS619S0200000_43.l1).w) != null) {
            C1641610siC c1641610siC = new C1641610siC(str);
            C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
            c1641610siCLIZLLL.LIZIZ("effect_id", String.valueOf(((Number) ((Pair) it.LIZ()).getFirst()).longValue()));
            c1641610siCLIZLLL.LIZIZ("file_path", (String) ((Pair) it.LIZ()).getSecond());
            C17ZH c17zh = (C17ZH) aLambdaS619S0200000_43.l0;
            InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) c17zh.LIZ.getValue(c17zh, C17ZH.LIZJ[0]);
            String string = c1641610siC.toString();
            select.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517ds, string);
            Pair pair = (Pair) it.LIZIZ();
            if (pair == null || ((Number) pair.getFirst()).longValue() != ((Number) ((Pair) it.LIZ()).getFirst()).longValue()) {
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftLogService.class);
                } else {
                    objLJFF = null;
                }
                GiftLogService giftLogService = (GiftLogService) objLJFF;
                if (giftLogService != null) {
                    long jLongValue = ((Number) ((Pair) it.LIZ()).getFirst()).longValue();
                    AtmosphereDataStore atmosphereDataStore = ((C21103217bP) aLambdaS619S0200000_43.l1).v;
                    giftLogService.LJIIIZ(jLongValue, "", (Map) atmosphereDataStore.f6508m.getValue(atmosphereDataStore, AtmosphereDataStore.n[5]));
                }
            }
        } else if (((Number) ((Pair) it.LIZ()).getFirst()).longValue() == 0) {
            C17ZH c17zh2 = (C17ZH) aLambdaS619S0200000_43.l0;
            InterfaceC21118517ds interfaceC21118517ds2 = (InterfaceC21118517ds) c17zh2.LIZ.getValue(c17zh2, C17ZH.LIZJ[0]);
            select.getClass();
            C1651970syu.LJIIIZ(interfaceC21118517ds2, "");
        }
        return Unit.INSTANCE;
    }
}
