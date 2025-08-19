package com.ss.android.ugc.aweme.tools.infini.core.audio;

/* loaded from: classes10.dex */
public final class VoiceVolumeChangeNoOpType extends VolumeChangeType {
    public static final VoiceVolumeChangeNoOpType LIZ = new VoiceVolumeChangeNoOpType();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof VoiceVolumeChangeNoOpType);
    }

    public final int hashCode() {
        return -1408362107;
    }

    public final String toString() {
        return "VoiceVolumeChangeNoOpType";
    }

    public VoiceVolumeChangeNoOpType() {
        super(0);
    }
}
