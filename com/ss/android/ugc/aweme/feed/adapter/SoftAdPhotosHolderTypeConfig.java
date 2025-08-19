package com.ss.android.ugc.aweme.feed.adapter;

import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SoftAdPhotosHolderTypeConfig extends FeedTypeConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoftAdPhotosHolderTypeConfig(DefaultHorizonPhotosViewHolderTypeConfig feedTypeConfig) {
        super(88, new ALambdaS885S0100000_1((FeedTypeConfig) feedTypeConfig, 146), FeedTypeConfigKt.LIZ, new ALambdaS885S0100000_1((FeedTypeConfig) feedTypeConfig, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        Intrinsics.checkNotNullParameter(feedTypeConfig, "feedTypeConfig");
    }
}
