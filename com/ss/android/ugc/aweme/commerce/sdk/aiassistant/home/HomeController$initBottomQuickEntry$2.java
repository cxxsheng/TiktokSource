package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home;

import X.AbstractC2301711EwQ;
import X.AbstractC2324271Fri;
import X.C1AAE;
import X.C2301701EwP;
import X.C2301721EwR;
import X.C2324011FrI;
import X.C2324021FrJ;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController$initBottomQuickEntry$2", f = "HomeController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class HomeController$initBottomQuickEntry$2 extends SuspendLambda implements Function2<C1AAE, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HomeController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeController$initBottomQuickEntry$2(HomeController homeController, Continuation<? super HomeController$initBottomQuickEntry$2> continuation) {
        super(2, continuation);
        this.this$0 = homeController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeController$initBottomQuickEntry$2 homeController$initBottomQuickEntry$2 = new HomeController$initBottomQuickEntry$2(this.this$0, continuation);
        homeController$initBottomQuickEntry$2.L$0 = obj;
        return homeController$initBottomQuickEntry$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1AAE c1aae, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1aae, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbstractC2301711EwQ abstractC2301711EwQ;
        AbstractC2324271Fri abstractC2324271Fri;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1AAE c1aae = (C1AAE) this.L$0;
            HomeController homeController = this.this$0;
            ViewGroup viewGroup = homeController.LJIIZILJ;
            if (viewGroup == null) {
                return Unit.INSTANCE;
            }
            if (c1aae != null && (abstractC2301711EwQ = c1aae.LIZ) != null) {
                if (abstractC2301711EwQ instanceof C2301701EwP) {
                    C2324011FrI c2324011FrI = (C2324011FrI) homeController.LJIJ.getValue();
                    if (c2324011FrI != null) {
                        C2301701EwP data = (C2301701EwP) abstractC2301711EwQ;
                        Intrinsics.checkNotNullParameter(data, "data");
                        c2324011FrI.h2(data, c2324011FrI.h);
                    }
                    abstractC2324271Fri = (AbstractC2324271Fri) this.this$0.LJIJ.getValue();
                } else {
                    if (abstractC2301711EwQ instanceof C2301721EwR) {
                        C2324021FrJ c2324021FrJ = (C2324021FrJ) homeController.LJIJI.getValue();
                        if (c2324021FrJ != null) {
                            C2301721EwR data2 = (C2301721EwR) abstractC2301711EwQ;
                            Intrinsics.checkNotNullParameter(data2, "data");
                            c2324021FrJ.h2(data2, c2324021FrJ.h);
                        }
                        abstractC2324271Fri = (AbstractC2324271Fri) this.this$0.LJIJI.getValue();
                    }
                    return Unit.INSTANCE;
                }
                if (abstractC2324271Fri != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.this$0.LJIIZILJ);
                    if (abstractC2324271Fri.itemView.getParent() == null) {
                        this.this$0.LJIIZILJ.addView(abstractC2324271Fri.itemView);
                    }
                    this.this$0.LJIIZILJ.setVisibility(0);
                    View viewI2 = abstractC2324271Fri.i2();
                    if (viewI2 != null) {
                        viewI2.setPadding(0, 0, 0, 0);
                        viewI2.setBackgroundResource(R.color.transparent);
                    }
                    if (this.this$0.LJ.LJIIL()) {
                        this.this$0.LJ.LIZJ(1.0f, true);
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            viewGroup.setVisibility(8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
