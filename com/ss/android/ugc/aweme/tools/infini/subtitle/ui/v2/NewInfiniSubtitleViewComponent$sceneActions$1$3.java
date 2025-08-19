package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371810lh2;
import X.C1371740lgv;
import X.C1371860lh7;
import X.C717730Ryq;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<AbstractC1371810lh2, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$3(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "cancelRecognize", "cancelRecognize(Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/ShowState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1371810lh2 abstractC1371810lh2) {
        invoke2(abstractC1371810lh2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1371810lh2 abstractC1371810lh2) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.getClass();
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            if (abstractC1371810lh2 == null) {
                newInfiniSubtitleViewComponent.cancel();
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(newInfiniSubtitleViewComponent), null, null, new NewInfiniSubtitleViewComponent$cancelRecognize$1(newInfiniSubtitleViewComponent, abstractC1371810lh2, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(newInfiniSubtitleViewComponent), null, null, new NewInfiniSubtitleViewComponent$cancelRecognize$2(newInfiniSubtitleViewComponent, null), 3, null);
            if (abstractC1371810lh2 instanceof C1371740lgv) {
                newInfiniSubtitleViewComponent.t0("cancel");
                return;
            } else {
                if (!Intrinsics.areEqual(abstractC1371810lh2, C1371860lh7.LIZ)) {
                    return;
                }
                newInfiniSubtitleViewComponent.setState(new ALambdaS913S0100000_29(newInfiniSubtitleViewComponent, 1061));
                newInfiniSubtitleViewComponent.P0().LLLILZJ(newInfiniSubtitleViewComponent.Q0().np());
                return;
            }
        }
        if (!newInfiniSubtitleViewComponent.Q0().K90().isEmpty()) {
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(368));
            newInfiniSubtitleViewComponent.Q0().qN(true, false);
            newInfiniSubtitleViewComponent.c1();
            return;
        }
        newInfiniSubtitleViewComponent.hide();
        PackEditorRuntime packEditorRuntimeLIZ = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ != null) {
            PackEditor.LIZ(packEditorRuntimeLIZ);
        }
        newInfiniSubtitleViewComponent.I0().F0();
        PackEditorRuntime packEditorRuntimeLIZ2 = C717730Ryq.LIZ(newInfiniSubtitleViewComponent.O0(), newInfiniSubtitleViewComponent.O0().r5().getData().getUuid());
        if (packEditorRuntimeLIZ2 == null) {
            return;
        }
        packEditorRuntimeLIZ2.LIZIZ();
    }
}
