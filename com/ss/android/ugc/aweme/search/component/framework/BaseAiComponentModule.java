package com.ss.android.ugc.aweme.search.component.framework;

import X.C1208680hRv;
import X.InterfaceC1208700hRx;
import X.InterfaceC1208750hS2;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseAiComponentModule<S, T> extends BaseAiQuickModule {
    public final InterfaceC1208700hRx<S, T> a;
    public final Lazy b;

    public int LJIIZILJ(T t2) {
        return 0;
    }

    public abstract QGroupPresenter2 LJIJ();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public List<QUIModule> subModules() {
        return null;
    }

    public final InterfaceC1208750hS2<S, T> LJIJJLI() {
        return (InterfaceC1208750hS2) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2LJIJ = LJIJ();
        if (qGroupPresenter2LJIJ == null) {
            qGroupPresenter2LJIJ = new QGroupPresenter2();
        }
        List<QPresenter> listLIZIZ = this.a.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                qGroupPresenter2LJIJ.add((QPresenter) it.next());
            }
        }
        return qGroupPresenter2LJIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel != 0) {
            return LJIIZILJ(LJIJJLI().LIZ(qModel));
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAiComponentModule(C1208680hRv bizProcessor, int i, ViewGroup.LayoutParams layoutParams, InterfaceC1208750hS2 interfaceC1208750hS2) {
        super(i, layoutParams);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        this.a = bizProcessor;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(interfaceC1208750hS2, (InterfaceC1208750hS2<Object, Object>) this, (BaseAiComponentModule<Object, Object>) 51));
    }
}
