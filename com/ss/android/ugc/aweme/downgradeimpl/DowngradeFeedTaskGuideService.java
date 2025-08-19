package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DowngradeFeedTaskGuideService implements IFeedTaskGuideSceneService {
    public static volatile DowngradeFeedTaskGuideService LIZ;

    public static DowngradeFeedTaskGuideService LIZIZ() {
        if (LIZ == null) {
            synchronized (DowngradeFeedTaskGuideService.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeFeedTaskGuideService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public final JSONObject getAnchorJSONObject() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public final boolean isUseNewFeedCardFrame() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public final void notifyFeedTaskCardInsert(int i) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.feedtaskcard.IFeedTaskGuideSceneService
    public final void registerFeedTaskCardScene(String cardKey, Function1<? super FeedGuideSceneInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public static IFeedTaskGuideSceneService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedTaskGuideSceneService.class, false);
        if (serviceFromMap != null) {
            return (IFeedTaskGuideSceneService) serviceFromMap;
        }
        return LIZIZ();
    }
}
