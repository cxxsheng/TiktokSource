package com.lynx.tasm.behavior;

import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.image.FlattenUIImage;
import com.lynx.tasm.behavior.ui.image.InlineImageShadowNode;
import com.lynx.tasm.behavior.ui.image.UIImage;
import com.lynx.tasm.image.AutoSizeImage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes32.dex */
public class BuiltInUIRegistry {

    public static class Holder {
        public static final BuiltInUIRegistry INSTANCE = new BuiltInUIRegistry();
    }

    public static BuiltInUIRegistry getInstance() {
        return Holder.INSTANCE;
    }

    public Map<String, Behavior> getBuiltInUIBehaviors() {
        return BehaviorHolder.mBehaviorsMap;
    }

    public static class BehaviorHolder {
        public static final Map<String, Behavior> mBehaviorsMap;

        static {
            HashMap map = new HashMap();
            mBehaviorsMap = map;
            boolean z = true;
            map.put("image", new Behavior("image", z, z) { // from class: com.lynx.tasm.behavior.BuiltInUIRegistry.BehaviorHolder.1
                @Override // com.lynx.tasm.behavior.Behavior
                public ShadowNode createShadowNode() {
                    return new AutoSizeImage();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                    return new FlattenUIImage(lynxContext);
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public LynxUI createUI(LynxContext lynxContext) {
                    return new UIImage(lynxContext);
                }
            });
            map.put("inline-image", new Behavior("inline-image", false, z) { // from class: com.lynx.tasm.behavior.BuiltInUIRegistry.BehaviorHolder.2
                @Override // com.lynx.tasm.behavior.Behavior
                public ShadowNode createShadowNode() {
                    return new InlineImageShadowNode();
                }
            });
        }
    }
}
