package com.ss.android.ugc.aweme.nativetext;

import com.bytedance.als.ui.UIStateComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$20 extends FunctionReferenceImpl implements Function1<User, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$20(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onSelectMentionUser", "onSelectMentionUser(Lcom/ss/android/ugc/aweme/profile/model/User;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(User user) {
        invoke2(user);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(User user) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        if (user != null) {
            uIStateComponent.setState(new ALambdaS901S0100000_17(user, 95));
        }
    }
}
