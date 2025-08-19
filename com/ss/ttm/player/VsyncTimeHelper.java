package com.ss.ttm.player;

import X.C1784820wRB;
import X.C19840812dH;
import X.ChoreographerFrameCallbackC19840612dF;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Message;
import android.view.WindowManager;

/* loaded from: classes35.dex */
public final class VsyncTimeHelper {
    public final WindowManager LIZ;
    public final ChoreographerFrameCallbackC19840612dF LIZIZ;
    public final C19840812dH LIZJ;
    public long LIZLLL;

    public long getVsyncDurationNs() {
        return this.LIZLLL;
    }

    public int getLowestUIFps() {
        return this.LIZIZ.f;
    }

    public int getUIFps() {
        return this.LIZIZ.e;
    }

    public void disable() {
        if (this.LIZ != null) {
            C19840812dH c19840812dH = this.LIZJ;
            if (c19840812dH != null) {
                c19840812dH.LIZ.unregisterDisplayListener(c19840812dH);
            }
            this.LIZIZ.g.sendEmptyMessage(1);
        }
    }

    public void enable() {
        if (this.LIZ != null) {
            this.LIZIZ.g.sendEmptyMessage(0);
            C19840812dH c19840812dH = this.LIZJ;
            if (c19840812dH != null) {
                c19840812dH.LIZ.registerDisplayListener(c19840812dH, null);
            }
            LIZ();
        }
    }

    public final void LIZ() {
        if (this.LIZ.getDefaultDisplay() != null) {
            this.LIZLLL = (long) (1.0E9d / r0.getRefreshRate());
        } else {
            this.LIZLLL = 62500000L;
        }
        ChoreographerFrameCallbackC19840612dF choreographerFrameCallbackC19840612dF = this.LIZIZ;
        choreographerFrameCallbackC19840612dF.h.putLong("vsync", this.LIZLLL);
        Message messageObtainMessage = choreographerFrameCallbackC19840612dF.g.obtainMessage(4);
        messageObtainMessage.setData(choreographerFrameCallbackC19840612dF.h);
        messageObtainMessage.sendToTarget();
    }

    public VsyncTimeHelper(Context context) {
        DisplayManager displayManager;
        C19840812dH c19840812dH = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.LIZ = (WindowManager) context.getSystemService("window");
        } else {
            this.LIZ = null;
        }
        if (this.LIZ != null) {
            if (C1784820wRB.LIZ >= 17 && (displayManager = (DisplayManager) context.getSystemService("display")) != null) {
                c19840812dH = new C19840812dH(this, displayManager);
            }
            this.LIZJ = c19840812dH;
            this.LIZIZ = ChoreographerFrameCallbackC19840612dF.k;
        } else {
            this.LIZJ = null;
            this.LIZIZ = null;
        }
        this.LIZLLL = -9223372036854775807L;
    }
}
