package com.lynx.tasm.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.renderscript.RSRuntimeException;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes46.dex */
public class BlurUtils {
    public static Method sCreateBlurEffect = null;
    public static Class sRenderEffectClass = null;
    public static Method sSetNodeRenderEffect = null;
    public static Method sSetRenderEffect = null;
    public static boolean sSupportRenderEffect = true;

    public static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);

    public static boolean isSupportRenderEffect() {
        if (Build.VERSION.SDK_INT >= 31 && sSupportRenderEffect) {
            return true;
        }
        return false;
    }

    public static boolean prepareRenderNodeSetMethod() {
        if (!prepareRenderEffect()) {
            return false;
        }
        if (sSetNodeRenderEffect != null) {
            return true;
        }
        try {
            sSetNodeRenderEffect = RenderNode.class.getMethod("setRenderEffect", sRenderEffectClass);
            return true;
        } catch (NoSuchMethodException unused) {
            LLog.e("BlurUtils", "prepareRenderNodeRenderEffectMethods failed");
            sSupportRenderEffect = false;
            return false;
        }
    }

    public static boolean prepareViewSetMethod() {
        if (!prepareRenderEffect()) {
            return false;
        }
        if (sSetRenderEffect != null) {
            return true;
        }
        try {
            sSetRenderEffect = View.class.getMethod("setRenderEffect", sRenderEffectClass);
            return true;
        } catch (NoSuchMethodException unused) {
            LLog.e("BlurUtils", "prepareRenderEffectMethods failed");
            return false;
        }
    }

    public static boolean prepareRenderEffect() {
        if (sRenderEffectClass == null) {
            try {
                sRenderEffectClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.RenderEffect");
            } catch (ClassNotFoundException unused) {
                return false;
            }
        }
        Class cls = sRenderEffectClass;
        if (cls != null && sCreateBlurEffect == null) {
            try {
                Class<?> cls2 = Float.TYPE;
                sCreateBlurEffect = cls.getMethod("createBlurEffect", cls2, cls2, Shader.TileMode.class);
            } catch (NoSuchMethodException unused2) {
                LLog.e("BlurUtils", "prepareRenderEffectClass failed");
                return false;
            }
        }
        if (sRenderEffectClass == null || sCreateBlurEffect == null) {
            return false;
        }
        return true;
    }

    public static boolean removeEffect(View view) {
        if (!isSupportRenderEffect()) {
            return false;
        }
        if (!prepareViewSetMethod()) {
            sSupportRenderEffect = false;
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSetRenderEffect, view, new Object[]{null});
            return true;
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            sSupportRenderEffect = false;
            return false;
        }
    }

    public static void iterativeBoxBlur(Bitmap bitmap, int i) {
        if (bitmap == null) {
            LLog.w("Blur", "bitmap is null");
            return;
        }
        if (i <= 0) {
            LLog.w("Blur", "radius <= 0");
            return;
        }
        try {
            TraceEvent.beginSection("image.BlurUtils.nativeIterativeBoxBlur");
            nativeIterativeBoxBlur(bitmap, 3, i);
            TraceEvent.endSection("image.BlurUtils.nativeIterativeBoxBlur");
        } catch (RuntimeException e) {
            LLog.w("Blur", e.getMessage());
        }
    }

    public static boolean createEffect(View view, float f) {
        if (!isSupportRenderEffect() || f <= 0.0f) {
            return false;
        }
        if (!prepareViewSetMethod()) {
            sSupportRenderEffect = false;
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSetRenderEffect, view, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sCreateBlurEffect, null, new Object[]{Float.valueOf(f), Float.valueOf(f), Shader.TileMode.CLAMP})});
            return true;
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createViewEffect failed ");
            sb.append(e.getMessage());
            LLog.e("BlurUtils", StringBuilderCache.release(sb));
            sSupportRenderEffect = false;
            return false;
        }
    }

    public static boolean createEffect(RenderNode renderNode, float f) {
        if (!isSupportRenderEffect() || f <= 0.0f) {
            return false;
        }
        if (!prepareRenderNodeSetMethod()) {
            sSupportRenderEffect = false;
            return false;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sSetNodeRenderEffect, renderNode, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sCreateBlurEffect, null, new Object[]{Float.valueOf(f), Float.valueOf(f), Shader.TileMode.CLAMP})});
            return true;
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNodeEffect failed ");
            sb.append(e.getMessage());
            LLog.e("BlurUtils", StringBuilderCache.release(sb));
            sSupportRenderEffect = false;
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap rs(android.content.Context r5, android.graphics.Bitmap r6, float r7) throws java.lang.Throwable {
        /*
            r4 = 0
            android.renderscript.RenderScript r3 = android.renderscript.RenderScript.create(r5)     // Catch: java.lang.Throwable -> L5b
            android.renderscript.RenderScript$RSMessageHandler r0 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            r3.setMessageHandler(r0)     // Catch: java.lang.Throwable -> L42
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L42
            r0 = 1
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createFromBitmap(r3, r6, r1, r0)     // Catch: java.lang.Throwable -> L42
            android.renderscript.Type r0 = r2.getType()     // Catch: java.lang.Throwable -> L3f
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createTyped(r3, r0)     // Catch: java.lang.Throwable -> L3f
            android.renderscript.Element r0 = android.renderscript.Element.U8_4(r3)     // Catch: java.lang.Throwable -> L3d
            android.renderscript.ScriptIntrinsicBlur r4 = android.renderscript.ScriptIntrinsicBlur.create(r3, r0)     // Catch: java.lang.Throwable -> L3d
            r4.setInput(r2)     // Catch: java.lang.Throwable -> L3d
            r4.setRadius(r7)     // Catch: java.lang.Throwable -> L3d
            r4.forEach(r1)     // Catch: java.lang.Throwable -> L3d
            r1.copyTo(r6)     // Catch: java.lang.Throwable -> L3d
            r3.destroy()
            r2.destroy()
            r1.destroy()
            r4.destroy()
            return r6
        L3d:
            r0 = move-exception
            goto L48
        L3f:
            r0 = move-exception
            r1 = r4
            goto L45
        L42:
            r0 = move-exception
            r2 = r4
            r1 = r4
        L45:
            r4 = r1
            if (r3 == 0) goto L4b
        L48:
            r3.destroy()
        L4b:
            if (r2 == 0) goto L50
            r2.destroy()
        L50:
            if (r1 == 0) goto L55
            r1.destroy()
        L55:
            if (r4 == 0) goto L5a
            r4.destroy()
        L5a:
            throw r0
        L5b:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.utils.BlurUtils.rs(android.content.Context, android.graphics.Bitmap, float):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap blur(Context context, Bitmap bitmap, int i, int i2, float f, int i3) throws Throwable {
        boolean z;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        float f2;
        if (i != 0 && i2 != 0) {
            if (i3 > 1) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue != 0) {
                int i4 = i2 / i3;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i / i3, i4, true);
                f2 = i4;
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmap;
                f2 = zBooleanValue;
            }
            try {
                f2 = f;
                rs(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, f2 == true ? 1.0f : 0.0f);
            } catch (RSRuntimeException unused) {
                iterativeBoxBlur(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (int) f2);
            }
            if (boolValueOf.booleanValue()) {
                int[] iArr = new int[i * i2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, i, i2, true), iArr, 0, i, 0, 0, i, i2);
                bitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
            }
            return bitmap;
        }
        return null;
    }
}
