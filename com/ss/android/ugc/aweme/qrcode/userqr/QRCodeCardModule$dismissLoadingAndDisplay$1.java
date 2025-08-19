package com.ss.android.ugc.aweme.qrcode.userqr;

import android.view.animation.Animation;
import android.widget.ImageView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.logic.MyQRDisplayer;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.QRCodeCardModule$dismissLoadingAndDisplay$1", f = "QRCodeCardModule.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class QRCodeCardModule$dismissLoadingAndDisplay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UrlModel $urlModel;
    public int label;
    public final /* synthetic */ QRCodeCardModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRCodeCardModule$dismissLoadingAndDisplay$1(QRCodeCardModule qRCodeCardModule, UrlModel urlModel, Continuation<? super QRCodeCardModule$dismissLoadingAndDisplay$1> continuation) {
        super(2, continuation);
        this.this$0 = qRCodeCardModule;
        this.$urlModel = urlModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QRCodeCardModule$dismissLoadingAndDisplay$1(this.this$0, this.$urlModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Animation animation;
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
            MyQRDisplayer myQRDisplayer = (MyQRDisplayer) this.this$0.e.getValue();
            ImageView imageView = (ImageView) this.this$0.g.getValue();
            UrlModel urlModel = this.$urlModel;
            this.label = 1;
            if (myQRDisplayer.LIZJ(imageView, urlModel, "my_normal", this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        QRCodeCardModule qRCodeCardModule = this.this$0;
        qRCodeCardModule.getClass();
        RelationLog.i("QRCodeCardModule", "dismissLoadingOnSuccess");
        DmtStatusView dmtStatusView = (DmtStatusView) qRCodeCardModule.i.getValue();
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        DuxImageView duxImageView = qRCodeCardModule.d;
        if (duxImageView != null && (animation = duxImageView.getAnimation()) != null) {
            animation.cancel();
        }
        DuxImageView duxImageView2 = qRCodeCardModule.d;
        if (duxImageView2 != null) {
            duxImageView2.setAnimation(null);
        }
        qRCodeCardModule.LIZJ(true);
        return Unit.INSTANCE;
    }
}
