package com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.recommend.submodule.InfoPanelModuleKt$bindAlbumInfo$1$3$1", f = "InfoPanelModule.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class InfoPanelModuleKt$bindAlbumInfo$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RecommendVideoVH $this_bindAlbumInfo;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoPanelModuleKt$bindAlbumInfo$1$3$1(RecommendVideoVH recommendVideoVH, Continuation<? super InfoPanelModuleKt$bindAlbumInfo$1$3$1> continuation) {
        super(2, continuation);
        this.$this_bindAlbumInfo = recommendVideoVH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfoPanelModuleKt$bindAlbumInfo$1$3$1(this.$this_bindAlbumInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View view;
        int lineCount;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                view = (View) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            view = this.$this_bindAlbumInfo.itemView;
            this.L$0 = view;
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.luj), R.id.desc);
        if (textView != null && (lineCount = textView.getLineCount() * textView.getLineHeight()) > textView.getHeight()) {
            textView.setMaxLines(MathKt__MathJVMKt.roundToInt((textView.getHeight() / lineCount) * textView.getLineCount()));
        }
        return Unit.INSTANCE;
    }
}
