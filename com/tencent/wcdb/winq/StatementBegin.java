package com.tencent.wcdb.winq;

/* loaded from: classes37.dex */
public class StatementBegin extends Statement {

    public static class TransactionType {
    }

    public static native long createCppObj(int i);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 35;
    }

    public static StatementBegin beginDeferred() {
        return new StatementBegin(0);
    }

    public static StatementBegin beginExclusive() {
        return new StatementBegin(2);
    }

    public static StatementBegin beginImmediate() {
        return new StatementBegin(1);
    }

    public StatementBegin() {
        this.cppObj = createCppObj(0);
    }

    public StatementBegin(int i) {
        this.cppObj = createCppObj(i);
    }
}
