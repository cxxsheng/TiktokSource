package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C2274291DtI;
import X.C2402131Iu0;
import X.C425680Gfr;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniNoteThumbnailComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Unit> {
    public InfiniNoteThumbnailComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniNoteThumbnailComponent.class, "onDelete", "onDelete(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC741680SwN interfaceC741680SwN) {
        invoke2(interfaceC741680SwN);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC741680SwN p0) {
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniResourceMode type;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = (InfiniNoteThumbnailComponent) this.receiver;
        infiniNoteThumbnailComponent.getClass();
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            ThumbnailChangeCountDownTimerManager.LIZ();
        }
        System.currentTimeMillis();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = infiniNoteThumbnailComponent.vd0().LJJIJLIJ().indexOf(p0);
        infiniNoteThumbnailComponent.s0().rV("swap", false);
        if (infiniNoteThumbnailComponent.vd0().LJJIJLIJ().size() == 2) {
            if (intRef.element == 0) {
                interfaceC741680SwN = infiniNoteThumbnailComponent.vd0().LJJIJLIJ().get(1);
            } else {
                interfaceC741680SwN = infiniNoteThumbnailComponent.vd0().LJJIJLIJ().get(0);
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) interfaceC741680SwN.getData().getOriginDataList());
            if (infiniClipOriginalData != null) {
                type = infiniClipOriginalData.getType();
            } else {
                type = null;
            }
            if (type == InfiniResourceMode.VIDEO) {
                CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniNoteThumbnailComponent), "暂不支持只保留一个视频");
                CreativeMonitorExperiment.LJ("can_not_change_to_single_video");
                return;
            }
        }
        infiniNoteThumbnailComponent.s0().K81(InfiniWindowsPreviewApi.PackFrom.THUMB_SWAP_DELETE, true, true, new ALambdaS241S0300000_18(p0, intRef, infiniNoteThumbnailComponent, 114));
        ((InfiniGesturesApi) infiniNoteThumbnailComponent.h.getValue(infiniNoteThumbnailComponent, InfiniNoteThumbnailComponent.y[4])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        C425680Gfr c425680Gfr = new C425680Gfr(1, infiniNoteThumbnailComponent.d, 3);
        if (infiniNoteThumbnailComponent.w) {
            infiniNoteThumbnailComponent.s0().rW(C2402131Iu0.LIZIZ);
        }
        InfiniThumbnailMobUtils.LIZJ(infiniNoteThumbnailComponent.getCreationData(), c425680Gfr);
    }
}
