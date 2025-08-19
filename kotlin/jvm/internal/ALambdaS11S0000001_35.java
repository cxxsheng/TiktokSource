package kotlin.jvm.internal;

import X.C1760460vnt;
import com.ss.android.vesdk.VECameraSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS11S0000001_35 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0000001_35(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0000001_35 aLambdaS11S0000001_35, Object obj) {
        C1760460vnt it = (C1760460vnt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LIZIZ = aLambdaS11S0000001_35.f0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S0000001_35 aLambdaS11S0000001_35, Object obj) {
        C1760460vnt it = (C1760460vnt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LIZIZ = aLambdaS11S0000001_35.f0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0000001_35 aLambdaS11S0000001_35, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setDefaultZoomRatio(aLambdaS11S0000001_35.f0);
        it.setCameraZoomLimitFactor(1.0f);
        return Unit.INSTANCE;
    }
}
