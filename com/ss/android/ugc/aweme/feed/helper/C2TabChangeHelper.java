package com.ss.android.ugc.aweme.feed.helper;

import X.C1120920fAN;
import X.C569230MEc;
import X.InterfaceC1665400tKZ;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.generic.RootDrawable;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS48S2100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class C2TabChangeHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(SmartImageView smartImageView) {
        Drawable drawable;
        if (smartImageView != null) {
            drawable = smartImageView.getDrawable();
        } else {
            drawable = null;
        }
        if (drawable instanceof RootDrawable) {
            return C1120920fAN.LJ(smartImageView);
        }
        if (drawable == null || drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        return C1120920fAN.LIZ(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View LIZIZ(X.InterfaceC1665400tKZ r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.getCurrentItem()
            if (r2 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r4.getVideoItemParams()
            boolean r0 = X.C21629519e6.LJJJIL(r2)
            if (r0 != 0) goto L4d
            boolean r0 = X.C21629519e6.LJJIFFI(r2)
            if (r0 != 0) goto L4d
            X.1ISK r0 = X.C1ISK.LIZIZ
            X.0t9g r0 = r0.LJIILIIL()
            if (r0 == 0) goto L29
            boolean r0 = r0.LJ(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L29:
            boolean r0 = X.C098S.LIZIZ(r3)
            if (r0 != 0) goto L4d
            boolean r0 = X.C21629519e6.LJJJLZIJ(r2)
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r3 = r4.la1()
        L39:
            if (r3 != 0) goto L3f
        L3b:
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r3 = r4.la1()
        L3f:
            return r3
        L40:
            if (r1 == 0) goto L3b
            com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility r0 = r1.getFeedPlayerAbility()
            if (r0 == 0) goto L3b
            android.view.View r3 = r0.getVideoView()
            goto L39
        L4d:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r4.HK()
            if (r1 == 0) goto L3b
            com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r0 = r1.getFeedSlidesPhotosVM()
            if (r0 == 0) goto L6e
            X.0t8L r0 = r0.bh0()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView r0 = (com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView) r0
            if (r0 == 0) goto L6c
            android.view.View r3 = r0.getPinchOriginView()
            goto L39
        L6c:
            if (r1 == 0) goto L3b
        L6e:
            r1.getFeedFamiliarVM()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper.LIZIZ(X.0tKZ):android.view.View");
    }

    public static void LJ(C2AcViewModel c2AcViewModel, View view) {
        QLiveData<C569230MEc> qLiveData;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        Float fValueOf5;
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.o) != null) {
            Float fValueOf6 = null;
            if (view != null) {
                fValueOf6 = Float.valueOf(view.getScaleX());
                fValueOf = Float.valueOf(view.getScaleY());
                fValueOf2 = Float.valueOf(view.getTranslationX());
                fValueOf3 = Float.valueOf(view.getTranslationY());
                fValueOf4 = Float.valueOf(view.getPivotX());
                fValueOf5 = Float.valueOf(view.getPivotY());
            } else {
                fValueOf = null;
                fValueOf2 = null;
                fValueOf3 = null;
                fValueOf4 = null;
                fValueOf5 = null;
            }
            qLiveData.setValue(new C569230MEc(fValueOf6, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5));
        }
    }

    public static void LIZJ(final C2AcViewModel c2AcViewModel, final SmartImageView smartImageView, View view, final Function1 onGetBitMap) {
        QLiveData<ViewGroup.LayoutParams> qLiveData;
        ViewGroup.LayoutParams layoutParams;
        SurfaceView surfaceView;
        SurfaceHolder holder;
        Surface surface;
        Intrinsics.checkNotNullParameter(onGetBitMap, "onGetBitMap");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        if (view instanceof TextureView) {
            TextureView textureView = (TextureView) view;
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                onGetBitMap.invoke(textureView.getBitmap());
            } else {
                onGetBitMap.invoke(LIZ(smartImageView));
            }
            SystemClock.uptimeMillis();
            ThreadMethodProxy.currentThread().getName();
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view instanceof SurfaceView) {
            if (Build.VERSION.SDK_INT >= 24 && (holder = (surfaceView = (SurfaceView) view).getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (surfaceView.getWidth() / 2.0d), (int) (surfaceView.getHeight() / 2.0d), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ODG
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        QLiveData<ViewGroup.LayoutParams> qLiveData2;
                        ViewGroup.LayoutParams layoutParams3;
                        if (i == 0) {
                            onGetBitMap.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" SaveBimap cost surfaceView ");
                            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
                            sb.append("thread = ");
                            sb.append(ThreadMethodProxy.currentThread().getName());
                            StringBuilderCache.release(sb);
                            return;
                        }
                        C2AcViewModel c2AcViewModel2 = c2AcViewModel;
                        if (c2AcViewModel2 != null && (qLiveData2 = c2AcViewModel2.i) != null) {
                            SmartImageView smartImageView2 = smartImageView;
                            ViewGroup.LayoutParams layoutParams4 = null;
                            if (smartImageView2 != null) {
                                layoutParams3 = smartImageView2.getLayoutParams();
                            } else {
                                layoutParams3 = null;
                            }
                            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                                layoutParams4 = layoutParams3;
                            }
                            qLiveData2.setValue(layoutParams4);
                        }
                        onGetBitMap.invoke(C2TabChangeHelper.LIZ(smartImageView));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" on Save Bitmap Unsuccess ");
                        sb2.append(i);
                        StringBuilderCache.release(sb2);
                    }
                };
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "C2TabChangeHelper_onGetBitmapView");
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    Object[] objArr = {surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler};
                    if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(-623774881);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                PixelCopy.request(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
                return;
            }
            if (c2AcViewModel != null && (qLiveData = c2AcViewModel.i) != null) {
                if (smartImageView != null) {
                    layoutParams = smartImageView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    layoutParams2 = layoutParams;
                }
                qLiveData.setValue(layoutParams2);
            }
            onGetBitMap.invoke(LIZ(smartImageView));
            return;
        }
        if (view instanceof SmartImageView) {
            onGetBitMap.invoke(LIZ((SmartImageView) view));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" SaveBimap imageView cost ");
            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
            sb.append("thread = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            StringBuilderCache.release(sb);
            return;
        }
        if (c2AcViewModel != null) {
            QLiveData<ViewGroup.LayoutParams> qLiveData2 = c2AcViewModel.i;
            if (qLiveData2 != null) {
                qLiveData2.setValue(null);
            }
            QLiveData<Float> qLiveData3 = c2AcViewModel.j;
            if (qLiveData3 != null) {
                qLiveData3.setValue(null);
            }
        }
        onGetBitMap.invoke(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(boolean r10, com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r11, X.InterfaceC1665400tKZ r12, kotlin.jvm.functions.Function1 r13) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper.LIZLLL(boolean, com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel, X.0tKZ, kotlin.jvm.functions.Function1):void");
    }

    public static void LJFF(InterfaceC1665400tKZ interfaceC1665400tKZ, String enterType, C2AcViewModel c2AcViewModel, String str, boolean z) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        LIZLLL(z, c2AcViewModel, interfaceC1665400tKZ, new ALambdaS48S2100000_33(c2AcViewModel, enterType, str, 0));
    }
}
