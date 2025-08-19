package com.bytedance.timonbase.scene.silenceimpl;

import X.C1243720iMR;
import X.InterfaceC832510WeU;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMMetric;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.timonbase.utils.WindowManagerGlobalUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class WindowManagerGlobalInfiltrator {
    public static final WindowManagerGlobalInfiltrator LIZJ = new WindowManagerGlobalInfiltrator();
    public static final String LIZ = WindowManagerGlobalInfiltrator.class.getSimpleName();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZ() {
        if (!LIZIZ.compareAndSet(false, true)) {
            return;
        }
        TMMetric.LJFF(0, "");
        if (TMEnv.LJIJJ) {
            if (((Boolean) WindowManagerGlobalUtil.LIZ.getValue()).booleanValue()) {
                WindowManagerGlobalUtil.LIZIZ.add(new InterfaceC832510WeU() { // from class: X.0Wf0
                    @Override // X.InterfaceC832510WeU
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC832510WeU
                    public final void LIZIZ(View view) throws SecurityException, IllegalArgumentException {
                        C832840Wf1.LJ.getClass();
                        C832840Wf1.LIZ(view);
                    }
                });
                return;
            } else {
                boolean z = ScenesDetector.LIZ;
                ScenesDetector.LJ(-2, "infiltrate: WindowManagerGlobalUtil init failed");
                return;
            }
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            Field mViewsField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mViews");
            Intrinsics.checkExpressionValueIsNotNull(mViewsField, "mViewsField");
            mViewsField.setAccessible(true);
            Object objInvoke = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Object obj = mViewsField.get(objInvoke);
            if (obj != null) {
                mViewsField.set(objInvoke, new AdHocListForInfiltration((ArrayList) obj));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<android.view.View>");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.silenceimpl.WindowManagerGlobalInfiltrator", "infiltrate", "java/lang/Exception", ProfileManager.VERSION);
            String TAG = LIZ;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            C1243720iMR.LIZLLL(TAG, e.getMessage(), e.getCause());
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS851S0100000_20(e, 229));
            boolean z2 = ScenesDetector.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infiltrate:");
            sb.append(e.getMessage());
            ScenesDetector.LJ(-2, StringBuilderCache.release(sb));
        }
    }
}
