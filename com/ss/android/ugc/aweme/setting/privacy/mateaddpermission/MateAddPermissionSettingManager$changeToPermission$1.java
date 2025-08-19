package com.ss.android.ugc.aweme.setting.privacy.mateaddpermission;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager$changeToPermission$1", f = "MateAddPermissionSettingManager.kt", i = {0}, l = {86}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MateAddPermissionSettingManager$changeToPermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $needRequest;
    public final /* synthetic */ int $permission;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateAddPermissionSettingManager$changeToPermission$1(int i, boolean z, Continuation<? super MateAddPermissionSettingManager$changeToPermission$1> continuation) {
        super(2, continuation);
        this.$permission = i;
        this.$needRequest = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MateAddPermissionSettingManager$changeToPermission$1 mateAddPermissionSettingManager$changeToPermission$1 = new MateAddPermissionSettingManager$changeToPermission$1(this.$permission, this.$needRequest, continuation);
        mateAddPermissionSettingManager$changeToPermission$1.L$0 = obj;
        return mateAddPermissionSettingManager$changeToPermission$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            MateAddPermissionSettingManager mateAddPermissionSettingManager = MateAddPermissionSettingManager.LIZ;
            MutableStateFlow mutableStateFlowLIZJ = MateAddPermissionSettingManager.LIZJ();
            Integer numBoxInt = Boxing.boxInt(this.$permission);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (mutableStateFlowLIZJ.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!this.$needRequest) {
            return Unit.INSTANCE;
        }
        Job job = MateAddPermissionSettingManager.LJ;
        if (job != null) {
            job.cancel(new CancellationException("changeToPermission: last request canceled.."));
        }
        MateAddPermissionSettingManager.LJ = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$permission, null), 3, null);
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager$changeToPermission$1$1", f = "MateAddPermissionSettingManager.kt", i = {}, l = {95, 102}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager$changeToPermission$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $permission;
        public int I$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$permission = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$permission, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00f1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 267
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager$changeToPermission$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
