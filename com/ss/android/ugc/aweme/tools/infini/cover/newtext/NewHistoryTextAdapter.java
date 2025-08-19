package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C1359880lNn;
import X.C1360310lOU;
import X.C1360330lOW;
import X.C1360440lOh;
import X.C2220108g8;
import X.C2220408gB;
import X.C2268221DjV;
import X.InterfaceC2220308gA;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class NewHistoryTextAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final LiveData<Pair<Integer, Integer>> b;
    public final InterfaceC2220308gA c;
    public List<Effect> d;
    public final List<C2220408gB> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        String id;
        Effect effect;
        if (((ArrayList) this.e).isEmpty()) {
            return 0;
        }
        if (((ArrayList) this.e).size() == 1) {
            C2220408gB c2220408gB = (C2220408gB) CollectionsKt___CollectionsKt.firstOrNull((List) this.e);
            if (c2220408gB != null && (effect = c2220408gB.LIZ) != null) {
                id = effect.getId();
            } else {
                id = null;
            }
            if (Intrinsics.areEqual(id, "placeholder_no_recent_history_text_template")) {
                return ((ArrayList) this.e).size();
            }
        }
        return ((ArrayList) this.e).size() + 1;
    }

    public final void LLLLIL(List<Effect> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.e).clear();
        this.d = data;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2220408gB((Effect) it.next(), false));
        }
        ((ArrayList) this.e).addAll(arrayList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            if (!Intrinsics.areEqual(((C2220408gB) ((ArrayList) this.e).get(i)).LIZ.getId(), "placeholder_no_recent_history_text_template")) {
                return 0;
            }
            return 3;
        }
        C2220408gB c2220408gB = (C2220408gB) CollectionsKt___CollectionsKt.getOrNull(this.e, i);
        if (c2220408gB != null && c2220408gB.LIZJ) {
            return 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r15, int r16) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewHistoryTextAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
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
        if (i == 3) {
            TextView textView = new TextView(parent.getContext());
            RecyclerView.LayoutParams layoutParams2 = new RecyclerView.LayoutParams(-1, -1);
            Lazy lazy = UtilsKt.LIZ;
            int iDp2px = UnitUtils.dp2px(32);
            int iDp2px2 = UnitUtils.dp2px(16);
            textView.setPadding(iDp2px2, iDp2px, iDp2px2, iDp2px);
            textView.setGravity(1);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            textView.setTextSize(2, 14.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
            return new C1360330lOW(textView);
        }
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0aaf, parent, false);
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getLayoutParams();
            layoutParams3.width = iRoundToInt;
            layoutParams3.height = iRoundToInt;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1360310lOU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0aae, parent, false);
        ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3.getLayoutParams();
        layoutParams4.width = iRoundToInt;
        layoutParams4.height = iRoundToInt;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(iRoundToInt, iRoundToInt);
        float f = 8;
        marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, marginLayoutParams2);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C1359880lNn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    public NewHistoryTextAdapter(int i, MutableLiveData selectPosition, C1360440lOh listener) {
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = i;
        this.b = selectPosition;
        this.c = listener;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        do {
            arrayList.add(new C2220408gB(new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null), true));
            i2++;
        } while (i2 < 6);
        this.e = arrayList;
    }
}
