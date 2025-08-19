package com.bytedance.bdp.serviceapi.defaults.image;

import kotlin.jvm.JvmStatic;

/* loaded from: classes5.dex */
public enum AlbumMode {
    CHOICE_DEFAULT(-1),
    CHOICE_ORIGIN(0),
    CHOICE_OPTIONAL(1),
    CHOICE_COMPRESS(2);

    public static final Companion Companion = new Companion();
    public final int value;

    @JvmStatic
    public static final AlbumMode valueOf(int i) {
        return Companion.valueOf(i);
    }

    public final int getValue() {
        return this.value;
    }

    public static final class Companion {
        @JvmStatic
        public final AlbumMode valueOf(int i) {
            for (AlbumMode albumMode : AlbumMode.values()) {
                if (albumMode.getValue() == i) {
                    return albumMode;
                }
            }
            return null;
        }
    }

    AlbumMode(int i) {
        this.value = i;
    }
}
