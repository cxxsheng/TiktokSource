package com.lynx.tasm.core.resource;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import java.lang.ref.WeakReference;

/* loaded from: classes26.dex */
public class ExternalScriptResourceCallback extends GuardedResourceCallback {
    public final long mResponseHandler;
    public WeakReference<LynxResourceLoader> weakLoader;

    public ExternalScriptResourceCallback(LynxResourceLoader lynxResourceLoader, String str, long j) {
        super(str);
        this.weakLoader = new WeakReference<>(lynxResourceLoader);
        this.mResponseHandler = j;
    }

    public void onScriptLoaded(boolean z, byte[] bArr, String str) {
        String str2;
        if (!EnsureInvokedOnce()) {
            return;
        }
        int i = 30301;
        String str3 = null;
        if (z) {
            LLog.i("LynxResourceLoader", "loadExternalResourceAsync onSuccess.");
            if (bArr != null && bArr.length != 0) {
                i = 0;
                str2 = null;
            } else {
                str2 = "get null data for provider.";
            }
            LynxResourceLoader.InvokeNativeCallbackWithBytes(this.mResponseHandler, bArr, i, str2);
            if (i == 0) {
                return;
            }
        } else {
            long j = this.mResponseHandler;
            StringBuilder sb = StringBuilderCache.get();
            str2 = "Error when fetch script";
            sb.append("Error when fetch script");
            sb.append(": ");
            sb.append("Error when fetch script");
            LynxResourceLoader.InvokeNativeCallbackWithBytes(j, null, 30301, StringBuilderCache.release(sb));
            str3 = "Error when fetch script";
        }
        LynxResourceLoader lynxResourceLoader = this.weakLoader.get();
        if (lynxResourceLoader != null) {
            lynxResourceLoader.reportError("loadExternalResource", this.mUrl, i, str2, str3);
        }
    }
}
