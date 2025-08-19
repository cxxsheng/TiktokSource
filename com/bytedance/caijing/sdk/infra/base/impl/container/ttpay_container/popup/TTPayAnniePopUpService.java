package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IBulletPopupFragment;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPopupConfig;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayAnniePopUpService implements IPopUpService, ITTPayAnnieService {
    public final TTPayAnniePopUpService$popupConfig$1 a;
    public final PopUpService b;

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final IPopupConfig getPopupConfig() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public final String getBid() {
        return this.b.getBid();
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final List<IRouterAbilityProvider> getPopupStack() {
        return this.b.getPopupStack();
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public final void onUnRegister() {
        this.b.onUnRegister();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAnniePopUpService$popupConfig$1, com.bytedance.ies.bullet.service.base.IPopupConfig] */
    public TTPayAnniePopUpService() {
        ?? r1 = new IPopupConfig() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAnniePopUpService$popupConfig$1
            @Override // com.bytedance.ies.bullet.service.base.IPopupConfig
            public final Class<? extends IBulletPopupFragment> getFragmentClazz() {
                return TTPayAbsPopupFragment.class;
            }
        };
        this.a = r1;
        this.b = new PopUpService(r1);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final boolean dismiss(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return this.b.dismiss(containerId);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public final void onRegister(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.b.onRegister(bid);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPopUpService
    public final boolean adjustHeight(int i, boolean z, boolean z2) {
        return IPopUpService.DefaultImpls.adjustHeight(this, i, z, z2);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    public final boolean show(Context context, Uri schema, UIShowConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(config, "config");
        return this.b.show(context, schema, config);
    }
}
