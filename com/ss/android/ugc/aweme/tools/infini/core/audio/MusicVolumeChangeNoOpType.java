package com.ss.android.ugc.aweme.tools.infini.core.audio;

/* loaded from: classes10.dex */
public final class MusicVolumeChangeNoOpType extends VolumeChangeType {
    public static final MusicVolumeChangeNoOpType LIZ = new MusicVolumeChangeNoOpType();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof MusicVolumeChangeNoOpType);
    }

    public final int hashCode() {
        return -498782472;
    }

    public final String toString() {
        return "MusicVolumeChangeNoOpType";
    }

    public MusicVolumeChangeNoOpType() {
        super(0);
    }
}
