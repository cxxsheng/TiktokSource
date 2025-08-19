package com.bytedance.ies.android.rifle.loader;

import X.AbstractC1080320e6t;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes26.dex */
public interface IRifleContainerPopUpHandler extends IRifleContainerHandler {
    boolean dismiss();

    Fragment getFragment();

    View getRifleView();

    boolean show(AbstractC1080320e6t abstractC1080320e6t);
}
