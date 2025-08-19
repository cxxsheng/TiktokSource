package kotlin.jvm.internal;

import X.C18MI;
import X.C18NE;
import X.C18TJ;
import X.C21330518Su;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes40.dex */
public class ALambdaS76S0010000_44 extends Lambda implements Function2 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0010000_44(boolean z, int i) {
        super(2);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0010000_44 aLambdaS76S0010000_44, Object obj, Object obj2) {
        C21330518Su model = (C21330518Su) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZ) {
            SplashAdRealtimeManager.LJIIIIZZ(model.LIZIZ, aLambdaS76S0010000_44.z0);
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept: ");
            sb.append(model.LJ);
            splashAdLogger.i("SplashAdRealtimeHelper", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S0010000_44 aLambdaS76S0010000_44, Object obj, Object obj2) {
        C21330518Su model = (C21330518Su) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZ) {
            C18NE.LIZ(new C18MI("PRE_PICK", model.LIZIZ));
            SplashAdRealtimeManager.LJIIIIZZ(model.LIZIZ, !aLambdaS76S0010000_44.z0);
            C18TJ.LJFF(model.LIZLLL, false);
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept: ");
            sb.append(model.LJ);
            splashAdLogger.i("AsyncPickState", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
