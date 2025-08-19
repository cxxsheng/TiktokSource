package com.bytedance.creationkit.jni;

import X.C731540Sg1;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum TrackChangeType {
    NONE(0),
    UPDATE(1),
    ADD(2),
    DELETE(3);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static TrackChangeType swigToEnum(int i) {
        TrackChangeType[] trackChangeTypeArr = (TrackChangeType[]) TrackChangeType.class.getEnumConstants();
        if (i < trackChangeTypeArr.length && i >= 0) {
            TrackChangeType trackChangeType = trackChangeTypeArr[i];
            if (trackChangeType.swigValue == i) {
                return trackChangeType;
            }
        }
        for (TrackChangeType trackChangeType2 : trackChangeTypeArr) {
            if (trackChangeType2.swigValue == i) {
                return trackChangeType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(TrackChangeType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    TrackChangeType() {
        int i = C731540Sg1.LIZ;
        C731540Sg1.LIZ = i + 1;
        this.swigValue = i;
    }

    TrackChangeType(TrackChangeType trackChangeType) {
        int i = trackChangeType.swigValue;
        this.swigValue = i;
        C731540Sg1.LIZ = i + 1;
    }

    TrackChangeType(int i) {
        this.swigValue = i;
        C731540Sg1.LIZ = i + 1;
    }
}
