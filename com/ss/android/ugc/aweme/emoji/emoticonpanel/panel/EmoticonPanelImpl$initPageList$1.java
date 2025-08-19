package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1740250vHI;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator.EmoticonIndicator;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$initPageList$1", f = "EmoticonPanelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonPanelImpl$initPageList$1 extends SuspendLambda implements Function2<List<? extends AbsEmoticonPage<?>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonPanelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonPanelImpl$initPageList$1(EmoticonPanelImpl emoticonPanelImpl, Continuation<? super EmoticonPanelImpl$initPageList$1> continuation) {
        super(2, continuation);
        this.this$0 = emoticonPanelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonPanelImpl$initPageList$1 emoticonPanelImpl$initPageList$1 = new EmoticonPanelImpl$initPageList$1(this.this$0, continuation);
        emoticonPanelImpl$initPageList$1.L$0 = obj;
        return emoticonPanelImpl$initPageList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends AbsEmoticonPage<?>> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<? extends AbsEmoticonPage<?>> pageList = (List) this.L$0;
            PanelPager panelPager = (PanelPager) this.this$0.LJIIIZ.getValue();
            if (panelPager != null) {
                Intrinsics.checkNotNullParameter(pageList, "pageList");
                C1740250vHI c1740250vHILIZ = panelPager.LIZ();
                c1740250vHILIZ.getClass();
                ((ArrayList) c1740250vHILIZ.b).clear();
                ((ArrayList) c1740250vHILIZ.b).addAll(pageList);
                c1740250vHILIZ.notifyDataSetChanged();
            }
            EmoticonIndicator emoticonIndicator = (EmoticonIndicator) this.this$0.LJIIJ.getValue();
            if (emoticonIndicator != null) {
                Intrinsics.checkNotNullParameter(pageList, "pageList");
                if (ABIMEmojiOrderSetting.LIZLLL() && emoticonIndicator.LIZIZ.isIMScene()) {
                    emoticonIndicator.LIZLLL().setData(emoticonIndicator.LIZJ(pageList));
                } else {
                    emoticonIndicator.LIZLLL().setData(emoticonIndicator.LIZIZ(pageList));
                }
                if (emoticonIndicator.LJI.getAdapter() != null) {
                    emoticonIndicator.LIZLLL().notifyDataSetChanged();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
