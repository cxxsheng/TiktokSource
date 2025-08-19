package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request;

import X.C197700ii;
import X.C20218813x9;
import X.C20220513xQ;
import X.C20220713xS;
import X.InterfaceC1020340cY9;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.util.ErrorType;
import com.ss.android.ugc.aweme.follow.gson.FollowFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedFetchHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes36.dex */
public final class PreprocessingRequestHandler extends FollowFeedFetchHandler {
    public boolean coldStart = true;

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        int followingCount;
        String str;
        int listQueryType = interfaceC1020340cY9.LIZIZ().getListQueryType();
        C20218813x9 c20218813x9Request = interfaceC1020340cY9.request();
        FeedModelStatisticsHelper.LIZLLL(listQueryType, "homepage_follow");
        boolean z = false;
        if (listQueryType == 1) {
            if (TextUtils.isEmpty(c20218813x9Request.LJIIIIZZ)) {
                str = c20218813x9Request.LJIIJJI;
            } else {
                str = c20218813x9Request.LJIIIIZZ;
            }
            c20218813x9Request.LJIIJJI = str;
            c20218813x9Request.LJIILL = this.coldStart;
            interfaceC1020340cY9.LIZIZ().c++;
            this.coldStart = false;
        }
        C20220713xS.LIZ.getClass();
        if (c20218813x9Request == null) {
            CrashlyticsWrapper.log("follow_feed_request", "feedParams is null, return");
        } else {
            User curUser = AccountProxyService.userService().getCurUser();
            int followerCount = -1;
            if (curUser != null) {
                followingCount = curUser.getFollowingCount();
            } else {
                followingCount = -1;
            }
            User curUser2 = AccountProxyService.userService().getCurUser();
            if (curUser2 != null) {
                followerCount = curUser2.getFollowerCount();
            }
            int i = c20218813x9Request.LIZIZ;
            if (i == 0 && C197700ii.LIZ) {
                i = !c20218813x9Request.LJIILL ? 1 : 0;
            }
            c20218813x9Request.LJIIZILJ = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("following_count=");
            sb.append(followingCount);
            sb.append(", follower_count=");
            sb.append(followerCount);
            sb.append("feedParams=");
            sb.append(c20218813x9Request);
            CrashlyticsWrapper.log("follow_feed_request", StringBuilderCache.release(sb));
        }
        if (listQueryType == 1) {
            z = true;
        }
        FollowFeedCollectionTypeAdapterFactory.a = z;
        int i2 = c20218813x9Request.LIZIZ;
        if (i2 == 0 && C197700ii.LIZ) {
            i2 = !c20218813x9Request.LJIILL ? 1 : 0;
        }
        c20218813x9Request.LJIIZILJ = i2;
        if (i2 == 1) {
            C20220513xQ.LIZJ(ErrorType.REFRESH_NOT_PLAY);
        }
        C20220513xQ.LIZIZ(c20218813x9Request.LJIIZILJ);
        Object objLIZ = interfaceC1020340cY9.LIZ(c20218813x9Request, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
