package kotlin.jvm.internal;

import X.C12M5;
import X.C271280AdP;
import com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel;
import com.bytedance.android.live.ktv.common.model.api.GetTabListResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes51.dex */
public class ALambdaS0S2302400_5 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public int i6;
    public long j10;
    public long j7;
    public long j8;
    public long j9;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2302400_5 aLambdaS0S2302400_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((CommonOrderSongViewModel) aLambdaS0S2302400_5.l4).Zk1((GetTabListResponse) response.LIZJ, aLambdaS0S2302400_5.i5, aLambdaS0S2302400_5.s0, aLambdaS0S2302400_5.i6, (Function1) aLambdaS0S2302400_5.l3, (C271280AdP) aLambdaS0S2302400_5.l2, aLambdaS0S2302400_5.j9, aLambdaS0S2302400_5.j8, aLambdaS0S2302400_5.j7, aLambdaS0S2302400_5.j10, aLambdaS0S2302400_5.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2302400_5 aLambdaS0S2302400_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((CommonOrderSongViewModel) aLambdaS0S2302400_5.l4).Zk1((GetTabListResponse) response.LIZJ, aLambdaS0S2302400_5.i5, aLambdaS0S2302400_5.s0, aLambdaS0S2302400_5.i6, (Function1) aLambdaS0S2302400_5.l3, (C271280AdP) aLambdaS0S2302400_5.l2, aLambdaS0S2302400_5.j9, aLambdaS0S2302400_5.j8, aLambdaS0S2302400_5.j7, aLambdaS0S2302400_5.j10, aLambdaS0S2302400_5.s1);
        ((CommonOrderSongViewModel) aLambdaS0S2302400_5.l4).bl1(aLambdaS0S2302400_5.i6, aLambdaS0S2302400_5.i5, (GetTabListResponse) response.LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:70)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:116)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0013: IPUT (r11 I:long), (r0 I:kotlin.jvm.internal.ALambdaS0S2302400_5) (LINE:201588755) kotlin.jvm.internal.ALambdaS0S2302400_5.j8 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0015: IPUT (r13 I:long), (r0 I:kotlin.jvm.internal.ALambdaS0S2302400_5) (LINE:201588757) kotlin.jvm.internal.ALambdaS0S2302400_5.j7 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0017: IPUT (r15 I:long), (r0 I:kotlin.jvm.internal.ALambdaS0S2302400_5) (LINE:201588759) kotlin.jvm.internal.ALambdaS0S2302400_5.j10 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0019: MOVE (r1 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]) (LINE:201588761), block:B:2:0x0000 */
    public ALambdaS0S2302400_5(CommonOrderSongViewModel commonOrderSongViewModel, CommonOrderSongViewModel commonOrderSongViewModel2, int i, String str, int i2, Function1<? super Boolean, Unit> function1, C271280AdP c271280AdP, long j, long j2, long j3, long j4, String str2) {
        long j5;
        long j6;
        long j7;
        String str3;
        super(1);
        this.$t = str2;
        this.l4 = commonOrderSongViewModel;
        this.i5 = commonOrderSongViewModel2;
        this.s0 = i;
        this.i6 = str;
        this.l3 = i2;
        this.l2 = function1;
        this.j9 = c271280AdP;
        this.j8 = j5;
        this.j7 = j6;
        this.j10 = j7;
        this.s1 = str3;
    }
}
