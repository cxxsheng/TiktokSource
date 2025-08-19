package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilmFix3250;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S0001000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class GenericTemplateUIComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public GenericTemplateUIComponent$sceneActions$1$11(Object obj) {
        super(1, obj, GenericTemplateUIComponent.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        GenericTemplateUIComponent genericTemplateUIComponent = (GenericTemplateUIComponent) this.receiver;
        genericTemplateUIComponent.getClass();
        if (EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ()) {
            genericTemplateUIComponent.ik().tt0(i * 1000, "generic_template_play_control", NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing, null, null, null);
        } else {
            genericTemplateUIComponent.ik().tt0(i * 1000, "generic_template_play_control", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        }
        genericTemplateUIComponent.setState(new ALambdaS33S0001000_18(i, 5));
    }
}
