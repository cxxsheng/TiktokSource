package com.bytedance.ies.bullet.service.base;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class BaseViewService extends BaseBulletService implements IViewService {
    public IErrorView createErrorView(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    public ILoadingView createLoadingView(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    public FrameLayout.LayoutParams getErrorViewLayoutParams(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    public FrameLayout.LayoutParams getLoadingViewLayoutParams(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    public IBulletViewProvider.IBulletTitleBarProvider getTitleBarProvider(String str) {
        return IViewService.DefaultImpls.getTitleBarProvider(this, str);
    }
}
