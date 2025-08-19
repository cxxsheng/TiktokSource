package kotlin.jvm.internal;

import X.RunnableC796380V5t;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.errorhandler.HighRiskPhoneChangeBindErrorHandler;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.functions.Action;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class ALambdaS17S3100000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S3100000_19 aLambdaS17S3100000_19) {
        String str;
        Object obj;
        String str2;
        Object obj2 = ((Map) aLambdaS17S3100000_19.l3).get("life_req_id");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        String str3 = "empty";
        if (str == null) {
            obj = "unknown";
        } else if (str.length() == 0) {
            obj = "empty";
        } else {
            obj = LiveAudienceAvatarConfig.DEFAULT;
        }
        Object obj3 = ((Map) aLambdaS17S3100000_19.l3).get("search_id");
        if (!(obj3 instanceof String) || (str2 = (String) obj3) == null) {
            str3 = "unknown";
        } else if (str2.length() != 0) {
            str3 = LiveAudienceAvatarConfig.DEFAULT;
        }
        HostServiceUtilsKt.LJJJLZIJ().sendEvent("life_btm_build_source_token", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("origin_btm", aLambdaS17S3100000_19.s0), TuplesKt.to("final_btm", aLambdaS17S3100000_19.s1), TuplesKt.to("origin_params", ((Map) aLambdaS17S3100000_19.l3).toString()), TuplesKt.to("source_btm_token", aLambdaS17S3100000_19.s2), TuplesKt.to("life_req_id_type", obj), TuplesKt.to("life_search_id_type", str3), TuplesKt.to("is_saas", ProfileManager.VERSION)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S3100000_19 aLambdaS17S3100000_19) {
        Bundle arguments;
        ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = (ModifyMobileInputPhoneFragment) ((HighRiskPhoneChangeBindErrorHandler) aLambdaS17S3100000_19.l3).LIZ;
        if (modifyMobileInputPhoneFragment != null) {
            AccountActionState state = AccountActionState.LOADING;
            Intrinsics.checkNotNullParameter(state, "state");
            View view_$_findCachedViewById = modifyMobileInputPhoneFragment._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
            if (view_$_findCachedViewById != null) {
                TimonTransmit.android_view_View_post(view_$_findCachedViewById, new RunnableC796380V5t(modifyMobileInputPhoneFragment, state));
            }
        }
        BaseAccountFlowFragment baseAccountFlowFragment = ((HighRiskPhoneChangeBindErrorHandler) aLambdaS17S3100000_19.l3).LIZ;
        if (baseAccountFlowFragment != null && (arguments = baseAccountFlowFragment.getArguments()) != null) {
            arguments.putInt("confirm_risk", 1);
        }
        HighRiskPhoneChangeBindErrorHandler highRiskPhoneChangeBindErrorHandler = (HighRiskPhoneChangeBindErrorHandler) aLambdaS17S3100000_19.l3;
        NetworkHelper.LJJIIJZLJL(highRiskPhoneChangeBindErrorHandler.LIZ, aLambdaS17S3100000_19.s0, highRiskPhoneChangeBindErrorHandler.LIZJ, highRiskPhoneChangeBindErrorHandler.LIZLLL, aLambdaS17S3100000_19.s2, "", -1, false, "", aLambdaS17S3100000_19.s1, "", false, 1, 1, null, null, 49152).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((HighRiskPhoneChangeBindErrorHandler) aLambdaS17S3100000_19.l3, BalanceExecutionNormalLow.ID), 52)).doFinally(new AActionS583S0100000_19((HighRiskPhoneChangeBindErrorHandler) aLambdaS17S3100000_19.l3, 18)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(163), 52), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(164), 52), new Action() { // from class: X.0V5v
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S3100000_19(HighRiskPhoneChangeBindErrorHandler highRiskPhoneChangeBindErrorHandler, String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l3 = highRiskPhoneChangeBindErrorHandler;
        this.s0 = str;
        this.s2 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S3100000_19(Map map, Map<String, ? extends Object> map2, String str, String str2, String str3) {
        super(0);
        this.$t = str3;
        this.l3 = map;
        this.s0 = map2;
        this.s1 = str;
        this.s2 = str2;
    }
}
