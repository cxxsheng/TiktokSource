package com.bytedance.locallife.live.lynx.api;

import X.ViewOnAttachStateChangeListenerC952330amS;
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
public final class LiveLifeCountDownUI extends UISimpleView<ViewOnAttachStateChangeListenerC952330amS> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeCountDownUI(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewOnAttachStateChangeListenerC952330amS createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewOnAttachStateChangeListenerC952330amS(context);
    }

    @LynxProp(name = "labelStyle")
    public final void labelStyle(ReadableMap readableMap) {
        String string;
        if (readableMap != null) {
            string = readableMap.getString("text_color");
        } else {
            string = null;
        }
        ((ViewOnAttachStateChangeListenerC952330amS) this.mView).setTextColor(string);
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
        ViewOnAttachStateChangeListenerC952330amS viewOnAttachStateChangeListenerC952330amS = (ViewOnAttachStateChangeListenerC952330amS) this.mView;
        long j3 = 1000;
        viewOnAttachStateChangeListenerC952330amS.c = j * j3;
        viewOnAttachStateChangeListenerC952330amS.d = j2 * j3;
        viewOnAttachStateChangeListenerC952330amS.b = z2;
        viewOnAttachStateChangeListenerC952330amS.e = System.currentTimeMillis();
        if (z2) {
            ViewGroup.LayoutParams layoutParams2 = viewOnAttachStateChangeListenerC952330amS.a.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
                if (layoutParams != null) {
                    layoutParams.gravity = 16;
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewOnAttachStateChangeListenerC952330amS.a, layoutParams);
        }
        viewOnAttachStateChangeListenerC952330amS.LIZ();
    }
}
