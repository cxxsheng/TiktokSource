package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum SearchLabelType {
    kSearchLabelTypeDefault(0),
    kSearchLabelTypeText(1),
    kSearchLabelTypeTag(2),
    kSearchLabelTypeClip128(3),
    kSearchLabelTypeTime(4),
    kSearchLabelTypeAddress(5),
    kSearchLabelTypeSeason(6),
    kSearchLabelTypeFestival(7),
    kSearchLabelTypeFormat(8);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static SearchLabelType swigToEnum(int i) {
        SearchLabelType[] searchLabelTypeArr = (SearchLabelType[]) SearchLabelType.class.getEnumConstants();
        if (i < searchLabelTypeArr.length && i >= 0) {
            SearchLabelType searchLabelType = searchLabelTypeArr[i];
            if (searchLabelType.swigValue == i) {
                return searchLabelType;
            }
        }
        for (SearchLabelType searchLabelType2 : searchLabelTypeArr) {
            if (searchLabelType2.swigValue == i) {
                return searchLabelType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(SearchLabelType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    SearchLabelType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    SearchLabelType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    SearchLabelType(SearchLabelType searchLabelType) {
        int i = searchLabelType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
