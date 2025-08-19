package com.ss.android.downloadlib.applink;

import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public class AppInstallFinishInterceptor {
    public void invokeApp(final NativeDownloadModel nativeDownloadModel, final IAppDeepLinkCallback iAppDeepLinkCallback, int i) {
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.applink.AppInstallFinishInterceptor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (KllkOptimiseHelper.canInvokeAppFormOppoBackground(nativeDownloadModel)) {
                    iAppDeepLinkCallback.onAppLink(AppStatusManager.getInstance().isAppFocus());
                } else if (!AppLinkOptimiseHelper.switchIsOpen(nativeDownloadModel)) {
                    iAppDeepLinkCallback.onAppLink(AppStatusManager.getInstance().isAppFocus());
                } else {
                    AppLinkOptimiseHelper.invoke(nativeDownloadModel, new IAppLinkOptimiseCallback() { // from class: com.ss.android.downloadlib.applink.AppInstallFinishInterceptor.1.1
                        @Override // com.ss.android.downloadlib.applink.IAppLinkOptimiseCallback
                        public void invoke(boolean z) {
                            iAppDeepLinkCallback.onAppLink(z);
                        }
                    });
                }
            }
        }, i);
    }
}
