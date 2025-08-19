package com.ss.android.ugc.aweme.local_test.services;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes20.dex */
public interface IPanelController {
    void dismissPanel(Context context);

    void registerButton(LifecycleOwner lifecycleOwner, ButtonBuilder buttonBuilder);

    void registerCustomView(LifecycleOwner lifecycleOwner, IPanelViewBuilder<?> iPanelViewBuilder);

    void registerSwitch(LifecycleOwner lifecycleOwner, SwitchBuilder switchBuilder);

    void showPanel(Context context);
}
