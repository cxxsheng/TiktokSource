package com.ss.android.ugc.aweme.teen.recommendfeed.api;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendContainerFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeFeedFragment;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes22.dex */
public interface IRecommendFeedService {
    Object LIZ(Continuation<? super Unit> continuation);

    List<Aweme> LIZIZ();

    TeenRecommendContainerFragment LIZJ();

    boolean LIZLLL();

    TeenSubscribeFeedFragment LJ();

    void addNitaView();

    VideoUrlHook preCacheVideoHook();

    void preloadNitaView();
}
