package com.ss.android.ugc.gamora.recorder.inspire.search;

import X.InterfaceC685800QoR;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireSearchComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireSearchComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InspireSearchComponent.class, "doBack", "doBack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String name;
        InspireSearchComponent inspireSearchComponent = (InspireSearchComponent) this.receiver;
        InspireSearchPageStatus inspireSearchPageStatus = inspireSearchComponent.getState().LIZJ;
        InspireSearchPageStatus inspireSearchPageStatus2 = InspireSearchPageStatus.SEARCH_MIDDLE_PAGE;
        if (inspireSearchPageStatus != inspireSearchPageStatus2) {
            inspireSearchComponent.setState(AFLambdaS362S0000000_9.get$arr$(616));
            inspireSearchComponent.setState(new ALambdaS893S0100000_9(inspireSearchPageStatus2, 1150));
            InspireCategory inspireCategoryT71 = inspireSearchComponent.s0().t71();
            if (inspireCategoryT71 == null || (name = inspireCategoryT71.getName()) == null) {
                name = "";
            }
            List<String> tagList = inspireSearchComponent.getState().LJI;
            Intrinsics.checkNotNullParameter(tagList, "tagList");
            if (!tagList.isEmpty()) {
                CreativeMonitorExperiment.LJII("show_history_search_tag", new ALambdaS130S1100000_4(name, (String) tagList, (List<String>) 30));
                return;
            }
            return;
        }
        inspireSearchComponent.setState(AFLambdaS362S0000000_9.get$arr$(617));
        inspireSearchComponent.hide();
        inspireSearchComponent.n = false;
        inspireSearchComponent.s0().LJJIIJ(true);
        InterfaceC685800QoR interfaceC685800QoRT0 = inspireSearchComponent.t0();
        if (interfaceC685800QoRT0 == null) {
            return;
        }
        interfaceC685800QoRT0.LJJIIJ(true);
    }
}
