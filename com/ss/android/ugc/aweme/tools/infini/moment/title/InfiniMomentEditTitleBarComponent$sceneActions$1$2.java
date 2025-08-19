package com.ss.android.ugc.aweme.tools.infini.moment.title;

import X.C2268221DjV;
import X.C679460QeD;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniMomentEditTitleBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentEditTitleBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, C679460QeD.class, "onTopRightIconClick", "onTopRightIconClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FragmentActivity fragmentActivity;
        C679460QeD c679460QeD = (C679460QeD) this.receiver;
        Activity activity = (Activity) c679460QeD.e.getValue(c679460QeD, C679460QeD.i[2]);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C2268221DjV.LIZ().LJJIJ().showNewMomentSettingsDialog(fragmentActivity);
        }
    }
}
