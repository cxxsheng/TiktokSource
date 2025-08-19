package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import X.C0SOF;
import X.C1396110mKE;
import Y.ACListenerS3S0201000_4;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BrushListAdapter extends RecyclerView.Adapter<BrushItemViewHolder> {
    public final Function1<C1396110mKE, Unit> a;
    public final Function1<C1396110mKE, Boolean> b;
    public List<C1396110mKE> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1396110mKE> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public static final class BrushItemViewHolder extends RecyclerView.ViewHolder {
        public boolean a;
        public final Lazy b;
        public final Lazy c;
        public final SimpleDraweeView d;
        public final ImageView e;

        public final void h2() {
            if (this.a) {
                ((Animation) this.c.getValue()).cancel();
                this.a = false;
                SimpleDraweeView simpleDraweeView = this.d;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(0);
                }
                ImageView imageView = this.e;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrushItemViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(itemView, 1172));
            this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(447));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mn__res_0x7f0a5569);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mn__res_0x7f0a556a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BrushListAdapter(Function1<? super C1396110mKE, Unit> itemClick, Function1<? super C1396110mKE, Boolean> isDownloaded) {
        Intrinsics.checkNotNullParameter(itemClick, "itemClick");
        Intrinsics.checkNotNullParameter(isDownloaded, "isDownloaded");
        this.a = itemClick;
        this.b = isDownloaded;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d05b8, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new BrushItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1396110mKE c1396110mKE;
        BrushItemViewHolder holder = (BrushItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C1396110mKE> list = this.c;
        if (list != null && (c1396110mKE = (C1396110mKE) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            if (c1396110mKE.LIZJ) {
                holder.itemView.setBackgroundResource(R.drawable.__res_0x7f080e5b);
                if (!this.b.invoke(c1396110mKE).booleanValue()) {
                    holder.a = true;
                    SimpleDraweeView simpleDraweeView = holder.d;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                    ImageView imageView = holder.e;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    ImageView imageView2 = holder.e;
                    Object value = holder.b.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    imageView2.setImageDrawable((Drawable) value);
                    holder.e.startAnimation((Animation) holder.c.getValue());
                } else {
                    holder.h2();
                    SimpleDraweeView simpleDraweeView2 = holder.d;
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUri(c1396110mKE.LIZIZ.getIcon_url().getUri());
                    urlModel.setUrlList(c1396110mKE.LIZIZ.getIcon_url().getUrl_list());
                    AVFrescoHelper.bindImage(simpleDraweeView2, urlModel, C0SOF.LIZ(44), C0SOF.LIZ(44));
                }
            } else {
                holder.h2();
                holder.itemView.setBackgroundResource(R.color.transparent);
                SimpleDraweeView simpleDraweeView3 = holder.d;
                UrlModel urlModel2 = new UrlModel();
                urlModel2.setUri(c1396110mKE.LIZIZ.getIcon_url().getUri());
                urlModel2.setUrlList(c1396110mKE.LIZIZ.getIcon_url().getUrl_list());
                AVFrescoHelper.bindImage(simpleDraweeView3, urlModel2, C0SOF.LIZ(44), C0SOF.LIZ(44));
            }
            holder.itemView.setContentDescription(c1396110mKE.LIZIZ.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS3S0201000_4(i, this, c1396110mKE, 20));
        }
    }
}
