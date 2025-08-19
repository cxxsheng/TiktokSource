package kotlin.jvm.internal;

import X.C0XUX;
import X.C0XUZ;
import X.C1021060cZJ;
import X.C1791600wc7;
import X.C1BQX;
import X.C853280XSp;
import X.InterfaceC852400XPf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class ALambdaS21S1400000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1400000_20 aLambdaS21S1400000_20, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showCaption failed. cid:");
            sb.append(aLambdaS21S1400000_20.s0);
            sb.append(" biz:");
            sb.append(((C0XUZ) aLambdaS21S1400000_20.l3).LIZ);
            sb.append(", bizNotInSideBar");
            c1bqx.LJIIIIZZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            C0XUX c0xux = (C0XUX) aLambdaS21S1400000_20.l2;
            if (c0xux != null) {
                c0xux.LIZLLL(CaptionShowFailedReason.NO_BUSINESS_ID_IN_SIDEBAR, null);
            }
            String str = ((C0XUZ) aLambdaS21S1400000_20.l3).LIZ;
            String str2 = aLambdaS21S1400000_20.s0;
            int code = CaptionShowFailedReason.NO_BUSINESS_ID_IN_SIDEBAR.getCode();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "NO_BUSINESS_ID_IN_SIDEBAR".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            SideBarMonitorHelper.LIZ(1, code, str, str2, lowerCase);
        } else {
            InterfaceC852400XPf interfaceC852400XPfLJIL = ((HomeSideBarEntranceLogicManager) aLambdaS21S1400000_20.l4).LJIL();
            if (interfaceC852400XPfLJIL != null) {
                interfaceC852400XPfLJIL.showCaption(aLambdaS21S1400000_20.s0, (C0XUZ) aLambdaS21S1400000_20.l3, (C0XUX) aLambdaS21S1400000_20.l2, (C853280XSp) aLambdaS21S1400000_20.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1400000_20 aLambdaS21S1400000_20, Object obj) throws JSONException {
        String str;
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        ((HomeSideBarEntranceLogicManager) aLambdaS21S1400000_20.l4).f12688t.put(aLambdaS21S1400000_20.s0, Boolean.FALSE);
        if (Intrinsics.areEqual(((LinkedHashMap) ((HomeSideBarEntranceLogicManager) aLambdaS21S1400000_20.l4).v).get(aLambdaS21S1400000_20.s0), Boolean.TRUE)) {
            SideBarMonitorHelper.LJI(1, 1, aLambdaS21S1400000_20.s0, "hide_before_verify_return", "");
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide before show. type:RedDot businessId:");
            sb.append(aLambdaS21S1400000_20.s0);
            c1bqx.LJIIIIZZ("Dot", StringBuilderCache.release(sb));
            ((HomeSideBarEntranceLogicManager) aLambdaS21S1400000_20.l4).v.remove(aLambdaS21S1400000_20.s0);
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = ((HomeSideBarEntranceLogicManager) aLambdaS21S1400000_20.l4).s;
            if (homeSideBarContainerViewModel != null) {
                HomeSideBarContainerViewModel.rl1(homeSideBarContainerViewModel, aLambdaS21S1400000_20.s0, false, null, null, false, null, null, null, 252);
            }
            Function1 function1 = (Function1) aLambdaS21S1400000_20.l3;
            if (function1 != null) {
                function1.invoke(2);
            }
        } else if (verifyResult.LJ()) {
            HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = ((HomeSideBarEntranceLogicManager) aLambdaS21S1400000_20.l4).s;
            if (homeSideBarContainerViewModel2 != null) {
                HomeSideBarContainerViewModel.rl1(homeSideBarContainerViewModel2, aLambdaS21S1400000_20.s0, true, (C853280XSp) aLambdaS21S1400000_20.l1, null, false, null, (C1021060cZJ) aLambdaS21S1400000_20.l2, (Function1) aLambdaS21S1400000_20.l3, 56);
            } else {
                String str2 = aLambdaS21S1400000_20.s0;
                C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS21S1400000_20.l2;
                Function1 function12 = (Function1) aLambdaS21S1400000_20.l3;
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("verifyBadge sideBarViewModel is null, businessId:");
                sb2.append(str2);
                sb2.append(", componentId:");
                if (c1021060cZJ != null) {
                    str = c1021060cZJ.LIZ;
                } else {
                    str = null;
                }
                sb2.append(str);
                c1bqx2.LJIIIIZZ("Dot", StringBuilderCache.release(sb2));
                if (function12 != null) {
                    function12.invoke(2);
                }
            }
            C1BQX c1bqx3 = C1BQX.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1bqx3.getClass();
                PLog.LJFF("Dot", "verifyBadge pass, show dotTips success");
            }
        } else {
            SideBarMonitorHelper.LJI(1, 1, aLambdaS21S1400000_20.s0, "verify_not_pass", "");
            C1BQX.LIZIZ.LIZLLL("Dot", "verifyBadge not pass, show dotTips failed");
            Function1 function13 = (Function1) aLambdaS21S1400000_20.l3;
            if (function13 != null) {
                function13.invoke(2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S1400000_20(HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager, HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager2, String str, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1021060cZJ c1021060cZJ) {
        super(1);
        this.$t = c1021060cZJ;
        this.l4 = homeSideBarEntranceLogicManager;
        this.s0 = homeSideBarEntranceLogicManager2;
        this.l3 = str;
        this.l1 = function1;
        this.l2 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1400000_20(String str, C0XUZ c0xuz, C0XUX c0xux, HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager, C853280XSp c853280XSp, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = c0xuz;
        this.l2 = c0xux;
        this.l4 = homeSideBarEntranceLogicManager;
        this.l1 = c853280XSp;
    }
}
