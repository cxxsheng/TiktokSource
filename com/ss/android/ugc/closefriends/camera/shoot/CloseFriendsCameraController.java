package com.ss.android.ugc.closefriends.camera.shoot;

import X.C1770500w45;
import X.C1770730w4S;
import X.C1770760w4V;
import X.C1771850w6G;
import X.C1772870w7u;
import Y.AFunctionS467S0100000_35;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.camera.MomentCameraEvent;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import com.ss.android.ugc.aweme.services.camera.MomentCameraSetting;
import com.ss.android.ugc.aweme.services.camera.MotionShootConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS68S0200100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CloseFriendsCameraController implements ByteXGenericLifecycleObserver {
    public MomentCamera a;
    public ImageView b;
    public Bitmap c;
    public final CompositeDisposable d = new CompositeDisposable();
    public Disposable e;
    public int f;
    public Pair<Integer, Integer> g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZ() {
        C1771850w6G.LJII("close camera, checkRunning");
        MomentCamera momentCamera = this.a;
        if (momentCamera != null) {
            momentCamera.closeCamera(false);
        }
    }

    public final boolean LIZJ() {
        MomentCamera momentCamera = this.a;
        if (momentCamera != null && momentCamera.isCameraRunning()) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        MomentCameraSetting momentCameraSetting;
        MomentCamera momentCamera = this.a;
        if (momentCamera != null && (momentCameraSetting = momentCamera.LJIILLIIL) != null) {
            return momentCameraSetting.isBack();
        }
        return true;
    }

    public CloseFriendsCameraController() {
        MomentCameraRatio momentCameraRatio = C1770730w4S.LIZ;
        Intrinsics.checkNotNullParameter(momentCameraRatio, "<this>");
        this.g = TuplesKt.to(360, Integer.valueOf(C1770730w4S.LIZ(momentCameraRatio)));
    }

    public final void LJIIIIZZ() {
        C1771850w6G.LJII("showFrameHolder");
        Bitmap bitmap = this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        } else {
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                imageView2.setImageResource(R.color.__res_0x7f060080);
            }
        }
        ImageView imageView3 = this.b;
        if (imageView3 != null) {
            C1772870w7u.LJIIL(imageView3);
        }
    }

    public final Observable<Unit> LIZIZ() {
        MomentCamera momentCamera = this.a;
        if (momentCamera == null) {
            Observable<Unit> observableError = Observable.error(new RuntimeException("camera not init"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        int cameraState = momentCamera.getCameraState();
        if (cameraState != 1 && cameraState != 2) {
            PublishSubject<MomentCameraEvent> publishSubject = momentCamera.LJIL;
            final AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(69);
            Observable map = publishSubject.filter(new Predicate(aFLambdaS393S0000000_35) { // from class: X.0w4X
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS393S0000000_35, "function");
                    this.a = aFLambdaS393S0000000_35;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).take(1L).map(new AFunctionS467S0100000_35(AFLambdaS393S0000000_35.get$arr$(70), 6));
            Intrinsics.checkNotNull(map);
            return map;
        }
        Observable<Unit> observableJust = Observable.just(Unit.INSTANCE);
        Intrinsics.checkNotNull(observableJust);
        return observableJust;
    }

    public final void LJI(Bitmap bitmap) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceLastFrame, null:");
        if (bitmap == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        ALambdaS560S0200000_35 aLambdaS560S0200000_35 = new ALambdaS560S0200000_35(this, bitmap, 60);
        if (this.b != null && !Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            ThreadExtensionKt.LIZLLL(0L, aLambdaS560S0200000_35);
        } else {
            aLambdaS560S0200000_35.invoke();
        }
    }

    public final void LJII(final Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MotionShootConfig motionShootConfig = new MotionShootConfig(0, 0, null);
        motionShootConfig.setWidth(this.g.getFirst().intValue());
        motionShootConfig.setHeight(this.g.getSecond().intValue());
        motionShootConfig.setShootCallback(new Function2<Bitmap, String, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController$shotScreenForHolder$shootConfig$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, String str) {
                boolean z;
                Bitmap bitmap2 = bitmap;
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("takePhoto for lastFrame finish, ");
                if (bitmap2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C1771850w6G.LJII(StringBuilderCache.release(sb));
                callback.invoke(bitmap2);
                return Unit.INSTANCE;
            }
        });
        MomentCamera momentCamera = this.a;
        if (momentCamera != null) {
            momentCamera.shotScreen(motionShootConfig);
        }
    }

    public final void LJ(boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        boolean z3;
        String str = C1770500w45.LIZ;
        C1770500w45.LJ = System.currentTimeMillis();
        MomentCamera momentCamera = this.a;
        if (momentCamera == null) {
            return;
        }
        if (z && LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open camera, lastFrame valid:");
        if (this.c != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        if (z2) {
            LJIIIZ(this, 0L, 4);
        }
        momentCamera.openCamera(z, function1);
    }

    public static void LJIIIZ(CloseFriendsCameraController closeFriendsCameraController, long j, int i) {
        boolean z;
        long j2;
        MomentCamera momentCamera;
        long jMax = j;
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            j2 = 500;
        } else {
            j2 = 0;
        }
        if ((i & 4) != 0) {
            jMax = 0;
        }
        closeFriendsCameraController.getClass();
        if (new C1770760w4V().LJIILL() && (momentCamera = closeFriendsCameraController.a) != null) {
            if (closeFriendsCameraController.c != null) {
                z2 = true;
            }
            if (z) {
                if (!z2) {
                    return;
                }
            } else {
                if (z2) {
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showHolderUntilNextFrame, imgMinDuration=");
                sb.append(j2);
                C1771850w6G.LJII(StringBuilderCache.release(sb));
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS68S0200100_35(closeFriendsCameraController, momentCamera, jMax, 1));
            }
            jMax = Math.max(jMax, j2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showHolderUntilNextFrame, imgMinDuration=");
            sb2.append(j2);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS68S0200100_35(closeFriendsCameraController, momentCamera, jMax, 1));
        }
    }
}
