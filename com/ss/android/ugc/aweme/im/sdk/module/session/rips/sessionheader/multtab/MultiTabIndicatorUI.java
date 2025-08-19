package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab;

import X.C1708080uRP;
import X.C1862110yRq;
import X.C1862180yRx;
import X.C1862200yRz;
import X.C1862450ySO;
import X.C1864010yUu;
import X.C1865690yXc;
import X.InterfaceC1728110uxi;
import Y.AObjectS515S0100000_36;
import Y.AObserverS266S0100000_36;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public class MultiTabIndicatorUI extends RipsUI<MultiTabIndicatorLogic, C1708080uRP> implements IndicatorClickedEventApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public boolean hasBootFinished;
    public final MutableLiveData<C1864010yUu> indicatorClickedEvent;
    public IMTopViewIndicator2 mPagerIndicator;
    public final Lazy orientationChangeListener$delegate;
    public final ReadOnlyProperty viewTabPagerApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c03;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.IndicatorClickedEventApi
    public MutableLiveData<C1864010yUu> getIndicatorClickedEvent() {
        return this.indicatorClickedEvent;
    }

    public final IMTopViewIndicator2 getMPagerIndicator() {
        return this.mPagerIndicator;
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final AObjectS515S0100000_36 getOrientationChangeListener() {
        return (AObjectS515S0100000_36) this.orientationChangeListener$delegate.getValue();
    }

    public final MultiTabPagerApi getViewTabPagerApi() {
        return (MultiTabPagerApi) this.viewTabPagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
        if (iMTopViewIndicator2 != null) {
            iMTopViewIndicator2.LIZLLL("onresume");
        }
    }

    private final void checkShouldHideIndicator() {
        if (getViewTabPagerApi().getPageList().size() <= 1) {
            IMLog.i("check and hide indicator");
            getMyView().setVisibility(8);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MultiTabIndicatorUI.class, "viewTabPagerApi", "getViewTabPagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessioncontent/pager/MultiTabPagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MultiTabIndicatorUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public void initAlignIndicator() {
        Integer num = C1862450ySO.LIZIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue + 1, getViewTabPagerApi().getPageList().size() - 1);
            IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
            if (iMTopViewIndicator2 != null) {
                iMTopViewIndicator2.LIZ(0.0f, iIntValue, iCoerceAtMost);
                return;
            }
            return;
        }
        IMTopViewIndicator2 iMTopViewIndicator22 = this.mPagerIndicator;
        if (iMTopViewIndicator22 == null) {
            return;
        }
        iMTopViewIndicator22.LIZ(0.0f, 0, 1);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onBootFinished() {
        super.onBootFinished();
        this.hasBootFinished = true;
        ViewPager2 viewPager2OptViewPager = getViewTabPagerApi().optViewPager();
        if (viewPager2OptViewPager == null) {
            return;
        }
        IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
        if (iMTopViewIndicator2 != null) {
            iMTopViewIndicator2.e = viewPager2OptViewPager;
            viewPager2OptViewPager.registerOnPageChangeCallback(iMTopViewIndicator2.k);
        }
        if (getFragmentCompactApi().isInPadMode()) {
            getFragmentCompactApi().registerPadOrientationChange(getOrientationChangeListener());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
        if (iMTopViewIndicator2 != null) {
            ViewPager2 viewPager2 = iMTopViewIndicator2.e;
            if (viewPager2 != null) {
                viewPager2.unregisterOnPageChangeCallback(iMTopViewIndicator2.k);
            }
            iMTopViewIndicator2.e = null;
        }
        if (getFragmentCompactApi().isInPadMode()) {
            getFragmentCompactApi().unregisterPadOrientationChange(getOrientationChangeListener());
        }
        EventBusWrapper.unregister(this);
    }

    private final void initIndicator() {
        ViewTreeObserver viewTreeObserver;
        checkShouldHideIndicator();
        IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
        if (iMTopViewIndicator2 != null && (viewTreeObserver = iMTopViewIndicator2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0yUv
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2;
                    MultiTabIndicatorUI multiTabIndicatorUI = this.a;
                    if (!multiTabIndicatorUI.hasBootFinished) {
                        multiTabIndicatorUI.initAlignIndicator();
                    }
                    IMTopViewIndicator2 mPagerIndicator = this.a.getMPagerIndicator();
                    if (mPagerIndicator != null && (viewTreeObserver2 = mPagerIndicator.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        IMTopViewIndicator2 iMTopViewIndicator22 = this.mPagerIndicator;
        if (iMTopViewIndicator22 != null) {
            iMTopViewIndicator22.LIZJ(getViewTabPagerApi());
        }
        IMTopViewIndicator2 iMTopViewIndicator23 = this.mPagerIndicator;
        if (iMTopViewIndicator23 != null) {
            iMTopViewIndicator23.d = new ALambdaS973S0100000_36(this, 28);
        }
        getViewTabPagerApi().getPageUpdateLiveData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS266S0100000_36(this, 12));
    }

    public final void setMPagerIndicator(IMTopViewIndicator2 iMTopViewIndicator2) {
        this.mPagerIndicator = iMTopViewIndicator2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUnreadCountChanged(C1862180yRx event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LJII("MultiTabIndicatorUI > NotificationIndicator unread count");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUnreadCountChanged(C1862110yRq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LJII("MultiTabIndicatorUI > receive UnreadChangeEvent");
        IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
        if (iMTopViewIndicator2 != null) {
            iMTopViewIndicator2.LIZLLL("UnreadChangeEvent");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUnreadCountChanged(C1862200yRz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.LJII("MultiTabIndicatorUI > receive InteractiveSessionUpdateEvent");
        IMTopViewIndicator2 iMTopViewIndicator2 = this.mPagerIndicator;
        if (iMTopViewIndicator2 != null) {
            iMTopViewIndicator2.LIZLLL("InteractiveSessionUpdateEvent");
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        IMTopViewIndicator2 iMTopViewIndicator2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mPagerIndicator = (IMTopViewIndicator2) myView;
        if (IMMessageTabBigFontOpt.LIZ() && (iMTopViewIndicator2 = this.mPagerIndicator) != null && (layoutParams = iMTopViewIndicator2.getLayoutParams()) != null) {
            AhaUtil.Companion.getClass();
            Context context = iMTopViewIndicator2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = C1865690yXc.LJFF(40.0f, context);
        }
        EventBusWrapper.register(this);
        if (!this.hasBootFinished) {
            initIndicator();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabIndicatorUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.viewTabPagerApi$delegate = getInjectionAware().LJIIIZ(this, MultiTabPagerApi.class, null);
        this.indicatorClickedEvent = new MutableLiveData<>();
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.orientationChangeListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 636));
    }
}
