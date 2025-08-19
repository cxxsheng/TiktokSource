package com.ss.android.ugc.aweme.c2feed.helper;

import X.C1BHR;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class SurfaceSlidesAnimModelProvider implements C1BHR {
    public final Context LIZ;
    public final View LIZIZ;
    public final InterfaceC1684230tow LIZJ;
    public final SurfaceView LIZLLL;
    public final boolean LJ;
    public Rect LJFF;
    public final Matrix LJI;
    public final int[] LJII;

    @Override // X.C1BHR
    public final void LJI() {
    }

    @Override // X.C1BHR
    public final View LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.C1BHR
    public final boolean LIZ() {
        return this.LIZIZ.isAttachedToWindow();
    }

    @Override // X.C1BHR
    public final boolean LIZIZ() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    @Override // X.C1BHR
    public final Rect LJ() {
        Rect rect = this.LJFF;
        if (rect == null) {
            Intrinsics.throwUninitializedPropertyAccessException("staggerCardRect");
            return null;
        }
        return rect;
    }

    @Override // X.C1BHR
    public final Activity getActivity() {
        Context context = this.LIZ;
        if (context == null) {
            context = this.LIZIZ.getContext();
        }
        return ECHybridExtensionsKt.findActivity(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BHR
    public final Bitmap LJFF() throws InterruptedException {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        float radius;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZJ;
        if (interfaceC1684230tow != null) {
            interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ();
        } else {
            interfaceC1684120tolLIZJ = null;
        }
        if (interfaceC1684120tolLIZJ != null) {
            try {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                interfaceC1684120tolLIZJ.LIZLLL(new ALambdaS482S0200000_9(objectRef, (Ref.ObjectRef<Bitmap>) countDownLatch, (CountDownLatch) 12));
                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
                Bitmap bitmap = (Bitmap) objectRef.element;
                if (bitmap == null) {
                    return null;
                }
                int height = bitmap.getHeight() - this.LIZIZ.getHeight();
                int width = bitmap.getWidth() - this.LIZIZ.getWidth();
                if (height > 0 || width > 0) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, width / 2, height / 2, this.LIZIZ.getWidth(), this.LIZIZ.getHeight());
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                return bitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.h.sur8", "getCardBitmap", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("InnerAnimStore", "getCardBitmap fail", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.LIZIZ.getWidth(), this.LIZIZ.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        if (this.LJ) {
            Outline outline = new Outline();
            this.LIZIZ.getOutlineProvider().getOutline(this.LIZIZ, outline);
            if (Build.VERSION.SDK_INT >= 24) {
                radius = outline.getRadius();
            } else {
                radius = 0.0f;
            }
            if (radius > 0.0f) {
                Path path = new Path();
                path.addRoundRect(0.0f, 0.0f, this.LIZIZ.getWidth(), this.LIZIZ.getHeight(), radius, radius, Path.Direction.CW);
                canvas.clipPath(path);
            }
        }
        this.LIZIZ.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016e  */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, android.graphics.Bitmap, java.lang.Object] */
    @Override // X.C1BHR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap LIZJ() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.SurfaceSlidesAnimModelProvider.LIZJ():android.graphics.Bitmap");
    }

    public /* synthetic */ SurfaceSlidesAnimModelProvider(FragmentActivity fragmentActivity, View view, SurfaceView surfaceView, int i) {
        this(fragmentActivity, view, null, (i & 8) != 0 ? null : surfaceView, false);
    }

    public SurfaceSlidesAnimModelProvider(Context context, View view, InterfaceC1684230tow interfaceC1684230tow, SurfaceView surfaceView, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = context;
        this.LIZIZ = view;
        this.LIZJ = interfaceC1684230tow;
        this.LIZLLL = surfaceView;
        this.LJ = z;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int i = iArr[0];
        this.LJFF = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        if (surfaceView != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.LJI = surfaceView.getAnimationMatrix();
            }
            int[] iArr2 = new int[2];
            this.LJII = iArr2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(surfaceView, iArr2);
        }
    }
}
