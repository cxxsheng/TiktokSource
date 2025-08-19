package com.lynx.tasm.behavior;

import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.InlineTruncationShadowNode;
import com.lynx.tasm.behavior.shadow.text.RawTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.list.UIListItem;
import com.lynx.tasm.behavior.ui.list.container.UIListContainer;
import com.lynx.tasm.behavior.ui.scroll.UIBounceView;
import com.lynx.tasm.behavior.ui.scroll.UIScrollView;
import com.lynx.tasm.behavior.ui.text.FlattenUIText;
import com.lynx.tasm.behavior.ui.text.UIText;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.behavior.ui.view.UIView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class BuiltInBehavior implements BehaviorBundle {
    @Override // com.lynx.tasm.behavior.BehaviorBundle
    public List<Behavior> create() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        arrayList.add(new Behavior("view", z, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.1
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new LynxFlattenUI(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIView(lynxContext);
            }
        });
        arrayList.add(new Behavior("text", z, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.2
            @Override // com.lynx.tasm.behavior.Behavior
            public ShadowNode createShadowNode() {
                return new TextShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new FlattenUIText(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIText(lynxContext);
            }
        });
        boolean z2 = false;
        arrayList.add(new Behavior("raw-text", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.3
            @Override // com.lynx.tasm.behavior.Behavior
            public ShadowNode createShadowNode() {
                return new RawTextShadowNode();
            }
        });
        arrayList.add(new Behavior("inline-text", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.4
            @Override // com.lynx.tasm.behavior.Behavior
            public ShadowNode createShadowNode() {
                return new InlineTextShadowNode();
            }
        });
        arrayList.add(new Behavior("inline-truncation", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.5
            @Override // com.lynx.tasm.behavior.Behavior
            public ShadowNode createShadowNode() {
                return new InlineTruncationShadowNode();
            }
        });
        arrayList.add(new Behavior("scroll-view", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.6
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIScrollView(lynxContext);
            }
        });
        arrayList.add(new Behavior("bounce-view", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.7
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIBounceView(lynxContext);
            }
        });
        arrayList.add(new Behavior("component", z, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.8
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new LynxFlattenUI(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIComponent(lynxContext);
            }
        });
        arrayList.add(new Behavior("list", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.9
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIList(lynxContext);
            }
        });
        arrayList.add(new Behavior("list-item", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.10
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIListItem(lynxContext);
            }
        });
        arrayList.add(new Behavior("list-container", z2, z) { // from class: com.lynx.tasm.behavior.BuiltInBehavior.11
            @Override // com.lynx.tasm.behavior.Behavior
            public LynxUI createUI(LynxContext lynxContext) {
                return new UIListContainer(lynxContext);
            }
        });
        return arrayList;
    }
}
