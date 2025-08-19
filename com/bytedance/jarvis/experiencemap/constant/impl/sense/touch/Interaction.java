package com.bytedance.jarvis.experiencemap.constant.impl.sense.touch;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;
import com.bytedance.jarvis.experiencemap.constant.impl.sense.Sense;

/* loaded from: classes21.dex */
public enum Interaction {
    CLICK(1),
    LONG_CLICK(2),
    SCROLL(3),
    TOUCH(4),
    POWER(5),
    BACK(6),
    PLAYER(7),
    PLAYER_PAUSE(8),
    PLAYER_DOUBLE_FF(9),
    PROGRESS_FF(10),
    PROGRESS_REW(11),
    VOLUME_UP(12),
    VOLUME_DOWN(13),
    DOUBLE_CLICK(14);

    public final int mode;

    public int value() {
        return this.mode;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.INTERACTION.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.INTERACTION.value(), this.mode, 0L);
    }

    public long getId(int i) {
        return C1282230jMY.LIZ(All.USER_SENSE.value(), Sense.INTERACTION.value(), this.mode, i);
    }

    Interaction(int i) {
        this.mode = i;
    }
}
