package com.ss.android.ugc.aweme.shortvideo.ui.update;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1", f = "EditAwemePublishFragment.kt", i = {}, l = {1170}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditAwemePublishFragment$initDownloadVideoManager$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $deAk;
    public final /* synthetic */ Ref.ObjectRef<String> $finalPath;
    public final /* synthetic */ String $fullPath;
    public final /* synthetic */ Ref.ObjectRef<String> $fullPathU;
    public int label;
    public final /* synthetic */ EditAwemePublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditAwemePublishFragment$initDownloadVideoManager$2$1$1(EditAwemePublishFragment editAwemePublishFragment, String str, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Continuation<? super EditAwemePublishFragment$initDownloadVideoManager$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editAwemePublishFragment;
        this.$fullPath = str;
        this.$fullPathU = objectRef;
        this.$deAk = objectRef2;
        this.$finalPath = objectRef3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditAwemePublishFragment$initDownloadVideoManager$2$1$1(this.this$0, this.$fullPath, this.$fullPathU, this.$deAk, this.$finalPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r1 = 1
            if (r0 == 0) goto L2d
            if (r0 != r1) goto L69
            kotlin.ResultKt.throwOnFailure(r11)
        Le:
            kotlin.jvm.internal.ALambdaS848S0100000_17 r2 = new kotlin.jvm.internal.ALambdaS848S0100000_17
            com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r1 = r10.this$0
            r0 = 234(0xea, float:3.28E-43)
            r2.<init>(r1, r0)
            java.lang.String r0 = "initDownloadVideoManager#generateNLEModel"
            X.C715310Ruw.LJ(r0, r2)
        L1c:
            com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r0 = r10.this$0
            r0.getClass()
            com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r1 = r10.this$0
            boolean r0 = r1.F
            if (r0 == 0) goto L5f
            r1.wV()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r0 = r10.this$0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.d
            if (r0 != 0) goto L3c
            java.lang.String r0 = "mModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L3c:
            boolean r0 = X.C749750TMk.LJI(r0)
            if (r0 != 0) goto L1c
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1$1 r3 = new com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1$1
            com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r4 = r10.this$0
            java.lang.String r5 = r10.$fullPath
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r6 = r10.$fullPathU
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r7 = r10.$deAk
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r8 = r10.$finalPath
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.label = r1
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r3, r10)
            if (r0 != r2) goto Le
            return r2
        L5f:
            boolean r0 = r1.E
            if (r0 == 0) goto L66
            r1.xV()
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1$1", f = "EditAwemePublishFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<String> $deAk;
        public final /* synthetic */ Ref.ObjectRef<String> $finalPath;
        public final /* synthetic */ String $fullPath;
        public final /* synthetic */ Ref.ObjectRef<String> $fullPathU;
        public int label;
        public final /* synthetic */ EditAwemePublishFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EditAwemePublishFragment editAwemePublishFragment, String str, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = editAwemePublishFragment;
            this.$fullPath = str;
            this.$fullPathU = objectRef;
            this.$deAk = objectRef2;
            this.$finalPath = objectRef3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$fullPath, this.$fullPathU, this.$deAk, this.$finalPath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
        /* JADX WARN: Type inference failed for: r0v20, types: [T] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                if (r0 != 0) goto L8b
                kotlin.ResultKt.throwOnFailure(r6)
                com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r0 = r5.this$0
                com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel r0 = r0.e
                java.lang.String r2 = "editAwemeModel"
                r3 = 0
                if (r0 != 0) goto L17
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r3
            L17:
                boolean r1 = r0.isPaidVideo()
                r0 = 1
                if (r1 != r0) goto L89
                r0 = 1
            L1f:
                java.lang.String r4 = "mModel"
                if (r0 != 0) goto L37
                com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r0 = r5.this$0
                com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.d
                if (r0 != 0) goto L2d
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
                r0 = r3
            L2d:
                com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
                com.ss.ugc.aweme.creative.ChargeContentModel r0 = r0.getChargeInfo()
                if (r0 == 0) goto L72
            L37:
                com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r0 = r5.this$0
                com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel r0 = r0.e
                if (r0 != 0) goto L41
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r3
            L41:
                com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData r0 = r0.getPaidVideoInfo()
                if (r0 == 0) goto L72
                java.lang.String r0 = r0.getDecryptionKey()
                if (r0 == 0) goto L72
                int r0 = r0.length()
                if (r0 <= 0) goto L72
                java.lang.System.currentTimeMillis()
                java.lang.String r2 = r5.$fullPath
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5.$fullPathU
                T r1 = r0.element
                java.lang.String r1 = (java.lang.String) r1
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5.$deAk
                T r0 = r0.element
                java.lang.String r0 = (java.lang.String) r0
                int r0 = com.ss.android.vesdk.VEUtils.decryptVideo(r2, r1, r0)
                if (r0 != 0) goto L72
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r1 = r5.$finalPath
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5.$fullPathU
                T r0 = r0.element
                r1.element = r0
            L72:
                com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment r0 = r5.this$0
                com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r0.d
                if (r0 != 0) goto L87
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            L7b:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r5.$finalPath
                T r0 = r0.element
                java.lang.String r0 = (java.lang.String) r0
                X.C749750TMk.LJ(r3, r0)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L87:
                r3 = r0
                goto L7b
            L89:
                r0 = 0
                goto L1f
            L8b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment$initDownloadVideoManager$2$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
