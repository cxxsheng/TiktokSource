package com.ss.android.ugc.aweme.shortvideo.scan.qrcode;

import X.C0R17;
import X.C0RLO;
import X.C0RLT;
import X.C0RLU;
import X.C0RN7;
import X.C1373670lk2;
import X.C679090Qdc;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC698560RLn;
import Y.ACListenerS17S0300000_16;
import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.ScanQRIntermediateScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.SearchVisionMemoryOptQrCodeBitmapCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class ScanQRIntermediateScene extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final ArrayList<Animator> b;
    public final ArrayList<View> c;
    public View d;
    public FrameLayout e;
    public ImageView f;
    public TextView g;
    public LinearLayout h;
    public View i;
    public C0RLO j;
    public Button k;
    public volatile ArrayList<QRCodeItem> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12522m;
    public Bitmap n;
    public boolean o;
    public Pair<Integer, Integer> p;
    public final Lazy q;
    public final Lazy r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f12523t;
    public final Lazy u;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final synchronized ArrayList<QRCodeItem> LLJLLIL() {
        return this.l;
    }

    public final int LLJJIJIL() {
        return ((Number) this.r.getValue()).intValue();
    }

    public final int LLJJJ() {
        return ((Number) this.q.getValue()).intValue();
    }

    public final InterfaceC698560RLn LLJJJIL() {
        return (InterfaceC698560RLn) this.f12522m.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanQRIntermediateScene.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanQRIntermediateScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.n = null;
        this.c.clear();
        Iterator<Animator> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        LLJJL(new ArrayList<>());
    }

    public static void LLJLIL(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public final synchronized void LLJJL(ArrayList<QRCodeItem> qrcodeItems) {
        Intrinsics.checkNotNullParameter(qrcodeItems, "qrcodeItems");
        this.l.clear();
        Iterator<QRCodeItem> it = qrcodeItems.iterator();
        while (it.hasNext()) {
            this.l.add(it.next().clone());
        }
    }

    public ScanQRIntermediateScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.l = new ArrayList<>();
        this.f12522m = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(575));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 600));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 599));
        this.s = C680170QfM.LIZ(diContainer, C0R17.class);
        this.f12523t = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 601));
    }

    public final void LLL(QRCodeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.c.clear();
        if (this.n != null) {
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                imageView2.setImageBitmap(this.n);
            }
        }
        LLJZIJLIL(item, null, new C0RLT() { // from class: X.03ck
            @Override // X.C0RLT
            public final void LIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.getClass();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(400L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.start();
            }
        });
        if (!this.o) {
            LinearLayout linearLayout = this.h;
            if (linearLayout != null) {
                linearLayout.setVisibility(4);
            }
            View view = this.d;
            if (view != null) {
                view.setVisibility(4);
            }
        }
        Button button = this.k;
        if (button != null) {
            button.setVisibility(4);
        }
        C0RLO c0rlo = this.j;
        if (c0rlo != null) {
            c0rlo.hideLoading();
        }
        C0RLO c0rlo2 = this.j;
        if (c0rlo2 != null) {
            c0rlo2.SK(item, this.o, ScanMobHelper.LIZIZ(), ScanMobHelper.LIZJ(), true);
        }
        ScanMobHelper.LJIILJJIL(this.c.size(), ScanMobHelper.LIZIZ(), ScanMobHelper.LIZJ(), "auto");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0RLU.LIZ().config();
        this.p = C0RN7.LIZ.LJIJJLI();
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.voq);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bye);
        this.k = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vop);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vos);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.az0);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vor);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ppj);
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: X.0RLQ
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        Button button = this.k;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS53S0100000_16(this, 108));
        }
    }

    public final PointF LLJJIJIIJIL(Bitmap bitmap, Pair<Float, Float> pair) {
        PointF pointF = new PointF();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = width;
        float fLLJJJ = LLJJJ() / f;
        float f2 = height;
        float fLLJJIJIL = LLJJIJIL() / f2;
        if (fLLJJJ == 1.0f && fLLJJIJIL == 1.0f) {
            pointF.x = pair.getFirst().floatValue() * LLJJJ();
            pointF.y = pair.getSecond().floatValue() * LLJJIJIL();
            return pointF;
        }
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fLLJJJ, fLLJJIJIL);
        if (((Boolean) SearchVisionMemoryOptQrCodeBitmapCache.LIZ.getValue()).booleanValue()) {
            float f3 = f * fCoerceAtMost;
            float f4 = f2 * fCoerceAtMost;
            float fFloatValue = pair.getFirst().floatValue() * f3;
            float fFloatValue2 = pair.getSecond().floatValue() * f4;
            float fLLJJJ2 = LLJJJ() - f3;
            float f5 = 2;
            pointF.x = fFloatValue + (fLLJJJ2 / f5);
            pointF.y = fFloatValue2 + ((LLJJIJIL() - f4) / f5);
            return pointF;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fCoerceAtMost, fCoerceAtMost);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true), "createBitmap(...)");
        float width2 = r6.getWidth() * pair.getFirst().floatValue();
        float height2 = r6.getHeight() * pair.getSecond().floatValue();
        pointF.x = width2 + ((LLJJJ() - r6.getWidth()) / 2);
        pointF.y = height2 + ((LLJJIJIL() - r6.getHeight()) / 2);
        return pointF;
    }

    public static void LLJLLL(final ScanQRIntermediateScene scanQRIntermediateScene, final ArrayList qrcodeItems) {
        Integer numValueOf;
        scanQRIntermediateScene.getClass();
        Intrinsics.checkNotNullParameter(qrcodeItems, "qrcodeItems");
        InterfaceC698560RLn interfaceC698560RLnLLJJJIL = scanQRIntermediateScene.LLJJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMultiGreenDot: start: qrcodeItems= ");
        sb.append(qrcodeItems);
        sb.append(' ');
        sb.append(qrcodeItems.hashCode());
        interfaceC698560RLnLLJJJIL.d("ScanQRIntermediateScene", StringBuilderCache.release(sb));
        ((C0R17) scanQRIntermediateScene.s.getValue(scanQRIntermediateScene, v[0])).Nh("qrIntermediate");
        try {
            Vibrator vibrator = (Vibrator) scanQRIntermediateScene.u.getValue();
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.qr.sca55", "vib", "java/lang/Throwable", ProfileManager.VERSION);
        }
        scanQRIntermediateScene.c.clear();
        Integer numValueOf2 = null;
        if (scanQRIntermediateScene.n == null) {
            scanQRIntermediateScene.n = ((QRCodeItem) qrcodeItems.get(0)).getCurrentPreViewFrame();
            InterfaceC698560RLn interfaceC698560RLnLLJJJIL2 = scanQRIntermediateScene.LLJJJIL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showMultiGreenDot: bitmap1: ");
            Bitmap bitmap = scanQRIntermediateScene.n;
            if (bitmap != null) {
                numValueOf = Integer.valueOf(bitmap.getByteCount());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            interfaceC698560RLnLLJJJIL2.d("ScanQRIntermediateScene", StringBuilderCache.release(sb2));
        }
        InterfaceC698560RLn interfaceC698560RLnLLJJJIL3 = scanQRIntermediateScene.LLJJJIL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("showMultiGreenDot: bitmap2: ");
        Bitmap bitmap2 = scanQRIntermediateScene.n;
        if (bitmap2 != null) {
            numValueOf2 = Integer.valueOf(bitmap2.getByteCount());
        }
        sb3.append(numValueOf2);
        interfaceC698560RLnLLJJJIL3.d("ScanQRIntermediateScene", StringBuilderCache.release(sb3));
        if (scanQRIntermediateScene.n != null) {
            View view = scanQRIntermediateScene.i;
            if (view != null) {
                view.setVisibility(0);
            }
            ImageView imageView = scanQRIntermediateScene.f;
            if (imageView != null) {
                imageView.setImageBitmap(scanQRIntermediateScene.n);
            }
            View view2 = scanQRIntermediateScene.d;
            if (view2 != null) {
                view2.setVisibility(0);
                Button button = scanQRIntermediateScene.k;
                if (button != null) {
                    button.setVisibility(0);
                }
                LLJLIL(view2);
                TextView textView = scanQRIntermediateScene.g;
                if (textView != null) {
                    textView.setVisibility(0);
                    LLJLIL(textView);
                }
                Button button2 = scanQRIntermediateScene.k;
                if (button2 != null) {
                    LLJLIL(button2);
                }
            }
        }
        scanQRIntermediateScene.LLJJJIL().d("ScanQRIntermediateScene", "showMultiGreenDot: point start");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScanQRIntermediateScene_showMultiGreenDot");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0RLM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC698560RLn interfaceC698560RLnLLJJJIL4 = this.a.LLJJJIL();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("showMultiGreenDot: point1: ");
                sb4.append(qrcodeItems);
                interfaceC698560RLnLLJJJIL4.d("ScanQRIntermediateScene", StringBuilderCache.release(sb4));
                ArrayList<QRCodeItem> arrayList = qrcodeItems;
                final ScanQRIntermediateScene scanQRIntermediateScene2 = this.a;
                Iterator<QRCodeItem> it = arrayList.iterator();
                while (it.hasNext()) {
                    QRCodeItem next = it.next();
                    if (next.getCurrentPreViewFrame() == null) {
                        next.setCurrentPreViewFrame(scanQRIntermediateScene2.n);
                    }
                    scanQRIntermediateScene2.LLJZIJLIL(next, new ACListenerS17S0300000_16(next, arrayList, scanQRIntermediateScene2, 16), new C0RLT() { // from class: X.03cf
                        @Override // X.C0RLT
                        public final void LIZ(View view3) {
                            Intrinsics.checkNotNullParameter(view3, "view");
                            scanQRIntermediateScene2.getClass();
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleX", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(250L);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "scaleY", 0.0f, 1.0f);
                            objectAnimatorOfFloat2.setDuration(250L);
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat3.setDuration(250L);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.75f, 1.0f);
                            objectAnimatorOfFloat4.setDuration(700L);
                            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.75f, 1.0f);
                            objectAnimatorOfFloat5.setDuration(700L);
                            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.75f);
                            objectAnimatorOfFloat6.setDuration(350L);
                            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.75f);
                            objectAnimatorOfFloat7.setDuration(350L);
                            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view3, "scaleX", 0.75f, 1.0f);
                            objectAnimatorOfFloat8.setDuration(350L);
                            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view3, "scaleY", 0.75f, 1.0f);
                            objectAnimatorOfFloat9.setDuration(350L);
                            final AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                            final AnimatorSet animatorSet3 = new AnimatorSet();
                            animatorSet3.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                            final AnimatorSet animatorSet4 = new AnimatorSet();
                            animatorSet4.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                            final AnimatorSet animatorSet5 = new AnimatorSet();
                            animatorSet5.playTogether(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                            final AnimatorSet animatorSet6 = new AnimatorSet();
                            animatorSet6.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.03cZ
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "ScanQRIntermediateScene$createBreatheAnimOpt$$inlined$addListener$default$1_onAnimationEnd");
                                    final AnimatorSet animatorSet7 = animatorSet3;
                                    transmitHandler2.postDelayed(new Runnable() { // from class: X.03ca
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            animatorSet7.start();
                                        }
                                    }, 40L);
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.03cb
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "ScanQRIntermediateScene$createBreatheAnimOpt$$inlined$addListener$default$2_onAnimationEnd");
                                    final AnimatorSet animatorSet7 = animatorSet4;
                                    transmitHandler2.postDelayed(new Runnable() { // from class: X.03cc
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            animatorSet7.start();
                                        }
                                    }, 2000L);
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.03cd
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "ScanQRIntermediateScene$createBreatheAnimOpt$$inlined$addListener$default$3_onAnimationEnd");
                                    final AnimatorSet animatorSet7 = animatorSet5;
                                    transmitHandler2.postDelayed(new Runnable() { // from class: X.03ce
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            animatorSet7.start();
                                        }
                                    }, 40L);
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.03cg
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "ScanQRIntermediateScene$createBreatheAnimOpt$$inlined$addListener$default$4_onAnimationEnd");
                                    final AnimatorSet animatorSet7 = animatorSet6;
                                    transmitHandler2.postDelayed(new Runnable() { // from class: X.03cj
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            animatorSet7.start();
                                        }
                                    }, 40L);
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(animatorSet6, new Animator.AnimatorListener() { // from class: X.03ch
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "ScanQRIntermediateScene$createBreatheAnimOpt$$inlined$addListener$default$5_onAnimationEnd");
                                    final AnimatorSet animatorSet7 = animatorSet2;
                                    transmitHandler2.postDelayed(new Runnable() { // from class: X.03ci
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            animatorSet7.start();
                                        }
                                    }, 2000L);
                                }
                            });
                            AnimatorSet animatorSet7 = new AnimatorSet();
                            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 1.0f);
                            objectAnimatorOfFloat10.setDuration(350L);
                            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 1.0f);
                            objectAnimatorOfFloat11.setDuration(350L);
                            AnimatorSet animatorSet8 = new AnimatorSet();
                            animatorSet8.playTogether(objectAnimatorOfFloat10, objectAnimatorOfFloat11);
                            animatorSet7.playSequentially(animatorSet, animatorSet8, animatorSet2);
                            animatorSet7.start();
                        }
                    });
                }
                this.a.LLJJJIL().d("ScanQRIntermediateScene", "showMultiGreenDot: point end");
            }
        }, 200L);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d20ce, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJZIJLIL(QRCodeItem item, View.OnClickListener onClickListener, C0RLT c0rlt) {
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC698560RLn interfaceC698560RLnLLJJJIL = LLJJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMultiGreenDot: item: ");
        sb.append(item);
        interfaceC698560RLnLLJJJIL.d("ScanQRIntermediateScene", StringBuilderCache.release(sb));
        Pair<Float, Float> centerLocationPercent = item.getCenterLocationPercent();
        if (centerLocationPercent != null) {
            ImageView imageView = new ImageView(getSceneContext());
            imageView.setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(UiSizeChangeExtKt.dp(36, getSceneContext()), UiSizeChangeExtKt.dp(36, getSceneContext())));
            imageView.setPadding(4, 4, 4, 4);
            imageView.setImageResource(R.drawable.__res_0x7f0817b7);
            this.c.add(imageView);
            PointF pointF = new PointF();
            if (this.p != null) {
                if (this.o) {
                    Bitmap bitmap = this.n;
                    if (bitmap != null) {
                        pointF = LLJJIJIIJIL(bitmap, centerLocationPercent);
                    }
                } else {
                    Bitmap bitmap2 = this.n;
                    if (bitmap2 != null) {
                        pointF = LLJJIJIIJIL(bitmap2, centerLocationPercent);
                    } else {
                        pointF.x = centerLocationPercent.getFirst().floatValue() * ScreenUtils.getScreenWidth(getSceneContext());
                        pointF.y = centerLocationPercent.getSecond().floatValue() * ScreenUtils.getScreenHeight(getSceneContext());
                    }
                }
            }
            if (!Float.isNaN(pointF.x) || !Float.isNaN(pointF.y)) {
                C679090Qdc.LIZJ(imageView, Integer.valueOf(((int) pointF.x) - UiSizeChangeExtKt.dp(22, getSceneContext())), Integer.valueOf(((int) pointF.y) - UiSizeChangeExtKt.dp(22, getSceneContext())), 0, 0);
                FrameLayout frameLayout = this.e;
                if (frameLayout != null) {
                    frameLayout.addView(imageView);
                }
                if (c0rlt != null) {
                    c0rlt.LIZ(imageView);
                }
                C1373670lk2.LJ(imageView, 300, new ALambdaS541S0200000_16(onClickListener, imageView, 64));
            }
        }
    }
}
