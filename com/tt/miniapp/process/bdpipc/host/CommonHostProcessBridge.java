package com.tt.miniapp.process.bdpipc.host;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.business.permission.MultiplePermissionEntity;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CommonHostProcessBridge {
    public static final CommonHostProcessBridge INSTANCE = new CommonHostProcessBridge();

    public final CommonMainIpcProvider getProvider() {
        IpcInterface provider = HostProcessHelper.getProvider(CommonMainIpcProvider.class);
        Intrinsics.checkNotNullExpressionValue(provider, "getProvider(CommonMainIpcProvider::class.java)");
        return (CommonMainIpcProvider) provider;
    }

    @JvmStatic
    public static final MultiplePermissionEntity getPolyPermissionConfig() {
        try {
            return INSTANCE.getProvider().getPolyPermissionConfig();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.com149", "gpol2pecon", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("CommonHostProcessBridge", "getPolyPermissionConfig ipc fail", e);
            return null;
        }
    }

    @JvmStatic
    public static final void removeSpData(final String str, final String str2) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge.removeSpData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommonHostProcessBridge.INSTANCE.getProvider().removeSpData(str, str2);
            }
        });
    }

    @JvmStatic
    public static final void sendToRemoteDevTool(final String uniqueId, final String message) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(message, "message");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge.sendToRemoteDevTool.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                CommonMainIpcProvider provider = CommonHostProcessBridge.INSTANCE.getProvider();
                if (message.length() < 16384) {
                    provider.sendToRemoteDevTool(uniqueId, message, null);
                    return;
                }
                try {
                    File fileCreateTempFile = File.createTempFile("remote_dev_tool", String.valueOf(System.currentTimeMillis()));
                    IOUtils.writeStringToFile(fileCreateTempFile.getAbsolutePath(), message, "utf-8");
                    provider.sendToRemoteDevTool(uniqueId, null, fileCreateTempFile.getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.CommonHostProcessBridge$sendToRemoteDevTool$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("CommonHostProcessBridge", e);
                }
            }
        });
    }

    @JvmStatic
    public static final void saveSpData(final String str, final String str2, final String str3) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge.saveSpData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommonHostProcessBridge.INSTANCE.getProvider().saveSpData(str, str2, str3);
            }
        });
    }

    @JvmStatic
    public static final boolean getAuthorizeInfo(String clientKey, String authInfo, boolean z) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        try {
            return INSTANCE.getProvider().getAuthorizeInfo(clientKey, authInfo, z);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.com149", "getAuthorizeInfo", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("CommonHostProcessBridge", "getAuthorizeInfo ipc fail", e);
            return false;
        }
    }

    @JvmStatic
    public static final String getSpData(String str, String str2, String str3) {
        try {
            return INSTANCE.getProvider().getSpData(str, str2, str3);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.com149", "gspd", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("CommonHostProcessBridge", "getSpData ipc fail", e);
            return null;
        }
    }

    @JvmStatic
    public static final void saveAuthorizeInfo(String clientKey, String authInfo, boolean z) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        try {
            INSTANCE.getProvider().saveAuthorizeInfo(clientKey, authInfo, z);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.com149", "saveAuthorizeInfo", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("CommonHostProcessBridge", "saveAuthorizeInfo ipc fail", e);
        }
    }
}
