package com.tencent.wcdb.winq;

/* loaded from: classes54.dex */
public enum ColumnType {
    Null(0),
    Integer(1),
    Float(2),
    Text(3),
    BLOB(4);

    public final int value;

    public static ColumnType valueOf(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return Null;
                    }
                    return BLOB;
                }
                return Text;
            }
            return Float;
        }
        return Integer;
    }

    ColumnType(int i) {
        this.value = i;
    }
}
