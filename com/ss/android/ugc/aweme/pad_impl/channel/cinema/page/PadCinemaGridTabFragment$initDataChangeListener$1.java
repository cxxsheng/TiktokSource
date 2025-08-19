package com.ss.android.ugc.aweme.pad_impl.channel.cinema.page;

import X.C10BA;
import X.C10CA;
import X.C10CD;
import X.InterfaceC2383809Fp;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.page.PadCinemaGridTabFragment$initDataChangeListener$1", f = "PadCinemaGridTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PadCinemaGridTabFragment$initDataChangeListener$1 extends SuspendLambda implements Function2<List<? extends InterfaceC2383809Fp>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PadCinemaGridTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadCinemaGridTabFragment$initDataChangeListener$1(PadCinemaGridTabFragment padCinemaGridTabFragment, Continuation<? super PadCinemaGridTabFragment$initDataChangeListener$1> continuation) {
        super(2, continuation);
        this.this$0 = padCinemaGridTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadCinemaGridTabFragment$initDataChangeListener$1 padCinemaGridTabFragment$initDataChangeListener$1 = new PadCinemaGridTabFragment$initDataChangeListener$1(this.this$0, continuation);
        padCinemaGridTabFragment$initDataChangeListener$1.L$0 = obj;
        return padCinemaGridTabFragment$initDataChangeListener$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends InterfaceC2383809Fp> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C10CA c10ca;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            C10BA c10ba = this.this$0.f11494t;
            if ((c10ba instanceof C10CA) && (c10ca = (C10CA) c10ba) != null) {
                Intrinsics.checkNotNullParameter(list, "list");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof C10CD) {
                        arrayList.add(obj2);
                    }
                }
                c10ca.f3887Y = new ArrayList<>(arrayList);
                c10ca.LLLZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
