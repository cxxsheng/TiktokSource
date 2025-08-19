package com.ss.android.ugc.aweme.shortvideo.payment.qualification.verification;

import X.C0G0D;
import X.C0K30;
import X.C0TGR;
import X.C1399990mQU;
import X.C816420Vtd;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ChargePermissonInfo;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.module.QualificationVerificationRootModule;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class PaymentQualificationVerificationBottomPanel extends BottomSheetDialogFragment {
    public static final C816420Vtd Companion = new Object() { // from class: X.0Vtd
    };
    public C0TGR param;
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 577));
    public final QUIManager rootUIManager = new QUIManager();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogBehavior();
    }

    private final C1399990mQU getVm() {
        return (C1399990mQU) this.vm$delegate.getValue();
    }

    private final void mobPanelShow() {
        CreativeMonitorExperiment.LJII("paidvideo_unavailable_page_show", new ALambdaS902S0100000_18(this, 156));
    }

    public final void mobPanelClick() {
        CreativeMonitorExperiment.LJII("paidvideo_unavailable_page_click", new ALambdaS902S0100000_18(this, 155));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.rootUIManager.unbind(QualificationVerificationRootModule.class);
    }

    private final void initDialogBehavior() {
        Object parent;
        CoordinatorLayout.LayoutParams layoutParams;
        View view;
        View view2 = getView();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if (!(layoutParams2 instanceof CoordinatorLayout.LayoutParams) || (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) == null || !(layoutParams.getBehavior() instanceof ViewPagerBottomSheetBehavior)) {
            return;
        }
        CoordinatorLayout.Behavior behavior = layoutParams.getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetBehavior<android.view.View>");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ((ViewPagerBottomSheetBehavior) behavior).setPeekHeight(DuxUnitExtensionKt.LIZIZ(contextRequireContext));
    }

    private final String getFailedItem() {
        PaymentChargePermissionResponse paymentChargePermissionResponse;
        ArrayList<ChargePermissonInfo> permissionInfos;
        Boolean boolValueOf;
        boolean z;
        String strRelease;
        C0TGR c0tgr = this.param;
        String strRelease2 = "";
        if (c0tgr == null || (paymentChargePermissionResponse = c0tgr.a) == null || (permissionInfos = paymentChargePermissionResponse.getPermissionInfos()) == null) {
            return "";
        }
        Iterator<ChargePermissonInfo> it = permissionInfos.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z2 = true;
        while (it.hasNext()) {
            ChargePermissonInfo next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ChargePermissonInfo chargePermissonInfo = next;
            if (!Intrinsics.areEqual(chargePermissonInfo.getPermission(), Boolean.TRUE)) {
                if (chargePermissonInfo.getDenySubTypes() != null && (!r1.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Iterator<Integer> it2 = chargePermissonInfo.getDenySubTypes().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Integer next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        int iIntValue = next2.intValue();
                        Integer type = chargePermissonInfo.getType();
                        if (type != null) {
                            type.intValue();
                            if (z2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease2);
                                sb.append(chargePermissonInfo.getType());
                                strRelease = StringBuilderCache.release(sb);
                                z2 = false;
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease2);
                                sb2.append(',');
                                sb2.append(chargePermissonInfo.getType());
                                strRelease = StringBuilderCache.release(sb2);
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append('-');
                            sb3.append(iIntValue);
                            strRelease2 = StringBuilderCache.release(sb3);
                        }
                    }
                } else {
                    Integer type2 = chargePermissonInfo.getType();
                    if (type2 != null) {
                        type2.intValue();
                        if (z2) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease2);
                            sb4.append(chargePermissonInfo.getType());
                            strRelease2 = StringBuilderCache.release(sb4);
                            z2 = false;
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease2);
                            sb5.append(',');
                            sb5.append(chargePermissonInfo.getType());
                            strRelease2 = StringBuilderCache.release(sb5);
                        }
                    }
                }
            }
        }
        if (!z2) {
            C0TGR c0tgr2 = this.param;
            if (c0tgr2 != null) {
                boolValueOf = Boolean.valueOf(c0tgr2.c);
            } else {
                boolValueOf = null;
            }
            if (C0G0D.LIZLLL(boolValueOf)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease2);
                sb6.append(",4");
                return StringBuilderCache.release(sb6);
            }
            return strRelease2;
        }
        return strRelease2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1204db);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new ViewPagerBottomSheetDialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.shortvideo.payment.qualification.verification.PaymentQualificationVerificationBottomPanel.onCreateDialog.1
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void onCreate(Bundle bundle2) {
                super.onCreate(bundle2);
                Window window = getWindow();
                if (window != null) {
                    window.setStatusBarColor(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                }
                final PaymentQualificationVerificationBottomPanel paymentQualificationVerificationBottomPanel = PaymentQualificationVerificationBottomPanel.this;
                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.0Vtc
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        paymentQualificationVerificationBottomPanel.mobPanelClick();
                    }
                });
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.rootUIManager.bind(QualificationVerificationRootModule.class, this.param);
        mobPanelShow();
        getVm().n.observe(getViewLifecycleOwner(), new C0K30(new ALambdaS896S0100000_12(this, 820)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            this.rootUIManager.init(new QualificationVerificationRootModule(), context, this);
        }
        return this.rootUIManager.rootView();
    }

    public final void showPanel(FragmentManager fragmentManager, String tag, C0TGR enterParam) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        this.param = enterParam;
        enterParam.b.put("failed_item", getFailedItem());
        if (!fragmentManager.isStateSaved() && !fragmentManager.isDestroyed()) {
            show(fragmentManager, tag);
        } else {
            ALog.d("PaymentQualificationVerificationBottomPanel", "fragmentManager status is unavailable");
        }
    }
}
