package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import X.C0EWA;
import X.C0EWV;
import X.C0EWZ;
import X.C0EX4;
import X.C0EX7;
import X.C0EX9;
import X.C0EXA;
import X.C0EXB;
import X.C0EXH;
import X.C0EXK;
import X.C0EXP;
import X.C0EXX;
import X.C370050EWa;
import X.C370110EWg;
import X.C370160EWl;
import X.C370280EWx;
import X.C370300EWz;
import X.C370310EXa;
import X.C370320EXb;
import Y.AObjectS276S0000000_8;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math.OpIncrementKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class ExpressionInterpreterImpl {
    public final String LIZ;
    public final C0EX9 LIZIZ;
    public int LIZJ;
    public char LIZLLL;

    public final void LIZLLL() {
        char cCharAt;
        int i = this.LIZJ + 1;
        this.LIZJ = i;
        if (i < this.LIZ.length()) {
            cCharAt = this.LIZ.charAt(this.LIZJ);
        } else {
            cCharAt = ' ';
        }
        this.LIZLLL = cCharAt;
    }

    public final void LJIILLIIL() {
        while (true) {
            char c = this.LIZLLL;
            if ((c == ' ' || c == '\n') && this.LIZJ < this.LIZ.length()) {
                LIZLLL();
            } else {
                return;
            }
        }
    }

    public final C0EWV LJIILL() {
        if (LIZ('(')) {
            C0EWV c0ewvLJIIJ = LJIIJ(C370110EWg.LIZ, null);
            if (LIZ(')')) {
                return c0ewvLJIIJ;
            }
            "Missing closing ')' in loop condition".toString();
            throw new IllegalStateException("Missing closing ')' in loop condition");
        }
        "Missing while loop condition".toString();
        throw new IllegalStateException("Missing while loop condition");
    }

    public final C0EXK LIZJ() {
        C0EWA c0ewa;
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        this.LIZJ = -1;
        this.LIZLLL = ' ';
        LIZLLL();
        C0EWV c0ewvLJI = null;
        while (true) {
            if (!LIZ(';')) {
                if (this.LIZJ >= this.LIZ.length()) {
                    break;
                }
                if (c0ewvLJI instanceof C0EWA) {
                    c0ewa = (C0EWA) c0ewvLJI;
                } else {
                    c0ewa = C370110EWg.LIZ;
                }
                c0ewvLJI = LJI(c0ewa);
                listCreateListBuilder.add(c0ewvLJI);
                if (this.LIZJ >= this.LIZ.length()) {
                    break;
                }
            }
        }
        if (this.LIZJ <= this.LIZ.length()) {
            C0EXK c0exk = new C0EXK(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), false);
            this.LIZJ = -1;
            this.LIZLLL = ' ';
            return c0exk;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected Lottie expression ");
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final boolean LIZ(char c) {
        while (true) {
            char c2 = this.LIZLLL;
            if ((c2 != ' ' && c2 != '\n') || this.LIZJ >= this.LIZ.length()) {
                break;
            }
            LIZLLL();
        }
        if (this.LIZLLL != c) {
            return false;
        }
        LIZLLL();
        return true;
    }

    public final boolean LJ(Function1<? super Character, Boolean> function1) {
        for (int i = this.LIZJ; i < this.LIZ.length(); i++) {
            if (function1.invoke(Character.valueOf(this.LIZ.charAt(i))).booleanValue()) {
                return true;
            }
            char cCharAt = this.LIZ.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n') {
                break;
            }
        }
        return false;
    }

    public final boolean LJFF(String str) {
        int i = this.LIZJ;
        char c = this.LIZLLL;
        if (str.length() == 0) {
            return true;
        }
        if (!LIZ(str.charAt(0))) {
            return false;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) this.LIZ, str, this.LIZJ - 1, false, 4, (Object) null) == this.LIZJ - 1) {
            this.LIZJ = i;
            this.LIZLLL = c;
            return true;
        }
        this.LIZJ = i;
        this.LIZLLL = c;
        return false;
    }

    public final boolean LIZIZ(String str) {
        int i = this.LIZJ;
        char c = this.LIZLLL;
        if (str.length() == 0) {
            return true;
        }
        if (!LIZ(str.charAt(0))) {
            return false;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) this.LIZ, str, this.LIZJ - 1, false, 4, (Object) null);
        int i2 = this.LIZJ;
        if (iIndexOf$default == i2 - 1) {
            int length = i2 + (str.length() - 1);
            this.LIZJ = length;
            String str2 = this.LIZ;
            this.LIZLLL = str2.charAt(RangesKt___RangesKt.coerceIn(length, (ClosedRange<Integer>) StringsKt__StringsKt.getIndices(str2)));
            return true;
        }
        this.LIZJ = i;
        this.LIZLLL = c;
        return false;
    }

    public final List<C0EWV> LJIILIIL(String str) {
        if (!LJ(new ExpressionInterpreterImpl$parseFunctionArgs$1('('))) {
            return null;
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (LIZ('(') && !LIZ(')')) {
            do {
                listCreateListBuilder.add(LJI(C370110EWg.LIZ));
            } while (LIZ(','));
            if (!LIZ(')')) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Bad expression:Missing ')' after argument to ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    public final C0EWV LJIILJJIL(C0EWV c0ewv) {
        C0EWV c370300EWz;
        C0EWV a = LJIIJJI(c0ewv);
        while (true) {
            LJIILLIIL();
            if (!LJFF("*=") && LIZ('*')) {
                C0EWV b = LJIIJJI(C370110EWg.LIZ);
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                c370300EWz = new C0EWZ(a, b);
            } else if (!LJFF("/=") && LIZ('/')) {
                C0EWV b2 = LJIIJJI(C370110EWg.LIZ);
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b2, "b");
                c370300EWz = new C370280EWx(a, b2);
            } else {
                if (LJFF("%=") || !LIZ('%')) {
                    break;
                }
                C0EWV b3 = LJIIJJI(C370110EWg.LIZ);
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b3, "b");
                c370300EWz = new C370300EWz(a, b3);
            }
            a = c370300EWz;
        }
        return a;
    }

    public final C0EWV LJI(C0EWA c0ewa) {
        C0EWV c0ewvLJIIJ = LJIIJ(c0ewa, null);
        while (true) {
            LJIILLIIL();
            if (LIZIZ("+=")) {
                c0ewvLJIIJ = LJII(c0ewvLJIIJ, ExpressionInterpreterImpl$parseAssignment$1.INSTANCE);
            } else if (LIZIZ("-=")) {
                c0ewvLJIIJ = LJII(c0ewvLJIIJ, ExpressionInterpreterImpl$parseAssignment$2.INSTANCE);
            } else if (LIZIZ("*=")) {
                c0ewvLJIIJ = LJII(c0ewvLJIIJ, ExpressionInterpreterImpl$parseAssignment$3.INSTANCE);
            } else if (LIZIZ("/=")) {
                c0ewvLJIIJ = LJII(c0ewvLJIIJ, ExpressionInterpreterImpl$parseAssignment$4.INSTANCE);
            } else if (LIZIZ("%=")) {
                c0ewvLJIIJ = LJII(c0ewvLJIIJ, ExpressionInterpreterImpl$parseAssignment$5.INSTANCE);
            } else if (LIZ('=')) {
                c0ewvLJIIJ = LJII(c0ewvLJIIJ, null);
            } else if (OpIncrementKt.LIZLLL(c0ewvLJIIJ) && LIZIZ("++")) {
                c0ewvLJIIJ = OpIncrementKt.LIZJ(c0ewvLJIIJ);
            } else {
                if (!OpIncrementKt.LIZLLL(c0ewvLJIIJ) || !LIZIZ("--")) {
                    break;
                }
                c0ewvLJIIJ = OpIncrementKt.LIZ(c0ewvLJIIJ);
            }
        }
        return c0ewvLJIIJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0375, code lost:
    
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("Invalid number at pos ");
        r0.append(r5);
        r1 = com.bytedance.memoryx.StringBuilderCache.release(r0);
        r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x038b, code lost:
    
        throw new java.lang.IllegalStateException(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x038c, code lost:
    
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("Invalid number at pos ");
        r0.append(r5);
        r1 = com.bytedance.memoryx.StringBuilderCache.release(r0);
        r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03a2, code lost:
    
        throw new java.lang.IllegalStateException(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03a3, code lost:
    
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("Invalid number at pos ");
        r0.append(r5);
        r1 = com.bytedance.memoryx.StringBuilderCache.release(r0);
        r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03b9, code lost:
    
        throw new java.lang.IllegalStateException(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0EWV LJIIJJI(X.C0EWV r16) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.animation.expressions.ExpressionInterpreterImpl.LJIIJJI(X.0EWV):X.0EWV");
    }

    public ExpressionInterpreterImpl(String expr, C0EXH context) {
        Intrinsics.checkNotNullParameter(expr, "expr");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = expr;
        this.LIZIZ = context;
        this.LIZJ = -1;
        this.LIZLLL = ' ';
    }

    public final C0EWV LJII(C0EWV c0ewv, Function2<Object, Object, ? extends Object> function2) {
        if (c0ewv instanceof C0EXP) {
            C0EXP c0exp = (C0EXP) c0ewv;
            C0EWV c0ewv2 = c0exp.LIZ;
            if (c0ewv2 instanceof C0EX7) {
                C0EX7 c0ex7 = (C0EX7) c0ewv2;
                return new C0EXA(c0ex7.LIZ, c0ex7.LIZIZ, c0exp.LIZIZ, LJI(C370110EWg.LIZ), function2);
            }
        }
        if (c0ewv instanceof C0EX7) {
            C0EX7 c0ex72 = (C0EX7) c0ewv;
            return new C0EXB(c0ex72.LIZIZ, c0ex72.LIZ, LJI(C370110EWg.LIZ), function2);
        }
        "Invalid assignment".toString();
        throw new IllegalStateException("Invalid assignment");
    }

    public final C0EXK LJIIIIZZ(boolean z, boolean z2) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (!LIZ('{')) {
            if (!z2) {
                listCreateListBuilder.add(LJI(C370110EWg.LIZ));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected token at ");
                sb.append(this.LIZJ);
                sb.append(": block start was expected");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        } else {
            while (!LIZ('}') && this.LIZJ < this.LIZ.length()) {
                listCreateListBuilder.add(LJI(C370110EWg.LIZ));
                LIZ(';');
            }
        }
        return new C0EXK(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), z);
    }

    public final C0EWV LJIIJ(C0EWV c0ewv, LogicalContext logicalContext) {
        C0EWV c370050EWa;
        final C0EWV a = LJIILJJIL(c0ewv);
        while (true) {
            LJIILLIIL();
            LogicalContext logicalContext2 = LogicalContext.Compare;
            if (logicalContext != logicalContext2 && LIZIZ("&&")) {
                final C0EWV a2 = LJIIJ(C370110EWg.LIZ, LogicalContext.And);
                final ExpressionInterpreterImpl$parseExpressionOp$1 op = ExpressionInterpreterImpl$parseExpressionOp$1.INSTANCE;
                Intrinsics.checkNotNullParameter(a2, "a");
                Intrinsics.checkNotNullParameter(a, "b");
                Intrinsics.checkNotNullParameter(op, "op");
                c370050EWa = new C0EWV() { // from class: X.0EXT
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Function2 function2 = op;
                        C0EWV c0ewv2 = a2;
                        C0EWV c0ewv3 = a;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        return function2.invoke(Boolean.valueOf(!C0EXZ.LIZ(c0ewv2.LIZ(property, context, state))), Boolean.valueOf(!C0EXZ.LIZ(c0ewv3.LIZ(property, context, state))));
                    }
                };
            } else if (logicalContext == null && LIZIZ("||")) {
                final C0EWV a3 = LJIIJ(C370110EWg.LIZ, LogicalContext.Or);
                final ExpressionInterpreterImpl$parseExpressionOp$2 op2 = ExpressionInterpreterImpl$parseExpressionOp$2.INSTANCE;
                Intrinsics.checkNotNullParameter(a3, "a");
                Intrinsics.checkNotNullParameter(a, "b");
                Intrinsics.checkNotNullParameter(op2, "op");
                c370050EWa = new C0EWV() { // from class: X.0EXT
                    @Override // X.C0EWV
                    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                        Function2 function2 = op2;
                        C0EWV c0ewv2 = a3;
                        C0EWV c0ewv3 = a;
                        Intrinsics.checkNotNullParameter(property, "property");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(state, "state");
                        return function2.invoke(Boolean.valueOf(!C0EXZ.LIZ(c0ewv2.LIZ(property, context, state))), Boolean.valueOf(!C0EXZ.LIZ(c0ewv3.LIZ(property, context, state))));
                    }
                };
            } else if (LIZIZ("<=")) {
                a = C0EXX.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), new AObjectS276S0000000_8(1));
            } else if (LIZIZ("<")) {
                a = C0EXX.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), C0EXX.LIZIZ);
            } else if (LIZIZ(">=")) {
                a = C0EXX.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), new AObjectS276S0000000_8(2));
            } else if (LIZIZ(">")) {
                a = C0EXX.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), C0EXX.LIZ);
            } else if (LIZIZ("===")) {
                a = C370310EXa.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), true);
            } else if (LIZIZ("==")) {
                a = C370310EXa.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), false);
            } else if (LIZIZ("!==")) {
                C370320EXb condition = C370310EXa.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), false);
                Intrinsics.checkNotNullParameter(condition, "condition");
                a = new C0EX4(condition);
            } else if (LIZIZ("!=")) {
                C370320EXb condition2 = C370310EXa.LIZ(a, LJIIJ(C370110EWg.LIZ, logicalContext2), true);
                Intrinsics.checkNotNullParameter(condition2, "condition");
                a = new C0EX4(condition2);
            } else if (!LJFF("++") && !LJFF("+=") && LIZ('+')) {
                C0EWV b = LJIILJJIL(C370110EWg.LIZ);
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                c370050EWa = new C370160EWl(a, b);
            } else {
                if (LJFF("--") || LJFF("-=") || !LIZ('-')) {
                    break;
                }
                C0EWV b2 = LJIILJJIL(C370110EWg.LIZ);
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b2, "b");
                c370050EWa = new C370050EWa(a, b2);
            }
            a = c370050EWa;
        }
        return a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0EWV LJIIL(final X.C0EWV r13, final java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.animation.expressions.ExpressionInterpreterImpl.LJIIL(X.0EWV, java.lang.String):X.0EWV");
    }
}
