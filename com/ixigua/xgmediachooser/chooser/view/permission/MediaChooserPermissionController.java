package com.ixigua.xgmediachooser.chooser.view.permission;

import X.C1DRD;
import X.InterfaceC680780QgL;
import Y.ACListenerS543S0100000_16;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MediaChooserPermissionController {
    public final Activity LIZ;
    public final InterfaceC680780QgL LIZIZ;

    public final void LIZIZ() {
        CreativePermissionManager.LIZIZ(this.LIZ, 12, AFLambdaS314S0000000_16.get$arr$(41), new ALambdaS900S0100000_16(this, 34));
    }

    public final void LIZ(String[] strArr) {
        if (!CreativePermissionManager.LJIJI(this.LIZ, strArr)) {
            return;
        }
        Activity activity = this.LIZ;
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = this.LIZ.getString(R.string.__res_0x7f11b908);
        c1drd.LIZ(this.LIZ.getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0Qko
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        c1drd.LIZIZ(this.LIZ.getString(R.string.__res_0x7f111e64), new ACListenerS543S0100000_16(this, 0));
        CreativeStyleDialogFactory.LIZ(activity, 1701, c1drd).show();
    }

    public MediaChooserPermissionController(FragmentActivity context, XGMediaChooserPermissionView xGMediaChooserPermissionView, InterfaceC680780QgL callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = callback;
        if (xGMediaChooserPermissionView != null) {
            xGMediaChooserPermissionView.setPermissionController(this);
        }
    }
}
