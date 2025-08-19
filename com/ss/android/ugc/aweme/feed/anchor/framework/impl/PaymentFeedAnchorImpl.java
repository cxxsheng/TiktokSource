package com.ss.android.ugc.aweme.feed.anchor.framework.impl;

import O.O;
import X.C1697090u9g;
import X.C1700320uEt;
import X.C946520ad5;
import X.C960300azJ;
import X.InterfaceC1697150u9m;
import X.InterfaceC21639419fh;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.playlet.experiment.VideoAnchorIntoPlayletInnerOptExperiment;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.setting.VideoAnchorIntoPlayletInnerOptSetting;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PaymentFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile PaymentFeedAnchorImpl g;
    public final String a = "PaymentFeedAnchorImpl";
    public final HashMap<String, String> b = new HashMap<>();
    public final IAdSupportService c = LiveAdSupportService.LJIJ();
    public final TransmitHandler d;
    public long e;
    public final C1700320uEt f;

    public static PaymentFeedAnchorImpl LJIIIZ() {
        if (g == null) {
            synchronized (PaymentFeedAnchorImpl.class) {
                if (g == null) {
                    g = new PaymentFeedAnchorImpl();
                }
            }
        }
        return g;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13002;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public PaymentFeedAnchorImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PaymentFeedAnchorImpl_<init>_mHandler");
        this.d = transmitHandler;
        this.f = new C1700320uEt(true);
    }

    public static Map LJIILL(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        try {
            return (Map) GsonUtil.fromJson(commonAnchorBasicInfoStruct.tracerInfo, (Class) new HashMap().getClass());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.pay2", "glex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJIJ(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        Double d;
        if (commonAnchorBasicInfoStruct == null) {
            return false;
        }
        Map mapLJIILL = LJIILL(commonAnchorBasicInfoStruct);
        Object obj = null;
        if (mapLJIILL != null) {
            obj = mapLJIILL.get("is_pending_pkg");
        }
        if (!(obj instanceof Double) || (d = (Double) obj) == null || ((int) d.doubleValue()) != 1) {
            return false;
        }
        return true;
    }

    public final void LJIJJLI(String str) {
        if (this.e != 0) {
            HashMap map = new HashMap();
            map.put("bar_name", "video_anchor");
            map.put("bar_type", "playlet");
            if (str == null) {
                str = "";
            }
            map.put("series_id", str);
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.e));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bar_show_to_click_stay_time", map, "com.ss.android.ugc.aweme.feed.anchor.framework.impl.PaymentFeedAnchorImpl", "com.ss.android.ugc.aweme.feed.anchor.framework.impl.PaymentFeedAnchorImpl", "mobBarShowToClickDuration", "(Ljava/lang/String;)V", "0");
            this.e = 0L;
        }
    }

    public final Uri LIZJ(Uri uri, Aweme aweme) {
        boolean z;
        JSONObject jSONObjectString2JSONObject;
        String aid;
        String authorUid;
        try {
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "anchor_log_extra");
            if (queryParameterSafely != null && queryParameterSafely.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                jSONObjectString2JSONObject = new JSONObject();
            } else {
                AhaUtil.Companion.getClass();
                jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(queryParameterSafely);
                if (jSONObjectString2JSONObject == null) {
                    jSONObjectString2JSONObject = new JSONObject();
                }
            }
            LJJ("from_content_type", UGCMonitor.TYPE_VIDEO, jSONObjectString2JSONObject);
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            LJJ("from_content_id", aid, jSONObjectString2JSONObject);
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                str = authorUid;
            }
            LJJ("from_author_id", str, jSONObjectString2JSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectString2JSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return LJJI(uri, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.im.pay2", "aplex", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uri;
        }
    }

    public final String LJIIIIZZ(Uri uri, String str) {
        Object objCreateFailure;
        Object obj = null;
        if (!VideoAnchorIntoPlayletInnerOptExperiment.LIZ()) {
            return null;
        }
        String strLJII = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJII(str);
        if (!StringExtKt.isNotNullOrEmpty(strLJII)) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("group_id");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("aid");
            if (queryParameter2 != null) {
                queryParameter = queryParameter2;
            }
            if (StringExtKt.isNotNullOrEmpty(queryParameter) && !TextUtils.equals(queryParameter, strLJII)) {
                ALog.i(this.a, O.C("replace, originAwemeId: ", queryParameter, ", newAwemeId: ", strLJII));
            }
            objCreateFailure = uri.buildUpon().appendQueryParameter("aid", strLJII).build().toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.im.pay2", "bunesc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public final Uri LJJI(Uri uri, String str) {
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.areEqual(str2, "anchor_log_extra")) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        builderClearQuery.appendQueryParameter("anchor_log_extra", str);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIFFI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r11, java.lang.String r12) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lc2
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lc2
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            java.lang.String r4 = "anchor_type"
            java.lang.String r3 = ""
            if (r0 == 0) goto Lc7
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Lc7
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Lc7
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L38
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r4)     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L38
            goto L4b
        L38:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.f.an.fra1.im.pay2"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r2)
        L4b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto Lc5
            r2 = r3
        L52:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r7 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L5c:
            java.lang.String r5 = "anchor"
            r8 = 0
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r6 = r12
            r10 = r8
            X.12Zc r5 = X.C19818012Zb.LIZIZ(r5, r6, r7, r8, r9, r10)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r11.LJJ()
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.getEventType()
            if (r1 != 0) goto L74
        L73:
            r1 = r3
        L74:
            java.lang.String r0 = "enter_from"
            r5.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto L85
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L86
        L85:
            r1 = r3
        L86:
            java.lang.String r0 = "author_id"
            r5.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L9d
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L9e
        L9d:
            r1 = r3
        L9e:
            java.lang.String r0 = "anchor_id"
            r5.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto Lb0
            java.lang.String r0 = r0.getGroupIdForMob()
            if (r0 == 0) goto Lb0
            r3 = r0
        Lb0:
            java.lang.String r0 = "group_id"
            r5.LIZJ(r3, r0)
            r5.LIZJ(r2, r4)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r5.LIZLLL(r0, r1)
            r5.LJIIIZ()
        Lc2:
            return
        Lc3:
            r7 = 0
            goto L5c
        Lc5:
            if (r2 != 0) goto L52
        Lc7:
            r2 = r3
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.impl.PaymentFeedAnchorImpl.LJJIFFI(com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):void");
    }

    public static HashMap LJIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String eventType;
        String aid;
        String authorUid;
        String aid2;
        String authorUid2;
        String string;
        Object obj;
        String eventType2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        String eventType3;
        String eventType4;
        String str;
        CommonAnchorStruct commonAnchorStruct;
        String authorUid3;
        Object obj2;
        Pair[] pairArr = new Pair[13];
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String str2 = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        boolean z = false;
        pairArr[0] = TuplesKt.to("enter_from", eventType);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        pairArr[2] = TuplesKt.to("enter_method", "click_label");
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[3] = TuplesKt.to("author_id", authorUid);
        pairArr[4] = TuplesKt.to("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(videoItemParams.getAweme()));
        pairArr[5] = TuplesKt.to("ticket_entrance", "video_anchor");
        pairArr[6] = TuplesKt.to("buyticket_module_form", "video_anchor");
        pairArr[7] = TuplesKt.to("from_content_type", UGCMonitor.TYPE_VIDEO);
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
            aid2 = "";
        }
        pairArr[8] = TuplesKt.to("from_content_id", aid2);
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 == null || (authorUid2 = aweme4.getAuthorUid()) == null) {
            authorUid2 = "";
        }
        pairArr[9] = TuplesKt.to("from_author_id", authorUid2);
        Aweme aweme5 = videoItemParams.getAweme();
        Map mapLJIILL = LJIILL(commonAnchorBasicInfoStruct);
        Unit unit = null;
        if (mapLJIILL != null && (obj2 = mapLJIILL.get("owner_id")) != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            if (aweme5 != null) {
                authorUid3 = aweme5.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            if (TextUtils.equals(authorUid3, string)) {
                z = true;
            }
        }
        String str3 = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[10] = TuplesKt.to("is_creator_anchor", obj);
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 == null || (eventType2 = feedParamLJJ2.getEventType()) == null) {
            eventType2 = "";
        }
        pairArr[11] = TuplesKt.to("enter_from_merge", eventType2);
        String str4 = commonAnchorBasicInfoStruct.id;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[12] = TuplesKt.to("ticket_id", str4);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        try {
            HashMap map = (HashMap) GsonUtil.fromJson(commonAnchorBasicInfoStruct.tracerInfo, (Class) new HashMap().getClass());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    mapHashMapOf.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.pay2", "pro12lp", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        Aweme aweme6 = videoItemParams.getAweme();
        if (aweme6 != null && (commonAnchorStruct = aweme6.commonAnchor) != null) {
            commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo;
        } else {
            commonAnchorBasicInfoStruct2 = null;
        }
        if (LJIJ(commonAnchorBasicInfoStruct2)) {
            str3 = ProfileManager.VERSION;
        }
        mapHashMapOf.put("is_pending_pkg", str3);
        try {
            AnchorAction anchorAction = commonAnchorBasicInfoStruct.action;
            if (anchorAction != null && (str = anchorAction.schema) != null) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNull(uri);
                String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "anchor_add_entrance");
                if (queryParameterSafely != null) {
                    mapHashMapOf.put("anchor_add_entrance", queryParameterSafely);
                }
                String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "star_id");
                if (queryParameterSafely2 != null) {
                    mapHashMapOf.put("star_id", queryParameterSafely2);
                }
                String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(uri, "star_task_id");
                if (queryParameterSafely3 != null) {
                    mapHashMapOf.put("star_task_id", queryParameterSafely3);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.im.pay2", "pro12lp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (MobExp.LIZ()) {
            FeedParam feedParamLJJ3 = videoItemParams.LJJ();
            if (feedParamLJJ3 != null && (eventType4 = feedParamLJJ3.getEventType()) != null) {
                str2 = eventType4;
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(str2, "anchor_entrance", null, videoItemParams.getAweme(), null, Boolean.FALSE);
            if (mapLJII != null) {
                for (Map.Entry<String, String> entry2 : mapLJII.entrySet()) {
                    String value = entry2.getValue();
                    if (value != null) {
                        mapHashMapOf.put(entry2.getKey(), value);
                    }
                }
            }
        } else {
            MobTracker mobTracker = MobTracker.INSTANCE;
            FeedParam feedParamLJJ4 = videoItemParams.LJJ();
            if (feedParamLJJ4 != null && (eventType3 = feedParamLJJ4.getEventType()) != null) {
                str2 = eventType3;
            }
            Aweme aweme7 = videoItemParams.getAweme();
            mobTracker.getClass();
            Map mapLJII2 = MobTracker.LJII(aweme7, str2, true);
            if (mapLJII2 != null) {
                for (Map.Entry entry3 : mapLJII2.entrySet()) {
                    Object value2 = entry3.getValue();
                    if (value2 != null) {
                        mapHashMapOf.put(entry3.getKey(), value2);
                    }
                }
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(videoItemParams.getAweme(), eventMapBuilder);
        mapHashMapOf.putAll(eventMapBuilder.builder());
        return mapHashMapOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    public static void LJJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject.put(str, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.pay2", "pustrwhnot1nu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LJIL(videoItemParams, anchorInfo);
    }

    public static void LIZLLL(Uri.Builder builder, Aweme aweme, String str) {
        String aid;
        String authorUid;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str2;
        CommonAnchorStruct commonAnchorStruct;
        String authorUid2;
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("entrance_form", "video_anchor").appendQueryParameter("enter_from_merge", str).appendQueryParameter("from", "video_anchor").appendQueryParameter("enter_method", "click_label").appendQueryParameter("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme)).appendQueryParameter("ticket_entrance", "video_anchor").appendQueryParameter("buyticket_module_form", "video_anchor").appendQueryParameter("action_type", "click").appendQueryParameter("from_content_type", UGCMonitor.TYPE_VIDEO);
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("from_content_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("from_author_id", authorUid);
        if (aweme != null && (authorUid2 = aweme.getAuthorUid()) != null) {
            str3 = authorUid2;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_id", str3);
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null) {
            commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        } else {
            commonAnchorBasicInfoStruct = null;
        }
        if (LJIJ(commonAnchorBasicInfoStruct)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        builderAppendQueryParameter4.appendQueryParameter("is_pending_pkg", str2).appendQueryParameter("enter_method_for_performance", "video_anchor");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LJIL(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697090u9g.LJI();
        if (this.f.LIZ(anchorView.getContext(), null) || interfaceC1697150u9mLJI == null || (strLJIIIZ = interfaceC1697150u9mLJI.LJIIIZ("previous_page")) == null || strLJIIIZ.length() == 0) {
            String eventType = videoItemParams.getEventType();
            String str = "";
            if (eventType == null) {
                eventType = "";
            }
            C1697090u9g.LJIJJLI(eventType, "from_content_id");
            String eventType2 = videoItemParams.getEventType();
            if (eventType2 != null) {
                str = eventType2;
            }
            C1697090u9g.LJIJJLI(str, "from_content_type");
        }
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(android.view.View r7, com.ss.android.ugc.aweme.feed.model.VideoItemParams r8, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r9, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r10) {
        /*
            r6 = this;
            java.lang.String r3 = "star_task_id"
            java.lang.String r4 = "star_id"
            java.lang.String r5 = "anchor_add_entrance"
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "anchorView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "anchorInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "mUiModuleBusinessScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L65
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r0.commonAnchor     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L65
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L65
            com.ss.ugc.aweme.AnchorAction r0 = r0.action     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L65
            java.lang.String r0 = r0.schema     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L65
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L68
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r2, r5)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L45
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.b     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.put(r5, r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L68
        L45:
            java.lang.String r1 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r2, r4)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L53
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.b     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.put(r4, r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L68
        L53:
            java.lang.String r1 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r2, r3)     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L65
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.b     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.put(r3, r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L68
        L61:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L68
            goto L67
        L65:
            r0 = 0
            goto L61
        L67:
            return
        L68:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.an.fra1.im.pay2"
            java.lang.String r2 = "oancbi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.impl.PaymentFeedAnchorImpl.LJIIZILJ(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac  */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(android.view.View r23, com.ss.android.ugc.aweme.feed.model.VideoItemParams r24, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r25, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r26) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.framework.impl.PaymentFeedAnchorImpl.LJFF(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String aid;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        String str;
        Object objCreateFailure;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697090u9g.LJI();
        boolean z = false;
        if (this.f.LIZ(anchorView.getContext(), null) || interfaceC1697150u9mLJI == null || (strLJIIIZ = interfaceC1697150u9mLJI.LJIIIZ("previous_page")) == null || strLJIIIZ.length() == 0) {
            String eventType = videoItemParams.getEventType();
            Aweme aweme = videoItemParams.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            C1697090u9g.LIZ(eventType, "from_content_id", aid);
            C1697090u9g.LIZ(videoItemParams.getEventType(), "from_content_type", UGCMonitor.TYPE_VIDEO);
        }
        this.e = System.currentTimeMillis();
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null && (commonAnchorStruct = aweme2.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null && (str = anchorAction.schema) != null && str.length() != 0 && VideoAnchorIntoPlayletInnerOptExperiment.LIZ()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.LongRef longRef = new Ref.LongRef();
            long j = 1;
            longRef.element = 1L;
            try {
                Uri uri = Uri.parse(str);
                String host = uri.getHost();
                String path = uri.getPath();
                objectRef.element = uri.getQueryParameter("playlet_id");
                String queryParameter = uri.getQueryParameter("from_order");
                if (queryParameter != null) {
                    j = Long.parseLong(queryParameter);
                }
                longRef.element = j;
                if (TextUtils.equals(host, "playlet") && !TextUtils.equals(path, "/detail") && StringExtKt.isNotNullOrEmpty((String) objectRef.element)) {
                    z = true;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.im.pay2", "pre3ser2d", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                this.d.postDelayed(new Runnable() { // from class: X.0Ecn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
                        String str2 = objectRef.element;
                        playletHelper.LJIL(Boolean.FALSE, Long.valueOf(longRef.element), str2, null, null);
                    }
                }, ((C960300azJ) VideoAnchorIntoPlayletInnerOptSetting.LIZIZ.getValue()).LIZIZ() * 1000);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
