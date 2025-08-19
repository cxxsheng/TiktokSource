package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C20217813wz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.FileHelper;

/* loaded from: classes36.dex */
public final class CacheSetHandler extends FollowFeedResponseHandler {
    public final void cacheDataIfNecessary(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        if (followFeedModelV2.getListQueryType() == 1 && followFeedList != null && followFeedList.needCache()) {
            try {
                C20217813wz.LIZ.getClass();
                if (!CollectionUtils.isEmpty(followFeedList.getItems())) {
                    C20217813wz.LIZ();
                    FileHelper.LJJ(C20217813wz.LIZJ(), followFeedList.jsonData);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.pre.new14.ha.res4.cac16", "cadifnec", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
                C20217813wz.LIZ.getClass();
                FileUtils.LJIIIZ(C20217813wz.LIZIZ());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x036b  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.follow.presenter.FollowFeedList>, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2> r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.CacheSetHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
