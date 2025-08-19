package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletDelegate;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$onAttachObservers$2", f = "KiwiBulletFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class KiwiBulletFragment$onAttachObservers$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ KiwiBulletFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBulletFragment$onAttachObservers$2(KiwiBulletFragment kiwiBulletFragment, Continuation<? super KiwiBulletFragment$onAttachObservers$2> continuation) {
        super(2, continuation);
        this.this$0 = kiwiBulletFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        KiwiBulletFragment$onAttachObservers$2 kiwiBulletFragment$onAttachObservers$2 = new KiwiBulletFragment$onAttachObservers$2(this.this$0, continuation);
        kiwiBulletFragment$onAttachObservers$2.L$0 = obj;
        return kiwiBulletFragment$onAttachObservers$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$onAttachObservers$2$1", f = "KiwiBulletFragment.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$onAttachObservers$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ KiwiBulletFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KiwiBulletFragment kiwiBulletFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = kiwiBulletFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SharedFlow<Unit> mobHideEvent = this.this$0.uV().getMobHideEvent();
                final KiwiBulletFragment kiwiBulletFragment = this.this$0;
                FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0ZJK
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) throws JSONException {
                        KiwiBulletDelegate kiwiBulletDelegate = kiwiBulletFragment.h;
                        if (kiwiBulletDelegate == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bulletDelegate");
                            kiwiBulletDelegate = null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "hide");
                        kiwiBulletDelegate.LJJIJL("pageScroll", jSONObject);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mobHideEvent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$onAttachObservers$2$2", f = "KiwiBulletFragment.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$onAttachObservers$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ KiwiBulletFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(KiwiBulletFragment kiwiBulletFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = kiwiBulletFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SharedFlow<Unit> mobShowEvent = this.this$0.uV().getMobShowEvent();
                final KiwiBulletFragment kiwiBulletFragment = this.this$0;
                FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0ZJL
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) throws JSONException {
                        KiwiBulletDelegate kiwiBulletDelegate = kiwiBulletFragment.h;
                        if (kiwiBulletDelegate == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bulletDelegate");
                            kiwiBulletDelegate = null;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "show");
                        kiwiBulletDelegate.LJJIJL("pageScroll", jSONObject);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mobShowEvent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.this$0, null), 3, null);
            return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
