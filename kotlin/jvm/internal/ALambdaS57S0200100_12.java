package kotlin.jvm.internal;

import X.C0K3V;
import X.C0KVG;
import X.C539340Kyn;
import X.InterfaceC528970Ki4;
import X.InterfaceC533310Kp4;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseEditComponent;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS4S0110001_12;
import kotlin.jvm.internal.ALambdaS57S0200100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes5.dex */
public class ALambdaS57S0200100_12 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0200100_12 aLambdaS57S0200100_12) {
        ((InterfaceC528970Ki4) aLambdaS57S0200100_12.l1).LIZ(((C0K3V) aLambdaS57S0200100_12.l0).LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S0200100_12 aLambdaS57S0200100_12) {
        IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = (IMRecognizeSenseEditComponent) aLambdaS57S0200100_12.l1;
        MapModeKtxKt.runOnUiThread(iMRecognizeSenseEditComponent, aLambdaS57S0200100_12.j2, new ALambdaS537S0200000_12(iMRecognizeSenseEditComponent, (C539340Kyn) aLambdaS57S0200100_12.l0, 88));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0L9m] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0200100_12 aLambdaS57S0200100_12) {
        final IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent = (IMRecognizeSenseEditComponent) aLambdaS57S0200100_12.l1;
        final long j = aLambdaS57S0200100_12.j2;
        ?? r4 = new InterfaceC533310Kp4() { // from class: X.0L9m
            @Override // X.InterfaceC533310Kp4
            public final void onFail() {
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2 = iMRecognizeSenseEditComponent;
                KProperty<Object>[] kPropertyArr = IMRecognizeSenseEditComponent.v;
                iMRecognizeSenseEditComponent2.getClass();
                iMRecognizeSenseEditComponent2.A0(new ALambdaS4S0110001_12(iMRecognizeSenseEditComponent2, false, 0.0f, 1));
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent3 = iMRecognizeSenseEditComponent;
                String editFaceRecognizeFail = iMRecognizeSenseEditComponent3.t0().getEditFaceRecognizeFail();
                if (editFaceRecognizeFail == null) {
                    editFaceRecognizeFail = "";
                }
                iMRecognizeSenseEditComponent3.A0(new ALambdaS57S0200100_12(iMRecognizeSenseEditComponent3, 100L, new C539340Kyn(false, 1, editFaceRecognizeFail), 2));
                IMRecognizeSenseLogger.LJFF("upload_image", "after_shoot", "fail", null, null, null, Long.valueOf(System.currentTimeMillis() - j), 56);
            }

            @Override // X.InterfaceC533310Kp4
            public final void LIZ(C0KVG data) {
                Intrinsics.checkNotNullParameter(data, "data");
                IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2 = iMRecognizeSenseEditComponent;
                iMRecognizeSenseEditComponent2.n = data;
                if (iMRecognizeSenseEditComponent2.s) {
                    return;
                }
                iMRecognizeSenseEditComponent2.z0(data);
                IMRecognizeSenseLogger.LJFF("upload_image", "after_shoot", "success", null, null, null, Long.valueOf(System.currentTimeMillis() - j), 56);
            }
        };
        IMRecognizeSenseLogger.LIZIZ("generateQuestion start");
        IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2 = (IMRecognizeSenseEditComponent) aLambdaS57S0200100_12.l1;
        C0KVG c0kvg = iMRecognizeSenseEditComponent2.n;
        if (c0kvg != null && c0kvg.LJ != null && c0kvg != null && c0kvg.LJFF != null && c0kvg != null && c0kvg.LJI != null && c0kvg != null && c0kvg.LJII != null) {
            IMRecognizeSenseLogger.LIZIZ("generateQuestion has upload data");
            IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent3 = (IMRecognizeSenseEditComponent) aLambdaS57S0200100_12.l1;
            C0KVG c0kvg2 = iMRecognizeSenseEditComponent3.n;
            Intrinsics.checkNotNull(c0kvg2);
            iMRecognizeSenseEditComponent3.z0(c0kvg2);
        } else {
            iMRecognizeSenseEditComponent2.n = null;
            IMProxy.get().getMessageService().LJII((List) aLambdaS57S0200100_12.l0, r4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0200100_12(InterfaceC528970Ki4 interfaceC528970Ki4, C0K3V c0k3v, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC528970Ki4;
        this.l0 = c0k3v;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0200100_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, long j, C539340Kyn c539340Kyn, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMRecognizeSenseEditComponent;
        this.j2 = j;
        this.l0 = c539340Kyn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS57S0200100_12) (LINE:67371008) kotlin.jvm.internal.ALambdaS57S0200100_12.$t int, block:B:2:0x0000 */
    public ALambdaS57S0200100_12(IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent, IMRecognizeSenseEditComponent iMRecognizeSenseEditComponent2, List<String> list, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = iMRecognizeSenseEditComponent;
        this.l0 = iMRecognizeSenseEditComponent2;
        this.j2 = list;
    }
}
