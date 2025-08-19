package com.bytedance.ies.effecteditor.swig;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum UIAnnotationChangedType {
    UIAnnotationChangedType_None(0),
    UIAnnotationChangedType_Texture,
    UIAnnotationChangedType_Sequence,
    UIAnnotationChangedType_Video,
    UIAnnotationChangedType_Number,
    UIAnnotationChangedType_Text,
    UIAnnotationChangedType_Option,
    UIAnnotationChangedType_Cache;

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static UIAnnotationChangedType swigToEnum(int i) {
        UIAnnotationChangedType[] uIAnnotationChangedTypeArr = (UIAnnotationChangedType[]) UIAnnotationChangedType.class.getEnumConstants();
        if (i < uIAnnotationChangedTypeArr.length && i >= 0) {
            UIAnnotationChangedType uIAnnotationChangedType = uIAnnotationChangedTypeArr[i];
            if (uIAnnotationChangedType.swigValue == i) {
                return uIAnnotationChangedType;
            }
        }
        for (UIAnnotationChangedType uIAnnotationChangedType2 : uIAnnotationChangedTypeArr) {
            if (uIAnnotationChangedType2.swigValue == i) {
                return uIAnnotationChangedType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(UIAnnotationChangedType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    UIAnnotationChangedType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    UIAnnotationChangedType(UIAnnotationChangedType uIAnnotationChangedType) {
        int i = uIAnnotationChangedType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    UIAnnotationChangedType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
