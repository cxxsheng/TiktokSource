package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class bullet_Creator_videoPlayControl {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0cqR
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
                this.a = "videoPlayControl";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                if (params.isNull("switch")) {
                    iReturn.onFailed(0, "has no param [switch].");
                    return;
                }
                if (params.optBoolean("switch")) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                } else {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                }
                iReturn.onSuccess("success");
            }
        };
    }
}
