package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C1339150kqM;
import X.C1339190kqQ;
import X.C510070Jsg;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicChartBottomChartAdapter extends RecyclerView.Adapter<C1339150kqM> {
    public final IDetailFeedContext<DetailFeedParam> a;
    public final MusicChartDetailViewModel b;
    public final Lazy c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLIL().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<C1339190kqQ> LLLLIL() {
        MutableLiveData mutableLiveData;
        LinkedHashMap linkedHashMap;
        MusicChartDetailViewModel musicChartDetailViewModel = this.b;
        if (musicChartDetailViewModel != null && (mutableLiveData = musicChartDetailViewModel.d) != null && (linkedHashMap = (LinkedHashMap) mutableLiveData.getValue()) != null) {
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt___CollectionsKt.toList(collectionValues);
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        do {
            arrayList.add(new C1339190kqQ(null, null, null, true, 7));
            i++;
        } while (i < 10);
        return arrayList;
    }

    public MusicChartBottomChartAdapter(IDetailFeedContext<DetailFeedParam> iDetailFeedContext) {
        MusicChartDetailViewModel musicChartDetailViewModel;
        FragmentActivity activity;
        Lazy lazy;
        this.a = iDetailFeedContext;
        if (iDetailFeedContext != null && (lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(iDetailFeedContext, 210))) != null) {
            musicChartDetailViewModel = (MusicChartDetailViewModel) lazy.getValue();
        } else {
            musicChartDetailViewModel = null;
        }
        this.b = musicChartDetailViewModel;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(462));
        this.d = -1;
        if (musicChartDetailViewModel != null && iDetailFeedContext != null && (activity = iDetailFeedContext.getActivity()) != null) {
            C510070Jsg.LIZ(activity, musicChartDetailViewModel.d, new ALambdaS912S0100000_28(this, 97));
            C510070Jsg.LIZ(activity, musicChartDetailViewModel.l, new ALambdaS501S0200000_28(musicChartDetailViewModel, this, 22));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d243b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1339150kqM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0162  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r23, int r24) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartBottomChartAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
