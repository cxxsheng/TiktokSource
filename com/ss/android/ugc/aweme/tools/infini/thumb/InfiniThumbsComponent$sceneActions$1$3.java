package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C2274291DtI;
import X.C2402131Iu0;
import X.C407750Fs2;
import X.C425680Gfr;
import X.InterfaceC730580SeT;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditKitModeChangeBizList;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeScene;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.GestureModeResetComponentNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.ThumbDeleteEditorNode;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniThumbsComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniThumbsComponent.class, "onDelete", "onDelete(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        infiniThumbsComponent.getClass();
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            ThumbnailChangeCountDownTimerManager.LIZ();
        }
        System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = infiniThumbsComponent.vd0().LJJIJLIJ().indexOf(p0);
        infiniThumbsComponent.hr0().LJFF(new Pair<>(p0, Integer.valueOf(intRef.element)));
        infiniThumbsComponent.B0().rV("swap", false);
        if (infiniThumbsComponent.vd0().LJJIJLIJ().size() == 2) {
            if (intRef.element == 0) {
                interfaceC741680SwN = infiniThumbsComponent.vd0().LJJIJLIJ().get(1);
            } else {
                interfaceC741680SwN = infiniThumbsComponent.vd0().LJJIJLIJ().get(0);
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) interfaceC741680SwN.getData().getOriginDataList());
            if (infiniClipOriginalData != null && infiniClipOriginalData.getType() == InfiniResourceMode.VIDEO && !InfiniPackDataReviewerExtKt.LJJJZ(interfaceC741680SwN.getData())) {
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniThumbsComponent), "暂不支持只保留一个视频");
                CreativeMonitorExperiment.LJ("can_not_change_to_single_video");
                return;
            }
        }
        C407750Fs2 c407750Fs2 = EditKitModeChangeBizList.LIZ;
        ModeChangeScene.THUMB thumb = ModeChangeScene.THUMB.LIZIZ;
        if (EditKitModeChangeBizList.LIZ(thumb)) {
            ModeChangeChain modeChangeChain = new ModeChangeChain(thumb, infiniThumbsComponent.b);
            ModeChangeChain.LIZ(modeChangeChain, new ThumbDeleteEditorNode(modeChangeChain, p0));
            ModeChangeChain.LIZ(modeChangeChain, new GestureModeResetComponentNode(modeChangeChain));
            InterfaceC730580SeT interfaceC730580SeTX0 = infiniThumbsComponent.x0();
            if (interfaceC730580SeTX0 != null) {
                interfaceC730580SeTX0.rG(modeChangeChain);
            }
        } else {
            infiniThumbsComponent.B0().K81(InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_DELETE, true, true, new ALambdaS241S0300000_18(p0, intRef, infiniThumbsComponent, 115));
            infiniThumbsComponent.t0().Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        C425680Gfr c425680Gfr = new C425680Gfr(1, infiniThumbsComponent.y, 3);
        if (infiniThumbsComponent.T) {
            infiniThumbsComponent.B0().rW(C2402131Iu0.LIZIZ);
        }
        InfiniThumbnailMobUtils.LIZJ(infiniThumbsComponent.getCreationData(), c425680Gfr);
    }
}
