package com.ss.android.ugc.aweme.lancet;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class FixFragmentTabHostLancet {
    public void onAttachedToWindow() {
        try {
            Origin.callVoid();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fix11", "oatt1twi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public View getChildAt(int i) {
        View view = (View) Origin.call();
        if (view == null) {
            FrameLayout frameLayout = new FrameLayout(((View) This.get()).getContext());
            frameLayout.setVisibility(8);
            return frameLayout;
        }
        return view;
    }
}
