package org.bouncycastle.math.ec.tools;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.TreeSet;
import org.bouncycastle.asn1.x9.ECNamedCurveTable;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.util.Integers;

/* loaded from: classes41.dex */
public class TraceOptimizer {
    public static final BigInteger ONE = BigInteger.valueOf(1);
    public static final SecureRandom R = new SecureRandom();

    public static int calculateTrace(ECFieldElement eCFieldElement) {
        int fieldSize = eCFieldElement.getFieldSize();
        int iNumberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(fieldSize);
        ECFieldElement eCFieldElementAdd = eCFieldElement;
        int i = 1;
        while (iNumberOfLeadingZeros > 0) {
            eCFieldElementAdd = eCFieldElementAdd.squarePow(i).add(eCFieldElementAdd);
            iNumberOfLeadingZeros--;
            i = fieldSize >>> iNumberOfLeadingZeros;
            if ((i & 1) != 0) {
                eCFieldElementAdd = eCFieldElementAdd.square().add(eCFieldElement);
            }
        }
        if (eCFieldElementAdd.isZero()) {
            return 0;
        }
        if (eCFieldElementAdd.isOne()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }

    public static ArrayList enumToList(Enumeration enumeration) {
        ArrayList arrayList = new ArrayList();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void implPrintNonZeroTraceBits(org.bouncycastle.asn1.x9.X9ECParameters r8) {
        /*
            org.bouncycastle.math.ec.ECCurve r8 = r8.getCurve()
            int r7 = r8.getFieldSize()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3 = 0
        Le:
            if (r3 >= r7) goto L52
            r0 = r3 & 1
            java.lang.String r2 = " "
            if (r0 != 0) goto L41
            if (r3 == 0) goto L41
            int r0 = r3 >>> 1
            java.lang.Integer r0 = org.bouncycastle.util.Integers.valueOf(r0)
            boolean r0 = r6.contains(r0)
            if (r0 == 0) goto L3e
        L24:
            java.lang.Integer r0 = org.bouncycastle.util.Integers.valueOf(r3)
            r6.add(r0)
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.print(r0)
        L3e:
            int r3 = r3 + 1
            goto Le
        L41:
            java.math.BigInteger r0 = org.bouncycastle.math.ec.tools.TraceOptimizer.ONE
            java.math.BigInteger r0 = r0.shiftLeft(r3)
            org.bouncycastle.math.ec.ECFieldElement r0 = r8.fromBigInteger(r0)
            int r0 = calculateTrace(r0)
            if (r0 == 0) goto L3e
            goto L24
        L52:
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            r5 = 0
        L58:
            java.math.BigInteger r4 = new java.math.BigInteger
            java.security.SecureRandom r0 = org.bouncycastle.math.ec.tools.TraceOptimizer.R
            r4.<init>(r7, r0)
            org.bouncycastle.math.ec.ECFieldElement r0 = r8.fromBigInteger(r4)
            int r3 = calculateTrace(r0)
            r2 = 0
            r1 = 0
        L69:
            int r0 = r6.size()
            if (r2 >= r0) goto L84
            java.lang.Object r0 = r6.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r0 = r4.testBit(r0)
            if (r0 == 0) goto L81
            r1 = r1 ^ 1
        L81:
            int r2 = r2 + 1
            goto L69
        L84:
            if (r3 != r1) goto L8d
            int r5 = r5 + 1
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r5 < r0) goto L58
            return
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Optimized-trace sanity check failed"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.tools.TraceOptimizer.implPrintNonZeroTraceBits(org.bouncycastle.asn1.x9.X9ECParameters):void");
    }

    public static void main(String[] strArr) {
        TreeSet treeSet = new TreeSet(enumToList(ECNamedCurveTable.getNames()));
        treeSet.addAll(enumToList(CustomNamedCurves.getNames()));
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            X9ECParameters byName = CustomNamedCurves.getByName(str);
            if (byName != null || (byName = ECNamedCurveTable.getByName(str)) != null) {
                if (ECAlgorithms.isF2mCurve(byName.getCurve())) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(Constants.COLON_SEPARATOR);
                    printStream.print(StringBuilderCache.release(sb));
                    implPrintNonZeroTraceBits(byName);
                }
            }
        }
    }

    public static void printNonZeroTraceBits(X9ECParameters x9ECParameters) {
        if (!ECAlgorithms.isF2mCurve(x9ECParameters.getCurve())) {
            throw new IllegalArgumentException("Trace only defined over characteristic-2 fields");
        }
        implPrintNonZeroTraceBits(x9ECParameters);
    }
}
