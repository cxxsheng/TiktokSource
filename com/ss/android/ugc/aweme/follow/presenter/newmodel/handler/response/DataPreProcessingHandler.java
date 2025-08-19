package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.AnonymousClass1102;
import X.C1020750cYo;
import X.C142P;
import X.C19353610gt;
import X.C20217813wz;
import X.C20218413x5;
import X.C20218813x9;
import X.C20220513xQ;
import X.C20220713xS;
import X.InterfaceC1020340cY9;
import X.InterfaceC20219813xJ;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.follow.gson.FollowFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class DataPreProcessingHandler extends FollowFeedResponseHandler {
    private final void clearJsonOptimizeCache(FollowFeedList followFeedList) {
        if (followFeedList.needDeleteCache()) {
            C20217813wz.LIZ.getClass();
            FileUtils.LJIIIZ(C20217813wz.LIZIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("followfeed_snapshot_delete", new HashMap(), "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataPreProcessingHandler", "com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataPreProcessingHandler", "clearJsonOptimizeCache", "(Lcom/ss/android/ugc/aweme/follow/presenter/FollowFeedList;)V", "0");
        }
    }

    private final void setFollowQualityEventParam(C20218813x9 c20218813x9, FollowFeedList followFeedList) {
        InterfaceC20219813xJ interfaceC20219813xJLIZ = C20220513xQ.LIZ(c20218813x9.LJIIZILJ);
        interfaceC20219813xJLIZ.LIZ(followFeedList.status_code);
        String requestId = followFeedList.getRequestId();
        if (requestId != null) {
            interfaceC20219813xJLIZ.setRequestId(requestId);
        }
    }

    private final void setJsonOptimizeCache(FollowFeedList followFeedList, FollowFeedModelV2 followFeedModelV2) {
        if (followFeedModelV2.getListQueryType() == 1 && !followFeedModelV2.p && !followFeedModelV2.r) {
            List<FollowFeed> items = followFeedList.getItems();
            if (items != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refresh lazy size = ");
                sb.append(items.size());
                StringBuilderCache.release(sb);
            }
            String str = followFeedList.jsonData;
            if (str != null) {
                C20217813wz.LIZ.getClass();
                C20217813wz.LIZJ = str;
            }
            followFeedModelV2.k = followFeedList.getRequestId();
        }
        FollowFeedCollectionTypeAdapterFactory.a = false;
    }

    private final void updatePullType(FollowFeedList followFeedList, Integer num) {
        IRoom room;
        if (num != null) {
            num.intValue();
            List<FollowFeed> items = followFeedList.getItems();
            if (items != null) {
                for (FollowFeed followFeed : items) {
                    if (followFeed != null) {
                        Aweme aweme = followFeed.getAweme();
                        if (aweme != null) {
                            aweme.setPullType(num.intValue());
                        }
                        RoomFeedCellStruct roomStruct = followFeed.getRoomStruct();
                        if (roomStruct != null && (room = roomStruct.getRoom()) != null) {
                            room.setPullType(num.intValue());
                        }
                    }
                }
            }
        }
    }

    private final void setHasNewRefreshData(FollowFeedModelV2 followFeedModelV2, FollowFeedList followFeedList) {
        List<FollowFeed> items;
        List<FollowFeed> items2;
        FollowFeed followFeed;
        String aid;
        String aid2;
        int i = 0;
        followFeedModelV2.o = false;
        if (followFeedList != null && (items = followFeedList.getItems()) != null && !items.isEmpty() && followFeedList.getIsRecommend() != 1) {
            FollowFeedList data = followFeedModelV2.getData();
            if (data != null && (items2 = data.getItems()) != null && !items2.isEmpty() && !C20218413x5.LIZJ(followFeedModelV2.getData())) {
                if (items2.size() != items.size()) {
                    followFeedModelV2.o = true;
                    return;
                }
                if (followFeedModelV2.p) {
                    followFeedModelV2.o = true;
                    return;
                }
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(items2);
                if (lastIndex < 0) {
                    return;
                }
                while (true) {
                    FollowFeed followFeed2 = items2.get(i);
                    if (followFeed2 != null && (followFeed = items.get(i)) != null && followFeed2.getFeedType() == 65280) {
                        Aweme aweme = followFeed.getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        Aweme aweme2 = followFeed2.getAweme();
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (!Intrinsics.areEqual(aid, aid2)) {
                            followFeedModelV2.o = true;
                            return;
                        }
                    }
                    if (i != lastIndex) {
                        i++;
                    } else {
                        return;
                    }
                }
            } else {
                followFeedModelV2.o = true;
            }
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Integer numBoxInt;
        int i;
        FollowFeedListWrapper followFeedListWrapper;
        FollowFeedList followFeedList;
        C20218813x9 c20218813x9;
        int followingCount;
        int size;
        String imprId;
        boolean z;
        int size2;
        String str;
        String strSubstringBefore$default;
        Aweme aweme;
        BaseFlowFeed baseFlowFeed;
        boolean z2;
        int size3;
        List<FollowFeed> items;
        FollowFeedList data;
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
        FollowFeedList followFeedList2 = c1020750cYoRequest.LIZ;
        if (followFeedList2 == null) {
            return Unit.INSTANCE;
        }
        C20218813x9 c20218813x92 = followFeedModelV2LIZIZ.n;
        String aid = null;
        if (c20218813x92 != null) {
            numBoxInt = Boxing.boxInt(c20218813x92.LJIIZILJ);
        } else {
            numBoxInt = null;
        }
        updatePullType(followFeedList2, numBoxInt);
        int followerCount = -1;
        if (c20218813x92 != null) {
            i = c20218813x92.LJIIZILJ;
        } else {
            i = -1;
        }
        followFeedModelV2LIZIZ.s = i;
        BusinessComponentServiceUtils.getLiveStateManager().LIZJ(followFeedList2.getItems());
        LiveOuterService.LLLLLLIL().LLLIILIL().LJIILJJIL(followFeedList2.getItems());
        String blankPanelText = followFeedList2.getBlankPanelText();
        String str2 = "";
        if (blankPanelText == null) {
            blankPanelText = "";
        }
        followFeedModelV2LIZIZ.e = blankPanelText;
        setJsonOptimizeCache(followFeedList2, followFeedModelV2LIZIZ);
        if (c20218813x92 != null) {
            setFollowQualityEventParam(c20218813x92, followFeedList2);
        }
        C20220713xS c20220713xS = C20220713xS.LIZ;
        if (c20218813x92 != null) {
            followFeedListWrapper = new FollowFeedListWrapper(c20218813x92, followFeedList2, followFeedModelV2LIZIZ.p);
        } else {
            followFeedListWrapper = null;
        }
        c20220713xS.getClass();
        if (followFeedListWrapper != null) {
            followFeedList = followFeedListWrapper.b;
        } else {
            followFeedList = null;
        }
        if (followFeedList == null) {
            CrashlyticsWrapper.log("follow_feed_success", "followFeedList is null, return");
        } else if (followFeedListWrapper != null && (c20218813x9 = followFeedListWrapper.a) != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                followingCount = curUser.getFollowingCount();
            } else {
                followingCount = -1;
            }
            User curUser2 = AccountProxyService.userService().getCurUser();
            if (curUser2 != null) {
                followerCount = curUser2.getFollowerCount();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("following_count=");
            sb.append(followingCount);
            sb.append(", follower_count=");
            sb.append(followerCount);
            sb.append("request_id=");
            LogPbBean logPb = followFeedList.getLogPb();
            if (logPb != null && (imprId = logPb.getImprId()) != null) {
                str2 = imprId;
            }
            sb.append(str2);
            sb.append(", origin_count=");
            List<FollowFeed> items2 = followFeedList.getItems();
            if (items2 != null) {
                size = items2.size();
            } else {
                size = 0;
            }
            sb.append(size);
            sb.append(", feedParams=");
            sb.append(c20218813x9);
            CrashlyticsWrapper.log("follow_feed_success", StringBuilderCache.release(sb));
        } else {
            CrashlyticsWrapper.log("follow_feed_success", "feedParams is null, return");
        }
        FeedModelStatisticsHelper.LIZIZ(followFeedModelV2LIZIZ.getListQueryType(), "homepage_follow", true);
        setHasNewRefreshData(followFeedModelV2LIZIZ, followFeedList2);
        clearJsonOptimizeCache(followFeedList2);
        List<FollowFeed> items3 = followFeedList2.getItems();
        if (items3 != null && !items3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        followFeedModelV2LIZIZ.LJJJIL(z);
        if (followFeedModelV2LIZIZ.isNewDataEmpty() && (data = followFeedModelV2LIZIZ.getData()) != null) {
            data.setHasMore(0);
        }
        if (!followFeedModelV2LIZIZ.isNewDataEmpty() && (items = followFeedList2.getItems()) != null) {
            size2 = items.size();
        } else {
            size2 = 0;
        }
        followFeedModelV2LIZIZ.l = size2;
        if (followFeedModelV2LIZIZ.r) {
            C19353610gt.LIZJ("homepage_follow").LIZJ(Boxing.boxInt(1), "pre_load");
        }
        Integer num = C142P.LJIJI;
        if (num != null && num.intValue() == 40) {
            C142P.LJIJI = null;
            List<FollowFeed> items4 = followFeedList2.getItems();
            if (items4 != null && !items4.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z3 = !z2;
            List<FollowFeed> items5 = followFeedList2.getItems();
            if (items5 != null) {
                size3 = items5.size();
            } else {
                size3 = 0;
            }
            AnonymousClass1102.LIZ(size3, "yellow_dot", z3);
        }
        C142P.LJIIJ = 0;
        if (c20218813x92 != null && (str = c20218813x92.LJIL) != null && (strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(str, ',', (String) null, 2, (Object) null)) != null && strSubstringBefore$default.length() != 0) {
            List<FollowFeed> items6 = followFeedList2.getItems();
            if (items6 != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.firstOrNull((List) items6)) != null) {
                aweme = baseFlowFeed.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
            } else {
                aweme = null;
            }
            if (Intrinsics.areEqual(strSubstringBefore$default, aid)) {
                aweme.putOtherParams("follow_feed_cache_type", Boxing.boxInt(2));
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
