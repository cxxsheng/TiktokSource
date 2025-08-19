package com.ss.android.ugc.aweme.homepage.dialog_monitor;

import com.bytedance.timon.douyin.permission.listener.IPermissionPopupListenerFactory;

/* loaded from: classes12.dex */
public final class PermissionPopupListenerFactory implements IPermissionPopupListenerFactory {
    public static PermissionPopupListenerFactory LIZIZ() {
        return new PermissionPopupListenerFactory();
    }

    @Override // com.bytedance.timon.douyin.permission.listener.IPermissionPopupListenerFactory
    public final SystemDialogMobHelper LIZ() {
        return new SystemDialogMobHelper();
    }
}
