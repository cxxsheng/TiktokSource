package com.bytedance.ug.sdk.luckycat.lynx.audio;

import X.C1156620g5x;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.bytedance.ies.xelement.audiott.transform.ResourceLoaderTTTransformer;
import com.bytedance.ug.sdk.luckycat.lynx.audio.LuckyCatXResourceLoader;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes26.dex */
public final class LuckyCatAudioTTCreator implements ILuckyCatBehaviorCreator {
    @Override // com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator
    public List<Behavior> create(final C1156620g5x c1156620g5x) {
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0qGN
            {
                super("x-audio-tt");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                LynxAudioTTView lynxAudioTTView = new LynxAudioTTView(lynxContext);
                lynxAudioTTView.setDataTransformer(new ResourceLoaderTTTransformer(lynxContext, new LuckyCatXResourceLoader(c1156620g5x.LIZJ)));
                return lynxAudioTTView;
            }
        });
    }
}
