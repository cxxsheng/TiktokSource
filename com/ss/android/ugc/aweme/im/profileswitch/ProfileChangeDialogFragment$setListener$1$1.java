package com.ss.android.ugc.aweme.im.profileswitch;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$setListener$1$1", f = "ProfileChangeDialog.kt", i = {}, l = {260, 260, 263}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ProfileChangeDialogFragment$setListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ProfileChangeDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileChangeDialogFragment$setListener$1$1(ProfileChangeDialogFragment profileChangeDialogFragment, Continuation<? super ProfileChangeDialogFragment$setListener$1$1> continuation) {
        super(2, continuation);
        this.this$0 = profileChangeDialogFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileChangeDialogFragment$setListener$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$setListener$1$1$1", f = "ProfileChangeDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$setListener$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ ProfileChangeDialogFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProfileChangeDialogFragment profileChangeDialogFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = profileChangeDialogFragment;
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
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.dismiss();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 3
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L17
            if (r0 == r1) goto L25
            if (r0 == r2) goto L33
            if (r0 != r6) goto L6c
            kotlin.ResultKt.throwOnFailure(r8)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment r0 = r7.this$0
            r7.label = r1
            java.lang.Object r8 = r0.quickSwitch(r7)
            if (r8 != r5) goto L28
            return r5
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
        L28:
            kotlinx.coroutines.Deferred r8 = (kotlinx.coroutines.Deferred) r8
            r7.label = r2
            java.lang.Object r8 = r8.await(r7)
            if (r8 != r5) goto L36
            return r5
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
        L36:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r4 = r8.booleanValue()
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.MAYA_PROFILE_CHANGE_DIALOG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "(已经登录) 切换账号: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r3)
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment r1 = r7.this$0
            r0 = 0
            r1.callCallback(r4, r0)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$setListener$1$1$1 r1 = new com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$setListener$1$1$1
            com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment r0 = r7.this$0
            r1.<init>(r0, r3)
            r7.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)
            if (r0 != r5) goto L14
            return r5
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment$setListener$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
