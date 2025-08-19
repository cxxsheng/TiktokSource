package com.ss.android.ugc.aweme.shortvideo.util;

import X.C966330b92;
import X.C966340b93;
import X.C967760bBL;
import X.C977650bRI;
import Y.AConsumerS129S0100000_42;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.util.VideoMicroAppAnchorPermissionApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class MicroAppPublishHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ExtensionMisc extensionMisc, AnchorTransData anchorTransData, Function1 onSuccess, final Function0 function0) {
        String mpShootWay;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        final AnchorTransData anchor = anchorTransData;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (anchor.getBusinessType() == AnchorBusinessType.MICRO_APP.getTYPE()) {
            OpenPlatformMicroAppExtraInfo microAppExtraInfo = extensionMisc.getMicroAppExtraInfo();
            String str = "";
            if (microAppExtraInfo == null || (mpShootWay = microAppExtraInfo.getMpShootWay()) == null) {
                mpShootWay = "";
            }
            if (mpShootWay.length() == 0) {
                mpShootWay = "direct_shoot";
            }
            try {
                objCreateFailure = (MicroAppModel) GsonUtil.fromJson(anchor.getAnchorContent(), MicroAppModel.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.mic2", "apmpsho4way", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            MicroAppModel microAppModel = (MicroAppModel) objCreateFailure;
            if (microAppModel != null) {
                try {
                    objCreateFailure2 = new JSONObject(microAppModel.getExtra());
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.uti.mic2", "apmpsho4way", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure2;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("mp_shoot_way", mpShootWay);
                microAppModel.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                String json = GsonUtil.toJson(microAppModel);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                anchor = anchor.copy(anchor.from, anchor.businessType, json, anchor.title, anchor.anchorTag, anchor.source, anchor.id, anchor.anchorIcon, anchor.publishParams);
            }
            C966330b92 c966330b92 = C966340b93.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            C966330b92 c966330b922 = C966340b93.LIZ;
            C966330b92 c966330b923 = (C966330b92) settingsManager.getValueSafely("miniapp_video_anchor_permission_check_config", C966330b92.class, c966330b922);
            if (c966330b923 != null) {
                c966330b922 = c966330b923;
            }
            if (c966330b922.LIZ()) {
                final String shootWay = extensionMisc.getMobParam().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                ALambdaS123S1200000_42 aLambdaS123S1200000_42 = new ALambdaS123S1200000_42(onSuccess, (Function1<? super AnchorTransData, Unit>) anchor, (AnchorTransData) shootWay, (String) 12);
                Function3<VideoMicroAppAnchorPermissionApi.CheckResult, String, String, Unit> function3 = new Function3<VideoMicroAppAnchorPermissionApi.CheckResult, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.MicroAppPublishHelper$addMicroAppAnchor$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(VideoMicroAppAnchorPermissionApi.CheckResult checkResult, String str2, String str3) {
                        Object objCreateFailure5;
                        Object objCreateFailure6;
                        String str4;
                        VideoMicroAppAnchorPermissionApi.CheckResult checkResult2 = checkResult;
                        String reason = str2;
                        String str5 = str3;
                        Intrinsics.checkNotNullParameter(checkResult2, "checkResult");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        AnchorTransData anchorTransData2 = anchor;
                        String str6 = shootWay;
                        if (checkResult2 != VideoMicroAppAnchorPermissionApi.CheckResult.SUCCESS) {
                            try {
                                objCreateFailure5 = (MicroAppModel) GsonUtil.fromJson(anchorTransData2.getAnchorContent(), MicroAppModel.class);
                                Result.m1866constructorimpl(objCreateFailure5);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sho.uti.mic2", "rmppubnoper11jus", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure5 = ResultKt.createFailure(th3);
                                Result.m1866constructorimpl(objCreateFailure5);
                            }
                            Object obj2 = null;
                            if (Result.m1872isFailureimpl(objCreateFailure5)) {
                                objCreateFailure5 = null;
                            }
                            MicroAppModel microAppModel2 = (MicroAppModel) objCreateFailure5;
                            if (microAppModel2 != null) {
                                try {
                                    objCreateFailure6 = new JSONObject(microAppModel2.getExtra());
                                    Result.m1866constructorimpl(objCreateFailure6);
                                } catch (Throwable th4) {
                                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sho.uti.mic2", "rmppubnoper11jus", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure6 = ResultKt.createFailure(th4);
                                    Result.m1866constructorimpl(objCreateFailure6);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure6)) {
                                    obj2 = objCreateFailure6;
                                }
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                if (jSONObject2 == null) {
                                    jSONObject2 = new JSONObject();
                                }
                                String strOptString = jSONObject2.optString("mp_shoot_way");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
                                String appId = microAppModel2.getAppId();
                                if (appId == null) {
                                    appId = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("mp_id", appId);
                                eventMapBuilderNewBuilder.appendParam("source", anchorTransData2.getSource());
                                eventMapBuilderNewBuilder.appendParam("shoot_way", str6);
                                eventMapBuilderNewBuilder.appendParam("mp_shoot_way", strOptString);
                                int i = C977650bRI.LIZ[checkResult2.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        str4 = "system_error";
                                    } else {
                                        str4 = "user_no_permit";
                                    }
                                } else {
                                    str4 = "mp_no_permit";
                                }
                                eventMapBuilderNewBuilder.appendParam("no_permit_reason", str4);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_publish_no_permit_justify", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.util.MicroAppPublishHelper", "com.ss.android.ugc.aweme.shortvideo.util.MicroAppPublishHelper", "reportMpPublishNoPermitJustify", "(Lcom/ss/android/ugc/aweme/services/publish/AnchorTransData;Ljava/lang/String;Lcom/ss/android/ugc/aweme/shortvideo/util/VideoMicroAppAnchorPermissionApi$CheckResult;)V", "0");
                            }
                        }
                        MicroAppPublishHelper.LIZIZ(anchor, shootWay, false, reason, str5);
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(anchor, "anchor");
                try {
                    objCreateFailure3 = (MicroAppModel) GsonUtil.fromJson(anchor.getAnchorContent(), MicroAppModel.class);
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sho.uti.mic2", "chvimicappancpe", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                if (Result.m1872isFailureimpl(objCreateFailure3)) {
                    objCreateFailure3 = null;
                }
                MicroAppModel microAppModel2 = (MicroAppModel) objCreateFailure3;
                if (microAppModel2 == null) {
                    function3.invoke(VideoMicroAppAnchorPermissionApi.CheckResult.SYSTEM_ERROR, "other error", "microAppModel is null");
                    return;
                }
                String appId = microAppModel2.getAppId();
                if (appId == null) {
                    appId = "";
                }
                try {
                    objCreateFailure4 = new JSONObject(microAppModel2.getExtra()).optString("mp_bind_channel");
                    Result.m1866constructorimpl(objCreateFailure4);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sho.uti.mic2", "chvimicappancpe", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure4 = ResultKt.createFailure(th4);
                    Result.m1866constructorimpl(objCreateFailure4);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure4)) {
                    obj = objCreateFailure4;
                }
                String str2 = (String) obj;
                if (str2 != null) {
                    str = str2;
                }
                C966330b92 c966330b924 = C966340b93.LIZ;
                SettingsManager settingsManager2 = SettingsManager.getInstance();
                C966330b92 c966330b925 = C966340b93.LIZ;
                C966330b92 c966330b926 = (C966330b92) settingsManager2.getValueSafely("miniapp_video_anchor_permission_check_config", C966330b92.class, c966330b925);
                if (c966330b926 != null) {
                    c966330b925 = c966330b926;
                }
                List<String> listLIZIZ = c966330b925.LIZIZ();
                if (listLIZIZ != null && listLIZIZ.contains(str)) {
                    aLambdaS123S1200000_42.invoke("skip check");
                    return;
                } else {
                    VideoMicroAppAnchorPermissionApi.RealApi realApi = VideoMicroAppAnchorPermissionApi.LIZ;
                    VideoMicroAppAnchorPermissionApi.LIZ.checkPermission(new C967760bBL(appId, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS496S0200000_23((Function1) aLambdaS123S1200000_42, (Function1<? super String, Unit>) function3, (Function3<? super VideoMicroAppAnchorPermissionApi.CheckResult, ? super String, ? super String, Unit>) 64), 99), new AConsumerS129S0100000_42((Function1) new ALambdaS907S0100000_23(function3, (Function3<? super Boolean, ? super Integer, ? super String, Unit>) 461), 99));
                    return;
                }
            }
            onSuccess.invoke(anchor);
            return;
        }
        onSuccess.invoke(anchor);
    }

    public static void LIZIZ(AnchorTransData anchorTransData, String str, boolean z, String str2, String str3) {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str4;
        try {
            objCreateFailure = (MicroAppModel) GsonUtil.fromJson(anchorTransData.getAnchorContent(), MicroAppModel.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.mic2", "rmpviancpechres", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        MicroAppModel microAppModel = (MicroAppModel) objCreateFailure;
        if (microAppModel == null) {
            return;
        }
        try {
            objCreateFailure2 = new JSONObject(microAppModel.getExtra());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.uti.mic2", "rmpviancpechres", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("mp_shoot_way");
        String strOptString2 = jSONObject.optString("mp_bind_channel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String appId = microAppModel.getAppId();
        String str5 = "";
        if (appId == null) {
            appId = "";
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", appId);
        eventMapBuilderNewBuilder.appendParam("source", anchorTransData.getSource());
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        eventMapBuilderNewBuilder.appendParam("mp_shoot_way", strOptString);
        eventMapBuilderNewBuilder.appendParam("mp_bind_channel", strOptString2);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, anchorTransData.getAnchorContent());
        if (z) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        eventMapBuilderNewBuilder.appendParam("result", str4);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
        if (str3 != null) {
            str5 = str3;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_video_anchor_permission_check_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.util.MicroAppPublishHelper", "com.ss.android.ugc.aweme.shortvideo.util.MicroAppPublishHelper", "reportMpVideoAnchorPermissionCheckResult", "(Lcom/ss/android/ugc/aweme/services/publish/AnchorTransData;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
