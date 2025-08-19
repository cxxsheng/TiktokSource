package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.C0SZ4;
import X.C2268221DjV;
import X.C733480Sj9;
import X.InterfaceC730710Seg;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS48S1300000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniCustomBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniCustomBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniCustomBottomBarComponent.class, "onNextClick", "onNextClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List<C733480Sj9> listEmptyList;
        InfiniCustomBottomBarComponent infiniCustomBottomBarComponent = (InfiniCustomBottomBarComponent) this.receiver;
        Pair<String, String> pairLJIJ = CreationReviewerExtKt.LJIJ(infiniCustomBottomBarComponent.getCreationData());
        C0SZ4 infoStickerApi = ((InterfaceC730710Seg) infiniCustomBottomBarComponent.c.getValue(infiniCustomBottomBarComponent, InfiniCustomBottomBarComponent.j[1])).hf0().getInfoStickerApi();
        if (infoStickerApi == null || (listEmptyList = infoStickerApi.b60()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        CreativeMonitorExperiment.LJII("custom_finish", new ALambdaS48S1300000_16(infiniCustomBottomBarComponent, (InfiniCustomBottomBarComponent) pairLJIJ, (Pair<String, String>) listEmptyList, (List<? extends C733480Sj9>) "custom_finish", (String) 5));
        FlowControl flowControl = infiniCustomBottomBarComponent.e;
        if (flowControl != null) {
            C2268221DjV.LIZ().LJL().LJIIIZ(flowControl);
        }
        CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS900S0100000_16(infiniCustomBottomBarComponent, 1006));
    }
}
