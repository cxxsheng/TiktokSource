package com.ss.android.ugc.aweme.pad_impl.legacy;

import X.C0IIG;
import X.C0WQC;
import X.C109X;
import X.C14HE;
import X.C1681970tlI;
import X.C192418109l;
import X.C1CYH;
import X.C1DE8;
import X.C2254331D5g;
import X.C2256541DDt;
import X.C2256561DDv;
import X.C2256571DDw;
import X.C2265751DfW;
import X.C853520XTn;
import X.C920003bv;
import X.C944340aZZ;
import X.InterfaceC192417109k;
import X.InterfaceC2256481DDn;
import X.ViewTreeObserverOnGlobalLayoutListenerC21637119fK;
import X.WindowCallbackC2337311GUk;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatCallback;
import androidx.appcompat.app.AppCompatDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.experiment.PadBottomSheetDialogOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenSynchronizationExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadWindowCallbackMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class PadBusinessLegacyServiceImpl implements IPadBusinessLegacyService {
    public static volatile PadBusinessLegacyServiceImpl LJJI;
    public int LIZLLL;
    public float LJ;
    public int LJFF;
    public boolean LJI;
    public int LJII;
    public ViewTreeObserverOnGlobalLayoutListenerC21637119fK LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public C2256561DDv LJIILIIL;
    public int LJIILL;
    public int LJIILLIIL;
    public PadBubbleDialogAnchorConfig LJIIZILJ;
    public boolean LJIJ;
    public final float LJIJI;
    public final float LJIJJ;
    public final float LJIJJLI;
    public WeakReference<View> LJIL;
    public Boolean LJJ;
    public final ArrayList<WeakReference<C0WQC>> LIZ = new ArrayList<>();
    public final Stack<Pair<WeakReference<?>, WeakReference<Observer<BreakPointUpdate>>>> LIZIZ = new Stack<>();
    public final HashMap<Integer, BreakPointClass> LIZJ = new HashMap<>();
    public int LJIIIIZZ = -1;
    public boolean LJIIL = true;
    public float LJIILJJIL = 1.0f;

    public static PadBusinessLegacyServiceImpl LJIIJJI() {
        if (LJJI == null) {
            synchronized (PadBusinessLegacyServiceImpl.class) {
                if (LJJI == null) {
                    LJJI = new PadBusinessLegacyServiceImpl();
                }
            }
        }
        return LJJI;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    public final List<WeakReference<C0WQC>> LJ() {
        return this.LIZ;
    }

    public static IPadBusinessLegacyService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessLegacyService.class, false);
        if (serviceFromMap != null) {
            return (IPadBusinessLegacyService) serviceFromMap;
        }
        return LJIIJJI();
    }

    public PadBusinessLegacyServiceImpl() {
        float dp = UtilityKotlinExtentionsKt.getDp(76);
        this.LJIJI = dp;
        float dp2 = UtilityKotlinExtentionsKt.getDp(40);
        this.LJIJJ = dp2;
        this.LJIJJLI = dp + dp2;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    public final void LIZLLL(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LJIL = new WeakReference<>(anchorView);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    public final void LJII(C0WQC padAdapterDialogComponent) {
        Intrinsics.checkNotNullParameter(padAdapterDialogComponent, "padAdapterDialogComponent");
        this.LIZ.add(new WeakReference<>(padAdapterDialogComponent));
    }

    public static boolean LJIILIIL(BreakPointClass breakPointClass) {
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(breakPointClass, C192418109l.LIZIZ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZJ)) {
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZLLL)) {
                return ((C1CYH) PadBottomSheetDialogOptExperiment.LIZIZ.getValue()).LIZLLL();
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    public final void LIZIZ(C0WQC padAdapterDialogComponent) {
        Intrinsics.checkNotNullParameter(padAdapterDialogComponent, "padAdapterDialogComponent");
        for (int size = this.LIZ.size() - 1; -1 < size; size--) {
            if (this.LIZ.get(size).get() == padAdapterDialogComponent) {
                this.LIZ.remove(size);
            }
        }
    }

    public final boolean LJIILJJIL(Object obj) {
        boolean z;
        if (this.LJJ == null) {
            Lazy lazy = LargeScreenSynchronizationExperiment.LIZ;
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (C2256541DDt.LIZIZ() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
                z = true;
            } else {
                z = false;
            }
            this.LJJ = Boolean.valueOf(z);
        }
        Boolean bool = this.LJJ;
        if (bool != null && bool.booleanValue() && (obj instanceof InterfaceC2256481DDn)) {
            return true;
        }
        return false;
    }

    public final void LJIILL(FrameLayout frameLayout) {
        if (this.LJIIIZ != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(frameLayout.getViewTreeObserver(), this.LJIIIZ);
                this.LJIIIZ = null;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.leg.pad3", "relogllaychalis", "java/lang/IllegalStateException", ProfileManager.VERSION);
                C109X.LIZIZ("PadBusinessLegacyService", "releaseOnGlobalLayoutChangeListener error : " + e);
            }
        }
    }

    public static Activity LJIIL(Object obj) {
        if (!(obj instanceof BottomSheetDialog)) {
            return null;
        }
        Dialog dialog = (Dialog) obj;
        if (dialog.getContext() instanceof Activity) {
            Context context = dialog.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            return (Activity) context;
        }
        if (dialog.getContext() instanceof ContextThemeWrapper) {
            Context context2 = dialog.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
            ContextWrapper contextWrapper = (ContextWrapper) context2;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) baseContext;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJ(BottomSheetDialog bottomSheetDialog) {
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.swu);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            int i = C2256541DDt.LIZ;
            Activity activityLJIIL = LJIIL(bottomSheetDialog);
            Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.adapter.IPadDialogAdapter");
            InterfaceC2256481DDn interfaceC2256481DDn = (InterfaceC2256481DDn) bottomSheetDialog;
            boolean z = interfaceC2256481DDn.getPadAdaptDialogConfig().LJFF;
            boolean z2 = interfaceC2256481DDn.getPadAdaptDialogConfig().LJI;
            DuxWindowAdaptManager.INSTANCE.getClass();
            layoutParams.width = C2256541DDt.LJ(activityLJIIL, interfaceC2256481DDn, z, z2, DuxWindowAdaptManager.LJIIIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(R.id.ehu);
        if (viewFindViewById2 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
            if (layoutParams2.height > 0) {
                layoutParams2.height = C2256541DDt.LJIIIIZZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById2, layoutParams2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:28:0x0066, B:30:0x006c, B:33:0x0081, B:35:0x0087, B:32:0x007b), top: B:47:0x0066 }] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.19fK] */
    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl.LIZ(java.lang.Object):void");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    public final void LJI(Object obj) {
        boolean z;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        if ((obj instanceof Dialog) && ((Number) PadWindowCallbackMultiAppsExperiment.LIZ.getValue()).intValue() == 1 && C0IIG.LIZ() && (window = ((Dialog) obj).getWindow()) != null) {
            Window.Callback callback = window.getCallback();
            Intrinsics.checkNotNull(callback);
            window.setCallback(new WindowCallbackC2337311GUk(callback));
        }
        if (obj instanceof BottomSheetDialog) {
            if ((obj instanceof InterfaceC2256481DDn) && C2256571DDw.LIZIZ.LJIIJJI((InterfaceC2256481DDn) obj)) {
                z = true;
            } else {
                z = false;
            }
            int i = -1;
            if (z) {
                Window window2 = ((Dialog) obj).getWindow();
                if (window2 != null) {
                    try {
                        C853520XTn.LJIILL(window2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, 0);
                        window2.setType(2);
                        window2.setLayout(-1, -1);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.leg.pad3", "labotshe1diost", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                return;
            }
            if (C0IIG.LIZ()) {
                AppCompatDialog appCompatDialog = (AppCompatDialog) obj;
                Window window3 = appCompatDialog.getWindow();
                Object tag = null;
                if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
                    tag = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getTag();
                }
                if (Intrinsics.areEqual(tag, "not_adapt")) {
                    return;
                }
                C109X.LIZ("PadBusinessLegacyService", "lancetBottomSheetDialogOnStart dialog = " + obj);
                ViewGroup viewGroup = (ViewGroup) appCompatDialog.findViewById(R.id.ehu);
                if (viewGroup != null) {
                    int i2 = viewGroup.getLayoutParams().height;
                    if (i2 == -2 || i2 == -1) {
                        this.LJIIIIZZ = i2;
                    }
                    if (i2 != -2 && i2 != -1) {
                        this.LJII = -3;
                    } else {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            int i3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().height;
                            if (i3 != -2) {
                                if (i3 != -1) {
                                    i = i3;
                                }
                            } else {
                                i = -2;
                            }
                            this.LJII = i;
                        }
                    }
                    C109X.LIZ("PadBusinessLegacyService", "dialog rotate strategy = " + this.LJII);
                }
                View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
                if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                    if (bottomSheetBehaviorFrom.getState() == 4) {
                        bottomSheetBehaviorFrom.setState(3);
                    }
                    if (!bottomSheetBehaviorFrom.getSkipCollapsed()) {
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012f  */
    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl.LJIIIIZZ(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Observer<BreakPointUpdate> LJIILLIIL(final BottomSheetDialog bottomSheetDialog) {
        PadBubbleDialogAnchorConfig padBubbleAnchorConfig;
        int iIntValue;
        int iIntValue2;
        Pair<Integer, Integer> anchorPosition;
        Pair<Integer, Integer> anchorPosition2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        final Activity activityLIZLLL = C2256541DDt.LIZLLL(bottomSheetDialog);
        if (activityLIZLLL == 0 || C2254331D5g.LIZIZ.LJ().contains(activityLIZLLL.getClass().getName())) {
            return null;
        }
        if ((activityLIZLLL instanceof LifecycleOwner) && (bottomSheetDialog instanceof InterfaceC2256481DDn)) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
            this.LIZJ.put(Integer.valueOf(bottomSheetDialog.hashCode()), DuxWindowAdaptManager.LJIIIZ());
            if (bottomSheetDialog instanceof C1DE8) {
                C1DE8 c1de8 = (C1DE8) bottomSheetDialog;
                boolean z = true;
                if (c1de8 != null && (padBubbleAnchorConfig = c1de8.getPadBubbleAnchorConfig()) != null && padBubbleAnchorConfig.getNeedConfigWindowChange() && (!((C1CYH) PadBottomSheetDialogOptExperiment.LIZIZ.getValue()).LIZIZ() || (window = bottomSheetDialog.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getTag(R.id.b_3), Boolean.TRUE))) {
                    Window window2 = bottomSheetDialog.getWindow();
                    if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(R.id.b_3, Boolean.TRUE);
                    }
                    C1DE8 c1de82 = (C1DE8) bottomSheetDialog;
                    this.LJIIZILJ = c1de82.getPadBubbleAnchorConfig();
                    this.LJIILJJIL = C2265751DfW.LIZIZ.LJFF();
                    int i = availableWindowSizeLJI.LIZJ;
                    PadBubbleDialogAnchorConfig padBubbleAnchorConfig2 = c1de82.getPadBubbleAnchorConfig();
                    if (padBubbleAnchorConfig2 != null && (anchorPosition2 = padBubbleAnchorConfig2.getAnchorPosition()) != null) {
                        iIntValue = anchorPosition2.getFirst().intValue();
                    } else {
                        iIntValue = 0;
                    }
                    this.LJIILL = i - iIntValue;
                    int i2 = availableWindowSizeLJI.LIZLLL;
                    PadBubbleDialogAnchorConfig padBubbleAnchorConfig3 = c1de82.getPadBubbleAnchorConfig();
                    if (padBubbleAnchorConfig3 != null && (anchorPosition = padBubbleAnchorConfig3.getAnchorPosition()) != null) {
                        iIntValue2 = anchorPosition.getSecond().intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    this.LJIILLIIL = i2 - iIntValue2;
                    PadBubbleDialogAnchorConfig padBubbleAnchorConfig4 = c1de82.getPadBubbleAnchorConfig();
                    if (padBubbleAnchorConfig4 != null) {
                        float fIntValue = availableWindowSizeLJI.LIZLLL - padBubbleAnchorConfig4.getAnchorPosition().getSecond().intValue();
                        int i3 = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        Activity activityLJIIL = LJIIL(c1de82);
                        c14he.getClass();
                        if ((((fIntValue - UtilityKotlinExtentionsKt.getDp(C14HE.LJIIIZ(activityLJIIL))) - this.LJIJJ) - UtilityKotlinExtentionsKt.getDp(padBubbleAnchorConfig4.getVerticalBiasDp().getFirst().intValue())) - (UtilityKotlinExtentionsKt.getDp(padBubbleAnchorConfig4.getVerticalBiasDp().getSecond().intValue()) * this.LJIILJJIL) <= -15.0f) {
                            z = false;
                        }
                    }
                    this.LJIJ = z;
                }
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) activityLIZLLL);
            if (((C1CYH) PadBottomSheetDialogOptExperiment.LIZIZ.getValue()).LIZ()) {
                breakPointConfig.setOrientation(3);
            }
            return DuxWindowAdaptManager.LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.1DDu
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(final BreakPointUpdate breakPointUpdate) {
                    C1DE8 c1de83;
                    RadiusLayout radiusLayout;
                    InterfaceC2256511DDq interfaceC2256511DDq;
                    int iLJII;
                    PadBubbleDialogAnchorConfig padBubbleAnchorConfig5;
                    Window window3;
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    if (((C1CYH) PadBottomSheetDialogOptExperiment.LIZIZ.getValue()).LJ() && (window3 = bottomSheetDialog.getWindow()) != null) {
                        window3.setLayout(-1, -1);
                    }
                    PadBusinessLegacyServiceImpl padBusinessLegacyServiceImpl = this;
                    BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
                    padBusinessLegacyServiceImpl.getClass();
                    boolean zLJIILIIL = PadBusinessLegacyServiceImpl.LJIILIIL(horizontalBreakPoint);
                    boolean zLJIILIIL2 = PadBusinessLegacyServiceImpl.LJIILIIL(this.LIZJ.get(Integer.valueOf(bottomSheetDialog.hashCode())));
                    if (C2256541DDt.LIZIZ() || (zLJIILIIL && zLJIILIIL2)) {
                        AppCompatCallback appCompatCallback = bottomSheetDialog;
                        if (appCompatCallback instanceof C1DE8) {
                            c1de83 = (C1DE8) appCompatCallback;
                        } else {
                            c1de83 = null;
                        }
                        if (c1de83 != null && (padBubbleAnchorConfig5 = c1de83.getPadBubbleAnchorConfig()) != null && padBubbleAnchorConfig5.isOpenInSplitScreen()) {
                            if (bottomSheetDialog.isShowing()) {
                                bottomSheetDialog.dismiss();
                            }
                            this.LIZJ.put(Integer.valueOf(bottomSheetDialog.hashCode()), breakPointUpdate.getHorizontalBreakPoint());
                            return;
                        }
                        final ConstraintLayout constraintLayout = (ConstraintLayout) bottomSheetDialog.findViewById(R.id.sww);
                        if (constraintLayout != null) {
                            final PadBusinessLegacyServiceImpl padBusinessLegacyServiceImpl2 = this;
                            final BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
                            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                            layoutParams.width = breakPointUpdate.getPageSize().LIZJ;
                            layoutParams.height = -1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                            padBusinessLegacyServiceImpl2.LJIIIZ(bottomSheetDialog2, constraintLayout, breakPointUpdate.getPageSize());
                            TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.1DDz
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    padBusinessLegacyServiceImpl2.LJIIIZ(bottomSheetDialog2, constraintLayout, breakPointUpdate.getPageSize());
                                }
                            });
                        }
                        C2256591DDy padAdaptDialogConfig = ((InterfaceC2256481DDn) bottomSheetDialog).getPadAdaptDialogConfig();
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) bottomSheetDialog.findViewById(R.id.swo);
                        if (constraintLayout2 != null) {
                            AppCompatCallback appCompatCallback2 = bottomSheetDialog;
                            Activity activity = activityLIZLLL;
                            if (appCompatCallback2 instanceof InterfaceC2256511DDq) {
                                interfaceC2256511DDq = (InterfaceC2256511DDq) appCompatCallback2;
                            } else {
                                interfaceC2256511DDq = null;
                            }
                            AvailableWindowSize pageSize = breakPointUpdate.getPageSize();
                            Intrinsics.checkNotNullParameter(pageSize, "pageSize");
                            if (interfaceC2256511DDq == null || (iLJII = interfaceC2256511DDq.getPadAdaptMaxHeight(pageSize)) <= 0) {
                                iLJII = C2256541DDt.LJII(pageSize);
                            }
                            constraintLayout2.setMaxHeight(iLJII);
                            if (C965900b8L.LIZ() && C2256541DDt.LIZJ(appCompatCallback2)) {
                                BreakPointClass horizontalBreakPoint2 = C10D1.LIZIZ(IMExtKt.LJIJI(activity), null).getHorizontalBreakPoint();
                                InterfaceC192417109k.LIZ.getClass();
                                if (!Intrinsics.areEqual(horizontalBreakPoint2, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJ)) {
                                    if (!Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJI) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint2, BreakPointClass.LJIIIIZZ)) {
                                        ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                        ((ConstraintLayout.LayoutParams) layoutParams2).topToTop = 0;
                                    } else {
                                        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                        ((ConstraintLayout.LayoutParams) layoutParams3).topToTop = 0;
                                    }
                                } else {
                                    ViewGroup.LayoutParams layoutParams4 = constraintLayout2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                    ((ConstraintLayout.LayoutParams) layoutParams4).topToTop = -1;
                                }
                            }
                        }
                        View viewFindViewById = bottomSheetDialog.findViewById(R.id.swu);
                        if (viewFindViewById != null) {
                            Activity activity2 = activityLIZLLL;
                            AppCompatCallback appCompatCallback3 = bottomSheetDialog;
                            int iLJ = C2256541DDt.LJ(activity2, (InterfaceC2256481DDn) appCompatCallback3, padAdaptDialogConfig.LJFF, padAdaptDialogConfig.LJI, breakPointUpdate.getHorizontalBreakPoint());
                            ViewGroup.LayoutParams layoutParams5 = viewFindViewById.getLayoutParams();
                            layoutParams5.width = iLJ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams5);
                            if (C965900b8L.LIZ() && C2256541DDt.LIZJ(appCompatCallback3) && (viewFindViewById instanceof RadiusLayout) && (radiusLayout = (RadiusLayout) viewFindViewById) != null) {
                                BreakPointClass horizontalBreakPoint3 = C10D1.LIZIZ(IMExtKt.LJIJI(activity2), null).getHorizontalBreakPoint();
                                InterfaceC192417109k.LIZ.getClass();
                                if (!Intrinsics.areEqual(horizontalBreakPoint3, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LJ)) {
                                    if (!Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LJI) && !Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint3, BreakPointClass.LJIIIIZZ)) {
                                        float f = 20;
                                        radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    } else {
                                        float f2 = 20;
                                        radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    }
                                } else {
                                    float f3 = 20;
                                    radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f);
                                }
                            }
                        }
                    } else if (!Intrinsics.areEqual(breakPointUpdate.getHorizontalBreakPoint(), this.LIZJ.get(Integer.valueOf(bottomSheetDialog.hashCode()))) || zLJIILIIL) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("当前断点：");
                        sb.append(breakPointUpdate.getHorizontalBreakPoint());
                        sb.append("，断点切换，消失弹窗，待重新唤起");
                        C109X.LIZ("PadBusinessLegacyService", StringBuilderCache.release(sb));
                        if (bottomSheetDialog.isShowing()) {
                            bottomSheetDialog.dismiss();
                        }
                    }
                    this.LIZJ.put(Integer.valueOf(bottomSheetDialog.hashCode()), breakPointUpdate.getHorizontalBreakPoint());
                }
            });
        }
        C109X.LIZIZ("PadBusinessLegacyService", "cannot save WindowConfig observer for current dialog");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c8 A[EDGE_INSN: B:60:0x00c8->B:59:0x00c8 BREAK  A[LOOP:0: B:20:0x004c->B:63:0x004c]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r14, com.google.android.material.bottomsheet.BottomSheetDialog r15) {
        /*
            r13 = this;
            r0 = 2131370403(0x7f0a21a3, float:1.8360812E38)
            android.view.View r6 = r15.findViewById(r0)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            if (r6 == 0) goto L9e
            android.view.ViewGroup$LayoutParams r5 = r6.getLayoutParams()
            boolean r0 = r13.LJI
            r2 = -3
            r10 = -2
            r3 = -1
            if (r0 != 0) goto L1e
            int r0 = r5.height
            if (r0 == r10) goto L1e
            if (r0 == r3) goto L1e
            r13.LJII = r2
        L1e:
            r13.LJIILL(r6)
            r9 = 0
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r6, r9)
            r12 = 1
            if (r4 == 0) goto Lc8
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            int r0 = r13.LJII
            if (r0 != r10) goto Lbf
            r0 = -2
        L32:
            r1.height = r0
            r1.width = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r1)
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto Lc8
            int r0 = r13.LJII
            if (r0 != r3) goto Lc8
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            X.0WIZ r0 = new X.0WIZ
            r0.<init>(r4)
            java.util.Iterator r4 = r0.iterator()
        L4c:
            r1 = r4
            X.0WIY r1 = (X.C0WIY) r1
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r1 = r1.next()
            android.view.View r1 = (android.view.View) r1
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L4c
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            int r0 = r0.height
            if (r0 != r10) goto L4c
            r11 = 1
        L68:
            int r0 = r13.LJII
            if (r0 != r10) goto Lb7
            r8 = 1
        L6d:
            r7 = 1
        L6e:
            if (r0 == r2) goto La2
            r9 = 1
        L71:
            if (r11 != 0) goto L9f
            if (r8 != 0) goto L9f
            if (r7 != 0) goto L9f
            if (r9 == 0) goto L9f
            float r2 = r13.LJ
            android.content.Context r1 = r6.getContext()
            android.app.Activity r0 = X.C21600619Yr.LIZ(r1)
            if (r0 == 0) goto L96
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil.LIZ
            android.app.Activity r1 = X.C21600619Yr.LIZ(r1)
            java.lang.String r0 = "safeCastActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int[] r0 = com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil.LIZ(r1)
            r14 = r0[r12]
        L96:
            float r0 = (float) r14
            float r2 = r2 * r0
            int r0 = (int) r2
            r5.height = r0
        L9b:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r5)
        L9e:
            return
        L9f:
            r5.height = r10
            goto L9b
        La2:
            float r4 = r13.LJ
            float r3 = (float) r14
            float r2 = r4 * r3
            int r0 = r13.LJFF
            float r1 = (float) r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb3
            float r4 = r4 * r1
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lb4
        Lb3:
            r9 = 1
        Lb4:
            r13.LJFF = r14
            goto L71
        Lb7:
            r8 = 0
            if (r0 == r3) goto Lbd
            if (r0 == r2) goto Lbd
            goto L6d
        Lbd:
            r7 = 0
            goto L6e
        Lbf:
            if (r0 == r3) goto Lc5
            if (r0 == r2) goto Lc5
            if (r0 <= r14) goto L32
        Lc5:
            r0 = -1
            goto L32
        Lc8:
            r11 = 0
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl.LJIIZILJ(int, com.google.android.material.bottomsheet.BottomSheetDialog):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r20, android.content.Intent r21) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl.LIZJ(android.content.Context, android.content.Intent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.1DDv] */
    @Override // com.ss.android.ugc.aweme.pad_api.legacy.IPadBusinessLegacyService
    public final void LJFF(Activity activity, final int i, final int i2) {
        final BottomSheetDialog bottomSheetDialog;
        boolean z;
        C1DE8 c1de8;
        WeakReference<?> first;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<Pair<WeakReference<?>, WeakReference<Observer<BreakPointUpdate>>>> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<WeakReference<?>, WeakReference<Observer<BreakPointUpdate>>> next = it.next();
            Object obj = null;
            if (next != null && (first = next.getFirst()) != null) {
                obj = first.get();
            }
            if ((obj instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) obj) != 0 && bottomSheetDialog.isShowing()) {
                if (!Intrinsics.areEqual(activity, LJIIL(bottomSheetDialog))) {
                    return;
                }
                if ((bottomSheetDialog instanceof InterfaceC2256481DDn) && C2256571DDw.LIZIZ.LJIIJJI((InterfaceC2256481DDn) bottomSheetDialog)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (C2256541DDt.LIZ()) {
                        return;
                    }
                    View viewFindViewById = bottomSheetDialog.findViewById(R.id.sww);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        layoutParams.height = i2;
                        layoutParams.width = i;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                    }
                    LJIJ(bottomSheetDialog);
                    FragmentActivity fragmentActivity = (FragmentActivity) ActivityStack.getMainActivity();
                    if (fragmentActivity == null) {
                        return;
                    }
                    final ConstraintLayout constraintLayout = (ConstraintLayout) bottomSheetDialog.findViewById(R.id.swo);
                    if (constraintLayout != null) {
                        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                        if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity) && (bottomSheetDialog instanceof C1DE8) && (c1de8 = (C1DE8) bottomSheetDialog) != null && c1de8.getPadBubbleAnchorConfig() != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("isInMultiScreenState and dialog is IPadBubbleDialogAdapter, hasAddMultiScreenWidthObservable: ");
                            sb.append(this.LJIIJJI);
                            C109X.LIZLLL("PadBusinessLegacyService", StringBuilderCache.release(sb));
                            if (!this.LJIIJJI) {
                                this.LJIIJJI = true;
                                this.LJIILIIL = new Observer<C1681970tlI>() { // from class: X.1DDv
                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj2) {
                                        Integer numValueOf;
                                        C1681970tlI c1681970tlI = (C1681970tlI) obj2;
                                        if (c1681970tlI != null && (numValueOf = Integer.valueOf(c1681970tlI.LIZJ)) != null) {
                                            PadBusinessLegacyServiceImpl padBusinessLegacyServiceImpl = this.a;
                                            int i3 = i2;
                                            int i4 = i;
                                            BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
                                            ConstraintLayout constraintLayout2 = constraintLayout;
                                            numValueOf.intValue();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("multiScreenWidth change, lastWidth: ");
                                            sb2.append(padBusinessLegacyServiceImpl.LJIIJ);
                                            sb2.append(", newContentWidth: ");
                                            sb2.append(numValueOf);
                                            sb2.append(", isFirstGetMultiScreenWidth: ");
                                            sb2.append(padBusinessLegacyServiceImpl.LJIIL);
                                            sb2.append(", screenHeight=");
                                            sb2.append(i3);
                                            sb2.append(", screenWidth=");
                                            sb2.append(i4);
                                            C109X.LIZLLL("PadBusinessLegacyService", StringBuilderCache.release(sb2));
                                            if (padBusinessLegacyServiceImpl.LJIIL) {
                                                padBusinessLegacyServiceImpl.LJIIL = false;
                                                padBusinessLegacyServiceImpl.LJIIJ = numValueOf.intValue();
                                            } else {
                                                PadBusinessLegacyServiceImpl.LJIJ(bottomSheetDialog2);
                                                constraintLayout2.setTranslationX(constraintLayout2.getTranslationX() + (padBusinessLegacyServiceImpl.LJIIJ - numValueOf.intValue()));
                                                padBusinessLegacyServiceImpl.LJIIJ = numValueOf.intValue();
                                            }
                                        }
                                    }
                                };
                                MutableLiveData<C1681970tlI> mutableLiveDataLJJIII = iPadMultiScreenDelegate.LJJIII(fragmentActivity);
                                if (mutableLiveDataLJJIII != null) {
                                    C2256561DDv c2256561DDv = this.LJIILIIL;
                                    Intrinsics.checkNotNull(c2256561DDv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.InternalSplitStatus>");
                                    mutableLiveDataLJJIII.observe(fragmentActivity, c2256561DDv);
                                }
                            }
                        }
                    }
                } else {
                    try {
                        Window window = bottomSheetDialog.getWindow();
                        if (window != null) {
                            window.setLayout(i, i2);
                            window.setGravity(80);
                        }
                        LJIIZILJ(i2, bottomSheetDialog);
                        this.LJI = true;
                        C109X.LIZ("PadBusinessLegacyService", "relayout BottomSheetDialog when screen rotated.");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.leg.pad3", "res29di", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reshow Bottom dialog error: ");
                        sb2.append(e);
                        C109X.LIZIZ("PadBusinessLegacyService", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(BottomSheetDialog bottomSheetDialog, ConstraintLayout constraintLayout, AvailableWindowSize availableWindowSize) {
        C1DE8 c1de8;
        PadBubbleDialogAnchorConfig config;
        float fLJFF;
        float f;
        Pair pair;
        Pair pair2;
        View view;
        if ((bottomSheetDialog instanceof C1DE8) && (c1de8 = (C1DE8) bottomSheetDialog) != null && (config = c1de8.getPadBubbleAnchorConfig()) != null && config.getNeedConfigWindowChange()) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            PadBubbleDialogAnchorConfig padBubbleDialogAnchorConfig = this.LJIIZILJ;
            if (padBubbleDialogAnchorConfig != null) {
                config = padBubbleDialogAnchorConfig;
            }
            if (PadLongPressSpeedExperiment.LIZ().LIZIZ()) {
                fLJFF = 1.0f;
            } else {
                fLJFF = C2265751DfW.LIZIZ.LJFF() / this.LJIILJJIL;
            }
            WeakReference<View> weakReference = this.LJIL;
            if (weakReference != null && (view = weakReference.get()) != null) {
                int[] iArr = new int[2];
                if (PadLongPressSpeedExperiment.LIZ().LIZIZ()) {
                    C944340aZZ.LIZ(view, iArr);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                }
                pair = new Pair(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                pair2 = new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(view.getMeasuredWidth() * fLJFF)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(view.getMeasuredHeight() * fLJFF)));
            } else {
                if (!this.LJIJ) {
                    f = this.LJIJI;
                } else {
                    f = this.LJIJJLI;
                }
                pair = new Pair(Integer.valueOf(availableWindowSize.LIZJ - ((int) (this.LJIILL * fLJFF))), Integer.valueOf((availableWindowSize.LIZLLL - ((int) ((this.LJIILLIIL - f) * fLJFF))) - ((int) f)));
                pair2 = new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(config.getAnchorSize().getFirst().floatValue() * fLJFF)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(config.getAnchorSize().getSecond().floatValue() * fLJFF)));
            }
            Intrinsics.checkNotNullParameter(config, "config");
            PadBubbleDialogAnchorConfig padBubbleDialogAnchorConfig2 = new PadBubbleDialogAnchorConfig(pair, pair2, config.getArrowDirection(), config.getArrowPosition(), config.getArrowOffset(), config.getPortraitOffset(), config.getUseStartTopPosMargin(), config.getDialogType(), config.getNeedConfigWindowChange(), config.getVerticalBiasDp(), config.isOpenInSplitScreen(), config.getNeedConstrainedHeight(), config.getCustomArrowDrawableResId());
            int i = C2256541DDt.LIZ;
            C2256541DDt.LJIIIZ(constraintSet, padBubbleDialogAnchorConfig2, availableWindowSize.LIZJ, availableWindowSize.LIZLLL);
            this.LJIIZILJ = padBubbleDialogAnchorConfig2;
            this.LJIILL = availableWindowSize.LIZJ - padBubbleDialogAnchorConfig2.getAnchorPosition().getFirst().intValue();
            this.LJIILLIIL = availableWindowSize.LIZLLL - padBubbleDialogAnchorConfig2.getAnchorPosition().getSecond().intValue();
            constraintSet.applyTo(constraintLayout);
            this.LJIILJJIL = C2265751DfW.LIZIZ.LJFF();
        }
    }
}
