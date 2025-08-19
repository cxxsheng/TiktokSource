package com.ss.android.ugc.aweme.usercenter.internal.debug;

import X.C378670EmE;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UCDetailDisplayDialog extends DialogFragment {
    public UCTable table;

    public final UCTable getTable$relation_release() {
        return this.table;
    }

    public UCDetailDisplayDialog() {
        super(R.layout.__res_0x7f0d2cd4);
        this.table = UCTable.FRIEND;
    }

    public final void setTable$relation_release(UCTable uCTable) {
        Intrinsics.checkNotNullParameter(uCTable, "<set-?>");
        this.table = uCTable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3c5_res_0x7f0abed5);
        if (textView != null) {
            textView.setText(String.valueOf(this.table.hasSync()));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2oq_res_0x7f0aba5e);
        if (textView2 != null) {
            textView2.setText(String.valueOf(this.table.getStorage().LJFF().isLoaded()));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ov_res_0x7f0aba63);
        if (textView3 != null) {
            textView3.setText(C378670EmE.LJ(this.table));
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3c6_res_0x7f0abed6);
        if (textView4 != null) {
            textView4.setText(C378670EmE.LIZJ());
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2j4_res_0x7f0ab9a0);
        if (textView5 != null) {
            textView5.setText(String.valueOf(C378670EmE.LIZLLL(this.table)));
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2r4_res_0x7f0abae4);
        if (textView6 != null) {
            textView6.setText(String.valueOf(C378670EmE.LJFF(this.table)));
        }
    }
}
