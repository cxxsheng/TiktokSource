package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter;

import X.AbstractC1367260lZh;
import X.AbstractC540180L0j;
import X.C501180JeL;
import X.C528780Khl;
import X.C528790Khm;
import X.C528800Khn;
import X.C528820Khp;
import X.C540160L0h;
import X.C540170L0i;
import X.InterfaceC527800KgB;
import X.InterfaceC528870Khu;
import Y.ACListenerS10S0101000_6;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS3S0301000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.EcAssetItemViewHolder;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.SelectStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class EcAssetListSceneAdapter extends AbstractC1367260lZh<C528800Khn> {
    public final Context o;
    public final EcAssetListViewModel p;
    public final InterfaceC528870Khu q;
    public final InterfaceC527800KgB r;
    public final C528790Khm s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11207t;
    public boolean u;
    public boolean v;
    public final Lazy w;

    static {
        Reflection.getOrCreateKotlinClass(EcAssetListSceneAdapter.class).getSimpleName();
    }

    @Override // X.AbstractC1367260lZh, X.AbstractC1367000lZH
    public final int getBasicItemCount() {
        int size;
        List<T> list = this.f3277m;
        if (list != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        return size + (this.v ? 1 : 0);
    }

    public final List<C528800Khn> LLLLLILLIL() {
        Collection collection = this.f3277m;
        if (collection != null && !collection.isEmpty()) {
            Collection mItems = this.f3277m;
            Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
            ArrayList arrayList = new ArrayList();
            for (Object obj : mItems) {
                if (((C528800Khn) obj).LIZJ) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean LLLLLJIL(int i) {
        List<T> list = this.f3277m;
        if (list == 0 || i < 0 || i >= list.size()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1367260lZh
    public final void setData(List<C528800Khn> list) {
        if (this.v) {
            this.v = false;
            notifyItemRemoved(getBasicItemCount());
        }
        super.setData(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1367260lZh
    public final void LLLLLIL(List<C528800Khn> list) {
        int i;
        this.f3277m = list;
        if (this.a) {
            int i2 = this.n;
            if (this.v) {
                i = 2;
            } else {
                i = 1;
            }
            notifyItemRangeInserted(i2 - i, getItemCount() - this.n);
            notifyItemChanged(getItemCount() - 1);
            return;
        }
        notifyItemRangeInserted(this.n - (this.v ? 1 : 0), getItemCount() - this.n);
    }

    public final void LLLLLJLJLL(List<String> list) {
        Collection collection;
        if (!list.isEmpty() && (collection = this.f3277m) != null && !collection.isEmpty()) {
            List<T> mItems = this.f3277m;
            Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
            CollectionsKt__MutableCollectionsKt.removeAll((List) mItems, (Function1) new ALambdaS896S0100000_12((List) list, (List<String>) 532));
            notifyDataSetChanged();
        }
    }

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        int size;
        if (this.v) {
            List<T> list = this.f3277m;
            if (list != 0) {
                size = list.size();
            } else {
                size = 0;
            }
            if (i == size) {
                return 1;
            }
        }
        if (!LLLLLJIL(i)) {
            return -1;
        }
        return ((C528800Khn) this.f3277m.get(i)).LIZIZ;
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.f11207t.getValue(), R.layout.__res_0x7f0d023d, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new AbstractC540180L0j(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0L0i
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.f11207t.getValue(), R.layout.__res_0x7f0d023e, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new EcAssetItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C528800Khn c528800Khn;
        float fLongValue;
        boolean z;
        String str;
        String str2;
        Long durationMs;
        Job job;
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType == -1) {
            return;
        }
        C528790Khm c528790Khm = this.s;
        if (c528790Khm.LJ != -1) {
            EcMob.LIZ(System.currentTimeMillis() - this.s.LJ, String.valueOf(c528790Khm.LIZIZ));
            this.s.LJ = -1L;
        }
        if (basicItemViewType == 1) {
            this.w.getValue();
            if ((viewHolder instanceof C540170L0i) && viewHolder != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS10S0101000_6(this, i, 11));
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.EcAssetItemViewHolder");
        EcAssetItemViewHolder ecAssetItemViewHolder = (EcAssetItemViewHolder) viewHolder;
        ecAssetItemViewHolder.getClass();
        List<T> list = this.f3277m;
        if (list == 0 || (c528800Khn = (C528800Khn) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null) {
            return;
        }
        ecAssetItemViewHolder.k2(c528800Khn);
        Context context = this.o;
        C528780Khl c528780Khl = c528800Khn.LIZ;
        if (c528780Khl != null) {
            Object value = ecAssetItemViewHolder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (Intrinsics.areEqual(((View) value).getTag(), c528780Khl.LIZIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(EcAssetItemViewHolder.l);
                sb.append(" [bindThumbnail:] assetId: ");
                sb.append(c528780Khl.LIZIZ);
                sb.append(", bind thumbnail return due to same assetId as before ");
                C501180JeL.LIZ(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bind thumbnail for asset: ");
                sb2.append(c528780Khl.LIZIZ);
                sb2.append(" path: ");
                sb2.append(c528780Khl.LIZJ());
                sb2.append(" url: ");
                sb2.append(c528780Khl.LIZLLL());
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                Object value2 = ecAssetItemViewHolder.c.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ((View) value2).setTag(c528780Khl.LIZIZ);
                Job job2 = ecAssetItemViewHolder.a;
                if (job2 != null && job2.isActive() && (job = ecAssetItemViewHolder.a) != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                Flower.Builder builder = new Flower.Builder();
                builder.with(context);
                Object value3 = ecAssetItemViewHolder.c.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                builder.into((SmartImageView) value3);
                builder.itemId(c528780Khl.LIZIZ);
                builder.placeholder(R.drawable.__res_0x7f081708);
                builder.remoteUrl(c528780Khl.LIZLLL());
                builder.localPath(c528780Khl.LIZJ());
                builder.requestSize(((Number) ecAssetItemViewHolder.b.getValue()).intValue(), (((Number) ecAssetItemViewHolder.b.getValue()).intValue() * 4) / 3);
                builder.failureImage(R.drawable.__res_0x7f082896);
                builder.failureImageScaleType(ScaleType.CENTER);
                Context context2 = ecAssetItemViewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                builder.descriptor(C540160L0h.LIZ(context2, c528780Khl));
                Flower flowerBuild = builder.build();
                FlowerLoader.LIZ.getClass();
                ecAssetItemViewHolder.a = FlowerLoader.LIZ(flowerBuild);
            }
        }
        C528780Khl c528780Khl2 = c528800Khn.LIZ;
        if (c528780Khl2 != null && (durationMs = c528780Khl2.LIZ.getDurationMs()) != null) {
            fLongValue = durationMs.longValue() / 1000.0f;
        } else {
            fLongValue = 0.0f;
        }
        C528780Khl c528780Khl3 = c528800Khn.LIZ;
        if (c528780Khl3 != null && c528780Khl3.LJII()) {
            z = true;
        } else {
            z = false;
        }
        if (z && fLongValue > 0.0f) {
            Object value4 = ecAssetItemViewHolder.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((View) value4).setVisibility(0);
            Object value5 = ecAssetItemViewHolder.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            TextView textView = (TextView) value5;
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fLongValue % 60.0f, 1.0f);
            float f = fLongValue / 60.0f;
            int i2 = ((int) f) / 60;
            float f2 = f % 60.0f;
            if (i2 == 0) {
                str2 = String.format(Locale.CHINA, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) f2), Integer.valueOf((int) fCoerceAtLeast)}, 2));
            } else {
                str2 = String.format(Locale.CHINA, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf((int) f2), Integer.valueOf((int) fCoerceAtLeast)}, 3));
            }
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView.setText(str2);
        } else {
            Object value6 = ecAssetItemViewHolder.j.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            ((View) value6).setVisibility(8);
        }
        if (c528800Khn.LJII == SelectStatus.NORMAL) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ecAssetItemViewHolder.itemView, new ACListenerS3S0301000_6(i, c528800Khn, ecAssetItemViewHolder, this, 3));
        } else {
            ecAssetItemViewHolder.k2(c528800Khn);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ecAssetItemViewHolder.itemView, new ACListenerS3S0301000_6(i, c528800Khn, ecAssetItemViewHolder, this, 4));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ecAssetItemViewHolder.h2(), new ACListenerS3S0301000_6(i, c528800Khn, ecAssetItemViewHolder, this, 5));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(EcAssetItemViewHolder.l);
        sb3.append(" [onBind]: assetModel = ");
        C528780Khl c528780Khl4 = c528800Khn.LIZ;
        if (c528780Khl4 != null) {
            str = c528780Khl4.LIZIZ;
        } else {
            str = null;
        }
        sb3.append(str);
        sb3.append(" uploadstatus = ");
        sb3.append(c528800Khn.LJ);
        sb3.append("  position = ");
        sb3.append(i);
        C501180JeL.LIZ(StringBuilderCache.release(sb3));
        int i3 = C528820Khp.LIZIZ[c528800Khn.LJII.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                if (c528800Khn.LIZJ) {
                    ecAssetItemViewHolder.k = false;
                    ecAssetItemViewHolder.j2();
                    ecAssetItemViewHolder.i2().setVisibility(8);
                    ImageView imageViewH2 = ecAssetItemViewHolder.h2();
                    imageViewH2.setVisibility(0);
                    imageViewH2.setImageDrawable(ContextCompat.getDrawable(ecAssetItemViewHolder.itemView.getContext(), R.drawable.__res_0x7f0803e0));
                    imageViewH2.setContentDescription(imageViewH2.getContext().getString(R.string.__res_0x7f1114cf));
                    return;
                }
                ecAssetItemViewHolder.k = true;
                ecAssetItemViewHolder.j2();
                ecAssetItemViewHolder.i2().setVisibility(8);
                ImageView imageViewH22 = ecAssetItemViewHolder.h2();
                imageViewH22.setVisibility(0);
                imageViewH22.setImageDrawable(ContextCompat.getDrawable(ecAssetItemViewHolder.itemView.getContext(), R.drawable.__res_0x7f080bb0));
                imageViewH22.setContentDescription(imageViewH22.getContext().getString(R.string.__res_0x7f1114d0));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        switch (C528820Khp.LIZ[c528800Khn.LJ.ordinal()]) {
            case 1:
            case 2:
            case 3:
                ecAssetItemViewHolder.k = true;
                ecAssetItemViewHolder.j2();
                ecAssetItemViewHolder.h2().setVisibility(8);
                ecAssetItemViewHolder.i2().setVisibility(0);
                ecAssetItemViewHolder.i2().setImageDrawable(ContextCompat.getDrawable(ecAssetItemViewHolder.itemView.getContext(), R.drawable.__res_0x7f0803e4));
                return;
            case 4:
                ecAssetItemViewHolder.k = false;
                ecAssetItemViewHolder.h2().setVisibility(8);
                Object value7 = ecAssetItemViewHolder.h.getValue();
                Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                ((View) value7).setVisibility(0);
                Object value8 = ecAssetItemViewHolder.e.getValue();
                Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                ((View) value8).setVisibility(0);
                Object value9 = ecAssetItemViewHolder.f.getValue();
                Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                ((View) value9).setVisibility(0);
                ecAssetItemViewHolder.i2().setVisibility(0);
                View view = ecAssetItemViewHolder.itemView;
                view.setContentDescription(view.getContext().getString(R.string.__res_0x7f111509));
                ecAssetItemViewHolder.i2().setImageDrawable(ContextCompat.getDrawable(ecAssetItemViewHolder.itemView.getContext(), R.drawable.__res_0x7f0803e5));
                Object value10 = ecAssetItemViewHolder.f.getValue();
                Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value10, new ACListenerS19S0200000_6(this, c528800Khn, 103));
                return;
            case 5:
            case 6:
                ecAssetItemViewHolder.k = true;
                ecAssetItemViewHolder.j2();
                ecAssetItemViewHolder.h2().setVisibility(8);
                ecAssetItemViewHolder.i2().setVisibility(8);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public EcAssetListSceneAdapter(FragmentActivity context, EcAssetListViewModel viewModel, InterfaceC528870Khu ecAlbumApi, InterfaceC527800KgB ecAssetUploadApi, C528790Khm albumDetailModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ecAlbumApi, "ecAlbumApi");
        Intrinsics.checkNotNullParameter(ecAssetUploadApi, "ecAssetUploadApi");
        Intrinsics.checkNotNullParameter(albumDetailModel, "albumDetailModel");
        this.o = context;
        this.p = viewModel;
        this.q = ecAlbumApi;
        this.r = ecAssetUploadApi;
        this.s = albumDetailModel;
        this.f11207t = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 213));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(299));
    }
}
