package com.ss.android.ugc.aweme.services.composer;

import X.C0LLE;
import X.C702680RaZ;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyCompat;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.publish.IPublishFileDirService;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.setting.LvCoverPublishExpr;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobStickerUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraSticker;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.Cover;
import com.ss.ugc.aweme.creation.publish.Mission;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.LiteVideoDiaryModel;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.sticker.NewHashtagStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerUri;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class IntentExtKt {
    public static final List<String> coreTrackParamsIllegalKeys = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_id", "from_group_id"});

    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextExtraType.values().length];
            try {
                iArr[TextExtraType.TextExtraTypeHashTag.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.IntentExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[TextExtraType.TextExtraTypeUser.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.com13.IntentExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[TextExtraType.TextExtraTypeAwemeLink.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser.com13.IntentExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final List<String> getCoreTrackParamsIllegalKeys() {
        return coreTrackParamsIllegalKeys;
    }

    public static final Creation getComposerCreationData(Intent intent) {
        if (intent == null) {
            return null;
        }
        Serializable serializableExtra = intent.getSerializableExtra("creation");
        if (!(serializableExtra instanceof Creation)) {
            return null;
        }
        return (Creation) serializableExtra;
    }

    public static final LiteVideoDiaryModel toDiaryModel(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new LiteVideoDiaryModel(jSONObject.optString("theme_id"), jSONObject.optString("major"), jSONObject.optString("minor"), jSONObject.optString("diary_type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.IntentExtKt", "tdia14mod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean checkCapCutCover(Creation creation) {
        String shootWay;
        String coverPath;
        Cover publishcover;
        Cover publishcover2;
        BizData bizData = creation.getBizData();
        String coverPath2 = null;
        if (bizData != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        boolean zEquals$default = StringsKt__StringsJVMKt.equals$default(shootWay, "lv_sync", false, 2, null);
        PublishComposer publish = creation.getPublish();
        if (publish != null && (publishcover2 = publish.getPublishcover()) != null) {
            coverPath = publishcover2.getCoverPath();
        } else {
            coverPath = null;
        }
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(coverPath);
        LvCoverPublishExpr lvCoverPublishExpr = LvCoverPublishExpr.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intent >>> checkCapCutCover >>> isFromLv = ");
        sb.append(zEquals$default);
        sb.append(" , lvCoverPath = ");
        PublishComposer publish2 = creation.getPublish();
        if (publish2 != null && (publishcover = publish2.getPublishcover()) != null) {
            coverPath2 = publishcover.getCoverPath();
        }
        sb.append(StringExtKt.isNotNullOrEmpty(coverPath2));
        sb.append(" ,LvCoverPublishExpr.enable() = ");
        sb.append(lvCoverPublishExpr.enable());
        lvCoverPublishExpr.logMsg(StringBuilderCache.release(sb));
        if (!zEquals$default || !zIsNotNullOrEmpty || !lvCoverPublishExpr.enable()) {
            return false;
        }
        return true;
    }

    public static final Map<String, String> convertJsonStringToMap(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            return linkedHashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, jSONObject.get(next).toString());
            }
            Result.m1866constructorimpl(jSONObject);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.com13.IntentExtKt", "con1jstrtma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    public static final void handleCreationEditCallback(Intent intent) {
        String callbackBusinessId;
        EditCallback editCallback;
        Callback callback;
        EditCallback editCallback2;
        Callback callback2;
        BizDataCompat bizDataCompat;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Creation composerCreationData = getComposerCreationData(intent);
        if (composerCreationData == null) {
            return;
        }
        ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
        BizData bizData = composerCreationData.getBizData();
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            callbackBusinessId = bizDataCompat.getCallbackBusinessId();
        } else {
            callbackBusinessId = null;
        }
        Callback callback3 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
        if (callback3 != null && (editCallback2 = callback3.getEditCallback()) != null) {
            editCallback2.onIntentAction(intent);
            if (!editCallback2.isRemainInIntent() && (callback2 = composerCreationData.getCallback()) != null) {
                callback2.setEditCallback(null);
            }
        }
        Callback callback4 = composerCreationData.getCallback();
        if (callback4 != null && (editCallback = callback4.getEditCallback()) != null) {
            editCallback.onIntentAction(intent);
            if (!editCallback.isRemainInIntent() && (callback = composerCreationData.getCallback()) != null) {
                callback.setEditCallback(null);
            }
        }
    }

    public static final void putComposerCreationData(Intent intent, Creation creation) {
        if (intent != null && creation != null) {
            intent.putExtra("creation", creation);
        }
    }

    public static final void putCameraHashtagSticker(Intent intent, Creation creation) {
        CameraComposer camera;
        CameraSticker stickerConfig;
        NewHashtagStickerConfig newHashtagSticker;
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (intent != null && (camera = creation.getCamera()) != null && (stickerConfig = camera.getStickerConfig()) != null && (newHashtagSticker = stickerConfig.getNewHashtagSticker()) != null) {
            putHashtagSticker(intent, newHashtagSticker);
        }
    }

    public static final void putCameraSticker(Intent intent, Creation creation) {
        CameraComposer camera;
        CameraSticker stickerConfig;
        QuickFlashStickerConfig quickFlashSticker;
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (intent != null && (camera = creation.getCamera()) != null && (stickerConfig = camera.getStickerConfig()) != null && (quickFlashSticker = stickerConfig.getQuickFlashSticker()) != null) {
            putQuickFlashSticker(intent, quickFlashSticker);
        }
    }

    public static final void putComposerStoryData(Intent intent, BizData bizData) {
        BizDataCompat bizDataCompat;
        Boolean boolIsStory;
        if (intent != null && (bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (boolIsStory = bizDataCompat.isStory()) != null && boolIsStory.booleanValue()) {
            intent.putExtra("edit_page_button_style", 1);
        }
    }

    public static final void putHashtagSticker(Intent intent, NewHashtagStickerConfig hashTagStickerConfig) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(hashTagStickerConfig, "hashTagStickerConfig");
        intent.putExtra("hashtag_model", (Serializable) C0LLE.LIZ(hashTagStickerConfig));
    }

    public static final String copyToCache(String str, Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append("_temp_cover.jpg");
        String absolutePath = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb)).getAbsolutePath();
        FileHelper.LIZIZ(str, absolutePath);
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    public static final void putComposerActivityData(Intent intent, Creation creation) {
        Activity activity;
        String activityFeedJson;
        Activity activity2;
        String activityExtraJson;
        Activity activity3;
        String activityVideoType;
        int iIntValue;
        Activity activity4;
        String activityMobJson;
        if (intent != null && creation != null) {
            BizData bizData = creation.getBizData();
            if (bizData != null && (activity4 = bizData.getActivity()) != null && (activityMobJson = activity4.getActivityMobJson()) != null) {
                intent.putExtra("activity_mob_json", activityMobJson);
            }
            BizData bizData2 = creation.getBizData();
            if (bizData2 != null && (activity3 = bizData2.getActivity()) != null && (activityVideoType = activity3.getActivityVideoType()) != null) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(activityVideoType);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                intent.putExtra("activity_video_type", iIntValue);
            }
            BizData bizData3 = creation.getBizData();
            if (bizData3 != null && (activity2 = bizData3.getActivity()) != null && (activityExtraJson = activity2.getActivityExtraJson()) != null) {
                intent.putExtra("activity_extra_json", activityExtraJson);
            }
            BizData bizData4 = creation.getBizData();
            if (bizData4 != null && (activity = bizData4.getActivity()) != null && (activityFeedJson = activity.getActivityFeedJson()) != null) {
                intent.putExtra("activity_feed_json", activityFeedJson);
            }
        }
    }

    public static final void putQuickFlashSticker(Intent intent, InteractStickerStruct flashMobStickerStruct) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(flashMobStickerStruct, "flashMobStickerStruct");
        FlashMobStickerUtils.INSTANCE.getClass();
        FlashMobInfoStruct flashMobInfoStruct = flashMobStickerStruct.flashMobInfo;
        Intrinsics.checkNotNull(flashMobInfoStruct);
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData.setFlashMobTitle(flashMobInfoStruct.text);
        flashMobExtraData.setFlashMobId(flashMobInfoStruct.id);
        flashMobExtraData.setFlashMobSpeakId(flashMobInfoStruct.speakId);
        flashMobExtraData.setUseMusic(flashMobInfoStruct.isUseMusic);
        if (TextUtils.isEmpty(flashMobInfoStruct.id) && TextUtils.isEmpty(flashMobInfoStruct.text)) {
            flashMobExtraData.setMode(0);
        } else {
            if (flashMobInfoStruct.userAvatarList != null && (!r0.isEmpty())) {
                flashMobExtraData.setMode(1);
            } else {
                flashMobExtraData.setMode(2);
            }
        }
        flashMobExtraData.setFollowShoot(Boolean.TRUE);
        intent.putExtra("flash_mob_model", (Serializable) flashMobStickerStruct);
        intent.putExtra("flash_mob_extra_data", (Serializable) flashMobExtraData);
    }

    public static final void putNoLandingParams(Intent intent, Creation creation) {
        LandingStrategy landingStrategy;
        LandingStrategy landingStrategy2;
        boolean nonRegisterFromComposer;
        LandingStrategy landingStrategy3;
        LandingStrategy landingStrategy4;
        String scheme;
        PublishNoLandingStack publishNoLandingStack;
        LandingStrategy landingStrategy5;
        LandingStrategy landingStrategy6;
        LandingStrategyCompat landingStrategyCompat;
        Boolean noLandingForDraft;
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (intent == null) {
            return;
        }
        PublishComposer publish = creation.getPublish();
        String scheme2 = null;
        if (publish != null) {
            landingStrategy = publish.getLandingStrategy();
        } else {
            landingStrategy = null;
        }
        if ((landingStrategy instanceof LandingStrategyCompat) && (landingStrategyCompat = (LandingStrategyCompat) landingStrategy) != null && (noLandingForDraft = landingStrategyCompat.getNoLandingForDraft()) != null) {
            intent.putExtra("extra_publish_no_landing_for_draft", noLandingForDraft.booleanValue());
        }
        PublishComposer publish2 = creation.getPublish();
        if (publish2 != null) {
            landingStrategy2 = publish2.getLandingStrategy();
        } else {
            landingStrategy2 = null;
        }
        if (landingStrategy2 instanceof LandingStrategyCompat) {
            PublishComposer publish3 = creation.getPublish();
            if (publish3 != null) {
                landingStrategy6 = publish3.getLandingStrategy();
            } else {
                landingStrategy6 = null;
            }
            Intrinsics.checkNotNull(landingStrategy6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.LandingStrategyCompat");
            nonRegisterFromComposer = ((LandingStrategyCompat) landingStrategy6).getNonRegisterFromComposer();
        } else {
            nonRegisterFromComposer = false;
        }
        PublishComposer publish4 = creation.getPublish();
        if (publish4 != null && (landingStrategy3 = publish4.getLandingStrategy()) != null) {
            boolean noLanding = landingStrategy3.getNoLanding();
            intent.putExtra("extra_publish_no_landing", noLanding);
            if (noLanding && !nonRegisterFromComposer) {
                FlowConfig flowConfig = creation.getFlowConfig();
                if (flowConfig == null || (publishNoLandingStack = flowConfig.getPublishNoLandingStack()) == null) {
                    PublishNoLandingStack.Companion companion = PublishNoLandingStack.Companion;
                    PublishComposer publish5 = creation.getPublish();
                    if (publish5 != null && (landingStrategy5 = publish5.getLandingStrategy()) != null) {
                        scheme2 = landingStrategy5.getScheme();
                    }
                    publishNoLandingStack = companion.getPublishNoLandingStack(scheme2);
                }
                intent.putExtra("extra_publish_no_landing_stack", publishNoLandingStack);
            }
            PublishComposer publish6 = creation.getPublish();
            if (publish6 != null && (landingStrategy4 = publish6.getLandingStrategy()) != null && (scheme = landingStrategy4.getScheme()) != null) {
                intent.putExtra("extra_publish_no_landing_schema", scheme);
            }
        }
    }

    public static final void putQuickFlashSticker(Intent intent, QuickFlashStickerConfig quickFlashStickerConfig) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(quickFlashStickerConfig, "quickFlashStickerConfig");
        FlashMobStickerUtils flashMobStickerUtils = FlashMobStickerUtils.INSTANCE;
        Serializable serializableCreateFlashMobStructByQuickConfig = flashMobStickerUtils.createFlashMobStructByQuickConfig(quickFlashStickerConfig);
        flashMobStickerUtils.getClass();
        ArrayList arrayList = new ArrayList();
        for (QuickFlashStickerUri quickFlashStickerUri : quickFlashStickerConfig.getUserInfos()) {
            UrlModel urlModel = new UrlModel();
            int height = quickFlashStickerUri.getHeight();
            if (height == null) {
                height = 0;
            }
            urlModel.setHeight(height);
            int width = quickFlashStickerUri.getWidth();
            if (width == null) {
                width = 0;
            }
            urlModel.setWidth(width);
            String userUri = quickFlashStickerUri.getUserUri();
            if (userUri == null) {
                userUri = "";
            }
            urlModel.setUri(userUri);
            urlModel.setUrlList(quickFlashStickerUri.getUrlList());
            arrayList.add(urlModel);
        }
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData.setFlashMobTitle(quickFlashStickerConfig.getTextInfo());
        flashMobExtraData.setFlashMobId(quickFlashStickerConfig.getStickerId());
        flashMobExtraData.setFlashMobSpeakId(quickFlashStickerConfig.getSpeakId());
        flashMobExtraData.setUseMusic(quickFlashStickerConfig.isUseMusic());
        if (TextUtils.isEmpty(quickFlashStickerConfig.getStickerId()) && TextUtils.isEmpty(quickFlashStickerConfig.getTextInfo())) {
            flashMobExtraData.setMode(0);
        } else if (arrayList.isEmpty()) {
            flashMobExtraData.setMode(2);
        } else {
            flashMobExtraData.setMode(1);
        }
        flashMobExtraData.setFollowShoot(Boolean.TRUE);
        intent.putExtra("flash_mob_model", serializableCreateFlashMobStructByQuickConfig);
        intent.putExtra("flash_mob_extra_data", (Serializable) flashMobExtraData);
    }

    public static final void putCommerceModel(Intent intent, Creation creation) {
        PublishComposer publish;
        Mission mission;
        Anchor anchor;
        int iIntValue;
        if (intent == null) {
            return;
        }
        UrlModel urlModel = null;
        if (creation != null) {
            PublishComposer publish2 = creation.getPublish();
            if (publish2 != null) {
                if (publish2.getAnchor() == null) {
                    if (creation == null) {
                        return;
                    }
                    publish = creation.getPublish();
                    if (publish != null) {
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                publish = creation.getPublish();
                if (publish != null || publish.getMission() == null) {
                    return;
                }
            }
            CommerceModel commerceModel = (CommerceModel) intent.getSerializableExtra("EXTRA_PUBLISH_COMMERCE_MODEL");
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            PublishComposer publish3 = creation.getPublish();
            if (publish3 != null && (anchor = publish3.getAnchor()) != null) {
                String icon = anchor.getIcon();
                if (icon != null && icon.length() != 0) {
                    urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(icon));
                }
                String id = anchor.getId();
                String title = anchor.getTitle();
                int type = anchor.getType();
                String content = anchor.getContent();
                Integer source = anchor.getSource();
                if (source != null) {
                    iIntValue = source.intValue();
                } else {
                    iIntValue = 3;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(anchor.getPublishParams());
                commerceModel.setAnchor(new com.ss.ugc.aweme.commerce.Anchor(id, type, content, title, urlModel, iIntValue, null, null, null, anchor.getTag(), null, linkedHashMap, new LinkedHashMap(), null, anchor.getAnchorTrackParams(), "outer_add"));
            }
            PublishComposer publish4 = creation.getPublish();
            if (publish4 != null && (mission = publish4.getMission()) != null) {
                commerceModel.setMission(new com.ss.ugc.aweme.commerce.Mission(mission.getMissionId(), mission.getMissionType(), mission.getMissionName(), false, false, true, null));
                commerceModel.setTaskId(mission.getMissionId());
            }
            intent.putExtra("EXTRA_PUBLISH_COMMERCE_MODEL", (Serializable) commerceModel);
        }
    }

    public static final void putComposerMobData(Intent intent, Creation creation) {
        boolean z;
        BizDataCompat bizDataCompat;
        String str;
        String enterMethod;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        BizDataCompat bizDataCompat2;
        Map<String, String> coreTrackParams;
        Map<String, String> coreTrackParams2;
        BizDataCompat bizDataCompat3;
        String plusIconType;
        String shootPreviousPage;
        Map<String, String> passThrough;
        String creationId;
        String creationId2;
        String shootEnterFrom;
        String enterMethod2;
        String enterFrom;
        String shootWay;
        if (intent != null && creation != null) {
            BizData bizData = creation.getBizData();
            if (bizData != null && (shootWay = bizData.getShootWay()) != null) {
                intent.putExtra("shoot_way", shootWay);
            }
            BizData bizData2 = creation.getBizData();
            if (bizData2 != null && (enterFrom = bizData2.getEnterFrom()) != null) {
                intent.putExtra("enter_from", enterFrom);
            }
            BizData bizData3 = creation.getBizData();
            if (bizData3 != null && (enterMethod2 = bizData3.getEnterMethod()) != null) {
                intent.putExtra("enter_method", enterMethod2);
            }
            BizData bizData4 = creation.getBizData();
            if (bizData4 != null && (shootEnterFrom = bizData4.getShootEnterFrom()) != null) {
                intent.putExtra("shoot_enter_from", shootEnterFrom);
            }
            String stringExtra = intent.getStringExtra("creation_id");
            if (stringExtra != null && !StringsKt__StringsKt.isBlank(stringExtra)) {
                z = false;
            } else {
                z = true;
            }
            Map<String, Map<String, String>> mutableMap = null;
            if (z) {
                BizData bizData5 = creation.getBizData();
                if (bizData5 != null && (creationId = bizData5.getCreationId()) != null && !StringsKt__StringsKt.isBlank(creationId)) {
                    BizData bizData6 = creation.getBizData();
                    if (bizData6 != null) {
                        creationId2 = bizData6.getCreationId();
                    } else {
                        creationId2 = null;
                    }
                    intent.putExtra("creation_id", creationId2);
                } else {
                    intent.putExtra("creation_id", UUID.randomUUID().toString());
                }
            }
            BizData bizData7 = creation.getBizData();
            if (bizData7 != null && (passThrough = bizData7.getPassThrough()) != null) {
                for (Map.Entry<String, String> entry : passThrough.entrySet()) {
                    if ((!StringsKt__StringsKt.isBlank(entry.getKey())) && (!StringsKt__StringsKt.isBlank(entry.getValue()))) {
                        intent.putExtra(entry.getKey(), entry.getValue());
                    }
                }
            }
            BizData bizData8 = creation.getBizData();
            if (bizData8 instanceof BizDataCompat) {
                bizDataCompat = (BizDataCompat) bizData8;
            } else {
                bizDataCompat = null;
            }
            if (bizDataCompat != null && (shootPreviousPage = bizDataCompat.getShootPreviousPage()) != null) {
                intent.putExtra("shoot_previous_page", shootPreviousPage);
            }
            BizData bizData9 = creation.getBizData();
            if ((bizData9 instanceof BizDataCompat) && (bizDataCompat3 = (BizDataCompat) bizData9) != null && (plusIconType = bizDataCompat3.getPlusIconType()) != null) {
                intent.putExtra("extra_plus_icon_type", plusIconType);
            }
            BizData bizData10 = creation.getBizData();
            if (bizData10 != null && (coreTrackParams2 = bizData10.getCoreTrackParams()) != null) {
                str = coreTrackParams2.get("previous_page");
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("shoot_previous_page", str);
                BizData bizData11 = creation.getBizData();
                if (bizData11 != null && (coreTrackParams = bizData11.getCoreTrackParams()) != null) {
                    coreTrackParams.remove("previous_page");
                }
            }
            BizData bizData12 = creation.getBizData();
            if (bizData12 != null) {
                EditReportModel editReportModel = new EditReportModel();
                editReportModel.setShootWay(bizData12.getShootWay());
                String enterFrom2 = bizData12.getEnterFrom();
                String str2 = "";
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                editReportModel.setEnterFrom(enterFrom2);
                String enterMethod3 = bizData12.getEnterMethod();
                if (enterMethod3 == null) {
                    enterMethod3 = "";
                }
                editReportModel.setEnterMethod(enterMethod3);
                String shootEnterFrom2 = bizData12.getShootEnterFrom();
                if (shootEnterFrom2 == null) {
                    shootEnterFrom2 = bizData12.getCoreTrackParams().get("shoot_enter_from");
                }
                editReportModel.setShootEnterFrom(shootEnterFrom2);
                String shootEnterFrom3 = editReportModel.getShootEnterFrom();
                if ((shootEnterFrom3 == null || StringsKt__StringsKt.isBlank(shootEnterFrom3)) && (enterMethod = editReportModel.getEnterMethod()) != null && !StringsKt__StringsKt.isBlank(enterMethod)) {
                    editReportModel.setShootEnterFrom(editReportModel.getEnterMethod());
                }
                String shootEnterMethod = bizData12.getShootEnterMethod();
                if (shootEnterMethod == null) {
                    shootEnterMethod = bizData12.getCoreTrackParams().get("shoot_enter_method");
                }
                editReportModel.setShootEnterMethod(shootEnterMethod);
                int coldStartPlayCnt = bizData12.getColdStartPlayCnt();
                if (coldStartPlayCnt == null) {
                    coldStartPlayCnt = 0;
                }
                editReportModel.setColdStartPlayCnt(coldStartPlayCnt);
                String reactId = bizData12.getReactId();
                if (reactId == null) {
                    reactId = "";
                }
                editReportModel.setReactId(reactId);
                String musicPublishFrom = bizData12.getMusicPublishFrom();
                if (musicPublishFrom != null) {
                    str2 = musicPublishFrom;
                }
                editReportModel.setMusicPublishFrom(str2);
                editReportModel.setFromGroupId(bizData12.getFromGroupId());
                editReportModel.setHoldCapcutCover(Boolean.valueOf(checkCapCutCover(creation)));
                if ((bizData12 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData12) != null) {
                    editReportModel.setFromSchema(bizDataCompat2.isFromSchema());
                }
                editReportModel.setEnterDetailMethod(bizData12.getCoreTrackParams().get("enter_detail_method"));
                Map<String, String> coreTrackParams3 = editReportModel.getCoreTrackParams();
                Map<String, String> coreTrackParams4 = bizData12.getCoreTrackParams();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry2 : coreTrackParams4.entrySet()) {
                    if (!coreTrackParamsIllegalKeys.contains(entry2.getKey())) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                coreTrackParams3.putAll(linkedHashMap);
                BizData bizData13 = creation.getBizData();
                if ((bizData13 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData13) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null) {
                    mutableMap = MapsKt__MapsKt.toMutableMap(composerMob);
                }
                editReportModel.setPresetTrackParamsForEvents(mutableMap);
                C702680RaZ.LJIIIIZZ(intent, editReportModel);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void putMainShootCreationData(Intent intent, Creation creation) {
        DataConfig dataConfig;
        BizData bizData;
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData;
        int iIntValue;
        T t2;
        FlashMobExtraData flashMobExtraData;
        DataConfigCompat dataConfigCompat;
        String imageTemplateId;
        if (intent == null) {
            return;
        }
        LiteVideoDiaryModel diaryModel = null;
        if (creation != null) {
            dataConfig = creation.getDataConfig();
        } else {
            dataConfig = null;
        }
        if ((dataConfig instanceof DataConfigCompat) && (dataConfigCompat = (DataConfigCompat) dataConfig) != null && (imageTemplateId = dataConfigCompat.getImageTemplateId()) != null) {
            intent.putExtra("image_template_id", imageTemplateId);
        }
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (mainShootBizData = bizDataCompat.getMainShootBizData()) != null) {
            intent.putExtra("need_refresh_filter_data", mainShootBizData.getPrepareFilter());
            Boolean startInspireWhenEnter = mainShootBizData.getStartInspireWhenEnter();
            if (startInspireWhenEnter != null) {
                intent.putExtra("extra_start_inspire_right_now", startInspireWhenEnter.booleanValue());
            }
            Boolean fromMain = mainShootBizData.getFromMain();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(fromMain, bool)) {
                intent.putExtra("from", "main");
            }
            Long startRecordTime = mainShootBizData.getStartRecordTime();
            if (startRecordTime != null) {
                intent.putExtra("extra_start_record_time", startRecordTime.longValue());
            }
            Integer translationType = mainShootBizData.getTranslationType();
            if (translationType != null) {
                intent.putExtra("translation_type", translationType.intValue());
            }
            String plusIconType = mainShootBizData.getPlusIconType();
            if (plusIconType != null) {
                intent.putExtra("extra_plus_icon_type", plusIconType);
            }
            String lastGroupId = mainShootBizData.getLastGroupId();
            if (lastGroupId != null) {
                intent.putExtra("last_group_id", lastGroupId);
            }
            Boolean useFragment = mainShootBizData.getUseFragment();
            if (useFragment != null) {
                intent.putExtra("use_fragment", useFragment.booleanValue());
            }
            String sticker = mainShootBizData.getSticker();
            if (sticker != null) {
                intent.putExtra("sticker_id", sticker);
            }
            Integer defaultTab = mainShootBizData.getDefaultTab();
            if (defaultTab != null && defaultTab.intValue() == 1) {
                Intrinsics.checkNotNullExpressionValue(intent.putExtra("extra_to_status", true), "putExtra(...)");
            } else if (defaultTab != null && defaultTab.intValue() == 2) {
                intent.putExtra("to_live", true);
                Intrinsics.checkNotNull(intent.putExtra("record_default_tab", mainShootBizData.getDefaultTab()));
            } else {
                Integer defaultTab2 = mainShootBizData.getDefaultTab();
                if (defaultTab2 != null && (iIntValue = defaultTab2.intValue()) >= 0 && iIntValue != 0) {
                    intent.putExtra("record_default_tab", mainShootBizData.getDefaultTab());
                }
            }
            String autoUseMusic = mainShootBizData.getAutoUseMusic();
            if (autoUseMusic != null) {
                intent.putExtra("direct_use_sticker_music", autoUseMusic);
            }
            String fromMusicIdVideo = mainShootBizData.getFromMusicIdVideo();
            if (fromMusicIdVideo != null) {
                intent.putExtra("from_music_id_video", fromMusicIdVideo);
            }
            String fromPropIdVideo = mainShootBizData.getFromPropIdVideo();
            if (fromPropIdVideo != null) {
                intent.putExtra("from_prop_id_video", fromPropIdVideo);
            }
            String autoUseSticker = mainShootBizData.getAutoUseSticker();
            if (autoUseSticker != null) {
                intent.putExtra("first_face_sticker", autoUseSticker);
            }
            Boolean boolIsFamiliar = mainShootBizData.isFamiliar();
            if (boolIsFamiliar != null) {
                intent.putExtra("is_familiar", boolIsFamiliar.booleanValue());
            }
            Integer relationTag = mainShootBizData.getRelationTag();
            if (relationTag != null) {
                intent.putExtra("relation_tag", relationTag.intValue());
            }
            Long decompressTime = mainShootBizData.getDecompressTime();
            if (decompressTime != null) {
                intent.putExtra("extra_decompress_time", decompressTime.longValue());
            }
            if (Intrinsics.areEqual(mainShootBizData.getOnlyOpenAlbum(), bool)) {
                intent.putExtra("only_open_album", true);
            }
            StickerVideoConfig stickerVideoConfig = mainShootBizData.getStickerVideoConfig();
            if (stickerVideoConfig != null) {
                if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().flashMobExperiment()) {
                    if (stickerVideoConfig.getFlashMobStickerStruct() != null) {
                        intent.putExtra("flash_mob_model", stickerVideoConfig.getFlashMobStickerStruct());
                    }
                    if (stickerVideoConfig.getFlashMobExtraData() != null) {
                        FlashMobExtraData flashMobExtraData2 = stickerVideoConfig.getFlashMobExtraData();
                        if ((flashMobExtraData2 == null || !Intrinsics.areEqual(flashMobExtraData2.isFollowShoot(), Boolean.FALSE)) && (flashMobExtraData = stickerVideoConfig.getFlashMobExtraData()) != null) {
                            flashMobExtraData.setFollowShoot(bool);
                        }
                        Serializable flashMobExtraData3 = stickerVideoConfig.getFlashMobExtraData();
                        if (!(flashMobExtraData3 instanceof Serializable)) {
                            flashMobExtraData3 = null;
                        }
                        intent.putExtra("flash_mob_extra_data", flashMobExtraData3);
                    }
                }
                Long liveStickerTime = stickerVideoConfig.getLiveStickerTime();
                if (liveStickerTime != null) {
                    intent.putExtra("live_sticker_announce_time", liveStickerTime.longValue());
                }
            }
            Boolean clearDialogShowNeeded = mainShootBizData.getClearDialogShowNeeded();
            if (clearDialogShowNeeded != null) {
                intent.putExtra("extra_clear_dialog_show_needed", clearDialogShowNeeded.booleanValue());
            }
            intent.putExtra("friend_label", mainShootBizData.getHasFriendLabel());
            Map<String, String> extraParams = mainShootBizData.getExtraParams();
            if (extraParams != null) {
                intent.putExtra("extra_sticker_from", extraParams.get(Scene.SCENE_SERVICE));
                intent.putExtra("grade_key", extraParams.get("grade_key"));
            }
            intent.putExtra("prop_creator", mainShootBizData.getPropCreator());
            String templateType = mainShootBizData.getTemplateType();
            if (templateType != null) {
                intent.putExtra("template_type", templateType);
            }
            Integer musicCutStart = mainShootBizData.getMusicCutStart();
            if (musicCutStart != null) {
                intent.putExtra("music_start", musicCutStart.intValue());
            }
            Parcelable reuseMobParamModel = mainShootBizData.getReuseMobParamModel();
            if (reuseMobParamModel != null) {
                Intrinsics.checkNotNull(reuseMobParamModel, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("reuse_mob_param_model", reuseMobParamModel);
            }
            Parcelable recordPresetResource = mainShootBizData.getRecordPresetResource();
            if (recordPresetResource != null) {
                Intrinsics.checkNotNull(recordPresetResource, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("record_preset_resource", recordPresetResource);
            }
            String followMaterialInfo = mainShootBizData.getFollowMaterialInfo();
            if (followMaterialInfo != null) {
                intent.putExtra("follow_material_info", followMaterialInfo);
            }
            Long effectDownloadDuration = mainShootBizData.getEffectDownloadDuration();
            if (effectDownloadDuration != null) {
                intent.putExtra("effect_download_duration", effectDownloadDuration.longValue());
            }
            Serializable stickerMusic = mainShootBizData.getStickerMusic();
            if (stickerMusic != null) {
                intent.putExtra("sticker_music", stickerMusic);
            }
            String stickerWithMusicFilePath = mainShootBizData.getStickerWithMusicFilePath();
            if (stickerWithMusicFilePath != null) {
                intent.putExtra("sticker_with_music_file_path", stickerWithMusicFilePath);
            }
            Parcelable firstSticker = mainShootBizData.getFirstSticker();
            if (firstSticker != null) {
                Intrinsics.checkNotNull(firstSticker, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("first_sticker", firstSticker);
            }
            ArrayList<String> stickers = mainShootBizData.getStickers();
            if (stickers != null) {
                intent.putStringArrayListExtra("reuse_sticker_ids", stickers);
            }
            if (mainShootBizData.getStickerFrom() != null) {
                intent.putExtra("extra_sticker_from", mainShootBizData.getStickerFrom());
            }
            String propSearchParams = mainShootBizData.getPropSearchParams();
            if (propSearchParams != null) {
                intent.putExtra("prop_search_params", propSearchParams);
            }
            String musicOrigin = mainShootBizData.getMusicOrigin();
            if (musicOrigin != null) {
                intent.putExtra("music_origin", musicOrigin);
            }
            intent.putExtra("origin_video_length", mainShootBizData.getOriginVideoLength());
            String similarMusicId = mainShootBizData.getSimilarMusicId();
            if (similarMusicId != null) {
                intent.putExtra("candidate_similar_music_id", similarMusicId);
            }
            ArrayList<String> ttsVoiceIDs = mainShootBizData.getTtsVoiceIDs();
            if (ttsVoiceIDs != null) {
                intent.putStringArrayListExtra("tts_voice_ids", ttsVoiceIDs);
            }
            ArrayList<String> ttsVoiceRefIDs = mainShootBizData.getTtsVoiceRefIDs();
            if (ttsVoiceRefIDs != null) {
                intent.putStringArrayListExtra("tts_voice_ref_ids", ttsVoiceRefIDs);
            }
            ArrayList<String> vcVoiceIDs = mainShootBizData.getVcVoiceIDs();
            if (vcVoiceIDs != null) {
                intent.putStringArrayListExtra("vc_voice_ids", vcVoiceIDs);
            }
            ArrayList<String> vcVoiceRefIDs = mainShootBizData.getVcVoiceRefIDs();
            if (vcVoiceRefIDs != null) {
                intent.putStringArrayListExtra("vc_voice_ref_ids", vcVoiceRefIDs);
            }
            intent.putExtra("enter_from_sing_song_and_is_image_beat", mainShootBizData.isImageBeat());
            Serializable autoPlayMusicType = mainShootBizData.getAutoPlayMusicType();
            if (autoPlayMusicType != null) {
                intent.putExtra("record_page_auto_play_music_type", autoPlayMusicType);
            }
            Boolean enableAutoApplyEffect = mainShootBizData.getEnableAutoApplyEffect();
            if (enableAutoApplyEffect != null) {
                intent.putExtra("auto_apply_effect", enableAutoApplyEffect.booleanValue());
            }
            Boolean fromOtherPlatform = mainShootBizData.getFromOtherPlatform();
            if (fromOtherPlatform != null) {
                intent.putExtra("enter_record_from_other_platform", fromOtherPlatform.booleanValue());
            }
            Boolean boolIsPreOpenCameraSkipShootWay = mainShootBizData.isPreOpenCameraSkipShootWay();
            if (boolIsPreOpenCameraSkipShootWay != null) {
                intent.putExtra("extra_is_pre_open_camera_skip_shoot_way", boolIsPreOpenCameraSkipShootWay.booleanValue());
            }
            Pair<String, String> mentionUser = mainShootBizData.getMentionUser();
            if (mentionUser != null) {
                intent.putExtra("extra_mention_uid", mentionUser.getFirst());
                intent.putExtra("extra_mention_user_name", mentionUser.getSecond());
            }
            Boolean recreateRecordPage = mainShootBizData.getRecreateRecordPage();
            if (recreateRecordPage != null) {
                intent.putExtra("extra_recreate_record_activity", recreateRecordPage.booleanValue());
            }
            intent.putExtra("edit_page_button_style", mainShootBizData.getEditPageButtonStyle());
            Boolean autoStartRecording = mainShootBizData.getAutoStartRecording();
            if (autoStartRecording != null) {
                intent.putExtra("auto_start_recording", autoStartRecording.booleanValue());
            }
            String activityTaskToken = mainShootBizData.getActivityTaskToken();
            if (activityTaskToken != null) {
                intent.putExtra("activity_task_token", activityTaskToken);
            }
            String contributionHotSpot = mainShootBizData.getContributionHotSpot();
            if (contributionHotSpot != null) {
                intent.putExtra("contribution_hot_spot", contributionHotSpot);
            }
            Boolean fromSpecialPlusV2 = mainShootBizData.getFromSpecialPlusV2();
            if (fromSpecialPlusV2 != null) {
                intent.putExtra("from_special_plus_v2", fromSpecialPlusV2.booleanValue());
            }
            String mvStickerId = mainShootBizData.getMvStickerId();
            if (mvStickerId != null) {
                intent.putExtra("extra_bind_mv_id", mvStickerId);
            }
            if (mainShootBizData.getShowStickerPanel()) {
                intent.putExtra("sticker_pannel_show", true);
            }
            CommerceModel commerceModel = mainShootBizData.getCommerceModel();
            if (commerceModel != null) {
                C702680RaZ.LJII(intent, commerceModel);
            }
            PoiConfig poiSticker = mainShootBizData.getPoiSticker();
            if (poiSticker != null) {
                Parcelable poiModel = poiSticker.getPoiModel();
                if (!(poiModel instanceof Parcelable)) {
                    poiModel = null;
                }
                intent.putExtra("poi_struct_in_tools_line", poiModel);
                if (!TextUtils.isEmpty(poiSticker.getEffect())) {
                    intent.putExtra("first_face_sticker", poiSticker.getEffect());
                }
                if (!TextUtils.isEmpty(poiSticker.getChallengeId())) {
                    intent.putExtra("challenge_id", poiSticker.getChallengeId());
                }
            }
            String extraPublishTagNames = mainShootBizData.getExtraPublishTagNames();
            if (extraPublishTagNames != null) {
                intent.putExtra("extra_publish_tag_names", extraPublishTagNames);
            }
            String extraInfo = mainShootBizData.getExtraInfo();
            if (extraInfo != null) {
                intent.putExtra("key_extra_string_info", extraInfo);
            }
            String activityId = mainShootBizData.getActivityId();
            if (activityId != null) {
                intent.putExtra("activity_id", activityId);
            }
            String topic = mainShootBizData.getTopic();
            if (topic != null) {
                intent.putExtra(MiPushMessage.KEY_TOPIC, topic);
            }
            String taskToken = mainShootBizData.getTaskToken();
            if (taskToken != null) {
                intent.putExtra("task_token", taskToken);
            }
            Integer presentAlbum = mainShootBizData.getPresentAlbum();
            if (presentAlbum != null) {
                intent.putExtra("present_album", presentAlbum.intValue());
            }
            String preferedPickBtnTitle = mainShootBizData.getPreferedPickBtnTitle();
            if (preferedPickBtnTitle != null) {
                intent.putExtra("prefered_pick_btn_title", preferedPickBtnTitle);
            }
            intent.putExtra("key_show_collect_layout", mainShootBizData.getMvShowCollectBtn());
            String lastGidId = mainShootBizData.getLastGidId();
            if (lastGidId != null) {
                intent.putExtra("last_gid_id", lastGidId);
            }
            String originalGroupId = mainShootBizData.getOriginalGroupId();
            if (originalGroupId != null) {
                intent.putExtra("original_group_id", originalGroupId);
            }
            Integer numValueOf = Integer.valueOf(mainShootBizData.getOriginalGidDistance());
            if (numValueOf.intValue() != -1) {
                intent.putExtra("original_gid_distance", numValueOf.intValue());
            }
            String lynxDebugUrl = mainShootBizData.getLynxDebugUrl();
            if (lynxDebugUrl != null) {
                intent.putExtra("lynx_debug_url", lynxDebugUrl);
            }
            Boolean showEffectPanel = mainShootBizData.getShowEffectPanel();
            if (showEffectPanel != null) {
                intent.putExtra("show_effect_panel", showEffectPanel.booleanValue());
            }
            Boolean permissionActivityRequired = mainShootBizData.getPermissionActivityRequired();
            if (permissionActivityRequired != null) {
                intent.putExtra("extra_need_permission_activity", permissionActivityRequired.booleanValue());
            }
            Boolean fromSystem = mainShootBizData.getFromSystem();
            if (fromSystem != null) {
                intent.putExtra("enter_record_directly_from_system", fromSystem.booleanValue());
            }
            Boolean showPreloading = mainShootBizData.getShowPreloading();
            if (showPreloading != null) {
                intent.putExtra("show_pre_loading", showPreloading.booleanValue());
            }
            Boolean presetSticker = mainShootBizData.getPresetSticker();
            if (presetSticker != null) {
                intent.putExtra("use_preset_sticker_at_first", presetSticker.booleanValue());
            }
            String donationId = mainShootBizData.getDonationId();
            if (donationId != null) {
                intent.putExtra("donation_id", donationId);
            }
            String answerQuestionAwemeId = mainShootBizData.getAnswerQuestionAwemeId();
            if (answerQuestionAwemeId != null) {
                intent.putExtra("answer_question_aweme_id", answerQuestionAwemeId);
            }
            String hintToast = mainShootBizData.getHintToast();
            if (hintToast != null) {
                intent.putExtra("hint_toast", hintToast);
            }
            String strIsFilterBusniessSticker = mainShootBizData.isFilterBusniessSticker();
            if (strIsFilterBusniessSticker != null) {
                intent.putExtra("filter_business_sticker", strIsFilterBusniessSticker);
            }
            String liveDuetPath = mainShootBizData.getLiveDuetPath();
            if (liveDuetPath != null) {
                intent.putExtra("live_duet_path", liveDuetPath);
            }
            Boolean enableMicOnStart = mainShootBizData.getEnableMicOnStart();
            if (enableMicOnStart != null) {
                intent.putExtra("enable_mic_onstart", enableMicOnStart.booleanValue());
            }
            Boolean openMusicBeats = mainShootBizData.getOpenMusicBeats();
            if (openMusicBeats != null) {
                intent.putExtra("open_music_beats", openMusicBeats.booleanValue());
            }
            Boolean openFilterPanel = mainShootBizData.getOpenFilterPanel();
            if (openFilterPanel != null) {
                intent.putExtra("open_filter_panel", openFilterPanel.booleanValue());
            }
            String applyFilterId = mainShootBizData.getApplyFilterId();
            if (applyFilterId != null) {
                intent.putExtra("apply_filter_id", applyFilterId);
            }
            PublishExternalModel publishExternalModel = new PublishExternalModel(null, null, null, null, null, null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, false, false, null);
            PublishExternalModel publishExternalModelCopy = publishExternalModel.copy(publishExternalModel.nearbyPublishInputGuide, publishExternalModel.isOpenNearbyRecommendSwitch, publishExternalModel.nearbyPublishDefaultChoseCircleId, publishExternalModel.nearbyPublishChoseCircleId, publishExternalModel.nearbyPublishChoseCircleName, publishExternalModel.nearbyPublishMocParams, publishExternalModel.nearbyPublishDesc, publishExternalModel.nearbyPublishType, publishExternalModel.isAllowNearbyPublish, publishExternalModel.nearbyPublishMode, publishExternalModel.isTC21VideoLandingNearby, publishExternalModel.searchPublishTheme, publishExternalModel.magicReportData, publishExternalModel.activityMobContent, publishExternalModel.compilerSuccessCount, publishExternalModel.enterPublishPageCount, publishExternalModel.trackingParams, publishExternalModel.challengeTaskKey, publishExternalModel.activityExtraJsonContent, publishExternalModel.poiFootprintVideo, publishExternalModel.poiLandingNearBy, publishExternalModel.noticeId);
            publishExternalModelCopy.setChallengeTaskKey(mainShootBizData.getChallengeTaskKey());
            Intrinsics.checkNotNull(publishExternalModelCopy, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModelCopy);
            intent.putExtra("is_show_red_pack_sticker", mainShootBizData.isShowRedPackSticker());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (mainShootBizData.getTaskId() != null) {
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                callResult.value = t2;
            }
            callScope.getCallResult();
            String rpCouponId = mainShootBizData.getRpCouponId();
            if (rpCouponId != null) {
                intent.putExtra("extra_rp_coupon_id", rpCouponId);
            }
            String quickFlashStickerId = mainShootBizData.getQuickFlashStickerId();
            if (quickFlashStickerId != null) {
                intent.putExtra("quick_flash_sticker_id", quickFlashStickerId);
                String quickFlashTextInfo = mainShootBizData.getQuickFlashTextInfo();
                if (quickFlashTextInfo != null) {
                    intent.putExtra("quick_flash_text_info", quickFlashTextInfo);
                }
                Integer flashStyleType = mainShootBizData.getFlashStyleType();
                if (flashStyleType != null) {
                    intent.putExtra("flash_style_type", flashStyleType.intValue());
                }
            }
            intent.putExtra("groot_sticker_model", mainShootBizData.getGrootStickerModel());
            EditReportModel editReportModelLJ = C702680RaZ.LJ(intent);
            String newSelectedMethod = mainShootBizData.getNewSelectedMethod();
            if (newSelectedMethod != null) {
                editReportModelLJ.setSelectedMethod(newSelectedMethod);
            }
            String propReqId = mainShootBizData.getPropReqId();
            if (propReqId != null) {
                editReportModelLJ.setPropReqId(propReqId);
            }
            editReportModelLJ.setSearchClueId(mainShootBizData.getClueId());
            String diaryActivity = mainShootBizData.getDiaryActivity();
            if (diaryActivity != null) {
                diaryModel = toDiaryModel(diaryActivity);
            }
            editReportModelLJ.setLiteVideoDiaryModel(diaryModel);
            String bottomTabOnlyShow = mainShootBizData.getBottomTabOnlyShow();
            if (bottomTabOnlyShow == null) {
                bottomTabOnlyShow = "";
            }
            editReportModelLJ.setBottomTabOnlyShow(bottomTabOnlyShow);
            String trackingParams = mainShootBizData.getTrackingParams();
            if (trackingParams != null) {
                editReportModelLJ.setTrackParams(trackingParams);
            }
            MagicReportData magicReportData = mainShootBizData.getMagicReportData();
            if (magicReportData != null) {
                editReportModelLJ.setMagic3(DataTransferHelperKt.LIZLLL(magicReportData));
            }
            SearchParams searchParams = mainShootBizData.getSearchParams();
            if (searchParams != null) {
                editReportModelLJ.setSearchParams(searchParams);
            }
            if (mainShootBizData.getMusicChartParams() != null) {
                editReportModelLJ.setHotMusicChartParams(convertJsonStringToMap(mainShootBizData.getMusicChartParams()));
            }
            String musicPublishFrom = mainShootBizData.getMusicPublishFrom();
            if (musicPublishFrom != null) {
                editReportModelLJ.setMusicPublishFrom(musicPublishFrom);
            }
            C702680RaZ.LJIIIIZZ(intent, editReportModelLJ);
        }
    }

    public static final String copyToPublishFile(String str, String str2, Context context) {
        Hive.INSTANCE.getClass();
        IPublishFileDirService iPublishFileDirService = (IPublishFileDirService) Hive.LIZIZ(IPublishFileDirService.class);
        if (iPublishFileDirService != null) {
            File publishFileDirPathWithCover = iPublishFileDirService.getPublishFileDirPathWithCover(str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lv_temp_cover_");
            sb.append(System.currentTimeMillis());
            sb.append(".jpg");
            String absolutePath = FilesKt__UtilsKt.resolve(publishFileDirPathWithCover, StringBuilderCache.release(sb)).getAbsolutePath();
            LvCoverPublishExpr lvCoverPublishExpr = LvCoverPublishExpr.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("copyToPublishFile >>> coverFilePath = ");
            sb2.append(absolutePath);
            lvCoverPublishExpr.logMsg(StringBuilderCache.release(sb2));
            FileHelper.LIZIZ(str, absolutePath);
            return absolutePath;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020b A[PHI: r9
      0x020b: PHI (r9v2 boolean) = (r9v1 boolean), (r9v4 boolean) binds: [B:27:0x0126, B:75:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void putPublishModel(android.content.Intent r73, com.ss.android.ugc.aweme.services.composer.common.Creation r74, android.content.Context r75) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.composer.IntentExtKt.putPublishModel(android.content.Intent, com.ss.android.ugc.aweme.services.composer.common.Creation, android.content.Context):void");
    }
}
