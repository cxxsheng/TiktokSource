package com.ss.android.ugc.aweme.playlet.push;

import X.C1697090u9g;
import X.C1B2D;
import X.C2226908hE;
import X.C447300HZd;
import X.C464450I3c;
import Y.AConsumerS115S0100000_28;
import Y.AOSubscribeS0S0600003_13;
import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.push.PushImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterActivity;
import com.ss.android.ugc.aweme.playlet.model.PlayletPushLandingParam;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushApi;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.ALambdaS8S0410000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PlayletCustomPushUtil {
    public static boolean LIZIZ;
    public static Disposable LIZJ;
    public static long LIZLLL;
    public static final PlayletCustomPushUtil LIZ = new PlayletCustomPushUtil();
    public static final C1B2D LJ = new ActivityStack.OnAppBackGroundListener() { // from class: X.1B2D
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onAppBackground() {
            /*
                Method dump skipped, instructions count: 325
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1B2D.onAppBackground():void");
        }
    };

    public static boolean LIZ(Intent intent) {
        String stringExtra;
        if (intent != null) {
            stringExtra = intent.getStringExtra("intent_key_from_playlet_custom_push");
        } else {
            stringExtra = null;
        }
        return Intrinsics.areEqual(stringExtra, ProfileManager.VERSION);
    }

    public static PlayletPushLandingParam LIZIZ(Intent intent) {
        Object objCreateFailure;
        PlayletPushLandingParam playletPushLandingParam;
        Object obj = null;
        if (intent == null) {
            return null;
        }
        Serializable serializableExtra = intent.getSerializableExtra("intent_key_playlet_custom_push_landing_param");
        if (!(serializableExtra instanceof PlayletPushLandingParam) || (playletPushLandingParam = (PlayletPushLandingParam) serializableExtra) == null) {
            String stringExtra = intent.getStringExtra("intent_key_playlet_custom_push_landing_param");
            if (!(!TextUtils.isEmpty(stringExtra)) || stringExtra == null) {
                return null;
            }
            try {
                objCreateFailure = (PlayletPushLandingParam) GsonUtil.fromJson(stringExtra, PlayletPushLandingParam.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.pus.PlayletCustomPushUtil", "getLandingParams", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (PlayletPushLandingParam) obj;
        }
        return playletPushLandingParam;
    }

    public static void LIZLLL(Intent intent) {
        String templateType;
        String btnName;
        String area;
        String playletId;
        NotificationManager notificationManager;
        String pushBodyOrigin;
        Object objCreateFailure;
        String playletId2;
        if (intent == null) {
            return;
        }
        PlayletPushLandingParam playletPushLandingParamLIZIZ = LIZIZ(intent);
        PlayletPushKevaUtil.LIZ().erase("playlet_custom_push_show_count");
        PlayletPushKevaUtil.LIZ().erase("playlet_custom_push_last_show_time");
        Pair[] pairArr = new Pair[5];
        String str = "";
        if (playletPushLandingParamLIZIZ == null || (templateType = playletPushLandingParamLIZIZ.getTemplateType()) == null) {
            templateType = "";
        }
        pairArr[0] = TuplesKt.to("template_type", templateType);
        if (playletPushLandingParamLIZIZ == null || (btnName = playletPushLandingParamLIZIZ.getBtnName()) == null) {
            btnName = "";
        }
        pairArr[1] = TuplesKt.to("btn_name", btnName);
        if (playletPushLandingParamLIZIZ == null || (area = playletPushLandingParamLIZIZ.getArea()) == null) {
            area = "";
        }
        pairArr[2] = TuplesKt.to("area", area);
        if (playletPushLandingParamLIZIZ == null || (playletId = playletPushLandingParamLIZIZ.getPlayletId()) == null) {
            playletId = "";
        }
        pairArr[3] = TuplesKt.to("playlet_id", playletId);
        if (playletPushLandingParamLIZIZ != null && (playletId2 = playletPushLandingParamLIZIZ.getPlayletId()) != null) {
            str = playletId2;
        }
        pairArr[4] = TuplesKt.to("ce_content_id", str);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        JSONObject jSONObject = null;
        C1697090u9g.LJIILJJIL("playlet_push_click", "playlet_push_click", mapMapOf, null, null);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        Object systemService = validTopActivity.getSystemService("notification");
        if ((systemService instanceof NotificationManager) && (notificationManager = (NotificationManager) systemService) != null) {
            notificationManager.cancel(74632);
            if (playletPushLandingParamLIZIZ != null && (pushBodyOrigin = playletPushLandingParamLIZIZ.getPushBodyOrigin()) != null) {
                try {
                    PushBody pushBody = new PushBody(new JSONObject(pushBodyOrigin));
                    PushImpl pushImpl = C447300HZd.LIZ;
                    if (mapMapOf != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(mapMapOf);
                    }
                    pushImpl.LJIIL(validTopActivity, pushBody, true, jSONObject);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.pus.PlayletCustomPushUtil", "onPushClick", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[PHI: r5
      0x0040: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v1 java.lang.String), (r5v9 java.lang.String) binds: [B:18:0x0038, B:20:0x003e, B:43:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.content.Intent r8) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "id"
            java.lang.String r5 = r8.getStringExtra(r0)
            r4 = 0
            if (r5 == 0) goto L98
            int r0 = r5.length()
            if (r0 == 0) goto L98
            r0 = 0
        L13:
            java.lang.String r1 = ","
            r7 = 0
            if (r0 == 0) goto L38
            java.lang.String r0 = "aweme_id_list"
            java.lang.String r2 = r8.getStringExtra(r0)
            if (r2 == 0) goto L38
            int r0 = r2.length()
            if (r0 == 0) goto L38
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r6 = 6
            r5 = r4
            java.util.List r0 = kotlin.text.StringsKt.split$default(r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto L96
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            java.lang.String r5 = (java.lang.String) r5
        L38:
            if (r5 == 0) goto L40
            int r0 = r5.length()
            if (r0 != 0) goto L62
        L40:
            java.lang.String r0 = "aid_list"
            java.lang.String r2 = r8.getStringExtra(r0)
            if (r2 == 0) goto L60
            int r0 = r2.length()
            if (r0 == 0) goto L60
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r6 = 6
            r5 = r4
            java.util.List r0 = kotlin.text.StringsKt.split$default(r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto L9b
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            java.lang.String r5 = (java.lang.String) r5
        L60:
            if (r5 == 0) goto L9b
        L62:
            int r0 = r5.length()
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.playlet.model.PlayletPushLandingParam r0 = LIZIZ(r8)
            if (r0 == 0) goto L95
            long r0 = r0.getProgress()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L95
            long r3 = r0.longValue()
            if (r5 == 0) goto L95
            int r0 = r5.length()
            if (r0 == 0) goto L95
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L95
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1.<init>(r5, r0)
            com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushContinuePlayService.LIZ = r1
        L95:
            return
        L96:
            r5 = r7
            goto L40
        L98:
            r0 = 1
            goto L13
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushUtil.LJFF(android.content.Intent):void");
    }

    public static void LJ(String str, String str2) {
        Disposable disposable = LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        PlayletCustomPushApi.LIZ.getClass();
        LIZJ = PlayletCustomPushApi.Companion.LIZIZ.getValue().getPlayletPushInfo(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS405S0000000_46.get$arr$(258), 81), new AConsumerS115S0100000_28((Function1) AFLambdaS362S0000000_9.get$arr$(176), 81));
    }

    public static void LJI(PletletPushResponse pushInfo, PushBody pushBody) {
        NotificationManager notificationManager;
        boolean z;
        Intrinsics.checkNotNullParameter(pushInfo, "pushInfo");
        Intrinsics.checkNotNullParameter(pushBody, "pushBody");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        Object systemService = validTopActivity.getSystemService("notification");
        if ((systemService instanceof NotificationManager) && (notificationManager = (NotificationManager) systemService) != null) {
            if (pushInfo.getTemplateType() == 1) {
                z = true;
            } else {
                z = false;
            }
            ALambdaS113S0400000_36 aLambdaS113S0400000_36 = new ALambdaS113S0400000_36(validTopActivity, notificationManager, pushInfo, pushBody, 6);
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(validTopActivity.getResources(), R.drawable.__res_0x7f081850);
            C2226908hE c2226908hE = new C2226908hE(null, CollectionsKt__CollectionsJVMKt.listOf(pushInfo.getSeriesCoverUrl()));
            float fLIZJ = FunctoolsKt.LIZJ(40);
            float fLIZJ2 = FunctoolsKt.LIZJ(52);
            float fLIZJ3 = FunctoolsKt.LIZJ(4);
            Intrinsics.checkNotNull(bitmapDecodeResource);
            Bitmap.Config bitmapConfig = Bitmap.Config.RGB_565;
            Intrinsics.checkNotNullParameter(bitmapDecodeResource, "default");
            Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
            Observable observableCreate = Observable.create(new AOSubscribeS0S0600003_13(fLIZJ, fLIZJ2, fLIZJ3, validTopActivity, bitmapConfig, bitmapDecodeResource, null, c2226908hE, null, 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS8S0410000_10((Context) validTopActivity, (Context) pushInfo, (PletletPushResponse) z, (boolean) pushBody, (PushBody) aLambdaS113S0400000_36, (Function1<? super RemoteViews, Unit>) 1), 81), new AConsumerS115S0100000_28((Function1) AFLambdaS362S0000000_9.get$arr$(175), 81));
        }
    }

    public static PendingIntent LIZJ(Context context, PletletPushResponse pletletPushResponse, boolean z, String str, int i, PushBody pushBody) throws JSONException {
        String strLJIL;
        PlayletPushLandingParam playletPushLandingParam = new PlayletPushLandingParam(pletletPushResponse.getSeriesId(), String.valueOf(pletletPushResponse.getTemplateType()), pletletPushResponse.getButtonTitle(), str, pletletPushResponse.getWacthedProgress(), pushBody.LIZIZ());
        if (z) {
            if (context instanceof PlayletVideoPlayActivity) {
                Lazy lazy = PlayletCustomPushExp.LIZ;
                if (((Number) PlayletCustomPushLandingPageExp.LIZ.getValue()).intValue() == 1) {
                    PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                    SeriesStructV2 seriesStructV2 = new SeriesStructV2();
                    seriesStructV2.seriesId = pletletPushResponse.getSeriesId();
                    SeriesStatsStruct seriesStatsStruct = new SeriesStatsStruct();
                    seriesStatsStruct.currentEpisode = pletletPushResponse.getEpisode();
                    seriesStructV2.stats = seriesStatsStruct;
                    playletVideoParam.setSeriesInfo(seriesStructV2);
                    playletVideoParam.setPlayletId(pletletPushResponse.getSeriesId());
                    playletVideoParam.setEnterEpisode(pletletPushResponse.getEpisode());
                    playletVideoParam.setPreviousPage("playlet_push");
                    playletVideoParam.setEnterData(new EnterData("playlet_push", null, null, null, null, null, null, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_page_openway", "playlet_push"))));
                    playletVideoParam.setAid(pletletPushResponse.getItemId());
                    Intent intent = new Intent(context, (Class<?>) PlayletVideoPlayActivity.class);
                    intent.putExtra("intent_key_from_playlet_custom_push", ProfileManager.VERSION);
                    intent.putExtra("intent_key_playlet_custom_push_landing_param", playletPushLandingParam);
                    intent.putExtra("playlet_video_list_params", playletVideoParam);
                    intent.putExtra("id", pletletPushResponse.getItemId());
                    intent.addFlags(805306368);
                    PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 201326592);
                    Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
                    return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
                }
            }
            if (context instanceof PlayletCenterActivity) {
                Lazy lazy2 = PlayletCustomPushExp.LIZ;
                if (((Number) PlayletCustomPushLandingPageExp.LIZ.getValue()).intValue() == 0) {
                    Intent intent2 = new Intent(context, context.getClass());
                    intent2.addFlags(805306368);
                    intent2.putExtra("intent_key_from_playlet_custom_push", ProfileManager.VERSION);
                    intent2.putExtra("previous_page", "playlet_push");
                    intent2.putExtra("intent_key_playlet_custom_push_landing_param", playletPushLandingParam);
                    intent2.putExtra("aweme_id_list", pletletPushResponse.getItemId());
                    PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent2, 201326592);
                    Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity2, "getActivity(...)");
                    return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity2;
                }
            }
        }
        Lazy lazy3 = PlayletCustomPushExp.LIZ;
        Lazy lazy4 = PlayletCustomPushLandingPageExp.LIZ;
        if (((Number) lazy4.getValue()).intValue() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://playlet?playlet_id=");
            sb.append(pletletPushResponse.getSeriesId());
            sb.append("&from=playlet_push&enter_method=video&from_order=");
            sb.append(Long.valueOf(pletletPushResponse.getEpisode()));
            sb.append("&hide_panel=1&aid=");
            sb.append(pletletPushResponse.getItemId());
            strLJIL = C1697090u9g.LJIL(null, StringBuilderCache.release(sb), "playlet_push", null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_page_openway", "playlet_push")));
        } else if (PlayletTabService.LJJIJIIJI().LJIJJLI()) {
            strLJIL = "aweme://land_tab?tabid=homepage_playlet_stream&from=playlet_push&with_sky_view_open=0";
        } else {
            strLJIL = "aweme://playlet_center?previous_page=playlet_push&from=playlet_push&with_sky_view_open=0";
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLJIL).buildUpon();
        if (((Number) lazy4.getValue()).intValue() != 1) {
            builderBuildUpon.appendQueryParameter("aid_list", pletletPushResponse.getItemId());
        }
        String string = builderBuildUpon.appendQueryParameter("intent_key_from_playlet_custom_push", ProfileManager.VERSION).appendQueryParameter("intent_key_playlet_custom_push_landing_param", FormatExtensionKtKt.toJSONString(playletPushLandingParam)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intent intent3 = new Intent();
        intent3.setPackage(context.getPackageName());
        intent3.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        intent3.putExtra("intent_key_from_playlet_custom_push", ProfileManager.VERSION);
        intent3.putExtra("intent_key_playlet_custom_push_landing_param", playletPushLandingParam);
        C464450I3c.LIZ.getClass();
        intent3.setData(Uri.parse(C464450I3c.LJFF(string)).buildUpon().build());
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent3, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity3, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity3;
    }
}
