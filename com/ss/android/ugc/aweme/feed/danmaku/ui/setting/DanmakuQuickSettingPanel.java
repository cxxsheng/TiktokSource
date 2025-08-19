package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C0WR7;
import X.C2256591DDy;
import X.C830380Wb3;
import X.C830460WbB;
import X.C830540WbJ;
import X.C831970Wdc;
import X.C844820WyL;
import X.InterfaceC2256481DDn;
import X.InterfaceC830320Wax;
import Y.ADListenerS429S0200000_20;
import Y.AObserverS249S0100000_19;
import Y.AObserverS250S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuSettingPanelVM;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S4100000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class DanmakuQuickSettingPanel extends DuxBasicPanelFragment implements InterfaceC2256481DDn, QViewModelOwner {
    public static final Companion Companion = new Companion();
    public final Keva keva;
    public final C830460WbB leaveToastCounter;
    public Function1<? super DanmakuSettingPanelVM, Unit> panelInitialFunc;
    public QUIModule rootModule;
    public DanmakuSettingPanelVM vm;
    public final C844820WyL vmFactory;
    public final QUIManager uiManager = new QUIManager();
    public final C830380Wb3 userListener = new C830380Wb3();
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 362));

    @JvmStatic
    public static final DanmakuQuickSettingPanel show(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3, String str4, Map<String, String> map) {
        Companion.getClass();
        return Companion.LIZ(fragmentManager, aweme, str, str2, str3, str4, map);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return this.vmFactory;
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.userListener.LIZIZ();
        this.vm = null;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060167, false, null, null, false, false, false, false, false, true, 3582);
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

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0WyL] */
    public DanmakuQuickSettingPanel() {
        Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_setting_panel", 0);
        this.keva = keva;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        this.leaveToastCounter = new C830460WbB(ABManager.getInstance().getLongValue(true, "danmaku_setting_toast_max_count", 31744, 1L), keva, "leave_toast_count");
        this.vmFactory = new ViewModelProvider.Factory() { // from class: X.0WyL
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (Intrinsics.areEqual(modelClass, DanmakuSettingPanelVM.class)) {
                    return new DanmakuSettingPanelVM();
                }
                "Failed requirement.".toString();
                throw new IllegalArgumentException("Failed requirement.");
            }
        };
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
        return (Dialog) PadCommonServiceImpl.LIZJ().LJJIFFI(new ALambdaS545S0200000_20(this, bundle, 54), new ALambdaS545S0200000_20(this, bundle, 56));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) new ViewModelProvider(this, getFactory()).get(DanmakuSettingPanelVM.class);
        this.vm = danmakuSettingPanelVM;
        Function1<? super DanmakuSettingPanelVM, Unit> function1 = this.panelInitialFunc;
        if (function1 != null) {
            function1.invoke(danmakuSettingPanelVM);
        }
        setMaxPanelHeight((int) UIUtils.dip2Px(getContext(), 640.0f));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060167);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        setUseToneBg(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, true));
        setBackgroundDimEnable(C830540WbJ.LIZ());
        setOnDismissListener(new ADListenerS429S0200000_20(danmakuSettingPanelVM, this, 3));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) throws JSONException {
        ConfigContentBean configContentBean;
        DanmakuSettingPanelVM danmakuSettingPanelVM;
        InterfaceC830320Wax interfaceC830320WaxZk1;
        ConfigContentBean configContentBean2;
        ConfigContentBean configContentBeanLJIIZILJ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmakuSettingPanelShowing(false);
        }
        DanmakuSettingPanelVM danmakuSettingPanelVM2 = this.vm;
        QUIModule qUIModule = null;
        if (danmakuSettingPanelVM2 != null) {
            InterfaceC830320Wax interfaceC830320WaxZk12 = danmakuSettingPanelVM2.Zk1();
            if (interfaceC830320WaxZk12 != null) {
                configContentBeanLJIIZILJ = interfaceC830320WaxZk12.LJIIZILJ();
            } else {
                configContentBeanLJIIZILJ = null;
            }
            danmakuSettingPanelVM2.n = configContentBeanLJIIZILJ;
        }
        DanmakuSettingPanelVM danmakuSettingPanelVM3 = this.vm;
        if (danmakuSettingPanelVM3 != null) {
            ConfigContentBean configContentBean3 = danmakuSettingPanelVM3.l;
            if (configContentBean3 == null) {
                configContentBean3 = null;
            }
            ConfigContentBean configContentBean4 = danmakuSettingPanelVM3.n;
            if (configContentBean4 == null) {
                configContentBean4 = null;
            }
            if (!Intrinsics.areEqual(configContentBean3, configContentBean4) && (configContentBean = danmakuSettingPanelVM3.n) != null && (danmakuSettingPanelVM = this.vm) != null && (interfaceC830320WaxZk1 = danmakuSettingPanelVM.Zk1()) != null) {
                DanmakuSettingPanelVM danmakuSettingPanelVM4 = this.vm;
                if (danmakuSettingPanelVM4 != null) {
                    configContentBean2 = danmakuSettingPanelVM4.f9831m;
                } else {
                    configContentBean2 = null;
                }
                interfaceC830320WaxZk1.LJIIIIZZ(configContentBean, configContentBean2, "setting_panel");
            }
        }
        QUIManager qUIManager = this.uiManager;
        QUIModule qUIModule2 = this.rootModule;
        if (qUIModule2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootModule");
        } else {
            qUIModule = qUIModule2;
        }
        qUIManager.unbind(qUIModule.getClass());
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        QLiveData<View> qLiveData;
        QLiveData<Unit> qLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DanmakuSettingPanelRootModule danmakuSettingPanelRootModule = new DanmakuSettingPanelRootModule(view);
        this.rootModule = danmakuSettingPanelRootModule;
        QUIManager qUIManager = this.uiManager;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(danmakuSettingPanelRootModule, context, this);
        this.uiManager.setScatterUnbind(false);
        QUIManager qUIManager2 = this.uiManager;
        QUIModule qUIModule = this.rootModule;
        C0WR7 c0wr7 = null;
        if (qUIModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootModule");
            qUIModule = null;
        }
        Class<?> cls = qUIModule.getClass();
        DanmakuSettingPanelVM danmakuSettingPanelVM = this.vm;
        if (danmakuSettingPanelVM != null) {
            c0wr7 = new C0WR7(danmakuSettingPanelVM.e, danmakuSettingPanelVM.c, danmakuSettingPanelVM.b, danmakuSettingPanelVM.a);
        }
        qUIManager2.bind(cls, c0wr7);
        this.userListener.LIZ(new ALambdaS851S0100000_20(this, 363));
        DanmakuSettingPanelVM danmakuSettingPanelVM2 = this.vm;
        if (danmakuSettingPanelVM2 != null && (qLiveData2 = danmakuSettingPanelVM2.g) != null) {
            qLiveData2.observe(this, new AObserverS249S0100000_19(this, 17));
        }
        DanmakuSettingPanelVM danmakuSettingPanelVM3 = this.vm;
        if (danmakuSettingPanelVM3 != null && (qLiveData = danmakuSettingPanelVM3.h) != null) {
            qLiveData.observe(this, new AObserverS250S0100000_20(view, 17));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        MaxHeightFrameLayout maxHeightFrameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.__res_0x7f0d114e, viewGroup);
        if (!PadCommonServiceImpl.LIZJ().isPad() && (viewInflate instanceof MaxHeightFrameLayout) && (maxHeightFrameLayout = (MaxHeightFrameLayout) viewInflate) != null) {
            maxHeightFrameLayout.setMaxHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 640, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return viewInflate;
    }

    public static final class Companion {
        @JvmStatic
        public static DanmakuQuickSettingPanel LIZ(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3, String str4, Map map) {
            DanmakuQuickSettingPanel danmakuQuickSettingPanel;
            Fragment fragmentFindFragmentByTag = null;
            if (fragmentManager != null) {
                fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("DanmakuSettingPanel");
            }
            if (!(fragmentFindFragmentByTag instanceof DanmakuQuickSettingPanel) || (danmakuQuickSettingPanel = (DanmakuQuickSettingPanel) fragmentFindFragmentByTag) == null) {
                danmakuQuickSettingPanel = new DanmakuQuickSettingPanel();
            }
            danmakuQuickSettingPanel.panelInitialFunc = new ALambdaS2S4100000_20(aweme, str, str3, str2, str4, 1);
            try {
                if (!danmakuQuickSettingPanel.isAdded() && fragmentManager != null) {
                    danmakuQuickSettingPanel.show(fragmentManager, "DanmakuSettingPanel");
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.set.DanmakuQuickSettingPanel$Companion", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
            TrackUtils.LJIILL(aweme, str, str3, map, false);
            return danmakuQuickSettingPanel;
        }
    }
}
