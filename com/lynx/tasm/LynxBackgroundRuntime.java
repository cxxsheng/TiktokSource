package com.lynx.tasm;

import X.InterfaceC2292721Ehv;
import X.InterfaceC2293061EiT;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.jsbridge.JSModule;
import com.lynx.jsbridge.LynxModuleFactory;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.base.CleanupReference;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.PageReloadHelper;
import com.lynx.tasm.core.JSProxy;
import com.lynx.tasm.core.resource.LynxResourceLoader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes46.dex */
public class LynxBackgroundRuntime implements ILynxErrorReceiver {
    public CleanupReference mCleanupReference;
    public LynxDevtool mDevTool;
    public long mInspectorObserverPtr;
    public JSProxy mJSProxy;
    public LynxModuleFactory mModuleFactory;
    public long mNativePtr;
    public LynxBackgroundRuntimeOptions mOptions;
    public LynxResourceLoader mResourceLoader;
    public int mState;
    public volatile String mLastScriptUrl = "";
    public final Object mStateLock = new Object();
    public CopyOnWriteArrayList<LynxBackgroundRuntimeClient> mRuntimeClients = new CopyOnWriteArrayList<>();
    public Map<Double, PlatformCallBack> mPlatformCallBackMap = new HashMap();

    private native long nativeCreateBackgroundRuntimeWrapper(LynxResourceLoader lynxResourceLoader, LynxModuleFactory lynxModuleFactory, long j, long j2, String str, String str2, String[] strArr, String str3, int i);

    private native void nativeDestroyRuntime(long j);

    public static native void nativeDestroyWrapper(long j);

    private native void nativeEvaluateScript(long j, String str, byte[] bArr);

    private native void nativeGetSessionStorageItem(long j, String str, PlatformCallBack platformCallBack);

    private native void nativeSetPresetData(long j, boolean z, long j2);

    private native void nativeSetSessionStorageItem(long j, String str, long j2, boolean z);

    private native double nativeSubscribeSessionStorage(long j, String str, PlatformCallBack platformCallBack);

    private native void nativeTransitionToFullRuntime(long j);

    private native void nativeUnsubscribeSessionStorage(long j, String str, double d);

    public LynxDevtool getDevtool() {
        return this.mDevTool;
    }

    public String getLastScriptUrl() {
        return this.mLastScriptUrl;
    }

    public LynxBackgroundRuntimeOptions getLynxRuntimeOptions() {
        return this.mOptions;
    }

    public LynxModuleFactory getModuleFactory() {
        return this.mModuleFactory;
    }

    public long getNativePtr() {
        return this.mNativePtr;
    }

    public int getState() {
        int i;
        synchronized (this.mStateLock) {
            i = this.mState;
        }
        return i;
    }

    public void transitionToFullRuntime() {
        long j = this.mNativePtr;
        if (j == 0) {
            LLog.w("LynxBackgroundRuntime", "add a null lifecycle listener or runtime has been destroy.");
        } else {
            nativeTransitionToFullRuntime(j);
        }
    }

    public static class CleanupOnUiThread implements Runnable {
        public CallbackRunnable _d_p;
        public JSProxy mJSProxy;
        public long mNativePtr;

        @Override // java.lang.Runnable
        public void run() {
            if (this.mNativePtr == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destory wrapper ");
            sb.append(this.mNativePtr);
            LLog.w("LynxBackgroundRuntime", StringBuilderCache.release(sb));
            LynxBackgroundRuntime.nativeDestroyWrapper(this.mNativePtr);
            this.mNativePtr = 0L;
            this.mJSProxy.destroy();
        }

        public CleanupOnUiThread(long j, JSProxy jSProxy) {
            this.mNativePtr = j;
            this.mJSProxy = jSProxy;
        }
    }

    public boolean attachToLynxView() {
        synchronized (this.mStateLock) {
            if (this.mState != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("build LynxView using an invalid LynxBackgroundRuntime, state: ");
                sb.append(this.mState);
                sb.append(", runtime: ");
                sb.append(this);
                LLog.e("LynxBackgroundRuntime", StringBuilderCache.release(sb));
                return false;
            }
            this.mState = 4;
            return true;
        }
    }

    public void destroy() {
        synchronized (this.mStateLock) {
            if (this.mState != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call destroy on invalid state, will be ignored, state: ");
                sb.append(this.mState);
                LLog.e("LynxBackgroundRuntime", StringBuilderCache.release(sb));
                return;
            }
            LynxDevtool lynxDevtool = this.mDevTool;
            if (lynxDevtool != null) {
                lynxDevtool.LJ();
                this.mDevTool = null;
            }
            nativeDestroyRuntime(this.mNativePtr);
            this.mState = 2;
        }
    }

    public void addLynxBackgroundRuntimeClient(LynxBackgroundRuntimeClient lynxBackgroundRuntimeClient) {
        if (!this.mRuntimeClients.contains(lynxBackgroundRuntimeClient)) {
            this.mRuntimeClients.add(lynxBackgroundRuntimeClient);
        }
    }

    public void removeLynxBackgroundRuntimeClient(LynxBackgroundRuntimeClient lynxBackgroundRuntimeClient) {
        if (this.mRuntimeClients.contains(lynxBackgroundRuntimeClient)) {
            this.mRuntimeClients.remove(lynxBackgroundRuntimeClient);
        }
    }

    public void addRuntimeLifecycleListener(InterfaceC2292721Ehv interfaceC2292721Ehv) {
        if (interfaceC2292721Ehv != null && this.mNativePtr != 0) {
            this.mJSProxy.addLifecycleListener(interfaceC2292721Ehv);
        } else {
            LLog.w("LynxBackgroundRuntime", "add a null lifecycle listener or runtime has been destroy.");
        }
    }

    @Override // com.lynx.tasm.ILynxErrorReceiver
    public void onErrorOccurred(LynxError lynxError) {
        Iterator<LynxBackgroundRuntimeClient> it = this.mRuntimeClients.iterator();
        while (it.hasNext()) {
            it.next().onReceivedError(lynxError);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initDevtool(android.content.Context r4) {
        /*
            r3 = this;
            com.lynx.devtoolwrapper.LynxDevtool r0 = new com.lynx.devtoolwrapper.LynxDevtool
            r0.<init>()
            r3.mDevTool = r0
            com.lynx.tasm.LynxBackgroundRuntimeOptions r0 = r3.mOptions
            com.lynx.tasm.LynxGroup r0 = r0.getLynxGroup()
            if (r0 == 0) goto L27
            java.lang.String r2 = r0.getID()
            boolean r0 = r0.enableJSGroupThread()
            if (r0 == 0) goto L29
            r1 = 1
        L1a:
            com.lynx.devtoolwrapper.LynxDevtool r0 = r3.mDevTool
            if (r1 != 0) goto L20
            java.lang.String r2 = ""
        L20:
            long r0 = r0.LJII(r2)
            r3.mInspectorObserverPtr = r0
            return
        L27:
            java.lang.String r2 = com.lynx.tasm.LynxGroup.SINGNLE_GROUP
        L29:
            r1 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.LynxBackgroundRuntime.initDevtool(android.content.Context):void");
    }

    public void evaluateJavaScript(String str, String str2) {
        LynxDevtool lynxDevtool;
        synchronized (this.mStateLock) {
            if (this.mState == 0 && (lynxDevtool = this.mDevTool) != null) {
                lynxDevtool.LIZLLL(str);
                LynxDevtool lynxDevtool2 = this.mDevTool;
                PageReloadHelper pageReloadHelper = lynxDevtool2.LIZIZ;
                if (pageReloadHelper != null) {
                    pageReloadHelper.saveURL(str, null, null, null);
                }
                InterfaceC2293061EiT interfaceC2293061EiT = lynxDevtool2.LIZ;
                if (interfaceC2293061EiT != null) {
                    interfaceC2293061EiT.LIZIZ();
                }
            }
        }
        if (this.mNativePtr != 0) {
            this.mLastScriptUrl = str;
            nativeEvaluateScript(this.mNativePtr, str, str2.getBytes(Charset.forName("UTF-8")));
        }
    }

    public void getSessionStorageItem(String str, PlatformCallBack platformCallBack) {
        if (this.mNativePtr != 0 && platformCallBack != null && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSessionStorageItem with key: ");
            sb.append(str);
            LLog.d("LynxBackgroundRuntime", StringBuilderCache.release(sb));
            nativeGetSessionStorageItem(this.mNativePtr, str, platformCallBack);
        }
    }

    public void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxContext sendGlobalEvent ");
        sb.append(str);
        sb.append(" with this: ");
        sb.append(toString());
        LLog.i("LynxBackgroundRuntime", StringBuilderCache.release(sb));
        JSModule jSModule = this.mJSProxy.getJSModule("GlobalEventEmitter");
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.pushString(str);
        javaOnlyArray2.pushArray(javaOnlyArray);
        jSModule.fire("emit", javaOnlyArray2);
    }

    public double subscribeSessionStorage(String str, PlatformCallBack platformCallBack) {
        if (this.mNativePtr != 0 && platformCallBack != null && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeSessionStorage with key: ");
            sb.append(str);
            LLog.d("LynxBackgroundRuntime", StringBuilderCache.release(sb));
            double dNativeSubscribeSessionStorage = nativeSubscribeSessionStorage(this.mNativePtr, str, platformCallBack);
            this.mPlatformCallBackMap.put(Double.valueOf(dNativeSubscribeSessionStorage), platformCallBack);
            return dNativeSubscribeSessionStorage;
        }
        return -1.0d;
    }

    public void unsubscribeSessionStorage(String str, double d) {
        if (this.mNativePtr != 0 && -1.0d != d && !TextUtils.isEmpty(str)) {
            nativeUnsubscribeSessionStorage(this.mNativePtr, str, d);
            this.mPlatformCallBackMap.remove(Double.valueOf(d));
        }
    }

    public void setSessionStorageItem(String str, TemplateData templateData) {
        if (this.mNativePtr != 0 && templateData != null && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSessionStorageItem with key: ");
            sb.append(str);
            LLog.d("LynxBackgroundRuntime", StringBuilderCache.release(sb));
            templateData.flush();
            if (templateData.getNativePtr() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setSessionStorageItem with zero data! key: ");
                sb2.append(str);
                LLog.e("LynxBackgroundRuntime", StringBuilderCache.release(sb2));
                return;
            }
            nativeSetSessionStorageItem(this.mNativePtr, str, templateData.getNativePtr(), templateData.isReadOnly());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f0 A[PHI: r15
      0x00f0: PHI (r15v1 java.lang.String[]) = (r15v0 java.lang.String[]), (r15v3 java.lang.String[]) binds: [B:12:0x006c, B:14:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxBackgroundRuntime(android.content.Context r23, com.lynx.tasm.LynxBackgroundRuntimeOptions r24) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.LynxBackgroundRuntime.<init>(android.content.Context, com.lynx.tasm.LynxBackgroundRuntimeOptions):void");
    }

    public void onModuleMethodInvoked(String str, String str2, int i) {
        Iterator<LynxBackgroundRuntimeClient> it = this.mRuntimeClients.iterator();
        while (it.hasNext()) {
            it.next().onModuleMethodInvoked(str, str2, i);
        }
    }
}
