package com.bytedance.android.shopping.store.home.frame.presenter;

import X.AbstractC601570Nbs;
import X.InterfaceC601210NbI;
import X.InterfaceC601630Nby;
import X.InterfaceC601870NcM;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class AbsShopGroupPresenter<T> extends QFragmentPresenter {
    public final ArrayList<AbstractC601570Nbs<T>> a;
    public final ArrayList<Integer> b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;

    public abstract InterfaceC601630Nby LLJL();

    public abstract InterfaceC601210NbI LLJLILLLLZIIL();

    public final ECStoreViewModel LLJLIL() {
        return (ECStoreViewModel) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Iterator<AbstractC601570Nbs<T>> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC601570Nbs<T> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.unbind();
        }
    }

    public final void LLJJL(AbstractC601570Nbs presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a.add(presenter);
        this.b.add(0);
    }

    public final void LLJLLL(T t2) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbstractC601570Nbs<T> abstractC601570Nbs = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(abstractC601570Nbs, "get(...)");
            abstractC601570Nbs.LLJLILLLLZIIL(t2);
        }
        this.c = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsShopGroupPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14((AbsShopGroupPresenter) this, fragment, (Fragment) 84));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 372));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onBind(QModel qModel) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbstractC601570Nbs<T> abstractC601570Nbs = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(abstractC601570Nbs, "get(...)");
            AbstractC601570Nbs<T> abstractC601570Nbs2 = abstractC601570Nbs;
            InterfaceC601630Nby interfaceC601630NbyLLJL = LLJL();
            abstractC601570Nbs2.getClass();
            Intrinsics.checkNotNullParameter(interfaceC601630NbyLLJL, "<set-?>");
            abstractC601570Nbs2.b = interfaceC601630NbyLLJL;
            InterfaceC601210NbI interfaceC601210NbILLJLILLLLZIIL = LLJLILLLLZIIL();
            Intrinsics.checkNotNullParameter(interfaceC601210NbILLJLILLLLZIIL, "<set-?>");
            abstractC601570Nbs2.a = interfaceC601210NbILLJLILLLLZIIL;
            InterfaceC601870NcM interfaceC601870NcM = (InterfaceC601870NcM) this.e.getValue();
            Intrinsics.checkNotNullParameter(interfaceC601870NcM, "<set-?>");
            abstractC601570Nbs2.c = interfaceC601870NcM;
            ECStoreParam eCStoreParam = LLJLIL().f;
            Intrinsics.checkNotNullParameter(eCStoreParam, "<set-?>");
            abstractC601570Nbs2.d = eCStoreParam;
            Integer num = this.b.get(i);
            if (num != null && num.intValue() == 0) {
                abstractC601570Nbs2.bind(qModel, getView(), getQContext().getUiManager());
            } else {
                View view = getView();
                Integer num2 = this.b.get(i);
                Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, num2.intValue());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.View");
                abstractC601570Nbs2.bind(qModel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, getQContext().getUiManager());
            }
        }
    }
}
