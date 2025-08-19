package com.lynx.animax.base.bridge;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class JavaOnlyArray extends ArrayList<Object> {
    public ArrayList<Object> asArrayList() {
        return this;
    }

    public static JavaOnlyArray create() {
        return new JavaOnlyArray();
    }

    public void pushString(String str) {
        add(str);
    }

    public void pushByteArrayAsString(byte[] bArr) {
        add(new String(bArr));
    }
}
