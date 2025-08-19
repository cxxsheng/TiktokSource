package com.ss.android.ugc.aweme.lancet;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class AdViewClickLancet {
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            new AdViewOnClickDelegate(onClickListener);
        }
        Origin.callVoid();
    }
}
