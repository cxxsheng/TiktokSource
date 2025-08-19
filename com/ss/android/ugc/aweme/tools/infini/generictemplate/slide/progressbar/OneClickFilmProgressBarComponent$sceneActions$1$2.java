package com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilmFix3250;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class OneClickFilmProgressBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public OneClickFilmProgressBarComponent$sceneActions$1$2(Object obj) {
        super(1, obj, OneClickFilmProgressBarComponent.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        OneClickFilmProgressBarComponent oneClickFilmProgressBarComponent = (OneClickFilmProgressBarComponent) this.receiver;
        oneClickFilmProgressBarComponent.getClass();
        if (EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ()) {
            oneClickFilmProgressBarComponent.ik().tt0(i * 1000, "generic_template_play_control", NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing, null, null, null);
        } else {
            oneClickFilmProgressBarComponent.ik().tt0(i * 1000, "generic_template_play_control", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        }
        oneClickFilmProgressBarComponent.Gi0(i);
    }
}
