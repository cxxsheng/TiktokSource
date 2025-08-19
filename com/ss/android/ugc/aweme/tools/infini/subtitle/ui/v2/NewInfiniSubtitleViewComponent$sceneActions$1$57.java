package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$57 extends FunctionReferenceImpl implements Function3<String, SlotsType, String, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$57(Object obj) {
        super(3, obj, NewInfiniSubtitleViewComponent.class, "mobAudioTrackSelectionClick", "mobAudioTrackSelectionClick(Ljava/lang/String;Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/SlotsType;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, SlotsType slotsType, String str2) {
        invoke2(str, slotsType, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, SlotsType p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniSubtitleMobKt.LIZIZ(newInfiniSubtitleViewComponent.getCreationData(), newInfiniSubtitleViewComponent.p, p0, p2, p1);
    }
}
