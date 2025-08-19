package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C1754270vdu;
import X.InterfaceC1728110uxi;
import X.InterfaceC1844140xyr;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class GroupPushGuideServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final SessionInfo c;
    public final ReadOnlyProperty d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupPushGuideServiceLogic.class, "pushGuideController", "getPushGuideController()Lcom/ss/android/ugc/aweme/im/sdk/notification/bean/guide/PushGuideController;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C1754270vdu.LJFF().LJIIJ(this.c, (InterfaceC1844140xyr) this.d.getValue(this, e[0]));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPushGuideServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, InterfaceC1844140xyr.class, null);
    }
}
