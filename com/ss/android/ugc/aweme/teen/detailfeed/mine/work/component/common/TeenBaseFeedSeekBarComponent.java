package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.C1304740jwr;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SeekBarType;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenBaseFeedSeekBarComponent extends TeenBaseFragmentComponent {
    public final Lazy b = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 757));
    public final Lazy c = LLFZ(C1304740jwr.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        SupportSeekBarFrameLayout supportSeekBarFrameLayout;
        View view;
        C1304740jwr c1304740jwr = (C1304740jwr) this.c.getValue();
        if (c1304740jwr != null) {
            View view2 = getFragment().getView();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (view2 instanceof SupportSeekBarFrameLayout) {
                supportSeekBarFrameLayout = (SupportSeekBarFrameLayout) view2;
            } else {
                supportSeekBarFrameLayout = null;
            }
            c1304740jwr.a = supportSeekBarFrameLayout;
            c1304740jwr.b = (View) this.b.getValue();
            SeekBarType seekBarType = SeekBarType.DETAIL;
            Intrinsics.checkNotNullParameter(seekBarType, "<set-?>");
            c1304740jwr.d = seekBarType;
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xms);
            }
            c1304740jwr.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LLIIJLIL();
    }
}
