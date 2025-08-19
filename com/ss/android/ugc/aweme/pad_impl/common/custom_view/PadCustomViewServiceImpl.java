package com.ss.android.ugc.aweme.pad_impl.common.custom_view;

import O.O;
import X.AnonymousClass0850;
import X.C0IIG;
import X.C10D1;
import X.C192418109l;
import X.C1CYH;
import X.C1D8O;
import X.C1DE0;
import X.C1DE1;
import X.C1DE8;
import X.C2254331D5g;
import X.C2256541DDt;
import X.C2256591DDy;
import X.C773890UHg;
import X.C965900b8L;
import X.InterfaceC192417109k;
import X.InterfaceC2256481DDn;
import X.InterfaceC2256511DDq;
import X.InterfaceC2256521DDr;
import X.InterfaceC2256531DDs;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowDirection;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowPosition;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadAdaptBubbleDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadAdaptCustomDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadAdaptInnerCloseDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadAdaptTopBarDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadAdaptTopButtonDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadAdaptTopTitleDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter.PadBaseAdaptDialogAdapter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.custom_view.PadObserveKBConstraintLayout;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.experiment.PadBottomSheetDialogOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenSynchronizationExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class PadCustomViewServiceImpl implements IPadCustomViewService {
    public static volatile PadCustomViewServiceImpl LIZIZ;
    public Boolean LIZ;

    public static PadCustomViewServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (PadCustomViewServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PadCustomViewServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IPadCustomViewService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadCustomViewService.class, false);
        if (serviceFromMap != null) {
            return (IPadCustomViewService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final boolean LJI() {
        boolean z;
        if (this.LIZ == null) {
            Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (C2256541DDt.LIZIZ() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
                z = true;
            } else {
                z = false;
            }
            this.LIZ = Boolean.valueOf(z);
        }
        Boolean bool = this.LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final boolean LJIILL(InterfaceC2256481DDn interfaceC2256481DDn) {
        if (LIZLLL(interfaceC2256481DDn) && C2256541DDt.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final int LJIILLIIL(boolean z) {
        if (C0IIG.LIZ()) {
            return C2256541DDt.LJIIIIZZ();
        }
        return -2;
    }

    public static void LIZ(Dialog dialog) {
        if (!C2256541DDt.LIZ()) {
            return;
        }
        final WeakReference weakReference = new WeakReference(dialog);
        AppContextManager.INSTANCE.getApplicationContext().getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0IIH
            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                try {
                    try {
                        Dialog dialog2 = weakReference.get();
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.cus5.PadCustomViewServiceImpl$autoDismissDialogByConfigChange$1", "ocon22cha1", "java/lang/Exception", ProfileManager.VERSION);
                        C109X.LIZIZ("PadCustomViewServiceImpl", O.C("dismiss dialog error:", e.getMessage()));
                    }
                } finally {
                    AppContextManager.INSTANCE.getApplicationContext().unregisterComponentCallbacks(this);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final boolean LJIIJJI(InterfaceC2256481DDn interfaceC2256481DDn) {
        C2256591DDy padAdaptDialogConfig;
        if (interfaceC2256481DDn != null && (padAdaptDialogConfig = interfaceC2256481DDn.getPadAdaptDialogConfig()) != null && !padAdaptDialogConfig.LJIIJ && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return false;
        }
        Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        return LJI();
    }

    public final boolean LIZLLL(InterfaceC2256481DDn interfaceC2256481DDn) {
        if (C2256541DDt.LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
            InterfaceC192417109k.LIZ.getClass();
            if (!Intrinsics.areEqual(breakPointClassLJIIIZ, C192418109l.LIZIZ) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LIZJ)) {
                if (Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LIZLLL)) {
                    if (((C1CYH) PadBottomSheetDialogOptExperiment.LIZIZ.getValue()).LIZLLL()) {
                        return LJIIJJI(interfaceC2256481DDn);
                    }
                    return false;
                }
                return LJIIJJI(interfaceC2256481DDn);
            }
            return false;
        }
        return LJIIJJI(interfaceC2256481DDn);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final int LJIIIIZZ(int i, boolean z) {
        if (LJI()) {
            if (z) {
                return R.style.__res_0x7f1209c5;
            }
            return R.style.__res_0x7f1209c6;
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final Dialog LJIILJJIL(InterfaceC2256481DDn padAdaptFragmentAdapter, Object castItem) {
        int i;
        Fragment fragment;
        Context context;
        C1DE8 c1de8;
        Intrinsics.checkNotNullParameter(padAdaptFragmentAdapter, "padAdaptFragmentAdapter");
        Intrinsics.checkNotNullParameter(castItem, "castItem");
        PadBaseAdaptDialogAdapter padBaseAdaptDialogAdapter = null;
        if (LJIIJJI(padAdaptFragmentAdapter)) {
            int i2 = C2256541DDt.LIZ;
            if (padAdaptFragmentAdapter.getPadAdaptDialogConfig().LJ) {
                i = R.style.__res_0x7f1209c5;
            } else {
                i = R.style.__res_0x7f1209c6;
            }
            if ((castItem instanceof BottomSheetDialogFragment) && (fragment = (Fragment) castItem) != null && (context = fragment.getContext()) != null) {
                if (padAdaptFragmentAdapter instanceof InterfaceC2256521DDr) {
                    padBaseAdaptDialogAdapter = new PadAdaptTopBarDialogAdapter(context, i);
                } else if (padAdaptFragmentAdapter instanceof C1DE1) {
                    padBaseAdaptDialogAdapter = new PadAdaptTopTitleDialogAdapter(context, i);
                } else if (padAdaptFragmentAdapter instanceof InterfaceC2256531DDs) {
                    padBaseAdaptDialogAdapter = new PadAdaptTopButtonDialogAdapter(context, i);
                } else if (padAdaptFragmentAdapter instanceof C1D8O) {
                    padBaseAdaptDialogAdapter = new PadAdaptInnerCloseDialogAdapter(context, i);
                } else if ((padAdaptFragmentAdapter instanceof C1DE8) && (c1de8 = (C1DE8) padAdaptFragmentAdapter) != null && c1de8.getPadBubbleAnchorConfig() != null) {
                    padBaseAdaptDialogAdapter = new PadAdaptBubbleDialogAdapter(context, i);
                } else if (padAdaptFragmentAdapter instanceof InterfaceC2256511DDq) {
                    padBaseAdaptDialogAdapter = new PadAdaptCustomDialogAdapter(context, i);
                } else {
                    padBaseAdaptDialogAdapter = new PadBaseAdaptDialogAdapter(context, i);
                }
                padBaseAdaptDialogAdapter.setPadAdaptFunctionForDialog(padAdaptFragmentAdapter);
            }
        }
        return padBaseAdaptDialogAdapter;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final int LJIIIZ(int i, boolean z) {
        if (LJI()) {
            float f = AnonymousClass0850.LIZ;
            if (C2254331D5g.LIZIZ.LIZIZ()) {
                if (z) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
                    InterfaceC192417109k.LIZ.getClass();
                    if (!Intrinsics.areEqual(breakPointClassLJIIIZ, C192418109l.LIZIZ) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LJ)) {
                        return -2;
                    }
                    return -1;
                }
                DuxWindowAdaptManager.INSTANCE.getClass();
                BreakPointClass breakPointClassLJIIIZ2 = DuxWindowAdaptManager.LJIIIZ();
                InterfaceC192417109k.LIZ.getClass();
                if (!Intrinsics.areEqual(breakPointClassLJIIIZ2, C192418109l.LIZIZ) && !Intrinsics.areEqual(breakPointClassLJIIIZ2, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIIIZ2, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIIIZ2, BreakPointClass.LJ)) {
                    if (!Intrinsics.areEqual(breakPointClassLJIIIZ2, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIIIZ2, BreakPointClass.LJI)) {
                        return AnonymousClass0850.LIZLLL;
                    }
                    return AnonymousClass0850.LIZJ;
                }
                return -1;
            }
            if (AppMonitor.INSTANCE.getCurrentActivity() == null || r0.getResources().getDisplayMetrics().widthPixels < AnonymousClass0850.LIZ) {
                return i;
            }
            return AnonymousClass0850.LIZIZ;
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final BottomSheetDialog LJIIJ(InterfaceC2256481DDn interfaceC2256481DDn, Context context, int i) {
        int i2;
        PadBaseAdaptDialogAdapter padBaseAdaptDialogAdapter;
        C1DE8 c1de8;
        C2256591DDy padAdaptDialogConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZLLL(interfaceC2256481DDn)) {
            int i3 = C2256541DDt.LIZ;
            if (interfaceC2256481DDn != null && (padAdaptDialogConfig = interfaceC2256481DDn.getPadAdaptDialogConfig()) != null && !padAdaptDialogConfig.LJ) {
                i2 = R.style.__res_0x7f1209c6;
            } else {
                i2 = R.style.__res_0x7f1209c5;
            }
            if (interfaceC2256481DDn instanceof InterfaceC2256521DDr) {
                padBaseAdaptDialogAdapter = new PadAdaptTopBarDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof C1DE1) {
                padBaseAdaptDialogAdapter = new PadAdaptTopTitleDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof InterfaceC2256531DDs) {
                padBaseAdaptDialogAdapter = new PadAdaptTopButtonDialogAdapter(context, i2);
            } else if ((interfaceC2256481DDn instanceof C1DE8) && (c1de8 = (C1DE8) interfaceC2256481DDn) != null && c1de8.getPadBubbleAnchorConfig() != null) {
                padBaseAdaptDialogAdapter = new PadAdaptBubbleDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof InterfaceC2256511DDq) {
                padBaseAdaptDialogAdapter = new PadAdaptCustomDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof C1D8O) {
                padBaseAdaptDialogAdapter = new PadAdaptInnerCloseDialogAdapter(context, i2);
            } else {
                padBaseAdaptDialogAdapter = new PadBaseAdaptDialogAdapter(context, i2);
            }
            padBaseAdaptDialogAdapter.setPadAdaptFunctionForDialog(interfaceC2256481DDn);
            return padBaseAdaptDialogAdapter;
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, i);
        LIZ(bottomSheetDialog);
        return bottomSheetDialog;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final View LJIIL(View view, InterfaceC2256481DDn dialogAdapter, boolean z, Object catItem) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<View> children;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(dialogAdapter, "dialogAdapter");
        Intrinsics.checkNotNullParameter(catItem, "catItem");
        if (z && LJIILL(dialogAdapter) && view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.color.transparent);
        }
        if ((catItem instanceof Dialog) && C2256541DDt.LIZ() && (window = ((Dialog) catItem).getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            Object objFirstOrNull = null;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehu);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (children = DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) children);
            }
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(R.id.f2x, objFirstOrNull);
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final Dialog LJIIZILJ(InterfaceC2256481DDn interfaceC2256481DDn, Context context, int i, Function0<? extends Dialog> originCreator) {
        int i2;
        PadBaseAdaptDialogAdapter padBaseAdaptDialogAdapter;
        C1DE8 c1de8;
        C2256591DDy padAdaptDialogConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originCreator, "originCreator");
        if (LIZLLL(interfaceC2256481DDn)) {
            int i3 = C2256541DDt.LIZ;
            if (interfaceC2256481DDn != null && (padAdaptDialogConfig = interfaceC2256481DDn.getPadAdaptDialogConfig()) != null && !padAdaptDialogConfig.LJ) {
                i2 = R.style.__res_0x7f1209c6;
            } else {
                i2 = R.style.__res_0x7f1209c5;
            }
            if (interfaceC2256481DDn instanceof InterfaceC2256521DDr) {
                padBaseAdaptDialogAdapter = new PadAdaptTopBarDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof C1DE1) {
                padBaseAdaptDialogAdapter = new PadAdaptTopTitleDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof InterfaceC2256531DDs) {
                padBaseAdaptDialogAdapter = new PadAdaptTopButtonDialogAdapter(context, i2);
            } else if ((interfaceC2256481DDn instanceof C1DE8) && (c1de8 = (C1DE8) interfaceC2256481DDn) != null && c1de8.getPadBubbleAnchorConfig() != null) {
                padBaseAdaptDialogAdapter = new PadAdaptBubbleDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof InterfaceC2256511DDq) {
                padBaseAdaptDialogAdapter = new PadAdaptCustomDialogAdapter(context, i2);
            } else if (interfaceC2256481DDn instanceof C1D8O) {
                padBaseAdaptDialogAdapter = new PadAdaptInnerCloseDialogAdapter(context, i2);
            } else {
                padBaseAdaptDialogAdapter = new PadBaseAdaptDialogAdapter(context, i2);
            }
            padBaseAdaptDialogAdapter.setPadAdaptFunctionForDialog(interfaceC2256481DDn);
            return padBaseAdaptDialogAdapter;
        }
        Dialog dialogInvoke = originCreator.invoke();
        LIZ(dialogInvoke);
        return dialogInvoke;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final View LJIILIIL(int i, View view, ViewGroup.LayoutParams layoutParams, InterfaceC2256481DDn dialogAdapter, Object castItem) {
        Activity activityLIZLLL;
        Pair pair;
        ViewParent parent;
        ViewGroup viewGroup;
        InterfaceC2256511DDq interfaceC2256511DDq;
        int iLJII;
        ConstraintLayout.LayoutParams layoutParams2;
        C1DE8 c1de8;
        PadBubbleDialogAnchorConfig padBubbleAnchorConfig;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f;
        ConstraintLayout.LayoutParams layoutParams3;
        int i14;
        int i15;
        int i16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewInflate = view;
        Intrinsics.checkNotNullParameter(dialogAdapter, "dialogAdapter");
        Intrinsics.checkNotNullParameter(castItem, "castItem");
        if (!LIZLLL(dialogAdapter) || (activityLIZLLL = C2256541DDt.LIZLLL(castItem)) == null) {
            return null;
        }
        if (C2256541DDt.LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            pair = new Pair(Integer.valueOf(DuxWindowAdaptManager.LJI(null).LIZJ), Integer.valueOf(DuxWindowAdaptManager.LJI(null).LIZLLL));
        } else {
            ScreenUtils.initScreenSize(activityLIZLLL);
            pair = new Pair(Integer.valueOf(ScreenUtils.getScreenWidth(activityLIZLLL)), Integer.valueOf(ScreenUtils.getScreenHeight(activityLIZLLL)));
        }
        C2256591DDy padAdaptDialogConfig = dialogAdapter.getPadAdaptDialogConfig();
        View viewInflate2 = View.inflate(activityLIZLLL, R.layout.__res_0x7f0d2061, null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate2;
        if (i != 0 && viewInflate == null) {
            viewInflate = View.inflate(activityLIZLLL, i, null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.ehu);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewInflate != null) {
            parent = viewInflate.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewInflate);
        }
        if (layoutParams == null) {
            viewGroup2.addView(viewInflate);
        } else {
            viewGroup2.addView(viewInflate, layoutParams);
        }
        boolean z = padAdaptDialogConfig.LJFF;
        boolean z2 = padAdaptDialogConfig.LJI;
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJ = C2256541DDt.LJ(activityLIZLLL, dialogAdapter, z, z2, DuxWindowAdaptManager.LJIIIZ());
        PadObserveKBConstraintLayout padDialogRootView = (PadObserveKBConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.sww);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(padDialogRootView, new ConstraintLayout.LayoutParams(((Number) pair.getFirst()).intValue(), -1));
        if (padAdaptDialogConfig.LJIIIIZZ) {
            padDialogRootView.setVisibility(4);
            padDialogRootView.setIsDelayShow(padAdaptDialogConfig.LJIIIIZZ);
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.swo);
        if (dialogAdapter instanceof InterfaceC2256511DDq) {
            interfaceC2256511DDq = (InterfaceC2256511DDq) dialogAdapter;
        } else {
            interfaceC2256511DDq = null;
        }
        AvailableWindowSize pageSize = DuxWindowAdaptManager.LJI(null);
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        if (interfaceC2256511DDq != null) {
            iLJII = interfaceC2256511DDq.getPadAdaptMaxHeight(pageSize);
        } else {
            iLJII = -1;
        }
        if (iLJII <= 0) {
            iLJII = C2256541DDt.LJII(pageSize);
        }
        constraintLayout2.setMaxHeight(iLJII);
        ViewGroup.LayoutParams layoutParams4 = constraintLayout2.getLayoutParams();
        if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams4;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            layoutParams2.matchConstraintMaxHeight = iLJII;
        }
        constraintLayout2.requestLayout();
        if (C965900b8L.LIZ() && C2256541DDt.LIZJ(dialogAdapter)) {
            Intrinsics.checkNotNull(constraintLayout2);
            BreakPointClass horizontalBreakPoint = C10D1.LIZIZ(ContextExtKt.LIZ(activityLIZLLL), null).getHorizontalBreakPoint();
            InterfaceC192417109k.LIZ.getClass();
            if (!Intrinsics.areEqual(horizontalBreakPoint, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJ)) {
                if (!Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJI) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJIIIIZZ)) {
                    ViewGroup.LayoutParams layoutParams5 = constraintLayout2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ConstraintLayout.LayoutParams) layoutParams5).topToTop = 0;
                } else {
                    ViewGroup.LayoutParams layoutParams6 = constraintLayout2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ConstraintLayout.LayoutParams) layoutParams6).topToTop = 0;
                }
            } else {
                ViewGroup.LayoutParams layoutParams7 = constraintLayout2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ConstraintLayout.LayoutParams) layoutParams7).topToTop = -1;
            }
        }
        RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.swu);
        ViewGroup.LayoutParams layoutParams8 = radiusLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams8;
        marginLayoutParams.width = iLJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radiusLayout, marginLayoutParams);
        if (padAdaptDialogConfig.LIZ != -1) {
            radiusLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activityLIZLLL.getResources(), padAdaptDialogConfig.LIZ));
        } else {
            radiusLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activityLIZLLL.getResources(), R.color.BGReverse));
        }
        if (C965900b8L.LIZ() && C2256541DDt.LIZJ(dialogAdapter)) {
            Intrinsics.checkNotNull(radiusLayout);
            BreakPointClass horizontalBreakPoint2 = C10D1.LIZIZ(ContextExtKt.LIZ(activityLIZLLL), null).getHorizontalBreakPoint();
            InterfaceC192417109k.LIZ.getClass();
            if (!Intrinsics.areEqual(horizontalBreakPoint2, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJ)) {
                if (!Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJI) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJIIIIZZ)) {
                    float f2 = 20;
                    radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    float f3 = 20;
                    radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                float f4 = 20;
                radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.swq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && padAdaptDialogConfig.LIZIZ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f084b1f);
        }
        C1DE0 c1de0 = dialogAdapter.getPadAdaptDialogConfig().LIZJ;
        if (c1de0 != null) {
            ViewGroup.LayoutParams layoutParams9 = viewGroup2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams9;
            marginLayoutParams2.setMargins((int) UIUtils.dip2Px(activityLIZLLL, c1de0.LIZ), (int) UIUtils.dip2Px(activityLIZLLL, c1de0.LIZIZ), (int) UIUtils.dip2Px(activityLIZLLL, c1de0.LIZJ), (int) UIUtils.dip2Px(activityLIZLLL, c1de0.LIZLLL));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams2);
        }
        if (dialogAdapter instanceof InterfaceC2256521DDr) {
            InterfaceC2256521DDr interfaceC2256521DDr = (InterfaceC2256521DDr) dialogAdapter;
            if (interfaceC2256521DDr.isNeedTopBar()) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.sws);
                viewStub.setLayoutResource(R.layout.__res_0x7f0d2062);
                viewStub.inflate();
                ConstraintLayout topBarContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.swt);
                if (interfaceC2256521DDr instanceof C1DE1) {
                    C1DE1 dialog = (C1DE1) dialogAdapter;
                    Intrinsics.checkNotNull(topBarContainer);
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    Intrinsics.checkNotNullParameter(topBarContainer, "topBarContainer");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topBarContainer, R.id.swr);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                        dialog.getPadTitleConfig();
                    }
                    dialog.getPadSubTitleConfig();
                    if (dialog.isShowPadTopCloseButton()) {
                        C2256541DDt.LJIIJ(topBarContainer, dialog, padAdaptDialogConfig);
                    }
                } else if (interfaceC2256521DDr instanceof InterfaceC2256531DDs) {
                    InterfaceC2256531DDs dialog2 = (InterfaceC2256531DDs) dialogAdapter;
                    Intrinsics.checkNotNull(topBarContainer);
                    Intrinsics.checkNotNullParameter(dialog2, "dialog");
                    Intrinsics.checkNotNullParameter(topBarContainer, "topBarContainer");
                    Pair<String, String> dialogButtonText = dialog2.getDialogButtonText();
                    Pair<Integer, Integer> dialogButtonColor = dialog2.getDialogButtonColor();
                    Pair<Function0<Unit>, Function0<Unit>> dialogButtonCallback = dialog2.getDialogButtonCallback();
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topBarContainer, R.id.swr);
                    if (textView != null) {
                        textView.setVisibility(0);
                        textView.setText(dialogButtonText.getFirst());
                        textView.setTextColor(dialogButtonColor.getFirst().intValue());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(dialogButtonCallback, 3308));
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topBarContainer, R.id.swv);
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                        textView2.setText(dialogButtonText.getSecond());
                        textView2.setTextColor(dialogButtonColor.getSecond().intValue());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(dialogButtonCallback, 3309));
                    }
                } else {
                    Intrinsics.checkNotNull(topBarContainer);
                    C2256541DDt.LJIIJ(topBarContainer, dialogAdapter, padAdaptDialogConfig);
                }
            }
        } else {
            if (dialogAdapter instanceof C1DE8) {
                c1de8 = (C1DE8) dialogAdapter;
            } else {
                c1de8 = null;
            }
            if (c1de8 != null) {
                padBubbleAnchorConfig = c1de8.getPadBubbleAnchorConfig();
            } else {
                padBubbleAnchorConfig = null;
            }
            if (padBubbleAnchorConfig != null) {
                PadBubbleDialogAnchorConfig padBubbleAnchorConfig2 = ((C1DE8) dialogAdapter).getPadBubbleAnchorConfig();
                if (padBubbleAnchorConfig2 != null) {
                    AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.swm);
                    appCompatImageView.setVisibility(0);
                    if (padBubbleAnchorConfig2.getCustomArrowDrawableResId() != -1) {
                        try {
                            Drawable drawable = ContextCompat.getDrawable(activityLIZLLL, padBubbleAnchorConfig2.getCustomArrowDrawableResId());
                            if (drawable != null) {
                                appCompatImageView.setImageDrawable(drawable);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.com.cus5.pad28", "gpaddipancon4", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    if (padAdaptDialogConfig.LIZIZ) {
                        appCompatImageView.getDrawable().setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
                    }
                    int i17 = C2256541DDt.LIZ;
                    Intrinsics.checkNotNull(padDialogRootView);
                    boolean needConstrainedHeight = padBubbleAnchorConfig2.getNeedConstrainedHeight();
                    Intrinsics.checkNotNullParameter(padDialogRootView, "padDialogRootView");
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    int iIntValue = ((Number) pair.getSecond()).intValue();
                    int iIntValue2 = ((Number) pair.getFirst()).intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padDialogRootView, R.id.swl).setVisibility(4);
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(padDialogRootView);
                    C2256541DDt.LJIIIZ(constraintSet, padBubbleAnchorConfig2, iIntValue2, iIntValue);
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(padDialogRootView, R.id.swo);
                    PadBubbleDialogArrowDirection arrowDirection = padBubbleAnchorConfig2.getArrowDirection();
                    PadBubbleDialogArrowPosition arrowPosition = padBubbleAnchorConfig2.getArrowPosition();
                    constraintSet.clear(R.id.swo);
                    constraintSet.constrainWidth(R.id.swo, -2);
                    constraintSet.constrainHeight(R.id.swo, -2);
                    int[] iArr = C773890UHg.LIZ;
                    int i18 = iArr[arrowDirection.ordinal()];
                    if (i18 != 1 && i18 != 2) {
                        if (i18 != 3 && i18 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection = PadBubbleDialogArrowDirection.TOP;
                        if (arrowDirection == padBubbleDialogArrowDirection) {
                            i15 = 3;
                        } else {
                            i15 = 4;
                        }
                        if (arrowDirection == padBubbleDialogArrowDirection) {
                            i16 = 4;
                        } else {
                            i16 = 3;
                        }
                        constraintSet.connect(R.id.swo, i15, R.id.swl, i16);
                        if (arrowPosition == PadBubbleDialogArrowPosition.END || arrowPosition == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet.connect(R.id.swo, 7, R.id.swl, 7);
                        }
                        if (arrowPosition == PadBubbleDialogArrowPosition.START || arrowPosition == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet.connect(R.id.swo, 6, R.id.swl, 6);
                        }
                    } else {
                        PadBubbleDialogArrowDirection padBubbleDialogArrowDirection2 = PadBubbleDialogArrowDirection.END;
                        if (arrowDirection == padBubbleDialogArrowDirection2) {
                            i2 = 7;
                        } else {
                            i2 = 6;
                        }
                        if (arrowDirection == padBubbleDialogArrowDirection2) {
                            i3 = 6;
                        } else {
                            i3 = 7;
                        }
                        constraintSet.connect(R.id.swo, i2, R.id.swl, i3, C2256541DDt.LIZJ);
                        if (arrowPosition == PadBubbleDialogArrowPosition.END || arrowPosition == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet.connect(R.id.swo, 4, R.id.swl, 4);
                        }
                        if (arrowPosition == PadBubbleDialogArrowPosition.START || arrowPosition == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet.connect(R.id.swo, 3, R.id.swl, 3);
                        }
                    }
                    Intrinsics.checkNotNull(constraintLayout3);
                    PadBubbleDialogArrowDirection arrowDirection2 = padBubbleAnchorConfig2.getArrowDirection();
                    PadBubbleDialogArrowPosition arrowPosition2 = padBubbleAnchorConfig2.getArrowPosition();
                    float arrowOffset = padBubbleAnchorConfig2.getArrowOffset();
                    ConstraintSet constraintSet2 = new ConstraintSet();
                    constraintSet2.clone(constraintLayout3);
                    int i19 = R.id.swu;
                    constraintSet2.clear(R.id.swu);
                    constraintSet2.constrainWidth(R.id.swu, iLJ);
                    constraintSet2.constrainHeight(R.id.swu, -2);
                    PadBubbleDialogArrowDirection padBubbleDialogArrowDirection3 = PadBubbleDialogArrowDirection.BOTTOM;
                    if (arrowDirection2 == padBubbleDialogArrowDirection3) {
                        i4 = R.id.swm;
                    } else {
                        i4 = 0;
                    }
                    if (arrowDirection2 == padBubbleDialogArrowDirection3) {
                        i5 = 3;
                    } else {
                        i5 = 4;
                    }
                    constraintSet2.connect(R.id.swu, 4, i4, i5);
                    PadBubbleDialogArrowDirection padBubbleDialogArrowDirection4 = PadBubbleDialogArrowDirection.TOP;
                    if (arrowDirection2 == padBubbleDialogArrowDirection4) {
                        i6 = R.id.swm;
                    } else {
                        i6 = 0;
                    }
                    if (arrowDirection2 == padBubbleDialogArrowDirection4) {
                        i7 = 4;
                    } else {
                        i7 = 3;
                    }
                    constraintSet2.connect(R.id.swu, 3, i6, i7);
                    PadBubbleDialogArrowDirection padBubbleDialogArrowDirection5 = PadBubbleDialogArrowDirection.END;
                    if (padBubbleDialogArrowDirection5 == arrowDirection2) {
                        i8 = R.id.swm;
                    } else {
                        i8 = 0;
                    }
                    if (padBubbleDialogArrowDirection5 == arrowDirection2) {
                        i9 = 6;
                    } else {
                        i9 = 7;
                    }
                    constraintSet2.connect(R.id.swu, 7, i8, i9);
                    PadBubbleDialogArrowDirection padBubbleDialogArrowDirection6 = PadBubbleDialogArrowDirection.START;
                    if (padBubbleDialogArrowDirection6 == arrowDirection2) {
                        i10 = R.id.swm;
                    } else {
                        i10 = 0;
                    }
                    int i20 = 6;
                    if (padBubbleDialogArrowDirection6 == arrowDirection2) {
                        i11 = 7;
                    } else {
                        i11 = 6;
                    }
                    constraintSet2.connect(R.id.swu, 6, i10, i11);
                    int i21 = iArr[arrowDirection2.ordinal()];
                    if (i21 != 1 && i21 != 2) {
                        int i22 = 3;
                        if (i21 != 3 && i21 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        constraintSet2.clear(R.id.swm);
                        constraintSet2.constrainHeight(R.id.swm, C2256541DDt.LIZIZ);
                        constraintSet2.constrainWidth(R.id.swm, C2256541DDt.LIZ);
                        if (arrowDirection2 == padBubbleDialogArrowDirection3) {
                            i14 = R.id.swu;
                        } else {
                            i14 = 0;
                        }
                        if (arrowDirection2 == padBubbleDialogArrowDirection3) {
                            i22 = 4;
                        }
                        int i23 = 3;
                        constraintSet2.connect(R.id.swm, 3, i14, i22);
                        if (arrowDirection2 != padBubbleDialogArrowDirection4) {
                            i19 = 0;
                        }
                        if (arrowDirection2 != padBubbleDialogArrowDirection4) {
                            i23 = 4;
                        }
                        constraintSet2.connect(R.id.swm, 4, i19, i23);
                        if (arrowPosition2 == PadBubbleDialogArrowPosition.START || arrowPosition2 == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet2.connect(R.id.swm, 6, 0, 6, (int) UIUtils.dip2Px(applicationContext, arrowOffset));
                        }
                        if (arrowPosition2 == PadBubbleDialogArrowPosition.END || arrowPosition2 == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet2.connect(R.id.swm, 7, 0, 7, (int) UIUtils.dip2Px(applicationContext, arrowOffset));
                        }
                    } else {
                        constraintSet2.clear(R.id.swm);
                        constraintSet2.constrainHeight(R.id.swm, C2256541DDt.LIZ);
                        constraintSet2.constrainWidth(R.id.swm, C2256541DDt.LIZIZ);
                        if (arrowDirection2 == padBubbleDialogArrowDirection5) {
                            i12 = R.id.swu;
                        } else {
                            i12 = 0;
                        }
                        if (arrowDirection2 == padBubbleDialogArrowDirection5) {
                            i13 = 7;
                        } else {
                            i13 = 6;
                        }
                        constraintSet2.connect(R.id.swm, 6, i12, i13);
                        if (arrowDirection2 != padBubbleDialogArrowDirection6) {
                            i19 = 0;
                        }
                        if (arrowDirection2 != padBubbleDialogArrowDirection6) {
                            i20 = 7;
                        }
                        constraintSet2.connect(R.id.swm, 7, i19, i20);
                        if (arrowPosition2 == PadBubbleDialogArrowPosition.START || arrowPosition2 == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet2.connect(R.id.swm, 3, 0, 3, (int) UIUtils.dip2Px(applicationContext, arrowOffset));
                        }
                        if (arrowPosition2 == PadBubbleDialogArrowPosition.END || arrowPosition2 == PadBubbleDialogArrowPosition.CENTER) {
                            constraintSet2.connect(R.id.swm, 4, 0, 4, (int) UIUtils.dip2Px(applicationContext, arrowOffset));
                        }
                    }
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.swm);
                    Intrinsics.checkNotNull(imageView);
                    if (arrowDirection2 != padBubbleDialogArrowDirection4 && arrowDirection2 != padBubbleDialogArrowDirection3) {
                        if (arrowDirection2 == padBubbleDialogArrowDirection6) {
                            constraintSet2.LJIILJJIL();
                        }
                    } else {
                        Matrix imageMatrix = imageView.getImageMatrix();
                        if (arrowDirection2 == padBubbleDialogArrowDirection4) {
                            f = 270.0f;
                        } else {
                            f = 90.0f;
                        }
                        imageMatrix.postRotate(f, C2256541DDt.LIZIZ / 2.0f, C2256541DDt.LIZ / 2.0f);
                        float f5 = (r6 - r12) / 2.0f;
                        imageMatrix.postTranslate(f5, -f5);
                        imageView.setImageMatrix(imageMatrix);
                    }
                    constraintSet2.applyTo(constraintLayout3);
                    constraintSet.applyTo(padDialogRootView);
                    if (needConstrainedHeight) {
                        ViewGroup.LayoutParams layoutParams10 = constraintLayout3.getLayoutParams();
                        if (layoutParams10 instanceof ConstraintLayout.LayoutParams) {
                            layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams10;
                        } else {
                            layoutParams3 = null;
                        }
                        if (layoutParams3 != null) {
                            layoutParams3.constrainedHeight = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams3);
                        }
                    }
                }
            } else if (dialogAdapter instanceof C1D8O) {
                ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.ehu);
                C1D8O dialogAdapter2 = (C1D8O) dialogAdapter;
                Intrinsics.checkNotNullParameter(dialogAdapter2, "dialogAdapter");
                if (viewGroup3 != null) {
                    int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), dialogAdapter2.getPadAdaptContentPaddingTop());
                    viewGroup3.setPadding(0, iDip2Px, 0, 0);
                    ImageView imageView2 = new ImageView(viewGroup3.getContext(), null);
                    imageView2.setImageResource(R.drawable.__res_0x7f084b4d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(padAdaptDialogConfig, dialogAdapter2, 846));
                    int i24 = C2256541DDt.LJI;
                    FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(i24, i24);
                    layoutParams11.gravity = 8388613;
                    layoutParams11.topMargin = C2256541DDt.LJII - iDip2Px;
                    layoutParams11.rightMargin = C2256541DDt.LJIIIIZZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams11);
                    viewGroup3.addView(imageView2);
                }
            }
        }
        if (padAdaptDialogConfig.LJII) {
            ((PadObserveKBConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.sww)).setOnKeyboardVisibilityChangeCallback(C2256541DDt.LJFF(constraintLayout));
        }
        if (padAdaptDialogConfig.LJIIIZ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(padAdaptDialogConfig, dialogAdapter, 845));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription("关闭");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setImportantForAccessibility(1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new View.OnClickListener() { // from class: X.04hI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1208104hI.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1208104hI viewOnClickListenerC1208104hI, View view2) {
                String simpleName;
                viewOnClickListenerC1208104hI.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1208104hI.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.cus5.PadCustomViewServiceImpl$getPadDialogPanelContainer$1$6$1", "com_ss_android_ugc_aweme_pad_impl_common_custom_view_PadCustomViewServiceImpl$getPadDialogPanelContainer$1$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return constraintLayout;
    }
}
