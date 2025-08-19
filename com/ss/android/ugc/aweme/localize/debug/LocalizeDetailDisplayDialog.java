package com.ss.android.ugc.aweme.localize.debug;

import X.C377550EkQ;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeDetailDisplayDialog extends DialogFragment {
    public String targetTable;

    public final String getTargetTable() {
        return this.targetTable;
    }

    public LocalizeDetailDisplayDialog() {
        super(R.layout.__res_0x7f0d22bf);
        this.targetTable = "";
    }

    private final List<C377550EkQ> getDataList() {
        return CollectionsKt__CollectionsKt.mutableListOf(new C377550EkQ("是否可用", new ALambdaS839S0100000_8(this, 320)), new C377550EkQ("是否同步过", new ALambdaS839S0100000_8(this, 321)), new C377550EkQ("内存缓存状态", new ALambdaS839S0100000_8(this, 322)), new C377550EkQ("数据迁移状态", new ALambdaS839S0100000_8(this, 323)), new C377550EkQ("table_meta", new ALambdaS839S0100000_8(this, 324)), new C377550EkQ("last_report", new ALambdaS839S0100000_8(this, 325)), new C377550EkQ("next_report", new ALambdaS839S0100000_8(this, 326)));
    }

    public final void setTargetTable(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetTable = str;
    }

    private final String toLogString(C377550EkQ c377550EkQ) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c377550EkQ.LIZ);
        sb.append(":  ");
        sb.append(c377550EkQ.LIZIZ.invoke());
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pkc);
        for (C377550EkQ c377550EkQ : getDataList()) {
            TextView textView = new TextView(getContext());
            textView.setText(toLogString(c377550EkQ));
            textView.setTextSize(15.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2e2e2e"));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.topMargin = 10;
            marginLayoutParams.bottomMargin = 10;
            viewGroup.addView(textView, marginLayoutParams);
        }
    }
}
