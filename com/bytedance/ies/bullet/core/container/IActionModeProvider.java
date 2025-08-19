package com.bytedance.ies.bullet.core.container;

import X.C964960b6p;
import android.view.Menu;
import java.util.List;

/* loaded from: classes26.dex */
public interface IActionModeProvider {
    void callAction(int i, String str);

    List<C964960b6p> provideSelectMenuItemList(Menu menu);
}
