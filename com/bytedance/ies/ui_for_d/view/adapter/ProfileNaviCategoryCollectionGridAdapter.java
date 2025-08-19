package com.bytedance.ies.ui_for_d.view.adapter;

import X.C2186121AaN;
import X.C2187141Ac1;
import X.InterfaceC1033200cst;
import X.InterfaceC2186101AaL;
import Y.ACListenerS37S0200000_24;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes42.dex */
public final class ProfileNaviCategoryCollectionGridAdapter extends RecyclerView.Adapter<C2186121AaN> {
    public List<C2187141Ac1> a;
    public final InterfaceC1033200cst b;
    public final Function1<InterfaceC2186101AaL, Boolean> c;
    public final Fragment d;
    public final Lazy e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b78, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C2186121AaN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C2186121AaN holder = (C2186121AaN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2187141Ac1 c2187141Ac1 = this.a.get(i);
        String thumbnail = c2187141Ac1.LIZIZ;
        boolean zBooleanValue = this.c.invoke(c2187141Ac1).booleanValue();
        holder.getClass();
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        View view = holder.b;
        if (zBooleanValue) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(thumbnail));
        lightenImageRequestBuilderLIZJ.with(holder.a.getContext());
        lightenImageRequestBuilderLIZJ.into(holder.a);
        lightenImageRequestBuilderLIZJ.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS37S0200000_24(c2187141Ac1, this, 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileNaviCategoryCollectionGridAdapter(List<C2187141Ac1> collections, InterfaceC1033200cst listener, Function1<? super InterfaceC2186101AaL, Boolean> isSelectedPredicate, Fragment fragment, String categoryKey) {
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(isSelectedPredicate, "isSelectedPredicate");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.a = collections;
        this.b = listener;
        this.c = isSelectedPredicate;
        this.d = fragment;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 102));
        this.e = lazy;
        ((BaseJediViewModel) lazy.getValue()).Zk1(fragment, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviCategoryCollectionGridAdapter.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getUpdateCategoryKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setUpdateCategoryKey((String) obj2);
            }
        }, new SubscriptionConfig(), AFLambdaS405S0000000_46.get$arr$(61));
    }
}
