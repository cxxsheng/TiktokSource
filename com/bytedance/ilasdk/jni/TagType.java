package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum TagType {
    kTagTypeAll(0),
    kTagTypeC1(1),
    kTagTypeRelation(2),
    kTagTypeC300(3),
    kTagTypeC3(4),
    kTagTypeVideoCls(5),
    kTagTypeC300Ext(6),
    kTagTypeC1500(7);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static TagType swigToEnum(int i) {
        TagType[] tagTypeArr = (TagType[]) TagType.class.getEnumConstants();
        if (i < tagTypeArr.length && i >= 0) {
            TagType tagType = tagTypeArr[i];
            if (tagType.swigValue == i) {
                return tagType;
            }
        }
        for (TagType tagType2 : tagTypeArr) {
            if (tagType2.swigValue == i) {
                return tagType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(TagType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    TagType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    TagType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    TagType(TagType tagType) {
        int i = tagType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
