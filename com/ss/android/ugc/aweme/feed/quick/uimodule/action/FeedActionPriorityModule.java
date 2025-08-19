package com.ss.android.ugc.aweme.feed.quick.uimodule.action;

import X.InterfaceC816630Vty;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class FeedActionPriorityModule extends FeedEntryModule implements InterfaceC816630Vty {
    public FeedActionPriorityModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        QUIAction qUIActionHandleConflict = super.handleConflict(conflictModule, qModel);
        if (qUIActionHandleConflict != QUIAction.SHOW && qUIActionHandleConflict != QUIAction.REPLACE) {
            LJJIIJ(qModel, true);
            FeedEntryModule.LJIIZILJ(this, qModel);
        } else {
            LJJIIJZLJL(qModel);
            Iterator<QUIModule> it = conflictModule.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                QUIModule next = it.next();
                if (next instanceof FeedEntryModule) {
                    FeedEntryModule.LJIIZILJ(next, qModel);
                }
            }
        }
        return qUIActionHandleConflict;
    }
}
