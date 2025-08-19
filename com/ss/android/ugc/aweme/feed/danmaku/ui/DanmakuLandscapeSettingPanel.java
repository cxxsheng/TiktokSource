package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C08XM;
import X.C1280220jJJ;
import X.C830370Wb2;
import X.C830380Wb3;
import X.C830390Wb4;
import X.C830450WbA;
import X.C830560WbL;
import X.InterfaceC830320Wax;
import Y.ACListenerS33S0200000_20;
import Y.AObjectS158S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuRemoteGuideAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuNoNavigationDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.views.seekbar.RangeSeekBar;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DanmakuLandscapeSettingPanel extends AppCompatDialogFragment {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C830370Wb2 Companion;
    public Aweme aweme;
    public Function0<Unit> dismissListener;
    public DuxTextView dtvAlpha;
    public DuxTextView dtvArea;
    public DuxTextView dtvFontSize;
    public DuxTextView dtvReset;
    public DuxTextView dtvSpeed;
    public boolean jumping2NextPageAfterDismiss;
    public RelativeLayout rlDanList;
    public RelativeLayout rlDanShield;
    public RangeSeekBar rsbAlpha;
    public RangeSeekBar rsbArea;
    public RangeSeekBar rsbFontSize;
    public RangeSeekBar rsbSpeed;
    public ConfigContentBean snapshotBefore;
    public final C1280220jJJ enterFrom$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ previousPage$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C830380Wb3 userListener = new C830380Wb3();
    public final Lazy mDanmakuConfigType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(313));
    public final Lazy danConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 337));
    public final Lazy danConfigAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 338));

    @JvmStatic
    public static final DanmakuLandscapeSettingPanel show(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3, Function0<Unit> function0) {
        Companion.getClass();
        return C830370Wb2.LIZ(fragmentManager, aweme, str, str2, str3, function0);
    }

    @Override // androidx.fragment.app.DialogFragment
    @Deprecated(message = "We need to know if it entering next panel", replaceWith = @ReplaceWith(expression = "dismissManual()", imports = {}))
    public void dismiss() {
        super.dismiss();
    }

    private final void initViews() {
        initReset();
        initDanList();
        initDanShield();
    }

    public final DanmakuConfig getDanConfig() {
        return (DanmakuConfig) this.danConfig$delegate.getValue();
    }

    public final InterfaceC830320Wax getDanConfigAdapter() {
        return (InterfaceC830320Wax) this.danConfigAdapter$delegate.getValue();
    }

    public final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final String getMDanmakuConfigType() {
        return (String) this.mDanmakuConfigType$delegate.getValue();
    }

    public final String getPreviousPage() {
        return (String) this.previousPage$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.userListener.LIZIZ();
    }

    private final void initReset() {
        View view = getView();
        if (view != null) {
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gmc);
            this.dtvReset = duxTextView;
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS33S0200000_20(this, duxTextView, 45));
            }
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DanmakuLandscapeSettingPanel.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DanmakuLandscapeSettingPanel.class, "previousPage", "getPreviousPage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        Companion = new C830370Wb2();
    }

    private final void initDanList() {
        View view = getView();
        if (view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fma);
            if (textView != null) {
                textView.setText(C830560WbL.LIZ(this.aweme));
            }
            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbi);
            this.rlDanList = relativeLayout;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS33S0200000_20(this, relativeLayout, 43));
            }
        }
    }

    private final void initDanShield() {
        View view = getView();
        if (view != null) {
            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbk);
            this.rlDanShield = relativeLayout;
            if (relativeLayout != null) {
                ViewExtensionsKt.LJIIJJI(relativeLayout, true);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fn0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true);
            }
            RelativeLayout relativeLayout2 = this.rlDanShield;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, new ACListenerS33S0200000_20(this, relativeLayout2, 44));
            }
        }
    }

    private final void initConfig() {
        this.snapshotBefore = getDanConfigAdapter().LJIIZILJ();
        onAlphaChanged(getDanConfigAdapter().getAlpha(), false, true);
        onRegionChanged(getDanConfigAdapter().LJJIIZ(false), false, true);
        onFontSizeChanged(getDanConfigAdapter().LJIILJJIL(), false, true);
        onSpeedChanged(getDanConfigAdapter().LJIIJJI(), false, true);
        getDanConfig().LJI().observe(this, new AObjectS158S0100000_20(this, 26));
    }

    private final void dismissManual(boolean z) {
        this.jumping2NextPageAfterDismiss = z;
        dismiss();
    }

    private final void doMobSetting(ConfigContentBean configContentBean) {
        tryMobOpacity(configContentBean);
        tryMobArea(configContentBean);
        tryMobFontSize(configContentBean);
        tryMobSpeed(configContentBean);
    }

    public final void setEnterFrom(String str) {
        C1280220jJJ c1280220jJJ = this.enterFrom$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[0];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setPreviousPage(String str) {
        C1280220jJJ c1280220jJJ = this.previousPage$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[1];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    private final void tryMobArea(ConfigContentBean configContentBean) {
        ConfigContentBean configContentBean2 = this.snapshotBefore;
        if (configContentBean2 != null && configContentBean.getRegion() == configContentBean2.getRegion()) {
            return;
        }
        TrackUtils.LJ(this.aweme, getEnterFrom(), true, String.valueOf(configContentBean.getRegion()));
    }

    private final void tryMobOpacity(ConfigContentBean configContentBean) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (configContentBean != null) {
            numValueOf = Integer.valueOf(configContentBean.getOpacity());
        } else {
            numValueOf = null;
        }
        ConfigContentBean configContentBean2 = this.snapshotBefore;
        if (configContentBean2 != null) {
            numValueOf2 = Integer.valueOf(configContentBean2.getOpacity());
        }
        if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
            return;
        }
        TrackUtils.LJI(this.aweme, getEnterFrom(), true, String.valueOf(configContentBean.getOpacity()));
    }

    private final void tryMobSpeed(ConfigContentBean configContentBean) {
        ConfigContentBean configContentBean2 = this.snapshotBefore;
        if (configContentBean2 != null && configContentBean.getSpeed() == configContentBean2.getSpeed()) {
            return;
        }
        TrackUtils.LJIIIZ(this.aweme, getEnterFrom(), true, String.valueOf(getDanConfig().LJII.LJ / getDanConfigAdapter().LJIIL()));
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DanmakuNoNavigationDialog danmakuNoNavigationDialog = new DanmakuNoNavigationDialog(fragmentActivityRequireActivity, R.style.__res_0x7f12079a);
        danmakuNoNavigationDialog.setCanceledOnTouchOutside(true);
        Window window = danmakuNoNavigationDialog.getWindow();
        if (window != null) {
            window.setGravity(5);
            window.setLayout(-2, -1);
        }
        return danmakuNoNavigationDialog;
    }

    private final void tryMobFontSize(ConfigContentBean configContentBean) {
        Integer numLIZ = C08XM.LIZ();
        if (numLIZ == null) {
            ConfigContentBean configContentBean2 = this.snapshotBefore;
            if (configContentBean2 != null) {
                numLIZ = Integer.valueOf(configContentBean2.getFontSize());
            } else {
                numLIZ = null;
            }
        }
        int fontSize = configContentBean.getFontSize();
        if (numLIZ != null && fontSize == numLIZ.intValue()) {
            return;
        }
        float fLJJ = getDanConfig().LJIIJ.LIZ / getDanConfigAdapter().LJJ();
        String enterFrom = getEnterFrom();
        Aweme aweme = this.aweme;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fLJJ)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TrackUtils.LJFF(aweme, enterFrom, true, str);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        ConfigContentBean configContentBeanLJIIZILJ = getDanConfigAdapter().LJIIZILJ();
        if (!Intrinsics.areEqual(configContentBeanLJIIZILJ, this.snapshotBefore)) {
            getDanConfigAdapter().LJIIIIZZ(configContentBeanLJIIZILJ, null, "landscape_setting_panel");
            doMobSetting(configContentBeanLJIIZILJ);
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C830390Wb4.LIZ(activity).a.setValue(Boolean.FALSE);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity2);
            immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith.init();
        }
        if (DanmakuRemoteGuideAB.LIZ() && !this.jumping2NextPageAfterDismiss) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = getContext();
            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, "点击右上角「…」可修改弹幕设置", null, null, 0, false, null, false, 252, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        initConfig();
        this.userListener.LIZ(new ALambdaS851S0100000_20(this, 339));
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C830390Wb4.LIZ(activity).a.setValue(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d1141, viewGroup);
    }

    public final void onAlphaChanged(float f, boolean z, boolean z2) {
        View view;
        if (z) {
            getDanConfigAdapter().setAlpha(f);
        }
        if (z2 && (view = getView()) != null) {
            this.dtvAlpha = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1n6_res_0x7f0ab3fa);
            RangeSeekBar rangeSeekBar = (RangeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wky);
            if (rangeSeekBar != null) {
                Pair<Float, Float> pairLJJIJIIJI = getDanConfigAdapter().LJJIJIIJI();
                rangeSeekBar.LJIIJ(pairLJJIJIIJI.getFirst().floatValue(), pairLJJIJIIJI.getSecond().floatValue());
            } else {
                rangeSeekBar = null;
            }
            this.rsbAlpha = rangeSeekBar;
            if (rangeSeekBar != null) {
                rangeSeekBar.setOnRangeChangedListener(new C830450WbA() { // from class: X.0Wb8
                    @Override // X.C830450WbA, X.InterfaceC2370381Hjt
                    public final void LIZJ(float f2) {
                        this.LIZ.onAlphaChanged(f2, true, false);
                    }
                });
            }
        }
        String strLJJIIJ = getDanConfigAdapter().LJJIIJ(f);
        DuxTextView duxTextView = this.dtvAlpha;
        if (duxTextView != null) {
            duxTextView.setText(strLJJIIJ);
        }
        DuxTextView duxTextView2 = this.dtvAlpha;
        if (duxTextView2 != null) {
            duxTextView2.setContentDescription(strLJJIIJ);
        }
        RangeSeekBar rangeSeekBar2 = this.rsbAlpha;
        if (rangeSeekBar2 != null) {
            rangeSeekBar2.setProgress(f);
        }
    }

    public final void onFontSizeChanged(int i, boolean z, boolean z2) {
        View view;
        if (z) {
            getDanConfigAdapter().LJIILIIL(i);
        }
        if (z2 && (view = getView()) != null) {
            this.dtvFontSize = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ag_res_0x7f0ab81d);
            RangeSeekBar rangeSeekBar = (RangeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wk0);
            if (rangeSeekBar != null) {
                rangeSeekBar.LJIIJ(0.0f, 100.0f);
                rangeSeekBar.setStepCount(getDanConfigAdapter().LJJII() - 1);
            } else {
                rangeSeekBar = null;
            }
            this.rsbFontSize = rangeSeekBar;
            if (rangeSeekBar != null) {
                rangeSeekBar.setOnRangeChangedListener(new C830450WbA() { // from class: X.0WbD
                    @Override // X.C830450WbA, X.InterfaceC2370381Hjt
                    public final void LIZIZ(RangeSeekBar rangeSeekBar2) {
                        if (rangeSeekBar2 != null) {
                            this.LIZ.onFontSizeChanged((int) ((rangeSeekBar2.getLeftSeekBar().LJ() / 100.0f) * rangeSeekBar2.getStepCount()), true, false);
                        }
                    }
                });
            }
        }
        String strLJJIFFI = getDanConfigAdapter().LJJIFFI(i);
        DuxTextView duxTextView = this.dtvFontSize;
        if (duxTextView != null) {
            duxTextView.setText(strLJJIFFI);
        }
        DuxTextView duxTextView2 = this.dtvFontSize;
        if (duxTextView2 != null) {
            duxTextView2.setContentDescription(strLJJIFFI);
        }
        RangeSeekBar rangeSeekBar2 = this.rsbFontSize;
        if (rangeSeekBar2 != null) {
            rangeSeekBar2.setStep(i);
        }
    }

    public final void onRegionChanged(int i, boolean z, boolean z2) {
        View view;
        if (z) {
            getDanConfigAdapter().LJIILL(i, false);
        }
        if (z2 && (view = getView()) != null) {
            this.dtvArea = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1pa_res_0x7f0ab42b);
            RangeSeekBar rangeSeekBar = (RangeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wkz);
            if (rangeSeekBar != null) {
                rangeSeekBar.LJIIJ(0.0f, 100.0f);
                rangeSeekBar.setStepCount(getDanConfigAdapter().LJJIJIIJIL() - 1);
            } else {
                rangeSeekBar = null;
            }
            this.rsbArea = rangeSeekBar;
            if (rangeSeekBar != null) {
                rangeSeekBar.setStepsAutoBonding(true);
            }
            RangeSeekBar rangeSeekBar2 = this.rsbArea;
            if (rangeSeekBar2 != null) {
                rangeSeekBar2.setOnRangeChangedListener(new C830450WbA() { // from class: X.0WbE
                    @Override // X.C830450WbA, X.InterfaceC2370381Hjt
                    public final void LIZIZ(RangeSeekBar rangeSeekBar3) {
                        if (rangeSeekBar3 != null) {
                            this.LIZ.onRegionChanged((int) ((rangeSeekBar3.getLeftSeekBar().LJ() / 100.0f) * rangeSeekBar3.getStepCount()), true, false);
                        }
                    }
                });
            }
        }
        String strLJJIJIL = getDanConfigAdapter().LJJIJIL(i);
        DuxTextView duxTextView = this.dtvArea;
        if (duxTextView != null) {
            duxTextView.setText(strLJJIJIL);
        }
        DuxTextView duxTextView2 = this.dtvArea;
        if (duxTextView2 != null) {
            duxTextView2.setContentDescription(strLJJIJIL);
        }
        RangeSeekBar rangeSeekBar3 = this.rsbArea;
        if (rangeSeekBar3 != null) {
            rangeSeekBar3.setStep(i);
        }
    }

    public final void onSpeedChanged(int i, boolean z, boolean z2) {
        View view;
        if (z) {
            getDanConfigAdapter().LJJIIZI(i);
        }
        if (z2 && (view = getView()) != null) {
            this.dtvSpeed = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_5_res_0x7f0abe5d);
            RangeSeekBar rangeSeekBar = (RangeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wk1);
            if (rangeSeekBar != null) {
                rangeSeekBar.LJIIJ(0.0f, 100.0f);
                rangeSeekBar.setStepCount(getDanConfigAdapter().LJIJJ() - 1);
            } else {
                rangeSeekBar = null;
            }
            this.rsbSpeed = rangeSeekBar;
            if (rangeSeekBar != null) {
                rangeSeekBar.setOnRangeChangedListener(new C830450WbA() { // from class: X.0WbF
                    @Override // X.C830450WbA, X.InterfaceC2370381Hjt
                    public final void LIZIZ(RangeSeekBar rangeSeekBar2) {
                        if (rangeSeekBar2 != null) {
                            this.LIZ.onSpeedChanged((int) ((rangeSeekBar2.getLeftSeekBar().LJ() / 100.0f) * rangeSeekBar2.getStepCount()), true, false);
                        }
                    }
                });
            }
        }
        String strLJJIIJZLJL = getDanConfigAdapter().LJJIIJZLJL(i);
        DuxTextView duxTextView = this.dtvSpeed;
        if (duxTextView != null) {
            duxTextView.setText(strLJJIIJZLJL);
        }
        DuxTextView duxTextView2 = this.dtvSpeed;
        if (duxTextView2 != null) {
            duxTextView2.setContentDescription(strLJJIIJZLJL);
        }
        RangeSeekBar rangeSeekBar2 = this.rsbSpeed;
        if (rangeSeekBar2 != null) {
            rangeSeekBar2.setStep(i);
        }
    }

    public static /* synthetic */ void dismissManual$default(DanmakuLandscapeSettingPanel danmakuLandscapeSettingPanel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        danmakuLandscapeSettingPanel.dismissManual(z);
    }
}
