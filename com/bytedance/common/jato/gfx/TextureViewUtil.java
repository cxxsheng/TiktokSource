package com.bytedance.common.jato.gfx;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class TextureViewUtil {
    public static Field sOnFrameAvailableHandlerField;
    public static Class sOppoTextureViewClass;

    static {
        String str = Build.BRAND;
        if (str != null) {
            String lowerCase = str.toLowerCase();
            if (TextUtils.equals(lowerCase, "oppo") || TextUtils.equals(lowerCase, "oneplus") || TextUtils.equals(lowerCase, "realme")) {
                try {
                    sOppoTextureViewClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.OppoBaseTextureView");
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.TextureViewUtil", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                }
            }
        }
        try {
            Field declaredField = SurfaceTexture.class.getDeclaredField("mOnFrameAvailableHandler");
            sOnFrameAvailableHandlerField = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.gfx.TextureViewUtil", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
        }
    }

    public static class SurfaceHandler extends TransmitHandler {
        public Handler mOriginHandler;
        public boolean mUseAsyncMsg;

        public SurfaceHandler(Handler handler, boolean z) {
            super(handler.getLooper());
            this.mOriginHandler = handler;
            this.mUseAsyncMsg = z;
        }

        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            if (this.mUseAsyncMsg) {
                message.setAsynchronous(true);
            }
            return AsyncStackHandler.sendMessageAtFrontOfQueue(this.mOriginHandler, message);
        }
    }

    public static void optimizeHandler(TextureView textureView, boolean z) {
        SurfaceTexture surfaceTexture;
        if (textureView != null && sOnFrameAvailableHandlerField != null) {
            Class cls = sOppoTextureViewClass;
            if ((cls == null || !cls.isInstance(textureView)) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                hookSurfaceTextureHandler(surfaceTexture, z);
            }
        }
    }

    public static void hookSurfaceTextureHandler(SurfaceTexture surfaceTexture, boolean z) throws IllegalAccessException, IllegalArgumentException {
        try {
            Handler handler = (Handler) sOnFrameAvailableHandlerField.get(surfaceTexture);
            if (handler == null || (handler instanceof SurfaceHandler)) {
                return;
            }
            SurfaceHandler surfaceHandler = new SurfaceHandler(handler, z);
            QmiHandler.setName2(surfaceHandler, "TextureViewUtil_hookSurfaceTextureHandler_hookedHandler");
            sOnFrameAvailableHandlerField.set(surfaceTexture, surfaceHandler);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.TextureViewUtil", "hookSurfaceTextureHandler", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
