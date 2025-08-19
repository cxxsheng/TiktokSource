package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$46 extends FunctionReferenceImpl implements Function2<Boolean, Boolean, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$46(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "mobSaveEditSubtitle", "mobSaveEditSubtitle(ZZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniSubtitleMobKt.LJJII(newInfiniSubtitleViewComponent.getCreationData(), newInfiniSubtitleViewComponent.Q0().getLanguage(), newInfiniSubtitleViewComponent.Q0().hf(), "video_edit_page", z, z2);
    }
}
