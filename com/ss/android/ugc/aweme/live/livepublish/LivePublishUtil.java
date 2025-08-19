package com.ss.android.ugc.aweme.live.livepublish;

import X.C0LDU;
import X.C0LDV;
import X.C1020003s3;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ugc.aweme.canvas.Canvas;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.StickerAlign;
import com.ss.ugc.aweme.sticker.StickerOffsetFromCanvas;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LivePublishUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(286));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(287));

    public static String LIZ() {
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("index", 9), TuplesKt.to("needParams", new Integer[]{2})));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static Long LJI(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv136.liv137", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
            return lValueOf;
        }
    }

    public static Map LIZJ(ShareParams shareParams) {
        boolean z;
        String str;
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("webcast_room").appendQueryParameter("room_id", String.valueOf(shareParams.getRoomId())).appendQueryParameter("enter_method", "video_bubble").appendQueryParameter("enter_from", "homepage_hot");
        HashMap<String, String> extraParams = shareParams.getExtraParams();
        if (extraParams != null) {
            for (Map.Entry<String, String> entry : extraParams.entrySet()) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        if (shareParams.getRoom() != null) {
            builderAppendQueryParameter.appendQueryParameter("enable_replay", ProfileManager.VERSION);
            z = true;
        } else {
            z = false;
        }
        if (shareParams.getShareScene() == ShareScene.REPLAY) {
            builderAppendQueryParameter.appendQueryParameter("replay_id", String.valueOf(shareParams.getEpisodeId()));
        }
        Pair[] pairArr = new Pair[2];
        StringBuilder sb = StringBuilderCache.get();
        String ownerName = shareParams.getOwnerName();
        if (ownerName == null) {
            ownerName = "";
        }
        sb.append(ownerName);
        if (z) {
            str = "的直播间";
        } else {
            str = "的直播回放";
        }
        sb.append(str);
        pairArr[0] = TuplesKt.to("jumpTitle", StringBuilderCache.release(sb));
        pairArr[1] = TuplesKt.to("jumpUrl", builderAppendQueryParameter.build().toString());
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static JsonObject LJ(ShareParams shareParams) throws NumberFormatException {
        String str;
        String str2;
        Long lLJI;
        Long lLJI2;
        IEpisodeExtraInfo episodeExtra;
        String episodeIdStr;
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("room_id", Long.valueOf(shareParams.getRoomId()));
        jsonObject2.addProperty("episode_id", Long.valueOf(shareParams.getEpisodeId()));
        long j = 0;
        if (shareParams.getEpisodeId() == 0) {
            IRoom room = shareParams.getRoom();
            if (room != null && (episodeExtra = room.getEpisodeExtra()) != null && (episodeIdStr = episodeExtra.getEpisodeIdStr()) != null) {
                j = Long.parseLong(episodeIdStr);
            }
            jsonObject2.addProperty("episode_id", Long.valueOf(j));
        }
        C0LDV sharePublishParam = shareParams.getSharePublishParam();
        String str3 = "";
        if (sharePublishParam == null || (str = sharePublishParam.LJIIIZ) == null) {
            str = "";
        }
        jsonObject2.addProperty("related_review_content", str);
        HashMap<String, String> extraParams = shareParams.getExtraParams();
        if (extraParams != null) {
            for (Map.Entry<String, String> entry : extraParams.entrySet()) {
                String value = entry.getValue();
                if (value != null && LJI(value) != null) {
                    String key = entry.getKey();
                    String value2 = entry.getValue();
                    if (value2 != null) {
                        lLJI2 = LJI(value2);
                    } else {
                        lLJI2 = null;
                    }
                    jsonObject2.addProperty(key, lLJI2);
                } else {
                    jsonObject2.addProperty(entry.getKey(), entry.getValue());
                }
            }
        }
        HashMap<String, String> logExtraParams = shareParams.getLogExtraParams();
        if (logExtraParams != null) {
            for (Map.Entry<String, String> entry2 : logExtraParams.entrySet()) {
                String value3 = entry2.getValue();
                if (value3 != null && LJI(value3) != null) {
                    String key2 = entry2.getKey();
                    String value4 = entry2.getValue();
                    if (value4 != null) {
                        lLJI = LJI(value4);
                    } else {
                        lLJI = null;
                    }
                    jsonObject2.addProperty(key2, lLJI);
                } else {
                    jsonObject2.addProperty(entry2.getKey(), entry2.getValue());
                }
            }
        }
        C0LDV sharePublishParam2 = shareParams.getSharePublishParam();
        if (sharePublishParam2 != null && (str2 = sharePublishParam2.LJIIIZ) != null) {
            str3 = str2;
        }
        jsonObject.addProperty("related_review_content", str3);
        jsonObject.addProperty("vs_extra", GsonProtectorUtils.toJson(GsonHelper.get(), (JsonElement) jsonObject2));
        return jsonObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.ss.ugc.aweme.creation.Activity] */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.ss.ugc.aweme.creation.PoiInfo] */
    /* JADX WARN: Type inference failed for: r18v2, types: [com.ss.ugc.aweme.creation.IMInfo] */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r27v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r34v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r37v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r38v1, types: [com.ss.ugc.aweme.creation.TmpChunJieConfig] */
    /* JADX WARN: Type inference failed for: r39v1, types: [com.ss.ugc.aweme.creation.DyliteRedPacket] */
    /* JADX WARN: Type inference failed for: r41v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r43v1, types: [com.ss.ugc.aweme.creation.FriendStoryEntranceType] */
    /* JADX WARN: Type inference failed for: r44v1, types: [com.ss.ugc.aweme.creation.ApiParameterAppender] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static ShareImageToStoryModel LIZIZ(ShareParams sharaParams, FragmentActivity context) {
        ShareImageToStoryModel shareImageToStoryModel;
        String str;
        ?? r4;
        float x;
        float y;
        String str2;
        String str3;
        String str4;
        Room room;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharaParams, "sharaParams");
        String str5 = "";
        String string = sharaParams.getExtras().getString("MatchPublishHashTag", "");
        try {
            Object objFromJson = new Gson().fromJson(sharaParams.getExtras().getString("MatchPublishData", ""), ShareImageToStoryModel.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            shareImageToStoryModel = (ShareImageToStoryModel) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv136.liv137", "gimparbshp", "java/lang/Exception", ProfileManager.VERSION);
            shareImageToStoryModel = new ShareImageToStoryModel(new ArrayList(), "", "", "", false, new LinkedHashMap(), null, new ArrayList(), null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList());
        }
        Integer numValueOf = null;
        if (CollectionUtils.isEmpty(shareImageToStoryModel.getTextStickerConfigs())) {
            NormalizedLocation normalizedLocation = new NormalizedLocation(0.5f, 0.5f, 1.0f, 0.0f, null, null, null);
            GestureSupport gestureSupport = new GestureSupport(true, true, true, true, 1, null, null);
            StickerOffsetFromCanvas stickerOffsetFromCanvas = new StickerOffsetFromCanvas(0.0f, 0.0f);
            stickerOffsetFromCanvas.setY(((Number) LIZ.getValue()).floatValue());
            BasicConfig basicConfig = new BasicConfig(normalizedLocation, gestureSupport, true, false, "", 0.0f, 0, null, null, stickerOffsetFromCanvas, null);
            Intrinsics.checkNotNull(string);
            str = null;
            r4 = 0;
            shareImageToStoryModel.setTextStickerConfigs(CollectionsKt__CollectionsKt.mutableListOf(new TextStickerConfig(basicConfig, string, null, null, null, null, 14.0f, new ArrayList(), null, StickerAlign.ALIGN_CENTER, null)));
        } else {
            str = null;
            r4 = 0;
            for (TextStickerConfig textStickerConfig : shareImageToStoryModel.getTextStickerConfigs()) {
                StickerOffsetFromCanvas stickeroffsetfromcanvas = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas != null) {
                    x = stickeroffsetfromcanvas.getX();
                } else {
                    x = 0.0f;
                }
                float fDp2px = DuxUnitExtensionKt.dp2px(x);
                StickerOffsetFromCanvas stickeroffsetfromcanvas2 = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas2 != null) {
                    y = stickeroffsetfromcanvas2.getY();
                } else {
                    y = 0.0f;
                }
                float fDp2px2 = DuxUnitExtensionKt.dp2px(y);
                StickerOffsetFromCanvas stickeroffsetfromcanvas3 = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas3 != null) {
                    stickeroffsetfromcanvas3.setX(fDp2px);
                }
                StickerOffsetFromCanvas stickeroffsetfromcanvas4 = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas4 != null) {
                    stickeroffsetfromcanvas4.setY(fDp2px2);
                }
            }
        }
        if (shareImageToStoryModel.getCanvas() == null) {
            shareImageToStoryModel.setCanvas(new Canvas(new ArrayList(), null, null, null, 0.0f, null, null, null, null, null, "", null, null, new ArrayList(), null, null));
        }
        if (sharaParams.getShareSubScene() == ShareSubScene.LiveQuickShot) {
            shareImageToStoryModel.setHeight(Float.valueOf(sharaParams.getExtras().getInt("key_share_live_screen_height", r4)));
            shareImageToStoryModel.setWidth(Float.valueOf(sharaParams.getExtras().getInt("key_share_live_video_width", r4)));
        }
        LandingStrategy landingStrategy = new LandingStrategy(r4, null, null);
        landingStrategy.setNoLanding(true);
        shareImageToStoryModel.setLandingStrategy(landingStrategy);
        if (shareImageToStoryModel.getUnmodifiablePublishParams() == null) {
            shareImageToStoryModel.setUnmodifiablePublishParams(GsonProtectorUtils.toJson(GsonHelper.get(), (JsonElement) LJ(sharaParams)));
        }
        if (shareImageToStoryModel.getExtraInfo() == null || shareImageToStoryModel.getExtraInfo().isEmpty()) {
            shareImageToStoryModel.setExtraInfo(LIZJ(sharaParams));
        }
        if (shareImageToStoryModel.getActivity() == null) {
            shareImageToStoryModel.setActivity(new Activity(null, null, null, null));
            Activity activity = shareImageToStoryModel.getActivity();
            if (activity != null) {
                C0LDV sharePublishParam = sharaParams.getSharePublishParam();
                if (sharePublishParam != null) {
                    numValueOf = Integer.valueOf(sharePublishParam.LIZ);
                }
                activity.setActivityVideoType(String.valueOf(numValueOf));
            }
        }
        if (C1020003s3.LIZIZ(shareImageToStoryModel.getTitle2())) {
            IRoom room2 = sharaParams.getRoom();
            if (room2 != null && (room = (Room) ModelUtilsKt.LIZ(Room.class, room2)) != null) {
                str4 = room.screenCaptureSharingTitle;
            } else {
                str4 = str;
            }
            shareImageToStoryModel.setTitle2(str4);
        }
        if (C1020003s3.LIZIZ(shareImageToStoryModel.getMusicId())) {
            C0LDV sharePublishParam2 = sharaParams.getSharePublishParam();
            if (sharePublishParam2 != null) {
                str3 = sharePublishParam2.LJFF;
            } else {
                str3 = str;
            }
            shareImageToStoryModel.setMusicId(str3);
        }
        String enterFrom = sharaParams.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        shareImageToStoryModel.setEnterFrom(enterFrom);
        if (C1020003s3.LIZIZ(shareImageToStoryModel.getShareFromKey())) {
            shareImageToStoryModel.setShareFromKey(sharaParams.getSharePublishParam().LJI);
        }
        if (C1020003s3.LIZIZ(shareImageToStoryModel.getShareFromType())) {
            shareImageToStoryModel.setShareFromType(sharaParams.getSharePublishParam().LJII);
        }
        if (C1020003s3.LIZIZ(shareImageToStoryModel.getEffectStyleIndex())) {
            shareImageToStoryModel.setEffectStyleIndex(LIZ());
        }
        if (shareImageToStoryModel.getBizdata() == null) {
            BizData bizData = new BizData(str, str, new LinkedHashMap(), str, new LinkedHashMap(), str, str, str, str, str, str, str, str, new LinkedHashMap(), str, str, new ArrayList(), str, str, str, str, new LinkedHashMap(), str, str, str, str, str, str, str, str, str, str, str, str, str);
            HashMap<String, String> logExtraParams = sharaParams.getLogExtraParams();
            if (logExtraParams == null) {
                logExtraParams = new LinkedHashMap<>();
            }
            bizData.setPublishTrackJson(logExtraParams);
            HashMap<String, String> logExtraParams2 = sharaParams.getLogExtraParams();
            if (logExtraParams2 != null && (str2 = logExtraParams2.get("content_type")) != null) {
                str5 = str2;
            }
            bizData.setContentType(str5);
            shareImageToStoryModel.setBizdata(bizData);
        }
        shareImageToStoryModel.setNeedImageIcon(Boolean.FALSE);
        String enterFrom2 = sharaParams.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom2, "getEnterFrom(...)");
        shareImageToStoryModel.setEnterFrom(enterFrom2);
        return shareImageToStoryModel;
    }

    public static ShareVideoToStoryModel LIZLLL(ShareParams shareParams, FragmentActivity context) {
        ShareVideoToStoryModel shareVideoToStoryModel;
        float x;
        float y;
        String str;
        String str2;
        Room room;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        String str3 = "";
        String string = shareParams.getExtras().getString("MatchPublishHashTag", "");
        try {
            Object objFromJson = new Gson().fromJson(shareParams.getExtras().getString("MatchPublishData", ""), ShareVideoToStoryModel.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            shareVideoToStoryModel = (ShareVideoToStoryModel) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv136.liv137", "gviparbshp", "java/lang/Exception", ProfileManager.VERSION);
            shareVideoToStoryModel = new ShareVideoToStoryModel(new ArrayList(), new ArrayList(), "", "", "", "", 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, new LinkedHashMap(), new ArrayList(), null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList());
        }
        NormalizedLocation normalizedLocation = new NormalizedLocation(0.5f, 0.5f, 1.0f, 0.0f, null, null, null);
        GestureSupport gestureSupport = new GestureSupport(true, true, true, true, 1, null, null);
        StickerOffsetFromCanvas stickerOffsetFromCanvas = new StickerOffsetFromCanvas(0.0f, 0.0f);
        stickerOffsetFromCanvas.setY(((Number) LIZIZ.getValue()).floatValue());
        BasicConfig basicConfig = new BasicConfig(normalizedLocation, gestureSupport, true, false, "", 0.0f, 0, null, null, stickerOffsetFromCanvas, null);
        if (CollectionUtils.isEmpty(shareVideoToStoryModel.getTextStickerConfigs())) {
            Intrinsics.checkNotNull(string);
            shareVideoToStoryModel.setTextStickerConfigs(CollectionsKt__CollectionsKt.mutableListOf(new TextStickerConfig(basicConfig, string, null, null, null, null, 14.0f, new ArrayList(), null, StickerAlign.ALIGN_CENTER, null)));
        } else {
            for (TextStickerConfig textStickerConfig : shareVideoToStoryModel.getTextStickerConfigs()) {
                StickerOffsetFromCanvas stickeroffsetfromcanvas = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas != null) {
                    x = stickeroffsetfromcanvas.getX();
                } else {
                    x = 0.0f;
                }
                float fDp2px = DuxUnitExtensionKt.dp2px(x);
                StickerOffsetFromCanvas stickeroffsetfromcanvas2 = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas2 != null) {
                    y = stickeroffsetfromcanvas2.getY();
                } else {
                    y = 0.0f;
                }
                float fDp2px2 = DuxUnitExtensionKt.dp2px(y);
                StickerOffsetFromCanvas stickeroffsetfromcanvas3 = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas3 != null) {
                    stickeroffsetfromcanvas3.setX(fDp2px);
                }
                StickerOffsetFromCanvas stickeroffsetfromcanvas4 = textStickerConfig.getBasic().getStickeroffsetfromcanvas();
                if (stickeroffsetfromcanvas4 != null) {
                    stickeroffsetfromcanvas4.setY(fDp2px2);
                }
            }
        }
        if (shareVideoToStoryModel.getCanvas() == null) {
            shareVideoToStoryModel.setCanvas(new Canvas(new ArrayList(), null, null, null, 0.0f, null, null, null, null, null, "", null, null, new ArrayList(), null, null));
        }
        LandingStrategy landingStrategy = new LandingStrategy(false, null, null);
        landingStrategy.setNoLanding(true);
        shareVideoToStoryModel.setLandingStrategy(landingStrategy);
        if (shareParams.getShareSubScene() == ShareSubScene.LiveQuickRecord) {
            shareVideoToStoryModel.setHeight(shareParams.getExtras().getInt("key_share_live_screen_height", 0));
            shareVideoToStoryModel.setWidth(shareParams.getExtras().getInt("key_share_live_screen_width", 0));
            shareVideoToStoryModel.setDuration(shareParams.getExtras().getLong("key_share_live_video_width", 0L));
        }
        if (shareVideoToStoryModel.getUnmodifiablePublishParams() == null) {
            shareVideoToStoryModel.setUnmodifiablePublishParams(GsonProtectorUtils.toJson(GsonHelper.get(), (JsonElement) LJ(shareParams)));
        }
        if (shareVideoToStoryModel.getExtraInfo() == null || shareVideoToStoryModel.getExtraInfo().isEmpty()) {
            shareVideoToStoryModel.setExtraInfo(LIZJ(shareParams));
        }
        if (shareVideoToStoryModel.getActivity() == null) {
            Integer numValueOf = null;
            shareVideoToStoryModel.setActivity(new Activity(null, null, null, null));
            Activity activity = shareVideoToStoryModel.getActivity();
            if (activity != null) {
                C0LDV sharePublishParam = shareParams.getSharePublishParam();
                if (sharePublishParam != null) {
                    numValueOf = Integer.valueOf(sharePublishParam.LIZ);
                }
                activity.setActivityVideoType(String.valueOf(numValueOf));
            }
        }
        if (C1020003s3.LIZIZ(shareVideoToStoryModel.getTitle2())) {
            IRoom room2 = shareParams.getRoom();
            if (room2 != null && (room = (Room) ModelUtilsKt.LIZ(Room.class, room2)) != null) {
                str2 = room.screenCaptureSharingTitle;
            } else {
                str2 = null;
            }
            shareVideoToStoryModel.setTitle2(str2);
        }
        String enterFrom = shareParams.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        shareVideoToStoryModel.setEnterFrom(enterFrom);
        if (C1020003s3.LIZIZ(shareVideoToStoryModel.getShareFromKey())) {
            shareVideoToStoryModel.setShareFromKey(shareParams.getSharePublishParam().LJI);
        }
        if (C1020003s3.LIZIZ(shareVideoToStoryModel.getShareFromType())) {
            shareVideoToStoryModel.setShareFromType(shareParams.getSharePublishParam().LJII);
        }
        if (C1020003s3.LIZIZ(shareVideoToStoryModel.getEffectStyleIndex())) {
            shareVideoToStoryModel.setEffectStyleIndex(LIZ());
        }
        if (shareVideoToStoryModel.getBizdata() == null) {
            BizData bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
            HashMap<String, String> logExtraParams = shareParams.getLogExtraParams();
            Intrinsics.checkNotNullExpressionValue(logExtraParams, "getLogExtraParams(...)");
            bizData.setPublishTrackJson(logExtraParams);
            HashMap<String, String> logExtraParams2 = shareParams.getLogExtraParams();
            if (logExtraParams2 != null && (str = logExtraParams2.get("content_type")) != null) {
                str3 = str;
            }
            bizData.setContentType(str3);
            shareVideoToStoryModel.setBizdata(bizData);
        }
        String enterFrom2 = shareParams.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom2, "getEnterFrom(...)");
        shareVideoToStoryModel.setEnterFrom(enterFrom2);
        return shareVideoToStoryModel;
    }

    public static void LJFF(ShareParams shareParams, PublishType publishType, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (shareParams != null) {
            HashMap<String, String> logExtraParams = shareParams.getLogExtraParams();
            Intrinsics.checkNotNullExpressionValue(logExtraParams, "getLogExtraParams(...)");
            linkedHashMap.putAll(logExtraParams);
        }
        linkedHashMap.put("share_type", str);
        int i = C0LDU.LIZ[publishType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    linkedHashMap.put("content_type", "highlights");
                }
            } else {
                linkedHashMap.put("content_type", "screencat");
            }
        } else {
            linkedHashMap.put("content_type", "screenshot");
        }
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("platform", "publish");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", linkedHashMap, "com.ss.android.ugc.aweme.live.livepublish.LivePublishUtil", "com.ss.android.ugc.aweme.live.livepublish.LivePublishUtil", "logPublishClick", "(Lcom/bytedance/android/livehostapi/business/depend/share/ShareParams;Lcom/ss/android/ugc/aweme/live/livepublish/PublishType;Ljava/lang/String;)V", "0");
    }
}
