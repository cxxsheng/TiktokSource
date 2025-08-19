package com.lynx.tasm.core.resource;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.ILynxErrorReceiver;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxInfoReportHelper;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.provider.LynxExternalResourceFetcherWrapper;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.resourceprovider.template.LynxTemplateResourceFetcher;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes26.dex */
public class LynxResourceLoader {
    public final LynxExternalResourceFetcherWrapper mFetcherWrapper;
    public final LynxGenericResourceFetcher mGenericResourceFetcher;
    public final LynxBackgroundRuntimeOptions mLynxRuntimeOptions;
    public final LynxInfoReportHelper mReportHelper = new LynxInfoReportHelper();
    public final TemplateLoaderHelper mTemplateLoaderHelper;
    public final WeakReference<ILynxErrorReceiver> mWeekErrorReceiver;

    private native void nativeConfigLynxResourceSetting();

    public static native void nativeInvokeCallback(long j, byte[] bArr, long j2, int i, String str);

    private String toTypeString(int i) {
        return i != 7 ? i != 9 ? "" : "EXTERNAL_JS_SOURCE" : "DYNAMIC_COMPONENT";
    }

    private byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private LynxResourceProvider getResourceProviderByType(int i) {
        LynxResourceProvider resourceProvidersByKey;
        LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions = this.mLynxRuntimeOptions;
        if (lynxBackgroundRuntimeOptions != null) {
            resourceProvidersByKey = lynxBackgroundRuntimeOptions.getResourceProvidersByKey(toTypeString(i));
            if (resourceProvidersByKey == null) {
            }
            return resourceProvidersByKey;
        }
        resourceProvidersByKey = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx resource provider is null, type: ");
        sb.append(i);
        LLog.e("LynxResourceLoader", StringBuilderCache.release(sb));
        return resourceProvidersByKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] loadLynxJSAsset(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.String r4 = "loadLynxJSAsset inputStream close error: "
            java.lang.String r3 = "LynxResourceLoader"
            r0 = 14
            java.lang.String r2 = r8.substring(r0)
            r6 = 0
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.lang.Throwable -> L88
            boolean r0 = r0.isDevtoolEnabled()     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L4d
            java.lang.String r0 = "\\."
            java.lang.String[] r5 = r2.split(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            int r1 = r5.length     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r0 = 2
            if (r1 != r0) goto L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r0 = 0
            r0 = r5[r0]     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            java.lang.String r0 = "_dev."
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r0 = 1
            r0 = r5[r0]     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            android.content.Context r0 = r0.getAppContext()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            java.io.InputStream r5 = r0.open(r1)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L88
            goto L4e
        L4d:
            r5 = r6
        L4e:
            if (r5 != 0) goto L64
            com.lynx.tasm.LynxEnv r0 = com.lynx.tasm.LynxEnv.inst()     // Catch: java.lang.Throwable -> L86
            android.content.Context r0 = r0.getAppContext()     // Catch: java.lang.Throwable -> L86
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> L86
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch: java.lang.Throwable -> L86
            java.io.InputStream r5 = r0.open(r2)     // Catch: java.lang.Throwable -> L86
        L64:
            if (r5 == 0) goto Lc5
            byte[] r2 = r7.toByteArray(r5)     // Catch: java.lang.Throwable -> L86
            r5.close()     // Catch: java.io.IOException -> L6e
            goto L85
        L6e:
            r0 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.LLog.e(r3, r0)
            return r2
        L85:
            return r2
        L86:
            r2 = move-exception
            goto L8a
        L88:
            r2 = move-exception
            r5 = r6
        L8a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r0 = "loadLynxJSAsset "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcf
            r1.append(r8)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r0 = "with error message "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> Lcf
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lcf
            com.lynx.tasm.base.LLog.e(r3, r0)     // Catch: java.lang.Throwable -> Lcf
            if (r5 == 0) goto Lc5
            r5.close()     // Catch: java.io.IOException -> Laf
            goto Lc5
        Laf:
            r0 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.LLog.e(r3, r0)
        Lc5:
            java.lang.String r0 = "loadLynxJSAsset failed, can not load "
            java.lang.String r0 = r0.concat(r8)
            com.lynx.tasm.base.LLog.e(r3, r0)
            return r6
        Lcf:
            r2 = move-exception
            if (r5 == 0) goto Lec
            r5.close()     // Catch: java.io.IOException -> Ld6
            throw r2
        Ld6:
            r0 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.tasm.base.LLog.e(r3, r0)
        Lec:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.core.resource.LynxResourceLoader.loadLynxJSAsset(java.lang.String):byte[]");
    }

    private byte[] loadJSSource(String str) throws IOException {
        InputStream inputStreamOpen;
        File file;
        if (TextUtils.isEmpty(str)) {
            LLog.w("LynxResourceLoader", "loadJSSource failed with empty name");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadJSSource with name ");
        sb.append(str);
        LLog.i("LynxResourceLoader", StringBuilderCache.release(sb));
        try {
            if ("assets://lynx_core.js".equals(str) && LynxEnv.inst().isDevtoolEnabled()) {
                try {
                    inputStreamOpen = LynxEnv.inst().getAppContext().getResources().getAssets().open("lynx_core_dev.js");
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    inputStreamOpen = null;
                }
                if (inputStreamOpen != null) {
                    try {
                        nativeConfigLynxResourceSetting();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            String message = th.getMessage();
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (message != null) {
                                reportError("loadLocalResource", str, 30302, "Error when loading js source", message);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("loadJSSource ");
                                sb2.append(str);
                                sb2.append("with error message: ");
                                sb2.append(message);
                                LLog.e("LynxResourceLoader", StringBuilderCache.release(sb2));
                            }
                            return null;
                        } catch (Throwable th2) {
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th2;
                        }
                    }
                }
            } else {
                inputStreamOpen = null;
            }
            if (inputStreamOpen == null) {
                if (str.length() > 7 && str.startsWith("file://")) {
                    String strSubstring = str.substring(7);
                    if (strSubstring.startsWith("/")) {
                        file = new File(strSubstring);
                    } else {
                        file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LynxEnv.inst().getAppContext()), strSubstring);
                    }
                    inputStreamOpen = new FileInputStream(file);
                } else if (str.length() > 9 && str.startsWith("assets://")) {
                    inputStreamOpen = LynxEnv.inst().getAppContext().getResources().getAssets().open(str.substring(9));
                } else if (str.startsWith("lynx_assets://")) {
                    return loadLynxJSAsset(str);
                }
            }
            if (inputStreamOpen != null) {
                byte[] byteArray = toByteArray(inputStreamOpen);
                try {
                    inputStreamOpen.close();
                } catch (IOException unused3) {
                }
                return byteArray;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpen = null;
        }
        return null;
    }

    private boolean fetchResourceByGenericFetcher(final long j, final String str) {
        if (this.mGenericResourceFetcher != null) {
            this.mGenericResourceFetcher.fetchResource(new LynxResourceRequest(str, LynxResourceRequest.LynxResourceType.LynxResourceTypeExternalJSSource), new LynxResourceCallback<byte[]>() { // from class: com.lynx.tasm.core.resource.LynxResourceLoader.5
                public final ExternalScriptResourceCallback callback;

                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                public void onResponse(LynxResourceResponse<byte[]> lynxResourceResponse) {
                    boolean z;
                    String message;
                    if (lynxResourceResponse.getState() == LynxResourceResponse.ResponseState.SUCCESS) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Throwable error = lynxResourceResponse.getError();
                    ExternalScriptResourceCallback externalScriptResourceCallback = this.callback;
                    byte[] data = lynxResourceResponse.getData();
                    if (error != null) {
                        message = error.getMessage();
                    } else {
                        message = "";
                    }
                    externalScriptResourceCallback.onScriptLoaded(z, data, message);
                }

                {
                    this.callback = new ExternalScriptResourceCallback(LynxResourceLoader.this, str, j);
                }
            });
            return true;
        }
        return false;
    }

    private boolean fetchScriptByProvider(final long j, final String str) {
        LynxResourceProvider resourceProviderByType = getResourceProviderByType(9);
        if (resourceProviderByType == null) {
            return false;
        }
        resourceProviderByType.request(new com.lynx.tasm.provider.LynxResourceRequest(str), new com.lynx.tasm.provider.LynxResourceCallback<byte[]>() { // from class: com.lynx.tasm.core.resource.LynxResourceLoader.6
            public final ExternalScriptResourceCallback callback;

            @Override // com.lynx.tasm.provider.LynxResourceCallback
            public void onResponse(com.lynx.tasm.provider.LynxResourceResponse<byte[]> lynxResourceResponse) {
                String message;
                boolean zSuccess = lynxResourceResponse.success();
                Throwable error = lynxResourceResponse.getError();
                ExternalScriptResourceCallback externalScriptResourceCallback = this.callback;
                byte[] data = lynxResourceResponse.getData();
                if (error != null) {
                    message = error.getMessage();
                } else {
                    message = null;
                }
                externalScriptResourceCallback.onScriptLoaded(zSuccess, data, message);
            }

            {
                this.callback = new ExternalScriptResourceCallback(LynxResourceLoader.this, str, j);
            }
        });
        return true;
    }

    private boolean fetchTemplateByFetcherWrapper(long j, String str, int i) {
        return this.mFetcherWrapper.fetchResourceWithDynamicComponentFetcher(str, new LynxExternalResourceFetcherWrapper.LoadedHandler(str, j, i) { // from class: com.lynx.tasm.core.resource.LynxResourceLoader.3
            public final TemplateResourceCallback mCallback;
            public final /* synthetic */ int val$resourceType;
            public final /* synthetic */ long val$responseHandler;
            public final /* synthetic */ String val$url;

            @Override // com.lynx.tasm.provider.LynxExternalResourceFetcherWrapper.LoadedHandler
            public void onLoaded(byte[] bArr, Throwable th) {
                boolean z;
                String message;
                TemplateResourceCallback templateResourceCallback = this.mCallback;
                if (th == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                templateResourceCallback.onTemplateLoaded(z, bArr, null, message);
            }

            {
                this.val$url = str;
                this.val$responseHandler = j;
                this.val$resourceType = i;
                this.mCallback = new TemplateResourceCallback(str, j, LynxResourceLoader.this.mReportHelper, i);
            }
        });
    }

    private boolean fetchTemplateByProvider(long j, String str, int i) {
        LynxResourceProvider resourceProviderByType = getResourceProviderByType(7);
        if (resourceProviderByType == null) {
            return false;
        }
        resourceProviderByType.request(new com.lynx.tasm.provider.LynxResourceRequest(str), new com.lynx.tasm.provider.LynxResourceCallback<byte[]>(str, j, i) { // from class: com.lynx.tasm.core.resource.LynxResourceLoader.4
            public final TemplateResourceCallback mCallback;
            public final /* synthetic */ int val$resourceType;
            public final /* synthetic */ long val$responseHandler;
            public final /* synthetic */ String val$url;

            @Override // com.lynx.tasm.provider.LynxResourceCallback
            public void onResponse(com.lynx.tasm.provider.LynxResourceResponse<byte[]> lynxResourceResponse) {
                String message;
                super.onResponse(lynxResourceResponse);
                TemplateResourceCallback templateResourceCallback = this.mCallback;
                boolean zSuccess = lynxResourceResponse.success();
                byte[] data = lynxResourceResponse.getData();
                if (lynxResourceResponse.getError() != null) {
                    message = lynxResourceResponse.getError().getMessage();
                } else {
                    message = null;
                }
                templateResourceCallback.onTemplateLoaded(zSuccess, data, null, message);
            }

            {
                this.val$url = str;
                this.val$responseHandler = j;
                this.val$resourceType = i;
                this.mCallback = new TemplateResourceCallback(str, j, LynxResourceLoader.this.mReportHelper, i);
            }
        });
        return true;
    }

    private boolean fetchTemplateByGenericTemplateFetcher(long j, String str, int i) {
        boolean zHasTemplateFetcher = this.mTemplateLoaderHelper.hasTemplateFetcher();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Generic template fetcher existed: ");
        sb.append(zHasTemplateFetcher);
        LLog.i("LynxResourceLoader", StringBuilderCache.release(sb));
        if (!zHasTemplateFetcher) {
            return false;
        }
        this.mTemplateLoaderHelper.fetchTemplateByGenericTemplateFetcher(str, new TemplateResourceCallback(str, j, this.mReportHelper, i));
        return true;
    }

    public void loadResource(long j, String str, int i) {
        if (i != 7) {
            if (i != 9) {
                if (i != 11) {
                    if (i != 15) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported type");
                        sb.append(i);
                        InvokeNativeCallbackWithBytes(j, null, -1, StringBuilderCache.release(sb));
                        return;
                    }
                    if (fetchTemplateByGenericTemplateFetcher(j, str, i)) {
                        return;
                    }
                    InvokeNativeCallbackWithBytes(j, null, -1, "No available provider or fetcher.");
                    return;
                }
                InvokeNativeCallbackWithBytes(j, loadJSSource(str), 0, null);
                return;
            }
            if (fetchResourceByGenericFetcher(j, str) || fetchScriptByProvider(j, str)) {
                return;
            }
            InvokeNativeCallbackWithBytes(j, null, -1, "No available provider or fetcher.");
            return;
        }
        if (fetchTemplateByGenericTemplateFetcher(j, str, i) || fetchTemplateByFetcherWrapper(j, str, i) || fetchTemplateByProvider(j, str, i)) {
            return;
        }
        InvokeNativeCallbackWithBytes(j, null, -1, "No available provider or fetcher.");
    }

    public static void InvokeNativeCallbackWithBytes(long j, byte[] bArr, int i, String str) {
        nativeInvokeCallback(j, bArr, 0L, i, str);
    }

    private void loadResource(final long j, final String str, final int i, boolean z) {
        if (z) {
            loadResource(j, str, i);
            return;
        }
        try {
            LynxThreadPool.getBriefIOExecutor().execute(new Runnable() { // from class: com.lynx.tasm.core.resource.LynxResourceLoader.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LynxResourceLoader.this.loadResource(j, str, i);
                }
            });
        } catch (Throwable th) {
            InvokeNativeCallbackWithBytes(j, null, -1, th.getMessage());
        }
    }

    public void reportError(final String str, final String str2, final int i, final String str3, final String str4) {
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.core.resource.LynxResourceLoader.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILynxErrorReceiver iLynxErrorReceiver = LynxResourceLoader.this.mWeekErrorReceiver.get();
                if (iLynxErrorReceiver == null) {
                    return;
                }
                LynxError lynxError = new LynxError(i, String.format("%s %s failed, the error message is: %s", "LynxResourceLoader", str, str3), "Please refer to the solution in Doc 'LynxError FAQ' on the official website.", "error");
                lynxError.setRootCause(str4);
                lynxError.addCustomInfo("src", str2);
                iLynxErrorReceiver.onErrorOccurred(lynxError);
            }
        });
    }

    public LynxResourceLoader(LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions, DynamicComponentFetcher dynamicComponentFetcher, ILynxErrorReceiver iLynxErrorReceiver, LynxTemplateResourceFetcher lynxTemplateResourceFetcher, LynxGenericResourceFetcher lynxGenericResourceFetcher) {
        this.mLynxRuntimeOptions = lynxBackgroundRuntimeOptions;
        this.mFetcherWrapper = new LynxExternalResourceFetcherWrapper(dynamicComponentFetcher);
        this.mWeekErrorReceiver = new WeakReference<>(iLynxErrorReceiver);
        this.mTemplateLoaderHelper = new TemplateLoaderHelper(lynxTemplateResourceFetcher);
        this.mGenericResourceFetcher = lynxGenericResourceFetcher;
    }
}
