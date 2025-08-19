package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.C19391710n2;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public /* synthetic */ class FamiliarDataCustomInsertersKt$familiarDataCustomInserters$2 extends FunctionReferenceImpl implements Function2<InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, Continuation<? super Boolean>, Object>, SuspendFunction {
    public static final FamiliarDataCustomInsertersKt$familiarDataCustomInserters$2 INSTANCE = new FamiliarDataCustomInsertersKt$familiarDataCustomInserters$2();

    public FamiliarDataCustomInsertersKt$familiarDataCustomInserters$2() {
        super(2, FamiliarDataCustomInsertersKt.class, "tryInsertObdCard", "tryInsertObdCard(Lcom/ss/android/ugc/aweme/handler/TetrisHandler$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Boolean> continuation) {
        int iIntValue;
        Integer size;
        int i = FamiliarDataCustomInsertersKt.LIZ;
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        FamiliarFeedList data = interfaceC1020340cY9.LIZIZ().getData();
        boolean z = false;
        if (data != null && (size = data.size()) != null) {
            iIntValue = size.intValue();
        } else {
            iIntValue = 0;
        }
        if (c19391710n2.LJIIZILJ(iIntValue, new ALambdaS960S0100000_23(interfaceC1020340cY9, (InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>) 17), interfaceC1020340cY9.LIZIZ().isHasMore()) != MateObdCardInsertState.DECISION_NO_INSERT) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }
}
