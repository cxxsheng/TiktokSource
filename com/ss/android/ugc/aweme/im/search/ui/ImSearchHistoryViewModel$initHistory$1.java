package com.ss.android.ugc.aweme.im.search.ui;

import X.C0FF8;
import X.C1717550ugg;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1853530yE0;
import X.C1857200yJv;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.search.ui.ImSearchHistoryViewModel$initHistory$1", f = "ImSearchHistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class ImSearchHistoryViewModel$initHistory$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ImSearchHistoryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImSearchHistoryViewModel$initHistory$1(ImSearchHistoryViewModel imSearchHistoryViewModel, Continuation<? super ImSearchHistoryViewModel$initHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = imSearchHistoryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImSearchHistoryViewModel$initHistory$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<C1857200yJv> arrayListLIZIZ = C1853530yE0.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getSearchHistoryList(...)");
            ArrayList arrayList = new ArrayList(arrayListLIZIZ.size());
            Iterator<C1857200yJv> it = arrayListLIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1857200yJv next = it.next();
                if (next.LJII() == 2) {
                    if (C1723450uqC.LIZ().LJIILL(next.LIZIZ(), false) != null) {
                        arrayList.add(next);
                    }
                } else if (next.LJII() == 1) {
                    if (C1754270vdu.LJ().isSingleFormatEnableFilterSelfBotWithOwner()) {
                        C0FF8 c0ff8 = new C0FF8();
                        String strLJI = next.LJI();
                        if (strLJI == null) {
                            strLJI = "";
                        }
                        c0ff8.LIZ.LIZ = strLJI;
                        c0ff8.LIZ.LJ = "ImSearchHistoryViewModel-getIMUser";
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                        if (C1754270vdu.LJ().shouldBlockFormatEntry(IMUserRepository.LJIILJJIL(c0ff8.LIZ, null))) {
                        }
                    }
                    Boxing.boxBoolean(arrayList.add(next));
                } else {
                    Boxing.boxBoolean(arrayList.add(next));
                }
            }
            this.this$0.a.addAll(arrayList);
            EventBusWrapper.post(new C1717550ugg());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
