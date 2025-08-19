package com.ss.android.ugc.aweme.search.dynamic.debug;

import X.AbstractC892640YtH;
import X.C892790YtW;
import X.InterfaceC889820Yoj;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public final class DebugTagAbility extends AbstractC892640YtH {
    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "DebugTagAbility";
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        LJIILL();
    }

    public final void LJIILL() {
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && interfaceC889820YojLJIIJ.LJFF() != null && C892790YtW.LIZ()) {
            final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 977);
            if (SearchTool.LJIIJ()) {
                aLambdaS852S0100000_21.invoke();
            } else {
                SearchTool.LJII().post(new Runnable() { // from class: X.0Jc1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS852S0100000_21.invoke();
                    }
                });
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        LJIILL();
    }
}
