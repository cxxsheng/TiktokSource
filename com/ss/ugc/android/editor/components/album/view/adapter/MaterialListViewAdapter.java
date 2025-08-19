package com.ss.ugc.android.editor.components.album.view.adapter;

import X.C0LW1;
import X.C0LW2;
import X.C0SV7;
import X.C1242404mp;
import X.C1AT5;
import X.C1AT6;
import X.C2183901ASj;
import X.C2184051ASy;
import X.C723210SIi;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.data.model.MediaType;
import com.ss.ugc.android.editor.components.album.selector.viewmodel.MaterialSelectedState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MaterialListViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C2184051ASy a;
    public final C2183901ASj b;
    public final List<MediaItem> c;
    public final long d;
    public final Function1<Integer, Unit> e;
    public final Function1<Integer, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        RecyclerView.ViewHolder viewHolderInvoke;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function4<ViewGroup, Integer, Function1<? super Integer, Unit>, Function1<? super Integer, Unit>, RecyclerView.ViewHolder> function4 = this.a.LJI;
        if (function4 == null || (viewHolderInvoke = function4.invoke(parent, Integer.valueOf(i), this.f, this.e)) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f4c, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1242404mp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.f, this.e, this.a.LIZ);
        }
        return viewHolderInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1242404mp c1242404mp;
        MaterialSelectedState materialSelectedStateZk1;
        boolean zBooleanValue;
        C0LW2 c0lw2;
        boolean z;
        String strValueOf;
        String strValueOf2;
        boolean z2;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Function4<RecyclerView.ViewHolder, Integer, MediaItem, MaterialSelectedState, Unit> function4 = this.a.LJII;
        MaterialSelectedState materialSelectedStateZk12 = null;
        if (function4 != 0) {
            Integer numValueOf = Integer.valueOf(i);
            Object obj = ((ArrayList) this.c).get(i);
            C2183901ASj c2183901ASj = this.b;
            if (c2183901ASj != null) {
                materialSelectedStateZk12 = c2183901ASj.Zk1((MediaItem) ((ArrayList) this.c).get(i));
            }
            function4.invoke(holder, numValueOf, obj, materialSelectedStateZk12);
            return;
        }
        if (!(holder instanceof C1242404mp) || (c1242404mp = (C1242404mp) holder) == null) {
            return;
        }
        MediaItem mediaData = (MediaItem) ((ArrayList) this.c).get(i);
        C2183901ASj c2183901ASj2 = this.b;
        if (c2183901ASj2 == null || (materialSelectedStateZk1 = c2183901ASj2.Zk1((MediaItem) ((ArrayList) this.c).get(i))) == null) {
            materialSelectedStateZk1 = MaterialSelectedState.NON_SELECTED;
        }
        C2183901ASj c2183901ASj3 = this.b;
        if (c2183901ASj3 != null && (mutableLiveData = c2183901ASj3.d) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = true;
        }
        C1AT6 c1at6 = new C1AT6(materialSelectedStateZk1, zBooleanValue);
        long j = this.d;
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        c1242404mp.b = j;
        c1242404mp.c = Integer.valueOf(i);
        long j2 = c1242404mp.b;
        if (j2 != -1) {
            if (mediaData.k < j2) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1242404mp.d = z2;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id._0hm_res_0x7f0aac9a);
        Object tag = imageView.getTag(R.id._0hm_res_0x7f0aac9a);
        if (tag == null || !Intrinsics.areEqual(tag, mediaData.d)) {
            imageView.setTag(R.id._0hm_res_0x7f0aac9a, mediaData.d);
            Uri uri = mediaData.d;
            int measuredWidth = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                int iMin = Math.min(imageView.getMeasuredWidth(), measuredWidth);
                int iMin2 = Math.min(imageView.getMeasuredHeight(), measuredHeight);
                C0LW1 c0lw1 = new C0LW1();
                c0lw1.LIZIZ(iMin);
                c0lw1.LIZ(iMin2);
                c0lw2 = new C0LW2(c0lw1);
            } else {
                C0LW1 c0lw12 = new C0LW1();
                c0lw12.LIZIZ(imageView.getMeasuredWidth());
                c0lw12.LIZ(imageView.getMeasuredHeight());
                c0lw2 = new C0LW2(c0lw12);
            }
            Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
            C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
            if (c0sv7LIZIZ != null) {
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c0sv7LIZIZ.LIZLLL(context, string, imageView, c0lw2);
            }
        }
        MediaType mediaType = mediaData.a;
        MediaType mediaType2 = MediaType.VIDEO;
        if (mediaType == mediaType2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.gn__res_0x7f0a2f3b).setVisibility(0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.gn__res_0x7f0a2f3b);
            long j3 = mediaData.k / 1000;
            long j4 = 60;
            long j5 = j3 / j4;
            long j6 = j3 % j4;
            StringBuilder sb = StringBuilderCache.get();
            if (j5 < 10) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(j5);
                strValueOf = StringBuilderCache.release(sb2);
            } else {
                strValueOf = String.valueOf(j5);
            }
            sb.append(strValueOf);
            sb.append(':');
            if (j6 < 10) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('0');
                sb3.append(j6);
                strValueOf2 = StringBuilderCache.release(sb3);
            } else {
                strValueOf2 = String.valueOf(j6);
            }
            sb.append(strValueOf2);
            textView.setText(StringBuilderCache.release(sb));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.gn__res_0x7f0a2f3b).setVisibility(8);
        }
        C1AT5 c1at5 = c1242404mp.a;
        if (c1at5 != null) {
            if (c1at5.LIZ) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.xnv)).setVisibility(0);
                if (c1at6.LIZ.isSelected()) {
                    Integer num = c1at5.LIZIZ;
                    if (num != null) {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.xnv)).setImageResource(num.intValue());
                    }
                } else {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.xnv)).setImageResource(R.drawable.__res_0x7f081bb7);
                }
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.xnv)).setVisibility(8);
            }
        }
        if ((!c1at6.LIZIZ && !c1at6.LIZ.isSelected() && c1242404mp.a != null) || (c1242404mp.d && mediaData.a == mediaType2)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.qja).setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1242404mp.itemView, R.id.qja).setVisibility(8);
        }
    }

    public MaterialListViewAdapter(C2184051ASy materialListViewConfig, C2183901ASj c2183901ASj, long j) {
        Intrinsics.checkNotNullParameter(materialListViewConfig, "materialListViewConfig");
        this.a = materialListViewConfig;
        this.b = c2183901ASj;
        this.c = new ArrayList();
        this.d = j;
        this.e = new ALambdaS930S0100000_46(this, 822);
        this.f = new ALambdaS930S0100000_46(this, 821);
    }
}
