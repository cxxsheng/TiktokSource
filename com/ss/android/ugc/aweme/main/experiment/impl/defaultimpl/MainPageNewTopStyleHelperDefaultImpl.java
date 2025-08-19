package com.ss.android.ugc.aweme.main.experiment.impl.defaultimpl;

import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper;

/* loaded from: classes12.dex */
public class MainPageNewTopStyleHelperDefaultImpl implements IMainPageNewTopStyleHelper {
    public static volatile MainPageNewTopStyleHelperDefaultImpl LIZ;

    public static MainPageNewTopStyleHelperDefaultImpl LIZJ() {
        if (LIZ == null) {
            synchronized (MainPageNewTopStyleHelperDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainPageNewTopStyleHelperDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper
    public final void LIZIZ(View view, View view2) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.addRule(1, view2.getId());
        layoutParams.addRule(17, view2.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
