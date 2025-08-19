package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup;

import android.view.View;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJBottomSheetCallback extends BottomSheetBehavior.BottomSheetCallback implements ITTPayAnnieService {
    public final ContextProviderFactory a;
    public final AtomicBoolean b;
    public Boolean c;

    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
    public final void onStateChanged(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
    }

    public CJBottomSheetCallback(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = new AtomicBoolean(false);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
    public final void onSlide(View bottomSheet, float f) {
        String strLIZLLL;
        boolean zBooleanValue;
        String strLIZLLL2;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (!this.b.getAndSet(true)) {
            CJEvent cJEvent = new CJEvent("cj_anniex_event_popup_frame_change", new JSONObject(), System.currentTimeMillis());
            ContextProviderFactory contextProviderFactory = this.a;
            if (this.c == null) {
                ISchemaData iSchemaDataLJII = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, null);
                if (iSchemaDataLJII != null && (strLIZLLL2 = ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaDataLJII, "cj_enable_lifecycle_event")) != null && (boolValueOf = Boolean.valueOf(strLIZLLL2.equals(ProfileManager.VERSION))) != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.c = Boolean.valueOf(zBooleanValue);
            }
            if (Intrinsics.areEqual(this.c, Boolean.TRUE)) {
                ISchemaData iSchemaDataLJII2 = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, null);
                JSONObject params = cJEvent.getParams();
                if (iSchemaDataLJII2 != null && (strLIZLLL = ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaDataLJII2, "cj_session_id")) != null) {
                    KtSafeMethodExtensionKt.safePut(params, "session_id", strLIZLLL);
                }
                ITTPayAnnieService.DefaultImpls.LJIIJ(cJEvent);
            }
        }
    }
}
