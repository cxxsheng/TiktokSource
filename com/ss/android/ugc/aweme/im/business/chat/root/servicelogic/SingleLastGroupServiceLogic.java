package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C859103He;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleLastGroupServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ReadOnlyProperty c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleLastGroupServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((AbsUserInfoServiceLogic) this.c.getValue(this, d[0])).LJIIZILJ().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C859103He(AFLambdaS392S0000000_34.get$arr$(CameraPositionSearchWaitTime.DEFAULT)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLastGroupServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
    }
}
