package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.fragment;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.event.CJContainerEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJAbsPopupFragment extends AbsPopupFragment implements ICJPayAnnieExtension {
    public final Lazy contextProviderFactory$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 78));

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBid() {
        return "cjpay";
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/caijing/sdk/infra/base/impl/container/annie_container/fragment/CJAbsPopupFragment";
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CJAbsPopupFragment";
    }

    private final ContextProviderFactory getContextProviderFactory() {
        return (ContextProviderFactory) this.contextProviderFactory$delegate.getValue();
    }

    private final boolean isBankSignCard() {
        String queryParameter = getConfig().getSchema().getQueryParameter("bank_sign");
        if (queryParameter == null) {
            queryParameter = "";
        }
        return Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment
    public IBulletViewProvider.IBulletTitleBarProvider offerTitleBarProvider() {
        if (isBankSignCard()) {
            return new CJTitleBarProvider(getContextProviderFactory(), new ALambdaS862S0100000_31(this, 79));
        }
        return super.offerTitleBarProvider();
    }

    @Override // com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment
    public void callbackDialogOnBackPressed() {
        super.callbackDialogOnBackPressed();
        if (isBankSignCard()) {
            CJContainerEventCenter cJContainerEventCenter = CJContainerEventCenter.LIZ;
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "event_name", "back_press");
            for (Map.Entry<String, Object> entry : getPublishEventCommonParams(getContextProviderFactory(), null).entrySet()) {
                KtSafeMethodExtensionKt.safePut(jSONObject, entry.getKey(), entry.getValue());
            }
            cJContainerEventCenter.publishEvent(new CJEvent("cjpay_event_native2fe", jSONObject, System.currentTimeMillis()));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension
    public String getCJSessionId(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZ(this, contextProviderFactory, iContainer);
    }

    public Map<String, Object> getPublishEventCommonParams(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZIZ(this, contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension
    public ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZJ(contextProviderFactory, iContainer);
    }
}
