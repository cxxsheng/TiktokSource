package com.lynx.tasm;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxCustomEvent;
import java.lang.ref.WeakReference;

/* loaded from: classes30.dex */
public class TemplateAssembler {
    public WeakReference<LynxContext> mLynxContext;

    public void setLynxContext(LynxContext lynxContext) {
        this.mLynxContext = new WeakReference<>(lynxContext);
    }

    public void sendCustomEvent(LynxCustomEvent lynxCustomEvent) {
        if (this.mLynxContext.get() != null && this.mLynxContext.get().getEventEmitter() != null) {
            this.mLynxContext.get().getEventEmitter().sendCustomEvent(lynxCustomEvent);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCustomEvent event: ");
        sb.append(lynxCustomEvent.getName());
        sb.append(" failed since mLynxContext or getEventEmitter() is null.");
        LLog.e("TemplateAssembler", StringBuilderCache.release(sb));
    }
}
