package com.ss.android.ugc.aweme.qrcode.userqr.vm;

import X.C0LXS;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.data.AvatarInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.vm.QrCodeStyleDisplayLooper$onNetDataLoaded$1", f = "QrCodeStyleDisplayLooper.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class QrCodeStyleDisplayLooper$onNetDataLoaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LXS $myQR;
    public int label;
    public final /* synthetic */ QrCodeStyleDisplayLooper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeStyleDisplayLooper$onNetDataLoaded$1(C0LXS c0lxs, QrCodeStyleDisplayLooper qrCodeStyleDisplayLooper, Continuation<? super QrCodeStyleDisplayLooper$onNetDataLoaded$1> continuation) {
        super(2, continuation);
        this.$myQR = c0lxs;
        this.this$0 = qrCodeStyleDisplayLooper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QrCodeStyleDisplayLooper$onNetDataLoaded$1(this.$myQR, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.vm.QrCodeStyleDisplayLooper$onNetDataLoaded$1$2", f = "QrCodeStyleDisplayLooper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.userqr.vm.QrCodeStyleDisplayLooper$onNetDataLoaded$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ QrCodeStyleDisplayLooper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(QrCodeStyleDisplayLooper qrCodeStyleDisplayLooper, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = qrCodeStyleDisplayLooper;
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
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LJ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UrlModel avatarThumb;
        UrlModel avatarThumb2;
        String bgColor;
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
            QRStyleManager.LJI(this.$myQR);
            C0LXS c0lxs = this.$myQR;
            AvatarInfo avatarInfo = c0lxs.LIZLLL;
            if (avatarInfo != null) {
                avatarThumb = avatarInfo.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            c0lxs.LIZLLL = QRStyleManager.LIZLLL(avatarThumb);
            AvatarInfo avatarInfo2 = this.$myQR.LIZLLL;
            if (avatarInfo2 == null || (bgColor = avatarInfo2.getBgColor()) == null || bgColor.length() == 0) {
                AvatarInfo avatarInfo3 = this.$myQR.LIZLLL;
                if (avatarInfo3 != null) {
                    avatarThumb2 = avatarInfo3.getAvatarThumb();
                } else {
                    avatarThumb2 = null;
                }
                QRStyleManager.LJFF(avatarThumb2, new ALambdaS897S0100000_13(this.this$0, 630));
            }
            this.this$0.LIZIZ();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
