package com.ss.android.ugc.aweme.music.utils;

import X.C098S;
import X.C1022980ccP;
import X.C1336170klY;
import X.C1336800kmZ;
import X.C1337870koI;
import X.C1339120kqJ;
import X.C544300LGf;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.TrackParams;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS0S3900000_9;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS6S2400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicDetailShootUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LJII(String str) {
        boolean z;
        HashMap map;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new HashMap();
        }
        try {
            Map<String, Object> map2 = JsonExtKt.toMap(new JSONObject(str));
            if (map2 instanceof HashMap) {
                map = (HashMap) map2;
            } else {
                map = null;
            }
            if (map == null) {
                return new HashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ut.mus22", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public static String LIZIZ(int i, String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0])) {
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= i) {
            return null;
        }
        return (String) arrayList.get(i);
    }

    public static void LJFF(MusicDetailFragmentData pageData, String creationId) {
        String str;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        String from = "search_result";
        if (Intrinsics.areEqual("search_result", pageData.getFrom()) || Intrinsics.areEqual("general_search", pageData.getFrom()) || Intrinsics.areEqual("search_for_you_list", pageData.getFrom())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
            eventMapBuilderNewBuilder.appendParam("shoot_way", "single_song");
            String musicId = pageData.getMusicId();
            if (musicId == null) {
                musicId = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_id", musicId);
            if (Intrinsics.areEqual("general_search", pageData.getFrom())) {
                str = "general";
            } else {
                str = "music";
            }
            eventMapBuilderNewBuilder.appendParam("search_type", str);
            if (!Intrinsics.areEqual("general_search", pageData.getFrom())) {
                from = pageData.getFrom();
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", from);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils", "logSearchShootIfNeeded", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V", "0");
        }
    }

    public static boolean LIZ(MusicModel musicModel, MusicDetailFragmentData pageData, Context context) {
        String from;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!MusicAbilityServiceImpl.LJ().LIZ(musicModel, context, true)) {
            if (Intrinsics.areEqual("general_search", pageData.getFrom())) {
                from = "search_result";
            } else {
                from = pageData.getFrom();
            }
            String mid = musicModel.getMusic().getMid();
            String from2 = pageData.getFrom();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (from == null) {
                from = "";
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", from);
            eventMapBuilderNewBuilder.appendParam("action_type", "shoot");
            if (mid == null) {
                mid = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_id", mid);
            if (from2 == null) {
                from2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", from2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_music_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils", "logUserMusicFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            return false;
        }
        if (AccountProxyService.userService().getCurUser().isLive()) {
            DuxToast.showToast(context, R.string.__res_0x7f114f62, (Drawable) null);
            return false;
        }
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().checkIsAlreadyPublished(context)) {
            return false;
        }
        if (!Intrinsics.areEqual("others_homepage", pageData.getFrom()) || !C1337870koI.LIZIZ().configService().shortVideoConfig().isRecording()) {
            return true;
        }
        DuxToast.showToast(context, R.string.__res_0x7f1132d6, (Drawable) null);
        return false;
    }

    public static void LIZJ(AsyncAVService service, Activity activity, MusicModel musicModel, String str, MusicDetailFragmentData pageData, List list) {
        Bundle originBundle;
        String trendsPassThroughJson;
        Object objCreateFailure;
        String trackParams;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        HashMap map = new HashMap();
        musicModel.convertToMusic();
        map.put("is_music_page_auto_play", Integer.valueOf(C1336800kmZ.LJIIIIZZ() ? 1 : 0));
        TrackParams trackingParams = pageData.getTrackingParams();
        if (trackingParams != null) {
            originBundle = trackingParams.getOriginBundle();
        } else {
            originBundle = null;
        }
        String strLIZ = C544300LGf.LIZ(C544300LGf.LIZLLL(originBundle), map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FollowShotDetailParam followShotDetailParamLIZ = C1336170klY.LIZ(pageData);
        if (followShotDetailParamLIZ != null) {
            trendsPassThroughJson = followShotDetailParamLIZ.getTrendsPassThroughJson();
        } else {
            trendsPassThroughJson = null;
        }
        CommonUtilsKt.LIZ(linkedHashMap, trendsPassThroughJson);
        String toolTrackParams = pageData.getToolTrackParams();
        if (toolTrackParams != null) {
            try {
                CommonUtilsKt.LJ(CollectionsKt__CollectionsJVMKt.listOf("trends_page_music_type"), new JSONObject(toolTrackParams), linkedHashMap, null);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ut.mus22", "gotoOneClickFilmAlbumWithMusic", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        TrackParams trackingParams2 = pageData.getTrackingParams();
        if (trackingParams2 != null) {
            trackParams = trackingParams2.getTrackParams();
        } else {
            trackParams = null;
        }
        HashMap mapLJII = LJII(trackParams);
        mapLJII.put("is_half_screen", Integer.valueOf(C098S.LIZIZ(pageData.isHalfScreen()) ? 1 : 0));
        Aweme aweme = pageData.getAweme();
        linkedHashMap.put("trends_type", C1336800kmZ.LJFF(aweme));
        if (!Intrinsics.areEqual(pageData.getEnterMethod(), "click_trends_page_music")) {
            C1022980ccP.LIZIZ("item_sucai_type", AwemeMaterialUtil.LIZIZ(aweme), linkedHashMap);
        }
        String previousPage = pageData.getPreviousPage();
        if (previousPage != null && previousPage.length() > 0) {
            linkedHashMap.put("previous_page", previousPage);
        }
        String enterMethod = pageData.getEnterMethod();
        if (enterMethod != null && enterMethod.length() > 0) {
            linkedHashMap.put("shoot_enter_music_detail_method", enterMethod);
        }
        linkedHashMap.put("shoot_enter_from", "single_song");
        Creation creation = CreationDslKt.creation(new ALambdaS6S2400000_9(str, (String) pageData, (MusicDetailFragmentData) linkedHashMap, (Map<String, String>) mapLJII, (HashMap<String, Object>) strLIZ, (String) list, (List<String>) 0));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, creation, 189));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x02a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r13, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r14, com.ss.android.ugc.aweme.music.model.Music r15, java.util.List r16, java.lang.String r17, java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils.LJI(java.lang.String, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData, com.ss.android.ugc.aweme.music.model.Music, java.util.List, java.lang.String, java.util.Map):void");
    }

    public static void LIZLLL(AsyncAVService service, Activity activity, MusicModel musicModel, String str, MusicDetailFragmentData pageData, List list, RecordPresetResource recordPresetResource, String enterMethod, ReuseMobParamModel reuseMobParamModel, Boolean bool, Map map) {
        Bundle originBundle;
        String trendsPassThroughJson;
        Object objCreateFailure;
        String trackParams;
        ILandingRecordService iLandingRecordServiceLandingRecordService;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(recordPresetResource, "recordPresetResource");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iLandingRecordServiceLandingRecordService = orNull.landingRecordService()) != null && true == iLandingRecordServiceLandingRecordService.needLegoExecutionDegrade()) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.RECORD_PAGE_ENTER);
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "enter record page start degrade");
        }
        HashMap map2 = new HashMap();
        musicModel.convertToMusic();
        map2.put("is_music_page_auto_play", Integer.valueOf(C1336800kmZ.LJIIIIZZ() ? 1 : 0));
        TrackParams trackingParams = pageData.getTrackingParams();
        if (trackingParams != null) {
            originBundle = trackingParams.getOriginBundle();
        } else {
            originBundle = null;
        }
        String strLIZ = C544300LGf.LIZ(C544300LGf.LIZLLL(originBundle), map2);
        if (reuseMobParamModel != null) {
            reuseMobParamModel.setStayTime(System.currentTimeMillis() - reuseMobParamModel.getStayTime());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FollowShotDetailParam followShotDetailParamLIZ = C1336170klY.LIZ(pageData);
        if (followShotDetailParamLIZ != null) {
            trendsPassThroughJson = followShotDetailParamLIZ.getTrendsPassThroughJson();
        } else {
            trendsPassThroughJson = null;
        }
        CommonUtilsKt.LIZ(linkedHashMap, trendsPassThroughJson);
        String toolTrackParams = pageData.getToolTrackParams();
        if (toolTrackParams != null) {
            try {
                CommonUtilsKt.LJ(CollectionsKt__CollectionsJVMKt.listOf("trends_page_music_type"), new JSONObject(toolTrackParams), linkedHashMap, null);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ut.mus22", "gotoRecordPageWithoutLoadResourceWithComposer", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        TrackParams trackingParams2 = pageData.getTrackingParams();
        if (trackingParams2 != null) {
            trackParams = trackingParams2.getTrackParams();
        } else {
            trackParams = null;
        }
        HashMap mapLJII = LJII(trackParams);
        mapLJII.put("is_half_screen", Integer.valueOf(C098S.LIZIZ(pageData.isHalfScreen()) ? 1 : 0));
        Aweme aweme = pageData.getAweme();
        linkedHashMap.put("trends_type", C1336800kmZ.LJFF(aweme));
        if (!Intrinsics.areEqual(pageData.getEnterMethod(), "click_trends_page_music")) {
            C1022980ccP.LIZIZ("item_sucai_type", AwemeMaterialUtil.LIZIZ(aweme), linkedHashMap);
        }
        String previousPage = pageData.getPreviousPage();
        if (previousPage != null && previousPage.length() > 0) {
            linkedHashMap.put("previous_page", previousPage);
        }
        String enterMethod2 = pageData.getEnterMethod();
        if (enterMethod2 != null && enterMethod2.length() > 0) {
            linkedHashMap.put("shoot_enter_music_detail_method", enterMethod2);
        }
        linkedHashMap.put("shoot_enter_from", "single_song");
        linkedHashMap.put("shoot_enter_method", enterMethod);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        service.uiService().recordService().startRecord(activity, CreationDslKt.creation(new ALambdaS0S3900000_9(pageData, (MusicDetailFragmentData) str, (String) activity, (Activity) enterMethod, (String) linkedHashMap, (Map<String, String>) mapLJII, (HashMap<String, Object>) recordPresetResource, (RecordPresetResource) strLIZ, (String) reuseMobParamModel, (ReuseMobParamModel) aweme, (Aweme) list, (List<? extends InteractStickerStruct>) bool, (Boolean) 1)), musicModel, true);
    }
}
