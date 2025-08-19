package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$51 extends FunctionReferenceImpl implements Function3<String, String, SlotsType, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$51(Object obj) {
        super(3, obj, NewInfiniSubtitleViewComponent.class, "mobSelectSubtitleTemplate", "mobSelectSubtitleTemplate(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/SlotsType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, SlotsType slotsType) {
        invoke2(str, str2, slotsType);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1, SlotsType p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniSubtitleMobKt.LJIIIZ(newInfiniSubtitleViewComponent.getCreationData(), newInfiniSubtitleViewComponent.p, p2, p0, p1, newInfiniSubtitleViewComponent.Q0().hf());
    }
}
