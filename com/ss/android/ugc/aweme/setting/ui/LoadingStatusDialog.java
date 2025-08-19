package com.ss.android.ugc.aweme.setting.ui;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoadingStatusDialog extends LoginAuthLoadingDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingStatusDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setBgViewBackGround(int i) {
        View viewFindViewById = findViewById(R.id.pw__res_0x7f0a69b8);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(i);
        }
    }
}
