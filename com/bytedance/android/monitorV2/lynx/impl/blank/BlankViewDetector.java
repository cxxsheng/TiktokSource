package com.bytedance.android.monitorV2.lynx.impl.blank;

import X.C2231761CGl;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import java.lang.reflect.Field;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class BlankViewDetector {
    public static final BlankViewDetector LIZ = new BlankViewDetector();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BlankViewDetector$xVideoPro$2) new Function0<Class<?>>() { // from class: com.bytedance.android.monitorV2.lynx.impl.blank.BlankViewDetector$xVideoPro$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Class<?> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.xelement.video.pro.LynxVideoUI");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.im.bla.BlankViewDetector$xVideoPro$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Class) objCreateFailure;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((BlankViewDetector$xAlphaVideo$2) new Function0<Class<?>>() { // from class: com.bytedance.android.monitorV2.lynx.impl.blank.BlankViewDetector$xAlphaVideo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Class<?> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.im.bla.BlankViewDetector$xAlphaVideo$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (Class) objCreateFailure;
        }
    });

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zdO] */
    public static int LIZ(final Drawable drawable) {
        boolean z;
        if (drawable == null) {
            return 0;
        }
        C2231761CGl c2231761CGl = new C2231761CGl();
        ?? r0 = new Object() { // from class: X.0zdO
            public final void LIZ(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                drawable.draw(canvas);
            }
        };
        synchronized (c2231761CGl) {
            r0.LIZ(c2231761CGl);
            z = c2231761CGl.LIZ;
            c2231761CGl.LIZ = false;
        }
        return (!z ? 1 : 0) ^ 1;
    }

    public static Rect LJ(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZJ(LynxBaseUI lynxBaseUI) throws NoSuchFieldException, SecurityException {
        boolean zIsEmpty;
        Class cls = (Class) LIZIZ.getValue();
        if (cls != null && cls.isAssignableFrom(lynxBaseUI.getClass())) {
            Field declaredField = lynxBaseUI.getClass().getDeclaredField("mSrc");
            declaredField.setAccessible(true);
            zIsEmpty = TextUtils.isEmpty((String) declaredField.get(lynxBaseUI));
        } else {
            Class cls2 = (Class) LIZJ.getValue();
            if (cls2 != null && cls2.isAssignableFrom(lynxBaseUI.getClass())) {
                Field declaredField2 = lynxBaseUI.getClass().getDeclaredField("mResourceURL");
                declaredField2.setAccessible(true);
                zIsEmpty = TextUtils.isEmpty((String) declaredField2.get(lynxBaseUI));
            } else {
                return 0;
            }
        }
        return !zIsEmpty;
    }

    public static void LIZLLL(View view, Rect rect, Set set, Function2 function2) {
        if (view.getVisibility() == 0 && !set.contains(view)) {
            set.add(view);
            if (view instanceof LynxView) {
                Rect rectLJ = LJ(view);
                if (Rect.intersects(rect, rectLJ) || rect.contains(rectLJ)) {
                    function2.invoke(view, rectLJ);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    Intrinsics.checkNotNullExpressionValue(childAt, "view.getChildAt(i)");
                    LIZLLL(childAt, rect, set, function2);
                }
            }
            Object parent = view.getParent();
            if (parent instanceof ViewGroup) {
                LIZLLL((View) parent, rect, set, function2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0255  */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0zdP] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C20318914Vs r19, com.lynx.tasm.behavior.ui.LynxBaseUI r20, int r21, int r22, int r23, int r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.lynx.impl.blank.BlankViewDetector.LIZIZ(X.14Vs, com.lynx.tasm.behavior.ui.LynxBaseUI, int, int, int, int, int, int):void");
    }
}
