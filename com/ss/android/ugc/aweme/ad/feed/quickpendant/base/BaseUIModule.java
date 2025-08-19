package com.ss.android.ugc.aweme.ad.feed.quickpendant.base;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class BaseUIModule extends QUIModule {
    public QGroupPresenter a;

    public abstract List<BasePendantPresenter> LJIIZILJ();

    public BaseUIModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (this.a == null) {
            QGroupPresenter qGroupPresenter = new QGroupPresenter();
            Iterator<BasePendantPresenter> it = LJIIZILJ().iterator();
            while (it.hasNext()) {
                qGroupPresenter.add(it.next());
            }
            this.a = qGroupPresenter;
        }
        QGroupPresenter qGroupPresenter2 = this.a;
        if (qGroupPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupPresenter");
            return null;
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public int visibility(QModel qModel) {
        Iterator<BasePendantPresenter> it = LJIIZILJ().iterator();
        while (it.hasNext()) {
            if (it.next().V(qModel)) {
                return 0;
            }
        }
        return 8;
    }
}
