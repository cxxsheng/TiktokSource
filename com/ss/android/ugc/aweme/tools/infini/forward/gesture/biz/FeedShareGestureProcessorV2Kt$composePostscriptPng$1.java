package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import X.C393660FOv;
import X.C540660L2f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import java.io.File;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2Kt$composePostscriptPng$1", f = "FeedShareGestureProcessorV2.kt", i = {}, l = {235, 270}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FeedShareGestureProcessorV2Kt$composePostscriptPng$1 extends SuspendLambda implements Function2<FlowCollector<? super C393660FOv>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $postscript;
    public final /* synthetic */ int $postscriptPadding;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareGestureProcessorV2Kt$composePostscriptPng$1(String str, Context context, int i, Continuation<? super FeedShareGestureProcessorV2Kt$composePostscriptPng$1> continuation) {
        super(2, continuation);
        this.$postscript = str;
        this.$context = context;
        this.$postscriptPadding = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedShareGestureProcessorV2Kt$composePostscriptPng$1 feedShareGestureProcessorV2Kt$composePostscriptPng$1 = new FeedShareGestureProcessorV2Kt$composePostscriptPng$1(this.$postscript, this.$context, this.$postscriptPadding, continuation);
        feedShareGestureProcessorV2Kt$composePostscriptPng$1.L$0 = obj;
        return feedShareGestureProcessorV2Kt$composePostscriptPng$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C393660FOv> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextView textView;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        if (this.$postscript.length() == 0) {
            C393660FOv c393660FOv = new C393660FOv();
            this.label = 1;
            if (flowCollector.emit(c393660FOv, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        Integer numBoxInt = null;
        View viewInflate = LayoutInflater.from(this.$context).inflate(R.layout.__res_0x7f0d447e, (ViewGroup) null);
        if (viewInflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_f_res_0x7f0ab7cb)) != null) {
            int i2 = this.$postscriptPadding;
            Context context = this.$context;
            String str = this.$postscript;
            textView.setPadding(i2, 0, i2, 0);
            textView.getPaint().setFakeBoldText(true);
            textView.setMaxLines(4);
            if (str == null) {
                str = "";
            }
            CharSequence charSequenceConvertToEmojiSpan = EmojiViewHelper.convertToEmojiSpan(context, str, textView.getLineHeight());
            if (!TextUtils.isEmpty(charSequenceConvertToEmojiSpan)) {
                textView.setText(charSequenceConvertToEmojiSpan);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        } else {
            textView = null;
        }
        Context context2 = this.$context;
        Intrinsics.checkNotNull(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ConstraintLayout.LayoutParams(-2, -2));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInflate.getWidth(), viewInflate.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        viewInflate.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context2).getPath());
        sb.append("/cache/share_story");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(UUID.randomUUID());
        sb2.append(".png");
        String absolutePath = new File(file, StringBuilderCache.release(sb2)).getAbsolutePath();
        C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(absolutePath));
        Intrinsics.checkNotNull(absolutePath);
        C393660FOv c393660FOv2 = new C393660FOv();
        if (textView != null) {
            numBoxInt = Boxing.boxInt(textView.getLineCount());
        }
        c393660FOv2.LIZ = numBoxInt;
        c393660FOv2.LIZIZ = absolutePath;
        this.label = 2;
        if (flowCollector.emit(c393660FOv2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
