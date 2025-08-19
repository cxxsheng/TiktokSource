package com.ss.android.ugc.aweme.mix.refactor.dialog.holder;

import X.C094Z;
import X.C0JXY;
import X.C1034310cug;
import X.C1034320cuh;
import X.C1699210uD6;
import X.C1699430uDS;
import X.C1HGI;
import X.InterfaceC1220630hlC;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS37S0200000_24;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CompilationListRecHolder extends C1034320cuh {
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11308m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public C1034310cug q;
    public WrapLinearLayoutManager r;
    public Aweme s;

    public final void i2() {
        Drawable drawable;
        Drawable drawableMutate;
        Drawable background;
        Drawable drawableMutate2;
        TextView textView = (TextView) this.e.getValue();
        if (textView != null) {
            textView.setTextColor(this.d);
        }
        TextView textView2 = (TextView) this.h.getValue();
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        }
        TextView textView3 = (TextView) this.i.getValue();
        if (textView3 != null) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        }
        View view = (View) this.i.getValue();
        if (view != null && (background = view.getBackground()) != null && (drawableMutate2 = background.mutate()) != null) {
            DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.BGInput));
        }
        TextView textView4 = (TextView) this.j.getValue();
        if (textView4 != null) {
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        }
        TextView textView5 = (TextView) this.o.getValue();
        if (textView5 != null) {
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        }
        TextView textView6 = (TextView) this.n.getValue();
        if (textView6 != null) {
            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        }
        View view2 = (View) this.p.getValue();
        if (view2 != null) {
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600fc));
        }
        ImageView imageView = (ImageView) this.k.getValue();
        if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawableMutate = drawable.mutate()) != null) {
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060198));
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [X.0cug, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter] */
    public final void j2(final Aweme aweme) {
        String uid;
        long j;
        final int size;
        Drawable drawable;
        Drawable drawableMutate;
        MixStruct mixStructZk1;
        User user;
        if (!this.a.LJI.night()) {
            i2();
        }
        if (aweme == null) {
            return;
        }
        this.s = aweme;
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo == null) {
            return;
        }
        C094Z.LIZLLL((TextView) this.e.getValue(), 15.0f, 1.15f, 1.3f);
        C094Z.LIZLLL((TextView) this.h.getValue(), 15.0f, 1.15f, 1.3f);
        C094Z.LIZLLL((TextView) this.j.getValue(), 12.0f, 1.15f, 1.3f);
        String uid2 = null;
        C094Z.LIZIZ((View) this.k.getValue(), 12, 12, 1.15f, 1.3f);
        TextView textView = (TextView) this.h.getValue();
        if (textView != null) {
            textView.setText(mixInfo.mixName);
        }
        View view = (View) this.g.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS37S0200000_24(this, aweme, 61));
        }
        View view2 = (View) this.i.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS37S0200000_24(this, aweme, 62));
        }
        C1699210uD6 c1699210uD6H2 = this.b.CV().H2();
        if (c1699210uD6H2 != null && (mixStructZk1 = c1699210uD6H2.Zk1()) != null && (user = mixStructZk1.author) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        User user2 = mixInfo.author;
        if (user2 != null) {
            uid2 = user2.getUid();
        }
        if (Intrinsics.areEqual(uid, uid2)) {
            View view3 = (View) this.i.getValue();
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View view4 = (View) this.i.getValue();
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        MixStatisStruct mixStatisStruct = mixInfo.statis;
        final long j2 = 0;
        if (mixStatisStruct != null) {
            j = mixStatisStruct.playVV;
            j2 = mixStatisStruct.updatedToEpisode;
        } else {
            j = 0;
        }
        TextView textView2 = (TextView) this.j.getValue();
        if (textView2 != null) {
            textView2.setText(this.b.getString(R.string.__res_0x7f115d6a, C1HGI.LIZIZ(j), String.valueOf(j2)));
        }
        View view5 = (View) this.j.getValue();
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS16S0200000_2(this, aweme, 802));
        }
        View view6 = (View) this.k.getValue();
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS16S0200000_2(this, aweme, 803));
        }
        ImageView imageView = (ImageView) this.k.getValue();
        if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawableMutate = drawable.mutate()) != null && this.a.LIZ.isDialog()) {
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060291));
        }
        List<Aweme> list = aweme.recommendCompilationList;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (j2 <= size) {
            String string = this.b.getString(R.string.__res_0x7f115d87);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView3 = (TextView) this.n.getValue();
            if (textView3 != null) {
                textView3.setText(string);
            }
        } else {
            String string2 = this.b.getString(R.string.__res_0x7f115d86);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TextView textView4 = (TextView) this.n.getValue();
            if (textView4 != null) {
                textView4.setText(string2);
            }
        }
        final ScrollToOpenLayout scrollToOpenLayout = (ScrollToOpenLayout) this.l.getValue();
        if (scrollToOpenLayout != null) {
            scrollToOpenLayout.setEnable(true);
            scrollToOpenLayout.setOnScrollToEndListener(new InterfaceC1220630hlC() { // from class: X.0uE4
                @Override // X.InterfaceC1220630hlC
                public final void LJII() {
                    if (j2 > size) {
                        C559490LqC.LIZIZ(50L);
                        this.h2(scrollToOpenLayout, aweme, "slide_compilation_more");
                    }
                }
            });
        }
        if (this.q == null) {
            final C1699430uDS c1699430uDS = this.a;
            final CompilationListFragment compilationListFragment = this.b;
            ?? r3 = new BaseAdapter<Aweme>(c1699430uDS, compilationListFragment) { // from class: X.0cug
                public final C1699430uDS x;
                public final CompilationListFragment y;

                {
                    Intrinsics.checkNotNullParameter(c1699430uDS, "config");
                    Intrinsics.checkNotNullParameter(compilationListFragment, "component");
                    this.x = c1699430uDS;
                    this.y = compilationListFragment;
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a1a, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1070500dr3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.y);
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    Aweme aweme2;
                    if (viewHolder instanceof C1070500dr3) {
                        C1070500dr3 c1070500dr3 = (C1070500dr3) viewHolder;
                        List<T> list2 = this.mItems;
                        ViewGroup.MarginLayoutParams marginLayoutParams = null;
                        if (list2 != 0 && i >= 0 && i < list2.size()) {
                            aweme2 = (Aweme) this.mItems.get(i);
                        } else {
                            aweme2 = null;
                        }
                        c1070500dr3.i2(aweme2);
                        if (i == getItemCount() - 1) {
                            ViewGroup.LayoutParams layoutParams = c1070500dr3.itemView.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.setMarginEnd(UnitUtils.dp2px(16.0d));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1070500dr3.itemView, marginLayoutParams);
                            return;
                        }
                        c1070500dr3.getClass();
                    }
                }
            };
            r3.setShowFooter(false);
            this.q = r3;
            RecyclerView recyclerView = (RecyclerView) this.f11308m.getValue();
            if (recyclerView != null) {
                recyclerView.setAdapter(this.q);
            }
        }
        if (this.r == null) {
            this.r = new WrapLinearLayoutManager(this.itemView.getContext(), 0);
            RecyclerView recyclerView2 = (RecyclerView) this.f11308m.getValue();
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(this.r);
            }
        }
        C1034310cug c1034310cug = this.q;
        if (c1034310cug != null) {
            c1034310cug.setData(aweme.recommendCompilationList);
        }
        C1034310cug c1034310cug2 = this.q;
        if (c1034310cug2 != null) {
            c1034310cug2.notifyDataSetChanged();
        }
    }

    public final void h2(View view, Aweme aweme, String str) {
        C0JXY c0jxy = this.a.LJIIJ;
        if (c0jxy != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_method", str);
            c0jxy.zC(view, aweme, "recommend_more", linkedHashMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationListRecHolder(View view, C1699430uDS config, CompilationListFragment component) {
        super(view, config, component);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(component, "component");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 581));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 589));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 531));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 582));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 591));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 580));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 594));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 592));
        this.f11308m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 593));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 578));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 579));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 590));
    }
}
