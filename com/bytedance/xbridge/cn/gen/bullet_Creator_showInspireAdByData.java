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
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class bullet_Creator_showInspireAdByData {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC21469718tQ(contextProviderFactory) { // from class: X.18tN
            public final String a;
            public final C21469118tK b;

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
            /* JADX WARN: Type inference failed for: r0v2, types: [X.18tK] */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "showInspireAdByData";
                this.b = new IJsBridgeMethod() { // from class: X.18tK
                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                    public final String getName() {
                        return "showInspireAdByData";
                    }

                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                    public final void handle(JSONObject jSONObject, IJsBridge jsBridge) throws JSONException {
                        JSONObject jSONObjectOptJSONObject;
                        String strOptString;
                        String strOptString2;
                        int iOptInt;
                        Integer numValueOf;
                        JSONObject jSONObjectOptJSONObject2;
                        int i;
                        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                        final C21469218tL c21469218tL = new C21469218tL(jsBridge);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        if (jSONObject != null) {
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_info");
                            strOptString = jSONObject.optString("ad_from");
                            strOptString2 = jSONObject.optString("creator_id");
                        } else {
                            jSONObjectOptJSONObject = null;
                            strOptString = null;
                            strOptString2 = null;
                        }
                        boolean z = false;
                        if (jSONObject != null) {
                            iOptInt = jSONObject.optInt("rit_identity", 0);
                            numValueOf = Integer.valueOf(jSONObject.optInt("dispatch_reward"));
                        } else {
                            iOptInt = 0;
                            numValueOf = null;
                        }
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                            VideoAd videoAd = new VideoAd(jSONObjectOptJSONObject);
                            JSONObject adData = videoAd.getAdData();
                            if (adData != null && (jSONObjectOptJSONObject2 = adData.optJSONObject("data")) != null) {
                                if (numValueOf != null && numValueOf.intValue() == 1) {
                                    i = 0;
                                } else {
                                    i = 1;
                                }
                                jSONObjectOptJSONObject2.putOpt("no_reward", Integer.valueOf(i));
                            }
                            if (numValueOf != null && numValueOf.intValue() == 1) {
                                z = true;
                            }
                            videoAd.setDispatchReward(z);
                            ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
                            builder.setAdFrom(strOptString);
                            builder.setCreatorId(strOptString2);
                            builder.setRitIdentity(iOptInt);
                            ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
                            Intrinsics.checkNotNullExpressionValue(excitingAdParamsModelBuild, "builder.build()");
                            ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(excitingAdParamsModelBuild, jsBridge.getContext(), null, 12);
                            excitingVideoConfig.LIZLLL = videoAd;
                            ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, new IRewardCompleteListener() { // from class: X.18tM
                                @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                                public final void onRewardComplete(int i2, IRewardCompleteListener.RewardCompleteParams completeParams) {
                                    boolean z2;
                                    Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                                    C21469218tL c21469218tL2 = c21469218tL;
                                    if (completeParams.getWatchTime() >= completeParams.getInspireTime()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    c21469218tL2.LIZJ = z2;
                                    c21469218tL.LIZ();
                                }
                            });
                            return;
                        }
                        c21469218tL.LIZIZ = 4;
                        c21469218tL.LIZ();
                        if (jSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        ExcitingSdkMonitorUtils.monitorInvaildAdModel(strOptString, strOptString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                };
            }
        };
    }
}
