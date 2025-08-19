package com.bytedance.jarvis.experiencemap.constant.impl.sense.vision;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;
import com.bytedance.jarvis.experiencemap.constant.impl.sense.Sense;

/* loaded from: classes21.dex */
public enum Vision {
    ACTIVITY(1),
    FRAGMENT(2),
    FLOATING_FRAGMENT_DIALOG(3),
    FLOATING_TOAST(4),
    FLOATING_VIEW(5),
    FLOATING_POPUP_WINDOW(6),
    FLOATING_DIALOG(7),
    FLOATING_SYSTEM(8),
    APP(9),
    FEED(10),
    SCREEN(11);

    public final int mode;

    public int value() {
        return this.mode;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.VISION.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.VISION.value(), this.mode, 0L);
    }

    public long getId(int i) {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.VISION.value(), this.mode, i);
    }

    Vision(int i) {
        this.mode = i;
    }
}
