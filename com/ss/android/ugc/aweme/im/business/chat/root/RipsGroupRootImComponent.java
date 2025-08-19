package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1719280ujT;
import X.C514860K0z;
import X.InterfaceC1719060uj7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class RipsGroupRootImComponent extends C1719280ujT implements InterfaceC1719060uj7 {
    public static final /* synthetic */ KProperty<Object>[] o;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f10512m;
    public final SessionInfo n;

    @Override // X.C1719280ujT, com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1719060uj7
    public final SessionInfo getSessionInfo() {
        return this.n;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RipsGroupRootImComponent.class, "businessInfoServiceLogic", "getBusinessInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C1719280ujT
    public final void LJIJJ() {
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        super.LJIJJ();
        ChatBusinessServiceLogic chatBusinessServiceLogic = (ChatBusinessServiceLogic) this.f10512m.getValue(this, o[0]);
        if (chatBusinessServiceLogic != null && (mutableLiveData = chatBusinessServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) this.h.get(LifecycleOwner.class, null), new C514860K0z(new ALambdaS918S0100000_34(this, 659)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RipsGroupRootImComponent(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.f10512m = this.h.LJI(this, ChatBusinessServiceLogic.class, null);
        this.n = (SessionInfo) this.h.get(SessionInfo.class, null);
    }
}
