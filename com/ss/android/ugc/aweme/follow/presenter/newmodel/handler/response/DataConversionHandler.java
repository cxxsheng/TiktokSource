package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C2397141Ilx;
import X.InterfaceC1020340cY9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class DataConversionHandler extends FollowFeedResponseHandler {
    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> chain) {
        List<FollowFeed> items;
        Intrinsics.checkNotNullParameter(chain, "chain");
        FollowFeedList followFeedList = chain.request().LIZ;
        if (followFeedList != null) {
            items = followFeedList.getItems();
        } else {
            items = null;
        }
        return !CollectionUtils.isEmpty(items);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.feed.model.Aweme generateAwemeByVS(com.ss.android.ugc.aweme.follow.presenter.FollowFeed r5, java.lang.String r6) throws org.json.JSONException {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r1 == 0) goto L22
            r1.LLIILZL()
            X.1G0p r0 = X.C2329561G0p.LIZ
            boolean r0 = r0.hasPluginInstalled()
            if (r0 != 0) goto L22
            r0 = 1
        L12:
            r3 = 0
            if (r0 == 0) goto L24
            r1.LJJIII()
            X.0ZVh r2 = X.C904940ZVh.LIZ
            com.ss.android.ugc.aweme.live.monitor.PreviewScene r1 = com.ss.android.ugc.aweme.live.monitor.PreviewScene.FOLLOW_FEED
            java.lang.String r0 = "plugin_not_installed"
            r2.LIZLLL(r1, r0, r3)
            return r3
        L22:
            r0 = 0
            goto L12
        L24:
            if (r5 == 0) goto La9
            com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct r0 = r5.getVsEpisode()
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct r0 = r5.getVsEpisode()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r0 = r0.episode
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct r0 = r5.getVsEpisode()
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r1 = r0.episode
            if (r1 == 0) goto L4e
            boolean r0 = r1.isValid()
            if (r0 != 0) goto L4e
            java.lang.String r0 = "!episode.isValid()"
            X.C19826412ax.LIZ(r0)
            return r3
        L4d:
            r1 = r3
        L4e:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = new com.ss.android.ugc.aweme.feed.model.Aweme
            r2.<init>()
            if (r1 == 0) goto La7
            java.lang.String r0 = r1.idStr
        L57:
            r2.setAid(r0)
            r0 = 105(0x69, float:1.47E-43)
            r2.setAwemeType(r0)
            if (r1 == 0) goto L65
            com.ss.android.ugc.aweme.profile.model.User r3 = r1.getOwner()
        L65:
            r2.setAuthor(r3)
            r2.setRequestId(r6)
            com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct r0 = r5.getVsEpisode()
            r2.setVSEpisodeStruct(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIJI(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isAd()
            r2.setAd(r0)
        L91:
            boolean r0 = r5.isAvoidFeedPendant()
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct r1 = new com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct
            r1.<init>()
            boolean r0 = r5.isAvoidFeedPendant()
            r1.setAvoid_global_pendant(r0)
            r2.setCommerceVideoAuthInfo(r1)
        La6:
            return r2
        La7:
            r0 = r3
            goto L57
        La9:
            java.lang.String r0 = "followFeed?.getVsEpisode()?.episode is null"
            X.C19826412ax.LIZ(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataConversionHandler.generateAwemeByVS(com.ss.android.ugc.aweme.follow.presenter.FollowFeed, java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.feed.model.Aweme generateLiveAweme(com.ss.android.ugc.aweme.follow.presenter.FollowFeed r8, java.lang.String r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataConversionHandler.generateLiveAweme(com.ss.android.ugc.aweme.follow.presenter.FollowFeed, java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        String aid;
        User author;
        C1020750cYo<FollowFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        interfaceC1020340cY9.LIZIZ();
        FollowFeedList followFeedList = c1020750cYoRequest.LIZ;
        if (followFeedList == null) {
            return Unit.INSTANCE;
        }
        List<FollowFeed> items = followFeedList.getItems();
        if (items == null) {
            return Unit.INSTANCE;
        }
        int size = items.size();
        for (int i = 0; i < size; i++) {
            FollowFeed followFeed = items.get(i);
            followFeed.setRequestId(followFeedList.getRequestId());
            int feedType = followFeed.getFeedType();
            if (feedType != 5) {
                if (feedType != 65280) {
                    if (feedType != 65298) {
                        if (feedType == 65303) {
                            followFeed.setFeedType(65280);
                        }
                    } else {
                        Aweme awemeGenerateLiveAweme = generateLiveAweme(followFeed, followFeedList.getRequestId());
                        if (awemeGenerateLiveAweme != null) {
                            followFeed.setFeedType(65280);
                            followFeed.setAweme(awemeGenerateLiveAweme);
                        }
                    }
                } else {
                    Aweme aweme = followFeed.getAweme();
                    if (aweme != null) {
                        aweme.isFromSort = followFeed.isFromSort() ? 1 : 0;
                        aweme.shownOnOtherPages = followFeed.getShownOnOtherPages();
                    }
                }
            } else {
                Aweme awemeGenerateAwemeByVS = generateAwemeByVS(followFeed, followFeedList.getRequestId());
                if (awemeGenerateAwemeByVS != null) {
                    followFeed.setFeedType(65280);
                    followFeed.setAweme(awemeGenerateAwemeByVS);
                }
            }
            if (followFeed.getFeedType() == 65280) {
                Aweme aweme2 = followFeed.getAweme();
                if (C2397141Ilx.LIZIZ.LJJJJLI(aweme2)) {
                    AwemeRelationLabelCache.LJ(1, aweme2);
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme2);
                    if (awemeLLIIIZ != null) {
                        awemeLLIIIZ.setRequestId(followFeedList.getRequestId());
                    }
                    String aid2 = null;
                    if (awemeLLIIIZ != null && awemeLLIIIZ.getAuthor() != null && (author = awemeLLIIIZ.getAuthor()) != null) {
                        author.setRecommendReason(followFeed.getRecommendReason());
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    if (awemeLLIIIZ != null) {
                        aid = awemeLLIIIZ.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append('1');
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), followFeedList.getRequestId());
                    followFeed.setAweme(awemeLLIIIZ);
                    items.set(i, followFeed);
                    if (awemeLLIIIZ != null && awemeLLIIIZ.getAwemeType() == 13) {
                        Aweme forwardItem = awemeLLIIIZ.getForwardItem();
                        if (forwardItem != null) {
                            forwardItem.setRepostFromGroupId(awemeLLIIIZ.getAid());
                            forwardItem.setRepostFromUserId(awemeLLIIIZ.getAuthorUid());
                        }
                        Aweme awemeLLIIIZ2 = AwemeService.LJIJI().LLIIIZ(forwardItem);
                        IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        if (awemeLLIIIZ2 != null) {
                            aid2 = awemeLLIIIZ2.getAid();
                        }
                        sb2.append(aid2);
                        sb2.append('1');
                        iRequestIdServiceLJ2.LIZJ(i, StringBuilderCache.release(sb2), followFeedList.getRequestId());
                    }
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(c1020750cYoRequest, continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
