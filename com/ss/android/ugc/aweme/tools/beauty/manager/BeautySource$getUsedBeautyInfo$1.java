package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C0TM5;
import X.C0TM6;
import X.C1392750mEo;
import X.C1394050mGu;
import X.InterfaceC1393130mFQ;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$getUsedBeautyInfo$1", f = "BeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class BeautySource$getUsedBeautyInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C0TM6, Unit> $callBack;
    public int label;
    public final /* synthetic */ BeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BeautySource$getUsedBeautyInfo$1(BeautySource beautySource, Function1<? super C0TM6, Unit> function1, Continuation<? super BeautySource$getUsedBeautyInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = beautySource;
        this.$callBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BeautySource$getUsedBeautyInfo$1(this.this$0, this.$callBack, continuation);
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
            Object value = this.this$0.LJIJJLI.getValue();
            BeautySource beautySource = this.this$0;
            Function1<C0TM6, Unit> function1 = this.$callBack;
            synchronized (value) {
                beautySource.LJJL().LIZIZ().clear();
                for (BeautyCategory beautyCategory : beautySource.LJFF) {
                    if (beautySource.LJ(beautyCategory.getCategoryResponse().getId(), false)) {
                        C0TM5 c0tm5LIZ = C1392750mEo.LIZ(beautyCategory.getCategoryResponse().getName(), "", beautyCategory.getBeautyList());
                        if (!c0tm5LIZ.LIZLLL().isEmpty()) {
                            beautySource.LJJL().LIZIZ().add(c0tm5LIZ);
                        }
                    }
                }
                ((ArrayList) beautySource.LJIJI).clear();
                ((ArrayList) beautySource.LJIJI).addAll(beautySource.LJJL().LIZIZ());
                C1394050mGu c1394050mGu = beautySource.LJIILL;
                if (c1394050mGu != null) {
                    C0TM6 info = beautySource.LJJL();
                    Intrinsics.checkNotNullParameter(info, "info");
                    InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
                    if (interfaceC1393130mFQ != null) {
                        interfaceC1393130mFQ.LJIILIIL(info);
                    }
                }
                if (function1 != null) {
                    function1.invoke(beautySource.LJJL());
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
