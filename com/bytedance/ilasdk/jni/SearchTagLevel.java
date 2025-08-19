package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum SearchTagLevel {
    SearchTagLevelFirst(0),
    SearchTagLevelSecond(1);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SearchTagLevel swigToEnum(int i) {
        SearchTagLevel[] searchTagLevelArr = (SearchTagLevel[]) SearchTagLevel.class.getEnumConstants();
        if (i < searchTagLevelArr.length && i >= 0) {
            SearchTagLevel searchTagLevel = searchTagLevelArr[i];
            if (searchTagLevel.swigValue == i) {
                return searchTagLevel;
            }
        }
        for (SearchTagLevel searchTagLevel2 : searchTagLevelArr) {
            if (searchTagLevel2.swigValue == i) {
                return searchTagLevel2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SearchTagLevel.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SearchTagLevel() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    SearchTagLevel(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    SearchTagLevel(SearchTagLevel searchTagLevel) {
        int i = searchTagLevel.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
