package com.bytedance.ttcjpaysdk.code.common.api.ui;

import android.app.Activity;

/* loaded from: classes35.dex */
public interface IUIAbility extends IUIHostAbility {
    void immersedWindow(Activity activity);

    void showDyStandardDialog(Activity activity, DyDialogInfo dyDialogInfo);
}
