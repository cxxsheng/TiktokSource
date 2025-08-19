package com.bytedance.android.livesdk.widget;

import android.view.MotionEvent;

/* loaded from: classes46.dex */
public interface ICommonTouchListener {
    boolean onInterceptTouchEvent(MotionEvent motionEvent);

    boolean onTouchEvent(MotionEvent motionEvent);
}
