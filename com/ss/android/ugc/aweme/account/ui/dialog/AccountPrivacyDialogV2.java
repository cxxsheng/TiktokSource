package com.ss.android.ugc.aweme.account.ui.dialog;

import android.content.Context;
import android.text.Spannable;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AccountPrivacyDialogV2 extends AccountPrivacyDialog {
    @Override // com.ss.android.ugc.aweme.account.ui.dialog.AccountPrivacyDialog, com.ss.android.ugc.aweme.account.ui.dialog.BaseAccountVerticalAlertDialog
    public int getContentLayout() {
        return R.layout.__res_0x7f0d03e9;
    }

    @Override // com.ss.android.ugc.aweme.account.ui.dialog.BaseAccountVerticalAlertDialog
    public int getLayout() {
        return R.layout.__res_0x7f0d035d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPrivacyDialogV2(Context context, Spannable spannable) {
        super(context, spannable);
        Intrinsics.checkNotNullParameter(context, "context");
        setTitle("");
    }
}
