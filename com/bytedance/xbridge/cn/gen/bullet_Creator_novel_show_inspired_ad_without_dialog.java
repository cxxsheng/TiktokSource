package com.bytedance.xbridge.cn.gen;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.e0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class bullet_Creator_novel_show_inspired_ad_without_dialog {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new e0(contextProviderFactory) { // from class: X.1G2l
            public final String c;

            @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.e0, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.c;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "provider");
                this.c = "novel.show_inspired_ad_without_dialog";
            }
        };
    }
}
