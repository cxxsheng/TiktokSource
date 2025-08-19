package com.ss.android.ugc.aweme.backflow;

import android.content.Context;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class IShareShoppingDialog extends AppCompatDialog {
    public void goToAnchorV3() {
    }

    public abstract void gotoNextPage();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IShareShoppingDialog(Context context) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
