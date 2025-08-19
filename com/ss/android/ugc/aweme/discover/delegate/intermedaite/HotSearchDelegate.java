package com.ss.android.ugc.aweme.discover.delegate.intermedaite;

import X.AbstractC1018040cUR;
import X.C1320900kMv;
import X.InterfaceC1320880kMt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HotSearchDelegate extends AbstractC1018040cUR<List<? extends Object>> {
    public final LifecycleOwner LIZ;
    public InterfaceC1320880kMt LIZIZ;
    public final Lazy LIZJ;

    public HotSearchDelegate() {
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(169));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HotSearchDelegate(SearchIntermediateFragment owner) {
        this();
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC1320880kMt interfaceC1320880kMt = this.LIZIZ;
        int i = C1320900kMv.i;
        return new C1320900kMv(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3048, parent, false), "hot_search_section_search", interfaceC1320880kMt);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List list;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Object obj2 = items.get(i);
        if (obj2 instanceof List) {
            list = (List) obj2;
        } else {
            list = null;
        }
        if (list == null || CollectionUtils.isEmpty(list) || !(list.get(0) instanceof HotSearchItem)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object items, List payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }
}
