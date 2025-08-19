package kotlin.jvm.internal;

import X.C03XX;
import X.C918503bg;
import android.graphics.Path;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes12.dex */
public class ALambdaS990S0100000_1 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS990S0100000_1(FeedPauseModeModulesManager feedPauseModeModulesManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = feedPauseModeModulesManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS990S0100000_1(Path path, int i) {
        super(3);
        this.$t = i;
        this.l0 = path;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS990S0100000_1(Function2 function2, Function2<? super RecyclerView.ViewHolder, ? super Integer, Unit> function22) {
        super(3);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS990S0100000_1(Function1 function1, Function1<? super String, Unit> function12) {
        super(3);
        this.$t = function12;
        this.l0 = function1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS990S0100000_1 aLambdaS990S0100000_1, Object obj, Object obj2, Object obj3) {
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((Function2) aLambdaS990S0100000_1.l0).invoke(holder, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS990S0100000_1 aLambdaS990S0100000_1, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        ((Path) aLambdaS990S0100000_1.l0).lineTo(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
        return Integer.valueOf(iIntValue + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS990S0100000_1 aLambdaS990S0100000_1, Object obj, Object obj2, Object obj3) {
        Function1 function1;
        ((Boolean) obj).booleanValue();
        Effect effect = (Effect) obj3;
        if (!((Boolean) obj2).booleanValue() && effect != null && (function1 = (Function1) aLambdaS990S0100000_1.l0) != null) {
            function1.invoke(effect.getUnzipPath());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS990S0100000_1 aLambdaS990S0100000_1, Object obj, Object obj2, Object obj3) {
        C03XX c03xx;
        String moduleName = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        String method = (String) obj3;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(method, "method");
        List<C918503bg> list = ((FeedPauseModeModulesManager) aLambdaS990S0100000_1.l0).LIZJ;
        if (list != null) {
            for (C918503bg c918503bg : list) {
                if (Intrinsics.areEqual(c918503bg.LIZJ.getValue(), moduleName) && (c03xx = c918503bg.LIZLLL) != null) {
                    c03xx.LIZ();
                }
            }
        }
        FeedPauseModeMobHelper.LIZLLL(method, zBooleanValue);
        return Unit.INSTANCE;
    }
}
