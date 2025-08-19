package com.ss.android.ugc.aweme.ad.bullet.container;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IBaseBulletRootContainer extends IBulletRootContainer {
    BulletWebChromeClient provideWebChromeClientDelegate();

    BulletWebViewClient provideWebViewClientDelegate();

    void setOutWebViewChromeClientDelegate(BulletWebChromeClient bulletWebChromeClient);

    void setTitleBarStatus(TitleBarConfig titleBarConfig);

    public static final class DefaultImpls {
        public static ContextProviderFactory provideContextProviderFactory(IBaseBulletRootContainer iBaseBulletRootContainer, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return null;
        }

        public static void onLoadStart(IBaseBulletRootContainer iBaseBulletRootContainer, Uri uri, IBulletContainer iBulletContainer) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public static void onLoadUriSuccess(IBaseBulletRootContainer iBaseBulletRootContainer, Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }
}
