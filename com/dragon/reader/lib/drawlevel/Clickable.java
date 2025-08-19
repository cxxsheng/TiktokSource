package com.dragon.reader.lib.drawlevel;

import android.view.View;
import com.dragon.reader.lib.marking.SelectPointInfo;

/* loaded from: classes43.dex */
public abstract class Clickable {
    public boolean isPress;

    public abstract int getColor();

    public int getEventLevel() {
        return 5;
    }

    public abstract void onClick(View view, SelectPointInfo selectPointInfo);

    public final boolean isPress() {
        return this.isPress;
    }

    public final void setPress(boolean z) {
        this.isPress = z;
    }
}
