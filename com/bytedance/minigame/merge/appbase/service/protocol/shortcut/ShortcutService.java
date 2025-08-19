package com.bytedance.minigame.merge.appbase.service.protocol.shortcut;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.base.event.IEventHostProcessBridge;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.PangolinEnabledCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class ShortcutService extends ContextService<BdpAppContext> {
    public abstract void checkMicroApk(ApkRequest apkRequest, ApkInstallStatusCallback apkInstallStatusCallback);

    public abstract void checkShortcut(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback);

    public abstract void doResumeActivity();

    public abstract IEventHostProcessBridge getProcessEventBridge();

    public abstract ShortcutEntity getShortcutEntityFromContext();

    public abstract void installShortcut(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback);

    public abstract boolean isMiniApkEnabled(String str);

    public abstract void isPangolinEnabled(PangolinEnabledCallback pangolinEnabledCallback);

    public abstract boolean isSupported();

    public abstract void onlyAddMicroApk(ApkRequest apkRequest, ApkInstallStatusCallback apkInstallStatusCallback);

    public abstract void onlyAddShortcut(ShortcutRequest shortcutRequest, ShortcutResultCallback shortcutResultCallback);

    public abstract void setProcessEventBridge(IEventHostProcessBridge iEventHostProcessBridge);

    public abstract void showUpdateDialog(ApkRequest apkRequest);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
