package com.ss.android.ugc.aweme.flowfeed.utils;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* loaded from: classes15.dex */
public final class r {
    public static boolean LIZIZ(MotionEvent motionEvent, MotionEvent motionEvent2, Context context) {
        if (motionEvent == null || motionEvent2 == null) {
            return false;
        }
        int x = (int) (motionEvent2.getX() - motionEvent.getX());
        int y = (int) (motionEvent2.getY() - motionEvent.getY());
        int i = (x * x) + (y * y);
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
        int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop() * 3;
        if (i <= scaledTouchSlop2 * scaledTouchSlop2 && Math.abs(x) < scaledTouchSlop) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3, Context context) {
        int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        int i = scaledDoubleTapSlop * scaledDoubleTapSlop;
        if (motionEvent != null && motionEvent2 != null && motionEvent3 != null) {
            long eventTime = motionEvent3.getEventTime() - motionEvent2.getEventTime();
            if (eventTime <= ViewConfiguration.getDoubleTapTimeout() && eventTime >= 40) {
                int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
                int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
                if ((x * x) + (y * y) < i) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
