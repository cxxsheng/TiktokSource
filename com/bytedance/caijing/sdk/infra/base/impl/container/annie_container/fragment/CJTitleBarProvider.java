package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.fragment;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.view.CJBankTitleBar;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJTitleBarProvider implements IBulletViewProvider.IBulletTitleBarProvider {
    public final ContextProviderFactory LIZ;
    public final Function0<Unit> LIZIZ;
    public BDXPageModel LIZJ;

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
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final IBulletViewProvider.IBulletTitleBar provideTitleBar() {
        return IBulletViewProvider.IBulletTitleBarProvider.DefaultImpls.provideTitleBar(this);
    }

    public CJTitleBarProvider(ContextProviderFactory contextProviderFactory, Function0<Unit> closeAction) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        this.LIZ = contextProviderFactory;
        this.LIZIZ = closeAction;
    }

    @Override // com.bytedance.ies.bullet.ui.common.IBulletViewProvider.IBulletTitleBarProvider
    public final View initWithParams(Context context, Uri uri, BDXPageModel bDXPageModel) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZJ = bDXPageModel;
        CJBankTitleBar cJBankTitleBar = new CJBankTitleBar(context);
        cJBankTitleBar.setPopUpStyle(uri);
        cJBankTitleBar.LIZIZ(uri, null, this.LIZ);
        cJBankTitleBar.setCloseAction(new ALambdaS862S0100000_31(this, 80));
        return cJBankTitleBar;
    }
}
