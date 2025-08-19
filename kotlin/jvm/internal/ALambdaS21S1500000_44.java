package kotlin.jvm.internal;

import X.C538501wa;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;

/* loaded from: classes40.dex */
public class ALambdaS21S1500000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1500000_44 aLambdaS21S1500000_44) {
        ((AdLpSecResourceProxy) aLambdaS21S1500000_44.l5).LJIL((Context) aLambdaS21S1500000_44.l1, aLambdaS21S1500000_44.s0, (WebResourceRequest) aLambdaS21S1500000_44.l4, (WebResourceResponse) aLambdaS21S1500000_44.l2, (MediaType) ((Pair) aLambdaS21S1500000_44.l3).getSecond(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1500000_44 aLambdaS21S1500000_44) {
        Activity activity;
        Application application;
        String creativeIdStr;
        if (Intrinsics.areEqual(aLambdaS21S1500000_44.s0, "draw_ad")) {
            AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", ((Ref.BooleanRef) aLambdaS21S1500000_44.l5).element);
        }
        ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback = (ICommercializeFlowFeedCallback) aLambdaS21S1500000_44.l3;
        if (iCommercializeFlowFeedCallback != null && iCommercializeFlowFeedCallback.LIZJ()) {
            ((ICommercializeFlowFeedCallback) aLambdaS21S1500000_44.l3).LLLLII();
        }
        ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback2 = (ICommercializeFlowFeedCallback) aLambdaS21S1500000_44.l3;
        if (iCommercializeFlowFeedCallback2 != null) {
            Aweme aweme = (Aweme) aLambdaS21S1500000_44.l2;
            if (aweme.getAid() == null) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                Aweme awemeLJIIJJI = iAwemeServiceLJIJI.LJIIJJI(creativeIdStr);
                if (awemeLJIIJJI != null) {
                    aweme.setAid(awemeLJIIJJI.getAid());
                }
            }
            iCommercializeFlowFeedCallback2.LIZ(aweme);
        }
        Context context = (Context) aLambdaS21S1500000_44.l4;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (application = activity.getApplication()) == null) {
            return null;
        }
        application.unregisterActivityLifecycleCallbacks((C538501wa) aLambdaS21S1500000_44.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1500000_44(String str, Ref.BooleanRef booleanRef, ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback, Context context, C538501wa c538501wa, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l5 = booleanRef;
        this.l3 = iCommercializeFlowFeedCallback;
        this.l4 = context;
        this.l1 = c538501wa;
        this.l2 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1500000_44(WebResourceResponse webResourceResponse, AdLpSecResourceProxy adLpSecResourceProxy, Pair pair, Context context, String str, WebResourceRequest webResourceRequest, int i) {
        super(0);
        this.$t = i;
        this.l2 = webResourceResponse;
        this.l5 = adLpSecResourceProxy;
        this.l3 = pair;
        this.l1 = context;
        this.s0 = str;
        this.l4 = webResourceRequest;
    }
}
