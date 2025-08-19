package kotlin.jvm.internal;

import X.C1055690dTA;
import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.comment.ui.CommentDuxComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes14.dex */
public class ALambdaS164S0110000_20 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0110000_20(boolean z, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0110000_20(C1055690dTA c1055690dTA, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1055690dTA;
        this.z1 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS164S0110000_20 aLambdaS164S0110000_20, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CommentDuxComponent commentDuxComponent = CommentDuxComponent.LIZ;
        C1055690dTA c1055690dTA = (C1055690dTA) aLambdaS164S0110000_20.l0;
        boolean z = aLambdaS164S0110000_20.z1;
        commentDuxComponent.getClass();
        CommentDuxComponent.LJI(c1055690dTA, z, "cancel");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS164S0110000_20 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS164S0110000_20.invoke$0(kotlin.jvm.internal.ALambdaS164S0110000_20, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
