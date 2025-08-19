package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import X.C1B52;
import X.C1B5T;
import X.C1B5U;
import X.C1B5X;
import X.C1B5Y;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS319S0300000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class PublishInsertDataCreator implements C1B5X {
    @Override // X.C1B5X
    public final boolean LIZ(C1B5T insertEvent) {
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
        if (insertEvent.LIZ == InsertType.PUBLISH_INSERT) {
            return true;
        }
        return false;
    }

    @Override // X.C1B5X
    public final void LIZIZ(RecyclerView recyclerView, int i) {
        C1B5Y.LIZIZ(recyclerView, i);
    }

    @Override // X.C1B5X
    public final C1B5U LIZJ(C1B52 viewModel, C1B5T insertEvent) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
        List<C2Model> list = viewModel.al1().LIZJ;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Ref.IntRef intRef = new Ref.IntRef();
        int i = insertEvent.LIZJ;
        intRef.element = i;
        if (i < 0 || i >= list.size()) {
            intRef.element = 0;
        }
        arrayList.addAll(intRef.element, insertEvent.LIZIZ);
        C1B5U c1b5u = new C1B5U(insertEvent.LIZ, arrayList, insertEvent.LIZIZ);
        c1b5u.LIZLLL = new ALambdaS319S0300000_46(insertEvent, viewModel, c1b5u, 15);
        c1b5u.LJ = new ALambdaS518S0200000_46(intRef, this, 132);
        return c1b5u;
    }
}
