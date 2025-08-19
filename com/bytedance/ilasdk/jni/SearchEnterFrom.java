package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum SearchEnterFrom {
    SearchEnterFromDefault(0),
    SearchEnterFromAICreation(1),
    SearchEnterFromAIPhoto(2);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SearchEnterFrom swigToEnum(int i) {
        SearchEnterFrom[] searchEnterFromArr = (SearchEnterFrom[]) SearchEnterFrom.class.getEnumConstants();
        if (i < searchEnterFromArr.length && i >= 0) {
            SearchEnterFrom searchEnterFrom = searchEnterFromArr[i];
            if (searchEnterFrom.swigValue == i) {
                return searchEnterFrom;
            }
        }
        for (SearchEnterFrom searchEnterFrom2 : searchEnterFromArr) {
            if (searchEnterFrom2.swigValue == i) {
                return searchEnterFrom2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SearchEnterFrom.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SearchEnterFrom() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    SearchEnterFrom(SearchEnterFrom searchEnterFrom) {
        int i = searchEnterFrom.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    SearchEnterFrom(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
