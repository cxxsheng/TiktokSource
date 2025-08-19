package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.C0GKD;
import X.C0TD2;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniMomentStyleBottomBarComponent.class, "quickPublishClick", "quickPublishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        infiniMomentStyleBottomBarComponent.getClass();
        if (C0GKD.LIZ()) {
            C0TD2 c0td2 = (C0TD2) infiniMomentStyleBottomBarComponent.q.getValue(infiniMomentStyleBottomBarComponent, InfiniMomentStyleBottomBarComponent.u[10]);
            if (c0td2 != null) {
                c0td2.bU0(QuickStoryPublishScene.EDIT_BOTTOM_BAR);
                return;
            }
            return;
        }
        ((InfiniNextApi) infiniMomentStyleBottomBarComponent.j.getValue(infiniMomentStyleBottomBarComponent, InfiniMomentStyleBottomBarComponent.u[3])).Rs(System.currentTimeMillis(), false);
    }
}
