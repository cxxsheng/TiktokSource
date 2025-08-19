package com.bytedance.ies.xelement.pickview;

import com.bytedance.ies.xelement.pickview.LynxPickView;
import com.bytedance.ies.xelement.pickview.LynxPickerViewColumn;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0qZU
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxPickerViewColumn(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0qYr
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxPickView(lynxContext);
            }
        });
        return arrayList;
    }
}
