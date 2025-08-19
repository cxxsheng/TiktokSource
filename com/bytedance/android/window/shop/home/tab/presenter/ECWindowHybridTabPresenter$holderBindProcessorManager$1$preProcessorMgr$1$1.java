package com.bytedance.android.window.shop.home.tab.presenter;

import X.AbstractC597750NPu;
import X.C597690NPo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1 extends FunctionReferenceImpl implements Function2<C597690NPo, String, Unit> {
    public static final ECWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1 INSTANCE = new ECWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1();

    public ECWindowHybridTabPresenter$holderBindProcessorManager$1$preProcessorMgr$1$1() {
        super(2, C597690NPo.class, "onRenderBegin", "onRenderBegin(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C597690NPo c597690NPo, String str) {
        invoke2(c597690NPo, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C597690NPo p0, final String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.getClass();
        if (str != null) {
            p0.onNewEvent(new AbstractC597750NPu(str) { // from class: X.0NPs
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("t_render_loadmore_start", str);
                    Intrinsics.checkNotNullParameter(str, "uniqueId");
                }
            });
        }
    }
}
