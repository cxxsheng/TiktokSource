package org.eclipse.mat.snapshot.model;

/* loaded from: classes49.dex */
public final class PrettyPrinter {
    public static String objectAsString(IObject iObject, int i) {
        Integer num;
        Integer num2 = (Integer) iObject.resolveValue("count");
        if (num2 == null) {
            return null;
        }
        if (num2.intValue() == 0) {
            return "";
        }
        IPrimitiveArray iPrimitiveArray = (IPrimitiveArray) iObject.resolveValue("value");
        if (iPrimitiveArray == null || (num = (Integer) iObject.resolveValue("offset")) == null) {
            return null;
        }
        return arrayAsString(iPrimitiveArray, num.intValue(), num2.intValue(), i);
    }

    public static String arrayAsString(IPrimitiveArray iPrimitiveArray, int i, int i2, int i3) {
        int i4;
        char[] cArr;
        if (iPrimitiveArray.getType() != 5) {
            return null;
        }
        int length = iPrimitiveArray.getLength();
        if (i2 <= i3) {
            i4 = i2;
        } else {
            i4 = i3;
        }
        int i5 = length - i;
        if (i4 > i5) {
            i4 = i5;
        }
        if (i == 0 && length == i4) {
            cArr = (char[]) iPrimitiveArray.getValueArray();
        } else {
            cArr = (char[]) iPrimitiveArray.getValueArray(i, i4);
        }
        if (cArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(cArr.length);
        for (char c : cArr) {
            if (c >= ' ' && c < 127) {
                sb.append(c);
            } else {
                sb.append("\\u");
                sb.append(String.format("%04x", Integer.valueOf(c & 65535)));
            }
        }
        if (i3 < i2) {
            sb.append("...");
        }
        return sb.toString();
    }
}
