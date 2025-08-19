package com.ss.android.ugc.aweme.poi.ui.upload;

import X.C2237908j0;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiUploadImgPreviewAdapter extends RecyclerView.Adapter<PoiUploadImgPreviewViewHolder> {
    public PoiBundle a;
    public final boolean b = true;
    public final List<String> c = new ArrayList();
    public Function1<? super Integer, Unit> d;
    public final MutableLiveData<Boolean> e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public PoiUploadImgPreviewAdapter() {
        new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        this.e = new MutableLiveData<>(Boolean.TRUE);
        this.f = 12;
    }

    public final void LLLLIL() {
        boolean z;
        if (getItemCount() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(this.e.getValue(), Boolean.valueOf(z))) {
            this.e.setValue(Boolean.valueOf(z));
        }
    }

    public final void LLLLJI(final List<String> newPhotos) {
        Intrinsics.checkNotNullParameter(newPhotos, "newPhotos");
        final List<String> list = this.c;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, newPhotos) { // from class: X.08iz
            public final List<String> a;
            public final List<String> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list, "oldPhotos");
                Intrinsics.checkNotNullParameter(newPhotos, "newPhotos");
                this.a = list;
                this.b = newPhotos;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(newPhotos);
        Function1<? super Integer, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(((ArrayList) this.c).size()));
        }
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        LLLLIL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d294f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new PoiUploadImgPreviewViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class PoiUploadImgPreviewViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final AppCompatImageView b;
        public final Function1<View, Unit> c;
        public final /* synthetic */ PoiUploadImgPreviewAdapter d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiUploadImgPreviewViewHolder(PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.d = poiUploadImgPreviewAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_a_res_0x7f0a8541);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_b_res_0x7f0a8542);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.c = new ALambdaS227S0300000_4(poiUploadImgPreviewAdapter, itemView, this, 33);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PoiUploadImgPreviewViewHolder holder = (PoiUploadImgPreviewViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(holder.d.c, holder.getAdapterPosition());
        if (str != null) {
            SmartImageView smartImageView = holder.a;
            FrescoHelper.LJIIIZ(smartImageView, str, UIUtils.getScreenWidth(smartImageView.getContext()) / 4, UIUtils.getScreenWidth(holder.a.getContext()) / 4);
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C2237908j0.LIZ(itemView);
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS16S0200000_2(itemView2, holder.c, 891));
            AppCompatImageView appCompatImageView = holder.b;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS4S0300000_2(appCompatImageView, holder, holder.d, 142));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull(payloads), Boolean.FALSE)) {
            super.onBindViewHolder(holder, i, payloads);
        }
    }
}
