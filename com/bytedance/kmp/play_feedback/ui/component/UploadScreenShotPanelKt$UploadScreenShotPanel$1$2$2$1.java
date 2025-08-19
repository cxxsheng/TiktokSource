package com.bytedance.kmp.play_feedback.ui.component;

import X.AnonymousClass0974;
import X.C0EV3;
import X.C382540EsT;
import X.C384570Evk;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.ui.component.UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$2$1", f = "UploadScreenShotPanel.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0974<C0EV3> $bitmap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$2$1(AnonymousClass0974<C0EV3> anonymousClass0974, Continuation<? super UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$2$1> continuation) {
        super(2, continuation);
        this.$bitmap = anonymousClass0974;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$2$1(this.$bitmap, continuation);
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
            IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
            obj = null;
            if (iPlayerFeedbackKmpService != null) {
                this.label = 1;
                iPlayerFeedbackKmpService.LJJJZ();
                if (coroutine_suspended == null) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            AnonymousClass0974<C0EV3> anonymousClass0974 = this.$bitmap;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, "decodeByteArray(...)");
            anonymousClass0974.setValue(new C382540EsT(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray));
        }
        return Unit.INSTANCE;
    }
}
