package com.bytedance.ies.android.loki_sheo;

import X.InterfaceC1519470pXC;
import android.content.Context;
import com.bytedance.android.ad.sheo.SheoSDK;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LokiSheoService implements InterfaceC1519470pXC {
    @Override // X.InterfaceC1519470pXC
    public void initSheo() {
        LokiLogger.LIZ("LokiSheoService", "sheo init");
        SheoSDK.INSTANCE.ensureInit();
    }

    private final boolean prejudgeDataInvalid(LokiComponentContextHolder lokiComponentContextHolder) {
        String templateUrl = lokiComponentContextHolder.LJFF.getTemplateUrl();
        if (templateUrl != null && templateUrl.length() != 0 && lokiComponentContextHolder.LJ.getHostResourceLoadDepend() != null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.android.loki_base.service.ITypedComponentService
    public IComponentView createComponentView(Context context, LokiComponentContextHolder contextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        if (prejudgeDataInvalid(contextHolder)) {
            return null;
        }
        return new SheoComponentView(context, contextHolder, contextHolder.LJFF);
    }
}
