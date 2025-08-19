package com.ss.android.ugc.closefriends.camera.shoot.beauty;

import X.C1771210w5E;
import X.C1771850w6G;
import X.C512680Jwt;
import Y.ACallableS422S0100000_35;
import Y.AConsumerS122S0100000_35;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraBeautyController;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentBeautyWidget implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final C1771210w5E b;
    public final Lazy c;
    public final List<Effect> d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZ(View btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        Disposable disposableSubscribe = Observable.fromCallable(new ACallableS422S0100000_35(this, 14)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(this, btn, 35), 28), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(638), 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.d.add(disposableSubscribe);
    }

    public final void LIZIZ(boolean z) {
        MomentCamera momentCamera;
        IMomentCameraBeautyController iMomentCameraBeautyControllerBeautyController;
        Observable<Unit> observableLIZIZ;
        Disposable disposableSubscribe;
        CloseFriendsCameraController closeFriendsCameraController = this.b.c;
        if (closeFriendsCameraController != null && (momentCamera = closeFriendsCameraController.a) != null && (iMomentCameraBeautyControllerBeautyController = momentCamera.beautyController()) != null) {
            if (((ArrayList) this.d).isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("switchToggle, ");
                sb.append(z);
                sb.append(", skip");
                C1771850w6G.LJII(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchToggle, ");
            sb2.append(z);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            if (z) {
                C1771850w6G.LJIIIZ("beauty module, prepare apply");
                CloseFriendsCameraController closeFriendsCameraController2 = this.b.c;
                if (closeFriendsCameraController2 != null && (observableLIZIZ = closeFriendsCameraController2.LIZIZ()) != null && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(this, iMomentCameraBeautyControllerBeautyController, 36), 28), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(640), 28))) != null) {
                    this.b.d.add(disposableSubscribe);
                    return;
                }
                return;
            }
            C1771850w6G.LJIIIZ("beauty module, clear");
            iMomentCameraBeautyControllerBeautyController.clearBeauty();
        }
    }

    public MomentBeautyWidget(LifecycleOwner lifecycleOwner, C1771210w5E shootComponent) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shootComponent, "shootComponent");
        this.a = lifecycleOwner;
        this.b = shootComponent;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(254));
        this.d = new ArrayList();
        shootComponent.e.observe(lifecycleOwner, new C512680Jwt(new ALambdaS919S0100000_35(this, 178)));
    }
}
