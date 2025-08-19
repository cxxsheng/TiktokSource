package kotlin.jvm.internal;

import X.C0VSS;
import X.C16EO;
import X.C997720bxf;
import android.os.Bundle;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class ALambdaS91S1300000_23 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S1300000_23 aLambdaS91S1300000_23) {
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("group_id", ((Aweme) aLambdaS91S1300000_23.l1).getAid());
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(((Aweme) aLambdaS91S1300000_23.l1).getAid()));
        AccountProxyService.showLogin(((NearbyC2DiggPresenter) aLambdaS91S1300000_23.l3).d, "homepage_fresh", aLambdaS91S1300000_23.s0, c0vss.LIZ, (AccountProxyService.OnLoginCallback) aLambdaS91S1300000_23.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S1300000_23 aLambdaS91S1300000_23) {
        String aid;
        String aid2;
        C0VSS c0vss = new C0VSS();
        GuessLikeBizData bizData = ((GuessLikeCardData) aLambdaS91S1300000_23.l2).getBizData();
        if (bizData != null) {
            aid = bizData.getAid();
        } else {
            aid = null;
        }
        c0vss.LIZ.putString("group_id", aid);
        GuessLikeBizData bizData2 = ((GuessLikeCardData) aLambdaS91S1300000_23.l2).getBizData();
        if (bizData2 != null) {
            aid2 = bizData2.getAid();
        } else {
            aid2 = null;
        }
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid2));
        Bundle bundle = c0vss.LIZ;
        ((C997720bxf) aLambdaS91S1300000_23.l3).getClass();
        AccountProxyService.showLogin(null, "homepage_fresh", aLambdaS91S1300000_23.s0, bundle, (AccountProxyService.OnLoginCallback) aLambdaS91S1300000_23.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1300000_23(GuessLikeCardData guessLikeCardData, C997720bxf c997720bxf, String str, AccountProxyService.OnLoginCallback onLoginCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = guessLikeCardData;
        this.l3 = c997720bxf;
        this.s0 = str;
        this.l1 = onLoginCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S1300000_23(Aweme aweme, NearbyC2DiggPresenter nearbyC2DiggPresenter, String str, AccountProxyService.OnLoginCallback onLoginCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = aweme;
        this.l3 = nearbyC2DiggPresenter;
        this.s0 = str;
        this.l2 = onLoginCallback;
    }
}
