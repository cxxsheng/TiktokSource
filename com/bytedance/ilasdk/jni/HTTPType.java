package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum HTTPType {
    POST(0),
    GET(1);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static HTTPType swigToEnum(int i) {
        HTTPType[] hTTPTypeArr = (HTTPType[]) HTTPType.class.getEnumConstants();
        if (i < hTTPTypeArr.length && i >= 0) {
            HTTPType hTTPType = hTTPTypeArr[i];
            if (hTTPType.swigValue == i) {
                return hTTPType;
            }
        }
        for (HTTPType hTTPType2 : hTTPTypeArr) {
            if (hTTPType2.swigValue == i) {
                return hTTPType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(HTTPType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    HTTPType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    HTTPType(HTTPType hTTPType) {
        int i = hTTPType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    HTTPType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
