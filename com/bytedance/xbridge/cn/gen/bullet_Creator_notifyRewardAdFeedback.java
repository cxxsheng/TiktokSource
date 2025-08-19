package com.bytedance.xbridge.cn.gen;

import X.AbstractC21469718tQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class bullet_Creator_notifyRewardAdFeedback {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC21469718tQ(contextProviderFactory) { // from class: X.18tE
            public final String a;
            public final C21467618t5 b;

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
            /* JADX WARN: Type inference failed for: r0v2, types: [X.18t5] */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "notifyRewardAdFeedback";
                this.b = new IJsBridgeMethod() { // from class: X.18t5
                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                    public final String getName() {
                        return "notifyRewardAdFeedback";
                    }

                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
                    public final void handle(JSONObject jSONObject, IJsBridge jsBridge) {
                        String strOptString;
                        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                        Integer numValueOf = null;
                        if (jSONObject != null) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                strOptString = jSONObjectOptJSONObject.optString("feedback_type");
                            } else {
                                strOptString = null;
                                if (jSONObject != null) {
                                }
                                if (strOptString == null && numValueOf != null && numValueOf.intValue() == 1) {
                                    C21458518rc.LIZ.onReceiveEvent(new C21454718r0(strOptString));
                                    return;
                                }
                                return;
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject2 != null) {
                                numValueOf = Integer.valueOf(jSONObjectOptJSONObject2.optInt("status"));
                            }
                            if (strOptString == null) {
                            }
                        }
                    }
                };
            }
        };
    }
}
