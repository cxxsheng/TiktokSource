package kotlin.jvm.internal;

import X.C1527310pjq;
import X.C1533820puL;
import android.net.Uri;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions;
import com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class ALambdaS14S1210000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1210000_31 aLambdaS14S1210000_31, Object obj) {
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            LynxTemplateDecodeImpl.INSTANCE.doDecodeAndCodeCache(response, aLambdaS14S1210000_31.z3, aLambdaS14S1210000_31.s0, (TemplateBundleBuildOptions) aLambdaS14S1210000_31.l2, (C1533820puL) aLambdaS14S1210000_31.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1210000_31 aLambdaS14S1210000_31, Object obj) {
        String str;
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        IBulletLifeCycle iBulletLifeCycle = (IBulletLifeCycle) aLambdaS14S1210000_31.l1;
        Uri uri = Uri.parse(aLambdaS14S1210000_31.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        iBulletLifeCycle.onLoadFail(uri, e);
        C1527310pjq c1527310pjqProvideRenderCallback = ((LynxKitView) aLambdaS14S1210000_31.l2).getDelegate().provideRenderCallback();
        if (c1527310pjqProvideRenderCallback != null) {
            c1527310pjqProvideRenderCallback.loadTemplateError(aLambdaS14S1210000_31.s0, e);
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String str2 = ((LynxKitView) aLambdaS14S1210000_31.l2).j;
        StringBuilder sb = StringBuilderCache.get();
        if (aLambdaS14S1210000_31.z3) {
            str = GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG;
        } else {
            str = "RL";
        }
        sb.append(str);
        sb.append(" load template error. url: ");
        sb.append(aLambdaS14S1210000_31.s0);
        bulletLogger.printCoreReject(str2, StringBuilderCache.release(sb), "XLynxKit", e, LogLevel.E);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1210000_31(boolean z, String str, TemplateBundleBuildOptions templateBundleBuildOptions, C1533820puL c1533820puL, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.s0 = str;
        this.l2 = templateBundleBuildOptions;
        this.l1 = c1533820puL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S1210000_31(IBulletLifeCycle iBulletLifeCycle, String str, LynxKitView lynxKitView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = iBulletLifeCycle;
        this.s0 = str;
        this.l2 = lynxKitView;
        this.z3 = z;
    }
}
