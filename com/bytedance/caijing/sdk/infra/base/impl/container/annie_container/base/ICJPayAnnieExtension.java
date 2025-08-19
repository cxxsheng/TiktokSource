package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.base;

import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes26.dex */
public interface ICJPayAnnieExtension {
    String getCJSessionId(ContextProviderFactory contextProviderFactory, IContainer iContainer);

    ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer);

    public static final class DefaultImpls {
        public static ISchemaData LIZJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            BulletContext bulletContext;
            ISchemaData schemaData;
            if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (schemaData = bulletContext.getSchemaData()) == null) {
                if (iContainer == null) {
                    return null;
                }
                ISchemaData schemaData2 = iContainer.getSchemaData();
                if (schemaData2 == null) {
                    if (iContainer == null) {
                        return null;
                    }
                    return iContainer.getCurrentSchema();
                }
                return schemaData2;
            }
            return schemaData;
        }

        public static Map<String, Object> LIZIZ(ICJPayAnnieExtension iCJPayAnnieExtension, ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cj_session_id", iCJPayAnnieExtension.getCJSessionId(contextProviderFactory, iContainer)));
        }

        public static String LIZ(ICJPayAnnieExtension iCJPayAnnieExtension, ContextProviderFactory contextProviderFactory, IContainer iContainer) {
            String value;
            ISchemaData schemaData = iCJPayAnnieExtension.getSchemaData(contextProviderFactory, iContainer);
            if (schemaData == null || (value = new StringParam(schemaData, "cj_session_id", "").getValue()) == null) {
                return "";
            }
            return value;
        }
    }
}
