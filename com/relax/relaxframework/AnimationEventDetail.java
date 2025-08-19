package com.relax.relaxframework;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AnimationEventDetail {
    public String animationName;
    public String animationType;

    public final String getAnimationName() {
        return this.animationName;
    }

    public final String getAnimationType() {
        return this.animationType;
    }

    public final void setAnimationName(String str) {
        this.animationName = str;
    }

    public final void setAnimationType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.animationType = str;
    }

    public AnimationEventDetail(String str, String animationType) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        this.animationName = str;
        this.animationType = animationType;
    }
}
