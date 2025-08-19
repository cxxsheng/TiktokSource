package com.lynx.xelement.input;

import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.xelement.input.LynxUIInputNG;
import com.lynx.xelement.input.LynxUIInputNGShadowNode;
import com.lynx.xelement.input.LynxUITextAreaNG;
import com.lynx.xelement.input.LynxUITextAreaNGShadowNode;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.1EjR
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxUITextAreaNGShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxUITextAreaNG(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EjQ
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxUIInputNGShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxUIInputNG(lynxContext);
            }
        });
        return arrayList;
    }
}
