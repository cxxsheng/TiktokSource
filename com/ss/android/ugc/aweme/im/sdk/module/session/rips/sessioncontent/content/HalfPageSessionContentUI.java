package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content;

import X.C1708080uRP;
import X.C1E66;
import X.C514960K1j;
import X.InterfaceC1728110uxi;
import X.InterfaceC1864000yUt;
import X.InterfaceC1864060yUz;
import X.InterfaceC836510Wkw;
import Y.ASListenerS8S0000000_35;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionbottom.SessionBottomUIApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderApi;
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
public class HalfPageSessionContentUI extends NestedRipsUI<HalfPageSessionLogic, C1708080uRP> implements PullExtendContentApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty indicatorClickedEventApi$delegate;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public final ReadOnlyProperty listHeaderApi$delegate;
    public boolean mIsViewPagerScrolling;
    public ViewPagerContainer mViewPagerContainer;
    public final ReadOnlyProperty sessionBottomUIApi$delegate;
    public final ReadOnlyProperty sessionListUIApi$delegate;
    public final ReadOnlyProperty tabPagerApi$delegate;
    public final ReadOnlyProperty titleBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bf6;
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

    private final IndicatorClickedEventApi getIndicatorClickedEventApi() {
        return (IndicatorClickedEventApi) this.indicatorClickedEventApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final SessionListHeaderApi getListHeaderApi() {
        return (SessionListHeaderApi) this.listHeaderApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final SessionListUIApi getSessionListUIApi() {
        return (SessionListUIApi) this.sessionListUIApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final MultiTabPagerApi getTabPagerApi() {
        return (MultiTabPagerApi) this.tabPagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final TitleBarApi getTitleBarApi() {
        return (TitleBarApi) this.titleBarApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final SessionBottomUIApi getSessionBottomUIApi() {
        return (SessionBottomUIApi) this.sessionBottomUIApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    public void onBindChild() {
        attach(new ALambdaS867S0100000_36(this, 630));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.PullExtendContentApi, X.InterfaceC2348901GqL
    public boolean shouldPullExtendLayoutIntercept() {
        if (Intrinsics.areEqual(getListHeaderApi().getAppBarYLiveData().getValue(), 0.0f) && !this.mIsViewPagerScrolling) {
            C1E66 currentUI = getTabPagerApi().getCurrentUI();
            if (currentUI instanceof SessionListUI) {
                if (((SessionListUI) currentUI).findFirstCompletelyVisibleItemPosition() != 0) {
                    return false;
                }
                return true;
            }
            if (currentUI instanceof InterfaceC1864060yUz) {
                return ((InterfaceC1864060yUz) currentUI).LIZ();
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HalfPageSessionContentUI.class, "tabPagerApi", "getTabPagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessioncontent/pager/MultiTabPagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HalfPageSessionContentUI.class, "listHeaderApi", "getListHeaderApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/SessionListHeaderApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HalfPageSessionContentUI.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(HalfPageSessionContentUI.class, "titleBarApi", "getTitleBarApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/titlebar/TitleBarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(HalfPageSessionContentUI.class, "sessionBottomUIApi", "getSessionBottomUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionbottom/SessionBottomUIApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(HalfPageSessionContentUI.class, "sessionListUIApi", "getSessionListUIApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/SessionListUIApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(HalfPageSessionContentUI.class, "indicatorClickedEventApi", "getIndicatorClickedEventApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/multtab/IndicatorClickedEventApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfPageSessionContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.tabPagerApi$delegate = getInjectionAware().LJIIIZ(this, MultiTabPagerApi.class, null);
        this.listHeaderApi$delegate = getInjectionAware().LJIIIZ(this, SessionListHeaderApi.class, null);
        this.layoutManagerApi$delegate = getInjectionAware().LJIIIZ(this, LayoutManagerApi.class, null);
        this.titleBarApi$delegate = getInjectionAware().LJIIIZ(this, TitleBarApi.class, null);
        this.sessionBottomUIApi$delegate = getInjectionAware().LJIIIZ(this, SessionBottomUIApi.class, null);
        this.sessionListUIApi$delegate = getInjectionAware().LJIIIZ(this, SessionListUIApi.class, null);
        this.indicatorClickedEventApi$delegate = getInjectionAware().LJIIIZ(this, IndicatorClickedEventApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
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
        viewPagerContainer.setViewPagerTouchListener(new InterfaceC836510Wkw() { // from class: X.0yUy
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
        getSessionListUIApi().addOnScrollListener(new ASListenerS8S0000000_35(2));
        getIndicatorClickedEventApi().getIndicatorClickedEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514960K1j(AFLambdaS394S0000000_36.get$arr$(112)));
        getTabPagerApi().addTabChangedObserver(new InterfaceC1864000yUt() { // from class: X.0yUw
            @Override // X.InterfaceC1864000yUt
            public final void LIZIZ(int i) {
                if (i != 100 && i != 103) {
                    this.LIZ.getSessionBottomUIApi().setSessionBottomVisibility(8);
                } else {
                    this.LIZ.getSessionBottomUIApi().setSessionBottomVisibility(0);
                }
            }
        });
    }
}
