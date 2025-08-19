package com.ss.android.ugc.aweme.closefriends.moment.preload;

import X.C194921117s;
import Y.AConsumerS112S0100000_25;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsSyncConfig;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes19.dex */
public final class CloseFriendsRelationLoadLifecycleObserver implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public Job b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Job job = this.b;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.a.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        CloseFriendsDataService.INSTANCE.ensureCacheLoaded().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(275), 35), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(276), 35));
        long jLIZIZ = CloseFriendsDataCompactService.INSTANCE.LJ().LIZIZ();
        if (jLIZIZ < 0) {
            return;
        }
        this.b = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass3(jLIZIZ, this, null), 3, null);
    }

    public CloseFriendsRelationLoadLifecycleObserver(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment.preload.CloseFriendsRelationLoadLifecycleObserver$onCreate$3", f = "CloseFriendsRelationLoadLifecycleObserver.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.moment.preload.CloseFriendsRelationLoadLifecycleObserver$onCreate$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $delay;
        public int label;
        public final /* synthetic */ CloseFriendsRelationLoadLifecycleObserver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(long j, CloseFriendsRelationLoadLifecycleObserver closeFriendsRelationLoadLifecycleObserver, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$delay = j;
            this.this$0 = closeFriendsRelationLoadLifecycleObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$delay, this.this$0, continuation);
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
                long j = this.$delay;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C194921117s c194921117s = C194921117s.LIZIZ;
            FragmentManager supportFragmentManager = this.this$0.a.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (!c194921117s.LJIIL(supportFragmentManager)) {
                RelationLog.i("cf_relation", "enter cfPage, ensureDataSyncReady");
                CloseFriendsDataService.INSTANCE.ensureDataSyncReady(new CloseFriendsSyncConfig("enter_moment")).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(277), 35), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(278), 35));
            } else {
                RelationLog.i("cf_relation", "enter cfPage but isInviteDialogShowing, skip ensureDataSyncReady");
            }
            return Unit.INSTANCE;
        }
    }
}
