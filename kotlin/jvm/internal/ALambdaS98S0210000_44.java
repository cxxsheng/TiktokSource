package kotlin.jvm.internal;

import X.C1259390ili;
import X.C1279030jHO;
import X.C18NE;
import X.C18TJ;
import X.C18U6;
import X.C18WQ;
import X.C18YD;
import X.C777590UVm;
import X.C934510aJi;
import android.app.Activity;
import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.pick.CachedSplashPicker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.ugc.aweme.AnchorTextInfo;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.MediaType;

/* loaded from: classes40.dex */
public class ALambdaS98S0210000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS98S0210000_44 aLambdaS98S0210000_44) {
        AnchorTextInfo anchorTextInfo = (AnchorTextInfo) aLambdaS98S0210000_44.l0;
        if (anchorTextInfo != null) {
            FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = (FeedAnchorFrameworkPresenter) aLambdaS98S0210000_44.l1;
            boolean z = aLambdaS98S0210000_44.z2;
            anchorTextInfo.feedChange = true;
            feedAnchorFrameworkPresenter.y0(anchorTextInfo, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S0210000_44 aLambdaS98S0210000_44) {
        if (aLambdaS98S0210000_44.z2) {
            ALambdaS24S1500000_44 aLambdaS24S1500000_44 = (ALambdaS24S1500000_44) aLambdaS98S0210000_44.l1;
            ((AdLpSecResourceProxy) aLambdaS24S1500000_44.l5).LJIL((Context) aLambdaS24S1500000_44.l1, aLambdaS24S1500000_44.s0, (WebResourceRequest) aLambdaS24S1500000_44.l4, (WebResourceResponse) ((Pair) aLambdaS24S1500000_44.l2).getSecond(), (MediaType) ((Pair) ((ALambdaS24S1500000_44) aLambdaS98S0210000_44.l1).l3).getSecond(), (Map) aLambdaS98S0210000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S0210000_44 aLambdaS98S0210000_44) {
        if (aLambdaS98S0210000_44.z2) {
            ALambdaS24S1500000_44 aLambdaS24S1500000_44 = (ALambdaS24S1500000_44) aLambdaS98S0210000_44.l1;
            ((AdLpSecResourceProxy) aLambdaS24S1500000_44.l5).LJIL((Context) aLambdaS24S1500000_44.l1, aLambdaS24S1500000_44.s0, (WebResourceRequest) aLambdaS24S1500000_44.l4, (WebResourceResponse) ((Pair) aLambdaS24S1500000_44.l2).getSecond(), (MediaType) ((Pair) ((ALambdaS24S1500000_44) aLambdaS98S0210000_44.l1).l3).getSecond(), (Map) aLambdaS98S0210000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS98S0210000_44 aLambdaS98S0210000_44) {
        C18YD c18ydLJ;
        C18U6 c18u6LIZ;
        CachedSplashPicker cachedSplashPicker = (CachedSplashPicker) aLambdaS98S0210000_44.l1;
        Context applicationContext = (Activity) aLambdaS98S0210000_44.l0;
        boolean z = aLambdaS98S0210000_44.z2;
        cachedSplashPicker.getClass();
        if (applicationContext == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (z && C1259390ili.LIZJ()) {
            C18TJ.LJFF("splashAdDisabled", false);
        } else if (applicationContext == null) {
            C18TJ.LJFF("context_null", false);
            SplashAdLogger.PICK.i("SplashAdInterceptUtil", "preCheck context null");
        } else if (!SplashAdInterceptorManager.LJ(applicationContext, z)) {
            SplashAdServices.LJ().LJIIIZ("get_splash_manager", true);
            C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
            SplashSDKManager sdkManager = C777590UVm.LIZ;
            SplashAdServices.LJ().LJIIIZ("get_splash_manager", false);
            C18NE.LIZ(new MobTracePoint(MobTracePoint.Mob.PICK_ENTRY));
            Intrinsics.checkNotNull(sdkManager);
            Intrinsics.checkNotNullParameter(sdkManager, "sdkManager");
            C18WQ c18wq = sdkManager.LIZ;
            Intrinsics.checkNotNullExpressionValue(c18wq, "getsAdManager(...)");
            if (!c18wq.LJIIL() || (c18ydLJ = c18wq.LJ()) == null) {
                c18u6LIZ = CachedSplashPicker.LIZ;
            } else {
                c18u6LIZ = C934510aJi.LIZ(c18ydLJ, z, false);
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pickSplash: 挑选结束: ");
            sb.append(c18u6LIZ);
            splashAdLogger.i("CachedSplashPicker", StringBuilderCache.release(sb));
            return c18u6LIZ;
        }
        return CachedSplashPicker.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0210000_44(ALambdaS24S1500000_44 aLambdaS24S1500000_44, boolean z, Map map, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS24S1500000_44;
        this.z2 = z;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0210000_44(AnchorTextInfo anchorTextInfo, FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTextInfo;
        this.l1 = feedAnchorFrameworkPresenter;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0210000_44(CachedSplashPicker cachedSplashPicker, Activity activity, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = cachedSplashPicker;
        this.l0 = activity;
        this.z2 = z;
    }
}
