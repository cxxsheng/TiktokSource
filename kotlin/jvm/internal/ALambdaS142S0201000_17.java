package kotlin.jvm.internal;

import X.C0SJ8;
import X.C723430SJe;
import X.C723440SJf;
import Y.ACallableS18S0301000_17;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes10.dex */
public class ALambdaS142S0201000_17 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S0201000_17 aLambdaS142S0201000_17, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(component, "component");
        if (TextUtils.equals(effect.getEffectId(), ((Effect) aLambdaS142S0201000_17.l0).getEffectId())) {
            Task.call(new ACallableS18S0301000_17((C723430SJe) aLambdaS142S0201000_17.l1, aLambdaS142S0201000_17.i2, effect, (Effect) aLambdaS142S0201000_17.l0, 0), Task.UI_THREAD_EXECUTOR);
        }
        ((C723430SJe) aLambdaS142S0201000_17.l1).k = System.currentTimeMillis();
        ((C723430SJe) aLambdaS142S0201000_17.l1).h = -1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S0201000_17 aLambdaS142S0201000_17, Object obj, Object obj2) {
        Effect effect = (Effect) obj;
        C0SJ8 component = (C0SJ8) obj2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(component, "component");
        if (TextUtils.equals(effect.getEffectId(), ((Effect) aLambdaS142S0201000_17.l0).getEffectId())) {
            Task.call(new ACallableS18S0301000_17((C723440SJf) aLambdaS142S0201000_17.l1, aLambdaS142S0201000_17.i2, effect, (Effect) aLambdaS142S0201000_17.l0, 1), Task.UI_THREAD_EXECUTOR);
        }
        ((C723440SJf) aLambdaS142S0201000_17.l1).j = System.currentTimeMillis();
        ((C723440SJf) aLambdaS142S0201000_17.l1).g = -1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0201000_17(Effect effect, C723430SJe c723430SJe, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = effect;
        this.l1 = c723430SJe;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S0201000_17(Effect effect, C723440SJf c723440SJf, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = effect;
        this.l1 = c723440SJf;
        this.i2 = i;
    }
}
