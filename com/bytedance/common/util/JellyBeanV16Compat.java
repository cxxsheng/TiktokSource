package com.bytedance.common.util;

import android.app.ActivityManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes48.dex */
public class JellyBeanV16Compat {
    public static BaseImpl mImpl = new V16Impl();

    public static class BaseImpl {
        public long getTotalMem(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }

        public BaseImpl() {
        }

        public void setViewBackground(View view, Drawable drawable) {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static class V16Impl extends BaseImpl {
        public V16Impl() {
            super();
        }

        @Override // com.bytedance.common.util.JellyBeanV16Compat.BaseImpl
        public long getTotalMem(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }

        @Override // com.bytedance.common.util.JellyBeanV16Compat.BaseImpl
        public void setViewBackground(View view, Drawable drawable) {
            try {
                view.setBackground(drawable);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti.JellyBeanV16Compat$V16Impl", "sevba", "java/lang/Throwable", ProfileManager.VERSION);
                view.setBackgroundDrawable(drawable);
            }
        }
    }

    public static long getTotalMem(ActivityManager.MemoryInfo memoryInfo) {
        return mImpl.getTotalMem(memoryInfo);
    }

    public static void setViewBackground(View view, Drawable drawable) {
        mImpl.setViewBackground(view, drawable);
    }
}
