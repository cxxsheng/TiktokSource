package com.ss.android.ugc.aweme.tools.infini.music.soundeffect;

import com.bytedance.als.ui.UISlotComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorSoundEffectPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorSoundEffectPanelComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ADVEditorSoundEffectPanelComponent.class, "hide", "hide()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((UISlotComponent) this.receiver).hide();
    }
}
