package kotlin.jvm.internal;

import X.C0DUP;
import X.C326840Ckp;
import X.C332590Cu6;
import Y.AComparatorS61S0000000_7;
import android.graphics.Bitmap;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.SpanUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS0S1200002_7 extends Lambda implements Function1 {
    public final int $t;
    public float f3;
    public float f4;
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1200002_7 aLambdaS0S1200002_7, Object obj) {
        SpanUtil.INSTANCE.loadBitmaps((List) aLambdaS0S1200002_7.l1, aLambdaS0S1200002_7.s0, aLambdaS0S1200002_7.f4, aLambdaS0S1200002_7.f3, (TextView) aLambdaS0S1200002_7.l2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1200002_7 aLambdaS0S1200002_7, Object obj) {
        SpanUtil.INSTANCE.loadBitmaps((List) aLambdaS0S1200002_7.l1, aLambdaS0S1200002_7.s0, aLambdaS0S1200002_7.f4, aLambdaS0S1200002_7.f3, (TextView) aLambdaS0S1200002_7.l2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1200002_7 aLambdaS0S1200002_7, Object obj) {
        SpanUtil.INSTANCE.loadBitmaps((List) aLambdaS0S1200002_7.l1, aLambdaS0S1200002_7.s0, aLambdaS0S1200002_7.f4, aLambdaS0S1200002_7.f3, (TextView) aLambdaS0S1200002_7.l2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1200002_7 aLambdaS0S1200002_7, Object obj) {
        C332590Cu6.LIZIZ((List) aLambdaS0S1200002_7.l1, aLambdaS0S1200002_7.s0, aLambdaS0S1200002_7.f4, aLambdaS0S1200002_7.f3, (TextView) aLambdaS0S1200002_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS0S1200002_7 aLambdaS0S1200002_7, Object obj) {
        C0DUP.LIZIZ((List) aLambdaS0S1200002_7.l1, aLambdaS0S1200002_7.s0, aLambdaS0S1200002_7.f4, aLambdaS0S1200002_7.f3, (TextView) aLambdaS0S1200002_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S1200002_7 aLambdaS0S1200002_7, Object obj) {
        Object[] rets = (Object[]) obj;
        Intrinsics.checkNotNullParameter(rets, "rets");
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(ArraysKt___ArraysJvmKt.filterIsInstance(rets, C326840Ckp.class), new AComparatorS61S0000000_7(5));
        List list = (List) aLambdaS0S1200002_7.l1;
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            list.add(((C326840Ckp) it.next()).LIZIZ);
        }
        return C332590Cu6.LIZIZ((List) aLambdaS0S1200002_7.l1, aLambdaS0S1200002_7.s0, aLambdaS0S1200002_7.f4, aLambdaS0S1200002_7.f3, (TextView) aLambdaS0S1200002_7.l2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1200002_7(List list, List<Bitmap> list2, String str, float f, float f2, TextView textView) {
        super(1);
        this.$t = textView;
        this.l1 = list;
        this.s0 = list2;
        this.f4 = str;
        this.f3 = f;
        this.l2 = f2;
    }
}
