package com.ss.android.ugc.aweme.detail.model;

import X.AbstractC1979207iN;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes44.dex */
public final class PrivacySettingParam {
    public final Aweme aweme;
    public final Integer enterType;
    public final String eventType;
    public final AbstractC1979207iN fragmentPanel;
    public final LifecycleOwner lifecycleOwner;
    public final FragmentManager manager;
    public final Aweme storyWrappedAweme;
    public final View view;

    /* JADX WARN: Multi-variable type inference failed */
    public PrivacySettingParam() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 255);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final Integer LIZIZ() {
        return this.enterType;
    }

    public final String LIZJ() {
        return this.eventType;
    }

    public final AbstractC1979207iN LIZLLL() {
        return this.fragmentPanel;
    }

    public final LifecycleOwner LJ() {
        return this.lifecycleOwner;
    }

    public final FragmentManager LJFF() {
        return this.manager;
    }

    public final View LJI() {
        return this.view;
    }

    public /* synthetic */ PrivacySettingParam(View view, FragmentManager fragmentManager, Aweme aweme, String str, Integer num, int i) {
        this((i & 1) != 0 ? null : view, (i & 2) != 0 ? null : fragmentManager, (i & 4) != 0 ? null : aweme, null, (i & 16) != 0 ? null : str, null, (i & 64) != 0 ? null : num, null);
    }

    public PrivacySettingParam(View view, FragmentManager fragmentManager, Aweme aweme, Aweme aweme2, String str, AbstractC1979207iN abstractC1979207iN, Integer num, LifecycleOwner lifecycleOwner) {
        this.view = view;
        this.manager = fragmentManager;
        this.aweme = aweme;
        this.storyWrappedAweme = aweme2;
        this.eventType = str;
        this.fragmentPanel = abstractC1979207iN;
        this.enterType = num;
        this.lifecycleOwner = lifecycleOwner;
    }
}
