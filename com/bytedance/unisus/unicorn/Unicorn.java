package com.bytedance.unisus.unicorn;

import com.bytedance.unisus.bridge.UniBridge;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsEngine;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class Unicorn {
    public static native void DestroyAppContext(long j);

    public static native String DumpJsStack(long j, int i, long j2);

    public static native void EnableNativeTimer(long j);

    public static native void InitAppInfo(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2);

    public static native void InvokeCallback(long j, int i, String str);

    public static native void InvokeCallback(long j, int i, ByteBuffer byteBuffer);

    public static native void LoadCoreJs(long j, String str);

    public static native void LoadPackage(long j, String str);

    public static native void LoadPlugin(long j, String str);

    public static native long NewAppContext(long j, ByteBuffer byteBuffer, Object obj, Object[] objArr);

    public static native void OnLoad(long j, int i, byte[] bArr, String str);

    public static native int PluginLoadMetric(long j, ByteBuffer byteBuffer);

    public static native int PreloadPlugin(long j, ByteBuffer byteBuffer);

    public static native void ReleaseNativePort(long j);

    public static native void SendToJSC(long j, String str, String str2, int i);

    public static native void SendToJSC(long j, String str, ByteBuffer byteBuffer);

    public static native void SetPluginGroup(long j, long j2, boolean z);

    public static native void WebviewEvent(long j, int i, int i2);

    public static native void WebviewReady(long j, int i, boolean z, ByteBuffer byteBuffer, long j2);

    static {
        JsEngine.loadLibs();
    }

    public static UniApp NewAppContext(UniBridge uniBridge, long j, BaseBundleModel baseBundleModel) {
        return new UniApp(NewAppContext(j, baseBundleModel.serialized, uniBridge, UniBridge.Companion.getMethods()));
    }
}
