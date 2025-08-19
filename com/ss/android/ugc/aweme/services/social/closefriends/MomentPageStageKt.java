package com.ss.android.ugc.aweme.services.social.closefriends;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageStageKt {
    public static final boolean isCameraStage(MomentPageStage momentPageStage) {
        Intrinsics.checkNotNullParameter(momentPageStage, "<this>");
        if (momentPageStage != MomentPageStage.SHOOT && momentPageStage != MomentPageStage.RECORDING) {
            return false;
        }
        return true;
    }
}
