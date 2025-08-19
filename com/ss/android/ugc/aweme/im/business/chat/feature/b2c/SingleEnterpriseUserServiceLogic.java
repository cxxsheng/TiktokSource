package com.ss.android.ugc.aweme.im.business.chat.feature.b2c;

import X.C514380Jzd;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleEnterpriseUserServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ReadOnlyProperty c;
    public final SessionInfo d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleEnterpriseUserServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((AbsUserInfoServiceLogic) this.c.getValue(this, e[0])).LJIILLIIL().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514380Jzd(new ALambdaS918S0100000_34(this, 118)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleEnterpriseUserServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
