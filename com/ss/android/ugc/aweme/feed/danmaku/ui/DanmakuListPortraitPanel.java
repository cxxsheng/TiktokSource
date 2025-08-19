package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C0WR4;
import X.C0X32;
import X.C1273204rn;
import X.C1280220jJJ;
import X.C2256591DDy;
import X.C830540WbJ;
import X.C831970Wdc;
import X.InterfaceC2256481DDn;
import Y.AObjectS326S0200000_8;
import Y.AObserverS250S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DanmakuListPortraitPanel extends DuxBasicPanelFragment implements InterfaceC2256481DDn {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C0WR4 Companion;
    public Aweme aweme;
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS326S0200000_8(this, Reflection.getOrCreateKotlinClass(C0X32.class), 8));
    public final DanmakuListDelegatePanel delegate = new DanmakuListDelegatePanel(this, false);
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 347));
    public final C1280220jJJ enterFrom$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ previousPage$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ mAccountType$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    private final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final String getPreviousPage() {
        return (String) this.previousPage$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final String getMAccountType() {
        return (String) this.mAccountType$delegate.getValue(this, $$delegatedProperties[2]);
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

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DanmakuListPortraitPanel.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DanmakuListPortraitPanel.class, "previousPage", "getPreviousPage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(DanmakuListPortraitPanel.class, "mAccountType", "getMAccountType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        Companion = new C0WR4();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewLIZLLL;
        int iDp2px = UnitUtils.dp2px(16.0d);
        int iDp2px2 = UnitUtils.dp2px(14.0d);
        View view = getView();
        if (view != null) {
            view.setPadding(iDp2px, iDp2px2, iDp2px, iDp2px2 * 2);
        }
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null) {
            viewLIZLLL.setVisibility(8);
        }
    }

    public final void setEnterFrom(String str) {
        C1280220jJJ c1280220jJJ = this.enterFrom$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[0];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setMAccountType(String str) {
        C1280220jJJ c1280220jJJ = this.mAccountType$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[2];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setPreviousPage(String str) {
        C1280220jJJ c1280220jJJ = this.previousPage$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[1];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuListPanelShowing(true);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return (Dialog) PadCommonServiceImpl.LIZJ().LJJIFFI(new ALambdaS545S0200000_20(this, bundle, 48), new ALambdaS545S0200000_20(this, bundle, 50));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuListPanelShowing(false);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, false));
        setBackgroundDimEnable(C830540WbJ.LIZ());
        setAdaptNavBarColor(true);
        setExpandable(false);
        C0X32 vm = getVm();
        String enterFrom = getEnterFrom();
        String previousPage = getPreviousPage();
        String mAccountType = getMAccountType();
        vm.j = enterFrom;
        vm.k = previousPage;
        vm.l = mAccountType;
        this.delegate.LJ(this.aweme);
        CrashlyticsWrapper.log("DanmakuListPortraitPanel", "onCreate");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MaxHeightFrameLayout maxHeightFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.delegate.LJI(view);
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && (maxHeightFrameLayout = (MaxHeightFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnd)) != null) {
            maxHeightFrameLayout.setMaxHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 336, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        getVm().h.observe(this, new AObserverS250S0100000_20(this, 15));
        getVm().f.observe(this, new AObserverS250S0100000_20(this, 16));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.delegate.LJFF(inflater, viewGroup, bundle);
    }
}
