package kotlin.jvm.internal;

import X.C08E7;
import X.C1697270u9y;
import X.C1697280u9z;
import X.C1697520uAN;
import X.InterfaceC1697110u9i;
import X.InterfaceC1697150u9m;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp;
import com.ss.android.ugc.aweme.playlet.optimize.CanNotEnterThrowable;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.utils.SocialLog;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS84S1000000_33 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1000000_33(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        InterfaceC1697150u9m parent = (InterfaceC1697150u9m) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1697270u9y(aLambdaS84S1000000_33.s0, parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        InterfaceC1697110u9i parent = (InterfaceC1697110u9i) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1697280u9z(aLambdaS84S1000000_33.s0, parent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialLog socialLog = SocialLog.LIZ;
        ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
        if (logInstanceLIZJ != null) {
            logInstanceLIZJ.w(aLambdaS84S1000000_33.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialLog socialLog = SocialLog.LIZ;
        ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
        if (logInstanceLIZJ != null) {
            logInstanceLIZJ.e(aLambdaS84S1000000_33.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        C1697520uAN it = (C1697520uAN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ, aLambdaS84S1000000_33.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialLog socialLog = SocialLog.LIZ;
        ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
        if (logInstanceLIZJ != null) {
            logInstanceLIZJ.LIZJ(aLambdaS84S1000000_33.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialLog socialLog = SocialLog.LIZ;
        ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
        if (logInstanceLIZJ != null) {
            logInstanceLIZJ.LIZJ(aLambdaS84S1000000_33.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialLog socialLog = SocialLog.LIZ;
        ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
        if (logInstanceLIZJ != null) {
            logInstanceLIZJ.d(aLambdaS84S1000000_33.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SocialLog socialLog = SocialLog.LIZ;
        ALog.LogInstance logInstanceLIZJ = SocialLog.LIZJ();
        if (logInstanceLIZJ != null) {
            logInstanceLIZJ.i(aLambdaS84S1000000_33.s0, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commit click success: from:");
        sb.append(aLambdaS84S1000000_33.s0);
        sb.append(", statusCode:");
        sb.append(baseResponse.status_code);
        sb.append(", statusMsg:");
        sb.append(baseResponse.status_msg);
        CrashlyticsWrapper.log(4, "AlienCardTemplateModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String str = aLambdaS84S1000000_33.s0;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("small_window_enter_method", str);
        eventMapBuilder.appendParam("error_code", -1);
        eventMapBuilder.appendParam("error_msg", (String) obj);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dismiss_small_window_fail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobDismissSmallWindowFail", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS84S1000000_33 aLambdaS84S1000000_33, Object obj) {
        String str;
        C08E7 it = (C08E7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ColdStartManager.LJFF = aLambdaS84S1000000_33.s0;
        ColdStartManager.LJ = it;
        ColdStartManager.LIZLLL.postValue(it);
        C08E7 c08e7 = ColdStartManager.LJ;
        if (c08e7 != null) {
            str = c08e7.LIZIZ;
        } else {
            str = null;
        }
        ColdStartManager.LJIIIIZZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("available: ");
        sb.append(it);
        ColdStartManager.LJII(StringBuilderCache.release(sb));
        if (it.LIZ) {
            ColdStartManager.LIZIZ.set(true);
            return Observable.just(aLambdaS84S1000000_33.s0);
        }
        ColdStartManager.LIZIZ.set(false);
        if (PlayletColdStartExp.LIZ() && !PlayletColdStartExp.LIZIZ()) {
            String str2 = it.LIZIZ;
            if (str2 != null && str2.length() != 0) {
                return Observable.just(it.LIZIZ);
            }
            return Observable.error(new CanNotEnterThrowable(it, it.LIZLLL));
        }
        return Observable.error(new CanNotEnterThrowable(it, it.LIZLLL));
    }
}
