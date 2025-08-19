package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C0WR3;
import X.C0X32;
import X.C1280220jJJ;
import X.C830390Wb4;
import Y.AObjectS326S0200000_8;
import Y.AObserverS250S0100000_20;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuNoNavigationDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DanmakuListLandscapePanel extends DialogFragment {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C0WR3 Companion;
    public Aweme aweme;
    public final C1280220jJJ mAccountType$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS326S0200000_8(this, Reflection.getOrCreateKotlinClass(C0X32.class), 7));
    public DanmakuListDelegatePanel delegate = new DanmakuListDelegatePanel(this, true);
    public final C1280220jJJ enterFrom$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ previousPage$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));

    private final String getMAccountType() {
        return (String) this.mAccountType$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final String getPreviousPage() {
        return (String) this.previousPage$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final C0X32 getVm() {
        return (C0X32) this.vm$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        DanmakuListDelegatePanel danmakuListDelegatePanel = this.delegate;
        danmakuListDelegatePanel.getClass();
        CrashlyticsWrapper.log("DanmakuListDelegatePanel", "onDestroy");
        danmakuListDelegatePanel.j.dispose();
        EventBusWrapper.unregister(danmakuListDelegatePanel);
        danmakuListDelegatePanel.k.LIZIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DanmakuListDelegatePanel danmakuListDelegatePanel = this.delegate;
        OScrollStateHelper oScrollStateHelper = danmakuListDelegatePanel.l;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        danmakuListDelegatePanel.l = null;
        danmakuListDelegatePanel.h = false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0WR3] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DanmakuListLandscapePanel.class, "mAccountType", "getMAccountType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DanmakuListLandscapePanel.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(DanmakuListLandscapePanel.class, "previousPage", "getPreviousPage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        Companion = new Object() { // from class: X.0WR3
        };
    }

    public final void setEnterFrom(String str) {
        C1280220jJJ c1280220jJJ = this.enterFrom$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[1];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setMAccountType(String str) {
        C1280220jJJ c1280220jJJ = this.mAccountType$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[0];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setPreviousPage(String str) {
        C1280220jJJ c1280220jJJ = this.previousPage$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[2];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.delegate.LJ(this.aweme);
        CrashlyticsWrapper.log("DanmakuListPortraitPanel", "onCreate");
        C0X32 vm = getVm();
        String enterFrom = getEnterFrom();
        String previousPage = getPreviousPage();
        String mAccountType = getMAccountType();
        vm.j = enterFrom;
        vm.k = previousPage;
        vm.l = mAccountType;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DanmakuNoNavigationDialog danmakuNoNavigationDialog = new DanmakuNoNavigationDialog(fragmentActivityRequireActivity, R.style.__res_0x7f12079a);
        danmakuNoNavigationDialog.setCanceledOnTouchOutside(true);
        Window window = danmakuNoNavigationDialog.getWindow();
        if (window != null) {
            window.setGravity(5);
            window.setLayout(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(window.getContext(), 315.0f)), -1);
        }
        return danmakuNoNavigationDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C830390Wb4.LIZ(activity).b.setValue(Boolean.FALSE);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity2);
            immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith.init();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.delegate.LJI(view);
        getVm().h.observe(this, new AObserverS250S0100000_20(this, 13));
        getVm().f.observe(this, new AObserverS250S0100000_20(this, 14));
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C830390Wb4.LIZ(activity).b.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.delegate.LJFF(inflater, viewGroup, bundle);
    }
}
