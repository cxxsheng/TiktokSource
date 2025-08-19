package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum SearchScence {
    kSearchScenceDefault(0),
    kSearchScenceUnion(1),
    kSearchScenceIntersection(2);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SearchScence swigToEnum(int i) {
        SearchScence[] searchScenceArr = (SearchScence[]) SearchScence.class.getEnumConstants();
        if (i < searchScenceArr.length && i >= 0) {
            SearchScence searchScence = searchScenceArr[i];
            if (searchScence.swigValue == i) {
                return searchScence;
            }
        }
        for (SearchScence searchScence2 : searchScenceArr) {
            if (searchScence2.swigValue == i) {
                return searchScence2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SearchScence.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SearchScence() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    SearchScence(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    SearchScence(SearchScence searchScence) {
        int i = searchScence.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
