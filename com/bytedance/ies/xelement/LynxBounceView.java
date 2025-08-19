package com.bytedance.ies.xelement;

import X.C2288371Eau;
import android.content.Context;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxBounceView extends UISimpleView<AndroidView> {
    public static final C2288371Eau Companion = new Object() { // from class: X.1Eau
    };
    public String mDirection;

    public final String getMDirection() {
        return this.mDirection;
    }

    public final void setMDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mDirection = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBounceView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mDirection = "right";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidView(context);
    }

    @LynxProp(customType = "right", name = "direction")
    public final void setDirection(Dynamic direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        if (direction.getType() == ReadableType.String) {
            String strAsString = direction.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "direction.asString()");
            this.mDirection = strAsString;
        }
    }
}
