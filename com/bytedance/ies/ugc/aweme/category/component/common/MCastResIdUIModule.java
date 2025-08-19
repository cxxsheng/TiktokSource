package com.bytedance.ies.ugc.aweme.category.component.common;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class MCastResIdUIModule<Model extends QModel> extends ResIdUIModule {
    public abstract int LJIJ(Model model);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean isOnly(QModel qModel) {
        return false;
    }

    public MCastResIdUIModule(int i) {
        super(-1, (ViewGroup.LayoutParams) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            qModel = null;
        }
        return LJIJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type Model of com.bytedance.ies.ugc.aweme.category.component.common.MCastResIdUIModule");
        return QUIAction.NONE;
    }
}
