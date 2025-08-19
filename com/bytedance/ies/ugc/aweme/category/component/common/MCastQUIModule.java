package com.bytedance.ies.ugc.aweme.category.component.common;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class MCastQUIModule<Model extends QModel> extends QUIModule {
    public abstract int LJIIZILJ(Model model);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean isOnly(QModel qModel) {
        return false;
    }

    public MCastQUIModule(int i) {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            qModel = null;
        }
        return LJIIZILJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type Model of com.bytedance.ies.ugc.aweme.category.component.common.MCastQUIModule");
        return QUIAction.NONE;
    }
}
