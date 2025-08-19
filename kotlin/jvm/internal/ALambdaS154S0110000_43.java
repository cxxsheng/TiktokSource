package kotlin.jvm.internal;

import X.C17IL;
import X.C17IO;
import X.C21044317Gs;
import X.C21047817Ib;
import X.InterfaceC21044417Gt;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkAnchorMicDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS154S0110000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS154S0110000_43 aLambdaS154S0110000_43) {
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null) {
            interfaceC21044417GtLIZ.r8(((MediaMultiLinkAnchorMicDialog) aLambdaS154S0110000_43.l0).getUid(), !aLambdaS154S0110000_43.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS154S0110000_43 aLambdaS154S0110000_43) {
        if (C21047817Ib.LJ() && C21047817Ib.LJI() == 4) {
            C17IO.Z3.getClass();
            C17IO c17ioLIZ = C17IL.LIZ();
            if (c17ioLIZ != null) {
                c17ioLIZ.LLLLII(((MediaMultiLinkAnchorMicDialog) aLambdaS154S0110000_43.l0).getUid(), true ^ aLambdaS154S0110000_43.z1);
            }
            ((MediaMultiLinkAnchorMicDialog) aLambdaS154S0110000_43.l0).dismiss();
        } else {
            ((MediaMultiLinkAnchorMicDialog) aLambdaS154S0110000_43.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS154S0110000_43 aLambdaS154S0110000_43) {
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null) {
            interfaceC21044417GtLIZ.r8(((MediaMultiLinkAnchorMicDialog) aLambdaS154S0110000_43.l0).getUid(), !aLambdaS154S0110000_43.z1);
        }
        ((MediaMultiLinkAnchorMicDialog) aLambdaS154S0110000_43.l0).dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0110000_43(MediaMultiLinkAnchorMicDialog mediaMultiLinkAnchorMicDialog, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaMultiLinkAnchorMicDialog;
        this.z1 = z;
    }
}
