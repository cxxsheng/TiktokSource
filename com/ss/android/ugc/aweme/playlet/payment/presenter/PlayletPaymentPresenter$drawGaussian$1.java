package com.ss.android.ugc.aweme.playlet.payment.presenter;

import X.C817590VvW;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.payment.presenter.PlayletPaymentPresenter$drawGaussian$1", f = "PlayletPaymentPresenter.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PlayletPaymentPresenter$drawGaussian$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RemoteImageView $bg;
    public final /* synthetic */ String $url;
    public Object L$0;
    public int label;
    public final /* synthetic */ C817590VvW this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletPaymentPresenter$drawGaussian$1(RemoteImageView remoteImageView, C817590VvW c817590VvW, String str, Continuation<? super PlayletPaymentPresenter$drawGaussian$1> continuation) {
        super(2, continuation);
        this.$bg = remoteImageView;
        this.this$0 = c817590VvW;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletPaymentPresenter$drawGaussian$1(this.$bg, this.this$0, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    imageView = (DraweeView) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                imageView = this.$bg;
                C817590VvW c817590VvW = this.this$0;
                String str = this.$url;
                this.L$0 = imageView;
                this.label = 1;
                c817590VvW.getClass();
                obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PlayletPaymentPresenter$gaussianBlur$2(str, c817590VvW, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            imageView.setImageBitmap((Bitmap) obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pay.pre.PlayletPaymentPresenter$drawGaussian$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("playletPaymentPresenter", "drawGaussian Error!");
        }
        return Unit.INSTANCE;
    }
}
