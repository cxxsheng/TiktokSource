package com.bytedance.ies.ezlist.adapter.multi.holder;

import X.C0X20;
import X.C0X2O;
import X.C850910XJm;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HolderTypePoll {
    public final List<C850910XJm> LIZ = new ArrayList();

    public final <T> void register(Class<T> itemType, Class<? extends EzViewHolder<T>> holderType, C0X20<T> c0x20) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(holderType, "holderType");
        Lazy lazy = C0X2O.LIZ;
        if (c0x20 == null) {
            c0x20 = new C0X20() { // from class: X.0XJq
                @Override // X.C0X20
                public final boolean match(Object obj) {
                    return true;
                }
            };
        }
        List<C850910XJm> list = this.LIZ;
        Intrinsics.checkNotNull(c0x20, "null cannot be cast to non-null type com.bytedance.ies.ezlist.adapter.multi.holder.TypeMatcher<kotlin.Any>");
        ((ArrayList) list).add(new C850910XJm(itemType, holderType, c0x20));
    }
}
