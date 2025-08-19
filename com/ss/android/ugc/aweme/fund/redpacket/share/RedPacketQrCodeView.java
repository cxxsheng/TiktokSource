package com.ss.android.ugc.aweme.fund.redpacket.share;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RedPacketQrCodeView {
    public static WeakReference<RedPacketTemplateView> LIZ;

    public static void LIZ(SharePackage sharePackage) {
        RedPacketTemplateView redPacketTemplateView;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<RedPacketTemplateView> weakReference = LIZ;
        if (weakReference != null && (redPacketTemplateView = weakReference.get()) != null) {
            EventCenter.unregisterJsEventSubscriber("redPacketTemplateFinish", redPacketTemplateView);
            EventCenter.unregisterJsEventSubscriber("redPacketTemplateUpdate", redPacketTemplateView);
            EventCenter.unregisterJsEventSubscriber("redPacketTemplateClose", redPacketTemplateView);
        }
        WeakReference<RedPacketTemplateView> weakReference2 = LIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }

    public static void LIZIZ(ShareQrcodeConfig config, SharePackage sharePackage) {
        RedPacketTemplateView redPacketTemplateView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<RedPacketTemplateView> weakReference = LIZ;
        if (weakReference != null && (redPacketTemplateView = weakReference.get()) != null) {
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(config, 216);
            if (redPacketTemplateView.b) {
                aLambdaS873S0100000_42.invoke();
            }
            redPacketTemplateView.a = aLambdaS873S0100000_42;
        }
    }
}
