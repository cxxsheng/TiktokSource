package com.bytedance.gamecp.cloudgame_impl.float_view;

import X.AnonymousClass1258;
import X.C129I;
import X.C12A5;
import X.C19662011pX;
import X.C197347123a;
import X.C197402125d;
import X.C1EWE;
import X.C318940CVl;
import X.C774190UIk;
import X.C826900WPd;
import X.C846970X4i;
import X.InterfaceC197421125w;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameHybridHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameLynxDialog extends DialogFragment {
    public static final C12A5 Companion = new Object() { // from class: X.12A5
    };
    public CloudGameHybridHelper cloudGameHybridHelper;
    public View contentView;
    public FloatViewAdsorbState floatViewAdsorbState;
    public HybridCard innerHybridCard;
    public C129I lastLandscapePanelSpace;
    public String lynxSchema;
    public Function0<Unit> onDismissListener;
    public C318940CVl panelConfig;
    public Integer panelShowAnchor;
    public final Runnable updateGravityPanelRunnable = new Runnable() { // from class: X.129O
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.updateGravityPanelLayout();
        }
    };
    public boolean useCache;

    public final CloudGameHybridHelper getCloudGameHybridHelper() {
        return this.cloudGameHybridHelper;
    }

    public final FloatViewAdsorbState getFloatViewAdsorbState() {
        return this.floatViewAdsorbState;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public final C318940CVl getPanelConfig() {
        return this.panelConfig;
    }

    public final Integer getPanelShowAnchor() {
        return this.panelShowAnchor;
    }

    public final boolean getUseCache() {
        return this.useCache;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (!this.useCache) {
            releaseCard();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.updateGravityPanelRunnable);
        this.lastLandscapePanelSpace = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        HybridCard hybridCard = this.innerHybridCard;
        if (hybridCard != null) {
            hybridCard.onPause();
        }
    }

    public final void releaseCard() {
        HybridCard hybridCard = this.innerHybridCard;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.innerHybridCard = null;
    }

    private final void fitScreen() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    private final boolean isAdsorbLeft() {
        int i;
        FloatViewAdsorbState floatViewAdsorbState = this.floatViewAdsorbState;
        if (floatViewAdsorbState == null) {
            i = -1;
        } else {
            i = C774190UIk.LIZ[floatViewAdsorbState.ordinal()];
        }
        if (i == 1 || i != 2) {
            return true;
        }
        return false;
    }

    private final boolean needFixedWindowWidth() {
        if (isLandscape(getActivity()) && !C19662011pX.LIZ()) {
            return true;
        }
        return false;
    }

    private final boolean needUpdateGravityPanelLayout() {
        FragmentActivity activity = getActivity();
        if (activity == null || !isLandscape(activity)) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (needUpdateGravityPanelLayout()) {
            C1EWE.LIZIZ(4, "CloudGameLynxDialog", "onStart, apply view inset listener");
            View view = getView();
            if (view != null) {
                ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: X.127Z
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        Intrinsics.checkNotNullParameter(insets, "insets");
                        ThreadUtils.LIZ().postDelayed(this.a.updateGravityPanelRunnable, 100L);
                        return insets;
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        View view;
        super.onStop();
        if (needUpdateGravityPanelLayout() && (view = getView()) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        super.onResume();
        HybridCard hybridCard = this.innerHybridCard;
        if (hybridCard != null) {
            hybridCard.onResume();
        }
        Dialog dialog = getDialog();
        Window window3 = null;
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken() != null) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                window2 = dialog2.getWindow();
            } else {
                window2 = null;
            }
            C846970X4i.LIZ(window2);
            Dialog dialog3 = getDialog();
            if (dialog3 != null) {
                window3 = dialog3.getWindow();
            }
            C846970X4i.LIZIZ(window3);
        }
    }

    public final void updateGravityPanelLayout() {
        boolean zIsLandscape;
        C1EWE.LIZIZ(4, "CloudGameLynxDialog", "updateGravityPanelLayout");
        if (!needUpdateGravityPanelLayout() || !(zIsLandscape = isLandscape(getActivity()))) {
            return;
        }
        calculatePanelSpace(zIsLandscape).getClass();
    }

    private final void updateDialogLayoutParams() {
        Window window;
        WindowManager.LayoutParams attributes;
        int i;
        int iIntValue;
        int iIntValue2;
        int i2;
        Integer num;
        boolean zIsLandscape = isLandscape(getActivity());
        boolean zIsAdsorbLeft = isAdsorbLeft();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            if (C19662011pX.LIZ()) {
                int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(28);
                int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(32);
                C318940CVl c318940CVl = this.panelConfig;
                if (c318940CVl != null && (num = c318940CVl.LIZ) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 376;
                }
                int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(iIntValue);
                Integer num2 = this.panelShowAnchor;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                int i3 = iIntValue2 - (iLIZJ3 / 2);
                FragmentActivity activity = getActivity();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                int i4 = displayMetrics.heightPixels;
                if (zIsAdsorbLeft) {
                    i2 = 8388659;
                } else {
                    i2 = 8388661;
                }
                attributes.gravity = i2;
                attributes.height = iLIZJ3;
                attributes.width = -1;
                if (i3 > iLIZJ && i3 < (iLIZJ = (i4 - iLIZJ3) - iLIZJ2)) {
                    iLIZJ = i3;
                }
                attributes.y = iLIZJ;
                return;
            }
            if (zIsLandscape) {
                if (zIsAdsorbLeft) {
                    i = 8388611;
                } else {
                    i = 8388613;
                }
                attributes.gravity = i;
                attributes.width = -1;
                attributes.height = -1;
                return;
            }
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = -1;
        }
    }

    public final void setCloudGameHybridHelper(CloudGameHybridHelper cloudGameHybridHelper) {
        this.cloudGameHybridHelper = cloudGameHybridHelper;
    }

    public final void setFloatViewAdsorbState(FloatViewAdsorbState floatViewAdsorbState) {
        this.floatViewAdsorbState = floatViewAdsorbState;
    }

    public final void setLynxSchema(String str) {
        this.lynxSchema = str;
    }

    public final void setOnDismissListener(Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    public final void setPanelConfig(C318940CVl c318940CVl) {
        this.panelConfig = c318940CVl;
    }

    public final void setPanelShowAnchor(Integer num) {
        this.panelShowAnchor = num;
    }

    public final void setUseCache(boolean z) {
        this.useCache = z;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1207f4);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final C129I calculatePanelSpace(boolean z) {
        int iLIZJ;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        Integer num;
        boolean zIsAdsorbLeft = isAdsorbLeft();
        int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(30);
        int i = 0;
        if (C19662011pX.LIZ()) {
            C318940CVl c318940CVl = this.panelConfig;
            if (c318940CVl != null && (num = c318940CVl.LIZ) != null) {
                iIntValue3 = num.intValue();
            } else {
                iIntValue3 = 376;
            }
            iLIZJ = UtilityKotlinExtentionsKt.LIZJ(iIntValue3);
            if (zIsAdsorbLeft) {
                Integer horizontalSafeInset = getHorizontalSafeInset(true);
                if (horizontalSafeInset != null) {
                    iIntValue5 = horizontalSafeInset.intValue();
                } else {
                    iIntValue5 = 0;
                }
                if (iLIZJ2 < iIntValue5) {
                    iLIZJ2 = iIntValue5;
                }
                i = iLIZJ2;
                iLIZJ2 = 0;
            } else {
                Integer horizontalSafeInset2 = getHorizontalSafeInset(false);
                if (horizontalSafeInset2 != null) {
                    iIntValue4 = horizontalSafeInset2.intValue();
                } else {
                    iIntValue4 = 0;
                }
                if (iLIZJ2 < iIntValue4) {
                    iLIZJ2 = iIntValue4;
                }
            }
        } else if (z) {
            if (zIsAdsorbLeft) {
                Integer horizontalSafeInset3 = getHorizontalSafeInset(true);
                if (horizontalSafeInset3 != null) {
                    iIntValue2 = horizontalSafeInset3.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iLIZJ2 < iIntValue2) {
                    iLIZJ2 = iIntValue2;
                }
                iLIZJ = -1;
                i = iLIZJ2;
                iLIZJ2 = 0;
            } else {
                Integer horizontalSafeInset4 = getHorizontalSafeInset(false);
                if (horizontalSafeInset4 != null) {
                    iIntValue = horizontalSafeInset4.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iLIZJ2 < iIntValue) {
                    iLIZJ2 = iIntValue;
                }
                iLIZJ = -1;
            }
        } else {
            iLIZJ = -1;
            iLIZJ2 = 0;
        }
        return new C129I(iLIZJ, i, iLIZJ2);
    }

    private final Integer getHorizontalSafeInset(boolean z) {
        FragmentActivity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowInsets rootWindowInsets;
        List<Rect> boundingRects;
        int safeInsetRight;
        if (Build.VERSION.SDK_INT < 28 || (activity = getActivity()) == null || (window = activity.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || (rootWindowInsets = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootWindowInsets()) == null) {
            return null;
        }
        DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
        if (displayCutout != null && (boundingRects = displayCutout.getBoundingRects()) != null && boundingRects.size() != 0) {
            if (z) {
                safeInsetRight = displayCutout.getSafeInsetLeft();
            } else {
                safeInsetRight = displayCutout.getSafeInsetRight();
            }
            return Integer.valueOf(safeInsetRight);
        }
        return 0;
    }

    private final boolean isLandscape(Activity activity) {
        GameOrientation gameOrientation;
        Integer numValueOf;
        Resources resources;
        Configuration configuration;
        AnonymousClass1258 anonymousClass1258;
        InterfaceC197421125w interfaceC197421125w;
        C197402125d c197402125d;
        CloudGameHybridHelper cloudGameHybridHelper = this.cloudGameHybridHelper;
        Integer numValueOf2 = null;
        if (cloudGameHybridHelper != null && (anonymousClass1258 = cloudGameHybridHelper.a) != null && (interfaceC197421125w = anonymousClass1258.LIZ) != null && (c197402125d = (C197402125d) interfaceC197421125w.LJJJJIZL(C197402125d.class)) != null) {
            gameOrientation = c197402125d.b;
        } else {
            gameOrientation = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("orientation from cloud container schema: ");
        if (gameOrientation != null) {
            numValueOf = Integer.valueOf(gameOrientation.getType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C197347123a.LIZLLL("CloudGameLynxDialog", StringBuilderCache.release(sb));
        if (gameOrientation != null) {
            if (gameOrientation == GameOrientation.LANDSCAPE) {
                return true;
            }
            return false;
        }
        if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            numValueOf2 = Integer.valueOf(configuration.orientation);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("orientation from activity config: ");
        sb2.append(numValueOf2);
        C197347123a.LIZLLL("CloudGameLynxDialog", StringBuilderCache.release(sb2));
        if (numValueOf2 != null && numValueOf2.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (!C19662011pX.LIZ() && !isLandscape(getActivity())) {
            Window window2 = dialogOnCreateDialog.getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.__res_0x7f120809);
            }
        } else {
            if (isAdsorbLeft()) {
                i = R.style.__res_0x7f120804;
            } else {
                i = R.style.__res_0x7f12080b;
            }
            Window window3 = dialogOnCreateDialog.getWindow();
            if (window3 != null) {
                window3.setWindowAnimations(i);
            }
        }
        if (isLandscape(getActivity()) && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setType(1000);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Drawable drawableLJFF;
        Dialog dialog;
        Window window;
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        Dialog dialog2 = getDialog();
        Window window2 = null;
        if (dialog2 != null) {
            window2 = dialog2.getWindow();
        }
        super.onActivityCreated(bundle);
        fitScreen();
        C846970X4i.LIZ(window2);
        C846970X4i.LIZIZ(window2);
        if (window2 != null && (attributes2 = window2.getAttributes()) != null) {
            attributes2.dimAmount = 0.0f;
        }
        boolean zIsLandscape = isLandscape(getActivity());
        updateDialogLayoutParams();
        C129I c129iCalculatePanelSpace = calculatePanelSpace(zIsLandscape);
        if (needFixedWindowWidth() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            c129iCalculatePanelSpace.getClass();
            attributes.width = -1;
        }
        if (C19662011pX.LIZ()) {
            drawableLJFF = new ColorDrawable(0);
        } else if (zIsLandscape) {
            if (isAdsorbLeft()) {
                drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f0821a2);
            } else {
                drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f0821a3);
            }
        } else {
            drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f0821a4);
        }
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                c129iCalculatePanelSpace.getClass();
                layoutParams.width = -1;
                layoutParams.height = c129iCalculatePanelSpace.LIZ;
                if (zIsLandscape) {
                    this.lastLandscapePanelSpace = c129iCalculatePanelSpace;
                }
            }
            view.requestLayout();
            view.setBackground(drawableLJFF);
            if (view instanceof ViewGroup) {
                view.setPadding(c129iCalculatePanelSpace.LIZIZ, 0, c129iCalculatePanelSpace.LIZJ, 0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated, ");
        sb.append(hashCode());
        C197347123a.LIZLLL("CloudGameLynxDialog", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        HybridCard hybridCardLJIIJJI;
        ViewGroup viewGroup2;
        CloudGameHybridHelper cloudGameHybridHelper;
        HybridCard hybridCardLJIIL;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C197347123a.LIZLLL("CloudGameLynxDialog", "onCreateView");
        this.contentView = inflater.inflate(R.layout.__res_0x7f0d1376, viewGroup);
        if (this.useCache) {
            CloudGameHybridHelper cloudGameHybridHelper2 = this.cloudGameHybridHelper;
            if (cloudGameHybridHelper2 != null) {
                hybridCardLJIIL = cloudGameHybridHelper2.LJIIL(this.lynxSchema);
            } else {
                hybridCardLJIIL = null;
            }
            if (hybridCardLJIIL != null) {
                try {
                    ViewGroup viewGroup4 = (ViewGroup) hybridCardLJIIL.getParent();
                    if (viewGroup4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, hybridCardLJIIL);
                    }
                    View view = this.contentView;
                    if (view instanceof ViewGroup) {
                        viewGroup3 = (ViewGroup) view;
                    } else {
                        viewGroup3 = null;
                    }
                    if (viewGroup3 != null) {
                        viewGroup3.addView(hybridCardLJIIL, new FrameLayout.LayoutParams(-1, -1));
                    }
                    this.innerHybridCard = hybridCardLJIIL;
                    return this.contentView;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.clo75", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                    C197347123a.LIZIZ("CloudGameLynxDialog", "fail to reuse lynx cache", e);
                }
            }
        }
        CloudGameHybridHelper cloudGameHybridHelper3 = this.cloudGameHybridHelper;
        if (cloudGameHybridHelper3 != null) {
            hybridCardLJIIJJI = cloudGameHybridHelper3.LJIIJJI(this.lynxSchema, new CommonLifecycle() { // from class: X.127G
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final boolean onFallback(int i, String errorMessage) {
                    CloudGameHybridHelper cloudGameHybridHelper4;
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    if (this.LIZ.getUseCache() && (cloudGameHybridHelper4 = this.LIZ.getCloudGameHybridHelper()) != null) {
                        cloudGameHybridHelper4.LJIILJJIL(this.LIZ.getLynxSchema(), false);
                    }
                    this.LIZ.releaseCard();
                    return super.onFallback(i, errorMessage);
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadFail(View view2, String str, String str2) {
                    CloudGameHybridHelper cloudGameHybridHelper4;
                    if (this.LIZ.getUseCache() && (cloudGameHybridHelper4 = this.LIZ.getCloudGameHybridHelper()) != null) {
                        cloudGameHybridHelper4.LJIILJJIL(this.LIZ.getLynxSchema(), false);
                    }
                    this.LIZ.releaseCard();
                }
            });
        } else {
            hybridCardLJIIJJI = null;
        }
        this.innerHybridCard = hybridCardLJIIJJI;
        if (hybridCardLJIIJJI != null) {
            View view2 = this.contentView;
            if (view2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) view2;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                viewGroup2.addView(hybridCardLJIIJJI, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.useCache && (cloudGameHybridHelper = this.cloudGameHybridHelper) != null) {
                cloudGameHybridHelper.LJIILL(this.lynxSchema, this.innerHybridCard);
            }
            HybridCard hybridCard = this.innerHybridCard;
            if (hybridCard != null) {
                hybridCard.load(null, null);
            }
        }
        return this.contentView;
    }
}
