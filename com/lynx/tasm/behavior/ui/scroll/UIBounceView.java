package com.lynx.tasm.behavior.ui.scroll;

import android.content.Context;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;

/* loaded from: classes46.dex */
public class UIBounceView extends UISimpleView<AndroidView> {
    public int mDirection;

    public UIBounceView(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        return new AndroidView(context);
    }

    @LynxProp(customType = "right", name = "direction")
    public void setDirection(Dynamic dynamic) {
        if (dynamic.getType() == ReadableType.String) {
            String strAsString = dynamic.asString();
            if (strAsString.equals("right")) {
                this.mDirection = 0;
                return;
            }
            if (strAsString.equals("left")) {
                this.mDirection = 1;
            } else if (strAsString.equals("top")) {
                this.mDirection = 2;
            } else {
                if (!strAsString.equals("bottom")) {
                    return;
                }
                this.mDirection = 3;
            }
        }
    }
}
