package com.ss.android.ugc.aweme.recuser.core.item.cell;

import X.C1362860lSb;
import X.C564520LyJ;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VisitAllHolder extends RecyclerView.ViewHolder {
    public final Function0<Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisitAllHolder(ViewGroup parent, Function0<Unit> listener) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2cd7, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.text);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1362860lSb.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS897S0100000_13(this, 633));
            C564520LyJ.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }
}
