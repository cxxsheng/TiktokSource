package com.ss.android.ugc.aweme.teen.commonfeed.api.speed;

import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedInteraction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenVideoSpeedPlayModelKt {
    public static final TeenFeedInteraction.ChangeSpeedPlay toChangeSpeedPlay(TeenVideoSpeedPlayModel teenVideoSpeedPlayModel) {
        Intrinsics.checkNotNullParameter(teenVideoSpeedPlayModel, "<this>");
        return new TeenFeedInteraction.ChangeSpeedPlay(teenVideoSpeedPlayModel.getEnterFrom(), teenVideoSpeedPlayModel.getAid(), teenVideoSpeedPlayModel.getSpeed(), teenVideoSpeedPlayModel.getAlbumId());
    }

    public static final TeenVideoSpeedPlayModel toTeenVideoSpeedPlayModel(TeenFeedInteraction.ChangeSpeedPlay changeSpeedPlay) {
        Intrinsics.checkNotNullParameter(changeSpeedPlay, "<this>");
        return new TeenVideoSpeedPlayModel(changeSpeedPlay.getEnterFrom(), changeSpeedPlay.getAid(), changeSpeedPlay.getSpeed(), null, null, null, changeSpeedPlay.LIZLLL, null, null);
    }
}
