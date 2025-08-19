package kotlin.jvm.internal;

import X.C2193231Alq;
import X.C2196101AqT;
import X.C2196141AqX;
import X.C2196381Aqv;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public class ALambdaS12S1310000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1310000_46 aLambdaS12S1310000_46, Object obj, Object obj2) {
        C2196141AqX.LIZ(C2196141AqX.LIZ, aLambdaS12S1310000_46.z4, (GuideUseLunaScene) aLambdaS12S1310000_46.l2, (C2193231Alq) aLambdaS12S1310000_46.l1, (C2196381Aqv) aLambdaS12S1310000_46.l3, aLambdaS12S1310000_46.s0, ((Boolean) obj).booleanValue(), (C2196101AqT) obj2, 32);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1310000_46 aLambdaS12S1310000_46, Object obj, Object obj2) {
        C2196141AqX.LIZ(C2196141AqX.LIZ, aLambdaS12S1310000_46.z4, (GuideUseLunaScene) aLambdaS12S1310000_46.l2, (C2193231Alq) aLambdaS12S1310000_46.l1, (C2196381Aqv) aLambdaS12S1310000_46.l3, aLambdaS12S1310000_46.s0, ((Boolean) obj).booleanValue(), (C2196101AqT) obj2, 32);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S1310000_46 aLambdaS12S1310000_46, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2196101AqT c2196101AqT = (C2196101AqT) obj2;
        C2196141AqX c2196141AqX = C2196141AqX.LIZ;
        boolean z = aLambdaS12S1310000_46.z4;
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS12S1310000_46.l2;
        C2193231Alq c2193231Alq = (C2193231Alq) aLambdaS12S1310000_46.l1;
        C2196381Aqv c2196381Aqv = (C2196381Aqv) aLambdaS12S1310000_46.l3;
        String str = aLambdaS12S1310000_46.s0;
        if (str == null) {
            str = "";
        }
        C2196141AqX.LIZ(c2196141AqX, z, guideUseLunaScene, c2193231Alq, c2196381Aqv, str, zBooleanValue, c2196101AqT, 32);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1310000_46(boolean z, GuideUseLunaScene guideUseLunaScene, C2193231Alq c2193231Alq, C2196381Aqv c2196381Aqv, String str, int i) {
        super(2);
        this.$t = i;
        this.z4 = z;
        this.l2 = guideUseLunaScene;
        this.l1 = c2193231Alq;
        this.l3 = c2196381Aqv;
        this.s0 = str;
    }
}
