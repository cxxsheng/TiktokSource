package com.bytedance.android.shopping.store.tabkit.view;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECTabKitView extends UISimpleView<ViewGroup> {
    public ECTabKitView(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewGroup createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(getLynxContext());
    }

    public final void onSplitModalDidScroll(float f, float f2) {
        EventEmitter eventEmitter;
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "SplitModalScroll", MapsKt__MapsKt.mapOf(TuplesKt.to("offset", Float.valueOf(f)), TuplesKt.to("max_offset", Float.valueOf(f2))));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    public final void onTabContainerScrollChange(float f, float f2) {
        EventEmitter eventEmitter;
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "TabContainerScroll", MapsKt__MapsKt.mapOf(TuplesKt.to("offset", Float.valueOf(f)), TuplesKt.to("max_offset", Float.valueOf(f2))));
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
