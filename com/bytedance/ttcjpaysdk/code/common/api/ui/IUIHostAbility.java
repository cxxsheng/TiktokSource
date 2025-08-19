package com.bytedance.ttcjpaysdk.code.common.api.ui;

import android.content.Context;
import com.bytedance.ttcjpaysdk.code.common.api.IHostAbility;

/* loaded from: classes35.dex */
public interface IUIHostAbility extends IHostAbility {

    public interface ILoadingToast {
        void hide();

        void show();
    }

    ILoadingToast getLoadingToast(Context context);

    void showToast(Context context, String str);
}
