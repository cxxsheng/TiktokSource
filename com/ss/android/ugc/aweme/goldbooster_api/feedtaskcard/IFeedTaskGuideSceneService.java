package com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard;

import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IFeedTaskGuideSceneService {
    JSONObject getAnchorJSONObject();

    boolean isUseNewFeedCardFrame();

    void notifyFeedTaskCardInsert(int i);

    void registerFeedTaskCardScene(String str, Function1<? super FeedGuideSceneInfo, Unit> function1);
}
