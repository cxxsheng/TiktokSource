package com.bytedance.creationkit.jni;

import X.C732030Sgo;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum EffectSlotType {
    NONE(0),
    SEGMENT_EFFECT(1),
    SEGMENT_INFO_STICKER(2),
    SEGMENT_TEXT_TEMPLATE(3),
    SEGMENT_TEXT_STICKER(4),
    SEGMENT_NEW_TEXT_TEMPLATE(5);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static EffectSlotType swigToEnum(int i) {
        EffectSlotType[] effectSlotTypeArr = (EffectSlotType[]) EffectSlotType.class.getEnumConstants();
        if (i < effectSlotTypeArr.length && i >= 0) {
            EffectSlotType effectSlotType = effectSlotTypeArr[i];
            if (effectSlotType.swigValue == i) {
                return effectSlotType;
            }
        }
        for (EffectSlotType effectSlotType2 : effectSlotTypeArr) {
            if (effectSlotType2.swigValue == i) {
                return effectSlotType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(EffectSlotType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    EffectSlotType() {
        int i = C732030Sgo.LIZ;
        C732030Sgo.LIZ = i + 1;
        this.swigValue = i;
    }

    EffectSlotType(EffectSlotType effectSlotType) {
        int i = effectSlotType.swigValue;
        this.swigValue = i;
        C732030Sgo.LIZ = i + 1;
    }

    EffectSlotType(int i) {
        this.swigValue = i;
        C732030Sgo.LIZ = i + 1;
    }
}
