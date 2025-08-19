package com.bytedance.xbridge.cn.gen;

import X.C0K66;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.thread.ThreadUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_cancelDownloadFile {
    public static IDLXBridgeMethod create() {
        return new C0K66() { // from class: X.0KC6
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final Context context;
                String extension;
                final String absolutePath;
                final C0K68 params = (C0K68) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                View engineView = bridgeContext.getEngineView();
                if (engineView != null && (context = engineView.getContext()) != null) {
                    if (params.getUrl().length() != 0 && (extension = params.getExtension()) != null && extension.length() != 0) {
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) == null) || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "cacheDir is null", null, 4, null);
                            return;
                        } else {
                            C0KVJ.LIZ().execute(new Runnable() { // from class: X.0KC7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Downloader downloader = Downloader.getInstance(context);
                                    int downloadId = downloader.getDownloadId(params.getUrl(), absolutePath);
                                    final boolean zIsDownloading = downloader.isDownloading(downloadId);
                                    if (zIsDownloading) {
                                        downloader.cancel(downloadId);
                                    }
                                    Handler handlerLIZ = ThreadUtils.LIZ();
                                    final CompletionBlock<C0K65> completionBlock = callback;
                                    handlerLIZ.post(new Runnable() { // from class: X.0Jln
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (zIsDownloading) {
                                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0K65.class)), null, 2, null);
                                            } else {
                                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "no downloading task for current resource", null, 4, null);
                                            }
                                        }
                                    });
                                }
                            });
                            return;
                        }
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            }
        };
    }
}
