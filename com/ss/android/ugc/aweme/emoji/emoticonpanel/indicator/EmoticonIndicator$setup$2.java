package com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator;

import X.C1741070vIc;
import X.C1741230vIs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator$setup$2", f = "EmoticonIndicator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonIndicator$setup$2 extends SuspendLambda implements Function2<C1741070vIc, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonIndicator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonIndicator$setup$2(EmoticonIndicator emoticonIndicator, Continuation<? super EmoticonIndicator$setup$2> continuation) {
        super(2, continuation);
        this.this$0 = emoticonIndicator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonIndicator$setup$2 emoticonIndicator$setup$2 = new EmoticonIndicator$setup$2(this.this$0, continuation);
        emoticonIndicator$setup$2.L$0 = obj;
        return emoticonIndicator$setup$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1741070vIc c1741070vIc, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1741070vIc, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1741070vIc c1741070vIc = (C1741070vIc) this.L$0;
            if (c1741070vIc == null) {
                return Unit.INSTANCE;
            }
            AbsEmoticonPage<?> indicator = c1741070vIc.LIZ;
            EmoticonIndicator emoticonIndicator = this.this$0;
            int iIndexOf = c1741070vIc.LIZIZ;
            if (emoticonIndicator.LIZIZ.isIMScene() && ABIMEmojiOrderSetting.LIZLLL()) {
                C1741230vIs c1741230vIsLIZLLL = emoticonIndicator.LIZLLL();
                c1741230vIsLIZLLL.getClass();
                Intrinsics.checkNotNullParameter(indicator, "indicator");
                iIndexOf = ((ArrayList) c1741230vIsLIZLLL.g).indexOf(indicator);
            } else if (emoticonIndicator.LIZJ.LIZIZ()) {
                iIndexOf++;
            }
            int i = emoticonIndicator.LJIIJJI;
            int itemCount = emoticonIndicator.LIZLLL().getItemCount();
            emoticonIndicator.LIZLLL().f = indicator;
            if (i >= 0 && i < itemCount && iIndexOf >= 0 && iIndexOf < itemCount) {
                emoticonIndicator.LIZLLL().notifyItemChanged(i);
                emoticonIndicator.LIZLLL().notifyItemChanged(iIndexOf);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("selectTab illegal state,oldPosition=");
                sb.append(i);
                sb.append(",newPos=");
                sb.append(iIndexOf);
                sb.append(",itemCount=");
                sb.append(itemCount);
                sb.append(",indicator=");
                sb.append(indicator);
                IMLog.e("EmoticonIndicator", StringBuilderCache.release(sb));
                emoticonIndicator.LIZLLL().notifyDataSetChanged();
            }
            emoticonIndicator.LJIIJJI = iIndexOf;
            emoticonIndicator.LIZ(iIndexOf, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
