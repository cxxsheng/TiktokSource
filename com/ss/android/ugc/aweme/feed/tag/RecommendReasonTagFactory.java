package com.ss.android.ugc.aweme.feed.tag;

import X.C14FR;
import X.C14FV;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLabelModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagContainerTemplate;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelTextInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class RecommendReasonTagFactory implements ICommonTagBusinessComponentFactory {
    public static volatile RecommendReasonTagFactory LIZ;

    public static RecommendReasonTagFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (RecommendReasonTagFactory.class) {
                if (LIZ == null) {
                    LIZ = new RecommendReasonTagFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return "recommend_follow_reason";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        return new C14FV() { // from class: X.14Fg
            @Override // X.C14FR
            public final void LJIIIZ(VideoItemParams videoItemParams) {
                Aweme aweme;
                boolean z;
                LabelContainer labelContainerLIZJ;
                List<LabelElement> list;
                LabelElement labelElement;
                String str;
                String str2;
                boolean z2;
                List<AwemeLabelModel> list2;
                AwemeRawAd awemeRawAdLIZIZ;
                List<LabelElement> list3;
                LabelElement labelElement2;
                String str3;
                String str4;
                LabelTextInfo labelTextInfo;
                List<LabelElement> list4;
                List<LabelElement> list5;
                FeedParam feedParamLJJ;
                String strLJIJJLI;
                HashMap<String, String> map;
                FamiliarModel familiarModel;
                ProfileToFeedDetailParam profileToFeedDetailParam;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    RelationService relationService = RelationService.INSTANCE;
                    List<AdLynxContainerModel> adLynxContainerModel = null;
                    String str5 = null;
                    adLynxContainerModel = null;
                    if (relationService.tagService().LIZLLL(videoItemParams)) {
                        String authorUid = aweme.getAuthorUid();
                        Map<String, FamiliarModel> mapLJI = C381700Er7.LIZIZ.LJI(new String[]{authorUid});
                        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
                        if ((feedParamLJJ2 == null || (profileToFeedDetailParam = feedParamLJJ2.getProfileToFeedDetailParam()) == null || (strLJIJJLI = profileToFeedDetailParam.getRecommendReasonFromPrevious()) == null) && ((feedParamLJJ = videoItemParams.LJJ()) == null || (map = feedParamLJJ.extra) == null || (strLJIJJLI = map.get("previous_recommend_reason")) == null || strLJIJJLI.length() <= 0)) {
                            strLJIJJLI = null;
                        }
                        if (TextUtils.isEmpty(strLJIJJLI) && mapLJI != null && (familiarModel = mapLJI.get(authorUid)) != null) {
                            strLJIJJLI = C19391710n2.LIZIZ.LJIJJLI(familiarModel.getRecommendTemplateStruct(), familiarModel.getRecommendReason(), familiarModel.getRecommendReasonData(), new RecommendReasonRevealParams(aweme.getAuthor()));
                        }
                        if (strLJIJJLI != null && strLJIJJLI.length() != 0 && (!C14F4.LJFF(aweme) || (SettingsManager.getInstance().getBooleanValue("fix_rec_user_video_tag_sync_bug", true) && C14F4.LJI(aweme, "recommend_follow_reason")))) {
                            C14F4.LIZ(aweme, C20351414dR.LIZ(strLJIJJLI, true));
                        }
                        C21621719cq.LJJIIZ(videoItemParams.getPageType(), aweme);
                    } else if (relationService.abService().LJIJ(videoItemParams.getEventType())) {
                        if (C14F4.LJI(aweme, "recommend_follow_reason")) {
                            C14F4.LJII(aweme, "recommend_follow_reason");
                            C21621719cq.LJJIIZ(videoItemParams.getPageType(), aweme);
                        } else {
                            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                            if (relationLabel != null && relationLabel.getType() == 5) {
                                relationLabel.setLabelInfo("");
                                C21621719cq.LJJIIZ(videoItemParams.getPageType(), aweme);
                            }
                        }
                    }
                    if (C14F4.LJI(aweme, "recommend_follow_reason")) {
                        LabelContainer labelContainerLIZJ2 = C14F4.LIZJ(aweme);
                        if (labelContainerLIZJ2 != null && labelContainerLIZJ2.template == TemplateTagContainerTemplate.TEXT.getValue() && (list5 = labelContainerLIZJ2.elements) != null && list5.size() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            LabelContainer labelContainerLIZJ3 = C14F4.LIZJ(aweme);
                            if (labelContainerLIZJ3 != null && (list4 = labelContainerLIZJ3.elements) != null) {
                                labelElement2 = (LabelElement) CollectionsKt___CollectionsKt.getOrNull(list4, 0);
                            } else {
                                labelElement2 = null;
                            }
                            Map mapLIZLLL = C14F4.LIZLLL(aweme);
                            if (labelElement2 != null) {
                                str3 = labelElement2.dataRef;
                            } else {
                                str3 = null;
                            }
                            LabelData labelData = (LabelData) ((LinkedHashMap) mapLIZLLL).get(str3);
                            if (labelData != null) {
                                str4 = labelData.recommendReason;
                            } else {
                                str4 = null;
                            }
                            String strLJIJJLI2 = C19391710n2.LIZIZ.LJIJJLI(aweme.recommendTemplate, str4, aweme.recommendReasonData, new RecommendReasonRevealParams(aweme.getAuthor()));
                            if (!Intrinsics.areEqual(strLJIJJLI2, str4)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("tryInsertRecommendReason replace singleLine recommendReasonFromServer = ");
                                sb.append(str4);
                                sb.append(", wrappedReason = ");
                                sb.append(strLJIJJLI2);
                                sb.append(",  aid = ");
                                sb.append(aweme.getAid());
                                ALog.i("RecommendReasonTagUtil", StringBuilderCache.release(sb));
                                if (labelElement2 != null && (labelTextInfo = labelElement2.text) != null) {
                                    labelTextInfo.content = strLJIJJLI2;
                                }
                                Map mapLIZLLL2 = C14F4.LIZLLL(aweme);
                                if (labelElement2 != null) {
                                    str5 = labelElement2.dataRef;
                                }
                                LabelData labelData2 = (LabelData) ((LinkedHashMap) mapLIZLLL2).get(str5);
                                if (labelData2 != null) {
                                    labelData2.recommendReason = strLJIJJLI2;
                                }
                            }
                        } else {
                            Aweme aweme2 = videoItemParams.getAweme();
                            if (aweme2 != null && (labelContainerLIZJ = C14F4.LIZJ(aweme2)) != null && labelContainerLIZJ.template == TemplateTagContainerTemplate.IMAGE_TEXT.getValue() && (list = labelContainerLIZJ.elements) != null && list.size() == 2) {
                                LabelContainer labelContainerLIZJ4 = C14F4.LIZJ(aweme);
                                if (labelContainerLIZJ4 != null && (list3 = labelContainerLIZJ4.elements) != null) {
                                    labelElement = (LabelElement) CollectionsKt___CollectionsKt.getOrNull(list3, 1);
                                } else {
                                    labelElement = null;
                                }
                                Map mapLIZLLL3 = C14F4.LIZLLL(aweme);
                                if (labelElement != null) {
                                    str = labelElement.dataRef;
                                } else {
                                    str = null;
                                }
                                LabelData labelData3 = (LabelData) ((LinkedHashMap) mapLIZLLL3).get(str);
                                if (labelData3 != null) {
                                    str2 = labelData3.recommendReason;
                                } else {
                                    str2 = null;
                                }
                                C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                                String strLJIJJLI3 = c19391710n2.LJIJJLI(aweme.recommendTemplate, str2, aweme.recommendReasonData, new RecommendReasonRevealParams(aweme.getAuthor()));
                                Aweme aweme3 = videoItemParams.getAweme();
                                if (strLJIJJLI3 != null && !StringsKt__StringsKt.isBlank(strLJIJJLI3)) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    RelationLog.i("UnFollowFamiliarVideoTagHelper", "isAddAvatars: text is blank");
                                } else if (c19391710n2.LJIJJ().LIZIZ(strLJIJJLI3)) {
                                    RelationLog.i("UnFollowFamiliarVideoTagHelper", "isAddAvatars: CompatReason");
                                } else if (!relationService.isUnFollowFamiliarVideo(aweme3, videoItemParams.getEventType())) {
                                    RelationLog.i("UnFollowFamiliarVideoTagHelper", "isAddAvatars: not UnFollowFamiliarVideo");
                                } else {
                                    Aweme aweme4 = videoItemParams.getAweme();
                                    if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                                        adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
                                    }
                                    if (C1567550qmk.LIZ(adLynxContainerModel) == null) {
                                        Aweme aweme5 = videoItemParams.getAweme();
                                        if (aweme5 != null && (list2 = aweme5.videoLabels) != null && !list2.isEmpty()) {
                                            RelationLog.i("UnFollowFamiliarVideoTagHelper", "isAddAvatars: labelModelList not empty");
                                        } else if (aweme3 == null || !C14F4.LJI(aweme3, "recommend_follow_reason")) {
                                            RelationLog.i("UnFollowFamiliarVideoTagHelper", "isAddAvatars: type != TYPE_RECOMMEND_FOLLOW");
                                        }
                                    } else {
                                        RelationLog.i("UnFollowFamiliarVideoTagHelper", "isAddAvatars: not show on ad");
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("tryInsertRecommendReason downgrade avatar style recommendReasonFromServer = ");
                                sb2.append(str2);
                                sb2.append(", wrappedReason = ");
                                sb2.append(strLJIJJLI3);
                                sb2.append(",  aid = ");
                                sb2.append(aweme.getAid());
                                ALog.i("RecommendReasonTagUtil", StringBuilderCache.release(sb2));
                                C14F4.LIZ(aweme, C20351414dR.LIZ(strLJIJJLI3, false));
                            }
                        }
                    }
                    if (relationService.abService().LJIJ(videoItemParams.getEventType()) && C14F4.LJI(aweme, "recommend_follow_reason") && !relationService.feedService().LJIILJJIL(new C19423210s7(videoItemParams.getAweme(), videoItemParams.getEventType(), videoItemParams.LJJ(), relationService.feedService().LJIJI(videoItemParams.fragment, videoItemParams.getAweme())))) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("tryInsertRecommendReason remove label even if server sends it, aid = ");
                        sb3.append(aweme.getAid());
                        ALog.i("RecommendReasonTagUtil", StringBuilderCache.release(sb3));
                        C14F4.LJII(aweme, "recommend_follow_reason");
                        C21621719cq.LJJIIZ(videoItemParams.getPageType(), aweme);
                    }
                }
            }

            @Override // X.C14FV, X.C14FR
            public final void LJII(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
                super.LJII(ability, labelCandidate);
                HashSet<String> hashSet = TagLayout.n;
                VideoItemParams videoItemParamsLIZIZ = ability.LIZIZ();
                if (videoItemParamsLIZIZ != null && (aweme = videoItemParamsLIZIZ.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                hashSet.add(aid);
            }

            @Override // X.C14FR
            public final void LIZLLL(CommonFeedTagManager ability, C19422910s4 event) {
                Aweme aweme;
                int pageType;
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(event, "event");
                VideoItemParams videoItemParamsLIZIZ = ability.LIZIZ();
                if (videoItemParamsLIZIZ != null && (aweme = videoItemParamsLIZIZ.getAweme()) != null && Intrinsics.areEqual(aweme.getAuthorUid(), event.LIZ)) {
                    if (!C14F4.LJI(aweme, "recommend_follow_reason") && (aweme.getRelationLabel() != null || C14F4.LJFF(aweme))) {
                        return;
                    }
                    RelationService relationService = RelationService.INSTANCE;
                    if (relationService.feedService().LJIILJJIL(new C19423210s7(aweme, videoItemParamsLIZIZ.getEventType(), videoItemParamsLIZIZ.LJJ(), relationService.feedService().LJIJI(videoItemParamsLIZIZ.fragment, aweme)))) {
                        return;
                    }
                    C14F4.LJII(aweme, "recommend_follow_reason");
                    ability.LJI();
                    FeedParam feedParamLJJ = videoItemParamsLIZIZ.LJJ();
                    if (feedParamLJJ != null) {
                        pageType = feedParamLJJ.getPageType();
                    } else {
                        pageType = -1;
                    }
                    C21621719cq.LJJIIZ(pageType, aweme);
                }
            }

            @Override // X.C14FR
            public final void LJ(CommonFeedTagManager ability, FollowStatus status) {
                Aweme aweme;
                String authorUid;
                int pageType;
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(status, "status");
                VideoItemParams videoItemParamsLIZIZ = ability.LIZIZ();
                if (videoItemParamsLIZIZ == null || (aweme = videoItemParamsLIZIZ.getAweme()) == null) {
                    return;
                }
                Aweme aweme2 = videoItemParamsLIZIZ.getAweme();
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (Intrinsics.areEqual(authorUid, status.getUserId())) {
                    if (!C14F4.LJI(aweme, "recommend_follow_reason") && (aweme.getRelationLabel() != null || C14F4.LJFF(aweme))) {
                        return;
                    }
                    if (status.getFollowStatus() != 1 && status.getFollowStatus() != 2) {
                        return;
                    }
                    C14F4.LJII(aweme, "recommend_follow_reason");
                    ability.LJI();
                    FeedParam feedParamLJJ = videoItemParamsLIZIZ.LJJ();
                    if (feedParamLJJ != null) {
                        pageType = feedParamLJJ.getPageType();
                    } else {
                        pageType = -1;
                    }
                    C21621719cq.LJJIIZ(pageType, aweme);
                }
            }

            @Override // X.C14FV, X.C14FR
            public final boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
                boolean zLJIIL = super.LJIIL(aweme, str, labelCandidate);
                if (aweme != null) {
                    boolValueOf = Boolean.valueOf(aweme.hideRecommendReason);
                } else {
                    boolValueOf = null;
                }
                boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visible: superCheckResult=");
                sb.append(zLJIIL);
                sb.append(", hideRecReason=");
                sb.append(zLIZLLL);
                RelationLog.i("RecommendReasonTagComponent", StringBuilderCache.release(sb));
                if (zLJIIL && !zLIZLLL) {
                    return true;
                }
                return false;
            }
        };
    }
}
