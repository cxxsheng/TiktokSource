package com.ss.android.ugc.aweme.adjust.ui;

import X.C674970QSu;
import X.InterfaceC1370120leJ;
import X.InterfaceC2182791AOc;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ImageCutRatioChooseAdapter extends RecyclerView.Adapter<RatioViewHolder> implements InterfaceC2182791AOc {
    public final Function2<InterfaceC1370120leJ, Integer, Unit> a;
    public final List<InterfaceC1370120leJ> b;
    public int c;
    public int d;

    @Override // X.InterfaceC2182791AOc
    public final int LLLIL() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final class RatioViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final Lazy e;
        public final Lazy f;
        public final /* synthetic */ ImageCutRatioChooseAdapter g;

        public final StyleTextView h2() {
            Object value = this.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (StyleTextView) value;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RatioViewHolder(ImageCutRatioChooseAdapter imageCutRatioChooseAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.g = imageCutRatioChooseAdapter;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 109));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 107));
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 108));
            this.c = lazy;
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 106));
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(itemView, 15));
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 98));
            h2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f061c3a));
            h2().setHorizontalFadingEdgeEnabled(true);
            StyleTextView styleTextViewH2 = h2();
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            styleTextViewH2.setFadingEdgeLength((int) UIUtils.dip2Px(context, 4.0f));
            Object value = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS16S0200000_2(this, imageCutRatioChooseAdapter, 304));
        }
    }

    @Override // X.InterfaceC2182791AOc
    public final void LJJIJIIJIL(int i) {
        this.d = this.c;
        this.c = i;
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageCutRatioChooseAdapter(Function2<? super InterfaceC1370120leJ, ? super Integer, Unit> clickRatioChangeListener, List<InterfaceC1370120leJ> data) {
        Intrinsics.checkNotNullParameter(clickRatioChangeListener, "clickRatioChangeListener");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = clickRatioChangeListener;
        this.b = data;
        this.d = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e0e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new RatioViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Boolean boolValueOf;
        RatioViewHolder holder = (RatioViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1370120leJ interfaceC1370120leJ = holder.g.b.get(i);
        holder.h2().setText(interfaceC1370120leJ.getDesc());
        Object value = holder.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setContentDescription(interfaceC1370120leJ.LIZJ());
        Object value2 = holder.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((DraweeView) value2).setImageDrawable(holder.itemView.getResources().getDrawable(interfaceC1370120leJ.LIZ()));
        Object value3 = holder.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        boolean z = false;
        ((View) value3).setBackground(C674970QSu.LIZ(((Number) holder.f.getValue()).intValue(), ((Number) holder.f.getValue()).intValue(), 0));
        Object value4 = holder.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setBackground(null);
        holder.h2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f061c3a));
        if (i == holder.g.c) {
            z = true;
        }
        boolean zBooleanValue = Boolean.valueOf(z).booleanValue();
        holder.h2().setSelected(zBooleanValue);
        if (zBooleanValue && (boolValueOf = Boolean.valueOf(zBooleanValue)) != null) {
            boolValueOf.booleanValue();
            Object value5 = holder.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            Object value6 = holder.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            ((View) value5).setBackground((Drawable) value6);
            holder.h2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f061c03));
        }
    }
}
