package kotlin.jvm.internal;

import X.C0VSS;
import X.InterfaceC2332408yF;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.DecisionParamsPatternDsl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter;
import com.ss.android.ugc.aweme.payment.popup.PopupInfoManager;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS135S1200000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        ((ImageView) aLambdaS135S1200000_4.l1).setRotation(90.0f);
        ((TextView) aLambdaS135S1200000_4.l2).setText(aLambdaS135S1200000_4.s0);
        ((TextView) aLambdaS135S1200000_4.l2).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putFeature: ");
        sb.append(aLambdaS135S1200000_4.s0);
        sb.append('=');
        sb.append(aLambdaS135S1200000_4.l2);
        sb.append(", type=");
        sb.append((FeatureType) aLambdaS135S1200000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putFeature: ");
        sb.append(aLambdaS135S1200000_4.s0);
        sb.append('=');
        sb.append(aLambdaS135S1200000_4.l2);
        sb.append(", type=");
        sb.append((FeatureType) aLambdaS135S1200000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..append single params with pattern: put json(");
        sb.append(aLambdaS135S1200000_4.s0);
        sb.append(", ");
        sb.append(aLambdaS135S1200000_4.l2);
        sb.append("), pattern=");
        sb.append((DecisionParamsPatternDsl) aLambdaS135S1200000_4.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("len:");
        sb.append((Float) aLambdaS135S1200000_4.l1);
        sb.append("  eventName:");
        sb.append(aLambdaS135S1200000_4.s0);
        sb.append("  repeatTime:");
        sb.append((Long) aLambdaS135S1200000_4.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        String aid;
        Context context = ((ClickDescFeedLayerMaskNickNameAndBlankPresenter) aLambdaS135S1200000_4.l2).getQContext().context();
        String str = aLambdaS135S1200000_4.s0;
        C0VSS c0vss = new C0VSS();
        Aweme awemeLJJIJLIJ = ((ClickDescFeedLayerMaskNickNameAndBlankPresenter) aLambdaS135S1200000_4.l2).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        c0vss.LIZ.putString("group_id", aid);
        AccountProxyService.showLogin(context, "", str, c0vss.LIZ, (AccountProxyService.OnLoginCallback) aLambdaS135S1200000_4.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS135S1200000_4 aLambdaS135S1200000_4) {
        ThemeConfigResponse themeConfigResponse = (ThemeConfigResponse) aLambdaS135S1200000_4.l2;
        Intrinsics.checkNotNullParameter(themeConfigResponse, "themeConfigResponse");
        PopupInfoManager.LIZJ = themeConfigResponse;
        String strLIZJ = PopupInfoManager.LIZJ(aLambdaS135S1200000_4.s0);
        if (strLIZJ != null) {
            ((InterfaceC2332408yF) aLambdaS135S1200000_4.l1).onSuccess(strLIZJ);
        } else {
            ((InterfaceC2332408yF) aLambdaS135S1200000_4.l1).onFailure("fetchThemeConfig onFailure 获取Playlet天窗背景失败，背景为空");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1200000_4(ThemeConfigResponse themeConfigResponse, String str, InterfaceC2332408yF interfaceC2332408yF, int i) {
        super(0);
        this.$t = i;
        this.l2 = themeConfigResponse;
        this.s0 = str;
        this.l1 = interfaceC2332408yF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1200000_4(ImageView imageView, TextView textView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageView;
        this.l2 = textView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1200000_4(ClickDescFeedLayerMaskNickNameAndBlankPresenter clickDescFeedLayerMaskNickNameAndBlankPresenter, String str, AccountProxyService.OnLoginCallback onLoginCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = clickDescFeedLayerMaskNickNameAndBlankPresenter;
        this.s0 = str;
        this.l1 = onLoginCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1200000_4(String str, Object obj, DecisionParamsPatternDsl decisionParamsPatternDsl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = obj;
        this.l1 = decisionParamsPatternDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1200000_4(Float f, String str, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = f;
        this.s0 = str;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1200000_4(String str, Object obj, FeatureType featureType, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = obj;
        this.l1 = featureType;
    }
}
