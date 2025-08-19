package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum SearchTypeEx {
    SearchTypeExAll(0),
    SearchTypeExFace(1),
    SearchTypeExFollowTopic(2),
    SearchTypeExFollowVideoTemplate(4);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SearchTypeEx swigToEnum(int i) {
        SearchTypeEx[] searchTypeExArr = (SearchTypeEx[]) SearchTypeEx.class.getEnumConstants();
        if (i < searchTypeExArr.length && i >= 0) {
            SearchTypeEx searchTypeEx = searchTypeExArr[i];
            if (searchTypeEx.swigValue == i) {
                return searchTypeEx;
            }
        }
        for (SearchTypeEx searchTypeEx2 : searchTypeExArr) {
            if (searchTypeEx2.swigValue == i) {
                return searchTypeEx2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SearchTypeEx.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SearchTypeEx() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    SearchTypeEx(SearchTypeEx searchTypeEx) {
        int i = searchTypeEx.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    SearchTypeEx(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
