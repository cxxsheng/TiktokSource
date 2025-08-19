package com.ss.android.ugc.aweme.qrcode.userqr.vm;

import X.C19404610p7;
import X.C394900FTp;
import X.InterfaceC532120Kn9;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.userqr.ui.UserQRCodeBottomFunctionView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule$saveFile$1", f = "QRSaveModule.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class QRSaveModule$saveFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bmp;
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ QRSaveModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRSaveModule$saveFile$1(QRSaveModule qRSaveModule, Context context, Bitmap bitmap, Continuation<? super QRSaveModule$saveFile$1> continuation) {
        super(2, continuation);
        this.this$0 = qRSaveModule;
        this.$context = context;
        this.$bmp = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QRSaveModule$saveFile$1(this.this$0, this.$context, this.$bmp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule$saveFile$1$1", f = "QRSaveModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule$saveFile$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ QRSaveModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QRSaveModule qRSaveModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = qRSaveModule;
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
            Activity activity;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                QRSaveModule qRSaveModule = this.this$0;
                Activity activity2 = qRSaveModule.LIZIZ;
                if ((activity2 == null || !activity2.isFinishing()) && (activity = qRSaveModule.LIZIZ) != null) {
                    DuxToast.showText(activity, R.string.__res_0x7f117775);
                    UserQRCodeBottomFunctionView userQRCodeBottomFunctionView = qRSaveModule.LIZ;
                    if (userQRCodeBottomFunctionView != null) {
                        String string = activity.getString(R.string.__res_0x7f117775);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C394900FTp.LIZ(userQRCodeBottomFunctionView, string);
                    }
                    C19404610p7.LIZ("qrcode which is saving image finish saving");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            boolean zLIZ = ((InterfaceC532120Kn9) this.this$0.LJFF.getValue()).LIZ(this.$context, this.$bmp, (String) this.this$0.LJI.getValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clickSave ret:");
            sb.append(zLIZ);
            C19404610p7.LIZ(StringBuilderCache.release(sb));
            if (zLIZ) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
