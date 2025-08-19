package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import X.C1B52;
import X.C1B5T;
import X.C1B5U;
import X.C1B5X;
import X.C1B5Y;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NewUserDidInsertDataCreator implements C1B5X {
    @Override // X.C1B5X
    public final boolean LIZ(C1B5T insertEvent) {
        Intrinsics.checkNotNullParameter(insertEvent, "insertEvent");
        if (insertEvent.LIZ == InsertType.NEW_USER_DID_INSERT) {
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
        List listTake = CollectionsKt___CollectionsKt.take(insertEvent.LIZIZ, 4);
        int i = insertEvent.LIZJ;
        if (i < 0 || i >= list.size()) {
            i = 0;
        }
        arrayList.addAll(i, listTake);
        C1B5U c1b5u = new C1B5U(insertEvent.LIZ, arrayList, listTake);
        c1b5u.LIZLLL = new ALambdaS571S0200000_46(viewModel, c1b5u, 79);
        c1b5u.LJFF = AFLambdaS344S0000000_46.get$arr$(423);
        c1b5u.LJ = new ALambdaS897S0100000_13(listTake, (List<? extends IBaseConfig>) 577);
        return c1b5u;
    }
}
