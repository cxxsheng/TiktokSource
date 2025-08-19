package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class bullet_Creator_ad_getAdFeature {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.13E9
            public boolean a;
            public boolean b;
            public long c;

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "ad.getAdFeature";
            }

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.c = -1L;
            }

            /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0139  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0185  */
            @Override // X.AbstractC1506330pC0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r17, X.InterfaceC537170KvI r18) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 416
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C13E9.handle(org.json.JSONObject, X.0KvI):void");
            }
        };
    }
}
