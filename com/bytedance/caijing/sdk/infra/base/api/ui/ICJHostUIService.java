package com.bytedance.caijing.sdk.infra.base.api.ui;

import android.app.Activity;
import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface ICJHostUIService extends ICJService {
    void showToast(Activity activity, String str);

    void showToast(Context context, String str);
}
