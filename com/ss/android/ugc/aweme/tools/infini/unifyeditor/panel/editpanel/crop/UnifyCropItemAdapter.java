package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop;

import X.C767620Tx7;
import X.C817760Vvn;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UnifyCropItemAdapter extends RecyclerView.Adapter<CropRatioViewHolder> {
    public final List<C767620Tx7> a;
    public final Function2<Integer, C767620Tx7, Unit> b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final class CropRatioViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final /* synthetic */ UnifyCropItemAdapter d;

        public final ViewGroup h2() {
            Object value = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ViewGroup) value;
        }

        public final SimpleDraweeView i2() {
            Object value = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (SimpleDraweeView) value;
        }

        public final TextView j2() {
            Object value = this.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CropRatioViewHolder(UnifyCropItemAdapter unifyCropItemAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.d = unifyCropItemAdapter;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 444));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 443));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 442));
            j2().setHorizontalFadingEdgeEnabled(true);
            TextView textViewJ2 = j2();
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textViewJ2.setFadingEdgeLength((int) UIUtils.dip2Px(context, 4.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(h2(), new ACListenerS16S0200000_2(unifyCropItemAdapter, this, 1177));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnifyCropItemAdapter(List<C767620Tx7> dataList, Function2<? super Integer, ? super C767620Tx7, Unit> onIndexClickListener) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(onIndexClickListener, "onIndexClickListener");
        this.a = dataList;
        this.b = onIndexClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d440c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new CropRatioViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        CropRatioViewHolder holder = (CropRatioViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C767620Tx7 c767620Tx7 = holder.d.a.get(i);
        holder.j2().setText(c767620Tx7.LIZIZ);
        holder.h2().setContentDescription(c767620Tx7.LIZLLL);
        holder.i2().setScaleType(ImageView.ScaleType.FIT_CENTER);
        holder.i2().setImageResource(c767620Tx7.LIZ);
        if (i == holder.d.c) {
            holder.j2().setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f062495));
            holder.i2().setAlpha(1.0f);
            holder.h2().setSelected(true);
        } else {
            holder.j2().setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f062496));
            holder.i2().setAlpha(0.75f);
            holder.h2().setSelected(false);
        }
    }
}
