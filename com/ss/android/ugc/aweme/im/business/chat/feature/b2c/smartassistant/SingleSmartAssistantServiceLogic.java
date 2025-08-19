package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant;

import X.C1754270vdu;
import X.C20437814rN;
import X.C20459814uv;
import X.C514420Jzh;
import X.InterfaceC1728110uxi;
import X.InterfaceC20440714rq;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleSmartAssistantServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final IMUser e;
    public final ReadOnlyProperty f;
    public boolean g;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleSmartAssistantServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleSmartAssistantServiceLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleSmartAssistantServiceLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ((ChatBusinessServiceLogic) this.d.getValue(this, h[1])).c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514420Jzh(new ALambdaS918S0100000_34(this, 143)));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        if (this.g) {
            this.g = false;
            int i = C20459814uv.c - 1;
            C20459814uv.c = i;
            if (i <= 0) {
                InterfaceC20440714rq frontier = PlatformAbility.LIZIZ.getFrontier();
                C1754270vdu.LIZ().LJII();
                WsDependImpl wsDependImpl = WsDependImpl.a;
                frontier.LIZIZ(wsDependImpl);
                C20437814rN.LJII();
                wsDependImpl.LJII(C20459814uv.a);
                C20459814uv.b = false;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSmartAssistantServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ChatBusinessServiceLogic.class, null);
        this.e = (IMUser) getInjectionAware().get(IMUser.class, "mine");
        this.f = getInjectionAware().LJIIIZ(this, InputApi.class, null);
    }
}
