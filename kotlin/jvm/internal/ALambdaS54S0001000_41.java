package kotlin.jvm.internal;

import X.C15AA;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public class ALambdaS54S0001000_41 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0001000_41(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S0001000_41 aLambdaS54S0001000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AA.LIZ(setState, null, null, null, null, null, null, false, aLambdaS54S0001000_41.i0, false, 383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0001000_41 aLambdaS54S0001000_41, Object obj) {
        ICursor c = (ICursor) obj;
        Intrinsics.checkNotNullParameter(c, "c");
        String string = c.getString(aLambdaS54S0001000_41.i0);
        boolean z = true;
        if (string == null || string.length() == 0 || StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
