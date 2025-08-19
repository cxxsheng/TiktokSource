package com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems;

import X.AbstractC767830TxS;
import X.C767950Txe;
import com.bytedance.als.ui.UIStateComponent;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class BaseUnifyEditorFunctionalItemContainerComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<AbstractC767830TxS, Unit> {
    public BaseUnifyEditorFunctionalItemContainerComponent$sceneActions$1$1(Object obj) {
        super(1, obj, BaseUnifyEditorFunctionalItemContainerComponent.class, "onItemClick", "onItemClick(Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/functionalitems/UnifyEditorFunctionalItemID;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC767830TxS abstractC767830TxS) {
        invoke2(abstractC767830TxS);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC767830TxS p0) {
        Object next;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Iterator<T> it = ((C767950Txe) ((UIStateComponent) this.receiver).getState()).LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbsUnifyEditorFunctionalItem) next).LJII(), p0)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbsUnifyEditorFunctionalItem absUnifyEditorFunctionalItem = (AbsUnifyEditorFunctionalItem) next;
        if (absUnifyEditorFunctionalItem != null) {
            absUnifyEditorFunctionalItem.LIZLLL();
        }
    }
}
