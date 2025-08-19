package com.ss.android.ugc.aweme.tools.infini.core.audio;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SlotVolumeChangeType extends VolumeChangeType {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlotVolumeChangeType(String slotId) {
        super(0);
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        this.LIZ = slotId;
    }
}
