package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.C0S08;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C758380TiD;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPreviewBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPreviewBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniPreviewBottomBarComponent.class, "onSelectCoverClick", "onSelectCoverClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        int iIndexOf;
        int uniqueCode;
        InfiniPreviewBottomBarComponent infiniPreviewBottomBarComponent = (InfiniPreviewBottomBarComponent) this.receiver;
        infiniPreviewBottomBarComponent.getClass();
        CreativeMonitorExperiment.LJII("click_cover_entrance", new ALambdaS901S0100000_17(infiniPreviewBottomBarComponent, 634));
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) infiniPreviewBottomBarComponent.b.getValue();
        if (infiniWindowsPreviewApi != null) {
            iIndexOf = infiniWindowsPreviewApi.Ae().LJJIJLIJ().indexOf(infiniWindowsPreviewApi.r5());
        } else {
            iIndexOf = 0;
        }
        String str = ((C0S08) infiniPreviewBottomBarComponent.c.getValue(infiniPreviewBottomBarComponent, InfiniPreviewBottomBarComponent.g[0])).LIZLLL;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1185250696) {
                if (iHashCode != -250582756) {
                    if (iHashCode == 1868999779 && str.equals("old_video")) {
                        C2268221DjV.LIZ().getPublishService().LJIIL(C2274291DtI.LJ(infiniPreviewBottomBarComponent), infiniPreviewBottomBarComponent.getCreationData(), iIndexOf, 2002);
                        return;
                    }
                    return;
                }
                if (!str.equals("new_video")) {
                    return;
                }
                if (VideoCoverEditUsePixelTemplateAB.LIZ()) {
                    uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
                } else {
                    uniqueCode = 2001;
                }
                infiniPreviewBottomBarComponent.getCreationData().getEditReportModel().setToPickFrameStartTime(SystemClock.elapsedRealtime());
                C758380TiD.LIZJ(C2274291DtI.LJ(infiniPreviewBottomBarComponent), infiniPreviewBottomBarComponent.getCreationData(), uniqueCode, "normal_publish", false, VideoCoverEditUsePixelTemplateAB.LIZ(), false, 80);
                return;
            }
            if (!str.equals("images")) {
                return;
            }
            C2268221DjV.LIZ().getPublishService().LJIIL(C2274291DtI.LJ(infiniPreviewBottomBarComponent), infiniPreviewBottomBarComponent.getCreationData(), iIndexOf, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }
}
