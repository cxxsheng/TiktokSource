package com.ss.android.ugc.closefriends.camera.shoot;

import X.C1770760w4V;
import X.C1771210w5E;
import X.C1771850w6G;
import X.C423120Gbj;
import Y.AActionS595S0100000_35;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;
import com.ss.android.ugc.closefriends.recorder.MomentCamera;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class CloseFriendsCameraLifeManager implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final C1771210w5E b;
    public final CloseFriendsCameraController c;
    public final MomentPublishViewModel d;
    public final boolean e;
    public final boolean f;
    public final Function0<Boolean> g;
    public int h;
    public MomentCameraStageViewModel i;
    public Disposable j;
    public boolean k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (LIZJ()) {
            C1771850w6G.LJII("CloseFriendsCameraLifeManager onPause -> closeCameraAndLoadFrame");
            LIZIZ();
        } else {
            C1771850w6G.LJII("CloseFriendsCameraLifeManager onPause -> closeCamera");
            this.c.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        MomentCamera momentCamera = this.c.a;
        if (momentCamera != null && momentCamera.isCameraClosed()) {
            return;
        }
        C1771850w6G.LJII("CloseFriendsCameraLifeManager onStop -> closeCamera");
        this.c.LIZ();
        this.k = true;
    }

    public final boolean LIZJ() {
        MomentPageStage momentPageStage;
        MomentCameraStageViewModel momentCameraStageViewModel = this.i;
        MomentPageStage momentPageStage2 = null;
        if (momentCameraStageViewModel != null) {
            momentPageStage = momentCameraStageViewModel.b;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage != MomentPageStage.SHOOT) {
            if (momentCameraStageViewModel != null) {
                momentPageStage2 = momentCameraStageViewModel.b;
            }
            if (momentPageStage2 != MomentPageStage.RECORDING) {
                return false;
            }
        }
        if (!this.g.invoke().booleanValue() && this.e) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsCameraLifeManager onDestroy ");
        sb.append(this.a.getLifecycle().getCurrentState());
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
        this.a.getLifecycle().removeObserver(this);
        long jLJIIIIZZ = new C1770760w4V().LJIIIIZZ();
        if (jLJIIIIZZ <= 0) {
            CloseFriendsCameraController closeFriendsCameraController = this.c;
            closeFriendsCameraController.getClass();
            C1771850w6G.LJII("destroy camera");
            MomentCamera momentCamera = closeFriendsCameraController.a;
            if (momentCamera != null) {
                momentCamera.destroy();
            }
            closeFriendsCameraController.d.clear();
            C1771850w6G.LJII("recycleHolderFrameBitmap");
            closeFriendsCameraController.LJI(null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(jLJIIIIZZ, this, null), 2, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        int i = this.h + 1;
        this.h = i;
        if ((i > 1 || this.k) && LIZJ()) {
            C1771850w6G.LJII("CloseFriendsCameraLifeManager onResume -> auto open");
            CloseFriendsCameraController.LJIIIZ(this.c, 0L, 4);
            ALambdaS919S0100000_35 aLambdaS919S0100000_35 = new ALambdaS919S0100000_35(this, 172);
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            this.j = null;
            this.c.LJ(false, false, new ALambdaS888S0100000_4((Function1) aLambdaS919S0100000_35, 794));
        } else {
            C1771850w6G.LJII("CloseFriendsCameraLifeManager onResume -> disposeLoadFrame");
            Disposable disposable2 = this.j;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.j = null;
        }
        this.k = false;
    }

    public final void LIZIZ() {
        if (this.c.LIZJ() && new C1770760w4V().LJIILJJIL()) {
            final CloseFriendsCameraController closeFriendsCameraController = this.c;
            long jLJIIL = new C1770760w4V().LJIIL();
            closeFriendsCameraController.getClass();
            Observable observableTimeout = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController$shotScreenWithTimeout$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Result<Bitmap>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    closeFriendsCameraController.LJII(new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 1037));
                }
            }).timeout(jLJIIL, TimeUnit.MILLISECONDS);
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("shot screen failed"));
            Result.m1866constructorimpl(objCreateFailure);
            Observable observableOnErrorReturnItem = observableTimeout.onErrorReturnItem(Result.m1865boximpl(objCreateFailure));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturnItem, "onErrorReturnItem(...)");
            this.j = observableOnErrorReturnItem.observeOn(Schedulers.io()).doOnNext(new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(71), 25)).observeOn(AndroidSchedulers.mainThread()).doOnDispose(new AActionS595S0100000_35(this, 2)).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 170), 25), new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 171), 25));
            return;
        }
        this.c.LIZ();
    }

    public final void LIZ(MomentCameraStageViewModel momentCameraStageViewModel) {
        C1771850w6G.LJII("CloseFriendsCameraLifeManager bind");
        this.i = momentCameraStageViewModel;
        this.a.getLifecycle().addObserver(this);
        if (momentCameraStageViewModel != null) {
            momentCameraStageViewModel.Yk1(this.a, new ALambdaS919S0100000_35(this, 169));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraLifeManager$onDestroy$1", f = "CloseFriendsCameraLifeManager.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraLifeManager$onDestroy$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $delayMills;
        public int label;
        public final /* synthetic */ CloseFriendsCameraLifeManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, CloseFriendsCameraLifeManager closeFriendsCameraLifeManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delayMills = j;
            this.this$0 = closeFriendsCameraLifeManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delayMills, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayMills;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CloseFriendsCameraController closeFriendsCameraController = this.this$0.c;
            closeFriendsCameraController.getClass();
            C1771850w6G.LJII("destroy camera");
            MomentCamera momentCamera = closeFriendsCameraController.a;
            if (momentCamera != null) {
                momentCamera.destroy();
            }
            closeFriendsCameraController.d.clear();
            C1771850w6G.LJII("recycleHolderFrameBitmap");
            closeFriendsCameraController.LJI(null);
            return Unit.INSTANCE;
        }
    }

    public CloseFriendsCameraLifeManager(Context context, LifecycleOwner lifecycleOwner, C1771210w5E c1771210w5E, CloseFriendsCameraController cameraController, MomentPublishViewModel momentPublishViewModel, boolean z, boolean z2, Function0<Boolean> isAutoLifeDisableBlock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(isAutoLifeDisableBlock, "isAutoLifeDisableBlock");
        this.a = lifecycleOwner;
        this.b = c1771210w5E;
        this.c = cameraController;
        this.d = momentPublishViewModel;
        this.e = z;
        this.f = z2;
        this.g = isAutoLifeDisableBlock;
    }
}
