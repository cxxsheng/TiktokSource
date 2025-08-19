package com.bytedance.ug.sdk.luckycat.lynx.canvas;

import X.C1156620g5x;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.LynxFoldView;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.LynxViewPager;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.childitem.LynxTabbarItem;
import com.bytedance.ies.xelement.viewpager.childitem.LynxViewpagerItem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;

/* loaded from: classes46.dex */
public final class LuckyCatFolderViewCreator implements ILuckyCatBehaviorCreator {
    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Object> create(C1156620g5x c1156620g5x) {
        ArrayList arrayList = new ArrayList();
        Behavior behavior = new Behavior() { // from class: X.1EbF
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxFoldView(lynxContext);
            }
        };
        Behavior behavior2 = new Behavior() { // from class: X.1EbH
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxFoldView(lynxContext);
            }
        };
        arrayList.add(behavior);
        arrayList.add(behavior2);
        Behavior behavior3 = new Behavior() { // from class: X.1EbJ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxFoldHeader(lynxContext);
            }
        };
        Behavior behavior4 = new Behavior() { // from class: X.1EbL
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxFoldHeader(lynxContext);
            }
        };
        arrayList.add(behavior3);
        arrayList.add(behavior4);
        Behavior behavior5 = new Behavior() { // from class: X.1EbM
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxFoldToolbar(lynxContext);
            }
        };
        Behavior behavior6 = new Behavior() { // from class: X.1EbN
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxFoldToolbar(lynxContext);
            }
        };
        arrayList.add(behavior5);
        arrayList.add(behavior6);
        Behavior behavior7 = new Behavior() { // from class: X.1EbO
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTabBarView(lynxContext);
            }
        };
        Behavior behavior8 = new Behavior() { // from class: X.1EbP
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTabBarView(lynxContext);
            }
        };
        Behavior behavior9 = new Behavior() { // from class: X.1Eba
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTabbarItem(lynxContext);
            }
        };
        Behavior behavior10 = new Behavior() { // from class: X.1Ebb
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxTabbarItem(lynxContext);
            }
        };
        arrayList.add(behavior7);
        arrayList.add(behavior8);
        arrayList.add(behavior9);
        arrayList.add(behavior10);
        Behavior behavior11 = new Behavior() { // from class: X.1EbQ
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxViewPager(lynxContext);
            }
        };
        Behavior behavior12 = new Behavior() { // from class: X.1EbR
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxViewPager(lynxContext);
            }
        };
        Behavior behavior13 = new Behavior() { // from class: X.0zYr
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxViewpagerItem(lynxContext);
            }
        };
        Behavior behavior14 = new Behavior() { // from class: X.0zYu
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxViewpagerItem(lynxContext);
            }
        };
        arrayList.add(behavior11);
        arrayList.add(behavior12);
        arrayList.add(behavior13);
        arrayList.add(behavior14);
        arrayList.add(new Behavior() { // from class: X.0hpN
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(lynxContext.getClassLoader(), "com.bytedance.ies.xelement.live.LynxLiveView").getConstructor(LynxContext.class).newInstance(lynxContext);
                    if (objNewInstance != null) {
                        return (LynxUI) objNewInstance;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.lynx.tasm.behavior.ui.LynxUI<*>");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.can1.LuckyCatFolderViewCreator$create$xLive$1", "createUI", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }
        });
        return arrayList;
    }
}
