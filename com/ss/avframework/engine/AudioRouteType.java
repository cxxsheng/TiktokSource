package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public enum AudioRouteType {
    AudioRouteTypeUnknown(-1),
    AudioRouteTypeDefault(0),
    AudioRouteTypeHeadset(1),
    AudioRouteTypeEarpiece(2),
    AudioRouteTypeSpeakerPhone(3),
    AudioRouteTypeHeadsetBluetooth(4),
    AudioRouteTypeHeadsetUsb(5);

    public final int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append("(");
        sb.append(this.value);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static AudioRouteType fromId(int i) {
        for (AudioRouteType audioRouteType : values()) {
            if (audioRouteType.value() == i) {
                return audioRouteType;
            }
        }
        return AudioRouteTypeDefault;
    }

    AudioRouteType(int i) {
        this.value = i;
    }
}
