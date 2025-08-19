package com.ss.android.ugc.aweme.mate.matelist.search.ui;

import X.C08CP;
import X.C19375010kL;
import X.C19406110pM;
import X.C375070EgQ;
import X.C556160Lkp;
import android.view.View;
import com.ss.android.ugc.aweme.mate.matelist.list.ui.holder.MateListBasicItemHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateListSearchItemHolder extends MateListBasicItemHolder {
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 441));

    @Override // com.ss.android.ugc.aweme.mate.matelist.list.ui.holder.MateListBasicItemHolder
    public final View h2(C19375010kL config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C19406110pM c19406110pM = (C19406110pM) this.h.getValue();
        c19406110pM.getClass();
        C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS922S0100000_38(config, 577)), c19406110pM.e);
        return (View) this.h.getValue();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C375070EgQ item = (C375070EgQ) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.j2(item, i, list);
        ((C19406110pM) this.h.getValue()).LIZ(item, i);
    }
}
