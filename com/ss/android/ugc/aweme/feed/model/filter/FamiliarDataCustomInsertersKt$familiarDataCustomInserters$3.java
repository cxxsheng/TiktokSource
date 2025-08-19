package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public /* synthetic */ class FamiliarDataCustomInsertersKt$familiarDataCustomInserters$3 extends FunctionReferenceImpl implements Function2<InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, Continuation<? super Boolean>, Object>, SuspendFunction {
    public static final FamiliarDataCustomInsertersKt$familiarDataCustomInserters$3 INSTANCE = new FamiliarDataCustomInsertersKt$familiarDataCustomInserters$3();

    public FamiliarDataCustomInsertersKt$familiarDataCustomInserters$3() {
        super(2, FamiliarDataCustomInsertersKt.class, "tryInsertMateRecCard", "tryInsertMateRecCard(Lcom/ss/android/ugc/aweme/handler/TetrisHandler$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Boolean> continuation) {
        return FamiliarDataCustomInsertersKt.LIZIZ(interfaceC1020340cY9, continuation);
    }
}
