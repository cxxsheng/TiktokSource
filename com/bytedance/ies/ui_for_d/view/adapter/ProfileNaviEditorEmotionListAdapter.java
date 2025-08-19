package com.bytedance.ies.ui_for_d.view.adapter;

import X.C0QT4;
import X.C0R3Y;
import X.C2186201AaV;
import X.C2186261Aab;
import X.C2186721AbL;
import X.C2186741AbN;
import X.C2187041Abr;
import X.InterfaceC2186311Aag;
import Y.ACListenerS9S0201000_16;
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
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes42.dex */
public final class ProfileNaviEditorEmotionListAdapter extends RecyclerView.Adapter<C2186201AaV> {
    public final List<? extends InterfaceC2186311Aag> a;
    public final C0QT4 b;
    public final Fragment c;
    public final String d;
    public int e;
    public final Lazy f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size() + 2;
    }

    public static boolean LLLLIL(InterfaceC2186311Aag interfaceC2186311Aag) {
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) != null && Intrinsics.areEqual(interfaceC2186311AagLIZJ.getKey(), interfaceC2186311Aag.getKey())) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == this.a.size() + 1) {
            return 2;
        }
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b75, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C2186201AaV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b72, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C2186201AaV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C2186201AaV holder = (C2186201AaV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0) {
            InterfaceC2186311Aag interfaceC2186311Aag = this.a.get(i - 1);
            boolean zLLLLIL = LLLLIL(interfaceC2186311Aag);
            if (interfaceC2186311Aag != null) {
                String strLIZIZ = interfaceC2186311Aag.LIZIZ();
                View view = holder.a;
                if (zLLLLIL) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                view.setVisibility(i2);
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(strLIZIZ));
                lightenImageRequestBuilderLIZJ.with(holder.b.getContext());
                lightenImageRequestBuilderLIZJ.into(holder.b);
                lightenImageRequestBuilderLIZJ.display();
                String strLIZ = C2186721AbL.LIZ(interfaceC2186311Aag.LIZ());
                if (strLIZ != null) {
                    holder.c.setText(strLIZ);
                }
            }
            if (((ProfileNaviEditorState) ((BaseJediViewModel) this.f.getValue()).Yk1(this.c)).isDownLoading() && i == this.e) {
                holder.h2(true);
            } else {
                holder.h2(false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0201000_16(this, i, holder, 4));
            return;
        }
        if (holder.getItemViewType() == 2) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (C2186261Aab.LIZ()) {
                marginLayoutParams.height = (int) C0R3Y.LIZ(120.0f);
            } else {
                marginLayoutParams.height = (int) C0R3Y.LIZ(30.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
            return;
        }
        if (holder.getItemViewType() != 1) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.height = (int) C0R3Y.LIZ(9.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams2);
    }

    public ProfileNaviEditorEmotionListAdapter(List<? extends InterfaceC2186311Aag> effects, C0QT4 listener, Fragment fragment, String categoryKey) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.a = effects;
        this.b = listener;
        this.c = fragment;
        this.d = categoryKey;
        this.e = -1;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 105));
        this.f = lazy;
        ((BaseJediViewModel) lazy.getValue()).Zk1(fragment, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.adapter.ProfileNaviEditorEmotionListAdapter.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviEditorState) obj).getUpdateCategoryKey();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviEditorState) obj).setUpdateCategoryKey((String) obj2);
            }
        }, new SubscriptionConfig(), new ALambdaS930S0100000_46(this, 60));
    }
}
