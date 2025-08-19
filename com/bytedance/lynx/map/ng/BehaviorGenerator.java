package com.bytedance.lynx.map.ng;

import com.bytedance.lynx.map.ng.LynxMapMarker;
import com.bytedance.lynx.map.ng.LynxMapView;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0zYT
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxMapMarker(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1Gqs
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxMapView(lynxContext);
            }
        });
        return arrayList;
    }
}
