package com.ss.android.ugc.aweme.im.business.chat.feature.messagereport;

import X.C0UUQ;
import X.C1720740ulp;
import X.C1881400ywx;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ReportConfirmLogical extends BasicRipsLogic<C0UUQ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1720740ulp delegate;
    public final ReadOnlyProperty reportChatLogicApi$delegate;

    public final void onReportClick() {
        this.delegate.LIZ();
    }

    private final ListLogicApi getReportChatLogicApi() {
        return (ListLogicApi) this.reportChatLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReportConfirmLogical.class, "reportChatLogicApi", "getReportChatLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getReportChatLogicApi().getSelectedData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881400ywx(new ALambdaS918S0100000_34(this, 347)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportConfirmLogical(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.reportChatLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.delegate = new C1720740ulp((SessionInfo) getInjectionAware().get(SessionInfo.class, null), injectionAware);
    }
}
