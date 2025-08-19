package com.ss.android.ugc.aweme.creation;

import X.C02ZG;
import X.C0L6C;
import X.C0TDB;
import X.C1FTD;
import X.C1IUQ;
import X.C1IUS;
import X.C2317371Fga;
import X.C701690RXo;
import X.C747830TFa;
import X.C748930TJg;
import android.content.Intent;
import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.DualCameraCompat;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PoiRateInfo;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPublishMobData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStructHelper;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.PoiInfo;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.publish.DownloadAwemeDefaultType;
import com.ss.ugc.aweme.creation.publish.DualCamera;
import com.ss.ugc.aweme.creation.publish.Hotspot;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.PermissionType;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class ComposerExt {
    public static final User LJIILL(com.ss.ugc.aweme.creation.base.User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        User user2 = new User();
        user2.setUid(user.getUserId());
        user2.setSecUid(user.getSecUserId());
        user2.setNickname(user.getNickname());
        user2.setFollowStatus(user.getFollowStatus());
        return user2;
    }

    public static final TextExtraStruct LJIILJJIL(TextExtra textExtra) {
        String userId;
        String userId2;
        Intrinsics.checkNotNullParameter(textExtra, "<this>");
        int i = C0L6C.LIZ[textExtra.getType().ordinal()];
        String str = "";
        String secUserId = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                int start = textExtra.getStart();
                int end = textExtra.getEnd();
                com.ss.ugc.aweme.creation.base.User user = textExtra.getUser();
                if (user != null && (userId2 = user.getUserId()) != null) {
                    str = userId2;
                }
                com.ss.ugc.aweme.creation.base.User user2 = textExtra.getUser();
                if (user2 != null) {
                    secUserId = user2.getSecUserId();
                }
                return AVTextExtraStructHelper.LIZIZ(start, end, str, secUserId, textExtra.getAwemeid());
            }
            int start2 = textExtra.getStart();
            int end2 = textExtra.getEnd();
            String hashtag = textExtra.getHashtag();
            if (hashtag != null) {
                str = hashtag;
            }
            return AVTextExtraStructHelper.LIZLLL(start2, end2, str);
        }
        int start3 = textExtra.getStart();
        int end3 = textExtra.getEnd();
        com.ss.ugc.aweme.creation.base.User user3 = textExtra.getUser();
        if (user3 != null && (userId = user3.getUserId()) != null) {
            str = userId;
        }
        com.ss.ugc.aweme.creation.base.User user4 = textExtra.getUser();
        if (user4 != null) {
            secUserId = user4.getSecUserId();
        }
        return AVTextExtraStructHelper.LIZ(start3, end3, str, secUserId);
    }

    public static final Anchor LJFF(com.ss.ugc.aweme.creation.publish.Anchor anchor) {
        boolean z;
        Intrinsics.checkNotNullParameter(anchor, "<this>");
        Anchor anchor2 = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor2.setId(anchor.getId());
        anchor2.setType(anchor.getType());
        anchor2.setTitle(anchor.getTitle());
        anchor2.setTag(anchor.getTag());
        anchor2.setContent(anchor.getContent());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(anchor.getPublishParams());
        anchor2.setPublishParams(linkedHashMap);
        anchor2.setAnchorTrackParams(anchor.getAnchorTrackParams());
        String icon = anchor.getIcon();
        int iIntValue = 0;
        UrlModel urlModel = null;
        if (icon != null) {
            if (icon.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(icon));
            }
        }
        anchor2.setIcon(urlModel);
        Integer source = anchor.getSource();
        if (source != null) {
            iIntValue = source.intValue();
        }
        anchor2.setSource(iIntValue);
        if (anchor instanceof AnchorCompat) {
            AnchorCompat anchorCompat = (AnchorCompat) anchor;
            if (anchorCompat.getAnchorUrlIcon() != null) {
                anchor2.setIcon(anchorCompat.getAnchorUrlIcon());
            }
            anchor2.setMpUrl(anchorCompat.getMpUrl());
            anchor2.setOpenUrl(anchorCompat.getOpenUrl());
            anchor2.setWebUrl(anchorCompat.getWebUrl());
        }
        anchor2.setFrom("outer_add");
        return anchor2;
    }

    public static final Deferred LIZJ(Function1 function1, CoroutineScope coroutineScope) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ComposerExt$genAsync$1(function1, null), 3, null);
    }

    public static final void LIZLLL(String str, final Continuation<? super AVChallenge> continuation) {
        if (str != null) {
            C2317371Fga.LIZLLL.LJFF(str, new Consumer() { // from class: X.0KJp
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    Continuation<AVChallenge> continuation2 = continuation;
                    Result.m1866constructorimpl(obj);
                    continuation2.resumeWith(obj);
                }
            });
        }
    }

    public static final String LJ(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            return str2;
        }
        if (StringsKt__StringsKt.isBlank(str2) || str.length() > str2.length()) {
            return str;
        }
        return str2;
    }

    public static final void LJIIJ(EditComposerCompat editComposerCompat, VideoPublishEditModel videoPublishEditModel) {
        String creationId;
        Intrinsics.checkNotNullParameter(editComposerCompat, "<this>");
        if (videoPublishEditModel == null) {
            videoPublishEditModel = new VideoPublishEditModel();
        }
        EditComposerBasicInfo basicInfo = editComposerCompat.getBasicInfo();
        EditUiConfigSessionReference editUiConfigSessionReference = null;
        if (basicInfo != null && (creationId = basicInfo.getCreationId()) != null && !StringsKt__StringsKt.isBlank(creationId)) {
            EditComposerBasicInfo basicInfo2 = editComposerCompat.getBasicInfo();
            Intrinsics.checkNotNull(basicInfo2);
            String creationId2 = basicInfo2.getCreationId();
            Intrinsics.checkNotNull(creationId2);
            EditUiConfigSessionReference editUiConfigSessionReference2 = (EditUiConfigSessionReference) C02ZG.LIZ(creationId2, EditUiConfigSessionReference.class);
            if (Intrinsics.areEqual(editUiConfigSessionReference2.getSessionId(), creationId2)) {
                editUiConfigSessionReference = editUiConfigSessionReference2;
            }
        }
        videoPublishEditModel.editUiConfig = editUiConfigSessionReference;
    }

    public static final CreationData LJI(CreationData creationData, BizData bizData) {
        int iIntValue;
        Integer intOrNull;
        BizDataCompat bizDataCompat;
        BizData externalBizData;
        CreationData creationData2 = creationData;
        Intrinsics.checkNotNullParameter(bizData, "<this>");
        if (creationData2 == null) {
            creationData2 = new CreationData();
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (externalBizData = bizDataCompat.getExternalBizData()) != null) {
            bizData.setEnterFrom(externalBizData.getEnterFrom());
            bizData.setShootWay(externalBizData.getShootWay());
            bizData.setContentType(externalBizData.getContentType());
            bizData.setCategoryDa(externalBizData.getCategoryDa());
            bizData.setActivity(externalBizData.getActivity());
        }
        Integer categoryDa = bizData.getCategoryDa();
        if (categoryDa != null) {
            creationData2.getPublishModel().setCategoryDa(categoryDa.intValue());
        }
        String shootWay = bizData.getShootWay();
        if (shootWay != null && (!StringsKt__StringsKt.isBlank(shootWay))) {
            creationData2.getEditReportModel().setShootWay(shootWay);
        }
        String enterFrom = bizData.getEnterFrom();
        if (enterFrom != null && (!StringsKt__StringsKt.isBlank(enterFrom))) {
            creationData2.getEditReportModel().setEnterFrom(enterFrom);
        }
        String contentType = bizData.getContentType();
        if (contentType != null && (!StringsKt__StringsKt.isBlank(contentType))) {
            creationData2.getEditReportModel().setContentType(contentType);
        }
        String enterMethod = bizData.getEnterMethod();
        if (enterMethod != null && (!StringsKt__StringsKt.isBlank(enterMethod))) {
            creationData2.getEditReportModel().setEnterMethod(enterMethod);
        }
        if (bizData.getNeedUploadAudioFrames() != null) {
            InfiniSecurityData safeData = creationData2.getSafeData();
            Boolean needUploadAudioFrames = bizData.getNeedUploadAudioFrames();
            Intrinsics.checkNotNull(needUploadAudioFrames);
            safeData.setNeedUploadAudioFrame(needUploadAudioFrames.booleanValue());
        }
        Map<String, String> publishTrackJson = bizData.getPublishTrackJson();
        if (!publishTrackJson.isEmpty()) {
            InfiniPublishMobData publishMobData = creationData2.getPublishMobData();
            Map<String, String> publishTrackJson2 = creationData2.getPublishMobData().getPublishTrackJson();
            if (publishTrackJson2 == null) {
                publishTrackJson2 = new HashMap<>();
            }
            publishTrackJson2.putAll(publishTrackJson);
            publishMobData.setPublishTrackJson(publishTrackJson2);
        }
        String musicPublishFrom = bizData.getMusicPublishFrom();
        if (musicPublishFrom != null && (!StringsKt__StringsKt.isBlank(musicPublishFrom))) {
            creationData2.getEditReportModel().setMusicPublishFrom(musicPublishFrom);
        }
        Activity activity = bizData.getActivity();
        if (activity != null) {
            EditReportModel editReportModel = creationData2.getEditReportModel();
            String activityMobJson = activity.getActivityMobJson();
            if (activityMobJson != null && !StringsKt__StringsKt.isBlank(activityMobJson)) {
                editReportModel.setActivityMobJson(LJ(editReportModel.getActivityMobJson(), activity.getActivityMobJson()));
            }
            String activityFeedJson = activity.getActivityFeedJson();
            if (activityFeedJson != null && !StringsKt__StringsKt.isBlank(activityFeedJson)) {
                editReportModel.setActivityFeedJson(LJ(editReportModel.getActivityFeedJson(), activity.getActivityFeedJson()));
            }
            String activityExtraJson = activity.getActivityExtraJson();
            if (activityExtraJson != null && !StringsKt__StringsKt.isBlank(activityExtraJson)) {
                editReportModel.setActivityExtraJson(LJ(editReportModel.getActivityExtraJson(), activity.getActivityExtraJson()));
            }
            EditContextModel editContextModel = creationData2.getEditContextModel();
            String activityVideoType = activity.getActivityVideoType();
            if (activityVideoType != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(activityVideoType)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            editContextModel.setActivityVideoType(iIntValue);
        }
        PoiInfo poi = bizData.getPoi();
        if (poi != null) {
            POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
            pOIModel.setPoiId(poi.getPoiId());
            pOIModel.setSelectPoiName(poi.getPoiName());
            pOIModel.setSelectPoiId(poi.getPoiId());
            pOIModel.setAlbumWithCamera(poi.getAlbumWithCamera());
            creationData2.setPOIModel(pOIModel);
        }
        return creationData2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5, com.ss.ugc.aweme.creation.publish.PublishComposer r6) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.creation.ComposerExt.LJII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.ugc.aweme.creation.publish.PublishComposer):void");
    }

    public static final VideoPublishEditModel LJIIIZ(BizData bizData, VideoPublishEditModel videoPublishEditModel) {
        int iIntValue;
        Integer intOrNull;
        VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
        Intrinsics.checkNotNullParameter(bizData, "<this>");
        if (videoPublishEditModel2 == null) {
            videoPublishEditModel2 = new VideoPublishEditModel();
        }
        Integer categoryDa = bizData.getCategoryDa();
        if (categoryDa != null) {
            videoPublishEditModel2.categoryDa = categoryDa.intValue();
        }
        String shootWay = bizData.getShootWay();
        if (shootWay != null && (!StringsKt__StringsKt.isBlank(shootWay))) {
            videoPublishEditModel2.getEditReportModel().setShootWay(shootWay);
        }
        String enterFrom = bizData.getEnterFrom();
        if (enterFrom != null && (!StringsKt__StringsKt.isBlank(enterFrom))) {
            videoPublishEditModel2.getEditReportModel().setEnterFrom(enterFrom);
        }
        String contentType = bizData.getContentType();
        if (contentType != null && (!StringsKt__StringsKt.isBlank(contentType))) {
            videoPublishEditModel2.getEditReportModel().setContentType(contentType);
        }
        String enterMethod = bizData.getEnterMethod();
        if (enterMethod != null && (!StringsKt__StringsKt.isBlank(enterMethod))) {
            videoPublishEditModel2.getEditReportModel().setEnterMethod(enterMethod);
        }
        String contentSource = bizData.getContentSource();
        if (contentSource != null && (!StringsKt__StringsKt.isBlank(contentSource))) {
            videoPublishEditModel2.getEditReportModel().setContentSource(contentSource);
        }
        videoPublishEditModel2.setNeedUploadAudioFrame(Intrinsics.areEqual(bizData.getNeedUploadAudioFrames(), Boolean.TRUE));
        Map<String, String> publishTrackJson = bizData.getPublishTrackJson();
        if (!publishTrackJson.isEmpty()) {
            Map<String, String> publishTrackJson2 = videoPublishEditModel2.getPublishTrackJson();
            if (publishTrackJson2 == null) {
                publishTrackJson2 = new HashMap<>();
            }
            publishTrackJson2.putAll(publishTrackJson);
            videoPublishEditModel2.setPublishTrackJson(publishTrackJson2);
        }
        String musicPublishFrom = bizData.getMusicPublishFrom();
        if (musicPublishFrom != null && (!StringsKt__StringsKt.isBlank(musicPublishFrom))) {
            videoPublishEditModel2.getEditReportModel().setMusicPublishFrom(musicPublishFrom);
        }
        Activity activity = bizData.getActivity();
        if (activity != null) {
            EditReportModel editReportModel = videoPublishEditModel2.getEditReportModel();
            String activityMobJson = activity.getActivityMobJson();
            if (activityMobJson != null && !StringsKt__StringsKt.isBlank(activityMobJson)) {
                editReportModel.setActivityMobJson(LJ(editReportModel.getActivityMobJson(), activity.getActivityMobJson()));
            }
            String activityFeedJson = activity.getActivityFeedJson();
            if (activityFeedJson != null && !StringsKt__StringsKt.isBlank(activityFeedJson)) {
                editReportModel.setActivityFeedJson(LJ(editReportModel.getActivityFeedJson(), activity.getActivityFeedJson()));
            }
            String activityExtraJson = activity.getActivityExtraJson();
            if (activityExtraJson != null && !StringsKt__StringsKt.isBlank(activityExtraJson)) {
                editReportModel.setActivityExtraJson(LJ(editReportModel.getActivityExtraJson(), activity.getActivityExtraJson()));
            }
            String activityVideoType = activity.getActivityVideoType();
            if (activityVideoType != null && !StringsKt__StringsKt.isBlank(activityVideoType)) {
                EditContextModel editContextModel = videoPublishEditModel2.getEditContextModel();
                String activityVideoType2 = activity.getActivityVideoType();
                if (activityVideoType2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(activityVideoType2)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                editContextModel.setActivityVideoType(iIntValue);
            }
        }
        PoiInfo poi = bizData.getPoi();
        if (poi != null) {
            POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
            pOIModel.setPoiId(poi.getPoiId());
            pOIModel.setSelectPoiName(poi.getPoiName());
            pOIModel.setSelectPoiId(poi.getPoiId());
            videoPublishEditModel2.setPOIModel(pOIModel);
        }
        return videoPublishEditModel2;
    }

    public static final void LJIIL(PublishComposer publishComposer, VideoPublishEditModel videoPublishEditModel) {
        DualCameraCompat dualCameraCompat;
        boolean noLanding;
        Intrinsics.checkNotNullParameter(publishComposer, "<this>");
        if (videoPublishEditModel == null) {
            videoPublishEditModel = new VideoPublishEditModel();
        }
        Text text = publishComposer.getText();
        if (text != null) {
            videoPublishEditModel.getPublishModel().setTitle(text.getTitle());
            videoPublishEditModel.getPublishModel().setText(text.getBody());
            PublishModel publishModel = videoPublishEditModel.getPublishModel();
            List<TextExtra> extra = text.getExtra();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = extra.iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStructLJIILJJIL = LJIILJJIL((TextExtra) it.next());
                if (textExtraStructLJIILJJIL != null) {
                    arrayList.add(textExtraStructLJIILJJIL);
                }
            }
            publishModel.setTextExtra(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        }
        com.ss.ugc.aweme.creation.publish.Anchor anchor = publishComposer.getAnchor();
        if (anchor != null) {
            if (anchor.isCommerceAnchor()) {
                videoPublishEditModel.getCommerceModel().setAnchor(LJFF(anchor));
            } else {
                videoPublishEditModel.getEditReportModel().setNonCommerceAnchor(LJFF(anchor));
            }
        }
        EditPermissionModel editPermissionModelLJIILIIL = LJIILIIL(videoPublishEditModel, publishComposer.getPermission(), publishComposer.getSettings());
        if (editPermissionModelLJIILIIL != null) {
            videoPublishEditModel.setEditPermissionModel(editPermissionModelLJIILIIL, AwemePermissionModifierTag.PUBLISH_COMPOSE_INIT);
        }
        LandingStrategy landingStrategy = publishComposer.getLandingStrategy();
        if (landingStrategy != null) {
            videoPublishEditModel.getEditReportModel().setPublishNoLanding(landingStrategy.getNoLanding());
            if (landingStrategy instanceof LandingStrategyCompat) {
                EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
                if (editReportModel != null) {
                    editReportModel.setDraftNoLanding(((LandingStrategyCompat) landingStrategy).getNoLandingForDraft());
                }
                Boolean noLandingForDraft = ((LandingStrategyCompat) landingStrategy).getNoLandingForDraft();
                if (noLandingForDraft != null) {
                    noLanding = noLandingForDraft.booleanValue();
                } else {
                    noLanding = landingStrategy.getNoLanding();
                }
                if (noLanding && videoPublishEditModel.getEditReportModel().getPublishNoLandingStack() == null) {
                    videoPublishEditModel.getEditReportModel().setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(landingStrategy.getScheme()));
                }
            } else if (landingStrategy.getNoLanding() && videoPublishEditModel.getEditReportModel().getPublishNoLandingStack() == null) {
                videoPublishEditModel.getEditReportModel().setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(landingStrategy.getScheme()));
            }
        }
        Hotspot hotspot = publishComposer.getHotspot();
        if (hotspot != null) {
            videoPublishEditModel.getCommerceModel().setRelatedHotSentence(hotspot.getKeyword());
            videoPublishEditModel.getCommerceModel().setSentenceId(hotspot.getHotspotId());
            videoPublishEditModel.hotSpotTag = hotspot.getKeyword();
            videoPublishEditModel.hotSpotSentence = hotspot.getHotspotId();
            videoPublishEditModel.sentenceId = hotspot.getHotspotId();
        }
        DualCamera dualCamera = publishComposer.getDualCamera();
        if (dualCamera != null) {
            videoPublishEditModel.getPublishModel().setDualCamera(dualCamera.isDualCamera());
        }
        DualCamera dualCamera2 = publishComposer.getDualCamera();
        Integer nowPostType = null;
        if ((dualCamera2 instanceof DualCameraCompat) && (dualCameraCompat = (DualCameraCompat) dualCamera2) != null) {
            nowPostType = dualCameraCompat.getNowPostType();
        }
        videoPublishEditModel.getPublishModel().setNowPostType(nowPostType);
    }

    public static final void LIZ(PublishComposer publishComposer, CreationData creationData, Function2<? super AVChallenge, ? super List<? extends AVChallenge>, Unit> callback) {
        Intrinsics.checkNotNullParameter(publishComposer, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ComposerExt$creationDataAddChallenge$1(publishComposer, creationData, callback, null), 3, null);
    }

    public static final void LIZIZ(PublishComposer publishComposer, VideoPublishEditModel model, Function2<? super AVChallenge, ? super List<? extends AVChallenge>, Unit> callback) {
        Intrinsics.checkNotNullParameter(publishComposer, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ComposerExt$editModelAddChallenge$1(publishComposer, model, callback, null), 3, null);
    }

    @Deprecated(message = "兼容旧数据结构", replaceWith = @ReplaceWith(expression = "EditComposerCompat.toEditModel", imports = {}))
    public static final void LJIIJJI(VideoComposer videoComposer, VideoPublishEditModel videoPublishEditModel, Intent intent) {
        EditUiConfig editUiConfig;
        Intrinsics.checkNotNullParameter(videoComposer, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (videoPublishEditModel == null) {
            videoPublishEditModel = new VideoPublishEditModel();
        }
        UiConfig uiConfig = videoComposer.getUiConfig();
        if (uiConfig != null) {
            videoPublishEditModel.editUiConfig = C1IUS.LIZ(C1IUQ.LIZ(uiConfig), videoComposer.getCreationId());
        }
        if (videoPublishEditModel.editUiConfig == null) {
            Serializable serializableExtra = intent.getSerializableExtra("extra_ui_config");
            EditUiConfigSessionReference editUiConfigSessionReferenceLIZ = null;
            if ((serializableExtra instanceof EditUiConfig) && (editUiConfig = (EditUiConfig) serializableExtra) != null) {
                editUiConfigSessionReferenceLIZ = C1IUS.LIZ(editUiConfig, videoComposer.getCreationId());
            }
            videoPublishEditModel.editUiConfig = editUiConfigSessionReferenceLIZ;
        }
    }

    public static final VideoPublishEditModel LJIIIIZZ(BizDataCompat bizDataCompat, VideoPublishEditModel videoPublishEditModel, String str) {
        POIModel pOIModel;
        Activity activity;
        String activityExtraJson;
        Intrinsics.checkNotNullParameter(bizDataCompat, "<this>");
        VideoPublishEditModel videoPublishEditModelLJIIIZ = LJIIIZ(bizDataCompat, videoPublishEditModel);
        videoPublishEditModelLJIIIZ.unmodifierPublishParams = bizDataCompat.parseUnModifyPublishParams();
        Integer awemeType = bizDataCompat.getAwemeType();
        if (awemeType != null) {
            awemeType.intValue();
            videoPublishEditModelLJIIIZ.getEditReportModel().setForceAwemeType(bizDataCompat.getAwemeType());
        }
        String scanId = bizDataCompat.getScanId();
        if ((!StringsKt__StringsKt.isBlank(scanId)) && scanId != null) {
            videoPublishEditModelLJIIIZ.getEditScanModel().setScanId(scanId);
        }
        String scanTosId = bizDataCompat.getScanTosId();
        if ((!StringsKt__StringsKt.isBlank(scanTosId)) && scanTosId != null) {
            videoPublishEditModelLJIIIZ.getEditScanModel().setSrcImageTosId(scanTosId);
        }
        List<ScanResultCrop> scanCrops = bizDataCompat.getScanCrops();
        if (scanCrops != null) {
            videoPublishEditModelLJIIIZ.getEditScanModel().setScanCrops(scanCrops);
        }
        String musicPublishFrom = bizDataCompat.getMusicPublishFrom();
        if (musicPublishFrom != null && (!StringsKt__StringsKt.isBlank(musicPublishFrom))) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setMusicPublishFrom(musicPublishFrom);
        }
        String musicSelectedFrom = bizDataCompat.getMusicSelectedFrom();
        if ((!StringsKt__StringsKt.isBlank(musicSelectedFrom)) && musicSelectedFrom != null) {
            videoPublishEditModelLJIIIZ.getEditMusicModel().setSelectedFrom(musicSelectedFrom);
        }
        if (Intrinsics.areEqual(videoPublishEditModelLJIIIZ.getEditReportModel().getShootWay(), "others_share") && (activity = bizDataCompat.getActivity()) != null && (activityExtraJson = activity.getActivityExtraJson()) != null) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setActivityExtraJson(activityExtraJson);
        }
        videoPublishEditModelLJIIIZ.setNeedUploadAudioFrame(Intrinsics.areEqual(bizDataCompat.getNeedUploadAudioFrames(), Boolean.TRUE));
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                str = aVMusic.getMusicId();
            } else {
                str = null;
            }
        }
        videoPublishEditModelLJIIIZ.setSocialData(bizDataCompat.parseSocialData(str));
        String contentType = bizDataCompat.getContentType();
        if (contentType != null && (!StringsKt__StringsKt.isBlank(contentType))) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setContentType(contentType);
        }
        String shootWay = bizDataCompat.getShootWay();
        if (shootWay != null && (!StringsKt__StringsKt.isBlank(shootWay))) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setShootWay(shootWay);
        }
        String contentSource = bizDataCompat.getContentSource();
        if (contentSource != null && (!StringsKt__StringsKt.isBlank(contentSource))) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setContentSource(contentSource);
        }
        String shootEnterFrom = bizDataCompat.getShootEnterFrom();
        if (shootEnterFrom != null && (!StringsKt__StringsKt.isBlank(shootEnterFrom))) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setShootEnterFrom(shootEnterFrom);
        }
        String shootEnterMethod = bizDataCompat.getShootEnterMethod();
        if (shootEnterMethod != null && (!StringsKt__StringsKt.isBlank(shootEnterMethod))) {
            videoPublishEditModelLJIIIZ.getEditReportModel().setShootEnterMethod(shootEnterMethod);
        }
        Boolean boolIsOwnVideo = bizDataCompat.isOwnVideo();
        if (boolIsOwnVideo != null) {
            videoPublishEditModelLJIIIZ.isOwnVideo = boolIsOwnVideo.booleanValue();
        }
        String shootPreviousPage = bizDataCompat.getShootPreviousPage();
        if (shootPreviousPage != null && (!StringsKt__StringsKt.isBlank(shootPreviousPage))) {
            videoPublishEditModelLJIIIZ.mShootPreviousPage = shootPreviousPage;
        }
        CommentVideoConfig commentVideoConfig = bizDataCompat.getCommentVideoConfig();
        if (commentVideoConfig != null) {
            videoPublishEditModelLJIIIZ.commentVideoModel = commentVideoConfig.getCommentVideoModel();
        }
        PoiRateInfo poiRatingInfo = bizDataCompat.getPoiRatingInfo();
        if (poiRatingInfo != null && (pOIModel = videoPublishEditModelLJIIIZ.getPOIModel()) != null) {
            pOIModel.setPoiRatingId(poiRatingInfo.getRatingId());
            pOIModel.setPoiRatingGrade(poiRatingInfo.getRatingGrade());
            pOIModel.setPoiRatingDesc(poiRatingInfo.getPoiRatingDesc());
            pOIModel.setPoiVideoType(poiRatingInfo.getPoiVideoType());
            pOIModel.setPoiTabId(poiRatingInfo.getPoiTabId());
            pOIModel.setDisableSync(poiRatingInfo.getDisableSync());
        }
        return videoPublishEditModelLJIIIZ;
    }

    public static final EditPermissionModel LJIILIIL(BaseShortVideoContext data, Permission permission, PublishSettings publishSettings) {
        EditPermissionModel editPermissionModel;
        String str;
        int iIntValue;
        Intrinsics.checkNotNullParameter(data, "data");
        Integer numValueOf = null;
        if (permission == null && publishSettings == null) {
            return null;
        }
        if (permission != null) {
            editPermissionModel = new EditPermissionModel();
            editPermissionModel.setAllowRecommend(!Intrinsics.areEqual(permission.getAllowRecommend(), Boolean.TRUE) ? 1 : 0);
            C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.PUBLISH_COMPOSE, C0TDB.LJIILIIL(data).LIZ, null);
            Integer[] numArr = {0, 1, 2, 3, 4, 5, 163};
            PermissionType type = permission.getType();
            if (type != null) {
                numValueOf = Integer.valueOf(type.getValue());
            }
            if (ArraysKt___ArraysKt.contains(numArr, numValueOf) && numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
            C748930TJg.LJIIJ(iIntValue, c1ftd, editPermissionModel);
            C747830TFa.LIZIZ(editPermissionModel, C0TDB.LJIILIIL(data).LIZ);
            List<com.ss.ugc.aweme.creation.base.User> excludeUserList = permission.getExcludeUserList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(excludeUserList, 10));
            Iterator<T> it = excludeUserList.iterator();
            while (it.hasNext()) {
                arrayList.add(LJIILL((com.ss.ugc.aweme.creation.base.User) it.next()));
            }
            C748930TJg.LJII(c1ftd, editPermissionModel, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
            List<com.ss.ugc.aweme.creation.base.User> partSeeUserList = permission.getPartSeeUserList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(partSeeUserList, 10));
            Iterator<T> it2 = partSeeUserList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(LJIILL((com.ss.ugc.aweme.creation.base.User) it2.next()));
            }
            C748930TJg.LJIIIZ(c1ftd, editPermissionModel, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        } else {
            editPermissionModel = new EditPermissionModel();
        }
        if (publishSettings != null) {
            DownloadAwemeDefaultType downloadType = publishSettings.getDownloadType();
            if (downloadType != null && C0L6C.LIZIZ[downloadType.ordinal()] == 1) {
                str = "0";
            } else {
                str = "3";
            }
            editPermissionModel.setDownloadType(str);
        }
        return editPermissionModel;
    }
}
