package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader;

import X.C01G4;
import X.C1708080uRP;
import X.C1720520ulT;
import X.C1865350yX4;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import Y.AObserverS266S0100000_36;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class SessionListHeaderUI extends NestedRipsUI<SessionHeaderLogic, C1708080uRP> implements AppBarLayout.OnOffsetChangedListener, SessionListHeaderApi, AppBarLayoutApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1865350yX4 Companion;
    public static ViewTreeObserver.OnDrawListener drawListener;
    public static final ViewTreeObserver.OnDrawListener drawListenerMayLeak;
    public final MutableLiveData<Float> appBarYLiveData;
    public final boolean isReduction;
    public AppBarLayout mAppBarLayout;
    public boolean mAppBarLayoutHideCompleted;
    public int mAppBarLayoutVerticalOffset;
    public View mDividerBottom;
    public final ViewTreeObserver.OnDrawListener mOnDrawListener;
    public View mPushGuideBgView;
    public final ReadOnlyProperty messageTabClickFromOutsideObservableApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderApi
    public MutableLiveData<Float> getAppBarYLiveData() {
        return this.appBarYLiveData;
    }

    public final View getMDividerBottom() {
        return this.mDividerBottom;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        onBindChild();
    }

    private final MessageTabEventObservableApi getMessageTabClickFromOutsideObservableApi() {
        return (MessageTabEventObservableApi) this.messageTabClickFromOutsideObservableApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        Companion.getClass();
        return R.layout.__res_0x7f0d1bf7;
    }

    public void onBindChild() {
        attach(new ALambdaS867S0100000_36(this, 634));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderApi
    public void setHeaderContainerVisibilityGone() {
        getMyView().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        AppBarLayout appBarLayout = this.mAppBarLayout;
        if (appBarLayout != null && (viewTreeObserver = appBarLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, drawListenerMayLeak);
        }
        drawListener = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yX4] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SessionListHeaderUI.class, "messageTabClickFromOutsideObservableApi", "getMessageTabClickFromOutsideObservableApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0yX4
        };
        drawListenerMayLeak = new ViewTreeObserver.OnDrawListener() { // from class: X.0yX3
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                ViewTreeObserver.OnDrawListener onDrawListener = SessionListHeaderUI.drawListener;
                if (onDrawListener != null) {
                    onDrawListener.onDraw();
                }
            }
        };
    }

    private final void initAppBarLayout() {
        ViewTreeObserver viewTreeObserver;
        this.mAppBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.a06);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.u8z);
        this.mPushGuideBgView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        AppBarLayout appBarLayout = this.mAppBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this);
        }
        drawListener = this.mOnDrawListener;
        AppBarLayout appBarLayout2 = this.mAppBarLayout;
        if (appBarLayout2 != null && (viewTreeObserver = appBarLayout2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, drawListenerMayLeak);
        }
    }

    public void initDivider() {
        this.mDividerBottom = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.rmd);
        DefaultMessageTabFlavorService.LJIJI().LJIJ((Context) getInjectionAware().get(Context.class, null), this.mDividerBottom);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi
    public boolean isAppBarAtTop() {
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        AppBarLayout appBarLayout = this.mAppBarLayout;
        CoordinatorLayout.Behavior behavior = null;
        if (appBarLayout != null) {
            layoutParams = appBarLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        }
        if ((behavior instanceof AppBarLayout.Behavior) && ((ViewOffsetBehavior) behavior).getTopAndBottomOffset() == 0) {
            return true;
        }
        return false;
    }

    public final void setMDividerBottom(View view) {
        this.mDividerBottom = view;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi
    public void setExpanded(boolean z) {
        AppBarLayout appBarLayout = this.mAppBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi
    public void setDividerVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(this.mDividerBottom, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionListHeaderUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.isReduction = ((Boolean) getInjectionAware().get(Boolean.class, "is_im_reduction")).booleanValue();
        this.appBarYLiveData = new MutableLiveData<>();
        this.messageTabClickFromOutsideObservableApi$delegate = getInjectionAware().LJI(this, MessageTabEventObservableApi.class, null);
        this.mOnDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: X.0yX2
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                Float fValueOf;
                MutableLiveData<Float> appBarYLiveData = this.a.getAppBarYLiveData();
                AppBarLayout appBarLayout = this.a.mAppBarLayout;
                if (appBarLayout != null) {
                    fValueOf = Float.valueOf(appBarLayout.getY());
                } else {
                    fValueOf = null;
                }
                appBarYLiveData.setValue(fValueOf);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        LiveData<Object> onMessageTabClickFromOutside;
        LiveData<Object> onMessageTabClickFromOutside2;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initAppBarLayout();
        initDivider();
        if (C01G4.LIZ(13)) {
            MessageTabEventObservableApi messageTabClickFromOutsideObservableApi = getMessageTabClickFromOutsideObservableApi();
            if (messageTabClickFromOutsideObservableApi != null && (onMessageTabClickFromOutside2 = messageTabClickFromOutsideObservableApi.getOnMessageTabClickFromOutside()) != null) {
                onMessageTabClickFromOutside2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS266S0100000_36(this, 10));
                return;
            }
            return;
        }
        MessageTabEventObservableApi messageTabClickFromOutsideObservableApi2 = getMessageTabClickFromOutsideObservableApi();
        if (messageTabClickFromOutsideObservableApi2 == null || (onMessageTabClickFromOutside = messageTabClickFromOutsideObservableApi2.getOnMessageTabClickFromOutside()) == null) {
            return;
        }
        onMessageTabClickFromOutside.observeForever(new AObserverS266S0100000_36(this, 11));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi, X.C15HV
    public void setExpanded(boolean z, boolean z2) {
        AppBarLayout appBarLayout = this.mAppBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(z, z2);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        this.mAppBarLayoutVerticalOffset = i;
        if (i == 0) {
            if (this.mAppBarLayoutHideCompleted) {
                C1866710yZG.LJFF("im_search_entrance_show", new HashMap());
                this.mAppBarLayoutHideCompleted = false;
                return;
            }
            return;
        }
        if (Math.abs(i) < appBarLayout.getTotalScrollRange()) {
            return;
        }
        this.mAppBarLayoutHideCompleted = true;
    }
}
