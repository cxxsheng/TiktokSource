package com.bytedance.ies.bullet.core;

import android.net.Uri;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IBulletLifeCycleV2 extends IBulletLifeCycle {
    void beforeLoadTemplateWithUrl(String str);

    void loadTemplateError(Throwable th);

    void loadTemplateReady(ResourceInfo resourceInfo);

    void onEnterBackground(Uri uri, IKitViewService iKitViewService);

    void onEnterForeground(Uri uri, IKitViewService iKitViewService);

    /* loaded from: classes17.dex */
    public static class Base extends IBulletLifeCycle.Base implements IBulletLifeCycleV2 {
        public void loadTemplateError(Throwable th) {
        }

        public void onEnterBackground(Uri uri, IKitViewService iKitViewService) {
        }

        public void onEnterForeground(Uri uri, IKitViewService iKitViewService) {
        }

        public void beforeLoadTemplateWithUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        public void loadTemplateReady(ResourceInfo resourceInfo) {
            Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        }
    }
}
