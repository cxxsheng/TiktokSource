package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ReactConfig {
    public final int minDuration;
    public final String originVideo;
    public final String outputDir;
    public final ReactionParams params;
    public final User reactionFromAuthor;

    public final int getMinDuration() {
        return this.minDuration;
    }

    public final String getOriginVideo() {
        return this.originVideo;
    }

    public final String getOutputDir() {
        return this.outputDir;
    }

    public final ReactionParams getParams() {
        return this.params;
    }

    public final User getReactionFromAuthor() {
        return this.reactionFromAuthor;
    }

    public ReactConfig(String originVideo, String outputDir, ReactionParams params, User reactionFromAuthor, int i) {
        Intrinsics.checkNotNullParameter(originVideo, "originVideo");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reactionFromAuthor, "reactionFromAuthor");
        this.originVideo = originVideo;
        this.outputDir = outputDir;
        this.params = params;
        this.reactionFromAuthor = reactionFromAuthor;
        this.minDuration = i;
    }
}
