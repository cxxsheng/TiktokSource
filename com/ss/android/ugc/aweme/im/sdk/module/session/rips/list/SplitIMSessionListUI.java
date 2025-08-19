package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class SplitIMSessionListUI extends SessionListUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty listHeaderApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final SessionListHeaderApi getListHeaderApi() {
        return (SessionListHeaderApi) this.listHeaderApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public SessionListLogic provideLogic() {
        return new SplitIMSessionListLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplitIMSessionListUI.class, "listHeaderApi", "getListHeaderApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/SessionListHeaderApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitIMSessionListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.listHeaderApi$delegate = getInjectionAware().LJIIIZ(this, SessionListHeaderApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (PlatformAbility.LIZIZ.getSocialNotice().LJLJLLL()) {
            getListHeaderApi().setHeaderContainerVisibilityGone();
        }
    }
}
