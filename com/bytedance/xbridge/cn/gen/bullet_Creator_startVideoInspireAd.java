package com.bytedance.xbridge.cn.gen;

import X.AbstractC21469718tQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class bullet_Creator_startVideoInspireAd {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC21469718tQ(contextProviderFactory) { // from class: X.18tR
            public final String a;
            public final C21469918tS b;

            @Override // X.AbstractC21469718tQ, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.AbstractC21469718tQ
            public final IJsBridgeMethod LIZIZ() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v2, types: [X.18tS] */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "startVideoInspireAd";
                this.b = new IJsBridgeMethod() { // from class: X.18tS
                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                    public final String getName() {
                        return "startVideoInspireAd";
                    }

                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                    public final void handle(JSONObject jSONObject, IJsBridge jsBridge) throws JSONException {
                        JSONObject jSONObjectOptJSONObject;
                        JSONObject jSONObjectOptJSONObject2;
                        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                        final C21470018tT c21470018tT = new C21470018tT(jsBridge);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        if (jSONObject != null) {
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_info");
                        } else {
                            jSONObjectOptJSONObject = null;
                        }
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("ad_callback_info");
                            if (jSONObjectOptJSONObject3 == null || jSONObjectOptJSONObject3.length() == 0) {
                                c21470018tT.LIZIZ = 4;
                                c21470018tT.LIZ();
                            }
                            c21470018tT.LJ = jSONObjectOptJSONObject3;
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ad_item");
                            if (jSONArrayOptJSONArray != null) {
                                jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
                            } else {
                                jSONObjectOptJSONObject2 = null;
                            }
                            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() != 0) {
                                VideoAd videoAd = new VideoAd(jSONObjectOptJSONObject2);
                                c21470018tT.LJFF = videoAd.getId();
                                ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
                                builder.setAdFrom("novel_skip");
                                builder.setCreatorId("12321");
                                ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
                                Intrinsics.checkNotNullExpressionValue(excitingAdParamsModelBuild, "builder.build()");
                                ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(excitingAdParamsModelBuild, jsBridge.getContext(), null, 12);
                                excitingVideoConfig.LIZLLL = videoAd;
                                ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, new IRewardCompleteListener() { // from class: X.18tU
                                    @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                                    public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams completeParams) {
                                        Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                                        if (completeParams.getWatchTime() < completeParams.getInspireTime()) {
                                            c21470018tT.LIZJ = false;
                                        } else {
                                            C21470018tT c21470018tT2 = c21470018tT;
                                            c21470018tT2.LIZJ = true;
                                            c21470018tT2.LIZLLL = true;
                                            c21470018tT2.LJII = completeParams.getWatchTime();
                                            c21470018tT.LJI = completeParams.getInspireTime();
                                        }
                                        c21470018tT.LIZ();
                                    }
                                });
                                return;
                            }
                            c21470018tT.LIZIZ = 4;
                            c21470018tT.LIZLLL = true;
                            c21470018tT.LIZ();
                            if (jSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            }
                            ExcitingSdkMonitorUtils.monitorInvaildAdModel("novel_skip", "12321", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            return;
                        }
                        c21470018tT.LIZIZ = 4;
                        c21470018tT.LIZ();
                    }
                };
            }
        };
    }
}
