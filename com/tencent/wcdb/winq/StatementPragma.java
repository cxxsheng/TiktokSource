package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementPragma extends Statement {
    public static native void configPragma(long j, long j2);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configToValue(long j, int i, long j2, double d, String str);

    public static native void configWithValue(long j, int i, long j2, double d, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 53;
    }

    public StatementPragma() {
        this.cppObj = createCppObj();
    }

    public StatementPragma of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementPragma pragma(Pragma pragma) {
        configPragma(this.cppObj, CppObject.get((CppObject) pragma));
        return this;
    }

    public StatementPragma toValue(int i) {
        configToValue(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public StatementPragma withValue(byte b) {
        configWithValue(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public StatementPragma of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementPragma toValue(byte b) {
        configToValue(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public StatementPragma withValue(int i) {
        configWithValue(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public StatementPragma toValue(short s) {
        configToValue(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public StatementPragma withValue(short s) {
        configWithValue(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public StatementPragma toValue(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        configToValue(j2, 2, j, 0.0d, null);
        return this;
    }

    public StatementPragma withValue(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        configWithValue(j2, 2, j, 0.0d, null);
        return this;
    }

    public StatementPragma toValue(String str) {
        if (str != null) {
            configToValue(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        configToValue(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public StatementPragma withValue(String str) {
        if (str != null) {
            configWithValue(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        configWithValue(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public StatementPragma toValue(float f) {
        configToValue(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public StatementPragma withValue(float f) {
        configWithValue(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public StatementPragma toValue(long j) {
        configToValue(this.cppObj, 3, j, 0.0d, null);
        return this;
    }

    public StatementPragma withValue(long j) {
        configWithValue(this.cppObj, 3, j, 0.0d, null);
        return this;
    }

    public StatementPragma toValue(double d) {
        configToValue(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public StatementPragma withValue(double d) {
        configWithValue(this.cppObj, 5, 0L, d, null);
        return this;
    }
}
