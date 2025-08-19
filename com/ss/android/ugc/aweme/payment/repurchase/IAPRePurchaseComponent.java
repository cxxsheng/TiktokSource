package com.ss.android.ugc.aweme.payment.repurchase;

import X.C03EJ;
import X.InterfaceC1129310fNu;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IAPRePurchaseComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "IAPRePurchaseComponent";
    }

    public final EntBillAnnieXDialogFragment LJJZ() {
        return (EntBillAnnieXDialogFragment) this.k.getValue();
    }

    public final RePurchaseVM LJL() {
        return (RePurchaseVM) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        ALog.i("IAPRePurchaseComponent", "onCurrentPageDataChange");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            LJL().Zk1(currentAweme, !LJL().g);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        RePurchaseVM rePurchaseVMLJL = LJL();
        rePurchaseVMLJL.getClass();
        ALog.i("RePurchaseVM", "reset");
        rePurchaseVMLJL.g = false;
        ((LinkedHashMap) rePurchaseVMLJL.k).clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected,position:");
        sb.append(i);
        ALog.i("IAPRePurchaseComponent", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPRePurchaseComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 840));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 839));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (this.a.getActivityP() instanceof InterfaceC1129310fNu) {
            ALog.i("IAPRePurchaseComponent", "onViewCreated, is in playlet, start");
            LJL().h.observe(LJJLIIJ(), new C03EJ(new ALambdaS917S0100000_33(this, 524)));
            LJL().c.observe(LJJLIIJ(), new C03EJ(new ALambdaS917S0100000_33(this, 525)), true);
        }
    }
}
