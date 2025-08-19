package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0TF3;
import X.C0TGF;
import X.C0TJP;
import X.C0TMB;
import X.C5630021h;
import X.InterfaceC746870TBi;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsPermissionCheckExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.BugFixReeditTitleTextSplit;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ReeditHelper {
    public static final C0TF3 LIZ = new C0TF3("ReeditHelper");

    public static void LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        LIZ.LIZJ("beforeReeditMob");
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        final EventMapBuilder eventMapBuilderLIZIZ = C0TGF.LIZIZ(((PublishPageParams) objLJII).a);
        CreativeMonitorExperiment.LJII("click_confirm_fix_button", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.ReeditHelper$beforeReeditMob$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        LIZ.LIZJ("saveReeditData");
        Object objLJII = diContainer.LJII(null, PublishPageParams.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        C0TMB c0tmb = (C0TMB) diContainer.LJIILIIL(null, C0TMB.class);
        InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) diContainer.LJIILIIL(null, InterfaceC746870TBi.class);
        PublishData publishData = ((PublishPageParams) objLJII).a;
        if (AnchorsPermissionCheckExperiment.LIZ() && interfaceC746870TBi != null) {
            interfaceC746870TBi.AZ0();
        }
        if (c0tmb != null) {
            c0tmb.xx(publishData.getPublishModel(), new ALambdaS955S0100000_18(publishData, 18));
        }
        publishData.getPublishModel().setText(C5630021h.LIZ(publishData.getPublishModel().getText()));
        if (!BugFixReeditTitleTextSplit.LIZ()) {
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    C0TJP.LJII(((CreationDataPublishData) publishData).getCreationData());
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.hG0(PoiPublishModel.class, new ALambdaS902S0100000_18(publishData, 380));
        }
    }
}
