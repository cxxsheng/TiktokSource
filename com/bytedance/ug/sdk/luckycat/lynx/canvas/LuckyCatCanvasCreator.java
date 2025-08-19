package com.bytedance.ug.sdk.luckycat.lynx.canvas;

import X.C1156620g5x;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.lynx.canvas.UICanvas;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes26.dex */
public final class LuckyCatCanvasCreator implements ILuckyCatBehaviorCreator {
    public final String TAG = "LuckyCatCanvasService";
    public boolean mInited;

    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Behavior> create(C1156620g5x c1156620g5x) {
        if (!c1156620g5x.LIZIZ) {
            return new ArrayList();
        }
        Behavior behavior = new Behavior() { // from class: X.0qZ8
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UICanvas(lynxContext);
            }
        };
        Behavior behavior2 = new Behavior() { // from class: X.0qZf
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTextAreaView(lynxContext);
            }
        };
        Behavior behavior3 = new Behavior() { // from class: X.0qZZ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTextAreaView(lynxContext);
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(behavior);
        arrayList.add(behavior2);
        arrayList.add(behavior3);
        return arrayList;
    }
}
