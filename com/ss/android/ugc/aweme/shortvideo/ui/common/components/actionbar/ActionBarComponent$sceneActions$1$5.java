package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import X.C0TMB;
import X.C2274291DtI;
import X.C680160QfL;
import X.C714260RtF;
import X.InterfaceC748900TJd;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class ActionBarComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public ActionBarComponent$sceneActions$1$5(Object obj) {
        super(0, obj, ActionBarComponent.class, "onPublishPreviewClick", "onPublishPreviewClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws UnsupportedBranchException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws UnsupportedBranchException {
        Boolean boolValueOf;
        InterfaceC748900TJd interfaceC748900TJd;
        ActionBarComponent actionBarComponent = (ActionBarComponent) this.receiver;
        C680160QfL c680160QfL = actionBarComponent.e;
        KProperty<?>[] kPropertyArr = ActionBarComponent.f12591t;
        C0TMB c0tmb = (C0TMB) c680160QfL.getValue(actionBarComponent, kPropertyArr[3]);
        if (c0tmb != null) {
            c0tmb.xx(actionBarComponent.f12592m.getPublishModel(), AFLambdaS431S0000000_18.get$arr$(3));
        }
        PublishMobHelper.LJIIJ(actionBarComponent.f12592m, 1);
        if (actionBarComponent.f12592m.getBusinessType().LIZIZ) {
            ReeditData reeditData = actionBarComponent.f12592m.getReeditData();
            if (reeditData != null) {
                boolValueOf = Boolean.valueOf(reeditData.j);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && (interfaceC748900TJd = (InterfaceC748900TJd) actionBarComponent.f.getValue(actionBarComponent, kPropertyArr[4])) != null && !interfaceC748900TJd.L0()) {
                interfaceC748900TJd.y5(new ALambdaS848S0100000_17(actionBarComponent, 219));
                interfaceC748900TJd.q7();
                return;
            }
        }
        PublishData publishData = actionBarComponent.f12592m;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                C714260RtF.LIZ(C2274291DtI.LJ(actionBarComponent), new InfiniCoverEditData(((CreationDataPublishData) publishData).getCreationData(), 0), actionBarComponent.f12592m.getReeditData(), null);
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }
}
