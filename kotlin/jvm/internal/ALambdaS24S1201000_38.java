package kotlin.jvm.internal;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.dot.MPFBottomTabTipsComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class ALambdaS24S1201000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S1201000_38 aLambdaS24S1201000_38, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 2) {
            Keva keva = ((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).a);
            sb.append(aLambdaS24S1201000_38.s0);
            sb.append(AccountProxyService.userService().getCurSecUserId());
            keva.storeInt(StringBuilderCache.release(sb), aLambdaS24S1201000_38.i3);
            Keva keva2 = ((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).b);
            sb2.append(aLambdaS24S1201000_38.s0);
            sb2.append(AccountProxyService.userService().getCurSecUserId());
            keva2.storeInt(StringBuilderCache.release(sb2), aLambdaS24S1201000_38.i3);
        }
        Function1 function1 = (Function1) aLambdaS24S1201000_38.l1;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1201000_38 aLambdaS24S1201000_38, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 2) {
            Keva keva = ((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).a);
            sb.append(aLambdaS24S1201000_38.s0);
            sb.append(AccountProxyService.userService().getCurSecUserId());
            keva.storeInt(StringBuilderCache.release(sb), aLambdaS24S1201000_38.i3);
            Keva keva2 = ((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((MPFBottomTabTipsComponent) aLambdaS24S1201000_38.l2).b);
            sb2.append(aLambdaS24S1201000_38.s0);
            sb2.append(AccountProxyService.userService().getCurSecUserId());
            keva2.storeInt(StringBuilderCache.release(sb2), aLambdaS24S1201000_38.i3);
        }
        Function1 function1 = (Function1) aLambdaS24S1201000_38.l1;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(iIntValue));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S1201000_38(MPFBottomTabTipsComponent mPFBottomTabTipsComponent, MPFBottomTabTipsComponent mPFBottomTabTipsComponent2, String str, int i, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = mPFBottomTabTipsComponent;
        this.s0 = mPFBottomTabTipsComponent2;
        this.i3 = str;
        this.l1 = i;
    }
}
