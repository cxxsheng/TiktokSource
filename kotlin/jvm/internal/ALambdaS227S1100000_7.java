package kotlin.jvm.internal;

import X.C0E2U;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public class ALambdaS227S1100000_7 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S1100000_7(String str, BaseLinkedFootHelper baseLinkedFootHelper, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = baseLinkedFootHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS227S1100000_7(BaseLinkedFootHelper baseLinkedFootHelper, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = baseLinkedFootHelper;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS227S1100000_7 aLambdaS227S1100000_7, Object obj, Object obj2) {
        C0E2U c0e2u = (C0E2U) obj;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(aLambdaS227S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(498));
        ((BaseLinkedFootHelper) aLambdaS227S1100000_7.l1).LIZLLL();
        if (c0e2u != null) {
            c0e2u.LIZ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS227S1100000_7 aLambdaS227S1100000_7, Object obj, Object obj2) {
        BaseLinkedFootHelper baseLinkedFootHelper = (BaseLinkedFootHelper) aLambdaS227S1100000_7.l1;
        if (baseLinkedFootHelper.LJFF != 1) {
            baseLinkedFootHelper.LJFF = 1;
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(aLambdaS227S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(499));
            BaseLinkedFootHelper baseLinkedFootHelper2 = (BaseLinkedFootHelper) aLambdaS227S1100000_7.l1;
            baseLinkedFootHelper2.LIZIZ.LIZIZ(new ALambdaS183S1100000_7(aLambdaS227S1100000_7.s0, baseLinkedFootHelper2, 22));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS227S1100000_7 aLambdaS227S1100000_7, Object obj, Object obj2) {
        C0E2U c0e2u = (C0E2U) obj;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(aLambdaS227S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(502));
        ((BaseLinkedFootHelper) aLambdaS227S1100000_7.l1).LIZLLL();
        ((BaseLinkedFootHelper) aLambdaS227S1100000_7.l1).LIZLLL.LIZ("正在加载");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((BaseLinkedFootHelper) aLambdaS227S1100000_7.l1).LIZLLL, null);
        if (c0e2u != null) {
            c0e2u.LIZ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS227S1100000_7 aLambdaS227S1100000_7, Object obj, Object obj2) {
        BaseLinkedFootHelper baseLinkedFootHelper = (BaseLinkedFootHelper) aLambdaS227S1100000_7.l1;
        if (baseLinkedFootHelper.LJFF != 1) {
            baseLinkedFootHelper.LJFF = 1;
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ(aLambdaS227S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(503));
            BaseLinkedFootHelper baseLinkedFootHelper2 = (BaseLinkedFootHelper) aLambdaS227S1100000_7.l1;
            baseLinkedFootHelper2.LJIIIIZZ(new ALambdaS183S1100000_7(aLambdaS227S1100000_7.s0, (BaseLinkedFootHelper) aLambdaS227S1100000_7.l1, 23), new ALambdaS133S1100000_7(aLambdaS227S1100000_7.s0, baseLinkedFootHelper2, 17));
        }
        return Unit.INSTANCE;
    }
}
