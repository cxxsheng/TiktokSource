package kotlin.jvm.internal;

import X.C1145950fok;
import com.bytedance.android.ug.legacy.material.userservey.SurveyResearchContent;
import com.bytedance.android.ug.legacy.material.userservey.SurveySearchBannerNB;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ui.MultiDeviceResumeBanner;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS1011S0100000_25 extends Lambda implements Function3 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1011S0100000_25(IBridgeContext iBridgeContext, int i) {
        super(3);
        this.$t = i;
        this.l0 = iBridgeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1011S0100000_25(SurveySearchBannerNB surveySearchBannerNB, int i) {
        super(3);
        this.$t = i;
        this.l0 = surveySearchBannerNB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1011S0100000_25(MultiDeviceResumeBanner multiDeviceResumeBanner, int i) {
        super(3);
        this.$t = i;
        this.l0 = multiDeviceResumeBanner;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1011S0100000_25 aLambdaS1011S0100000_25, Object obj, Object obj2, Object obj3) {
        String schema;
        SurveySearchBannerNB surveySearchBannerNB = (SurveySearchBannerNB) aLambdaS1011S0100000_25.l0;
        SurveyResearchContent surveyBannerInfo = surveySearchBannerNB.getSurveyBannerInfo();
        if (surveyBannerInfo != null) {
            schema = surveyBannerInfo.getSchema();
        } else {
            schema = null;
        }
        surveySearchBannerNB.openByDeepLink(schema);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1011S0100000_25 aLambdaS1011S0100000_25, Object obj, Object obj2, Object obj3) {
        ((MultiDeviceResumeBanner) aLambdaS1011S0100000_25.l0).getMRootViewClickListener().invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1011S0100000_25 aLambdaS1011S0100000_25, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        JSONObject data = (JSONObject) obj3;
        Intrinsics.checkNotNullParameter(data, "data");
        IBridgeContext iBridgeContext = (IBridgeContext) aLambdaS1011S0100000_25.l0;
        if (iBridgeContext != null) {
            iBridgeContext.callback(C1145950fok.LIZIZ(iIntValue, data, str));
        }
        return Unit.INSTANCE;
    }
}
