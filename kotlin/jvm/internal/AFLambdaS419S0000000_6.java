package kotlin.jvm.internal;

import X.AbstractC280870Ass;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livelite.LivePluginState;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes52.dex */
public class AFLambdaS419S0000000_6 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(16);
    public final int $t;

    public static AFLambdaS419S0000000_6 get$arr$(int i) {
        AFLambdaS419S0000000_6 aFLambdaS419S0000000_6 = (AFLambdaS419S0000000_6) arr$.get(i);
        if (aFLambdaS419S0000000_6 != null) {
            return aFLambdaS419S0000000_6;
        }
        arr$.compareAndSet(i, null, new AFLambdaS419S0000000_6(i));
        return (AFLambdaS419S0000000_6) arr$.get(i);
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
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS419S0000000_6(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        ObservableEmitter emitter = (ObservableEmitter) obj;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (obj2 != null) {
            emitter.onNext(obj2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        return Boolean.valueOf(StringUtilKt.isNotNullOrEmpty((String) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        return Boolean.valueOf(StringUtilKt.isNotNullOrEmpty((String) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((FragmentActivity) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((int[]) obj2, "<unused var>");
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((FragmentActivity) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((int[]) obj2, "<unused var>");
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        boolean z;
        Boolean bool = (Boolean) obj2;
        if (((LivePluginState) obj) != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        List list = (List) obj;
        List loadMore = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(loadMore);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        View view = (View) obj;
        AbstractC280870Ass loadState = (AbstractC280870Ass) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgressButtonClickListener() >>> view=");
        sb.append(view);
        sb.append(", loadState=");
        sb.append(loadState);
        ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        boolean z;
        Boolean first = (Boolean) obj;
        Boolean second = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.booleanValue() && second.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        boolean z;
        Boolean first = (Boolean) obj;
        Boolean second = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.booleanValue() && second.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        boolean z;
        Boolean first = (Boolean) obj;
        Boolean second = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.booleanValue() && second.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS419S0000000_6 aFLambdaS419S0000000_6, Object obj, Object obj2) {
        boolean z;
        Boolean first = (Boolean) obj;
        Boolean second = (Boolean) obj2;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.booleanValue() && second.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
