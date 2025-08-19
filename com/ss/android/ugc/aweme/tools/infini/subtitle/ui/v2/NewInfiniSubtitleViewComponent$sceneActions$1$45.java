package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$45 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$45(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "mobEnterEditSubtitle", "mobEnterEditSubtitle(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniSubtitleMobKt.LJIJI(newInfiniSubtitleViewComponent.getCreationData(), p0, newInfiniSubtitleViewComponent.Q0().getLanguage(), "video_edit_page");
    }
}
