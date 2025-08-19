package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class Identifier extends CppObject implements IdentifierConvertible {
    public static native String getDescription(long j);

    public static native boolean isWriteStatement(long j);

    public Identifier asIdentifier() {
        return this;
    }

    public int getType() {
        return 0;
    }

    public String getDescription() {
        return getDescription(this.cppObj);
    }

    public String toString() {
        return getDescription();
    }

    public static int getCppType(Identifier identifier) {
        if (identifier == null) {
            return 1;
        }
        return identifier.getType();
    }

    public static int getCppType(IdentifierConvertible identifierConvertible) {
        if (identifierConvertible == null) {
            return 1;
        }
        return identifierConvertible.asIdentifier().getType();
    }
}
