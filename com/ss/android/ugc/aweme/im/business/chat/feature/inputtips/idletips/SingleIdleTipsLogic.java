package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips;

import X.C1719030uj4;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarApi;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleIdleTipsLogic extends IdleTipsLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty strangerBarApi$delegate;

    private final StrangerBarApi getStrangerBarApi() {
        return (StrangerBarApi) this.strangerBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleIdleTipsLogic.class, "strangerBarApi", "getStrangerBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/stranger/strangerbar/StrangerBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsLogic
    public boolean tryInterceptShouldCheckPriority() {
        StrangerBarApi strangerBarApi;
        LiveData<Boolean> strangerBarData;
        if (!C1719030uj4.LIZIZ(null, getSessionInfo()) || (strangerBarApi = getStrangerBarApi()) == null || (strangerBarData = strangerBarApi.getStrangerBarData()) == null || !Intrinsics.areEqual(strangerBarData.getValue(), Boolean.TRUE)) {
            return false;
        }
        postState(AFLambdaS392S0000000_34.get$arr$(76));
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleIdleTipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.strangerBarApi$delegate = getInjectionAware().LJI(this, StrangerBarApi.class, null);
    }
}
