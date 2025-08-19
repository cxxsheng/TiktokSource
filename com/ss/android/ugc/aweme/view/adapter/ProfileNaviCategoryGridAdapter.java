package com.ss.android.ugc.aweme.view.adapter;

import X.C2186071AaI;
import X.C2186131AaO;
import X.C963230b42;
import X.InterfaceC1033200cst;
import X.InterfaceC2186101AaL;
import X.InterfaceC2186311Aag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes42.dex */
public final class ProfileNaviCategoryGridAdapter extends RecyclerView.Adapter<C2186071AaI> {
    public List<C2186131AaO> a;
    public List<? extends InterfaceC2186311Aag> b;
    public final InterfaceC1033200cst c;
    public final Function1<InterfaceC2186101AaL, Boolean> d;
    public final Fragment e;
    public final String f;
    public int g;
    public final Lazy h;
    public final Lazy i;

    public final ProfileNaviEditorViewModel LLLLIL() {
        return (ProfileNaviEditorViewModel) this.i.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size() + this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b78, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C2186071AaI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0209  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r25, int r26) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.adapter.ProfileNaviCategoryGridAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileNaviCategoryGridAdapter(List<C2186131AaO> inspirations, List<? extends InterfaceC2186311Aag> effects, InterfaceC1033200cst listener, Function1<? super InterfaceC2186101AaL, Boolean> isSelectedPredicate, Fragment fragment, String categoryKey) {
        Intrinsics.checkNotNullParameter(inspirations, "inspirations");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(isSelectedPredicate, "isSelectedPredicate");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.a = inspirations;
        this.b = effects;
        this.c = listener;
        this.d = isSelectedPredicate;
        this.e = fragment;
        this.f = categoryKey;
        this.g = -1;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 996));
        this.h = lazy;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 995));
        ((BaseJediViewModel) lazy.getValue()).Zk1(fragment, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.view.adapter.ProfileNaviCategoryGridAdapter.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getUserStuffResponse();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setUserStuffResponse((C963230b42) obj2);
            }
        }, new SubscriptionConfig(), new ALambdaS930S0100000_46(this, 765));
    }
}
