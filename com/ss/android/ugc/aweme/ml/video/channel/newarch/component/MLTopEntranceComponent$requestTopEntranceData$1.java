package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLTopEntranceResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLTopEntranceComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLTopEntranceComponent$requestTopEntranceData$1", f = "MLTopEntranceComponent.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MLTopEntranceComponent$requestTopEntranceData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MLTopEntranceComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLTopEntranceComponent$requestTopEntranceData$1(MLTopEntranceComponent mLTopEntranceComponent, Continuation<? super MLTopEntranceComponent$requestTopEntranceData$1> continuation) {
        super(2, continuation);
        this.this$0 = mLTopEntranceComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLTopEntranceComponent$requestTopEntranceData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLTopEntranceComponent$requestTopEntranceData$1$3", f = "MLTopEntranceComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLTopEntranceComponent$requestTopEntranceData$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ MLTopEntranceComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MLTopEntranceComponent mLTopEntranceComponent, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = mLTopEntranceComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                View view = this.this$0.LJJIJ().LIZ;
                if (view != null) {
                    final MLTopEntranceComponent mLTopEntranceComponent = this.this$0;
                    Boxing.boxBoolean(TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LSg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MLTopEntranceComponent mLTopEntranceComponent2 = mLTopEntranceComponent;
                            MLTopEntranceResponse mLTopEntranceResponse = mLTopEntranceComponent2.c;
                            if (mLTopEntranceResponse != null) {
                                mLTopEntranceComponent2.LJJIJ().LIZ(mLTopEntranceResponse);
                            }
                        }
                    }));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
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
            Ref.IntRef intRef = new Ref.IntRef();
            while (true) {
                int i2 = intRef.element;
                if (i2 > 1) {
                    break;
                }
                MLTopEntranceComponent mLTopEntranceComponent = this.this$0;
                try {
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("retry_count", String.valueOf(i2)), TuplesKt.to(Scene.SCENE_SERVICE, "0"));
                    MLVideoChannelApi.LIZ.getClass();
                    SsResponse<MLTopEntranceResponse> ssResponseExecute = MLVideoChannelApi.Companion.LIZJ.getChannelTopEntranceData(mapMapOf).execute();
                    if (ssResponseExecute.isSuccessful()) {
                        intRef.element = 2;
                        mLTopEntranceComponent.c = ssResponseExecute.body();
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        int i3 = intRef.element;
                        intRef.element = i3 + 1;
                        objCreateFailure = Boxing.boxInt(i3);
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.MLTopEntranceComponent$requestTopEntranceData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    intRef.element++;
                }
            }
            MLTopEntranceComponent mLTopEntranceComponent2 = this.this$0;
            if (mLTopEntranceComponent2.c == null) {
                mLTopEntranceComponent2.c = new MLTopEntranceResponse(null);
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
