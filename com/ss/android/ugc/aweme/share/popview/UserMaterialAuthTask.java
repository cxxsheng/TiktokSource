package com.ss.android.ugc.aweme.share.popview;

import X.AbstractC19824012aZ;
import X.C112J;
import X.C549160LYx;
import android.app.Dialog;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserMaterialAuthTask extends AbstractC19824012aZ<Dialog> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PublishSuccessPopViewUtils.LJFF().checkUMADialogCondition();
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
        if (absActivityLIZIZ == null) {
            return null;
        }
        return PublishSuccessPopViewUtils.LJFF().showUMADialog(absActivityLIZIZ);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = (Boolean) PopViewManager.LIZLLL("UserMaterialAuthRegistry");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
        if (absActivityLIZIZ == null) {
            C549160LYx.LIZ(this, false);
        } else {
            PublishSuccessPopViewUtils.LJFF().requestUserMaterialAuthSetting(absActivityLIZIZ, new ALambdaS922S0100000_38(this, 860));
        }
    }
}
