package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C05YM;
import X.C0U9G;
import X.C772240UAx;
import X.C772250UAy;
import X.C772260UAz;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverNewTemplateListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C05YM a;
    public final int b;
    public final LiveData<Pair<Integer, Integer>> c;
    public final boolean d;
    public final Function2<C0U9G, Integer, Unit> e;
    public List<C0U9G> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0U9G> list = this.f;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0UB0
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) != 1001 && this.LIZ.getItemViewType(i) != 1002 && this.LIZ.getItemViewType(i) != 1003) {
                        return 1;
                    }
                    return ((GridLayoutManager) layoutManager).getSpanCount();
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int size;
        String str;
        C0U9G c0u9g;
        if (i == 0) {
            return 1001;
        }
        List<C0U9G> list = this.f;
        if (list != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        if (i == size - 1) {
            return 1002;
        }
        List<C0U9G> list2 = this.f;
        if (list2 != null && (c0u9g = (C0U9G) ((ArrayList) list2).get(i)) != null) {
            str = c0u9g.LJIIIIZZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "empty_recent_placeholder") && !Intrinsics.areEqual(str, "recommend_separator")) {
            return 0;
        }
        return 1003;
    }

    public final void setData(List<C0U9G> list) {
        if (list != null && (!list.isEmpty())) {
            if (this.f == null) {
                this.f = new ArrayList();
            }
            List<C0U9G> list2 = this.f;
            if (list2 != null) {
                ((ArrayList) list2).clear();
            }
            List<C0U9G> list3 = this.f;
            if (list3 != null) {
                ((ArrayList) list3).add(new C0U9G(null, null, false, null, 0.0f, 0, null, null, 1023));
            }
            List<C0U9G> list4 = this.f;
            if (list4 != null) {
                ((ArrayList) list4).addAll(list);
            }
            List<C0U9G> list5 = this.f;
            if (list5 != null) {
                ((ArrayList) list5).add(new C0U9G(null, null, false, null, 0.0f, 0, null, null, 1023));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 1001:
                final LinearLayout linearLayout = new LinearLayout(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, 50));
                return new RecyclerView.ViewHolder(linearLayout) { // from class: X.0UB1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(linearLayout);
                        Intrinsics.checkNotNullParameter(linearLayout, "view");
                    }
                };
            case 1002:
                final LinearLayout linearLayout2 = new LinearLayout(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new ViewGroup.LayoutParams(-1, 80));
                return new RecyclerView.ViewHolder(linearLayout2) { // from class: X.0UB1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(linearLayout2);
                        Intrinsics.checkNotNullParameter(linearLayout2, "view");
                    }
                };
            case 1003:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ab7, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C772250UAy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            default:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ab5, parent, false);
                if (this.d) {
                    i2 = 4;
                } else {
                    i2 = 3;
                }
                int i3 = C772240UAx.LIZ;
                int i4 = ((parent.getResources().getDisplayMetrics().widthPixels - (C772240UAx.LIZ * (i2 + 1))) - C772240UAx.LIZJ) / i2;
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getLayoutParams();
                layoutParams.width = i4;
                if (this.d) {
                    f = i4 * 4;
                    f2 = 3.0f;
                } else {
                    f = i4 * 3;
                    f2 = 4.0f;
                }
                layoutParams.height = (int) (f / f2);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C772260UAz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01a5  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public CoverNewTemplateListAdapter(C05YM c05ym, int i, MutableLiveData selectPosition, boolean z, Function2 mobFunc) {
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(mobFunc, "mobFunc");
        this.a = c05ym;
        this.b = i;
        this.c = selectPosition;
        this.d = z;
        this.e = mobFunc;
    }
}
