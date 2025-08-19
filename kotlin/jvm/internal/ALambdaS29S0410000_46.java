package kotlin.jvm.internal;

import X.C1ALG;
import X.C2191661AjJ;
import X.C2200071Aws;
import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ALambdaS29S0410000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0410000_46 aLambdaS29S0410000_46) {
        return new C2200071Aws((Context) aLambdaS29S0410000_46.l0, (SurfaceView) aLambdaS29S0410000_46.l2, (LifecycleOwner) aLambdaS29S0410000_46.l1, ((C1ALG) aLambdaS29S0410000_46.l3).LIZ, aLambdaS29S0410000_46.z4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0410000_46 aLambdaS29S0410000_46) {
        if (aLambdaS29S0410000_46.z4) {
            Lazy<VipRefresher> lazy = VipRefresher.f;
            C2191661AjJ.LIZ().LJIILJJIL(new ALambdaS163S0400000_46((Ref.ObjectRef) aLambdaS29S0410000_46.l0, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l2, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l1, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l3, (Ref.ObjectRef<String>) 10), new ALambdaS163S0400000_46((Ref.ObjectRef) aLambdaS29S0410000_46.l0, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l2, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l1, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l3, (Ref.ObjectRef<String>) 12));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0410000_46 aLambdaS29S0410000_46) {
        if (aLambdaS29S0410000_46.z4) {
            Lazy<VipRefresher> lazy = VipRefresher.f;
            C2191661AjJ.LIZ().LJIILJJIL(new ALambdaS163S0400000_46((Ref.ObjectRef) aLambdaS29S0410000_46.l0, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l2, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l1, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l3, (Ref.ObjectRef<String>) 13), new ALambdaS163S0400000_46((Ref.ObjectRef) aLambdaS29S0410000_46.l0, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l2, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l1, (Ref.ObjectRef<String>) aLambdaS29S0410000_46.l3, (Ref.ObjectRef<String>) 15));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0410000_46(Context context, LifecycleOwner lifecycleOwner, C1ALG c1alg, SurfaceView surfaceView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = lifecycleOwner;
        this.l3 = c1alg;
        this.l2 = surfaceView;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS29S0410000_46(boolean z, boolean z2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String> objectRef4) {
        super(0);
        this.$t = objectRef4;
        this.z4 = z;
        this.l0 = z2;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l3 = objectRef3;
    }
}
