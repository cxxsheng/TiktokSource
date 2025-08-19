package com.ss.android.ugc.aweme.closefriends.entrance;

import X.C0GY5;
import X.C703150RbK;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class CloseFriendsInviteLogicComponent$scene$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public CloseFriendsInviteLogicComponent$scene$2$1(Object obj) {
        super(0, obj, CloseFriendsInviteLogicComponent.class, "hide", "hide()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CloseFriendsInviteLogicComponent closeFriendsInviteLogicComponent = (CloseFriendsInviteLogicComponent) this.receiver;
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(closeFriendsInviteLogicComponent.b);
        if (navigationSceneLIZ != null && C703150RbK.LIZ(navigationSceneLIZ, (Scene) closeFriendsInviteLogicComponent.d.getValue())) {
            navigationSceneLIZ.remove((Scene) closeFriendsInviteLogicComponent.d.getValue());
        }
    }
}
