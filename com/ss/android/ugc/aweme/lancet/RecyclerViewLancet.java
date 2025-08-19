package com.ss.android.ugc.aweme.lancet;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class RecyclerViewLancet {
    public void consumePendingUpdateOperations() {
        try {
            Origin.callVoid();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.RecyclerViewLancet", "consumePendingUpdateOperations", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
    }

    public void dispatchLayoutStep3() {
        try {
            Origin.callVoid();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.RecyclerViewLancet", "dispatchLayoutStep3", "java/lang/IllegalStateException", ProfileManager.VERSION);
            View view = (View) This.get();
            StringBuilder sb = new StringBuilder();
            sb.append(e.getMessage());
            sb.append("\nView info: ");
            while (true) {
                sb.append(view);
                sb.append('\n');
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
                    illegalStateException.setStackTrace(e.getStackTrace());
                    throw illegalStateException;
                }
            }
        }
    }

    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return ((Integer) Origin.call()).intValue();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.RecyclerViewLancet", "scr1horb", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return ((Integer) Origin.call()).intValue();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.RecyclerViewLancet", "scr1ver1b", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }
}
