package com.lynx.component.svg;

import com.lynx.component.svg.UISvg;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;

/* loaded from: classes26.dex */
public class SvgLoader {
    public static Behavior svgBehavior() {
        return new Behavior() { // from class: X.0qQ0
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new UISvg(lynxContext);
            }
        };
    }
}
