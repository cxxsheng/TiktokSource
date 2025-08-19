package com.bytedance.xbridge.cn.gen;

import X.AbstractC1221650hmq;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class bullet_Creator_didFinishLoad {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1221650hmq(contextProviderFactory) { // from class: X.0pIK
            public final String c;
            public IBridgeMethod.Access d;

            @Override // X.AbstractC1221650hmq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.d;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.d = access;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "provider");
                this.c = "didFinishLoad";
                this.d = IBridgeMethod.Access.PRIVATE;
            }

            @Override // X.AbstractC1221650hmq
            public final IJavaMethod createIJavaMethod(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                BaseCommonJavaMethod baseCommonJavaMethodLJJIFFI = C1033090csi.LIZ.LIZ().LJJIFFI(providerFactory, "didFinishLoad");
                Intrinsics.checkNotNull(baseCommonJavaMethodLJJIFFI);
                return baseCommonJavaMethodLJJIFFI;
            }
        };
    }
}
