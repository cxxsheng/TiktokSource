package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class bullet_Creator_showRewardedVideoAd {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0foo
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "showRewardedVideoAd";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("ad_from");
                String strOptString2 = params.optString("creator_id");
                if (strOptString != null && strOptString.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
                    RewardedAdSdkService.LIZ().loadAndShowRewardedVideoAd(getContext(), strOptString, strOptString2, params, new RewardedVideoAdListener() { // from class: X.0fop
                        @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                        public final void onSuccess() {
                        }

                        @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                        public final void onComplete(int i, int i2, int i3) {
                            if (i >= i2) {
                                iReturn.onSuccess(null, 1, "");
                            } else {
                                iReturn.onFailed(2, "");
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                        public final void onError(int i, String str, JSONObject jSONObject) throws JSONException {
                            InterfaceC537170KvI interfaceC537170KvI = iReturn;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("error_code", i);
                            jSONObject2.put("error_msg", str);
                            interfaceC537170KvI.onFailed(0, "", jSONObject2);
                        }
                    });
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", 0);
                jSONObject.put("error_msg", "data's keys is empty");
                iReturn.onFailed(0, "", jSONObject);
            }
        };
    }
}
