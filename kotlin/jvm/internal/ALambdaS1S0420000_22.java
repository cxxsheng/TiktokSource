package kotlin.jvm.internal;

import O.O;
import X.C911390ZiQ;
import X.C911460ZiX;
import X.C912190Zji;
import X.C912200Zjj;
import X.C947630aes;
import X.C947890afI;
import X.C947920afL;
import X.C948290afw;
import X.C948920agx;
import X.C949210ahQ;
import X.InterfaceC500170Jci;
import X.InterfaceC949680aiB;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.relax.relaxframework.ModifierValue_Color;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxTextImpl;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS1S0420000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0420000_22 aLambdaS1S0420000_22) {
        int iIntValue;
        CoreStrategy.MainThreadTaskResultCallback mainThreadTaskResultCallback = (CoreStrategy.MainThreadTaskResultCallback) aLambdaS1S0420000_22.l3;
        boolean z = aLambdaS1S0420000_22.z5;
        C912200Zjj error = (C912200Zjj) aLambdaS1S0420000_22.l0;
        C912190Zji outputData = (C912190Zji) aLambdaS1S0420000_22.l1;
        AlgorithmPackageInfo packageInfo = (AlgorithmPackageInfo) aLambdaS1S0420000_22.l2;
        boolean z2 = aLambdaS1S0420000_22.z4;
        C911460ZiX c911460ZiX = (C911460ZiX) mainThreadTaskResultCallback;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(outputData, "outputData");
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        CoreStrategy<T, R> coreStrategy = c911460ZiX.LIZ;
        coreStrategy.LIZIZ = packageInfo;
        int iIntValue2 = -999;
        if (!z) {
            Integer num = error.LIZ;
            if (num != null) {
                iIntValue2 = num.intValue();
            }
            coreStrategy.LIZ(iIntValue2, packageInfo, z2);
            CoreStrategy<T, R> coreStrategy2 = c911460ZiX.LIZ;
            coreStrategy2.LIZJ(error, coreStrategy2.LIZ, outputData.LIZ);
        } else {
            JSONObject jSONObject = outputData.LIZ;
            if (jSONObject != null) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.alg2.co.CoreStrategy$inferTaskCallback$1", "onInferResult", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z3 = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZ(O.C("AiService-", coreStrategy.name()), "task parseResponse failed");
                }
                if (coreStrategy.LJ(jSONObject)) {
                    coreStrategy.LIZ(0, packageInfo, z2);
                    coreStrategy.LIZLLL(coreStrategy.LIZ, outputData.LIZ, z2);
                } else {
                    Integer num2 = error.LIZ;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -999;
                    }
                    coreStrategy.LIZ(iIntValue, packageInfo, z2);
                    coreStrategy.LIZJ(error, coreStrategy.LIZ, outputData.LIZ);
                }
            } else {
                CoreStrategy<T, R> coreStrategy3 = c911460ZiX.LIZ;
                Integer num3 = error.LIZ;
                if (num3 != null && (iIntValue2 = num3.intValue()) == 0) {
                    iIntValue2 = -998;
                }
                coreStrategy3.LIZ(iIntValue2, packageInfo, z2);
                coreStrategy3.LIZJ(error, coreStrategy3.LIZ, outputData.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0420000_22 aLambdaS1S0420000_22) {
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI;
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS42S0310000_22((Function0) aLambdaS1S0420000_22.l0, (Function0<Boolean>) aLambdaS1S0420000_22.l1, (Function0<String>) aLambdaS1S0420000_22.z4, (boolean) aLambdaS1S0420000_22.l2, (C947630aes) 7));
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJ((C948290afw) RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS1S0420000_22.l0, (Function0<Boolean>) MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)).invoke());
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZJ(ModifierValue_Color.White);
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(13));
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(c947920afL, c947890afI);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        ArrayList[] arrayListArr = new ArrayList[1];
        if (aLambdaS1S0420000_22.z5) {
            arrayListLJIIJJI = ((C947630aes) aLambdaS1S0420000_22.l2).LIZLLL;
            Intrinsics.checkNotNull(arrayListLJIIJJI);
        } else {
            arrayListLJIIJJI = C948920agx.LJIIJJI(new InterfaceC949680aiB[0]);
        }
        arrayListArr[0] = arrayListLJIIJJI;
        rxTextImplInvoke.LJIJI(C948920agx.LIZIZ(arrayListLJIIJJI2, arrayListArr));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS1S0420000_22.l3);
        ArrayList arrayListLJIIJJI3 = C948920agx.LJIIJJI(interfaceC500170JciLJIIL, rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S0420000_22(boolean z, boolean z2, C947630aes c947630aes, Function0<String> function0, Function0<Boolean> function02, Function0<String> function03, boolean z3) {
        super(0);
        this.$t = z3 ? 1 : 0;
        this.z5 = z;
        this.l2 = z2;
        this.l3 = c947630aes;
        this.l0 = function0;
        this.l1 = function02;
        this.z4 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0420000_22(CoreStrategy.MainThreadTaskResultCallback mainThreadTaskResultCallback, boolean z, C912200Zjj c912200Zjj, C912190Zji c912190Zji, AlgorithmPackageInfo algorithmPackageInfo, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l3 = mainThreadTaskResultCallback;
        this.z5 = z;
        this.l0 = c912200Zjj;
        this.l1 = c912190Zji;
        this.l2 = algorithmPackageInfo;
        this.z4 = z2;
    }
}
