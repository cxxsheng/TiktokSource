package kotlin.jvm.internal;

import X.C19634311l4;
import X.C19634411l5;
import X.C19634611l7;
import X.C19661411pR;
import X.InterfaceC19618211iT;
import X.InterfaceC19626311jm;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class ALambdaS452S0000000_39 extends Lambda implements Function2 {
    public final int $t;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS452S0000000_39(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS452S0000000_39 aLambdaS452S0000000_39, Object obj, Object obj2) {
        InterfaceC19626311jm interfaceC19626311jm = (InterfaceC19626311jm) obj;
        if (Reflection.getOrCreateKotlinClass(C19634611l7.class).isInstance((InterfaceC19618211iT) obj2)) {
            return C19661411pR.LIZJ((C19661411pR) interfaceC19626311jm, true, 0, null, null, 14);
        }
        return interfaceC19626311jm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS452S0000000_39 aLambdaS452S0000000_39, Object obj, Object obj2) {
        InterfaceC19626311jm interfaceC19626311jm = (InterfaceC19626311jm) obj;
        InterfaceC19618211iT interfaceC19618211iT = (InterfaceC19618211iT) obj2;
        if (Reflection.getOrCreateKotlinClass(C19634411l5.class).isInstance(interfaceC19618211iT)) {
            C19634411l5 c19634411l5 = (C19634411l5) interfaceC19618211iT;
            return C19661411pR.LIZJ((C19661411pR) interfaceC19626311jm, false, c19634411l5.LIZ, c19634411l5.LIZIZ, null, 8);
        }
        return interfaceC19626311jm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS452S0000000_39 aLambdaS452S0000000_39, Object obj, Object obj2) {
        InterfaceC19626311jm interfaceC19626311jm = (InterfaceC19626311jm) obj;
        InterfaceC19618211iT interfaceC19618211iT = (InterfaceC19618211iT) obj2;
        if (Reflection.getOrCreateKotlinClass(C19634311l4.class).isInstance(interfaceC19618211iT)) {
            return C19661411pR.LIZJ((C19661411pR) interfaceC19626311jm, false, CameraPositionSearchWaitTime.DEFAULT, null, ((C19634311l4) interfaceC19618211iT).LIZ, 4);
        }
        return interfaceC19626311jm;
    }
}
