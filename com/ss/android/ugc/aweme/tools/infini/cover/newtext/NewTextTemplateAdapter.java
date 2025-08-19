package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C1359880lNn;
import X.C1360310lOU;
import X.C1362940lSj;
import X.C2220108g8;
import X.C2220208g9;
import X.C2268221DjV;
import X.InterfaceC2220008g7;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class NewTextTemplateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LiveData<Integer> a;
    public final InterfaceC2220008g7 b;
    public final List<C2220208g9> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (((ArrayList) this.c).size() == 0) {
            return 0;
        }
        return ((ArrayList) this.c).size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        C2220208g9 c2220208g9 = (C2220208g9) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c2220208g9 != null && c2220208g9.LIZJ) {
            return 2;
        }
        return 1;
    }

    public NewTextTemplateAdapter(MutableLiveData selectPosition, C1362940lSj listener) {
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = selectPosition;
        this.b = listener;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(new C2220208g9(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null), true));
            i++;
        } while (i < 6);
        this.c = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float fViewZoomRatio = C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isZoomView()) {
            iRoundToInt = (int) (iRoundToInt * fViewZoomRatio);
        }
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0aad, parent, false);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.width = iRoundToInt;
            layoutParams.height = iRoundToInt;
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iRoundToInt, iRoundToInt);
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, marginLayoutParams);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C2220108g8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0aaf, parent, false);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getLayoutParams();
            layoutParams2.width = iRoundToInt;
            layoutParams2.height = iRoundToInt;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1360310lOU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0aae, parent, false);
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getLayoutParams();
        layoutParams3.width = iRoundToInt;
        layoutParams3.height = iRoundToInt;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(iRoundToInt, iRoundToInt);
        float f = 8;
        marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, marginLayoutParams2);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C1359880lNn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r15, int r16) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewTextTemplateAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
