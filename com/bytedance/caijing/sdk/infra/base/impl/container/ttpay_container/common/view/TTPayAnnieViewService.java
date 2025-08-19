package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.view;

import X.C1525980phh;
import X.C1534970pwC;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.view.TTPayTitleBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayAnnieViewService extends C1525980phh implements ITTPayAnnieService {
    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    public final class TitleBarProvider extends C1534970pwC {
        public final ContextProviderFactory LIZ;
        public final IContainer LIZIZ;

        public TitleBarProvider(ContextProviderFactory contextProviderFactory, IContainer container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.LIZ = contextProviderFactory;
            this.LIZIZ = container;
        }

        @Override // X.C1534970pwC
        public final View LIZ(IContainer container, Context context) {
            Uri originUrl;
            BulletContext bulletContext;
            ISchemaData schemaData;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(container, "container");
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
            TTPayTitleBar tTPayTitleBar = new TTPayTitleBar(context);
            tTPayTitleBar.LIZ(new TTPayTitleBar.InitModel(false, originUrl, this.LIZ));
            return tTPayTitleBar;
        }
    }

    @Override // X.C1525980phh
    public final C1534970pwC LJJLIL(ContextProviderFactory contextProviderFactory, IContainer container) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(container, "container");
        ISchemaData iSchemaDataLJII = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, container);
        if (iSchemaDataLJII != null) {
            strLIZLLL = ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaDataLJII, "use_cj_title_bar");
        } else {
            strLIZLLL = null;
        }
        if (Intrinsics.areEqual(strLIZLLL, ProfileManager.VERSION)) {
            return new TitleBarProvider(contextProviderFactory, container);
        }
        return super.LJJLIL(contextProviderFactory, container);
    }
}
