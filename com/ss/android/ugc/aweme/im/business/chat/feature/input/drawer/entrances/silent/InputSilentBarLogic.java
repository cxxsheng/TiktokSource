package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent;

import X.C1718680uiV;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.thread.ThreadSupportInputServiceLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class InputSilentBarLogic extends NestedRipsLogic<C1718680uiV> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty groupSilentServiceLogic$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty threadSupportInputServiceLogic$delegate;

    private final GroupSilentServiceLogic getGroupSilentServiceLogic() {
        return (GroupSilentServiceLogic) this.groupSilentServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ThreadSupportInputServiceLogic getThreadSupportInputServiceLogic() {
        return (ThreadSupportInputServiceLogic) this.threadSupportInputServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputSilentBarLogic.class, "groupSilentServiceLogic", "getGroupSilentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupSilentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputSilentBarLogic.class, "threadSupportInputServiceLogic", "getThreadSupportInputServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/thread/ThreadSupportInputServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputSilentBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.groupSilentServiceLogic$delegate = getInjectionAware().LJI(this, GroupSilentServiceLogic.class, null);
        this.threadSupportInputServiceLogic$delegate = getInjectionAware().LJI(this, ThreadSupportInputServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
