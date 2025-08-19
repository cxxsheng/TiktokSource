package kotlin.jvm.internal;

import X.C05Q0;
import X.C1104404Dn;
import X.C1773190w8Q;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.awemepushapi.dynamic.PushDynamicOptionData;
import com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ALambdaS99S0210000_2 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S0210000_2 aLambdaS99S0210000_2, Object obj, Object obj2) {
        String string;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        if (!aLambdaS99S0210000_2.z2) {
            C1773190w8Q c1773190w8Q = CukaieToast.LJ;
            Context context = (Context) aLambdaS99S0210000_2.l0;
            if (zBooleanValue) {
                string = context.getString(R.string.__res_0x7f112d2a);
            } else {
                string = context.getString(R.string.__res_0x7f112d29);
            }
            C1773190w8Q.LIZLLL(c1773190w8Q, context, string).LIZ();
        }
        Function2 function2 = (Function2) aLambdaS99S0210000_2.l1;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(zBooleanValue), str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S0210000_2 aLambdaS99S0210000_2, Object obj, Object obj2) {
        int i;
        Drawable drawable = (Drawable) obj2;
        ArrayList arrayListLIZ = C05Q0.LIZ((PushDynamicOptionData) aLambdaS99S0210000_2.l0);
        int iIntValue = ((Number) arrayListLIZ.get(0)).intValue();
        int iIntValue2 = ((Number) arrayListLIZ.get(1)).intValue();
        if (drawable != null) {
            ArrayList arrayList = new ArrayList();
            DynamicDialogFragment.Companion.getClass();
            ((DuxImageView) aLambdaS99S0210000_2.l1).setImageBitmap(C1104404Dn.LIZ(drawable, iIntValue, iIntValue2, arrayList, DynamicDialogFragment.renderScale));
        } else {
            DuxImageView duxImageView = (DuxImageView) aLambdaS99S0210000_2.l1;
            if (aLambdaS99S0210000_2.z2) {
                i = R.drawable.__res_0x7f0851be;
            } else {
                i = R.drawable.__res_0x7f0851bd;
            }
            duxImageView.setImageResource(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S0210000_2(boolean z, boolean z2, Context context, Function2<? super Boolean, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0210000_2(PushDynamicOptionData pushDynamicOptionData, DuxImageView duxImageView, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = pushDynamicOptionData;
        this.l1 = duxImageView;
        this.z2 = z;
    }
}
