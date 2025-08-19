package com.he.jsbinding;

import com.bytedance.brotli.Brotli;
import com.he.Library;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class JsEngine {
    public static volatile Type type = Type.Unknown;
    public final long vm;

    public interface Observer {
        void onEvent(int i, String str);
    }

    public interface ScopeCallback {
        void run(JsScopedContext jsScopedContext);
    }

    public enum Type {
        Unknown,
        V8,
        JSC,
        QuickJS
    }

    public static native void callObject(long j, int i);

    public static native void callObjectMethod(long j, String str, int i);

    public static native boolean checkNapiTypeIsV8(long j);

    public static native long createArray(int i);

    public static native long createArrayBuffer(int i);

    public static native long createObject();

    public static native long createVM();

    public static native long createVMByNapi(long j);

    public static native void eval(String str, String str2);

    public static native void evalByteBuffer(ByteBuffer byteBuffer, String str);

    public static native void evalBytes(byte[] bArr, String str);

    public static native void getArrayField(long j, int i);

    public static native int getArrayLength(long j);

    public static native boolean getBooleanResult();

    public static native long getGlobal();

    public static native int getIntResult();

    public static native double getNumberResult();

    public static native void getObjectProp(long j, String str);

    public static native long getObjectResult();

    public static native String getStringResult();

    public static native String getVersion();

    public static native int loadJs(String str, String str2);

    public static native long makeArray(int i);

    public static native void newBridgeWrap(JsBridgeCallback jsBridgeCallback);

    public static native void newMethodWrap(Object obj, Method method, long j, byte b);

    public static native void objectToString(long j);

    public static native void parseJSON(String str);

    public static native void popResult();

    public static native void pushBoolean(boolean z);

    public static native void pushDouble(double d);

    public static native void pushInt(int i);

    public static native void pushNull();

    public static native void pushObject(long j);

    public static native void pushSerialized(ByteBuffer byteBuffer);

    public static native void pushString(String str);

    public static native void pushUndefined();

    public static native void setObjectProp(long j, String str);

    public static native void setupForUnity();

    public native long attachNAPIEnv();

    public native void detachNAPIEnv(long j);

    public native void dispose();

    public native void flushCodeCache(boolean z);

    public native void run(ScopeCallback scopeCallback);

    public native void setObserver(Observer observer);

    public JsEngine() {
        loadLibs();
        this.vm = createVM();
    }

    public static void loadLibs() {
        Type type2 = type;
        Type type3 = Type.Unknown;
        if (type2 != type3) {
            return;
        }
        synchronized (Type.class) {
            if (type != type3) {
                return;
            }
            Library.load("c++_shared");
            Library.load("v8_libfull.cr");
            Library.load("napi");
            Library.load("ttcrypto");
            Library.load("bdsword");
            Library.load("unicorn-main");
            Brotli.initDecoder();
            Library.load("unicorn");
            Library.load("keva");
            type = Type.V8;
        }
    }

    public static boolean checkNapiIsV8(long j) {
        return checkNapiTypeIsV8(j);
    }

    public JsEngine(long j) {
        loadLibs();
        this.vm = createVMByNapi(j);
    }
}
