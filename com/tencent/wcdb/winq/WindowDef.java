package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;
import java.util.Arrays;

/* loaded from: classes37.dex */
public class WindowDef extends Identifier {
    public static native void configFrameSpec(long j, long j2);

    public static native void configOrders(long j, long[] jArr);

    public static native void configPartitions(long j, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 16;
    }

    public WindowDef() {
        this.cppObj = createCppObj();
    }

    public WindowDef frameSpec(FrameSpec frameSpec) {
        configFrameSpec(this.cppObj, CppObject.get((CppObject) frameSpec));
        return this;
    }

    public WindowDef orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i = 0; i < orderingTermArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) orderingTermArr[i]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public WindowDef partitionBy(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            int[] iArr = new int[strArr.length];
            Arrays.fill(iArr, 6);
            configPartitions(this.cppObj, iArr, null, null, strArr);
        }
        return this;
    }

    public WindowDef partitionBy(ExpressionConvertible... expressionConvertibleArr) {
        if (expressionConvertibleArr != null && expressionConvertibleArr.length != 0) {
            int[] iArr = new int[expressionConvertibleArr.length];
            long[] jArr = new long[expressionConvertibleArr.length];
            for (int i = 0; i < expressionConvertibleArr.length; i++) {
                iArr[i] = Identifier.getCppType(expressionConvertibleArr[i]);
                jArr[i] = CppObject.get(expressionConvertibleArr[i]);
            }
            configPartitions(this.cppObj, iArr, jArr, null, null);
        }
        return this;
    }
}
