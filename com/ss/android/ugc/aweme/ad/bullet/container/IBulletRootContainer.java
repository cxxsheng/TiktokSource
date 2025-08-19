package com.ss.android.ugc.aweme.ad.bullet.container;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;

/* loaded from: classes26.dex */
public interface IBulletRootContainer extends IBulletLifeCycle {
    IBulletBusiness getBulletBusiness();

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    void onKitViewCreate(Uri uri, IKitViewService iKitViewService);

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    void onLoadFail(Uri uri, Throwable th);

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    void onLoadStart(Uri uri, IBulletContainer iBulletContainer);

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService);

    IBulletActivityDelegate provideActivityDelegate();

    ViewGroup provideBulletContainer();

    ContextProviderFactory provideContextProviderFactory(Context context);

    ViewGroup provideRootContainer(Context context);

    void setSchemaModelUnion(SchemaModelUnion schemaModelUnion);
}
