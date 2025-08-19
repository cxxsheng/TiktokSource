package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.C0S08;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C758380TiD;
import android.app.Activity;
import com.ss.android.ugc.aweme.property.SocialCamCoverFix;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CustomInfiniPreviewBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public CustomInfiniPreviewBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, CustomInfiniPreviewBottomBarComponent.class, "onSelectCoverClick", "onSelectCoverClick()V", 0);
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
        CustomInfiniPreviewBottomBarComponent customInfiniPreviewBottomBarComponent = (CustomInfiniPreviewBottomBarComponent) this.receiver;
        customInfiniPreviewBottomBarComponent.getClass();
        CreativeMonitorExperiment.LJII("click_cover_entrance", new ALambdaS901S0100000_17(customInfiniPreviewBottomBarComponent, 633));
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) customInfiniPreviewBottomBarComponent.b.getValue();
        boolean z = false;
        if (infiniWindowsPreviewApi != null) {
            iIndexOf = infiniWindowsPreviewApi.Ae().LJJIJLIJ().indexOf(infiniWindowsPreviewApi.r5());
        } else {
            iIndexOf = 0;
        }
        String str = ((C0S08) customInfiniPreviewBottomBarComponent.c.getValue(customInfiniPreviewBottomBarComponent, CustomInfiniPreviewBottomBarComponent.g[0])).LIZLLL;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1185250696) {
                if (iHashCode != -250582756) {
                    if (iHashCode == 1868999779 && str.equals("old_video")) {
                        C2268221DjV.LIZ().getPublishService().LJIIL(C2274291DtI.LJ(customInfiniPreviewBottomBarComponent), customInfiniPreviewBottomBarComponent.getCreationData(), iIndexOf, 2002);
                        return;
                    }
                    return;
                }
                if (!str.equals("new_video")) {
                    return;
                }
                if (VideoCoverEditUsePixelTemplateAB.LIZ() && ((Boolean) SocialCamCoverFix.LIZ.getValue()).booleanValue()) {
                    uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
                } else {
                    uniqueCode = 2001;
                }
                Activity activityLJ = C2274291DtI.LJ(customInfiniPreviewBottomBarComponent);
                CreationData creationData = customInfiniPreviewBottomBarComponent.getCreationData();
                if (VideoCoverEditUsePixelTemplateAB.LIZ() && ((Boolean) SocialCamCoverFix.LIZ.getValue()).booleanValue()) {
                    z = true;
                }
                C758380TiD.LIZJ(activityLJ, creationData, uniqueCode, "normal_publish", false, z, false, 80);
                return;
            }
            if (!str.equals("images")) {
                return;
            }
            C2268221DjV.LIZ().getPublishService().LJIIL(C2274291DtI.LJ(customInfiniPreviewBottomBarComponent), customInfiniPreviewBottomBarComponent.getCreationData(), iIndexOf, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }
}
