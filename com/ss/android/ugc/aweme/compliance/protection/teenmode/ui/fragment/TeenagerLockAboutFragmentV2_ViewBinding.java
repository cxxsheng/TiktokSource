package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment;

import X.C1315480kEB;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TimeLockDesc;

/* loaded from: classes22.dex */
public class TeenagerLockAboutFragmentV2_ViewBinding implements Unbinder {
    public C1315480kEB LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1315480kEB c1315480kEB = this.LIZ;
        if (c1315480kEB != null) {
            this.LIZ = null;
            c1315480kEB.h = null;
            c1315480kEB.j = null;
            c1315480kEB.k = null;
            c1315480kEB.l = null;
            c1315480kEB.n = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public TeenagerLockAboutFragmentV2_ViewBinding(C1315480kEB c1315480kEB, View view) {
        this.LIZ = c1315480kEB;
        c1315480kEB.h = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_a, "field 'desc1'", TimeLockDesc.class);
        c1315480kEB.j = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_b, "field 'desc2'", TimeLockDesc.class);
        c1315480kEB.k = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_c, "field 'desc3'", TimeLockDesc.class);
        c1315480kEB.l = (TimeLockDesc) Utils.findRequiredViewAsType(view, R.id.z_e, "field 'autoOpenTimelock'", TimeLockDesc.class);
        c1315480kEB.f3159m = Utils.findRequiredView(view, R.id.bv6, "field 'mBetaDes'");
        c1315480kEB.n = (TextView) Utils.findRequiredViewAsType(view, R.id.z___res_0x7f0aaaf6, "field 'mTeenagePolicy'", TextView.class);
    }
}
