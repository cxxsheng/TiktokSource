package com.bytedance.ttcjpaysdk.code.common.api;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes35.dex */
public interface IMainAbility extends IHostAbility {
    void goToMainPage(Context context);

    boolean isHomeActivityTop();

    boolean isMainActivity(Activity activity);
}
