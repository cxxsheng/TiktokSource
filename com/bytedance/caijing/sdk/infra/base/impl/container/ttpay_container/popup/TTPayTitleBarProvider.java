package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.view.TTPayTitleBar;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayTitleBarProvider implements IBulletViewProvider.IBulletTitleBarProvider {
    public final ContextProviderFactory LIZ;
    public BDXPageModel LIZIZ;

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final void setBackListener(View.OnClickListener click) {
        Intrinsics.checkNotNullParameter(click, "click");
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final void setCloseAllListener(View.OnClickListener click) {
        Intrinsics.checkNotNullParameter(click, "click");
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final void setDefaultTitle(CharSequence defaultTitle) {
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final BDXPageModel getInitParams() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final IBulletViewProvider.IBulletTitleBar provideTitleBar() {
        return IBulletViewProvider.IBulletTitleBarProvider.DefaultImpls.provideTitleBar(this);
    }

    public TTPayTitleBarProvider(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.LIZ = contextProviderFactory;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final View initWithParams(Context context, Uri uri, BDXPageModel bDXPageModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZIZ = bDXPageModel;
        TTPayTitleBar tTPayTitleBar = new TTPayTitleBar(context);
        tTPayTitleBar.LIZ(new TTPayTitleBar.InitModel(true, uri, this.LIZ));
        return tTPayTitleBar;
    }
}
