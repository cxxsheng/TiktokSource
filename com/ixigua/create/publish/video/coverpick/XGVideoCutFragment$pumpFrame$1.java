package com.ixigua.create.publish.video.coverpick;

import X.C1770180w3Z;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.ixigua.create.publish.video.coverpick.other.PickFrameHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1", f = "XGVideoCutFragment.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class XGVideoCutFragment$pumpFrame$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isSendLastSeekMsg;
    public final /* synthetic */ int $mses;
    public int label;
    public final /* synthetic */ C1770180w3Z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XGVideoCutFragment$pumpFrame$1(C1770180w3Z c1770180w3Z, boolean z, int i, Continuation<? super XGVideoCutFragment$pumpFrame$1> continuation) {
        super(2, continuation);
        this.this$0 = c1770180w3Z;
        this.$isSendLastSeekMsg = z;
        this.$mses = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XGVideoCutFragment$pumpFrame$1(this.this$0, this.$isSendLastSeekMsg, this.$mses, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1$2", f = "XGVideoCutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Bitmap $bitmap;
        public final /* synthetic */ int $mses;
        public int label;
        public final /* synthetic */ C1770180w3Z this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Bitmap bitmap, int i, C1770180w3Z c1770180w3Z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$mses = i;
            this.this$0 = c1770180w3Z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$bitmap, this.$mses, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ImageView imageView;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = this.$bitmap;
                if (bitmap != null) {
                    int i = this.$mses;
                    C1770180w3Z c1770180w3Z = this.this$0;
                    if (i == c1770180w3Z.r) {
                        Bitmap bitmap2 = c1770180w3Z.p;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        c1770180w3Z.p = bitmap;
                        PickFrameHolder pickFrameHolder = c1770180w3Z.y;
                        if (pickFrameHolder != null && (imageView = pickFrameHolder.j) != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 1
            if (r0 == 0) goto L11
            if (r0 != r6) goto L66
            kotlin.ResultKt.throwOnFailure(r9)
        Le:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L11:
            kotlin.ResultKt.throwOnFailure(r9)
            X.0w3Z r1 = r8.this$0
            X.0w3a r0 = r1.f3736m
            r4 = 0
            if (r0 == 0) goto L64
            int r2 = r1.q
            X.0w3f r0 = r0.a
            if (r0 == 0) goto L64
            X.0voy r1 = r0.LIZ
            if (r1 == 0) goto L64
            boolean r0 = r1.LIZJ
            if (r0 == 0) goto L64
            com.ss.android.vesdk.VEEditor r0 = r1.LIZ
            if (r0 == 0) goto L64
            android.graphics.Bitmap r7 = r0.getCurrDisplayImage(r2)
        L31:
            boolean r0 = r8.$isSendLastSeekMsg
            if (r0 == 0) goto L4e
            X.0w3Z r0 = r8.this$0
            com.bytedance.common.utility.collection.WeakHandler r3 = r0.D
            android.os.Message r2 = android.os.Message.obtain()
            X.0w3Z r0 = r8.this$0
            r2.what = r6
            int r0 = r0.n
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r2.obj = r0
            r0 = 200(0xc8, double:9.9E-322)
            r3.sendMessageDelayed(r2, r0)
        L4e:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1$2 r2 = new com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1$2
            int r1 = r8.$mses
            X.0w3Z r0 = r8.this$0
            r2.<init>(r7, r1, r0, r4)
            r8.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r8)
            if (r0 != r5) goto Le
            return r5
        L64:
            r7 = r4
            goto L31
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$pumpFrame$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
