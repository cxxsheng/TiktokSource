package com.bytedance.ies.bullet.service.base;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IViewService extends IBulletService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* loaded from: classes19.dex */
    public static final class DefaultImpls {
        public static IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(IViewService iViewService, String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return null;
        }
    }

    IErrorView createErrorView(Context context, String str);

    ILoadingView createLoadingView(Context context, String str);

    FrameLayout.LayoutParams getErrorViewLayoutParams(String str);

    FrameLayout.LayoutParams getLoadingViewLayoutParams(String str);

    IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String str);
}
