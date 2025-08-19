package com.bytedance.minigame.merge.app.minigame.basic.volume;

import android.app.Activity;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class VolumeCtrlManager {
    public int mInnerStreamType = 3841;
    public int mOuterStreamType;
    public IVolController mVolController;

    public int getInnerVolStreamType() {
        return this.mInnerStreamType;
    }

    public void onAppReady() {
        IVolController iVolController = this.mVolController;
        if (iVolController == null) {
            return;
        }
        iVolController.onAppReady();
    }

    public void initController(IVolController iVolController) {
        this.mVolController = iVolController;
    }

    public void setInnerVolStreamType(int i) {
        this.mInnerStreamType = i;
    }

    public void onWindowFocusChanged(boolean z) {
        IVolController iVolController = this.mVolController;
        if (iVolController != null) {
            iVolController.onWindowFocusChanged(z);
        }
    }

    public void onAppPause(Activity activity) {
        if (activity != null) {
            activity.setVolumeControlStream(this.mOuterStreamType);
            AppBrandLogger.d("_Volume_Mgr", "onAppPause setVCS：", Integer.valueOf(this.mOuterStreamType));
        }
    }

    public void onAppResume(Activity activity) {
        if (activity != null) {
            this.mOuterStreamType = activity.getVolumeControlStream();
            activity.setVolumeControlStream(3);
            AppBrandLogger.d("_Volume_Mgr", "onAppResume setVCS：", 3);
        }
    }

    public boolean onVolumeKeyDown(boolean z) {
        byte b;
        if (this.mVolController == null) {
            return false;
        }
        int innerVolStreamType = getInnerVolStreamType();
        if (z) {
            b = 1;
        } else {
            b = -1;
        }
        if (innerVolStreamType != 3841) {
            if (innerVolStreamType != 3842) {
                return false;
            }
            this.mVolController.adjustCallVolume(b);
            return true;
        }
        this.mVolController.adjustMusicVolume(b);
        return true;
    }
}
