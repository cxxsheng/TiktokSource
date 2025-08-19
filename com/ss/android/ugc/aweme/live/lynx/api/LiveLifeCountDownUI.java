package com.ss.android.ugc.aweme.live.lynx.api;

import X.ViewOnAttachStateChangeListenerC952120am7;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveLifeCountDownUI extends UISimpleView<ViewOnAttachStateChangeListenerC952120am7> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeCountDownUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewOnAttachStateChangeListenerC952120am7 createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewOnAttachStateChangeListenerC952120am7(context);
    }

    @LynxProp(name = "labelStyle")
    public final void labelStyle(ReadableMap readableMap) {
        String string;
        if (readableMap != null) {
            string = readableMap.getString("text_color");
        } else {
            string = null;
        }
        ((ViewOnAttachStateChangeListenerC952120am7) this.mView).setTextColor(string);
    }

    @LynxProp(name = "time")
    public final void time(ReadableMap readableMap) {
        long j;
        FrameLayout.LayoutParams layoutParams;
        long j2 = 0;
        if (readableMap != null) {
            j = readableMap.getLong("current");
            j2 = readableMap.getLong("end");
        } else {
            j = 0;
        }
        boolean z = true;
        boolean z2 = false;
        if (readableMap != null && readableMap.hasKey("is_fit_format_length")) {
            if (!readableMap.getBoolean("is_fit_format_length")) {
                z = false;
            }
            z2 = z;
        }
        ViewOnAttachStateChangeListenerC952120am7 viewOnAttachStateChangeListenerC952120am7 = (ViewOnAttachStateChangeListenerC952120am7) this.mView;
        long j3 = 1000;
        viewOnAttachStateChangeListenerC952120am7.c = j * j3;
        viewOnAttachStateChangeListenerC952120am7.d = j2 * j3;
        viewOnAttachStateChangeListenerC952120am7.b = z2;
        viewOnAttachStateChangeListenerC952120am7.e = System.currentTimeMillis();
        if (z2) {
            ViewGroup.LayoutParams layoutParams2 = viewOnAttachStateChangeListenerC952120am7.a.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
                if (layoutParams != null) {
                    layoutParams.gravity = 16;
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewOnAttachStateChangeListenerC952120am7.a, layoutParams);
        }
        viewOnAttachStateChangeListenerC952120am7.LIZ();
    }
}
