package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import X.AbstractC1510410pIa;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.ICJAnnieContext;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util.TimeoutManager;
import com.bytedance.caijing.sdk.infra.base.impl.container.event.CJContainerEventCenter;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJPayAnniePageLifecycleService extends AbstractC1510410pIa implements ICJPayAnnieExtension {
    @Override // X.AbstractC1510410pIa
    public final void LJJLJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLJLI(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
    }

    @Override // X.AbstractC1510410pIa
    public final boolean LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return LJJZ(contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension
    public final String getCJSessionId(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZ(this, contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base.ICJPayAnnieExtension
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ICJPayAnnieExtension.DefaultImpls.LIZJ(contextProviderFactory, iContainer);
    }

    public static boolean LJJZ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        ISchemaData schemaData;
        BulletContext bulletContext;
        if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (schemaData = bulletContext.getSchemaData()) == null) {
            if (iContainer != null) {
                schemaData = iContainer.getSchemaData();
                if (schemaData == null && (iContainer == null || (schemaData = iContainer.getCurrentSchema()) == null)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        Boolean value = new BooleanParam(schemaData, "bank_sign", null).getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLIIJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        TimeoutManager timeoutManager;
        if (LJJZ(contextProviderFactory, iContainer)) {
            CJContainerEventCenter cJContainerEventCenter = CJContainerEventCenter.LIZ;
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "event_name", "back_press");
            for (Map.Entry<String, Object> entry : ICJPayAnnieExtension.DefaultImpls.LIZIZ(this, contextProviderFactory, iContainer).entrySet()) {
                KtSafeMethodExtensionKt.safePut(jSONObject, entry.getKey(), entry.getValue());
            }
            cJContainerEventCenter.publishEvent(new CJEvent("cjpay_event_native2fe", jSONObject, System.currentTimeMillis()));
            String strValueOf = String.valueOf(ICJPayAnnieExtension.DefaultImpls.LIZIZ(this, contextProviderFactory, iContainer).get("cj_session_id"));
            TimeoutManager.l.getClass();
            TimeoutManager.Companion.LIZIZ("cjpay_bankh5_native2fe_back_press", strValueOf);
            Map map = (Map) TimeoutManager.Companion.LIZ().get(0);
            if (map != null && (timeoutManager = (TimeoutManager) map.get(strValueOf)) != null) {
                timeoutManager.LIZLLL();
            }
        }
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLIL(ContextProviderFactory contextProviderFactory, IContainer iContainer, Bundle bundle) {
        if (contextProviderFactory != null) {
            Context context = (Context) contextProviderFactory.provideInstance(Activity.class);
            if (context != null || (contextProviderFactory != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null)) {
                contextProviderFactory.registerHolder(ICJAnnieContext.class, new ICJAnnieContext.Base(context));
            }
        }
    }
}
