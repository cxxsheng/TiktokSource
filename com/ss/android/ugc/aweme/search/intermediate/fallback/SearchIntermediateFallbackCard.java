package com.ss.android.ugc.aweme.search.intermediate.fallback;

import X.C05WA;
import X.C09B3;
import X.C0Z1N;
import X.C0Z1O;
import X.C1168140gOX;
import X.C1322404zj;
import X.C894550YwM;
import X.InterfaceC894400Yw7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper;
import com.ss.android.ugc.aweme.search.intermediate.AbsSearchIntermediateCachalotCard;
import com.ss.android.ugc.aweme.search.intermediate.fallback.SearchIntermediateFallbackCard;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchIntermediateFallbackCard extends AbsSearchIntermediateCachalotCard {
    public final CachalotContext c;
    public final ViewGroup d;
    public final Lazy e;
    public final View f;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.f;
    }

    public static void LJJLIIIJJI(FragmentActivity fragmentActivity) {
        C0Z1O c0z1oLIZ = C0Z1N.LIZ(fragmentActivity);
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI == null) {
            return;
        }
        C09B3<List<SearchHistory>> c09b3 = c0z1oLIZ.a;
        SearchHistoryHelper.INSTANCE.getClass();
        c09b3.setValue(SearchHistoryHelper.LIZ(searchEnterParamLJIJJLI));
        C09B3<Boolean> c09b32 = c0z1oLIZ.b;
        Boolean bool = Boolean.FALSE;
        c09b32.setValue(bool);
        c0z1oLIZ.c.setValue(bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchIntermediateFallbackCard(CachalotContext cachalotContext, ViewGroup parent) {
        super(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.c = cachalotContext;
        this.d = parent;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 984));
        this.e = lazy;
        View itemView = ((RecyclerView.ViewHolder) lazy.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.f = itemView;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        final FragmentActivity fragmentActivity;
        C09B3<Boolean> c09b3;
        C09B3<Boolean> c09b32;
        C09B3<List<SearchHistory>> c09b33;
        C09B3<List<SearchHistory>> c09b34;
        List<SearchHistory> value;
        Context context = this.c.LIZJ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            LJJLIIIJJI(fragmentActivity);
            C05WA c05wa = (C05WA) this.e.getValue();
            c05wa.getClass();
            C0Z1O c0z1oLIZ = C0Z1N.LIZ(fragmentActivity);
            c05wa.n = c0z1oLIZ;
            if (c0z1oLIZ != null && (c09b34 = c0z1oLIZ.a) != null && (value = c09b34.getValue()) != null) {
                c05wa.j = value;
            }
            c05wa.i2(fragmentActivity);
            C0Z1O c0z1o = c05wa.n;
            if (c0z1o != null && (c09b33 = c0z1o.a) != null) {
                c09b33.observe(fragmentActivity, new C1322404zj(new ALambdaS475S0200000_2(c05wa, fragmentActivity, 49)));
            }
            C0Z1O c0z1o2 = c05wa.n;
            if (c0z1o2 != null && (c09b32 = c0z1o2.b) != null) {
                c09b32.observe(fragmentActivity, new C1322404zj(new ALambdaS475S0200000_2(c05wa, fragmentActivity, 50)));
            }
            C0Z1O c0z1o3 = c05wa.n;
            if (c0z1o3 != null && (c09b3 = c0z1o3.c) != null) {
                c09b3.observe(fragmentActivity, new C1322404zj(new ALambdaS475S0200000_2(c05wa, fragmentActivity, 51)));
            }
            this.c.LJII(C894550YwM.class, new InterfaceC894400Yw7<C894550YwM>() { // from class: X.0YwL
                @Override // X.InterfaceC894400Yw7
                public void onEvent(C894550YwM event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (Intrinsics.areEqual(event.LIZ.getName(), "searchTransferRefresh")) {
                        SearchIntermediateFallbackCard searchIntermediateFallbackCard = this.LIZ;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        searchIntermediateFallbackCard.getClass();
                        SearchIntermediateFallbackCard.LJJLIIIJJI(fragmentActivity2);
                    }
                }
            });
        }
    }
}
