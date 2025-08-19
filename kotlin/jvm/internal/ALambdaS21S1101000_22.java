package kotlin.jvm.internal;

import X.C910250Zga;
import X.InterfaceC913470Zlm;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS21S1101000_22 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1101000_22 aLambdaS21S1101000_22, Object obj) {
        C910250Zga c910250Zga = (C910250Zga) obj;
        ImageFeatureReporter imageFeatureReporter = (ImageFeatureReporter) aLambdaS21S1101000_22.l1;
        int i = aLambdaS21S1101000_22.i2;
        Intrinsics.checkNotNull(c910250Zga);
        String str = aLambdaS21S1101000_22.s0;
        InterfaceC913470Zlm interfaceC913470Zlm = imageFeatureReporter.LJ;
        if (interfaceC913470Zlm != null) {
            interfaceC913470Zlm.LJIJJ(i, c910250Zga, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1101000_22 aLambdaS21S1101000_22, Object obj) {
        Throwable th = (Throwable) obj;
        ImageFeatureReporter imageFeatureReporter = (ImageFeatureReporter) aLambdaS21S1101000_22.l1;
        int i = aLambdaS21S1101000_22.i2;
        Intrinsics.checkNotNull(th);
        String str = aLambdaS21S1101000_22.s0;
        InterfaceC913470Zlm interfaceC913470Zlm = imageFeatureReporter.LJ;
        if (interfaceC913470Zlm != null) {
            interfaceC913470Zlm.LJIJJLI(i, str, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1101000_22(ImageFeatureReporter imageFeatureReporter, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = imageFeatureReporter;
        this.i2 = i;
        this.s0 = str;
    }
}
