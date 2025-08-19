package com.bytedance.minigame.merge.app.minigame.basic.floatview;

import android.view.MotionEvent;

/* loaded from: classes24.dex */
public interface FloatViewEventListener {
    void informEventDown(MotionEvent motionEvent);

    void informEventMove(MotionEvent motionEvent);

    void informEventUp(MotionEvent motionEvent);

    void informFallEnd(int i);

    void informMoveStart();
}
