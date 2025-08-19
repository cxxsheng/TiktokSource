package kotlin.jvm.internal;

import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes12.dex */
public class AFLambdaS468S0000000_1 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(5);
    public final int $t;

    public static AFLambdaS468S0000000_1 get$arr$(int i) {
        AFLambdaS468S0000000_1 aFLambdaS468S0000000_1 = (AFLambdaS468S0000000_1) arr$.get(i);
        if (aFLambdaS468S0000000_1 != null) {
            return aFLambdaS468S0000000_1;
        }
        arr$.compareAndSet(i, null, new AFLambdaS468S0000000_1(i));
        return (AFLambdaS468S0000000_1) arr$.get(i);
    }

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
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS468S0000000_1(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS468S0000000_1 aFLambdaS468S0000000_1, Object obj, Object obj2, Object obj3) {
        TextView view = (TextView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextSize(0, fFloatValue * fFloatValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS468S0000000_1 aFLambdaS468S0000000_1, Object obj, Object obj2, Object obj3) {
        DuxTextView view = (DuxTextView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextSize(0, fFloatValue * fFloatValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS468S0000000_1 aFLambdaS468S0000000_1, Object obj, Object obj2, Object obj3) {
        TextView view = (TextView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextSize(0, fFloatValue * fFloatValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS468S0000000_1 aFLambdaS468S0000000_1, Object obj, Object obj2, Object obj3) {
        DuxTextView view = (DuxTextView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextSize(0, fFloatValue * fFloatValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS468S0000000_1 aFLambdaS468S0000000_1, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        ((Boolean) obj3).booleanValue();
        return -1;
    }
}
