package com.ss.android.ugc.aweme.base.module.videoabstract;

import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoAbstractMobEvent extends BaseSearchMobEvent<VideoAbstractMobEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAbstractMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
