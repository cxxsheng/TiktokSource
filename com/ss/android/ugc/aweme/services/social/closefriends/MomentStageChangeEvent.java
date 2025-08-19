package com.ss.android.ugc.aweme.services.social.closefriends;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentStageChangeEvent {
    public final MomentPageStage from;
    public final MomentPageStage to;
    public final Set<MomentPageStage> validStage;

    public final MomentPageStage getFrom() {
        return this.from;
    }

    public final MomentPageStage getTo() {
        return this.to;
    }

    public final boolean isCameraInnerEvent() {
        if (this.validStage.contains(this.from) && this.validStage.contains(this.to)) {
            return true;
        }
        return false;
    }

    public MomentStageChangeEvent(MomentPageStage from, MomentPageStage to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.from = from;
        this.to = to;
        this.validStage = SetsKt__SetsKt.setOf((Object[]) new MomentPageStage[]{MomentPageStage.SHOOT, MomentPageStage.RECORDING, MomentPageStage.PUBLISH, MomentPageStage.EDIT_TEXT_STICKER, MomentPageStage.ALBUM, MomentPageStage.NOTES_PUBLISH});
    }
}
