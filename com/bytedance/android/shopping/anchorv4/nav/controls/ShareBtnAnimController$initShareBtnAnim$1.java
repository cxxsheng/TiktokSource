package com.bytedance.android.shopping.anchorv4.nav.controls;

import X.C325280CiJ;
import X.C343870DTi;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class ShareBtnAnimController$initShareBtnAnim$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ TextWithOneIconElementView $shareElementView;
    public final /* synthetic */ C325280CiJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareBtnAnimController$initShareBtnAnim$1(C325280CiJ c325280CiJ, TextWithOneIconElementView textWithOneIconElementView) {
        super(0);
        this.this$0 = c325280CiJ;
        this.$shareElementView = textWithOneIconElementView;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        C325280CiJ c325280CiJ = this.this$0;
        if (!c325280CiJ.j) {
            C343870DTi.LIZIZ.getFirstFriendHeadImage(new ALambdaS583S0200000_7(c325280CiJ, this.$shareElementView, 10));
        }
        return Unit.INSTANCE;
    }
}
