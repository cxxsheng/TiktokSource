package com.ss.android.ugc.aweme.property.performance;

import X.C01AA;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.performance.brightness.BrightnessEnhance;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class BrightnessKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(800));

    public static final float LJ() {
        return ((Number) LIZ.getValue()).floatValue();
    }

    public static final int LJFF(Context context) {
        ContentResolver contentResolver;
        if (context == null) {
            contentResolver = null;
        } else {
            try {
                contentResolver = context.getContentResolver();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.pe.bri8", "gscrbri", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return Settings.System.getInt(contentResolver, "screen_brightness");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[PHI: r2
      0x008b: PHI (r2v4 X.12pm) = (r2v3 X.12pm), (r2v5 X.12pm), (r2v6 X.12pm) binds: [B:22:0x0067, B:24:0x0078, B:26:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(androidx.fragment.app.FragmentActivity r9) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = com.ss.android.ugc.aweme.property.performance.BrightnessEnhanceAB.LJI
            if (r0 == 0) goto Ldc
            float r0 = LJ()
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto Ldc
            float r0 = LJ()
            r8 = 1132396544(0x437f0000, float:255.0)
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 != 0) goto Ldb
            boolean r0 = com.ss.android.common.util.ToolUtils.isMiui()
            if (r0 == 0) goto L30
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 25
            if (r1 > r0) goto L30
            boolean r0 = com.bytedance.common.utility.android.BrightnessUtil.isAutoBrightness(r9)
            if (r0 == 0) goto L30
            return
        L30:
            int r2 = LJFF(r9)
            float r3 = (float) r2
            float r0 = LJ()
            float r7 = r3 / r0
            X.12pk r6 = X.C19918112pk.LIZIZ
            r6.getClass()
            r5 = 0
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto L8c
            r0 = 1063379426(0x3f61e1e2, float:0.88235295)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto L8c
            java.util.ArrayList<java.lang.Integer> r1 = X.C19918112pk.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L8c
            X.12po r2 = X.C19918512po.LIZIZ
            r2.getClass()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = X.C19918512po.LIZJ
            java.lang.Float r0 = java.lang.Float.valueOf(r7)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L8b
            X.12pp r2 = X.C19918612pp.LIZIZ
            r2.getClass()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = X.C19918612pp.LIZJ
            java.lang.Float r0 = java.lang.Float.valueOf(r7)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L8b
            X.12pn r2 = X.C19918412pn.LIZIZ
            r2.getClass()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = X.C19918412pn.LIZJ
            java.lang.Float r0 = java.lang.Float.valueOf(r7)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L8c
        L8b:
            r6 = r2
        L8c:
            int r0 = r6.LIZ()
            if (r0 != 0) goto L93
            return
        L93:
            float r1 = (float) r0
            float r1 = r1 / r8
            float r0 = LJ()
            float r1 = r1 * r0
            float r3 = r3 + r1
            float r0 = LJ()
            float r3 = r3 / r0
            android.view.Window r2 = r9.getWindow()
            android.view.Window r0 = r9.getWindow()
            android.view.WindowManager$LayoutParams r1 = r0.getAttributes()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto Lb7
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lb7
            r4 = r3
        Lb7:
            r1.screenBrightness = r4
            r2.setAttributes(r1)
            android.content.ContentResolver r4 = r9.getContentResolver()
            java.lang.String r0 = "screen_brightness"
            android.net.Uri r3 = android.provider.Settings.System.getUriFor(r0)
            X.0HJX r2 = new X.0HJX
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r1.<init>()
            java.lang.String r0 = "BrightnessKt_enhanceBrightness"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1
            r2.<init>(r9, r1)
            LIZJ(r4, r3, r2)
            return
        Ldb:
            return
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.property.performance.BrightnessKt.LIZLLL(androidx.fragment.app.FragmentActivity):void");
    }

    public static void LIZJ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        CallbackContextCarrier.captureAndSet(contentObserver);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1680634126);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, contentObserver);
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, int i, boolean z, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (!C01AA.LIZ && !z) {
            return;
        }
        if (fragmentActivity != null) {
            eventMapBuilder.appendParam("window_brightness", Float.valueOf(fragmentActivity.getWindow().getAttributes().screenBrightness));
        }
        for (Map.Entry entry : ((LinkedHashMap) BrightnessEnhance.LIZ(i, null).LIZ).entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
    }
}
