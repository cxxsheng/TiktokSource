package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.C2274291DtI;
import android.app.Activity;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class BottomBarComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public BottomBarComponent$sceneActions$1$2(Object obj) {
        super(0, obj, BottomBarComponent.class, "publishClick", "publishClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FragmentActivity fragmentActivity;
        BottomBarComponent bottomBarComponent = (BottomBarComponent) this.receiver;
        boolean z = bottomBarComponent.x0().d;
        Activity activityLJ = C2274291DtI.LJ(bottomBarComponent);
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null && z && Build.VERSION.SDK_INT < 30) {
            CheckStoragePermissionKt.LIZ(fragmentActivity, new ALambdaS860S0100000_29(bottomBarComponent, 708), new ALambdaS554S0200000_29(fragmentActivity, bottomBarComponent, 60), new ALambdaS554S0200000_29(fragmentActivity, bottomBarComponent, 61));
            return;
        }
        DraftAndPublishApi draftAndPublishApiU0 = bottomBarComponent.u0();
        if (draftAndPublishApiU0 == null) {
            return;
        }
        draftAndPublishApiU0.zI(DraftAndPublishApi.PublishFrom.BOTTOM_BAR);
    }
}
