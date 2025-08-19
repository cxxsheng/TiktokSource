package com.ss.android.ugc.aweme.profile.guide.flow.location;

import X.C05HF;
import X.C1298280jmR;
import X.C1314060kBt;
import X.C1323710kRS;
import X.C1323720kRT;
import X.C1323760kRX;
import X.C1327970kYK;
import X.InterfaceC1323730kRU;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog;
import com.ss.android.ugc.aweme.profile.guide.flow.location.view.ProfileGuideFillFlowLocationMainView;
import com.ss.android.ugc.aweme.profile.model.SelectedLocationViewModel;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.ss.android.ugc.aweme.views.NoScrollViewPager;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowLocationDialog extends AbsProfileGuideFillFlowDialog implements C05HF {
    public static final C1323710kRS Companion = new C1323710kRS();
    public final String dialogType = "location";
    public final Lazy mMainPage$delegate;
    public final Lazy mPageViews$delegate;
    public final Lazy mPagerAdapter$delegate;
    public final Lazy mSelectedLocationViewModel$delegate;
    public final Lazy mViewModel$delegate;
    public NoScrollViewPager mViewPager;

    @JvmStatic
    public static final ProfileGuideFillFlowLocationDialog show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C1323710kRS.LIZ(fragmentManager, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public boolean canPass() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogTag() {
        return "ProfileGuideFillFlowLocationDialog";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, X.InterfaceC1327410kXQ
    public String getDialogType() {
        return this.dialogType;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void retry() {
        onClickNextBtn();
    }

    @Override // X.C05HF
    public void onClickClose() {
        dismiss("click_close");
    }

    private final C1323760kRX getMPagerAdapter() {
        return (C1323760kRX) this.mPagerAdapter$delegate.getValue();
    }

    private final SelectedLocationViewModel getMSelectedLocationViewModel() {
        return (SelectedLocationViewModel) this.mSelectedLocationViewModel$delegate.getValue();
    }

    private final C1298280jmR getMViewModel() {
        return (C1298280jmR) this.mViewModel$delegate.getValue();
    }

    private final void initObserver() {
        ProfileGuideFillFlowLocationMainView mMainPage = getMMainPage();
        if (mMainPage != null) {
            mMainPage.LIZJ(this);
        }
    }

    public final ProfileGuideFillFlowLocationMainView getMMainPage() {
        return (ProfileGuideFillFlowLocationMainView) this.mMainPage$delegate.getValue();
    }

    public final List<InterfaceC1323730kRU> getMPageViews() {
        return (List) this.mPageViews$delegate.getValue();
    }

    @Override // X.C05HF
    public void onClickPreviousBtn() {
        if (!isFirst()) {
            dismiss("click_previous");
        }
    }

    private final void onLoading() {
        List<InterfaceC1323730kRU> mPageViews = getMPageViews();
        if (mPageViews != null) {
            Iterator<T> it = mPageViews.iterator();
            while (it.hasNext()) {
                ((InterfaceC1323730kRU) it.next()).onLoading();
            }
        }
    }

    @Override // X.C05HF
    public void onClickBack() throws Resources.NotFoundException {
        List<InterfaceC1323730kRU> mPageViews = getMPageViews();
        if (mPageViews == null) {
            return;
        }
        NoScrollViewPager noScrollViewPager = this.mViewPager;
        NoScrollViewPager noScrollViewPager2 = null;
        if (noScrollViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            noScrollViewPager = null;
        }
        int currentItem = noScrollViewPager.getCurrentItem() - 1;
        if (currentItem >= 0 && currentItem < mPageViews.size()) {
            NoScrollViewPager noScrollViewPager3 = this.mViewPager;
            if (noScrollViewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            } else {
                noScrollViewPager2 = noScrollViewPager3;
            }
            noScrollViewPager2.setCurrentItem(currentItem);
        }
    }

    public ProfileGuideFillFlowLocationDialog() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mPagerAdapter$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 586));
        this.mSelectedLocationViewModel$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 587));
        this.mMainPage$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 584));
        this.mPageViews$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 585));
        this.mViewModel$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 588));
    }

    @Override // X.C05HF
    public void onClickNextBtn() {
        boolean zAreEqual;
        MutableLiveData<ArrayList<RegionLevel>> mutableLiveDataYk1;
        ArrayList<RegionLevel> value;
        NextLiveData<Boolean> nextLiveData;
        if (getActivity() == null) {
            return;
        }
        C1298280jmR mViewModel = getMViewModel();
        if (mViewModel != null && (nextLiveData = mViewModel.b) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            dismiss("click_next");
            return;
        }
        SelectedLocationViewModel mSelectedLocationViewModel = getMSelectedLocationViewModel();
        if (mSelectedLocationViewModel != null && (mutableLiveDataYk1 = mSelectedLocationViewModel.Yk1()) != null && (value = mutableLiveDataYk1.getValue()) != null) {
            C1327970kYK c1327970kYKLIZIZ = C1327970kYK.LIZIZ(value);
            if (c1327970kYKLIZIZ != null) {
                String str = c1327970kYKLIZIZ.LIZ;
                LocationResult locationResult = c1327970kYKLIZIZ.LIZLLL;
                if (locationResult != null) {
                    String country = locationResult.getCountry();
                    String province = locationResult.getProvince();
                    String city = locationResult.getCity();
                    String district = locationResult.getDistrict();
                    if (Intrinsics.areEqual(str, getCurrentUser().getIsoCountryCode()) && Intrinsics.areEqual(country, getCurrentUser().getCountry()) && Intrinsics.areEqual(province, getCurrentUser().getProvince()) && Intrinsics.areEqual(city, getCurrentUser().getCityName()) && Intrinsics.areEqual(district, getCurrentUser().getDistrict())) {
                        dismiss("click_next");
                        return;
                    } else {
                        onLoading();
                        getUserPresenter().updateLocation(str, country, province, city, district, CollectionsKt__CollectionsKt.emptyList(), c1327970kYKLIZIZ.LIZIZ);
                        return;
                    }
                }
                dismiss("click_next");
                return;
            }
            dismiss("click_next");
            return;
        }
        dismiss("click_next");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public void resetLoading(boolean z) {
        List<InterfaceC1323730kRU> mPageViews = getMPageViews();
        if (mPageViews != null) {
            Iterator<T> it = mPageViews.iterator();
            while (it.hasNext()) {
                ((InterfaceC1323730kRU) it.next()).LIZ(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        List<InterfaceC1323730kRU> mPageViews = getMPageViews();
        if (mPageViews != null) {
            Iterator<T> it = mPageViews.iterator();
            while (it.hasNext()) {
                ((InterfaceC1323730kRU) it.next()).onDismiss();
            }
        }
    }

    private final void initViewPager(View view) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mViewPager = noScrollViewPager;
        NoScrollViewPager pager = null;
        if (noScrollViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            noScrollViewPager = null;
        }
        noScrollViewPager.setAdapter(getMPagerAdapter());
        noScrollViewPager.setPagingEnabled(false);
        noScrollViewPager.setPageMargin((int) UIUtils.dip2Px(noScrollViewPager.getContext(), 18.0f));
        NoScrollViewPager noScrollViewPager2 = this.mViewPager;
        if (noScrollViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            noScrollViewPager2 = null;
        }
        Context context = noScrollViewPager2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1323720kRT c1323720kRT = new C1323720kRT(context);
        NoScrollViewPager noScrollViewPager3 = this.mViewPager;
        if (noScrollViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            pager = noScrollViewPager3;
        }
        Intrinsics.checkNotNullParameter(pager, "pager");
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(pager, c1323720kRT);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.vie50", "invpag1scr1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ViewPagerSpeedScroller", e.getStackTrace().toString());
        }
        c1323720kRT.LIZ = 750;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewPager(view);
        initObserver();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog
    public View getContentView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ad3, container, false);
    }

    @Override // X.C05HF
    public void onClickRegion(String trace, boolean z) throws Resources.NotFoundException {
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(trace, "trace");
        List<InterfaceC1323730kRU> mPageViews = getMPageViews();
        if (mPageViews == null) {
            return;
        }
        NoScrollViewPager noScrollViewPager = null;
        if (!z) {
            C1298280jmR mViewModel = getMViewModel();
            if (mViewModel != null && (nextLiveData = mViewModel.b) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            if (mPageViews.size() > 0) {
                ProfileGuideFillFlowLocationMainView mMainPage = getMMainPage();
                if (mMainPage != null) {
                    mMainPage.LIZLLL();
                }
                NoScrollViewPager noScrollViewPager2 = this.mViewPager;
                if (noScrollViewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                } else {
                    noScrollViewPager = noScrollViewPager2;
                }
                noScrollViewPager.setCurrentItem(0);
                return;
            }
            return;
        }
        NoScrollViewPager noScrollViewPager3 = this.mViewPager;
        if (noScrollViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            noScrollViewPager3 = null;
        }
        int currentItem = noScrollViewPager3.getCurrentItem() + 1;
        if (currentItem >= 1 && currentItem < mPageViews.size()) {
            InterfaceC1323730kRU interfaceC1323730kRU = mPageViews.get(currentItem);
            if (interfaceC1323730kRU instanceof C1314060kBt) {
                ((C1314060kBt) interfaceC1323730kRU).setTrace(trace);
            }
        }
        NoScrollViewPager noScrollViewPager4 = this.mViewPager;
        if (noScrollViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            noScrollViewPager = noScrollViewPager4;
        }
        noScrollViewPager.setCurrentItem(currentItem);
    }
}
