package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.AbstractC1304120jvr;
import X.C1306160jz9;
import X.C1309370k4K;
import X.C788130Up6;
import X.InterfaceC1304110jvq;
import X.InterfaceC1304810jwy;
import X.InterfaceC1306000jyt;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenBaseFeedVideoMobComponent extends TeenBaseFragmentComponent implements InterfaceC1304110jvq, InterfaceC1304810jwy {
    public final Lazy b = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);
    public final Lazy c = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 761));
    public final Lazy d = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 762));

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC1304120jvr abstractC1304120jvr = (AbstractC1304120jvr) this.c.getValue();
        if (abstractC1304120jvr != null) {
            abstractC1304120jvr.LIZJ();
        }
    }

    @Override // X.InterfaceC1304110jvq
    public final Aweme LJLLI(String str) {
        Aweme aweme;
        InterfaceC1306000jyt interfaceC1306000jyt;
        ViewGroup viewGroup = (ViewGroup) this.d.getValue();
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i).getTag(R.id.z7n);
            if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
                aweme = interfaceC1306000jyt.getAweme();
            } else {
                aweme = null;
            }
            if (C1309370k4K.LIZJ(aweme, str)) {
                return aweme;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIILII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenLaunchTaskUtils.LIZ(new ALambdaS859S0100000_28(this, 760), AFLambdaS326S0000000_28.get$arr$(566));
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1304810jwy.class, this, teenAmeBaseFragmentLLIIII);
        }
    }
}
