package com.ss.android.ugc.aweme.tools.infini.previewtabs;

import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.previewv2.PreviewType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPreviewPageTabsComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniPreviewPageTabsComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InfiniPreviewPageTabsComponent.class, "onTabSelected", "onTabSelected(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        PreviewType previewType;
        String type;
        InfiniPreviewPageTabsComponent infiniPreviewPageTabsComponent = (InfiniPreviewPageTabsComponent) this.receiver;
        EditReportModel editReportModel = infiniPreviewPageTabsComponent.getCreationData().getEditReportModel();
        if (i == 0) {
            previewType = PreviewType.SINGLE;
            if (previewType == null) {
                type = null;
            }
            editReportModel.setPublishPreviewType(type);
            CreativeMonitorExperiment.LJII("change_video_preview_tab", new ALambdaS121S0101000_17(infiniPreviewPageTabsComponent, i, 21));
        }
        previewType = PreviewType.DOUBLE;
        type = previewType.getType();
        editReportModel.setPublishPreviewType(type);
        CreativeMonitorExperiment.LJII("change_video_preview_tab", new ALambdaS121S0101000_17(infiniPreviewPageTabsComponent, i, 21));
    }
}
