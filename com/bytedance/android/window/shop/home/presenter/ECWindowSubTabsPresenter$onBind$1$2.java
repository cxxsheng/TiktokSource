package com.bytedance.android.window.shop.home.presenter;

import X.C610750Nqg;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowSubTabsPresenter$onBind$1$2 extends FunctionReferenceImpl implements Function2<String, List<? extends C610750Nqg>, Unit> {
    public ECWindowSubTabsPresenter$onBind$1$2(Object obj) {
        super(2, obj, ECWindowSubTabsPresenter.class, "setTabSelected", "setTabSelected(Ljava/lang/String;Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends C610750Nqg> list) {
        invoke2(str, (List<C610750Nqg>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, List<C610750Nqg> p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ECWindowSubTabsPresenter eCWindowSubTabsPresenter = (ECWindowSubTabsPresenter) this.receiver;
        eCWindowSubTabsPresenter.getClass();
        if (Lifecycle.State.DESTROYED != eCWindowSubTabsPresenter.d0().getLifecycle().getCurrentState()) {
            Iterator<C610750Nqg> it = p1.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZIZ(), str)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0 && iIntValue != eCWindowSubTabsPresenter.n0().getSelectedTabPosition()) {
                ECTabLayout.Tab tabAt = eCWindowSubTabsPresenter.n0().getTabAt(numValueOf.intValue());
                if (tabAt != null) {
                    tabAt.select();
                }
            }
        }
    }
}
