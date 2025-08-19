package com.ss.android.ugc.aweme.common;

import X.C1053770dQ4;
import X.C1122010fC8;
import X.C1654860t3Z;
import X.C1655490t4a;
import X.C1658570t9Y;
import X.C1658630t9e;
import X.C1666390tMA;
import X.C1668560tPf;
import X.C1699140uCz;
import X.C21629519e6;
import X.InterfaceC1054150dQg;
import X.InterfaceC1069600dpb;
import X.InterfaceC1345220l09;
import X.InterfaceC1658610t9c;
import X.InterfaceC202564147r;
import X.InterfaceC8240033r;
import X.InterfaceC8241033s;
import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.common.collect.Lists;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.util.StoryFeedParamHelper;
import com.ss.android.ugc.aweme.aggregation.story.experiment.ConsumeStoryInMomentExp;
import com.ss.android.ugc.aweme.aggregation.story.experiment.DisableCornerForMomentAndStory;
import com.ss.android.ugc.aweme.aggregation.story.experiment.EnterMomentFeedFromNotesBubbleExp;
import com.ss.android.ugc.aweme.aggregation.story.experiment.FamiliarStory24Settings;
import com.ss.android.ugc.aweme.aggregation.story.experiment.FamiliarStoryForwardTitleForFriendTabExp;
import com.ss.android.ugc.aweme.aggregation.story.experiment.MomentInteractionUnionExp;
import com.ss.android.ugc.aweme.aggregation.story.experiment.ShowStoryTextInSkylightExp;
import com.ss.android.ugc.aweme.aggregation.story.experiment.StoryMomentPostTimeShowConditionOptSettings;
import com.ss.android.ugc.aweme.aggregation.story.module.StoryTagModule;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.FriendRoomCommentMobParams;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pinch.module.FamiliarPinchModeWhiteListModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.shootguide.AwemePermissionCheck;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.slides.viewholder.FeedShareStoryPhotosViewHolder;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleExp;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleExpDowngrade;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import com.ss.android.ugc.aweme.story.reply.FeedStoryReplyModule;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS7S2300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class FamiliarFeedServiceImpl implements IFamiliarFeedService {
    public static volatile FamiliarFeedServiceImpl LIZ;

    public static FamiliarFeedServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FamiliarFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final IFamiliar24StoryService getFamiliar24StoryService() {
        return new IFamiliar24StoryService() { // from class: X.19VX
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final FeedStoryReplyModule LIZLLL() {
                return new FeedStoryReplyModule();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJII() {
                return ((Boolean) NewStoryNewStyleExpDowngrade.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIIZILJ() {
                Lazy lazy = EnterMomentFeedFromNotesBubbleExp.LIZ;
                return ((Boolean) EnterMomentFeedFromNotesBubbleExp.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final long LJIJI() {
                return C8294035t.LIZ().getLong("story_24_publish_timestamp", -1L);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final String LJIJJ() {
                Lazy lazy = FamiliarStoryForwardTitleForFriendTabExp.LIZ;
                return (String) FamiliarStoryForwardTitleForFriendTabExp.LIZ.getValue();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIL() {
                return C8293035s.LIZ().getBoolean("key_fusion_is_cf_story_new_style", false);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJJ() {
                Lazy lazy = DisableCornerForMomentAndStory.LIZ;
                return ((Boolean) DisableCornerForMomentAndStory.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final C19382710la LIZ() {
                C19VY c19vy = (C19VY) FamiliarStory24Settings.LIZIZ.getValue();
                if (c19vy != null) {
                    return c19vy.LIZJ();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LIZIZ() {
                if (!((Boolean) ConsumeStoryInMomentExp.LIZ.getValue()).booleanValue() || !C8293035s.LIZ().getBoolean("key_fusion_is_cf_story_new_style", false)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LIZJ() {
                if (!((Boolean) MomentInteractionUnionExp.LIZ.getValue()).booleanValue() || !C8293035s.LIZ().getBoolean("key_fusion_is_cf_story_new_style", false)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final String LJFF() {
                BrandService brandService = BrandService.INSTANCE;
                return brandService.getString(brandService.getString(ABManager.getInstance().getStringValue(true, "story_rebrand_repost_button_title", 31744, "转发到{social_brand}")));
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final String LJIILLIIL() {
                String strLIZ;
                C19VY c19vy = (C19VY) FamiliarStory24Settings.LIZIZ.getValue();
                if (c19vy == null || (strLIZ = c19vy.LIZ()) == null) {
                    return "";
                }
                return strLIZ;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final String LJIJ() {
                String strLIZIZ;
                C19VY c19vy = (C19VY) FamiliarStory24Settings.LIZIZ.getValue();
                if (c19vy == null || (strLIZIZ = c19vy.LIZIZ()) == null) {
                    return "";
                }
                return strLIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final String LJIJJLI() {
                String strLJ;
                C19VY c19vy = (C19VY) FamiliarStory24Settings.LIZIZ.getValue();
                if (c19vy == null || (strLJ = c19vy.LJ()) == null) {
                    return "%s 浏览";
                }
                return strLJ;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIIIIZZ() {
                if (!((Boolean) ShowStoryTextInSkylightExp.LIZ.getValue()).booleanValue() || !((Boolean) ConsumeStoryInMomentExp.LIZ.getValue()).booleanValue() || !C8293035s.LIZ().getBoolean("key_fusion_is_cf_story_new_style", false)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJI(Aweme aweme) {
                return !LJIIIZ(aweme);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIIIZ(Aweme aweme) {
                if (aweme != null && aweme.isStory() && aweme.is24Story == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIIL(Aweme aweme) {
                if (C21629519e6.LJJJZ(aweme)) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final StoryFeedPageParam LJJII(FeedParam feedParam) {
                DetailFeedParam detailFeedParam;
                if (!(feedParam instanceof StoryFeedDetailPageParam) || (detailFeedParam = (DetailFeedParam) feedParam) == null) {
                    return null;
                }
                return StoryFeedParamHelper.LIZIZ(detailFeedParam);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIILL(Aweme aweme) {
                if (!C21629519e6.LJJJZ(aweme) || !ABManager.getInstance().getBooleanValue(false, "story24_hide_right_interaction", 31744, false)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final Integer LJJI(FeedParam feedParam) {
                int i;
                if (feedParam == null || feedParam.getVideoType() != 24) {
                    return null;
                }
                if (feedParam.getPageType() == 1000) {
                    i = 5;
                } else {
                    i = 6;
                }
                return Integer.valueOf(i);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIIJ(QModel qModel) {
                VideoItemParams videoItemParams;
                Aweme aweme = null;
                if (qModel instanceof VideoItemParams) {
                    videoItemParams = (VideoItemParams) qModel;
                } else {
                    videoItemParams = null;
                }
                if (((Boolean) StoryMomentPostTimeShowConditionOptSettings.LIZ.getValue()).booleanValue()) {
                    if (videoItemParams != null) {
                        aweme = videoItemParams.getAweme();
                    }
                    return C21629519e6.LJJJZ(aweme);
                }
                return C21621719cq.LJIJ(qModel);
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIILIIL(Aweme aweme) {
                if (aweme == null) {
                    return false;
                }
                if (C21629519e6.LJIJI(aweme) && !LIZJ()) {
                    return true;
                }
                if ((!C21629519e6.LJJJZ(aweme) && !C21629519e6.LJIJI(aweme)) || ((Boolean) NewStoryNewStyleExpDowngrade.LIZ.getValue()).booleanValue()) {
                    return false;
                }
                if (!((Boolean) NewStoryNewStyleExp.LIZ.getValue()).booleanValue() && !C21629519e6.LJJIIJ(aweme)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final void LJIIJJI(FragmentActivity pendingFinishActivity, Function0 finishCallback) {
                Intrinsics.checkNotNullParameter(pendingFinishActivity, "pendingFinishActivity");
                Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
                ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(pendingFinishActivity, finishCallback) { // from class: X.0wYz
                    public final Activity a;
                    public final Function0<Unit> b;

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    {
                        Intrinsics.checkNotNullParameter(pendingFinishActivity, "pendingFinishActivity");
                        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
                        this.a = pendingFinishActivity;
                        this.b = finishCallback;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        Intent intent;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (!Intrinsics.areEqual(activity, this.a) && (intent = this.a.getIntent()) != null && intent.getBooleanExtra("is_story_moment_detail", false)) {
                            SocialLog socialLog = SocialLog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("activity created = ");
                            sb.append(activity);
                            sb.append(", pendingFinishActivity and will finish = ");
                            sb.append(this.a.getComponentName());
                            sb.append(" + ");
                            sb.append(this.a);
                            socialLog.LIZLLL("StoryDetailActivityCallback", StringBuilderCache.release(sb));
                            this.b.invoke();
                            ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                        }
                    }
                });
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIFFI(boolean r2, boolean r3) {
                /*
                    r1 = this;
                    java.lang.String r0 = com.ss.android.ugc.aweme.aggregation.story.util.Story24Helper.LIZ
                    if (r2 == 0) goto Lb
                    if (r3 == 0) goto L10
                    java.lang.String r0 = "host"
                L8:
                    com.ss.android.ugc.aweme.aggregation.story.util.Story24Helper.LIZ = r0
                    return
                Lb:
                    if (r3 == 0) goto L10
                    java.lang.String r0 = "guest"
                    goto L8
                L10:
                    java.lang.String r0 = "not_show"
                    goto L8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19VX.LJJIFFI(boolean, boolean):void");
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJ(Aweme aweme, String str) {
                if (C21621719cq.LJIILLIIL(aweme)) {
                    return false;
                }
                if (!C21629519e6.LJJJZ(aweme) && !C21629519e6.LJIJI(aweme)) {
                    return false;
                }
                if (ABManager.getInstance().getIntValue(false, "expose_story_moment_message_strategy", 31744, 0) != 2 && (ABManager.getInstance().getIntValue(false, "expose_story_moment_message_strategy", 31744, 0) != 1 || Intrinsics.areEqual(str, "homepage_hot"))) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJJIII(Aweme aweme, String str) {
                if (ABManager.getInstance().getIntValue(false, "hide_story_moment_favorite_strategy", 31744, 0) != 2 && (ABManager.getInstance().getIntValue(false, "hide_story_moment_favorite_strategy", 31744, 0) != 1 || Intrinsics.areEqual(str, "homepage_hot"))) {
                    return false;
                }
                if (!C21629519e6.LJJJZ(aweme) && !C21629519e6.LJIJI(aweme)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService
            public final boolean LJIILJJIL(Aweme aweme, String str, String str2) {
                String authorUid;
                if (Intrinsics.areEqual(str, "homepage_hot") || Intrinsics.areEqual(str, "homepage_nearby") || Intrinsics.areEqual(str, "homepage_follow") || str2 == null || !StringExtKt.isNotNullOrEmpty(str2)) {
                    return false;
                }
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (!Intrinsics.areEqual(str2, authorUid) || Intrinsics.areEqual(str2, AccountProxyService.userService().getCurUserId()) || !C21629519e6.LJJJZ(aweme)) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final InterfaceC1069600dpb getFamiliarFeedStaticsService() {
        return new InterfaceC1069600dpb() { // from class: X.0tE7
            @Override // X.InterfaceC1069600dpb
            public final String LJII(boolean z) {
                return z ? "graphic_detail" : "graphic_modalview";
            }

            @Override // X.InterfaceC1069600dpb
            public final boolean LJIIIZ(Aweme aweme) {
                return CommonAdDataBaseUtils.LJJJ(aweme);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
            @Override // X.InterfaceC1069600dpb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
                /*
                    r6 = this;
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>()
                    if (r7 == 0) goto L62
                    boolean r0 = X.C21629519e6.LJJJIL(r7)
                    if (r0 == 0) goto L62
                    java.util.List r0 = X.C1660490tCe.LIZIZ(r7)
                    r5 = 0
                    if (r0 == 0) goto L65
                    int r0 = r0.size()
                    if (r0 <= 0) goto L66
                    java.lang.String r4 = "1"
                L1c:
                    int r3 = r7.mediaType
                    java.lang.String r1 = "dynamic_cnt"
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    r2.put(r1, r0)
                    java.lang.String r0 = "is_dynamic_content"
                    r2.put(r0, r4)
                    java.lang.String r1 = "media_type"
                    java.lang.String r0 = java.lang.String.valueOf(r3)
                    r2.put(r1, r0)
                    java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r7.images
                    if (r0 == 0) goto L63
                    int r0 = r0.size()
                L3d:
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "pic_cnt"
                    r2.put(r0, r1)
                    java.lang.String r0 = r7.getDesc()
                    if (r0 == 0) goto L50
                    int r5 = r0.length()
                L50:
                    java.lang.String r1 = java.lang.String.valueOf(r5)
                    java.lang.String r0 = "text_length"
                    r2.put(r0, r1)
                    java.lang.String r1 = com.ss.android.ugc.aweme.util.AwemeUtilKt.LJI(r7)
                    java.lang.String r0 = "pic_ratio"
                    r2.put(r0, r1)
                L62:
                    return r2
                L63:
                    r0 = 0
                    goto L3d
                L65:
                    r0 = 0
                L66:
                    java.lang.String r4 = "0"
                    goto L1c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1661400tE7.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
            }

            @Override // X.InterfaceC1069600dpb
            public final void LJIIJ(C1655740t4z params) {
                Intrinsics.checkNotNullParameter(params, "params");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enter_method", params.LIZJ);
                eventMapBuilderNewBuilder.appendParam("group_id", params.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("author_id", params.LJ);
                eventMapBuilderNewBuilder.appendParam("is_video", params.LIZ);
                int i = params.LJFF;
                if (i != -1) {
                    eventMapBuilderNewBuilder.appendParam("fast_type", i);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_group_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "logMultiGroupSlide", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/MultiGroupSlideParams;)V", "0");
            }

            @Override // X.InterfaceC1069600dpb
            public final void LJIIIIZZ(C1661430tEA params) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(params, "params");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enter_method", params.LJFF);
                eventMapBuilderNewBuilder.appendParam("pic_cnt", params.LIZLLL);
                int i = 1;
                eventMapBuilderNewBuilder.appendParam("pic_location", params.LJ + 1);
                eventMapBuilderNewBuilder.appendParam("group_id", params.LIZJ);
                eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(params.LJI), params.LIZJ));
                eventMapBuilderNewBuilder.appendParam("text_length", params.LJIIIZ);
                Aweme aweme = params.LJIIJ;
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.mediaType);
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("media_type", numValueOf);
                Context currentActivity = params.LIZ;
                String str = params.LIZIZ;
                String str2 = params.LIZJ;
                if (currentActivity == null) {
                    currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                }
                C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1079320e5H.LIZIZ(currentActivity, str, str2), CollectionsKt__CollectionsKt.emptyList());
                C1028470clG.LIZ(eventMapBuilderNewBuilder, params.LJIIJ, "graphic_detail_finish", params.LIZIZ, true);
                Aweme aweme2 = params.LJIIJ;
                if (aweme2 == null || !AwemeUtilKt.isFromNotes(aweme2)) {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_note", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_detail_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "mobGraphicDetailFinish", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/SlidesDetailMobParams;)V", "0");
            }

            @Override // X.InterfaceC1069600dpb
            public final void LJI(Aweme aweme, String str, String str2) {
                String aid;
                String uid;
                int followStatus;
                String string;
                User author;
                User author2;
                HashMap map = new HashMap();
                String str3 = "";
                if (str == null) {
                    str = "";
                }
                map.put("enter_from", str);
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                map.put("group_id", aid);
                if (aweme == null || (author2 = aweme.getAuthor()) == null || (uid = author2.getUid()) == null) {
                    uid = "";
                }
                map.put("author_id", uid);
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    followStatus = author.getFollowStatus();
                } else {
                    followStatus = 0;
                }
                map.put("relation_tag", String.valueOf(followStatus));
                map.put("to_status", str2);
                map.put("from_page", "pinch_view");
                if (aweme != null && (string = Integer.valueOf(aweme.mediaType).toString()) != null) {
                    str3 = string;
                }
                map.put("media_type", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_detail_volume", map, "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "logSlidesDetailVolume", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final IFamiliarStoryService getFamiliarStoryService() {
        return C1666390tMA.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final IFeedMixService getFeedMixService() {
        return new IFeedMixService() { // from class: X.0tPe
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
            public final boolean isFeedMixAggregatedEnabled(Aweme aweme, String str) {
                if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(ActivityStack.getValidTopActivity(), str)) {
                    return C1699140uCz.LIZ(aweme, str);
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
            public final boolean isSpeedContinuationEnabled(String str, Aweme aweme) {
                if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(ActivityStack.getValidTopActivity(), str)) {
                    return C1699140uCz.LIZ(aweme, str);
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
            public final int getMixGroupStructOffset(String str, Aweme aweme) {
                boolean zLIZ;
                int i;
                MixStatisStruct mixStatisStruct;
                MixStatisStruct mixStatisStruct2;
                int i2 = 0;
                if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(ActivityStack.getValidTopActivity(), str)) {
                    zLIZ = C1699140uCz.LIZ(aweme, str);
                } else {
                    zLIZ = false;
                }
                if (!zLIZ || aweme == null) {
                    return -1;
                }
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo != null && (mixStatisStruct2 = mixInfo.statis) != null) {
                    i = (int) mixStatisStruct2.currentEpisode;
                } else {
                    i = 0;
                    if (aweme != null) {
                    }
                    if (i <= 0 && i2 > 0) {
                        if (i2 > 8) {
                            int i3 = i2 - i;
                            if (i3 <= 5) {
                                return (-1) + (8 - i3);
                            }
                            if (i > 3) {
                                return 2;
                            }
                        }
                        return (-1) + i;
                    }
                }
                MixStruct mixInfo2 = aweme.getMixInfo();
                if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
                    i2 = (int) mixStatisStruct.updatedToEpisode;
                }
                return i <= 0 ? -1 : -1;
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x008b A[PHI: r4
              0x008b: PHI (r4v1 int) = (r4v0 int), (r4v4 int), (r4v4 int) binds: [B:39:0x0088, B:21:0x003c, B:23:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFeedMixService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.model.Aweme handleInfiniteMixData(androidx.fragment.app.Fragment r10, java.lang.String r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, boolean r13) {
                /*
                    r9 = this;
                    r6 = 0
                    if (r10 == 0) goto L91
                    androidx.fragment.app.FragmentActivity r1 = r10.getActivity()
                L7:
                    com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
                    boolean r0 = r0.isUnderPinchDependentActivity(r1, r11)
                    r7 = 0
                    if (r0 == 0) goto L94
                    boolean r0 = X.C1699140uCz.LIZ(r12, r11)
                    if (r0 == 0) goto L94
                    boolean r0 = X.C1655490t4a.LIZIZ(r12)
                    if (r0 != 0) goto L94
                    if (r12 == 0) goto L94
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r12.m838clone()
                    if (r5 == 0) goto L8d
                    com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r12.getMixInfo()
                    r5.setMixInfo(r0)
                L2b:
                    com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r12.getMixInfo()
                    if (r0 == 0) goto L87
                    com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r0.statis
                    if (r0 == 0) goto L87
                    long r0 = r0.currentEpisode
                    int r4 = (int) r0
                L38:
                    com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r12.getMixInfo()
                    if (r0 == 0) goto L8b
                    com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r0.statis
                    if (r0 == 0) goto L8b
                    long r0 = r0.updatedToEpisode
                    int r3 = (int) r0
                L45:
                    if (r4 <= 0) goto L94
                    if (r3 <= 0) goto L94
                    com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct r8 = new com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct
                    r2 = 1
                    com.ss.android.ugc.aweme.feed.model.StoryStruct[] r1 = new com.ss.android.ugc.aweme.feed.model.StoryStruct[r2]
                    com.ss.android.ugc.aweme.feed.model.StoryStruct r0 = new com.ss.android.ugc.aweme.feed.model.StoryStruct
                    r0.<init>(r12, r7)
                    r1[r7] = r0
                    java.util.List r1 = kotlin.collections.CollectionsKt.mutableListOf(r1)
                    if (r13 == 0) goto L83
                    r0 = 1
                L5c:
                    r8.<init>(r1, r7, r0)
                    if (r12 == 0) goto L65
                    java.lang.String r6 = r12.getAid()
                L65:
                    r8.setRecommendAwemeId(r6)
                    long r0 = (long) r4
                    r8.setStartEpisode(r0)
                    long r0 = (long) r3
                    r8.setEndEpisode(r0)
                    r8.setPagingEnabled(r2)
                    r8.setFixedTotalCount(r13)
                    r8.setMixTotalCount(r3)
                    int r4 = r4 - r2
                    r8.setMixInitPosition(r4)
                    if (r5 == 0) goto L82
                    r5.setStoryGroup(r8)
                L82:
                    return r5
                L83:
                    int r7 = r4 + (-1)
                    r0 = r3
                    goto L5c
                L87:
                    r4 = 0
                    if (r12 == 0) goto L8b
                    goto L38
                L8b:
                    r3 = 0
                    goto L45
                L8d:
                    r5 = r6
                    if (r12 == 0) goto L94
                    goto L2b
                L91:
                    r1 = r6
                    goto L7
                L94:
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1668550tPe.handleInfiniteMixData(androidx.fragment.app.Fragment, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):com.ss.android.ugc.aweme.feed.model.Aweme");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final InterfaceC1345220l09 getShootGuideService() {
        return new InterfaceC1345220l09() { // from class: X.0ksl
            @Override // X.InterfaceC1345220l09
            public final void LIZ(String awemeId, final Function1<? super Boolean, Unit> allowDuetResult) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                Intrinsics.checkNotNullParameter(allowDuetResult, "allowDuetResult");
                AwemePermissionCheck.IAwemePermissionCheck iAwemePermissionCheck = AwemePermissionCheck.LIZ;
                AwemePermissionCheck.LIZ.checkIsAllow(awemeId, 1).enqueue(new Callback<C0O58>() { // from class: X.0O57
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<C0O58> call, Throwable th) {
                        allowDuetResult.invoke(Boolean.TRUE);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<C0O58> call, SsResponse<C0O58> ssResponse) {
                        boolean zLIZ;
                        C0O58 c0o58Body;
                        try {
                            Function1<Boolean, Unit> function1 = allowDuetResult;
                            if (ssResponse != null && (c0o58Body = ssResponse.body()) != null) {
                                zLIZ = c0o58Body.LIZ();
                            } else {
                                zLIZ = false;
                            }
                            function1.invoke(Boolean.valueOf(zLIZ));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.shootguide.AwemePermissionCheck$checkIsAllowDuet$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                            allowDuetResult.invoke(Boolean.TRUE);
                        }
                    }
                });
            }

            @Override // X.InterfaceC1345220l09
            public final boolean LJ(FragmentActivity activity, Aweme aweme) {
                List listLJFF;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (aweme == null || (listLJFF = FamiliarFeedUtil.LJFF(aweme)) == null || ((ArrayList) listLJFF).isEmpty()) {
                    return false;
                }
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS7S2300000_12("inspiration_page", "inspiration_page", (String) aweme, (Aweme) listLJFF, (List<? extends AVChallenge>) activity, (FragmentActivity) 2));
                return true;
            }

            @Override // X.InterfaceC1345220l09
            public final boolean LIZIZ(FragmentActivity activity, Aweme aweme) {
                Music music;
                String stickerIDs;
                InterfaceC1342010kuy interfaceC1342010kuyLIZIZ;
                boolean z;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (aweme != null) {
                    music = aweme.getMusic();
                    stickerIDs = aweme.getStickerIDs();
                } else {
                    music = null;
                    stickerIDs = null;
                }
                if (!C1338520kpL.LIZIZ(aweme, music, activity)) {
                    music = null;
                }
                if (stickerIDs == null || (interfaceC1342010kuyLIZIZ = ShareExtServiceImpl.LJJIJL().LIZIZ(activity, "inspiration_page", null)) == null) {
                    return false;
                }
                interfaceC1342010kuyLIZIZ.LJIIJJI("prop_auto");
                NewFaceStickerBean stickerEntranceInfo = aweme.getStickerEntranceInfo();
                if (stickerEntranceInfo != null && C424370Gdk.LIZ(stickerEntranceInfo)) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC1342010kuyLIZIZ.LJII(z);
                if (music != null) {
                    interfaceC1342010kuyLIZIZ.LIZ(music);
                }
                interfaceC1342010kuyLIZIZ.LJIJJLI();
                interfaceC1342010kuyLIZIZ.setEnterFrom("inspiration_page");
                interfaceC1342010kuyLIZIZ.LJIIL();
                interfaceC1342010kuyLIZIZ.setCreationId(FamiliarFeedUtil.LIZJ);
                interfaceC1342010kuyLIZIZ.setAweme(aweme);
                interfaceC1342010kuyLIZIZ.LIZJ(Lists.LIZ(stickerIDs), "inspiration_page", "reuse", false, 0, null, null);
                return true;
            }

            @Override // X.InterfaceC1345220l09
            public final boolean LIZJ(FragmentActivity activity, Aweme aweme) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (aweme == null) {
                    return false;
                }
                Music music = aweme.getMusic();
                if (!C1338520kpL.LIZIZ(aweme, music, activity)) {
                    music = null;
                }
                String str = aweme.getUploadMiscInfoStruct().mvThemeId;
                if (str == null || str.length() == 0) {
                    return false;
                }
                RecordConfig.Builder builder = new RecordConfig.Builder();
                builder.shootWay("inspiration_page");
                builder.creationId(FamiliarFeedUtil.LIZJ);
                builder.enterFrom("inspiration_page");
                builder.lastGroupId(aweme.getAid());
                InterfaceC1340650ksm interfaceC1340650ksmLJII = ShareExtServiceImpl.LJJIJL().LJII(activity, 9, builder.build());
                interfaceC1340650ksmLJII.LIZ(music);
                interfaceC1340650ksmLJII.LJI(AFLambdaS365S0000000_12.get$arr$(686));
                String str2 = aweme.getUploadMiscInfoStruct().mvThemeId;
                Intrinsics.checkNotNull(str2);
                interfaceC1340650ksmLJII.LJII(aweme.getUploadMiscInfoStruct().mvType, null, str2, "inspiration_page");
                return true;
            }

            @Override // X.InterfaceC1345220l09
            public final boolean LIZLLL(FragmentActivity activity, Aweme aweme) {
                Music music;
                IMusicService iMusicService;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (aweme != null) {
                    music = aweme.getMusic();
                } else {
                    music = null;
                }
                if (music == null || !AbstractC1347490l3o.LJIJ(aweme).booleanValue() || (iMusicService = (IMusicService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(IMusicService.class)) == null || !iMusicService.LIZ(music.convertToMusicModel(), activity, false)) {
                    return false;
                }
                C688270QsQ.LIZJ = "inspiration_page";
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS7S2300000_12(music, "inspiration_page", "inspiration_page", aweme, activity, 3));
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final Set<String> getFeedBottomGroupBarrageModeModuleNameSet() {
        return SetsKt__SetsJVMKt.setOf("FeedBottomGenericButtonActionModule");
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final Set<String> getFeedBottomGroupMusicCardModuleNameSet() {
        return SetsKt__SetsJVMKt.setOf("FeedBottomGenericButtonActionModule");
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final Map<String, FluxComponentId> getPinchModeWhiteListModule() {
        Lazy lazy = FamiliarPinchModeWhiteListModule.LIZ;
        return (HashMap) FamiliarPinchModeWhiteListModule.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isSocialProduceReverse() {
        if (SettingsManager.getInstance().getIntValue("social_produce_reverse", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final void onLive520RoomDetach() {
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().onLive520RoomDetach();
    }

    public static IFamiliarFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarFeedService.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final QGroupPresenter getFamiliarFeedGroupPresenter(final View view) {
        return new QGroupPresenter(view) { // from class: X.0drk
            public final View a;

            {
                this.a = view;
                add(FeedPinchService.INSTANCE.getStoryProgressCleanModePresenter(view));
                add(new C1075710dzS());
                add(new C818380Vwn() { // from class: X.0dzV

                    /* renamed from: m, reason: collision with root package name */
                    public final AObjectS162S0100000_24 f2914m = new AObjectS162S0100000_24(this, 15);
                    public final AObjectS162S0100000_24 n = new AObjectS162S0100000_24(this, 14);

                    @Override // X.C818380Vwn, X.C818150VwQ
                    public final void observeVM(Fragment fragment) {
                        QArchLiveData<C1075890dzk> qArchLiveData;
                        QLiveData<Integer> qLiveData;
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        super.observeVM(fragment);
                        C1655810t56 c1655810t56 = this.f;
                        if (c1655810t56 != null && (qLiveData = c1655810t56.z) != null) {
                            qLiveData.observe(fragment, this.f2914m);
                        }
                        C1655810t56 c1655810t562 = this.f;
                        if (c1655810t562 != null && (qArchLiveData = c1655810t562.s) != null) {
                            qArchLiveData.observe(fragment, this.n);
                        }
                    }
                });
                C19452010wl c19452010wl = C19452010wl.LIZIZ;
                add(c19452010wl.LJFF().LJFF());
                InteractionDiggPreloadPresenter interactionDiggPreloadPresenterLJIIJ = c19452010wl.LJFF().LJIIJ();
                if (interactionDiggPreloadPresenterLJIIJ != null) {
                    add(interactionDiggPreloadPresenterLJIIJ);
                }
                QIPresenter fTVideoInteractionPresenter = FamiliarTabService.INSTANCE.getFTVideoInteractionPresenter();
                if (fTVideoInteractionPresenter != null) {
                    add(fTVideoInteractionPresenter);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final QUIModule getStoryTagModule(int i) {
        return new StoryTagModule(i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isMixWrappedAweme(Aweme aweme) {
        return C1655490t4a.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final String replaceBrand(String str) {
        return BrandService.INSTANCE.getString(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final InterfaceC1658610t9c createStoryRepository(C1658570t9Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1658630t9e.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final void executeOperationInPadMode(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(operation);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final QIPresenter getFamiliarFeedPlayPresenter(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        return new C1654860t3Z(itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final InterfaceC8241033s getFeedShareStoryPhotosViewHolder(InterfaceC8240033r interfaceC8240033r) {
        if (interfaceC8240033r != null && (interfaceC8240033r instanceof VideoViewHolderProducerParams)) {
            return new FeedShareStoryPhotosViewHolder((VideoViewHolderProducerParams) interfaceC8240033r);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isFeedMixAggregatedAweme(Aweme aweme) {
        StoryGroupStruct storyGroup;
        if (aweme != null) {
            storyGroup = aweme.getStoryGroup();
        } else {
            storyGroup = null;
        }
        return storyGroup instanceof MixGroupStruct;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isFromFeedShareEventType(String str) {
        if (str != null && Intrinsics.areEqual(str, "livesdk_co_play")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean momentPhotoWithoutMusic(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        return C21629519e6.LJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean checkIsResourcePrepared(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!GeckoUtils.checkIsExists("digg_style_resource")) {
            return false;
        }
        return new File(C1122010fC8.LIZ(packageName)).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isFeedShareCurrentUserNotOperator(Fragment fragment) {
        if (fragment == 0 || !(fragment instanceof InterfaceC202564147r) || ((InterfaceC202564147r) fragment).yn()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean shouldHideCommentIcon(Aweme aweme) {
        if ((C21629519e6.LJIJI(aweme) && (aweme == null || aweme.cfCanComment != 1)) || (C21629519e6.LJJJZ(aweme) && aweme != null && aweme.storyDisableComment == 1)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isHideAwemeIntroInBarrageMode(Aweme aweme) {
        String str;
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        String str2;
        GuideBtnStruct guideBtnStruct;
        GuideBtnStruct guideBtnStruct2;
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = C1668560tPf.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("barrage_mode_show_generic_btn_config_list", String[].class, strArr);
        if (r0 != 0) {
            strArr = r0;
        }
        if (aweme != null && (guideBtnStruct2 = aweme.guideBtn) != null) {
            str = guideBtnStruct2.config;
        } else {
            str = null;
        }
        if (ArraysKt___ArraysKt.contains(strArr, str)) {
            return false;
        }
        if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null) {
            for (Object obj : storyList) {
                StoryStruct storyStruct = (StoryStruct) obj;
                SettingsManager settingsManager2 = SettingsManager.getInstance();
                String[] strArr2 = C1668560tPf.LIZ;
                ?? r02 = (Object[]) settingsManager2.getValueSafely("barrage_mode_show_generic_btn_config_list", String[].class, strArr2);
                if (r02 != 0) {
                    strArr2 = r02;
                }
                Aweme story = storyStruct.getStory();
                if (story != null && (guideBtnStruct = story.guideBtn) != null) {
                    str2 = guideBtnStruct.config;
                } else {
                    str2 = null;
                }
                if (ArraysKt___ArraysKt.contains(strArr2, str2)) {
                    if (obj != null) {
                        return false;
                    }
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isPinchMixAweme(Aweme aweme, String str) {
        return C1699140uCz.LIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isFeedMixAggregatedEnabled(String str, Aweme aweme) {
        if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(ActivityStack.getValidTopActivity(), str)) {
            return C1699140uCz.LIZ(aweme, str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isSlidesGalleryMode(Context context, String str) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        if (context != null) {
            fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        } else {
            fragmentActivityTryAsFragmentActivity = null;
        }
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivityTryAsFragmentActivity, str);
        if (pinchViewModel == null || !pinchViewModel.s30()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final String getDiggResourcePath(String packageName, String fileName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(File.separator);
        sb.append(fileName);
        return C1122010fC8.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean shouldShowDetailBottomReplyAction(FeedParam feedParam, Aweme aweme) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C21629519e6.LJJJJLL(aweme) && !MomentService.INSTANCE.LJJJJ(aweme) && Intrinsics.areEqual(feedParam.getEventType(), "close_friends_moment")) {
            if (C21629519e6.LJIJI(aweme) || C21629519e6.LJJJZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final void handleMixData(Aweme aweme, boolean z) {
        StoryGroupStruct storyGroup;
        int startEpisode;
        int endEpisode;
        if (C1655490t4a.LIZIZ(aweme)) {
            if (aweme != null) {
                storyGroup = aweme.getStoryGroup();
            } else {
                storyGroup = null;
            }
            Intrinsics.checkNotNull(storyGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
            MixGroupStruct mixGroupStruct = (MixGroupStruct) storyGroup;
            if (z) {
                startEpisode = 0;
            } else {
                startEpisode = (int) (mixGroupStruct.getStartEpisode() - 1);
            }
            mixGroupStruct.setOffset(startEpisode);
            if (z) {
                endEpisode = 1;
            } else {
                endEpisode = (int) mixGroupStruct.getEndEpisode();
            }
            mixGroupStruct.setTotal(endEpisode);
            mixGroupStruct.setFixedTotalCount(z);
            mixGroupStruct.setMixTotalCount((int) mixGroupStruct.getEndEpisode());
            mixGroupStruct.setMixInitPosition((int) (mixGroupStruct.getStartEpisode() - 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final boolean isEnableStoryCache(String str, int i, List<? extends Aweme> list, List<? extends Aweme> list2) {
        if (Intrinsics.areEqual(str, "close_friends_moment")) {
            return true;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (i2 <= i + 1 && i2 >= i - 1) {
                    arrayList.add(obj);
                }
                i2 = i3;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    for (Object obj2 : list2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        } else {
                            if (i4 < 2) {
                            }
                            i4 = i5;
                        }
                        arrayList2.add(obj2);
                        i4 = i5;
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (C21629519e6.LJJLIIIJLJLI(aweme) && aweme == next) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0dQe] */
    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public final void onCommentButtonClickIn520Room(Fragment fragment, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        long jLongValue;
        String str11 = str2;
        String str12 = str6;
        String str13 = str5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1053770dQ4 c1053770dQ4NewBuilder = FriendRoomCommentMobParams.newBuilder();
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        c1053770dQ4NewBuilder.LIZIZ = jLongValue;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        c1053770dQ4NewBuilder.LIZJ = jLongValue2;
        c1053770dQ4NewBuilder.LJ = str;
        String str14 = "";
        if (str11 == null) {
            str11 = "";
        }
        c1053770dQ4NewBuilder.LIZ = str11;
        c1053770dQ4NewBuilder.LIZLLL = str3;
        if (str13 == null) {
            str13 = "";
        }
        c1053770dQ4NewBuilder.LJFF = str13;
        if (str12 == null) {
            str12 = "";
        }
        c1053770dQ4NewBuilder.LJI = str12;
        c1053770dQ4NewBuilder.LJII = "click";
        c1053770dQ4NewBuilder.LJIIIIZZ = str7;
        c1053770dQ4NewBuilder.LJIIIZ = str8;
        c1053770dQ4NewBuilder.LJIIJ = str9;
        c1053770dQ4NewBuilder.LJIIJJI = str10;
        FriendRoomCommentMobParams friendRoomCommentMobParams = new FriendRoomCommentMobParams(c1053770dQ4NewBuilder, null);
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (str4 != null) {
            str14 = str4;
        }
        Intrinsics.checkNotNull(friendRoomCommentMobParams);
        commentServiceLLLL.LJJIIJZLJL(fragment, str, str14, friendRoomCommentMobParams, new InterfaceC1054150dQg() { // from class: X.0dQe
            @Override // X.InterfaceC1054150dQg
            public final void LIZ(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }
        });
    }
}
