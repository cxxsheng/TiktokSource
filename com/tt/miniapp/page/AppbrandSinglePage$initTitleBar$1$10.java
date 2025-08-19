package com.tt.miniapp.page;

import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public /* synthetic */ class AppbrandSinglePage$initTitleBar$1$10 extends FunctionReferenceImpl implements Function1<BdpTitleBar.DrawableStyle, Unit> {
    public final /* synthetic */ BdpTitleBar $this_create;
    public final /* synthetic */ AppbrandSinglePage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppbrandSinglePage$initTitleBar$1$10(AppbrandSinglePage appbrandSinglePage, BdpTitleBar bdpTitleBar) {
        super(1, Intrinsics.Kotlin.class, "nativize", "invoke$nativize(Lcom/tt/miniapp/page/AppbrandSinglePage;Lcom/bytedance/bdp/appbase/titlebar/BdpTitleBar;Lcom/bytedance/bdp/appbase/titlebar/BdpTitleBar$DrawableStyle;)V", 0);
        this.this$0 = appbrandSinglePage;
        this.$this_create = bdpTitleBar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BdpTitleBar.DrawableStyle drawableStyle) {
        invoke2(drawableStyle);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BdpTitleBar.DrawableStyle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ALambdaS895S0100000_11.invoke$nativize$1(this.this$0, this.$this_create, p0);
    }
}
