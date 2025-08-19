package com.ss.android.ugc.aweme.im.format.rips.title.modeswitch;

import X.C0K1P;
import X.C1708070uRO;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSwitchChatModeLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.model.SwitchSource;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatTitleModeSwitchLogic extends NestedRipsLogic<C1708070uRO> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final ReadOnlyProperty formatSwitchChatModeLogic$delegate;

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatSwitchChatModeLogic getFormatSwitchChatModeLogic() {
        return (FormatSwitchChatModeLogic) this.formatSwitchChatModeLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTitleModeSwitchLogic.class, "formatSwitchChatModeLogic", "getFormatSwitchChatModeLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSwitchChatModeLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatTitleModeSwitchLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getFormatPlayServiceLogic().f.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1P(new ALambdaS918S0100000_34(this, 740)));
        getFormatSwitchChatModeLogic().c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1P(new ALambdaS918S0100000_34(this, 742)));
    }

    public final void switchChatMode(FormatChatMode toMode) {
        Intrinsics.checkNotNullParameter(toMode, "toMode");
        getFormatSwitchChatModeLogic().LJIILLIIL(toMode, SwitchSource.USER_CLICK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTitleModeSwitchLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatSwitchChatModeLogic$delegate = getInjectionAware().LJIIIZ(this, FormatSwitchChatModeLogic.class, null);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
    }
}
