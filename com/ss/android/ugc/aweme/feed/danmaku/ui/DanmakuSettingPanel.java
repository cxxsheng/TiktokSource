package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C08XM;
import X.C1273204rn;
import X.C1280220jJJ;
import X.C2256591DDy;
import X.C830360Wb1;
import X.C830380Wb3;
import X.C830450WbA;
import X.C830460WbB;
import X.C830540WbJ;
import X.C830560WbL;
import X.C831970Wdc;
import X.C855850Xb2;
import X.InterfaceC2256481DDn;
import X.InterfaceC830320Wax;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS33S0200000_20;
import Y.ADListenerS708S0100000_20;
import Y.AObjectS158S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSmartSwitchUIAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.views.seekbar.RangeSeekBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DanmakuSettingPanel extends DuxBasicPanelFragment implements InterfaceC2256481DDn {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C830360Wb1 Companion;
    public Aweme aweme;
    public DuxTextView dtvAlpha;
    public DuxTextView dtvArea;
    public DuxTextView dtvFontSize;
    public DuxTextView dtvReset;
    public DuxTextView dtvSpeed;
    public boolean jumping2NextPageAfterDismiss;
    public final Keva keva;
    public final C830460WbB leaveToastCounter;
    public RelativeLayout rlDanList;
    public RelativeLayout rlDanShield;
    public RangeSeekBar rsbAlpha;
    public RangeSeekBar rsbArea;
    public RangeSeekBar rsbFontSize;
    public RangeSeekBar rsbSpeed;
    public DuxSwitch smartSwitchDuxSwitch;
    public ConfigContentBean snapshotBefore;
    public boolean smartSwitchShowToast = true;
    public final C1280220jJJ enterFrom$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ previousPage$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ mAccountType$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 354));
    public final String mDanmakuConfigType = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(316), AFLambdaS318S0000000_20.get$arr$(317));
    public final Lazy danConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 352));
    public final Lazy danConfigAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 353));
    public final C830380Wb3 userListener = new C830380Wb3();

    @JvmStatic
    public static final DanmakuSettingPanel show(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3, String str4, Map<String, String> map) {
        Companion.getClass();
        return C830360Wb1.LIZ(fragmentManager, aweme, str, str2, str3, str4, map);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment
    @Deprecated(message = "We need to know if it entering next panel", replaceWith = @ReplaceWith(expression = "dismissManual()", imports = {}))
    public void dismiss() {
        super.dismiss();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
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

    public final String getMAccountType() {
        return (String) this.mAccountType$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final String getPreviousPage() {
        return (String) this.previousPage$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void mobSmartSwitchIntroduction() {
        TrackUtils.LJIILIIL(this.aweme, getEnterFrom());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.userListener.LIZIZ();
    }

    private final void initDanShield() {
        View view = getView();
        if (view != null) {
            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wbk);
            this.rlDanShield = relativeLayout;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS33S0200000_20(this, relativeLayout, 48));
            }
        }
    }

    private final void initReset() {
        View view = getView();
        if (view != null) {
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gmc);
            this.dtvReset = duxTextView;
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS33S0200000_20(this, duxTextView, 49));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        DanmakuSmartSwitchIntroductionPanel.Companion.getClass();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(DanmakuSmartSwitchIntroductionPanel.IMAGE_URL);
        lightenImageRequestBuilderLoad.callerId("DanmakuSmartSwitchIntroductionPanel");
        lightenImageRequestBuilderLoad.loadBitmap();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DanmakuSettingPanel.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DanmakuSettingPanel.class, "previousPage", "getPreviousPage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(DanmakuSettingPanel.class, "mAccountType", "getMAccountType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        Companion = new C830360Wb1();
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS33S0200000_20(this, relativeLayout, 46));
            }
        }
    }

    private final void initDanManagement() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fmb)) != null) {
            textView.setText(C830560WbL.LIZ(this.aweme));
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wbj)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 47));
        }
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

    private final void initConfig() {
        this.snapshotBefore = getDanConfigAdapter().LJIIZILJ();
        onAlphaChanged(getDanConfigAdapter().getAlpha(), false, true);
        onRegionChanged(getDanConfigAdapter().LJJIIZ(false), false, true);
        onFontSizeChanged(getDanConfigAdapter().LJIILJJIL(), false, true);
        onSpeedChanged(getDanConfigAdapter().LJIIJJI(), false, true);
        onSmartSwitchChanged(getDanConfigAdapter().LIZJ(), false, true);
        getDanConfig().LJI().observe(this, new AObjectS158S0100000_20(this, 27));
    }

    public DanmakuSettingPanel() {
        Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_setting_panel", 0);
        this.keva = keva;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        this.leaveToastCounter = new C830460WbB(ABManager.getInstance().getLongValue(true, "danmaku_setting_toast_max_count", 31744, 1L), keva, "leave_toast_count");
    }

    private final void initViews() {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean zBooleanValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        boolean zBooleanValue2;
        initReset();
        initDanList();
        initDanShield();
        initDanManagement();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"dan_smart_switch", "dan_management", "dan_shield", "dan_list"});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dan_smart_switch", CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.wbl)));
        linkedHashMap.put("dan_management", CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.wbj)));
        linkedHashMap.put("dan_shield", CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.wbk)));
        linkedHashMap.put("dan_list", CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.wbi)));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("dan_management", Integer.valueOf(R.id.ota));
        linkedHashMap2.put("dan_management", Integer.valueOf(R.id.os__res_0x7f0a62ce));
        linkedHashMap2.put("dan_shield", Integer.valueOf(R.id.os__res_0x7f0a62cf));
        linkedHashMap2.put("dan_list", Integer.valueOf(R.id.os_));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (DanmakuSmartSwitchUIAB.LIZ() && !Intrinsics.areEqual(getEnterFrom(), "related_video_page")) {
            z = true;
        } else {
            z = false;
        }
        linkedHashMap3.put("dan_smart_switch", Boolean.valueOf(z));
        C855850Xb2 c855850Xb2 = C855850Xb2.LIZ;
        Aweme aweme = this.aweme;
        c855850Xb2.getClass();
        boolean zLIZIZ = C855850Xb2.LIZIZ(aweme);
        linkedHashMap3.put("dan_management", Boolean.valueOf(zLIZIZ));
        boolean z2 = !zLIZIZ;
        linkedHashMap3.put("dan_list", Boolean.valueOf(z2));
        linkedHashMap3.put("dan_shield", Boolean.valueOf(z2));
        for (Object obj : listListOf) {
            Integer num = (Integer) linkedHashMap2.get(obj);
            if (num != null) {
                int iIntValue = num.intValue();
                View view = getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iIntValue)) != null) {
                    Boolean bool = (Boolean) linkedHashMap3.get(obj);
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                    } else {
                        zBooleanValue2 = true;
                    }
                    ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, zBooleanValue2);
                }
            }
            List list = (List) linkedHashMap.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue2 = ((Number) it.next()).intValue();
                    View view2 = getView();
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, iIntValue2)) != null) {
                        Boolean bool2 = (Boolean) linkedHashMap3.get(obj);
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        ViewExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, zBooleanValue);
                    }
                }
            }
        }
    }

    private final void dismissManual(boolean z) {
        this.jumping2NextPageAfterDismiss = z;
        dismiss();
    }

    public final void doMobSetting(ConfigContentBean configContentBean) {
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

    public final void tryMobSmartSwitch(ConfigContentBean configContentBean) {
        TrackUtils.LJIIIIZZ(this.aweme, getEnterFrom(), configContentBean.getSmartModeSwitch());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuSettingPanelShowing(true);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return (Dialog) PadCommonServiceImpl.LIZJ().LJJIFFI(new ALambdaS545S0200000_20(this, bundle, 51), new ALambdaS545S0200000_20(this, bundle, 53));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuSettingPanelShowing(false);
        }
    }

    private final void tryMobArea(ConfigContentBean configContentBean) {
        ConfigContentBean configContentBean2 = this.snapshotBefore;
        if (configContentBean2 != null && configContentBean.getRegion() == configContentBean2.getRegion()) {
            return;
        }
        TrackUtils.LJ(this.aweme, getEnterFrom(), false, String.valueOf(configContentBean.getRegion()));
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
        TrackUtils.LJI(this.aweme, getEnterFrom(), false, String.valueOf(configContentBean.getOpacity()));
    }

    private final void tryMobSpeed(ConfigContentBean configContentBean) {
        ConfigContentBean configContentBean2 = this.snapshotBefore;
        if (configContentBean2 != null && configContentBean.getSpeed() == configContentBean2.getSpeed()) {
            return;
        }
        TrackUtils.LJIIIZ(this.aweme, getEnterFrom(), false, String.valueOf(getDanConfig().LJII.LJ / getDanConfigAdapter().LJIIL()));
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
        TrackUtils.LJFF(aweme, enterFrom, false, str);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMaxPanelHeight((int) UIUtils.dip2Px(getContext(), 640.0f));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.ConstTextInverse);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, true));
        setBackgroundDimEnable(C830540WbJ.LIZ());
        setOnDismissListener(new ADListenerS708S0100000_20(this, 5));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        initConfig();
        this.userListener.LIZ(new ALambdaS851S0100000_20(this, 355));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        MaxHeightFrameLayout maxHeightFrameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d114d, viewGroup, false);
        if (!PadCommonServiceImpl.LIZJ().isPad() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof MaxHeightFrameLayout) && (maxHeightFrameLayout = (MaxHeightFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            maxHeightFrameLayout.setMaxHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 640, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
                rangeSeekBar.setOnRangeChangedListener(new C830450WbA() { // from class: X.0Wb9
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
                rangeSeekBar.setOnRangeChangedListener(new C830450WbA() { // from class: X.0WbG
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
                rangeSeekBar2.setOnRangeChangedListener(new C830450WbA() { // from class: X.0WbH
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

    public final void onSmartSwitchChanged(boolean z, boolean z2, boolean z3) {
        DuxSwitch duxSwitch;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!DanmakuSmartSwitchUIAB.LIZ()) {
            return;
        }
        if (z2) {
            getDanConfigAdapter().LJIIJ(z);
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0Wb5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final DanmakuSettingPanel danmakuSettingPanel = this.a;
                    handlerMain.post(new Runnable() { // from class: X.0Wb6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DanmakuSettingPanel danmakuSettingPanel2 = danmakuSettingPanel;
                            danmakuSettingPanel2.tryMobSmartSwitch(danmakuSettingPanel2.getDanConfigAdapter().LJIIZILJ());
                        }
                    });
                }
            });
        }
        if (z3) {
            View view = getView();
            if (view != null) {
                duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fn1);
            } else {
                duxSwitch = null;
            }
            this.smartSwitchDuxSwitch = duxSwitch;
            if (duxSwitch != null) {
                duxSwitch.setClickable(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0WXt
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                        if (!this.a.smartSwitchShowToast) {
                            return;
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        if (z4) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Context applicationContext = compoundButton.getContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            AhaUtil.Companion.getClass();
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, C817760Vvn.LJFF(R.string.__res_0x7f112fc1), null, null, 0, false, new DuxToastTopLocation(0, iRoundToInt), false, 188, null);
                        } else {
                            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                            Context applicationContext2 = compoundButton.getContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                            AhaUtil.Companion.getClass();
                            DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext2, C817760Vvn.LJFF(R.string.__res_0x7f112fbd), null, null, 0, false, new DuxToastTopLocation(0, iRoundToInt), false, 188, null);
                        }
                        this.a.onSmartSwitchChanged(z4, true, false);
                    }
                });
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fn2)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
            }
        }
        this.smartSwitchShowToast = false;
        DuxSwitch duxSwitch2 = this.smartSwitchDuxSwitch;
        if (duxSwitch2 != null) {
            duxSwitch2.setChecked(z);
        }
        this.smartSwitchShowToast = true;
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
                rangeSeekBar.setOnRangeChangedListener(new C830450WbA() { // from class: X.0WbI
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

    public static /* synthetic */ void dismissManual$default(DanmakuSettingPanel danmakuSettingPanel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        danmakuSettingPanel.dismissManual(z);
    }
}
