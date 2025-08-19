package com.ss.android.ugc.aweme.aggregation.story.detailfeed.service;

import X.AnonymousClass1463;
import X.C1406190maU;
import X.C1406200maV;
import X.C1D09;
import X.C2319041FjH;
import X.C8284035j;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedAnimExtension;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedComponentExtension;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryDetailFeedUIExtension;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryFeedParamHelper;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryPublishManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryFeedServiceImpl implements IStoryFeedService {
    public static volatile StoryFeedServiceImpl LIZ;

    public static StoryFeedServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (StoryFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new StoryFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final Class<?> LIZLLL() {
        return StoryFeedComponentExtension.class;
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LIZIZ() {
        StoryPublishManager.LJ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StoryPublishManager storyPublishManager = StoryPublishManager.LJ;
        storyPublishManager.getClass();
        ((ArrayList) storyPublishManager.LIZJ).add(callback);
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StoryPublishManager storyPublishManager = StoryPublishManager.LJ;
        storyPublishManager.getClass();
        ((ArrayList) storyPublishManager.LIZJ).remove(callback);
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final boolean LIZJ(Aweme aweme, FeedParam feedParam) {
        StoryFeedDetailPageParam storyFeedDetailPageParam;
        if (feedParam == null) {
            return false;
        }
        if (Intrinsics.areEqual(feedParam.getHomePageUserId(), aweme.getAuthorUid()) || Intrinsics.areEqual(feedParam.getProfileUid(), aweme.getAuthorUid())) {
            return true;
        }
        if (C1D09.LIZIZ.LIZ().LJFF(feedParam)) {
            String userId = null;
            if ((feedParam instanceof StoryFeedDetailPageParam) && (storyFeedDetailPageParam = (StoryFeedDetailPageParam) feedParam) != null) {
                userId = storyFeedDetailPageParam.getUserId();
            }
            if (Intrinsics.areEqual(userId, aweme.getAuthorUid()) || Intrinsics.areEqual(AccountProxyService.userService().getCurUser().getUid(), aweme.getAuthorUid())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService
    public final void LJFF(Context context, StoryFeedPageParam param) {
        String str;
        DetailActivity detailActivity;
        Intrinsics.checkNotNullParameter(param, "param");
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        C1406200maV c1406200maV = new Object() { // from class: X.0maV
        };
        StoryFeedDetailPageParam param2 = StoryFeedParamHelper.LIZ(param);
        c1406200maV.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param2, "param");
        C2319041FjH c2319041FjH = C2319041FjH.LIZIZ;
        if (!c2319041FjH.LJIIZILJ()) {
            DmtToast.makeNeutralToast(context, c2319041FjH.LIZ(context, AccountProxyService.userService().getCurUser().isBusinessAccount())).show();
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        String strO4 = null;
        detailFeedRouterBuildRoute.dataExtension(StoryFeedDataExtension.class, null);
        detailFeedRouterBuildRoute.animConfig(new C1406190maU(1));
        detailFeedRouterBuildRoute.uiExtension(StoryDetailFeedUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(StoryFeedComponentExtension.class);
        detailFeedRouterBuildRoute.feedParam(param2);
        if (param2.getAnimType() == 1) {
            detailFeedRouterBuildRoute.animExtension(StoryFeedAnimExtension.class);
        }
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if (Intrinsics.areEqual(param2.getEnterFrom(), "widget") && (previousActivity instanceof AnonymousClass1463)) {
            if ((previousActivity instanceof DetailActivity) && (detailActivity = (DetailActivity) previousActivity) != null) {
                strO4 = detailActivity.o4();
            }
            if (Intrinsics.areEqual(strO4, "close_friends_moment")) {
                detailFeedRouterBuildRoute.addFlags(67108864);
            }
        }
        detailFeedRouterBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", param2.getEnterFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_moment_feed_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryFeedRouter", "com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryFeedRouter", "mobFeedEnter", "(Lcom/ss/android/ugc/aweme/aggregation/story/detailfeed/model/StoryFeedDetailPageParam;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", param2.getEnterFrom());
        eventMapBuilderNewBuilder2.appendParam("enter_method", param2.getEnterMethodValue());
        if (!C8284035j.LIZ()) {
            str = "a2";
        } else {
            str = "other";
        }
        eventMapBuilderNewBuilder2.appendParam("version", str);
        eventMapBuilderNewBuilder2.appendParam("previous_page", param2.getPreviousPage());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_close_friends_moment", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryFeedRouter", "com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryFeedRouter", "mobFeedEnter", "(Lcom/ss/android/ugc/aweme/aggregation/story/detailfeed/model/StoryFeedDetailPageParam;)V", "0");
    }
}
