package com.bytedance.ies.xelement.viewpager.childitem;

import com.bytedance.ies.xelement.viewpager.LynxFoldView;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.LynxViewPager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlot;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlotDrag;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.childitem.LynxTabbarItem;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.bytedance.ies.xelement.viewpager.viewpager.LynxViewPagerNG;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class BehaviorGenerator {
    public static List<Behavior> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0zYv
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxViewpagerItem(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0zYs
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxViewpagerItem(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0zYt
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxViewpagerItem(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0qE3
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldViewNG(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbG
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldView(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbI
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldView(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0qE4
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldSlot(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbX
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldToolbar(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbY
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldToolbar(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0qE0
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldToolbar(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbS
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxViewPager(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbT
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxViewPager(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1Ebc
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxTabbarItem(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1Ebd
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxTabbarItem(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbK
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldHeader(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbU
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldHeader(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0qE1
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldHeader(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.0qE2
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxFoldSlotDrag(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbZ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxViewPagerNG(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbV
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxTabBarView(lynxContext);
            }
        });
        arrayList.add(new Behavior() { // from class: X.1EbW
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                return new LynxTabBarView(lynxContext);
            }
        });
        return arrayList;
    }
}
