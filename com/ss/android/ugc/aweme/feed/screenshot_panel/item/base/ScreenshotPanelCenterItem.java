package com.ss.android.ugc.aweme.feed.screenshot_panel.item.base;

import X.C782960Ugl;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class ScreenshotPanelCenterItem implements ScreenshotPanelItem {
    public final ScreenshotPanelContext LIZ;
    public ScreenshotPanelConfig.ItemConfig LIZIZ;
    public final boolean LIZJ;
    public int LIZLLL;
    public final Context LJ;
    public final Aweme LJFF;

    public boolean clickable() {
        return true;
    }

    public boolean enable() {
        return true;
    }

    public Drawable getIconDrawable() {
        return null;
    }

    public Integer getIconRes() {
        return null;
    }

    public abstract void onClick();

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public final Aweme getAweme() {
        return this.LJFF;
    }

    public ScreenshotPanelConfig.ItemConfig getConfig() {
        return this.LIZIZ;
    }

    public final Context getContext() {
        return this.LJ;
    }

    public boolean getEnable() {
        return this.LIZJ;
    }

    public final ScreenshotPanelContext getSContext() {
        return this.LIZ;
    }

    public int getVisibility() {
        return this.LIZLLL;
    }

    public void setConfig(ScreenshotPanelConfig.ItemConfig itemConfig) {
        this.LIZIZ = itemConfig;
    }

    public void setVisibility(int i) {
        this.LIZLLL = i;
    }

    public ScreenshotPanelCenterItem(ScreenshotPanelContext sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.LIZ = sContext;
        this.LIZJ = true;
        this.LJ = sContext.getContext();
        this.LJFF = sContext.getAweme();
    }

    public final void dismiss(String source) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(source, "source");
        C782960Ugl c782960UglLIZ = this.LIZ.LIZ();
        if (c782960UglLIZ != null && (mutableLiveData = c782960UglLIZ.a) != null) {
            mutableLiveData.setValue(source);
        }
    }
}
