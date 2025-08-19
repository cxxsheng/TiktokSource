package kotlin.jvm.internal;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.RegexMatcher;
import com.bytedance.android.monitorV2.exception.HybridCrashHelper;
import com.bytedance.android.monitorV2.util.ReportDataUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public class ALambdaS49S2000000_51 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        ALog.v(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        ALog.w(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        ALog.d(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        ALog.e(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        ALog.i(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        AdALogHelper.LIZ(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            value.d(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            value.LIZJ(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            value.w(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            value.e(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        Lazy lazy = AdALogHelper.LIZ;
        ALog.LogInstance value = AdALogHelper.LIZIZ.getValue();
        if (value != null) {
            value.i(aLambdaS49S2000000_51.s1, aLambdaS49S2000000_51.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S2000000_51 aLambdaS49S2000000_51) {
        ReportDataUtils reportDataUtils = ReportDataUtils.INSTANCE;
        String str = aLambdaS49S2000000_51.s1;
        String str2 = aLambdaS49S2000000_51.s0;
        reportDataUtils.getClass();
        LinkedList linkedList = new LinkedList();
        if (str != null) {
            linkedList.add(str);
        }
        if (str2 != null) {
            linkedList.add(str2);
        }
        String strLIZIZ = ReportDataUtils.LIZIZ(linkedList, ReportDataUtils.LIZIZ);
        if (StringsKt__StringsKt.isBlank(strLIZIZ) && str != null) {
            strLIZIZ = RegexMatcher.INSTANCE.matchBid(str, HybridMultiMonitor.getInstance().getHybridSettingManager().getRexList(), true);
        }
        if (StringsKt__StringsKt.isBlank(strLIZIZ)) {
            strLIZIZ = "";
        }
        String str3 = HybridCrashHelper.LIZ;
        HybridCrashHelper.LIZ(aLambdaS49S2000000_51.s1, strLIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S2000000_51(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
    }
}
