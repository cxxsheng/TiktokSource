package com.lynx.tasm.behavior.ui.canvas;

import android.content.Context;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;

/* loaded from: classes16.dex */
public class LynxHeliumCanvas extends LynxUI<LynxHeliumCanvasView> {
    public boolean mConsumeAllEvents;
    public Long mRuntimeId;

    public Long getRuntimeId() {
        return this.mRuntimeId;
    }

    public LynxHeliumCanvas(Context context) {
        super(context);
        this.mRuntimeId = this.mContext.getRuntimeId();
        this.mConsumeAllEvents = false;
    }

    @LynxProp(name = "consume-android-events")
    public void setConsumeAllEvents(boolean z) {
        this.mConsumeAllEvents = z;
        T t2 = this.mView;
        if (t2 != 0) {
            ((LynxHeliumCanvasView) t2).setConsumeAllEvents(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LynxHeliumCanvasView createView(Context context) {
        LynxHeliumCanvasView lynxHeliumCanvasView = new LynxHeliumCanvasView(context);
        lynxHeliumCanvasView.setCanvasUI(this);
        lynxHeliumCanvasView.setConsumeAllEvents(this.mConsumeAllEvents);
        this.mView = lynxHeliumCanvasView;
        lynxHeliumCanvasView.setOpaque(false);
        return (LynxHeliumCanvasView) this.mView;
    }
}
