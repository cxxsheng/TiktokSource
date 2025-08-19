package com.ss.android.ugc.aweme.feed.ui;

import X.C1318760kJT;
import X.C19U8;
import X.C21571919Nq;
import X.C928740aAP;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.settings.LogLiveSpanForADSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS114S1000000_19;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import pl.droidsonroids.gif.GifDrawable;

/* loaded from: classes40.dex */
public final class GifImageSpanUtilsKt {
    public static final boolean isLivingOfAtUser(TextExtraStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (struct.getType() == 0) {
            if (struct.getSubtype() == 3 || struct.getSubtype() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final String getVideoPointType(Aweme aweme) {
        String taskId;
        if (aweme == null) {
            return "";
        }
        AwemeNationalTask awemeNationalTask = aweme.getAwemeNationalTask();
        if (awemeNationalTask != null && (taskId = awemeNationalTask.getTaskId()) != null && taskId.length() != 0) {
            return "task_video";
        }
        if (Intrinsics.areEqual(aweme.getLiveType(), "live_record")) {
            return EnterInfiniBlockUtil.LIVE_AUDIENCE_RECORD;
        }
        return "normal_video";
    }

    public static final long getLiveUidFromDesc(Aweme aweme) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = -1L;
        if (aweme != null && !CollectionUtils.isEmpty(aweme.getTextExtra())) {
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            Intrinsics.checkNotNull(textExtra);
            Iterator<TextExtraStruct> it = textExtra.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TextExtraStruct next = it.next();
                Intrinsics.checkNotNull(next);
                if (isLivingOfAtUser(next) && !StringUtils.isEmpty(next.getUserId())) {
                    tryCatch(new ALambdaS534S0200000_9(longRef, next, 15), AFLambdaS353S0000000_1.get$arr$(280));
                    break;
                }
            }
            return longRef.element;
        }
        return longRef.element;
    }

    public static final boolean isUnLiveFromCache(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Long l = (Long) tryCatch(new ALambdaS114S1000000_19(uid, 6), AFLambdaS353S0000000_1.get$arr$(280));
        if (l == null) {
            return false;
        }
        Long lLJFF = LiveOuterService.LLLLLLIL().LLIFFJFJJ().LJFF(Long.valueOf(l.longValue()));
        if (lLJFF != null && lLJFF.longValue() == 0) {
            return true;
        }
        return false;
    }

    public static final boolean canJumpLiveRoom(Aweme aweme, TextExtraStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (aweme == null) {
            return false;
        }
        if (TextUtils.isEmpty(struct.getUserId())) {
            CrashlyticsWrapper.log("gifSpanUtils", "can not jump room:: userid is empty");
            return false;
        }
        String userId = struct.getUserId();
        if (userId == null) {
            userId = "";
        }
        if (isUnLiveFromCache(userId)) {
            CrashlyticsWrapper.log("gifSpanUtils", "can not jump room:: userid is not live from cache");
            return false;
        }
        if (!isCorrectTextExtraStruct(aweme, struct) || !isLivingOfAtUser(struct)) {
            return false;
        }
        return true;
    }

    public static final Map<String, Object> getAdExtraData(Aweme aweme, TextExtraStruct textExtraStruct) {
        String starAtlasLogExtra;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", tryCatch(new ALambdaS871S0100000_40(textExtraStruct, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), AFLambdaS353S0000000_1.get$arr$(280)));
        linkedHashMap.put("anchor_id", textExtraStruct.getUserId());
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null && (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) != null) {
            linkedHashMap.put("star_atlas_log_extra", starAtlasLogExtra);
        }
        return linkedHashMap;
    }

    public static final String getEnterFromMerge(String str, boolean z) {
        String str2;
        if (((Boolean) LogLiveSpanForADSettings.LIZ.getValue()).booleanValue()) {
            if (TextUtils.equals(str, "homepage_hot")) {
                str2 = "homepage_hot_star_video";
            } else {
                str2 = "star_video";
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("_ad");
                return StringBuilderCache.release(sb);
            }
            return str2;
        }
        return str;
    }

    public static final boolean isGifSpan(Aweme aweme, TextExtraStruct textExtraStruct) {
        if (aweme == null) {
            return false;
        }
        if (TextUtils.isEmpty(textExtraStruct.getUserId())) {
            CrashlyticsWrapper.log("gifSpanUtils", "userid is empty");
            return false;
        }
        String userId = textExtraStruct.getUserId();
        if (userId == null) {
            userId = "";
        }
        if (isUnLiveFromCache(userId)) {
            CrashlyticsWrapper.log("gifSpanUtils", "userid is not live from cache");
            return false;
        }
        if (!isCorrectTextExtraStruct(aweme, textExtraStruct) || textExtraStruct.getType() != 0 || textExtraStruct.getSubtype() != 4) {
            return false;
        }
        return true;
    }

    public static final Object tryCatch(Function0 tryBlock, Function1 catchBlock) {
        Intrinsics.checkNotNullParameter(catchBlock, "catchBlock");
        Intrinsics.checkNotNullParameter(tryBlock, "tryBlock");
        try {
            return tryBlock.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.gif16", "trcat1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("gifSpanUtils", "trycatch " + e.getStackTrace());
            catchBlock.invoke(e);
            return null;
        }
    }

    public static final boolean isCorrectTextExtraStruct(Aweme aweme, TextExtraStruct textExtraStruct) {
        if (aweme == null || aweme.getDesc() == null || textExtraStruct.getStart() < 0 || textExtraStruct.getEnd() < 0) {
            return false;
        }
        int end = textExtraStruct.getEnd();
        String desc = aweme.getDesc();
        Intrinsics.checkNotNull(desc);
        if (end > desc.length()) {
            return false;
        }
        int start = textExtraStruct.getStart();
        String desc2 = aweme.getDesc();
        Intrinsics.checkNotNull(desc2);
        if (start >= desc2.length() || textExtraStruct.getStart() >= textExtraStruct.getEnd() || TextUtils.isEmpty(textExtraStruct.getUserId())) {
            return false;
        }
        return true;
    }

    public static final void liveVideoPointEvent(Aweme aweme, TextExtraStruct textExtraStruct, String actionType) throws JSONException {
        AwemeStarAtlas starAtlasInfo;
        String starAtlasLogExtra;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action_type", actionType);
        jSONObject.put("video_point_type", getVideoPointType(aweme));
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        jSONObject.put("video_id", aid);
        if (textExtraStruct != null) {
            jSONObject.put("anchor_id", textExtraStruct.getUserId());
            jSONObject.put("room_id", tryCatch(new ALambdaS871S0100000_40(textExtraStruct, 148), AFLambdaS353S0000000_1.get$arr$(280)));
        }
        if (aweme != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) != null) {
            jSONObject.put("star_atlas_log_extra", starAtlasLogExtra);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_point", jSONObject, "com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt", "com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt", "liveVideoPointEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", ProfileManager.VERSION);
    }

    public static final void logLiveShow(Aweme aweme, TextExtraStruct textExtraStruct, String str) throws JSONException {
        boolean zIsAd;
        String aid;
        String requestId;
        String logExtra;
        if (textExtraStruct == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action_type", "click");
        jSONObject.put("video_point_type", getVideoPointType(aweme));
        if (aweme != null) {
            zIsAd = aweme.isAd();
        } else {
            zIsAd = false;
        }
        jSONObject.put("enter_from_merge", getEnterFromMerge(str, zIsAd));
        jSONObject.put("enter_method", "video_point");
        Long creativeId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("video_id", aid);
        jSONObject.put("anchor_id", textExtraStruct.getUserId());
        jSONObject.put("room_id", tryCatch(new ALambdaS871S0100000_40(textExtraStruct, 149), AFLambdaS353S0000000_1.get$arr$(280)));
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject.put("request_id", requestId);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(!mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                jSONObject.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", jSONObject, "com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt", "com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt", "logLiveShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Ljava/lang/String;)V", ProfileManager.VERSION);
        if (aweme != null && aweme.isAd()) {
            ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            } else {
                logExtra = null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            }
            iCommerceServiceLJIILLIIL.LJIILIIL("draw_ad", "othershow", "anchor", logExtra, creativeId, getAdExtraData(aweme, textExtraStruct), null);
        }
    }

    public static final C21571919Nq setGifSpan4LiveUser(MentionTextView mentionTextView, List<? extends TextExtraStruct> list, Aweme aweme, C1318760kJT dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return setGifSpan4LiveUser(mentionTextView, list, aweme, dataCenter, null);
    }

    public static final void jumpLiveRoom(Context context, Aweme aweme, TextExtraStruct struct, String str) throws JSONException {
        int awemePosition;
        String logExtra;
        Long creativeId;
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (aweme != null && context != null && !TextUtils.isEmpty(struct.getUserId())) {
            liveVideoPointEvent(aweme, struct, "click");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f111adb).show();
                return;
            }
            String enterFromMerge = getEnterFromMerge(str, aweme.isAd());
            if (TextUtils.equals(str, "homepage_follow")) {
                awemePosition = aweme.getAwemePosition();
            } else {
                awemePosition = -1;
            }
            if (aweme.isAd()) {
                ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                } else {
                    logExtra = null;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    creativeId = awemeRawAdLIZIZ2.getCreativeId();
                } else {
                    creativeId = null;
                }
                iCommerceServiceLJIILLIIL.LJIILIIL("draw_ad", "click", "anchor", logExtra, creativeId, getAdExtraData(aweme, struct), null);
            }
            Bundle bundle = new Bundle();
            bundle.putString("live.intent.extra.ENTER_AWEME_ID", aweme.getAid());
            bundle.putString("enter_method", "video_point");
            bundle.putInt("order", awemePosition);
            bundle.putString("video_point_type", getVideoPointType(aweme));
            bundle.putString("live.intent.extra.REQUEST_ID", aweme.getRequestId());
            User user = new User();
            user.setUid(struct.getUserId());
            tryCatch(new ALambdaS565S0200000_40(user, struct, 18), AFLambdaS353S0000000_1.get$arr$(280));
            user.roomData = struct.getLiveData();
            C928740aAP.LJII(context, aweme, user, enterFromMerge, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, X.19U8] */
    public static final C21571919Nq setGifSpan4LiveUser(MentionTextView mentionTextView, List<? extends TextExtraStruct> list, Aweme aweme, C1318760kJT dataCenter, AsyncQuery asyncQuery) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (mentionTextView != null && list != null && !list.isEmpty() && aweme != null) {
            Context context = mentionTextView.getContext();
            for (TextExtraStruct textExtraStruct : list) {
                if (isLivingOfAtUser(textExtraStruct)) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (isGifSpan(aweme, textExtraStruct)) {
                        try {
                            objectRef.element = new C19U8(new GifDrawable(context.getResources(), R.drawable.__res_0x7f0813b7), mentionTextView, MathKt__MathJVMKt.roundToInt(UIUtils.getScreenWidth(context) - (UIUtils.dip2Px(context, 100.0f) + context.getResources().getDimension(R.dimen.__res_0x7f070313))), MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 85.0f)), textExtraStruct, dataCenter);
                            if (asyncQuery != null) {
                                asyncQuery.LJJ(new ALambdaS300S0300000_26(mentionTextView, (MentionTextView) textExtraStruct, (TextExtraStruct) objectRef, (Ref.ObjectRef<C19U8>) 2));
                            } else {
                                mentionTextView.LJJI(textExtraStruct.getStart(), textExtraStruct.getEnd(), objectRef.element);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.gif16", "segifspa7livus", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            CrashlyticsWrapper.log("gifSpanUtils", "create gifspan crash");
                        }
                        CrashlyticsWrapper.log("gifSpanUtils", "gif span create");
                        return new C21571919Nq((C19U8) objectRef.element, textExtraStruct);
                    }
                    CrashlyticsWrapper.log("gifSpanUtils", "span not create, show at");
                    return new C21571919Nq((C19U8) objectRef.element, textExtraStruct);
                }
            }
            return null;
        }
        return null;
    }
}
