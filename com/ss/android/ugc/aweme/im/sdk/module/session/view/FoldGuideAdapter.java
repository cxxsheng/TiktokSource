package com.ss.android.ugc.aweme.im.sdk.module.session.view;

import X.C1277804sX;
import X.C1848820y6P;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes23.dex */
public final class FoldGuideAdapter extends RecyclerView.Adapter<C1277804sX> {
    public final List<C1848820y6P> a;
    public final Set<Long> b;
    public final Function2<? super Boolean, ? super Integer, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18ef, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1277804sX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        long jLongValue;
        Long longOrNull;
        C1277804sX viewHolder2 = (C1277804sX) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C1848820y6P foldInfo = this.a.get(i);
        Set<Long> checkedGroup = this.b;
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(foldInfo, "foldInfo");
        Intrinsics.checkNotNullParameter(checkedGroup, "checkedGroup");
        ImFrescoHelper.LIZIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.icon), foldInfo.LIZ(), "FoldGuideViewHolder");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.ob2)).setText(foldInfo.LIZJ());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.zot);
        List<String> listLIZLLL = foldInfo.LIZLLL();
        if (listLIZLLL != null && listLIZLLL.size() > 0) {
            List<String> listLIZLLL2 = foldInfo.LIZLLL();
            if (listLIZLLL2 != null) {
                str = listLIZLLL2.get(0);
            } else {
                str = null;
            }
        } else {
            str = "";
        }
        textView.setText(str);
        CompoundButton compoundButton = (CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.itemView, R.id.checkbox);
        String strLIZIZ = foldInfo.LIZIZ();
        if (strLIZIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        compoundButton.setChecked(checkedGroup.contains(Long.valueOf(jLongValue)));
        viewHolder2.a = this.c;
    }

    public FoldGuideAdapter(List<C1848820y6P> data, Set<Long> checkedGroup, Function0<Unit> checkListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(checkedGroup, "checkedGroup");
        Intrinsics.checkNotNullParameter(checkListener, "checkListener");
        this.a = data;
        this.b = checkedGroup;
        this.c = new ALambdaS580S0200000_2(this, (FoldGuideAdapter) checkListener, (Function0<Unit>) 7);
    }
}
