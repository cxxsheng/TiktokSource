package com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.search;

import X.C859303Hg;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class DuoShanTitleSearchUI extends SearchUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty duoShanSessionSearchApi$delegate;
    public final ReadOnlyProperty listHeaderApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final SessionListHeaderApi getListHeaderApi() {
        return (SessionListHeaderApi) this.listHeaderApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final DuoShanSessionSearchApi getDuoShanSessionSearchApi() {
        return (DuoShanSessionSearchApi) this.duoShanSessionSearchApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuoShanTitleSearchUI.class, "listHeaderApi", "getListHeaderApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/SessionListHeaderApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DuoShanTitleSearchUI.class, "duoShanSessionSearchApi", "getDuoShanSessionSearchApi()Lcom/ss/android/ugc/aweme/im/business/duoshan/rips/titlebar/search/DuoShanSessionSearchApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        AppCompatImageView mIvSearch = getMIvSearch();
        if (mIvSearch != null) {
            mIvSearch.setAlpha(0.0f);
        }
        AppCompatImageView mIvSearch2 = getMIvSearch();
        if (mIvSearch2 != null) {
            mIvSearch2.setClickable(false);
        }
        getListHeaderApi().getAppBarYLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C859303Hg(new ALambdaS920S0100000_36(this, 142)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoShanTitleSearchUI(InterfaceC1728110uxi ripsContext, int i) {
        super(ripsContext, i);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.listHeaderApi$delegate = getInjectionAware().LJIIIZ(this, SessionListHeaderApi.class, null);
        this.duoShanSessionSearchApi$delegate = getInjectionAware().LJIIIZ(this, DuoShanSessionSearchApi.class, null);
    }
}
