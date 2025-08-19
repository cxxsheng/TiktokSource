package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415800GBz;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class PreConnectInitTask implements ActivityStack.OnAppBackGroundListener {
    public static final PreConnectInitTask a = new PreConnectInitTask();
    public static Long b;

    public final void LIZ() {
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new PreConnectInitTask$init$1(null), 2);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        PreConnectAbility.LIZ.getClass();
        PreConnectAbility.LIZIZ("进入后台", "PreConnectInitTask");
        b = Long.valueOf(System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        PreConnectAbility.LIZ.getClass();
        PreConnectAbility.LIZIZ("进入前台", "PreConnectInitTask");
        C415800GBz.LIZ(C415800GBz.b, Dispatchers.getUnconfined(), new AnonymousClass1(null), 2);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$onAppForeground$1", f = "PreConnectInitTask.kt", i = {}, l = {31, 32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$onAppForeground$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public long J$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r5 = 2
                r2 = 1
                if (r0 == 0) goto L2b
                if (r0 == r2) goto L46
                if (r0 != r5) goto L60
                kotlin.ResultKt.throwOnFailure(r8)
            L11:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r0 = r8.booleanValue()
                if (r0 == 0) goto L25
                com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZ
                r0.getClass()
                java.lang.String r1 = "restore preConnect"
                java.lang.String r0 = "PreConnectInitTask"
                com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZIZ(r1, r0)
            L25:
                r0 = 0
                com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.b = r0
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Long r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.b
                if (r0 == 0) goto L25
                long r0 = r0.longValue()
                long r3 = java.lang.System.currentTimeMillis()
                long r3 = r3 - r0
                r7.J$0 = r3
                r7.label = r2
                java.lang.Object r8 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZ(r7)
                if (r8 != r6) goto L4b
                return r6
            L46:
                long r3 = r7.J$0
                kotlin.ResultKt.throwOnFailure(r8)
            L4b:
                X.07ys r8 = (X.C2081507ys) r8
                long r1 = r8.LIZ()
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 < 0) goto L25
                com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.a
                r7.label = r5
                java.lang.Object r8 = r0.LIZJ(r7)
                if (r8 != r6) goto L11
                return r6
            L60:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$isMatchEcomUser$1
            if (r0 == 0) goto Lae
            r7 = r9
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$isMatchEcomUser$1 r7 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$isMatchEcomUser$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lae
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r4 = r7.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r0 = 2
            r6 = 0
            r5 = 1
            if (r1 == 0) goto L78
            if (r1 == r5) goto L84
            if (r1 == r0) goto L70
            if (r1 != r2) goto Lba
            java.lang.Object r1 = r7.L$0
            X.07ys r1 = (X.C2081507ys) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L2d:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto Lb5
            X.12rW r0 = com.ss.android.portrait.api.PortraitCenterService.LJIIJ
            r0.getClass()
            com.ss.android.portrait.api.PortraitCenterService r2 = X.C19929112rW.LIZ()
            java.lang.String r0 = "enter_homepage_ecom_label"
            java.lang.String r4 = r2.LIZJ(r0)
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility r3 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "当前电商画像 "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.getClass()
            java.lang.String r0 = "PreConnectInitTask"
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZIZ(r2, r0)
            java.util.List r0 = r1.LJII()
            if (r0 == 0) goto L6b
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r4)
            if (r0 != r5) goto L6b
            r6 = 1
        L6b:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r0
        L70:
            java.lang.Object r1 = r7.L$0
            X.07ys r1 = (X.C2081507ys) r1
            kotlin.ResultKt.throwOnFailure(r4)
            goto L96
        L78:
            kotlin.ResultKt.throwOnFailure(r4)
            r7.label = r5
            java.lang.Object r4 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZ(r7)
            if (r4 != r3) goto L87
            return r3
        L84:
            kotlin.ResultKt.throwOnFailure(r4)
        L87:
            X.07ys r4 = (X.C2081507ys) r4
            r7.L$0 = r4
            r7.label = r0
            java.lang.Object r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZIZ(r7)
            if (r0 != r3) goto L94
            return r3
        L94:
            r1 = r4
            r4 = r0
        L96:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 != 0) goto La3
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r0
        La3:
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r4 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZJ(r7)
            if (r4 != r3) goto L2d
            return r3
        Lae:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$isMatchEcomUser$1 r7 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$isMatchEcomUser$1
            r7.<init>(r8, r9)
            goto L12
        Lb5:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r0
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$runEcPreConnect$1
            if (r0 == 0) goto L6f
            r5 = r7
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$runEcPreConnect$1 r5 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$runEcPreConnect$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r0 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r4 = 1
            if (r1 == 0) goto L39
            if (r1 == r4) goto L45
            if (r1 != r2) goto L75
            java.lang.Object r1 = r5.L$0
            X.0GBl r1 = (X.InterfaceC415660GBl) r1
            kotlin.ResultKt.throwOnFailure(r0)
        L29:
            X.07ys r0 = (X.C2081507ys) r0
            long r2 = r0.LIZLLL()
            X.0GBm r0 = X.C415670GBm.LIZ
            r1.LIZIZ(r2, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r0
        L39:
            kotlin.ResultKt.throwOnFailure(r0)
            r5.label = r4
            java.lang.Object r0 = r6.LIZIZ(r5)
            if (r0 != r3) goto L48
            return r3
        L45:
            kotlin.ResultKt.throwOnFailure(r0)
        L48:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZ
            r0.getClass()
            java.lang.String r1 = "runEcPreConnect"
            java.lang.String r0 = "PreConnectInitTask"
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility.LIZIZ(r1, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt.LIZJ
            java.lang.Object r1 = r0.getValue()
            X.0GBl r1 = (X.InterfaceC415660GBl) r1
            r5.L$0 = r1
            r5.label = r2
            java.lang.Object r0 = com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZ(r5)
            if (r0 != r3) goto L29
            return r3
        L6f:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$runEcPreConnect$1 r5 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask$runEcPreConnect$1
            r5.<init>(r6, r7)
            goto L12
        L75:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L7d:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectInitTask.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
