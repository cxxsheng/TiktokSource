package com.bytedance.ug.sdk.luckycat.lynx.behavior;

import X.C1156620g5x;
import X.C1547450qGK;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes26.dex */
public final class LuckyCatBDLottieBehaviorCreator implements ILuckyCatBehaviorCreator {
    public static final C1547450qGK Companion = new Object() { // from class: X.0qGK
    };

    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Behavior> create(final C1156620g5x c1156620g5x) {
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0qGJ
            {
                super("lottie-view");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                LynxBytedLottieView lynxBytedLottieView = new LynxBytedLottieView(lynxContext, "");
                lynxBytedLottieView.setResourceLoader(new LuckyCatXResourceLoader(c1156620g5x.LIZJ));
                return lynxBytedLottieView;
            }
        });
    }
}
