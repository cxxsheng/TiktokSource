package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment;

import X.C1315460kE9;
import android.view.View;
import android.widget.Button;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TimeLockDesc;

/* loaded from: classes22.dex */
public class TeenagerLockOptionsFragmentV2_ViewBinding implements Unbinder {
    public C1315460kE9 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1315460kE9 c1315460kE9 = this.LIZ;
        if (c1315460kE9 != null) {
            this.LIZ = null;
            c1315460kE9.g = null;
            c1315460kE9.h = null;
            c1315460kE9.j = null;
            c1315460kE9.l = null;
            c1315460kE9.f3158m = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public TeenagerLockOptionsFragmentV2_ViewBinding(C1315460kE9 c1315460kE9, View view) {
        this.LIZ = c1315460kE9;
        c1315460kE9.g = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_a, "field 'desc1'", TimeLockDesc.class);
        c1315460kE9.h = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_b, "field 'desc2'", TimeLockDesc.class);
        c1315460kE9.j = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_c, "field 'desc3'", TimeLockDesc.class);
        c1315460kE9.k = Utils.findRequiredView(view, R.id.bv6, "field 'mBetaDes'");
        c1315460kE9.l = Utils.findRequiredView(view, R.id.b3i, "field 'mBottom'");
        c1315460kE9.f3158m = (Button) Utils.findRequiredViewAsType(view, R.id.ceq, "field 'mAppealCloseTeenagerMode'", Button.class);
    }
}
