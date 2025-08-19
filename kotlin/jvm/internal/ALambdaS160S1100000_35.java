package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.C1785660wSX;
import X.C1785670wSY;
import X.C1EWE;
import X.C2499309k4;
import X.C471300ITl;
import X.InterfaceC1791380wbl;
import X.InterfaceC1791400wbn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresherV1;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import io.reactivex.FlowableEmitter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public class ALambdaS160S1100000_35 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS160S1100000_35 aLambdaS160S1100000_35, Object obj) {
        ComposerInfo it = (ComposerInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.a;
        Integer num = (Integer) aLambdaS160S1100000_35.l1;
        Intrinsics.checkNotNull(num);
        num.intValue();
        String strLIZ = C471300ITl.LIZ(str);
        String str2 = aLambdaS160S1100000_35.s0;
        Integer num2 = (Integer) aLambdaS160S1100000_35.l1;
        Intrinsics.checkNotNull(num2);
        num2.intValue();
        return Boolean.valueOf(Intrinsics.areEqual(C471300ITl.LIZ(str2), strLIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS160S1100000_35 aLambdaS160S1100000_35, Object obj) {
        ComposerInfo it = (ComposerInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.a;
        Integer num = (Integer) aLambdaS160S1100000_35.l1;
        Intrinsics.checkNotNull(num);
        num.intValue();
        String strLIZ = C471300ITl.LIZ(str);
        String str2 = aLambdaS160S1100000_35.s0;
        Integer num2 = (Integer) aLambdaS160S1100000_35.l1;
        Intrinsics.checkNotNull(num2);
        num2.intValue();
        return Boolean.valueOf(Intrinsics.areEqual(C471300ITl.LIZ(str2), strLIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS160S1100000_35 aLambdaS160S1100000_35, Object obj) {
        String str;
        Pair pair;
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkMiniGamePlayVisible result ");
        sb.append(abstractC19782212Lh);
        C1EWE.LIZIZ(6, "MiniGamePlayLauncher", StringBuilderCache.release(sb));
        Map<String, Integer> map = ((C2499309k4) abstractC19782212Lh.LIZ).b;
        Integer num = null;
        if (map != null) {
            num = map.get(aLambdaS160S1100000_35.s0);
        }
        FlowableEmitter flowableEmitter = (FlowableEmitter) aLambdaS160S1100000_35.l1;
        if (num != null && num.intValue() == 200) {
            pair = TuplesKt.to(Boolean.TRUE, "");
        } else {
            Map<String, String> map2 = ((C2499309k4) abstractC19782212Lh.LIZ).c;
            if (map2 == null || (str = map2.get(aLambdaS160S1100000_35.s0)) == null || StringsKt__StringsKt.isBlank(str)) {
                str = "暂不支持立即玩";
            }
            pair = TuplesKt.to(Boolean.FALSE, str);
        }
        flowableEmitter.onNext(pair);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS160S1100000_35 aLambdaS160S1100000_35, Object obj) {
        Object objCreateFailure;
        GetMySubscriptionsResponse getMySubscriptionsResponse = (GetMySubscriptionsResponse) obj;
        VipRefresherV1 vipRefresherV1 = (VipRefresherV1) aLambdaS160S1100000_35.l1;
        String str = aLambdaS160S1100000_35.s0;
        try {
            Intrinsics.checkNotNull(getMySubscriptionsResponse);
            vipRefresherV1.getClass();
            InterfaceC1791400wbn interfaceC1791400wbnLIZLLL = VipRefresher.g.getValue().LIZLLL();
            Lazy lazy = JSONUtil.LIZ;
            interfaceC1791400wbnLIZLLL.LIZ(new C1785670wSY(str, JSONUtil.LIZJ(getMySubscriptionsResponse, "")));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.uti.VipRefresherV1$getNetVipStatus$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS160S1100000_35 aLambdaS160S1100000_35, Object obj) {
        Object objCreateFailure;
        UpsellResponse upsellResponse = (UpsellResponse) obj;
        UpsellInfoReresher upsellInfoReresher = (UpsellInfoReresher) aLambdaS160S1100000_35.l1;
        String str = aLambdaS160S1100000_35.s0;
        try {
            Intrinsics.checkNotNull(upsellResponse);
            upsellInfoReresher.getClass();
            InterfaceC1791380wbl interfaceC1791380wblLIZJ = VipRefresher.g.getValue().LIZJ();
            Lazy lazy = JSONUtil.LIZ;
            interfaceC1791380wblLIZJ.LIZ(new C1785660wSX(str, JSONUtil.LIZJ(upsellResponse, "")));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.vip.UpsellInfoReresher$getNetVipStatus$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S1100000_35(UpsellInfoReresher upsellInfoReresher, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = upsellInfoReresher;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S1100000_35(String str, String str2, FlowableEmitter<Pair<Boolean, String>> flowableEmitter) {
        super(1);
        this.$t = flowableEmitter;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S1100000_35(VipRefresherV1 vipRefresherV1, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vipRefresherV1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S1100000_35(Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = num;
        this.s0 = str;
    }
}
