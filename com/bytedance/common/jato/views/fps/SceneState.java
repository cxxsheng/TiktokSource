package com.bytedance.common.jato.views.fps;

import android.app.Activity;
import android.view.Window;
import com.bytedance.common.jato.views.fps.WindowState;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes41.dex */
public class SceneState {
    public int activityId;
    public List<WindowState> mWindows = new ArrayList(2);

    public void updateWindows() {
        if (this.mWindows.size() == 0) {
            return;
        }
        WindowState windowState = this.mWindows.get(r1.size() - 1);
        List<WindowState> list = this.mWindows;
        ListIterator<WindowState> listIterator = list.listIterator(list.size());
        int iMax = -1;
        boolean z = false;
        while (listIterator.hasPrevious()) {
            WindowState windowStatePrevious = listIterator.previous();
            iMax = Math.max(iMax, windowStatePrevious.mOtherWinMinFrameInterval);
            z |= windowStatePrevious.mPreventBackgroundFrame;
            windowStatePrevious.onWindowsUpdate(windowState, iMax, z);
        }
    }

    public boolean removeWindow(WindowState windowState) {
        boolean zRemove = this.mWindows.remove(windowState);
        if (zRemove) {
            windowState.destroy();
        }
        updateWindows();
        return zRemove;
    }

    public SceneState(Activity activity) {
        this.activityId = activity.hashCode();
    }

    private WindowState findWindowState(Window window) {
        for (WindowState windowState : this.mWindows) {
            if (windowState.mWindow == window) {
                return windowState;
            }
        }
        return null;
    }

    public WindowState addWindow(String str, Window window, WindowState.WindowConfig windowConfig) {
        WindowState windowStateFindWindowState = findWindowState(window);
        if (windowStateFindWindowState == null) {
            windowStateFindWindowState = new WindowState(str, window, this, windowConfig);
            this.mWindows.add(windowStateFindWindowState);
        }
        updateWindows();
        return windowStateFindWindowState;
    }
}
