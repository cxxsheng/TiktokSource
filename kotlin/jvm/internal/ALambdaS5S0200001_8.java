package kotlin.jvm.internal;

import X.C0F5S;
import X.C373170EdM;
import X.C373210EdQ;
import X.C386430Eyk;
import X.InterfaceC371550Eak;
import X.InterfaceC384950EwM;
import X.InterfaceC385220Ewn;
import X.InterfaceC386100EyD;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public class ALambdaS5S0200001_8 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S0200001_8 aLambdaS5S0200001_8, Object obj) {
        InterfaceC384950EwM LazyRow = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List list = (List) aLambdaS5S0200001_8.l0;
        final float f = aLambdaS5S0200001_8.f2;
        final SkyLightPasterViewModel skyLightPasterViewModel = (SkyLightPasterViewModel) aLambdaS5S0200001_8.l1;
        LazyRow.LIZIZ(list.size(), null, new ALambdaS885S0100000_1(list, (List<Long>) 38), new ComposableLambdaImpl(-1091073711, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.live.ug.livetab.skylight.paster.ui.SkyLightPasterComponentKt$SkyLightPasterComponent$3$1$1$1$invoke$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.InterfaceC385220Ewn r12, java.lang.Integer r13, X.C0F5S r14, java.lang.Integer r15) {
                /*
                    r11 = this;
                    r9 = r14
                    X.0Ewn r12 = (X.InterfaceC385220Ewn) r12
                    java.lang.Number r13 = (java.lang.Number) r13
                    int r5 = r13.intValue()
                    X.0F5S r9 = (X.C0F5S) r9
                    java.lang.Number r15 = (java.lang.Number) r15
                    int r1 = r15.intValue()
                    r0 = r1 & 14
                    if (r0 != 0) goto La1
                    boolean r0 = r9.LJIIJJI(r12)
                    if (r0 == 0) goto L9e
                    r2 = 4
                L1c:
                    r2 = r2 | r1
                L1d:
                    r0 = r1 & 112(0x70, float:1.57E-43)
                    if (r0 != 0) goto L2a
                    boolean r0 = r9.LJJIIJ(r5)
                    if (r0 == 0) goto L9b
                    r0 = 32
                L29:
                    r2 = r2 | r0
                L2a:
                    r1 = r2 & 731(0x2db, float:1.024E-42)
                    r0 = 146(0x92, float:2.05E-43)
                    if (r1 != r0) goto L3c
                    boolean r0 = r9.LJIIZILJ()
                    if (r0 == 0) goto L3c
                    r9.LJIJ()
                L39:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L3c:
                    java.util.List r0 = r2
                    java.lang.Object r6 = r0.get(r5)
                    r0 = r2 & 14
                    r4 = r2 & 112(0x70, float:1.57E-43)
                    r4 = r4 | r0
                    com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData r6 = (com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData) r6
                    r0 = -577043715(0xffffffffdd9b02fd, float:-1.39622103E18)
                    r9.LJIILJJIL(r0)
                    X.0Ezx r1 = X.InterfaceC387190Ezy.LIZ
                    float r0 = r3
                    X.0Ezy r0 = X.C0F3W.LJIIIZ(r1, r0)
                    X.0Ezy r3 = X.C0F3W.LIZIZ(r0)
                    r0 = -572801140(0xffffffffdddbbf8c, float:-1.97931609E18)
                    r9.LJIILJJIL(r0)
                    com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel r0 = r4
                    boolean r0 = r9.LIZLLL(r0)
                    java.lang.Object r2 = r9.LJII()
                    if (r0 != 0) goto L76
                    X.0F5X r0 = X.C0F5S.LIZ
                    r0.getClass()
                    X.0F5Y r0 = X.C0F5X.LIZIZ
                    if (r2 != r0) goto L82
                L76:
                    kotlin.jvm.internal.ALambdaS892S0100000_8 r2 = new kotlin.jvm.internal.ALambdaS892S0100000_8
                    com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel r1 = r4
                    r0 = 113(0x71, float:1.58E-43)
                    r2.<init>(r1, r0)
                    r9.LJIILIIL(r2)
                L82:
                    kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                    r9.LJJIJIIJI()
                    X.0Ezy r7 = X.C386970Ezc.LIZ(r3, r2)
                    com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel r8 = r4
                    int r0 = r4 >> 3
                    r10 = r0 & 14
                    r0 = r0 & 112(0x70, float:1.57E-43)
                    r10 = r10 | r0
                    com.bytedance.kmp.live.ug.livetab.skylight.paster.ui.SkyLightPasterComponentKt.LIZ(r5, r6, r7, r8, r9, r10)
                    r9.LJJIJIIJI()
                    goto L39
                L9b:
                    r0 = 16
                    goto L29
                L9e:
                    r2 = 2
                    goto L1c
                La1:
                    r2 = r1
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.paster.ui.SkyLightPasterComponentKt$SkyLightPasterComponent$3$1$1$1$invoke$$inlined$itemsIndexed$default$3.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0200001_8 aLambdaS5S0200001_8, Object obj) {
        C386430Eyk c386430Eyk = (C386430Eyk) obj;
        float f = aLambdaS5S0200001_8.f2;
        float fCoerceAtLeast = 0.0f;
        if (f > 0.0f) {
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(((Number) c386430Eyk.LIZIZ()).floatValue(), aLambdaS5S0200001_8.f2);
        } else if (f < 0.0f) {
            fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((Number) c386430Eyk.LIZIZ()).floatValue(), aLambdaS5S0200001_8.f2);
        }
        float f2 = fCoerceAtLeast - ((Ref.FloatRef) aLambdaS5S0200001_8.l1).element;
        if (f2 != ((InterfaceC371550Eak) aLambdaS5S0200001_8.l0).LIZ(f2) || fCoerceAtLeast != ((Number) c386430Eyk.LIZIZ()).floatValue()) {
            c386430Eyk.LIZ();
        }
        ((Ref.FloatRef) aLambdaS5S0200001_8.l1).element += f2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0200001_8 aLambdaS5S0200001_8, Object obj) {
        long jRoundToLong;
        long jLongValue = ((Number) obj).longValue();
        C373170EdM c373170EdM = (C373170EdM) aLambdaS5S0200001_8.l1;
        if (c373170EdM.LIZIZ == Long.MIN_VALUE) {
            c373170EdM.LIZIZ = jLongValue;
        }
        C373210EdQ c373210EdQ = new C373210EdQ(c373170EdM.LJ);
        float f = aLambdaS5S0200001_8.f2;
        if (f == 0.0f) {
            C373170EdM c373170EdM2 = (C373170EdM) aLambdaS5S0200001_8.l1;
            jRoundToLong = c373170EdM2.LIZ.LIZ(new C373210EdQ(c373170EdM2.LJ), C373170EdM.LJFF, ((C373170EdM) aLambdaS5S0200001_8.l1).LIZJ);
        } else {
            jRoundToLong = MathKt__MathJVMKt.roundToLong((jLongValue - ((C373170EdM) aLambdaS5S0200001_8.l1).LIZIZ) / f);
        }
        C373170EdM c373170EdM3 = (C373170EdM) aLambdaS5S0200001_8.l1;
        InterfaceC386100EyD<C373210EdQ> interfaceC386100EyD = c373170EdM3.LIZ;
        C373210EdQ c373210EdQ2 = C373170EdM.LJFF;
        float f2 = ((C373210EdQ) interfaceC386100EyD.LJFF(jRoundToLong, c373210EdQ, c373210EdQ2, c373170EdM3.LIZJ)).LIZ;
        C373170EdM c373170EdM4 = (C373170EdM) aLambdaS5S0200001_8.l1;
        c373170EdM4.LIZJ = (C373210EdQ) c373170EdM4.LIZ.LIZLLL(jRoundToLong, c373210EdQ, c373210EdQ2, c373170EdM4.LIZJ);
        C373170EdM c373170EdM5 = (C373170EdM) aLambdaS5S0200001_8.l1;
        c373170EdM5.LIZIZ = jLongValue;
        float f3 = c373170EdM5.LJ - f2;
        c373170EdM5.LJ = f2;
        ((Function1) aLambdaS5S0200001_8.l0).invoke(Float.valueOf(f3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0200001_8(List list, List<LiveTabPasterData> list2, float f, SkyLightPasterViewModel skyLightPasterViewModel) {
        super(1);
        this.$t = skyLightPasterViewModel;
        this.l0 = list;
        this.f2 = list2;
        this.l1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0200001_8(C373170EdM c373170EdM, C373170EdM c373170EdM2, float f, Function1<? super Float, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c373170EdM;
        this.f2 = c373170EdM2;
        this.l0 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0200001_8(float f, Ref.FloatRef floatRef, InterfaceC371550Eak interfaceC371550Eak, int i) {
        super(1);
        this.$t = i;
        this.f2 = f;
        this.l1 = floatRef;
        this.l0 = interfaceC371550Eak;
    }
}
