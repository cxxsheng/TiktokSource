package com.minigame.merge.miniapp.titlemenu;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;

/* loaded from: classes4.dex */
public interface BdpMenuItem<T extends BdpAppContext> {

    public enum ItemCategory {
        SHARE,
        RESTART
    }

    ItemCategory getCategory();

    String getId();

    float getOrderId();

    View getView();

    boolean isInteractOperation();

    void onMenuShow();
}
