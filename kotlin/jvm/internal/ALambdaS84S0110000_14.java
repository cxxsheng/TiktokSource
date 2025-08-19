package kotlin.jvm.internal;

import Y.AObjectS71S0200000_14;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ALambdaS84S0110000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S0110000_14 aLambdaS84S0110000_14, Object obj) throws Throwable {
        Function0 callback = (Function0) obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(((ECMallFeed) aLambdaS84S0110000_14.l0).LJLJJLL, "category_tab_section") && aLambdaS84S0110000_14.z1) {
            ECMallFeed.LJJJJL((ECMallFeed) aLambdaS84S0110000_14.l0, "category_tab_section", 10, true, 2.0f, null, 16);
            ECMallFeed eCMallFeed = (ECMallFeed) aLambdaS84S0110000_14.l0;
            eCMallFeed.LJLIIL.observe(eCMallFeed.LIZIZ.lifecycleOwner(), new AObjectS71S0200000_14(callback, eCMallFeed, 7));
        } else {
            callback.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S0110000_14 aLambdaS84S0110000_14, Object obj) {
        HomePageDTO homePageDTO = (HomePageDTO) obj;
        ECMallFragment eCMallFragment = (ECMallFragment) aLambdaS84S0110000_14.l0;
        eCMallFragment.H2 = true;
        if (homePageDTO != null) {
            if (aLambdaS84S0110000_14.z1) {
                try {
                    ECHybridDataEngine eCHybridDataEngine = eCMallFragment.g1;
                    if (eCHybridDataEngine != null) {
                        eCHybridDataEngine.LJII(new Gson().toJson(homePageDTO));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.ECMallFragment$firstScreenFetch$5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        }
        DataEngineWrapper dataEngineWrapper = ((ECMallFragment) aLambdaS84S0110000_14.l0).b1;
        if (dataEngineWrapper != null) {
            dataEngineWrapper.LJJJI();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0110000_14(ECMallFeed eCMallFeed, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCMallFeed;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S0110000_14(ECMallFragment eCMallFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCMallFragment;
        this.z1 = z;
    }
}
