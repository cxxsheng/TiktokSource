package com.tencent.wcdb.winq;

/* loaded from: classes37.dex */
public class LiteralValue extends Identifier implements ExpressionConvertible {
    public static native long createCppObj(int i, long j, double d, String str);

    public static native long createCurrentDate();

    public static native long createCurrentTime();

    public static native long createCurrentTimeStamp();

    @Override // com.tencent.wcdb.winq.Identifier, com.tencent.wcdb.winq.IdentifierConvertible
    public Identifier asIdentifier() {
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 12;
    }

    public LiteralValue() {
    }

    public static LiteralValue currentDate() {
        LiteralValue literalValue = new LiteralValue();
        literalValue.cppObj = createCurrentDate();
        return literalValue;
    }

    public static LiteralValue currentTime() {
        LiteralValue literalValue = new LiteralValue();
        literalValue.cppObj = createCurrentTime();
        return literalValue;
    }

    public static LiteralValue currentTimeStamp() {
        LiteralValue literalValue = new LiteralValue();
        literalValue.cppObj = createCurrentTimeStamp();
        return literalValue;
    }

    public LiteralValue(float f) {
        this.cppObj = createCppObj(5, 0L, f, null);
    }

    public LiteralValue(double d) {
        this.cppObj = createCppObj(5, 0L, d, null);
    }

    public LiteralValue(long j) {
        this.cppObj = createCppObj(3, j, 0.0d, null);
    }

    public LiteralValue(boolean z) {
        long j;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        this.cppObj = createCppObj(2, j, 0.0d, null);
    }

    public LiteralValue(short s) {
        this.cppObj = createCppObj(3, s, 0.0d, null);
    }

    public LiteralValue(int i) {
        this.cppObj = createCppObj(3, i, 0.0d, null);
    }

    public LiteralValue(byte b) {
        this.cppObj = createCppObj(3, b, 0.0d, null);
    }

    public LiteralValue(String str) {
        if (str == null) {
            this.cppObj = createCppObj(1, 0L, 0.0d, null);
        } else {
            this.cppObj = createCppObj(6, 0L, 0.0d, str);
        }
    }
}
