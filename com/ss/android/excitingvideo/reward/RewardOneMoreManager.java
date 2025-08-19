package com.ss.android.excitingvideo.reward;

import X.C14UN;
import X.C18O6;
import X.C21432218nN;
import X.C21433118nW;
import X.C21451418qT;
import X.C21458518rc;
import X.C21473918u6;
import X.InterfaceC21432118nM;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.api.ICloseListener;
import com.ss.android.ad.lynx.api.IPromise;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.excitingvideo.ExcitingVideoActivity;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.ToolUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS162S0400000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class RewardOneMoreManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(AdJs2NativeParams adJs2NativeParams, VideoCacheModel videoCacheModel) throws JSONException {
        View lynxView = adJs2NativeParams.getLynxView();
        if (lynxView != null && adJs2NativeParams.getJs2NativeModel() != null) {
            Context context = lynxView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "lynxView.context");
            LIZJ(context, adJs2NativeParams.getJs2NativeModel().getCloseListener(), videoCacheModel);
        }
    }

    @Deprecated(message = "功能已下线，不推荐使用")
    @JvmStatic
    public static final void LJFF(final IPromise promiseCall, final AdJs2NativeParams nativeParams) {
        Object obj;
        Intrinsics.checkNotNullParameter(promiseCall, "promiseCall");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(nativeParams);
        if (c21433118nWLIZJ == null) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://ad.zijieapi.com/api/ad/repeatable_reward/v1/can_reward_more").buildUpon();
        builderBuildUpon.appendQueryParameter("rewarded_times", String.valueOf(c21433118nWLIZJ.LIZLLL - 1)).appendQueryParameter("ad_from", c21433118nWLIZJ.LIZ()).appendQueryParameter("creator_id", c21433118nWLIZJ.LIZJ()).build();
        Map<String, Object> map = c21433118nWLIZJ.LJIIIIZZ;
        if (map == null || (obj = map.get("reward_again_times")) == null) {
            obj = 0;
        }
        if (!Intrinsics.areEqual(obj, (Object) 0)) {
            builderBuildUpon.appendQueryParameter("reward_again_times", obj.toString()).build();
        }
        INetworkListener iNetworkListener = (INetworkListener) BDAServiceManager.getService(INetworkListenerCompat.class, null);
        if (iNetworkListener != null) {
            iNetworkListener.requestGet(builderBuildUpon.toString(), new INetworkListener.NetworkCallback() { // from class: X.18no
                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onSuccess(String str) {
                    Response.Builder builder = new Response.Builder();
                    builder.httpCode(CameraPositionSearchWaitTime.DEFAULT);
                    builder.httpBody(str);
                    onResponse(builder.build());
                }

                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onResponse(Response response) {
                    IPromise promiseCall2 = promiseCall;
                    AdJs2NativeParams nativeParams2 = nativeParams;
                    Intrinsics.checkNotNullParameter(promiseCall2, "promiseCall");
                    Intrinsics.checkNotNullParameter(nativeParams2, "nativeParams");
                    if (response != null && response.isSuccessful()) {
                        try {
                            new JSONObject(response.getHttpBody()).optBoolean("can_reward_one_more");
                            nativeParams2.getRewardOneMoreFragmentListener().getRewardOneMoreMiniAppListener();
                            promiseCall2.reject(GeckoXAdapter.INVALID_BUCKET_ID, "error data");
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.exc.reward.RewardOneMoreManager", "precontrolOnResponse", "org/json/JSONException", ProfileManager.VERSION);
                            RewardLogUtils.debug(e.getMessage());
                            return;
                        }
                    }
                    promiseCall2.reject(GeckoXAdapter.INVALID_BUCKET_ID, "error data");
                }

                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onFail(int i, String str) {
                    Response.Builder builder = new Response.Builder();
                    builder.errorCode(i);
                    builder.errorMessage(str);
                    onResponse(builder.build());
                }
            });
        }
    }

    public static void LJIIIZ(IPromise iPromise, INextRewardListener.ResultParams resultParams) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("number", resultParams.LIZJ);
        String str = resultParams.LIZLLL;
        if (str != null) {
            jSONObject.put("reward_text", str);
        }
        jSONObject.put("has_next_reward", resultParams.LIZ);
        String str2 = resultParams.LJI;
        if (str2 != null) {
            jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        }
        String str3 = resultParams.LJII;
        if (str3 != null) {
            jSONObject.put("icon_url", str3);
        }
        int i = resultParams.LIZIZ;
        if (i != -1) {
            jSONObject.put("reward_time", i);
        }
        if (ExtensionsKt.isNotNullOrEmpty(resultParams.LJ)) {
            jSONObject.put("reward_info", resultParams.LJ);
            JSONObject jSONObjectAsJSONObject = ExtensionsKt.asJSONObject(resultParams.LJ);
            if (jSONObjectAsJSONObject != null && jSONObjectAsJSONObject.has("experience")) {
                jSONObject.put("experience", jSONObjectAsJSONObject.opt("experience"));
            }
        }
        if (ExtensionsKt.isNotNullOrEmpty(resultParams.LJFF)) {
            jSONObject.put("reward_extra", resultParams.LJFF);
        }
        StandardNextRewardPanelInfo standardNextRewardPanelInfo = resultParams.LJIIIZ;
        if (standardNextRewardPanelInfo != null) {
            ExtensionsKt.putAll(jSONObject, GsonUtilKt.LIZJ(standardNextRewardPanelInfo));
        }
        iPromise.resolve(jSONObject);
    }

    @JvmStatic
    public static final ExcitingAdParamsModel.Builder LJ(C21433118nW c21433118nW, VideoCacheModel videoCacheModel) throws JSONException, NumberFormatException {
        VideoAd videoAd;
        int showTimesWithoutChangeAd;
        JSONObject jSONObject = null;
        if (videoCacheModel != null) {
            videoAd = videoCacheModel.getVideoAd();
        } else {
            videoAd = null;
        }
        ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
        builder.setAdFrom(c21433118nW.LIZ());
        builder.setCreatorId(c21433118nW.LIZIZ());
        builder.setRitIdentity(c21433118nW.LJIIL);
        String str = (String) ((ConcurrentHashMap) c21433118nW.LIZ).get("banner_type");
        int i = -1;
        if (!TextUtils.isEmpty(str)) {
            try {
                i = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.RewardOnceMoreAdParams", "getBannerType", "java/lang/NumberFormatException", ProfileManager.VERSION);
                RewardLogUtils.debug(e.getMessage());
            }
        }
        builder.setBannerType(i);
        builder.setRewardInfo((String) ((ConcurrentHashMap) c21433118nW.LIZ).get("reward_info"));
        builder.setRewardExtra(c21433118nW.LJIIJ);
        builder.setRewardVideo(true);
        builder.setChangedTimes(c21433118nW.LJIIIZ);
        if (videoAd != null && videoAd.getMonitorParams() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long stayDuration = videoAd.getMonitorParams().getStayDuration(jCurrentTimeMillis);
            jSONObject = new JSONObject();
            try {
                jSONObject.put("stay_duration", stayDuration);
                jSONObject.put("timestamp", jCurrentTimeMillis);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.exc.reward.RewardOneMoreManager", "getStayDurationJson", "org/json/JSONException", ProfileManager.VERSION);
                RewardLogUtils.debug(e2.getMessage());
            }
        }
        builder.setJsonExtra(jSONObject);
        builder.setCoinExtraStr((String) ((ConcurrentHashMap) c21433118nW.LIZ).get("coin_stage_extra"));
        builder.setMpParamsDataMap(c21433118nW.LJIIIIZZ);
        builder.setTaskParams((String) ((ConcurrentHashMap) c21433118nW.LIZ).get("task_params"));
        builder.setGroupId((String) ((ConcurrentHashMap) c21433118nW.LIZ).get("group_id"));
        builder.setCustomerEventExtra(c21433118nW.LJIIJJI);
        builder.setRewardTimes(c21433118nW.LIZLLL - 1);
        builder.setBusinessExtraData(c21433118nW.LJIILIIL);
        if (videoCacheModel != null) {
            showTimesWithoutChangeAd = videoCacheModel.getShowTimesWithoutChangeAd();
        } else {
            showTimesWithoutChangeAd = 1;
        }
        builder.setOneMoreRound(showTimesWithoutChangeAd - 1);
        builder.setTaskKey((String) ((ConcurrentHashMap) c21433118nW.LIZ).get("task_key"));
        return builder;
    }

    public static void LJI(C21433118nW c21433118nW, VideoCacheModel videoCacheModel, AdJs2NativeParams adJs2NativeParams) {
        if (c21433118nW.LJII.LIZ == 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ExcitingAdParamsModel.Builder builderLJ = LJ(c21433118nW, videoCacheModel);
        builderLJ.setCreatorScene(ProfileManager.VERSION);
        ExcitingAdParamsModel adParamsModel = builderLJ.build();
        Intrinsics.checkNotNullExpressionValue(adParamsModel, "adParamsModel");
        C21451418qT.LIZIZ(new BaseRequestModel(adParamsModel), videoCacheModel, new RewardOneMoreManager$loadAndShowNextRewardVideo$1(videoCacheModel, adJs2NativeParams, adParamsModel, jCurrentTimeMillis), c21433118nW.LJII, null);
    }

    @JvmStatic
    public static final void LJIIIIZZ(VideoCacheModel videoCacheModel, IPromise promiseCall, AdJs2NativeParams nativeParams) {
        Object context;
        CoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(promiseCall, "promiseCall");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        View lynxView = nativeParams.getLynxView();
        if (lynxView != null) {
            context = lynxView.getContext();
        } else {
            context = null;
        }
        if (!(context instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) context) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            lifecycleScope = GlobalScope.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new RewardOneMoreManager$requestNextRewardInfo$1(videoCacheModel, nativeParams, promiseCall, null), 2, null);
    }

    @JvmStatic
    public static final void LIZJ(Context context, ICloseListener iCloseListener, VideoCacheModel videoCacheModel) throws JSONException {
        VideoAd videoAd;
        MonitorParams monitorParams;
        Intrinsics.checkNotNullParameter(context, "context");
        if (videoCacheModel != null) {
            videoAd = videoCacheModel.getVideoAd();
        } else {
            videoAd = null;
        }
        boolean z = false;
        if (iCloseListener != null) {
            if (videoAd != null && (monitorParams = videoAd.getMonitorParams()) != null && !monitorParams.isHasMonitorJsbError()) {
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 0, "", null, 1);
            }
            iCloseListener.close();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove: closeListener is null, videoAd == null ? ");
        if (videoAd == null) {
            z = true;
        }
        sb.append(z);
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 14, StringBuilderCache.release(sb), null, 1);
        Activity activity = ToolUtils.getActivity(context);
        if (!(activity instanceof ExcitingVideoActivity)) {
            return;
        }
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 14, "remove: call activity finish", null, 1);
        activity.finish();
    }

    @JvmStatic
    public static final void LIZ(final AdJs2NativeParams nativeParams, VideoCacheModel videoCacheModel, String str) {
        VideoAd videoAd;
        final IRewardOneMoreFragmentListener rewardOneMoreFragmentListener;
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        if (videoCacheModel != null && (videoAd = videoCacheModel.getVideoAd()) != null) {
            try {
                C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(nativeParams);
                if (c21433118nWLIZJ != null && (rewardOneMoreFragmentListener = nativeParams.getRewardOneMoreFragmentListener()) != null) {
                    int i = 0;
                    if (c21433118nWLIZJ.LJI.LIZ == 1) {
                        return;
                    }
                    rewardOneMoreFragmentListener.addRewardStateView(1);
                    final Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = 2;
                    if (!Intrinsics.areEqual(str, "report") && !Intrinsics.areEqual(str, "dislike")) {
                        synchronized (c21433118nWLIZJ) {
                            c21433118nWLIZJ.LJIIIZ++;
                        }
                    } else {
                        intRef.element = 1;
                    }
                    ExcitingAdParamsModel.Builder builderLJ = LJ(c21433118nWLIZJ, videoCacheModel);
                    builderLJ.setFeedbackCid(videoAd.getId());
                    builderLJ.setCreatorScene("2");
                    C18O6 oneStageModel = videoCacheModel.getOneStageModel();
                    if (oneStageModel != null) {
                        i = oneStageModel.LIZ;
                    }
                    builderLJ.isChangeFromOneStageRewardInfo(i);
                    final ExcitingAdParamsModel adParamsModel = builderLJ.build();
                    Intrinsics.checkNotNullExpressionValue(adParamsModel, "adParamsModel");
                    C21451418qT.LIZIZ(new BaseRequestModel(adParamsModel), videoCacheModel, new InterfaceC21432118nM() { // from class: com.ss.android.excitingvideo.reward.RewardOneMoreManager$changeRewardVideo$1
                        @Override // X.InterfaceC21432118nM
                        public final void LIZ(VideoCacheModel videoCacheModel2) {
                            Intrinsics.checkNotNullParameter(videoCacheModel2, "videoCacheModel");
                            if (videoCacheModel2.getVideoAd() != null) {
                                videoCacheModel2.getChangeRewardListener();
                            }
                            ExtensionsKt.runOnUiThread(new ALambdaS162S0400000_44(nativeParams, adParamsModel, videoCacheModel2, intRef, 3));
                        }

                        @Override // X.InterfaceC21432118nM
                        public final void onError(int i2, String str2) {
                            ExtensionsKt.runOnUiThread(new ALambdaS875S0100000_44(rewardOneMoreFragmentListener, 65));
                            C21458518rc.LIZ.onReceiveEvent(new C14UN(i2, str2));
                        }
                    }, c21433118nWLIZJ.LJI, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.reward.RewardOneMoreManager", "changeRewardVideo", "java/lang/Exception", ProfileManager.VERSION);
                ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoAd, 15, e.toString(), e, 1);
                RewardLogUtils.debug(e.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.excitingvideo.model.VideoCacheModel r5, com.ss.android.ad.lynx.api.model.AdJs2NativeParams r6, int r7, java.lang.String r8) throws org.json.JSONException {
        /*
            com.ss.android.excitingvideo.morereward.INextRewardListener$IRequestNextInspireCallback r3 = X.C21432218nN.LIZ(r6, r5)
            if (r3 == 0) goto L56
            int r0 = r3.getNextInspireErrorAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r4 = 1
            if (r1 == 0) goto L56
            int r0 = r1.intValue()
            if (r0 != r4) goto L2a
            LIZIZ(r6, r5)
        L1a:
            if (r3 == 0) goto L1f
            r3.onError(r7, r8)
        L1f:
            X.18rc r1 = X.C21458518rc.LIZ
            X.14UN r0 = new X.14UN
            r0.<init>(r7, r8)
            r1.onReceiveEvent(r0)
            return
        L2a:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L56
            com.ss.android.excitingvideo.model.VideoAd r0 = r5.getVideoAd()
            if (r0 == 0) goto L3b
            int r4 = r0.getInspireTime()
        L3b:
            com.ss.android.excitingvideo.IRewardCompleteListener r2 = r5.getRewardCompleteListener()
            if (r2 == 0) goto L52
            X.18o0 r1 = com.ss.android.excitingvideo.IRewardCompleteListener.Companion
            X.18nW r0 = X.C21432218nN.LIZJ(r6)
            r1.getClass()
            com.ss.android.excitingvideo.IRewardCompleteListener$RewardCompleteParams r1 = X.C21436118o0.LIZ(r4, r4, r0, r5)
            r0 = 4
            r2.onRewardComplete(r0, r1)
        L52:
            LIZIZ(r6, r5)
            goto L1a
        L56:
            com.ss.android.excitingvideo.IRewardOneMoreFragmentListener r2 = r6.getRewardOneMoreFragmentListener()
            r1 = 2131831904(0x7f112c60, float:1.9296847E38)
            r0 = 0
            r2.setLoadingDesc(r1, r0)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.reward.RewardOneMoreManager.LIZLLL(com.ss.android.excitingvideo.model.VideoCacheModel, com.ss.android.ad.lynx.api.model.AdJs2NativeParams, int, java.lang.String):void");
    }

    @JvmStatic
    public static final boolean LJII(AdJs2NativeParams nativeParams, ExcitingAdParamsModel adParamsModel, VideoCacheModel videoCacheModel, int i) throws JSONException {
        Context context;
        MonitorParams monitorParams;
        Context context2;
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        Intrinsics.checkNotNullParameter(adParamsModel, "adParamsModel");
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        IRewardOneMoreFragmentListener rewardOneMoreFragmentListener = nativeParams.getRewardOneMoreFragmentListener();
        if (rewardOneMoreFragmentListener != null) {
            C21433118nW rewardOnceMoreAdParams = rewardOneMoreFragmentListener.getRewardOnceMoreAdParams();
            if (rewardOnceMoreAdParams != null) {
                synchronized (rewardOnceMoreAdParams) {
                    rewardOnceMoreAdParams.LJ = i;
                }
            }
            C21433118nW rewardOnceMoreAdParams2 = rewardOneMoreFragmentListener.getRewardOnceMoreAdParams();
            if (rewardOnceMoreAdParams2 != null) {
                rewardOnceMoreAdParams2.LJFF.LIZ();
                rewardOnceMoreAdParams2.LJII.LIZ();
                rewardOnceMoreAdParams2.LJI.LIZ();
            }
            if (rewardOneMoreFragmentListener.removeRewardOneMoreFragment()) {
                View lynxView = nativeParams.getLynxView();
                if (lynxView != null && (context2 = lynxView.getContext()) != null) {
                    LIZJ(context2, new ICloseListener() { // from class: X.18nm
                        @Override // com.ss.android.ad.lynx.api.ICloseListener
                        public final void close() {
                        }
                    }, videoCacheModel);
                }
                VideoAd videoAd = videoCacheModel.getVideoAd();
                if (videoAd != null && (monitorParams = videoAd.getMonitorParams()) != null) {
                    monitorParams.setStartExcitingVideoCurTime(System.currentTimeMillis());
                }
                View lynxView2 = nativeParams.getLynxView();
                if (lynxView2 != null && (context = lynxView2.getContext()) != null) {
                    C21473918u6.LIZJ(context, videoCacheModel);
                }
                VideoAd videoAd2 = videoCacheModel.getVideoAd();
                if (videoAd2 != null) {
                    videoAd2.setAdParamsModel(adParamsModel);
                }
                rewardOneMoreFragmentListener.createRewardOneMoreFragment(adParamsModel, videoCacheModel);
                return true;
            }
            return false;
        }
        return false;
    }
}
