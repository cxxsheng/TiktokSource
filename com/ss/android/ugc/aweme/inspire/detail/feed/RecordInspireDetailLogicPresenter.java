package com.ss.android.ugc.aweme.inspire.detail.feed;

import X.AbstractC21411818k5;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RecordInspireDetailLogicPresenter extends AbstractC21411818k5 {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(365));
    public LongPressLayout d;
    public View e;
    public View f;

    @Override // X.AbstractC21411818k5, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        LongPressLayout longPressLayout = this.d;
        if (longPressLayout != null) {
            longPressLayout.setHighPriorityLongPressIntercept(null);
        }
    }

    @Override // X.AbstractC21411818k5
    public final void T() {
        View view;
        this.d = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p23);
        Object parent = getView().getParent();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ql_res_0x7f0ac745);
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = getQuery().find(R.id.lz1).viewNullable();
    }

    @Override // X.AbstractC21411818k5
    public final void U(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS879S0100000_48(this, 329));
    }
}
