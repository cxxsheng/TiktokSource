package kotlin.jvm.internal;

import X.C1763080vs7;
import X.C1763090vs8;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS42S0010000_35 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0010000_35(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0010000_35 aLambdaS42S0010000_35, Object obj) {
        C1763080vs7 it = (C1763080vs7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LJ = aLambdaS42S0010000_35.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0010000_35 aLambdaS42S0010000_35, Object obj) {
        C1763080vs7 it = (C1763080vs7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LJIIIIZZ = aLambdaS42S0010000_35.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S0010000_35 aLambdaS42S0010000_35, Object obj) {
        C1763080vs7 it = (C1763080vs7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LJII = aLambdaS42S0010000_35.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S0010000_35 aLambdaS42S0010000_35, Object obj) {
        VEPreviewSettings.Builder it = (VEPreviewSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.s = aLambdaS42S0010000_35.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS42S0010000_35 aLambdaS42S0010000_35, Object obj) {
        C1763090vs8 it = (C1763090vs8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LJ = aLambdaS42S0010000_35.z0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S0010000_35 aLambdaS42S0010000_35, Object obj) {
        VEVideoEncodeSettings.VEVideoEncodeMirrorMode vEVideoEncodeMirrorMode;
        VEVideoEncodeSettings.Builder it = (VEVideoEncodeSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS42S0010000_35.z0) {
            vEVideoEncodeMirrorMode = VEVideoEncodeSettings.VEVideoEncodeMirrorMode.X_MIRROR;
        } else {
            vEVideoEncodeMirrorMode = VEVideoEncodeSettings.VEVideoEncodeMirrorMode.NO_MIRROR;
        }
        it.setMirrorMode(vEVideoEncodeMirrorMode);
        return Unit.INSTANCE;
    }
}
