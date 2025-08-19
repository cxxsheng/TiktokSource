package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import X.C0RZF;
import X.C0TEN;
import X.C0TQ4;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C756900Tfp;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class ActionBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public ActionBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, ActionBarComponent.class, "onCancelPublishClick", "onCancelPublishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String enterEditMethod;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        ActionBarComponent actionBarComponent = (ActionBarComponent) this.receiver;
        actionBarComponent.r.LJI(Unit.INSTANCE);
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = C0TEN.LIZJ(actionBarComponent.f12592m).rl();
        if (editPageSlideEffectMobModelRl != null && (aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
            enterEditMethod = aiCreationQueueInfo.getEnterEditMethod();
        } else {
            enterEditMethod = null;
        }
        if (Intrinsics.areEqual(enterEditMethod, "generate_notification")) {
            int i = 0;
            actionBarComponent.A0().LIZ(false);
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            int length = activityStack.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                Activity activity = activityStack[i];
                if (Intrinsics.areEqual(activity.getClass(), IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).classnameService().getInfiniEditActivity())) {
                    activity.finish();
                    break;
                }
                i++;
            }
        }
        C2268221DjV.LIZ().LJJLL();
        C0TQ4.LIZIZ = true;
        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
        Activity activityLJ = C2274291DtI.LJ(actionBarComponent);
        Intent intent = new Intent();
        intent.setFlags(536870912);
        c0rzfLIZ.LJIIJ(activityLJ, intent);
    }
}
