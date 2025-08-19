package com.ss.android.ugc.aweme.mate.matelist.list.ui.holder;

import X.C19375010kL;
import X.C19375210kN;
import X.C375070EgQ;
import android.view.View;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateListItemHolder extends MateListBasicItemHolder {
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 438));

    @Override // com.ss.android.ugc.aweme.mate.matelist.list.ui.holder.MateListBasicItemHolder
    public final View h2(C19375010kL config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ((C19375210kN) this.h.getValue()).LIZIZ(config);
        return (View) this.h.getValue();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C375070EgQ item = (C375070EgQ) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.j2(item, i, list);
        ((C19375210kN) this.h.getValue()).LIZ(item, i, i2(item.LIZ));
    }
}
