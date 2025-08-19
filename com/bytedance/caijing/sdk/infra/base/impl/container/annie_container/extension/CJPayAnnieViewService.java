package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import X.C1525980phh;
import X.C1534970pwC;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.view.CJBankTitleBar;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayAnnieViewService extends C1525980phh {

    public final class CJBankTitleBarProvider extends C1534970pwC {
        public final ContextProviderFactory LIZ;
        public final IContainer LIZIZ;

        public CJBankTitleBarProvider(ContextProviderFactory contextProviderFactory, IContainer container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.LIZ = contextProviderFactory;
            this.LIZIZ = container;
        }

        @Override // X.C1534970pwC
        public final View LIZ(IContainer container, Context context) throws NumberFormatException {
            Uri originUrl;
            BulletContext bulletContext;
            ISchemaData schemaData;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(container, "container");
            CJBankTitleBar cJBankTitleBar = new CJBankTitleBar(context);
            ContextProviderFactory contextProviderFactory = this.LIZ;
            if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (schemaData = bulletContext.getSchemaData()) == null || (originUrl = schemaData.getOriginUrl()) == null) {
                ISchemaData schemaData2 = container.getSchemaData();
                if (schemaData2 != null) {
                    originUrl = schemaData2.getOriginUrl();
                } else {
                    ISchemaData currentSchema = container.getCurrentSchema();
                    if (currentSchema != null) {
                        originUrl = currentSchema.getOriginUrl();
                    } else {
                        originUrl = null;
                    }
                }
            }
            cJBankTitleBar.setFullPageStyle(originUrl);
            cJBankTitleBar.LIZIZ(originUrl, container, this.LIZ);
            return cJBankTitleBar;
        }
    }

    @Override // X.C1525980phh
    public final C1534970pwC LJJLIL(ContextProviderFactory contextProviderFactory, IContainer container) {
        ISchemaData schemaData;
        Boolean value;
        BulletContext bulletContext;
        Intrinsics.checkNotNullParameter(container, "container");
        if ((contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (schemaData = bulletContext.getSchemaData()) == null) && (schemaData = container.getSchemaData()) == null) {
            schemaData = container.getCurrentSchema();
        }
        if (schemaData != null && (value = new BooleanParam(schemaData, "bank_sign", null).getValue()) != null && value.booleanValue()) {
            return new CJBankTitleBarProvider(contextProviderFactory, container);
        }
        return super.LJJLIL(contextProviderFactory, container);
    }
}
