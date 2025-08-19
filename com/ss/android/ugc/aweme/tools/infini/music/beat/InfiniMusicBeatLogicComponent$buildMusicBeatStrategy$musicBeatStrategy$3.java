package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.C1881780yxZ;
import X.C2274291DtI;
import X.C817760Vvn;
import X.InterfaceC1881510yx8;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public /* synthetic */ class InfiniMusicBeatLogicComponent$buildMusicBeatStrategy$musicBeatStrategy$3 extends FunctionReferenceImpl implements Function1<InterfaceC1881510yx8, Unit> {
    public InfiniMusicBeatLogicComponent$buildMusicBeatStrategy$musicBeatStrategy$3(Object obj) {
        super(1, obj, InfiniMusicBeatLogicComponent.class, "showCancelableToast", "showCancelableToast(Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatStrategy;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1881510yx8 interfaceC1881510yx8) {
        invoke2(interfaceC1881510yx8);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1881510yx8 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniMusicBeatLogicComponent infiniMusicBeatLogicComponent = (InfiniMusicBeatLogicComponent) this.receiver;
        infiniMusicBeatLogicComponent.getClass();
        if (((Boolean) MusicBeatsToastAB.LIZ.getValue()).booleanValue()) {
            InfiniMusicBeatModel musicBeatModel = infiniMusicBeatLogicComponent.getCreationData().getEditorData().getAudioData().getMusicBeatModel();
            if ((musicBeatModel != null && musicBeatModel.getCancelableToastHasAlreadyShown()) || !p0.Th() || CreationReviewerExtKt.LLD(infiniMusicBeatLogicComponent.getCreationData())) {
                return;
            }
            if (infiniMusicBeatLogicComponent.getCreationData().getEditorData().isMultiImage() && (!CreationReviewerExtKt.Z(infiniMusicBeatLogicComponent.getCreationData()) || !CreationReviewerExtKt.LLLLLJIL(infiniMusicBeatLogicComponent.getCreationData()))) {
                return;
            }
            InfiniMusicBeatModel musicBeatModel2 = infiniMusicBeatLogicComponent.getCreationData().getEditorData().getAudioData().getMusicBeatModel();
            if (musicBeatModel2 != null) {
                musicBeatModel2.setCancelableToastHasAlreadyShown(true);
            }
            Activity context = C2274291DtI.LJ(infiniMusicBeatLogicComponent);
            CreationData creationData = infiniMusicBeatLogicComponent.getCreationData();
            ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(infiniMusicBeatLogicComponent, 494);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115f9b);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            C1881780yxZ.LIZ(ReportExperiment.REPORT_RANDOM_MAX, context, strLJFF, new ALambdaS534S0200000_9((Function0) aLambdaS868S0100000_37, (Function0<Unit>) creationData, (CreationData) 107), false).show();
            CreativeMonitorExperiment.LJII("music_sync_success_show", new ALambdaS893S0100000_9(creationData, 974));
        }
    }
}
