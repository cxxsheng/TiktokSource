package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component;

import X.AbstractC1970207gv;
import X.C2375609Cl;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;

/* loaded from: classes6.dex */
public final class TeenDetailFeedMineWorkDownloadResultComponent extends TeenBaseFragmentComponent {
    public final Lazy b = LLII(C2375609Cl.class);
    public final Lazy c = UiExtKt.LJJI(AFLambdaS310S0000000_13.get$arr$(407));

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C2375609Cl c2375609Cl = (C2375609Cl) this.b.getValue();
        if (c2375609Cl != null) {
            LLIILZL(c2375609Cl.a, new ALambdaS897S0100000_13(this, 648));
        }
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onAttach(Activity activity, Fragment fragment) {
        super.onAttach(activity, fragment);
        ((AbstractC1970207gv) this.c.getValue()).onAttach(activity, fragment);
    }
}
