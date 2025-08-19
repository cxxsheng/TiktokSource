package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.C19512111Fk;
import X.C426080GgV;
import X.C426110GgY;
import X.C817760Vvn;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftHeaderViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftHeaderViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(itemView, 296));
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_has_closed_header_view");
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            LayoutParamExtensionsKt.LIZLLL(itemView, 0);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_tips);
        if (C19512111Fk.LIZIZ.isShootDraftMixed() && textView != null) {
            textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f11267d));
        }
    }
}
