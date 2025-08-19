package kotlin.jvm.internal;

import X.C2307908uI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public class AFLambdaS469S0000000_4 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(12);
    public final int $t;

    public static AFLambdaS469S0000000_4 get$arr$(int i) {
        AFLambdaS469S0000000_4 aFLambdaS469S0000000_4 = (AFLambdaS469S0000000_4) arr$.get(i);
        if (aFLambdaS469S0000000_4 != null) {
            return aFLambdaS469S0000000_4;
        }
        arr$.compareAndSet(i, null, new AFLambdaS469S0000000_4(i));
        return (AFLambdaS469S0000000_4) arr$.get(i);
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
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS469S0000000_4(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((Context) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((Context) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((Context) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((Context) obj3, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Map) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Map) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        String tag = (String) obj2;
        String msg = (String) obj3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        CheckableImageView view = (CheckableImageView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(fFloatValue * fFloatValue2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iRoundToInt;
        layoutParams.height = iRoundToInt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        CheckableImageView view = (CheckableImageView) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(fFloatValue * fFloatValue2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iRoundToInt;
        layoutParams.height = iRoundToInt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        Context _context = (Context) obj;
        String _type = (String) obj2;
        Function0 _goBack = (Function0) obj3;
        Intrinsics.checkNotNullParameter(_context, "_context");
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(_goBack, "_goBack");
        C2307908uI.LIZ.getClass();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(_context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f113a4c);
        builder.desc(R.string.__res_0x7f113a4b);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f113a4a, new ACListenerS40S0100000_2(_goBack, 4573));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNull(dmtDefaultStatusBuild);
        return C2307908uI.LIZ(_context, dmtDefaultStatusBuild);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS469S0000000_4 aFLambdaS469S0000000_4, Object obj, Object obj2, Object obj3) {
        Context _context = (Context) obj;
        String _type = (String) obj2;
        Function0 _reload = (Function0) obj3;
        Intrinsics.checkNotNullParameter(_context, "_context");
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(_reload, "_reload");
        C2307908uI.LIZ.getClass();
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(_context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f113a4f);
        builder.desc(R.string.__res_0x7f113a4e);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f113a4d, new ACListenerS40S0100000_2(_reload, 4574));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNull(dmtDefaultStatusBuild);
        return C2307908uI.LIZ(_context, dmtDefaultStatusBuild);
    }
}
