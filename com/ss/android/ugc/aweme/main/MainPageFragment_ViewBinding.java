package com.ss.android.ugc.aweme.main;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes42.dex */
public class MainPageFragment_ViewBinding implements Unbinder {
    public MainPageFragment LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        MainPageFragment mainPageFragment = this.LIZ;
        if (mainPageFragment != null) {
            this.LIZ = null;
            mainPageFragment.mContain = null;
            mainPageFragment.mMainBottomTabShadowView = null;
            mainPageFragment.bubbleGuideHolder = null;
            mainPageFragment.vwSettingShadow = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public MainPageFragment_ViewBinding(MainPageFragment mainPageFragment, View view) {
        this.LIZ = mainPageFragment;
        mainPageFragment.mContain = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.qd__res_0x7f0a6d04, "field 'mContain'", FrameLayout.class);
        mainPageFragment.bubbleGuideHolder = (ViewStub) Utils.findRequiredViewAsType(view, R.id.cra, "field 'bubbleGuideHolder'", ViewStub.class);
        mainPageFragment.vwSettingShadow = Utils.findRequiredView(view, R.id._47r_res_0x7f0ac9fe, "field 'vwSettingShadow'");
    }
}
