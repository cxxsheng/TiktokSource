package com.bytedance.lynx.media;

import com.bytedance.lynx.media.LynxAudioEngineView;
import com.bytedance.lynx.media.LynxVideoEngineUI;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0qYw
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxVideoEngineUI(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1Gqr
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxAudioEngineView(lynxContext);
            }
        });
        return arrayList;
    }
}
