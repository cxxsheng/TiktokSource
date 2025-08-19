package com.bytedance.novel.container;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.aweme.novel.api.container.INovelContainerService;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NovelBulletLifeCycle extends IBulletLoadLifeCycle.Base {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Activity activity;
        IBulletActivityWrapper activityWrapper;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        INovelContainerService iNovelContainerServiceLIZIZ = com.bytedance.ies.ugc.aweme.novelapi.container.NovelContainerService.LIZIZ();
        if (iBulletContainer != null && (activityWrapper = iBulletContainer.getActivityWrapper()) != null) {
            activity = activityWrapper.getActivity();
        } else {
            activity = null;
        }
        iNovelContainerServiceLIZIZ.onLoadStart(uri, activity);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Context context;
        IServiceToken context2;
        IServiceContext serviceContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ALog.i("[NovelSDK][NovelBulletLifeCycle]", "[onKitViewCreate] ");
        super.onKitViewCreate(uri, iKitViewService);
        INovelContainerService iNovelContainerServiceLIZIZ = com.bytedance.ies.ugc.aweme.novelapi.container.NovelContainerService.LIZIZ();
        if (iKitViewService != null && (context2 = iKitViewService.getContext()) != null && (serviceContext = context2.getServiceContext()) != null) {
            context = serviceContext.getContext();
        } else {
            context = null;
        }
        iNovelContainerServiceLIZIZ.LIZ(uri, context, null);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Context context;
        IServiceToken context2;
        IServiceContext serviceContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        INovelContainerService iNovelContainerServiceLIZIZ = com.bytedance.ies.ugc.aweme.novelapi.container.NovelContainerService.LIZIZ();
        if (iKitViewService != null && (context2 = iKitViewService.getContext()) != null && (serviceContext = context2.getServiceContext()) != null) {
            context = serviceContext.getContext();
        } else {
            context = null;
        }
        iNovelContainerServiceLIZIZ.onLoadSuccess(uri, context);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewDestroy(uri, iKitViewService, th);
    }
}
