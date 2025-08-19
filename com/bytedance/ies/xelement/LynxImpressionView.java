package com.bytedance.ies.xelement;

import X.C2288421Eaz;
import android.content.Context;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxImpressionView extends UISimpleView<AndroidView> {
    public static final C2288421Eaz Companion = new Object() { // from class: X.1Eaz
    };
    public static final String TAG = "LynxImpressionView";
    public boolean mEnableExitEvent;
    public boolean mEnableImpressionEvent;
    public int mImpressionPercent;

    public final void onExitEvent() {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        if (this.mEnableExitEvent && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(new LynxCustomEvent(getSign(), "exit"));
        }
    }

    public final void onImpressionEvent() {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        if (this.mEnableImpressionEvent && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(new LynxCustomEvent(getSign(), "impression"));
        }
    }

    @LynxProp(defaultInt = 0, name = "impression-percent")
    public void impressionPercent(int i) {
        this.mImpressionPercent = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxImpressionView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidView(context);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, ? extends EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableImpressionEvent = map.containsKey("impression");
            this.mEnableExitEvent = map.containsKey("exit");
        }
    }
}
