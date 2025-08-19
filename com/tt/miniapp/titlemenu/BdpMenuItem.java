package com.tt.miniapp.titlemenu;

import android.graphics.drawable.Drawable;
import com.bytedance.bdp.appbase.context.BdpAppContext;

/* loaded from: classes4.dex */
public interface BdpMenuItem<T extends BdpAppContext> {
    T getAppContext();

    Drawable getIcon();

    String getId();

    String getLabel();

    int getLabelColor();

    float getTransparency();

    boolean isInteractOperation();

    boolean isItemVisible();

    void onItemClick();

    void onMenuDismiss();

    void onMenuShow();
}
