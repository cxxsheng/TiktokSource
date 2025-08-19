package com.ss.android.ugc.aweme.main.guide.shoot;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ShootGuideEvent {
    public final String source;

    public final String getGuideSource() {
        return this.source;
    }

    public final String getSource() {
        return this.source;
    }

    public ShootGuideEvent(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }
}
