package com.bytedance.android.shopping.anchorv4.helper.shot;

import X.C0H3X;
import X.InterfaceC441840HEd;
import android.app.Activity;
import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ECScreenshotWatcher {
    public final Activity LIZ;
    public final InterfaceC441840HEd LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public long LJFF;

    public static void LIZIZ(ContentResolver contentResolver, C0H3X c0h3x) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c0h3x);
            return;
        }
        Object[] objArr = {c0h3x};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c0h3x);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1757172974);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c0h3x);
    }

    public ECScreenshotWatcher(Activity activity, InterfaceC441840HEd interfaceC441840HEd) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = interfaceC441840HEd;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(24));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 10));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 9));
        this.LJFF = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        r0 = r8.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r0 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        r0.onChange();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        r0 = r8.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r0 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        r0.LIZ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(long r9, java.lang.String r11) {
        /*
            r8 = this;
            kotlin.Lazy r0 = r8.LIZJ
            java.lang.Object r4 = r0.getValue()
            X.0HEX r4 = (X.C0HEX) r4
            long r2 = r8.LJFF
            r4.getClass()
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = 0
            if (r0 < 0) goto L93
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r9 = r9 * r0
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 > 0) goto L93
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r9
            r1 = 10000(0x2710, double:4.9407E-320)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L93
            if (r11 == 0) goto L93
            int r0 = r11.length()
            if (r0 == 0) goto L93
            java.util.Set<java.lang.String> r0 = r4.LIZ
            boolean r0 = r0.contains(r11)
            if (r0 != 0) goto L93
            java.util.Set<java.lang.String> r0 = r4.LIZ
            r0.add(r11)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r7 = r11.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String[] r3 = X.C0HEX.LIZIZ
            int r2 = r3.length
            r1 = 0
        L51:
            r6 = 0
            r4 = 2
            if (r1 >= r2) goto L60
            r0 = r3[r1]
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r5, r4, r6)
            if (r0 != 0) goto L7f
            int r1 = r1 + 1
            goto L51
        L60:
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isHuawei()
            if (r0 == 0) goto L93
            java.lang.String r0 = "/dcim/camera/"
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r5, r4, r6)
            if (r0 == 0) goto L93
            java.lang.String[] r3 = X.C0HEX.LIZJ
            int r2 = r3.length
            r1 = 0
        L72:
            if (r1 >= r2) goto L93
            r0 = r3[r1]
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r5, r4, r6)
            if (r0 != 0) goto L7f
            int r1 = r1 + 1
            goto L72
        L7f:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r1 >= r0) goto L8c
            X.0HEd r0 = r8.LIZIZ
            if (r0 == 0) goto L8c
            r0.onChange()
        L8c:
            X.0HEd r0 = r8.LIZIZ
            if (r0 == 0) goto L93
            r0.LIZ(r11)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.helper.shot.ECScreenshotWatcher.LIZJ(long, java.lang.String):void");
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C0H3X c0h3x) {
        if (c0h3x != null) {
            CallbackContextCarrier.captureAndSet(c0h3x);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c0h3x};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1187891935);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c0h3x);
    }
}
