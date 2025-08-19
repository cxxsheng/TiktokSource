package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C1449680nid;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_clipScreen_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        ViewParent parent;
        View view;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IContainerInstance iContainerInstance = (IContainerInstance) contextProviderFactory.provideInstance(IContainerInstance.class);
        View view2 = null;
        if (iContainerInstance != null && (view = iContainerInstance.view()) != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C1449680nid(view2), "clipScreen", contextProviderFactory);
    }
}
