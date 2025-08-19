package kotlin.jvm.internal;

import X.C1823570xRg;
import android.content.res.Resources;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS1S1111000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1111000_36 aLambdaS1S1111000_36) {
        Boolean boolValueOf;
        C1823570xRg value = ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LJI.getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(value.LIZ);
        } else {
            boolValueOf = null;
        }
        ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LJI.setValue(new C1823570xRg(aLambdaS1S1111000_36.i3, boolValueOf, aLambdaS1S1111000_36.s0, aLambdaS1S1111000_36.z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S1111000_36 aLambdaS1S1111000_36) {
        Boolean boolValueOf;
        C1823570xRg value = ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LJI.getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(value.LIZ);
        } else {
            boolValueOf = null;
        }
        ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LJI.setValue(new C1823570xRg(aLambdaS1S1111000_36.i3, boolValueOf, aLambdaS1S1111000_36.s0, aLambdaS1S1111000_36.z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S1111000_36 aLambdaS1S1111000_36) {
        Boolean boolValueOf;
        C1823570xRg value = ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LIZLLL.getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(value.LIZ);
        } else {
            boolValueOf = null;
        }
        ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LIZLLL.setValue(new C1823570xRg(aLambdaS1S1111000_36.i3, boolValueOf, aLambdaS1S1111000_36.s0, aLambdaS1S1111000_36.z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1111000_36 aLambdaS1S1111000_36) throws Resources.NotFoundException {
        Boolean boolValueOf;
        if (!aLambdaS1S1111000_36.z2) {
            C1823570xRg value = ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LJI.getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(value.LIZ);
            } else {
                boolValueOf = null;
            }
            ((XrCollectDeviceManager) aLambdaS1S1111000_36.l1).LJI.setValue(new C1823570xRg(aLambdaS1S1111000_36.i3, boolValueOf, aLambdaS1S1111000_36.s0, false));
        } else {
            XrCollectDeviceManager xrCollectDeviceManager = (XrCollectDeviceManager) aLambdaS1S1111000_36.l1;
            String[] strArr = RtcConfig.LJII;
            String string = XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11bb52);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ALambdaS25S1101000_36 aLambdaS25S1101000_36 = new ALambdaS25S1101000_36((XrCollectDeviceManager) aLambdaS1S1111000_36.l1, aLambdaS1S1111000_36.i3, aLambdaS1S1111000_36.s0, 0);
            xrCollectDeviceManager.getClass();
            XrCollectDeviceManager.LIZIZ(strArr, string, aLambdaS25S1101000_36);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1111000_36(boolean z, XrCollectDeviceManager xrCollectDeviceManager, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.z2 = z;
        this.l1 = xrCollectDeviceManager;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1111000_36(XrCollectDeviceManager xrCollectDeviceManager, boolean z, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = xrCollectDeviceManager;
        this.z2 = z;
        this.i3 = i;
        this.s0 = str;
    }
}
