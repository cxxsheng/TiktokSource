package kotlin.jvm.internal;

import X.C1314130kC0;
import X.C1327820kY5;
import X.C1327840kY7;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.bytedance.android.sif.views.statusview.ButtonStyle;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* loaded from: classes22.dex */
public class AFLambdaS486S0000000_28 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(3);
    public final int $t;

    public static AFLambdaS486S0000000_28 get$arr$(int i) {
        AFLambdaS486S0000000_28 aFLambdaS486S0000000_28 = (AFLambdaS486S0000000_28) arr$.get(i);
        if (aFLambdaS486S0000000_28 != null) {
            return aFLambdaS486S0000000_28;
        }
        arr$.compareAndSet(i, null, new AFLambdaS486S0000000_28(i));
        return (AFLambdaS486S0000000_28) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS486S0000000_28(int i) {
        super(3);
        this.$t = i;
    }

    public static void lambda$semisugar$invoke$lambda$1$lambda$0$0$0(Function0 _goBack, View view) {
        Intrinsics.checkNotNullParameter(_goBack, "$_goBack");
        _goBack.invoke();
    }

    public static void lambda$semisugar$invoke$lambda$1$lambda$0$0$1(Function0 _reload, View view) {
        Intrinsics.checkNotNullParameter(_reload, "$_reload");
        _reload.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS486S0000000_28 aFLambdaS486S0000000_28, Object obj, Object obj2, Object obj3) {
        ViewGroup container = (ViewGroup) obj;
        SeekBar seekView = (SeekBar) obj2;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(seekView, "seekView");
        return new C1314130kC0(container, seekView, (ImageView) obj3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS486S0000000_28 aFLambdaS486S0000000_28, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        Context _context = (Context) obj;
        Function0 _goBack = (Function0) obj3;
        Intrinsics.checkNotNullParameter(_context, "_context");
        Intrinsics.checkNotNullParameter((String) obj2, "<anonymous parameter 1>");
        Intrinsics.checkNotNullParameter(_goBack, "_goBack");
        C1327820kY5 c1327820kY5 = new C1327820kY5(_context);
        C1327840kY7 c1327840kY7 = new C1327840kY7(_context);
        c1327840kY7.LIZIZ();
        c1327840kY7.LIZJ(R.string.__res_0x7f1183c3);
        c1327840kY7.LIZ.LIZJ = c1327840kY7.LIZIZ.getString(R.string.__res_0x7f1183c2);
        c1327840kY7.LIZ.LJIIIIZZ = true;
        c1327840kY7.LIZ(ButtonStyle.BORDER, R.string.__res_0x7f1183c1, new ACListenerS65S0100000_28(_goBack, 5));
        c1327820kY5.setStatus(c1327840kY7.LIZ);
        c1327820kY5.setBackgroundColor(0);
        return c1327820kY5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS486S0000000_28 aFLambdaS486S0000000_28, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        Context _context = (Context) obj;
        Function0 _reload = (Function0) obj3;
        Intrinsics.checkNotNullParameter(_context, "_context");
        Intrinsics.checkNotNullParameter((String) obj2, "<anonymous parameter 1>");
        Intrinsics.checkNotNullParameter(_reload, "_reload");
        C1327820kY5 c1327820kY5 = new C1327820kY5(_context);
        C1327840kY7 c1327840kY7 = new C1327840kY7(_context);
        c1327840kY7.LIZIZ();
        c1327840kY7.LIZJ(R.string.__res_0x7f1183c6);
        c1327840kY7.LIZ.LIZJ = c1327840kY7.LIZIZ.getString(R.string.__res_0x7f1183c5);
        c1327840kY7.LIZ.LJIIIIZZ = true;
        c1327840kY7.LIZ(ButtonStyle.BORDER, R.string.__res_0x7f1183c4, new ACListenerS65S0100000_28(_reload, 6));
        c1327820kY5.setStatus(c1327840kY7.LIZ);
        c1327820kY5.setBackgroundColor(0);
        return c1327820kY5;
    }
}
