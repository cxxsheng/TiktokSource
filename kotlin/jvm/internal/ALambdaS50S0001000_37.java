package kotlin.jvm.internal;

import X.C0URR;
import X.C1898250zO8;
import X.C1898260zO9;
import X.C1906080zal;
import X.C1918050zu4;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS50S0001000_37 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S0001000_37(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C0URR stroke = (C0URR) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        stroke.LIZIZ = aLambdaS50S0001000_37.i0;
        stroke.LIZ = C1906080zal.LIZIZ(Double.valueOf(0.5d));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        String str;
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        boolean zLIZ = C1918050zu4.LIZ();
        updateLynxInitConfig.setShareGroup(zLIZ);
        if (zLIZ) {
            str = "poi_all_default_lynx_group";
        } else {
            str = "poi_detail_lynx_group";
        }
        updateLynxInitConfig.setGroupName(str);
        updateLynxInitConfig.setThreadStrategy(aLambdaS50S0001000_37.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898260zO9.LIZ(postState, false, null, null, null, null, false, Integer.valueOf(aLambdaS50S0001000_37.i0), NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898260zO9.LIZ(postState, false, null, null, null, null, false, Integer.valueOf(aLambdaS50S0001000_37.i0), NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898260zO9.LIZ(postState, false, null, null, null, null, false, Integer.valueOf(aLambdaS50S0001000_37.i0), NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898250zO8.LIZ(postState, false, null, null, null, null, null, false, Integer.valueOf(aLambdaS50S0001000_37.i0), 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898250zO8.LIZ(postState, false, null, null, null, null, null, false, Integer.valueOf(aLambdaS50S0001000_37.i0), 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898250zO8.LIZ(postState, false, null, null, null, null, null, false, Integer.valueOf(aLambdaS50S0001000_37.i0), 2047);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S0001000_37 aLambdaS50S0001000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status: ");
        sb.append(aLambdaS50S0001000_37.i0);
        sb.append(", error: ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZIZ("UpdateDownloadStatus", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
