package com.ss.android.ugc.aweme.kiwi.presenter;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class QGroupPresenter2 extends QGroupPresenter implements QIMust {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        Iterator<QIPresenter> it = getPresenters().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            QIPresenter next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            QIPresenter qIPresenter = next;
            if (qIPresenter instanceof QIMust) {
                ((QIMust) qIPresenter).mustUnbind();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        Iterator<QIPresenter> it = getPresenters().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            QIPresenter next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            QIPresenter qIPresenter = next;
            if (qIPresenter instanceof QIMust) {
                ((QIMust) qIPresenter).mustBind(qModel, qUIManager);
            }
        }
    }
}
