package com.ss.android.ugc.aweme.notification.foldsetting;

import X.C05JK;
import X.C1277704sW;
import X.C2227308hI;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FoldGuideAdapter extends RecyclerView.Adapter<C1277704sW> {
    public final List<C05JK> a;
    public final Set<Integer> b;
    public final Function2<? super Boolean, ? super Integer, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public FoldGuideAdapter(List<C05JK> data, Set<Integer> checkedGroup) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(checkedGroup, "checkedGroup");
        this.a = data;
        this.b = checkedGroup;
        this.c = new ALambdaS939S0100000_2(this, 55);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0506, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1277704sW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1277704sW viewHolder2 = (C1277704sW) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C05JK foldInfo = this.a.get(i);
        Set<Integer> checkedGroup = this.b;
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(foldInfo, "foldInfo");
        Intrinsics.checkNotNullParameter(checkedGroup, "checkedGroup");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(foldInfo.LIZIZ()));
        lightenImageRequestBuilderLoad.callerId("FoldNoticeSettingActivityicon");
        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.icon));
        lightenImageRequestBuilderLoad.display();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.ob2)).setText(foldInfo.LIZJ());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.zot)).setText(foldInfo.LIZLLL());
        ((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.checkbox)).setChecked(checkedGroup.contains(Integer.valueOf(foldInfo.LIZ())));
        viewHolder2.a = this.c;
    }
}
