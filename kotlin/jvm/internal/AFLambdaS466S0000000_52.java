package kotlin.jvm.internal;

import X.C1632560sTb;
import android.graphics.PointF;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function2;

/* loaded from: classes49.dex */
public class AFLambdaS466S0000000_52 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(6);
    public final int $t;

    public static AFLambdaS466S0000000_52 get$arr$(int i) {
        AFLambdaS466S0000000_52 aFLambdaS466S0000000_52 = (AFLambdaS466S0000000_52) arr$.get(i);
        if (aFLambdaS466S0000000_52 != null) {
            return aFLambdaS466S0000000_52;
        }
        arr$.compareAndSet(i, null, new AFLambdaS466S0000000_52(i));
        return (AFLambdaS466S0000000_52) arr$.get(i);
    }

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
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS466S0000000_52(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS466S0000000_52 aFLambdaS466S0000000_52, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS466S0000000_52 aFLambdaS466S0000000_52, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS466S0000000_52 aFLambdaS466S0000000_52, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS466S0000000_52 aFLambdaS466S0000000_52, Object obj, Object obj2) {
        PointF size = (PointF) obj;
        Intrinsics.checkNotNullParameter(size, "size");
        return size;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS466S0000000_52 aFLambdaS466S0000000_52, Object obj, Object obj2) {
        C1632560sTb inAndOut = (C1632560sTb) obj;
        C1632560sTb touch = (C1632560sTb) obj2;
        Intrinsics.checkNotNullParameter(inAndOut, "inAndOut");
        Intrinsics.checkNotNullParameter(touch, "touch");
        return Long.valueOf((touch.LIZIZ - inAndOut.LIZIZ) / 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS466S0000000_52 aFLambdaS466S0000000_52, Object obj, Object obj2) {
        C1632560sTb touch = (C1632560sTb) obj;
        C1632560sTb inAndOut = (C1632560sTb) obj2;
        Intrinsics.checkNotNullParameter(touch, "touch");
        Intrinsics.checkNotNullParameter(inAndOut, "inAndOut");
        return Long.valueOf((inAndOut.LIZIZ - touch.LIZIZ) / 1000);
    }
}
