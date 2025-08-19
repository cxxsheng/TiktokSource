package com.ss.android.ugc.aweme.base.utils;

import X.C044D;
import X.C1296690jjs;
import X.C1306520jzj;
import X.InterfaceC1296680jjr;
import X.InterfaceC2283461EJh;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DetailSlideBackHelper implements InterfaceC2283461EJh {
    public final Activity LIZ;
    public final boolean LIZIZ;
    public int LIZJ;
    public WeakReference<Activity> LIZLLL;
    public Activity LJ;
    public C1306520jzj LJFF;
    public final Lazy LJI;
    public InterfaceC1296680jjr LJII;
    public boolean LJIIIIZZ;

    public static final class Companion {
    }

    @Override // X.InterfaceC2283461EJh
    public final /* synthetic */ void LJI() {
    }

    public final C044D LJFF() {
        return (C044D) this.LJI.getValue();
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIIIIZZ = false;
        InterfaceC1296680jjr interfaceC1296680jjr = this.LJII;
        if (interfaceC1296680jjr != null) {
            ((C1296690jjs) interfaceC1296680jjr).LIZ(1);
        }
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIIIIZZ = false;
        InterfaceC1296680jjr interfaceC1296680jjr = this.LJII;
        if (interfaceC1296680jjr != null) {
            ((C1296690jjs) interfaceC1296680jjr).LIZ(2);
        }
        this.LIZ.finish();
        this.LIZ.overridePendingTransition(R.anim.__res_0x7f010257, R.anim.__res_0x7f010257);
    }

    public final View LJII(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (activity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current is ");
            sb.append(this.LIZ.getClass().getSimpleName());
            sb.append(", getPreviousView is null");
            CrashlyticsWrapper.log(4, "DetailSlideBackHelper", StringBuilderCache.release(sb));
            return null;
        }
        Window window = activity.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
            CrashlyticsWrapper.log(4, "DetailSlideBackHelper", "preDecorView !is ViewGroup");
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            CrashlyticsWrapper.log(4, "DetailSlideBackHelper", "preView == null");
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e0  */
    @Override // X.InterfaceC2283461EJh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r11) {
        /*
            r10 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.app.Activity r0 = r10.LIZ
            android.app.Activity r8 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r0)
            r4 = 1
            r3 = 0
            r5 = 4
            java.lang.String r2 = "DetailSlideBackHelper"
            if (r8 != 0) goto L3f
            X.0jzj r0 = r10.LJFF
            if (r0 == 0) goto L23
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto L23
            X.0jzj r0 = r10.LJFF
            if (r0 == 0) goto L23
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(r0, r3)
        L23:
            java.lang.String r0 = "checkPreviousActivity previousActivity == null"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r2, r0)
        L28:
            r10.LJIIIIZZ = r4
            X.0jjr r0 = r10.LJII
            if (r0 == 0) goto L33
            X.0jjs r0 = (X.C1296690jjs) r0
            r0.LIZ(r3)
        L33:
            boolean r0 = r10.LIZIZ
            if (r0 == 0) goto L3e
            X.044D r0 = r10.LJFF()
            r0.invalidate()
        L3e:
            return
        L3f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "previousActivity != firstInitPreviousActivity:"
            r1.append(r0)
            android.app.Activity r0 = r10.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            r0 = r0 ^ 1
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.utils.Logger.d(r2, r0)
            android.app.Activity r0 = r10.LIZ
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r0)
            android.view.View r9 = r10.LJII(r0)
            boolean r0 = com.ss.android.ugc.aweme.experiment.DetailSlideFixLeakAB.LIZ()
            r7 = 0
            if (r0 == 0) goto Ldd
            java.lang.ref.WeakReference<android.app.Activity> r0 = r10.LIZLLL
            if (r0 == 0) goto L81
            java.lang.Object r0 = r0.get()
        L73:
            if (r0 == 0) goto L81
            java.lang.Class r0 = r0.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r7 = r0.getSimpleName()
        L81:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r6 = " -> "
            r1.append(r6)
            java.lang.Class r0 = r8.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r2, r0)
            if (r9 != 0) goto Le0
            X.0jzj r0 = r10.LJFF
            if (r0 == 0) goto Lb6
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto Lb6
            X.0jzj r0 = r10.LJFF
            if (r0 == 0) goto Lb6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(r0, r3)
        Lb6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            r1.append(r6)
            java.lang.Class r0 = r8.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = " preView == null"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r2, r0)
            goto L28
        Ldd:
            android.app.Activity r0 = r10.LJ
            goto L73
        Le0:
            X.044D r0 = r10.LJFF()
            r0.setPreContentView(r9)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.utils.DetailSlideBackHelper.LIZJ(android.view.View):void");
    }

    public DetailSlideBackHelper(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = z;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 101));
    }

    @Override // X.InterfaceC2283461EJh
    public final void LIZLLL(float f, View panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        int i = this.LIZJ;
        if (i == 1 || i == 2) {
            LJFF().setTranslationX(LJ(f, this.LIZJ));
        }
        if (this.LJII != null) {
            LJFF();
        }
    }

    public final float LJ(float f, int i) {
        float width;
        float width2;
        if (i != 1) {
            if (i != 2) {
                return -1.0f;
            }
            width = (f - 1) * LJFF().getWidth();
            width2 = 0.25f;
        } else {
            width = f - 1;
            width2 = LJFF().getWidth();
        }
        return width * width2;
    }
}
