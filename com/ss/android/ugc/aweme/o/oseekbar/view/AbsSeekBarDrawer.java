package com.ss.android.ugc.aweme.o.oseekbar.view;

import android.graphics.Canvas;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarBean;
import java.io.Serializable;

/* loaded from: classes24.dex */
public abstract class AbsSeekBarDrawer implements Serializable {
    public boolean enable = true;

    public abstract void attach(OSeekBar oSeekBar);

    public abstract void onDraw(Canvas canvas);

    public abstract void updateData(OSeekbarBean oSeekbarBean);

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
