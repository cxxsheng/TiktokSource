package com.ss.android.ugc.aweme.search.vision.result.lynx;

import X.C1195680h6x;
import X.C18DC;
import android.content.Context;
import android.view.View;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxScrollEvent;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LynxPhotoSearchResult extends UISimpleView<C1195680h6x> {
    public static final C18DC Companion = new Object() { // from class: X.18DC
    };
    public Set<String> supportedEvents;
    public C1195680h6x view;

    @LynxProp(name = "index")
    public final void setIndex(Integer num) {
        C1195680h6x c1195680h6x = this.view;
        if (c1195680h6x != null) {
            c1195680h6x.setIndex(num);
        }
    }

    @LynxProp(name = "params")
    public final void setParam(ReadableMap readableMap) {
        C1195680h6x c1195680h6x = this.view;
        if (c1195680h6x != null) {
            c1195680h6x.setParam(readableMap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxPhotoSearchResult(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        Set<String> setKeySet;
        super.setEvents(map);
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        this.supportedEvents = setKeySet;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1195680h6x createView(Context context) {
        if (context == null) {
            View viewCreateView = super.createView(context);
            Intrinsics.checkNotNullExpressionValue(viewCreateView, "createView(...)");
            return (C1195680h6x) viewCreateView;
        }
        C1195680h6x c1195680h6x = new C1195680h6x(context);
        this.view = c1195680h6x;
        c1195680h6x.setScroll(new ALambdaS981S0100000_44(this, 33));
        C1195680h6x c1195680h6x2 = this.view;
        if (c1195680h6x2 == null) {
            View viewCreateView2 = super.createView(context);
            Intrinsics.checkNotNullExpressionValue(viewCreateView2, "createView(...)");
            return (C1195680h6x) viewCreateView2;
        }
        return c1195680h6x2;
    }

    public final void sendScrollEvent(float f, float f2) {
        EventEmitter eventEmitter;
        LynxScrollEvent lynxScrollEventCreateScrollEvent = LynxScrollEvent.createScrollEvent(getSign(), "scroll");
        if (lynxScrollEventCreateScrollEvent != null) {
            lynxScrollEventCreateScrollEvent.setScrollParams(0, (int) f2, 0, 0, 0, (int) f);
        }
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxScrollEventCreateScrollEvent);
        }
    }
}
