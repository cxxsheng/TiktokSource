package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content;

import X.C1181704d2;
import X.InterfaceC1728110uxi;
import Y.ASListenerS8S0000000_35;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendContentApi;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class SingleTabContentUI extends BasicSessionContentUI implements PullExtendContentApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final boolean isReduction;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public final ReadOnlyProperty listHeaderApi$delegate;
    public ViewStub mPullDownStub;
    public final ReadOnlyProperty sessionListUIApi$delegate;
    public final ReadOnlyProperty tabSessionRootApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c01;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final SessionListHeaderApi getListHeaderApi() {
        return (SessionListHeaderApi) this.listHeaderApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final SessionListUIApi getSessionListUIApi() {
        return (SessionListUIApi) this.sessionListUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final TabSessionRootApi getTabSessionRootApi() {
        return (TabSessionRootApi) this.tabSessionRootApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final void observeOnScroll() {
        getSessionListUIApi().addOnScrollListener(new ASListenerS8S0000000_35(3));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI
    public void bindRips() {
        attach(new ALambdaS867S0100000_36(this, 631));
    }

    private final void initPullDownTips() {
        if (!this.isReduction) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u7v);
            this.mPullDownStub = viewStub;
            if (viewStub != null) {
                viewStub.inflate();
            }
            getTabSessionRootApi().getSpecActTipsShow().observe(getLifecycleOwner(), new C1181704d2(new ALambdaS920S0100000_36(this, 302)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendContentApi, X.InterfaceC2348901GqL
    public boolean shouldPullExtendLayoutIntercept() {
        if (getLayoutManagerApi().findFirstCompletelyVisibleItemPosition() == 0 && Intrinsics.areEqual(getListHeaderApi().getAppBarYLiveData().getValue(), 0.0f)) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleTabContentUI.class, "listHeaderApi", "getListHeaderApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/SessionListHeaderApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleTabContentUI.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleTabContentUI.class, "sessionListUIApi", "getSessionListUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleTabContentUI.class, "tabSessionRootApi", "getTabSessionRootApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/TabSessionRootApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initPullDownTips();
        observeOnScroll();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTabContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.listHeaderApi$delegate = getInjectionAware().LJIIIZ(this, SessionListHeaderApi.class, null);
        this.layoutManagerApi$delegate = getInjectionAware().LJIIIZ(this, LayoutManagerApi.class, null);
        this.sessionListUIApi$delegate = getInjectionAware().LJIIIZ(this, SessionListUIApi.class, null);
        this.tabSessionRootApi$delegate = getInjectionAware().LJIIIZ(this, TabSessionRootApi.class, null);
        this.isReduction = ((Boolean) getInjectionAware().get(Boolean.class, "is_im_reduction")).booleanValue();
    }
}
