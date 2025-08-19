package com.ss.android.excitingvideo.interstitial;

import X.C21463218sN;
import X.C21465218sh;
import X.C21474018u7;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener;
import com.bytedance.android.ad.rewarded.api.ITemplateReadCallback;
import com.bytedance.android.ad.rewarded.lynx.ITemplateReadTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.dynamicad.DynamicAdManager;
import com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class InterstitialAdFactory {
    public static final InterstitialAdFactory INSTANCE = new InterstitialAdFactory();

    public final void create(final Activity activity, final InterstitialAdParams params, final InterstitialAdLoadCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C21465218sh c21465218sh = new C21465218sh(new BaseRequestModel(params.LIZ));
        c21465218sh.setAdRequestListener(new IAdRequestListener() { // from class: com.ss.android.excitingvideo.interstitial.InterstitialAdFactory.create.1
            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void success(List<BaseAd> list, Response response) throws JSONException {
                final BaseAd baseAd;
                if (!ExtensionsKt.checkLiveEnvAvailable() && list != null) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS367S0000000_13.get$arr$(39));
                }
                LifecycleOwner lifecycleOwner = null;
                if (list != null) {
                    baseAd = list.get(0);
                } else {
                    baseAd = null;
                }
                if (baseAd != null) {
                    if (baseAd instanceof VideoAd) {
                        final C21474018u7 c21474018u7 = new C21474018u7(activity, (VideoAd) baseAd, params);
                        final InterstitialAdLoadCallback interstitialAdLoadCallback = callback;
                        final Activity activity2 = activity;
                        final InterstitialAdParams interstitialAdParams = params;
                        ILynxViewLoadListener iLynxViewLoadListener = new ILynxViewLoadListener() { // from class: X.18uC
                            @Override // com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener
                            public final void onSuccess() {
                                interstitialAdLoadCallback.onSuccess(c21474018u7);
                            }

                            /* JADX WARN: Type inference failed for: r3v0, types: [X.18uV] */
                            @Override // com.bytedance.android.ad.rewarded.api.ILynxViewLoadListener
                            public final void onError(int i, String str) throws JSONException {
                                c21474018u7.release();
                                final C21474618uD c21474618uD = new C21474618uD(activity2, baseAd, interstitialAdParams);
                                final InterstitialAdLoadCallback interstitialAdLoadCallback2 = interstitialAdLoadCallback;
                                final ?? r3 = new BannerAdListener() { // from class: X.18uV
                                    @Override // com.ss.android.excitingvideo.BannerAdListener
                                    public final void success(int i2, int i3) {
                                        interstitialAdLoadCallback2.onSuccess(c21474618uD);
                                    }

                                    @Override // com.ss.android.excitingvideo.BannerAdListener
                                    public final void error(int i2, String str2) {
                                        interstitialAdLoadCallback2.onError(i2, str2);
                                        c21474618uD.release();
                                    }
                                };
                                BaseAd baseAd2 = c21474618uD.LIZIZ;
                                if (C21474618uD.LJI.contains(baseAd2.getType()) && C21474618uD.LJFF.contains(Integer.valueOf(baseAd2.getImageMode()))) {
                                    c21474618uD.LIZLLL.createView(c21474618uD.LIZIZ, new BannerAdListener() { // from class: X.18uK
                                        @Override // com.ss.android.excitingvideo.BannerAdListener
                                        public final void error(int i2, String str2) {
                                            c21474618uD.LIZLLL.onDestroy();
                                            r3.error(i2, str2);
                                        }

                                        @Override // com.ss.android.excitingvideo.BannerAdListener
                                        public final void success(int i2, int i3) {
                                            C21474618uD c21474618uD2 = c21474618uD;
                                            c21474618uD2.LIZLLL.setToastListener(c21474618uD2.LIZJ.LJ);
                                            C21474618uD c21474618uD3 = c21474618uD;
                                            c21474618uD3.LIZLLL.setViewDismissListenerV2(c21474618uD3.LIZJ.LIZJ);
                                            C21474618uD c21474618uD4 = c21474618uD;
                                            c21474618uD4.LIZLLL.setViewShowListener(c21474618uD4.LIZJ.LIZLLL);
                                            r3.success(i2, i3);
                                        }
                                    });
                                    return;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("not support this ad, imageMode=");
                                sb.append(c21474618uD.LIZIZ.getImageMode());
                                sb.append(", type=");
                                sb.append(c21474618uD.LIZIZ.getType());
                                r3.error(12, StringBuilderCache.release(sb));
                            }
                        };
                        final C21463218sN c21463218sN = c21474018u7.LIZLLL;
                        c21463218sN.getClass();
                        VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
                        builder.videoAd(c21463218sN.a);
                        c21463218sN.e = builder.build();
                        c21463218sN.f = iLynxViewLoadListener;
                        MonitorParams monitorParams = c21463218sN.a.getMonitorParams();
                        if (monitorParams != null) {
                            monitorParams.setDynamicStartCurTime(System.currentTimeMillis());
                        }
                        if (DynamicAdManager.getInstance().isEnableDynamic(c21463218sN.a, 4)) {
                            ITemplateReadTask templateReadTask = c21463218sN.a.getTemplateReadTask();
                            if (templateReadTask == null) {
                                c21463218sN.LIZLLL("style_info is null", false, true);
                            } else {
                                ITemplateReadCallback iTemplateReadCallback = new ITemplateReadCallback() { // from class: X.18sa
                                    @Override // com.bytedance.android.ad.rewarded.api.ITemplateReadCallback
                                    public final void onFail() throws JSONException {
                                        RewardLogUtils.aLogInfo("InterstitialAdViewNG read template fail");
                                        ExcitingSdkMonitorUtils.monitorLynxTemplateLoadTime(c21463218sN.getAd(), false, 4);
                                        c21463218sN.LIZLLL("read template fail", false, true);
                                    }

                                    @Override // com.bytedance.android.ad.rewarded.api.ITemplateReadCallback
                                    public final void onSuccess(TemplateDataInfo templateDataInfo) throws JSONException {
                                        Intrinsics.checkNotNullParameter(templateDataInfo, "templateDataInfo");
                                        RewardLogUtils.aLogInfo("InterstitialAdViewNG read template success");
                                        c21463218sN.g = templateDataInfo.getSource();
                                        c21463218sN.LIZJ(templateDataInfo);
                                        ExcitingSdkMonitorUtils.monitorLynxTemplateLoadTime(c21463218sN.getAd(), true, 4);
                                    }
                                };
                                Object context = c21463218sN.getContext();
                                if (context instanceof LifecycleOwner) {
                                    lifecycleOwner = (LifecycleOwner) context;
                                }
                                templateReadTask.executeAsync(iTemplateReadCallback, lifecycleOwner);
                            }
                        } else {
                            c21463218sN.LIZLLL("dynamic is disabled", false, false);
                        }
                    }
                    ExcitingSdkMonitorUtils.monitorAdRequest(c21465218sh, 1, 0, null, list.get(0), list.size(), 4, params.LIZ.isPreload());
                    return;
                }
                error(4, "服务端没有返回广告", null, response);
            }

            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void error(int i, String str, JSONObject jSONObject, Response response) throws JSONException {
                callback.onError(i, str);
                ExcitingSdkMonitorUtils.monitorAdRequestError(c21465218sh, i, str, jSONObject, 4, params.LIZ.isPreload());
            }
        });
        c21465218sh.execute();
    }
}
