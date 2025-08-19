package com.bytedance.android.livesdk.urge;

import X.InterfaceC946940adl;
import android.content.Context;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ExternalGiftService implements IExternalGiftService {
    public static final ExternalGiftService INSTANCE = new ExternalGiftService();

    @Override // com.bytedance.android.livesdkapi.urge.IExternalGiftService
    public InterfaceC946940adl createLynxUrgeGiftPanel(Context context, String scheme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        LynxUrgeGiftPanel lynxUrgeGiftPanel = new LynxUrgeGiftPanel();
        lynxUrgeGiftPanel.setLynxScheme(scheme);
        return lynxUrgeGiftPanel;
    }
}
