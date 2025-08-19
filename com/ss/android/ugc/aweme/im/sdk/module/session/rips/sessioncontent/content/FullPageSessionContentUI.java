package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content;

import X.C1181604d1;
import X.C1708080uRP;
import X.C1864010yUu;
import X.InterfaceC1728110uxi;
import X.InterfaceC836510Wkw;
import Y.ASListenerS8S0000000_35;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.IndicatorClickedEventApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendContentApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarApi;
import com.ss.android.ugc.aweme.message2.viewpager.ViewPagerContainer;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class FullPageSessionContentUI extends NestedRipsUI<FullPageSessionLogic, C1708080uRP> implements PullExtendContentApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty appBarLayoutApi$delegate;
    public final ReadOnlyProperty chatSessionListUIApi$delegate;
    public final ReadOnlyProperty indicatorClickedEventApi$delegate;
    public final ReadOnlyProperty layoutManagerApiChat$delegate;
    public final ReadOnlyProperty layoutManagerApiService$delegate;
    public boolean mIsViewPagerScrolling;
    public ViewPagerContainer mViewPagerContainer;
    public final ReadOnlyProperty multiTabPagerApi$delegate;
    public final ReadOnlyProperty serviceSessionListUIApi$delegate;
    public final ReadOnlyProperty titleBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bf5;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        onBindChild();
    }

    private final AppBarLayoutApi getAppBarLayoutApi() {
        return (AppBarLayoutApi) this.appBarLayoutApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final SessionListUIApi getChatSessionListUIApi() {
        return (SessionListUIApi) this.chatSessionListUIApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final IndicatorClickedEventApi getIndicatorClickedEventApi() {
        return (IndicatorClickedEventApi) this.indicatorClickedEventApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final LayoutManagerApi getLayoutManagerApiChat() {
        return (LayoutManagerApi) this.layoutManagerApiChat$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final LayoutManagerApi getLayoutManagerApiService() {
        return (LayoutManagerApi) this.layoutManagerApiService$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final MultiTabPagerApi getMultiTabPagerApi() {
        return (MultiTabPagerApi) this.multiTabPagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final SessionListUIApi getServiceSessionListUIApi() {
        return (SessionListUIApi) this.serviceSessionListUIApi$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final TitleBarApi getTitleBarApi() {
        return (TitleBarApi) this.titleBarApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    public void onBindChild() {
        attach(new ALambdaS867S0100000_36(this, 629));
    }

    private final LayoutManagerApi getCurrentLayoutManagerApi() {
        int i = getMultiTabPagerApi().getCurrentPageSource().LIZ;
        if (i != 100) {
            if (i != 101) {
                return null;
            }
            return getLayoutManagerApiService();
        }
        return getLayoutManagerApiChat();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendContentApi, X.InterfaceC2348901GqL
    public boolean shouldPullExtendLayoutIntercept() {
        LayoutManagerApi currentLayoutManagerApi = getCurrentLayoutManagerApi();
        if (currentLayoutManagerApi == null || this.mIsViewPagerScrolling || currentLayoutManagerApi.findFirstCompletelyVisibleItemPosition() != 0) {
            return false;
        }
        if (!getAppBarLayoutApi().isAppBarAtTop() && getMultiTabPagerApi().getCurrentPageSource().LIZ != 101) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FullPageSessionContentUI.class, "multiTabPagerApi", "getMultiTabPagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessioncontent/pager/MultiTabPagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FullPageSessionContentUI.class, "indicatorClickedEventApi", "getIndicatorClickedEventApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/multtab/IndicatorClickedEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FullPageSessionContentUI.class, "titleBarApi", "getTitleBarApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/titlebar/TitleBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FullPageSessionContentUI.class, "layoutManagerApiChat", "getLayoutManagerApiChat()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FullPageSessionContentUI.class, "layoutManagerApiService", "getLayoutManagerApiService()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FullPageSessionContentUI.class, "appBarLayoutApi", "getAppBarLayoutApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/AppBarLayoutApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FullPageSessionContentUI.class, "chatSessionListUIApi", "getChatSessionListUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListUIApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(FullPageSessionContentUI.class, "serviceSessionListUIApi", "getServiceSessionListUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListUIApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullPageSessionContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.multiTabPagerApi$delegate = getInjectionAware().LJIIIZ(this, MultiTabPagerApi.class, null);
        this.indicatorClickedEventApi$delegate = getInjectionAware().LJI(this, IndicatorClickedEventApi.class, null);
        this.titleBarApi$delegate = getInjectionAware().LJIIIZ(this, TitleBarApi.class, null);
        this.layoutManagerApiChat$delegate = getInjectionAware().LJIIIZ(this, LayoutManagerApi.class, "100");
        this.layoutManagerApiService$delegate = getInjectionAware().LJIIIZ(this, LayoutManagerApi.class, "101");
        this.appBarLayoutApi$delegate = getInjectionAware().LJIIIZ(this, AppBarLayoutApi.class, "100");
        this.chatSessionListUIApi$delegate = getInjectionAware().LJI(this, SessionListUIApi.class, "100");
        this.serviceSessionListUIApi$delegate = getInjectionAware().LJI(this, SessionListUIApi.class, "101");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        LiveData<C1864010yUu> indicatorClickedEvent;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getTitleBarApi().setDividerVisible(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.lwo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewPagerContainer viewPagerContainer = (ViewPagerContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mViewPagerContainer = viewPagerContainer;
        if (viewPagerContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPagerContainer");
            viewPagerContainer = null;
        }
        viewPagerContainer.setViewPagerTouchListener(new InterfaceC836510Wkw() { // from class: X.0yUx
            @Override // X.InterfaceC836510Wkw
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC836510Wkw
            public final void LIZ() {
                this.LIZ.mIsViewPagerScrolling = false;
            }

            @Override // X.InterfaceC836510Wkw
            public final void LIZJ() {
                this.LIZ.mIsViewPagerScrolling = true;
            }
        });
        SessionListUIApi chatSessionListUIApi = getChatSessionListUIApi();
        if (chatSessionListUIApi != null) {
            chatSessionListUIApi.addOnScrollListener(new ASListenerS8S0000000_35(0));
        }
        SessionListUIApi serviceSessionListUIApi = getServiceSessionListUIApi();
        if (serviceSessionListUIApi != null) {
            serviceSessionListUIApi.addOnScrollListener(new ASListenerS8S0000000_35(1));
        }
        IndicatorClickedEventApi indicatorClickedEventApi = getIndicatorClickedEventApi();
        if (indicatorClickedEventApi != null && (indicatorClickedEvent = indicatorClickedEventApi.getIndicatorClickedEvent()) != null) {
            indicatorClickedEvent.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1181604d1(AFLambdaS394S0000000_36.get$arr$(111)));
        }
    }
}
