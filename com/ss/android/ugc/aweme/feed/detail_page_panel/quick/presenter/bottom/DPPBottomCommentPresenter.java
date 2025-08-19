package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom;

import X.C1225190hsY;
import X.C2369521HiV;
import X.C299240BhP;
import Y.ACListenerS18S0200000_4;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class DPPBottomCommentPresenter extends C1225190hsY {
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9867t = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 463));
    public final Lazy u = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(this, 462));
    public final boolean v = true;

    @Override // X.C1225190hsY
    public final boolean LJJJLIIL() {
        return this.v;
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        super.LJJJJJL(qModel);
        this.s = (TextView) LJJJJLI(R.id._141_res_0x7f0ab6a0);
        View viewLJJJJLI = LJJJJLI(R.id.oay);
        if (viewLJJJJLI != null) {
            viewLJJJJLI.setBackgroundColor(C2369521HiV.LIZ.getBackgroundColor());
        }
        TextView textView = this.s;
        if (textView != null) {
            textView.setText("说点好听的~");
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            textView2.setTextColor(C2369521HiV.LIZ.LIZLLL());
        }
        TextView textView3 = this.s;
        if (textView3 != null) {
            textView3.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(C2369521HiV.LIZ.LIZJ()), null, null, Float.valueOf(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
        }
        TextView textView4 = this.s;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS18S0200000_4(textView4, this, 142));
        }
    }
}
