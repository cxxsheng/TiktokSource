package kotlin.jvm.internal;

import X.C1499270p0c;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.bytedance.ies.xbridge.base.runtime.depend.ShowActionSheetListener;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes26.dex */
public class ALambdaS205S0101000_31 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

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
    public ALambdaS205S0101000_31(ShowActionSheetListener showActionSheetListener, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = showActionSheetListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS205S0101000_31(com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener showActionSheetListener, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = showActionSheetListener;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS205S0101000_31 aLambdaS205S0101000_31, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener) aLambdaS205S0101000_31.l0).onSelect(aLambdaS205S0101000_31.i1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionSheet default select index ");
        sb.append(aLambdaS205S0101000_31.i1);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS205S0101000_31 aLambdaS205S0101000_31, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener) aLambdaS205S0101000_31.l0).onSelect(aLambdaS205S0101000_31.i1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionSheet warn select index ");
        sb.append(aLambdaS205S0101000_31.i1);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS205S0101000_31 aLambdaS205S0101000_31, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((ShowActionSheetListener) aLambdaS205S0101000_31.l0).onSelect(aLambdaS205S0101000_31.i1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionSheet default select index ");
        sb.append(aLambdaS205S0101000_31.i1);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS205S0101000_31 aLambdaS205S0101000_31, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((ShowActionSheetListener) aLambdaS205S0101000_31.l0).onSelect(aLambdaS205S0101000_31.i1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionSheet warn select index ");
        sb.append(aLambdaS205S0101000_31.i1);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
