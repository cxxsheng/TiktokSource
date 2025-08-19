package com.ss.android.ugc.aweme.feed.long_press_panel.modules;

import X.C0XNL;
import X.C1090680eNb;
import X.C1090900eNx;
import X.C1091280eOZ;
import X.C1319104zC;
import X.InterfaceC841560Wt5;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionReverseConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class LongPressPanelAbsModule extends QUIModule {
    public final Lazy a;
    public C1090680eNb b;
    public LongPressPanelContext c;
    public LongPressPanelParams d;
    public LPPModuleItemStruct e;
    public String f;

    public Map<String, String> LJIIZILJ(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    public abstract InterfaceC841560Wt5 LJJ();

    public int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return 0;
    }

    public void LJJIIJ() {
    }

    public View LJJIIJZLJL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public View LJJIIZI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract View LJJIJ(Context context, ViewGroup viewGroup);

    public float LJJIJIIJI() {
        return 0.1f;
    }

    public void LJJIJIIJIL() {
    }

    public List<QUIModule> LJJIJLIJ() {
        return null;
    }

    public void onShow() {
    }

    public final String getEnterFrom() {
        return LJIL().b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1090900eNx(this);
    }

    public final LongPressPanelContext LJIJ() {
        LongPressPanelContext longPressPanelContext = this.c;
        if (longPressPanelContext != null) {
            return longPressPanelContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pContext");
        return null;
    }

    public final C1090680eNb LJIJJLI() {
        C1090680eNb c1090680eNb = this.b;
        if (c1090680eNb != null) {
            return c1090680eNb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pUIManager");
        return null;
    }

    public final LongPressPanelParams LJIL() {
        LongPressPanelParams longPressPanelParams = this.d;
        if (longPressPanelParams != null) {
            return longPressPanelParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public final String LJJIFFI() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final Aweme getAweme() {
        return LJIL().getAweme();
    }

    public LongPressPanelAbsModule() {
        super(-1, null);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 474));
        this.f = LPPConfigModuleId.UNKNOWN.getId();
    }

    public final void LJJII() {
        MutableLiveData<String> mutableLiveData;
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.a) != null) {
            mutableLiveData.setValue("");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        List<QUIModule> listLJJIJLIJ = LJJIJLIJ();
        if (listLJJIJLIJ != null) {
            C1090680eNb c1090680eNbLJIJJLI = LJIJJLI();
            InterfaceC841560Wt5 priority = LJJ();
            c1090680eNbLJIJJLI.getClass();
            Intrinsics.checkNotNullParameter(priority, "priority");
            c1090680eNbLJIJJLI.LIZLLL.put(priority, listLJJIJLIJ);
            return listLJJIJLIJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof LongPressPanelParams)) {
            return 8;
        }
        LongPressPanelParams longPressPanelParamsLJIL = LJIL();
        LPPFunctionReverseConfig.LPPFunctionReverseConfigData lPPFunctionReverseConfigData = LPPFunctionReverseConfig.LIZ;
        String enterFrom = longPressPanelParamsLJIL.LIZIZ();
        String lppConfigModuleId = this.f;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(lppConfigModuleId, "lppConfigModuleId");
        Lazy lazy = LPPFunctionReverseConfig.LIZIZ;
        if ((ArraysKt___ArraysKt.contains(((LPPFunctionReverseConfig.LPPFunctionReverseConfigData) lazy.getValue()).getSceneList(), enterFrom) || ArraysKt___ArraysKt.contains(((LPPFunctionReverseConfig.LPPFunctionReverseConfigData) lazy.getValue()).getSceneList(), "common")) && ArraysKt___ArraysKt.contains(((LPPFunctionReverseConfig.LPPFunctionReverseConfigData) lazy.getValue()).getFunctionList(), lppConfigModuleId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reverseVisibility ");
            sb.append(this.f);
            sb.append(" 入口屏蔽");
            C1091280eOZ.LIZ(StringBuilderCache.release(sb));
            return 8;
        }
        return LJJIII(LJIL());
    }

    public final void LJJIJIL(final View view, final Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule$setOnClickAfterHideListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, LongPressPanelAbsModule$setOnClickAfterHideListener$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(LongPressPanelAbsModule$setOnClickAfterHideListener$1 longPressPanelAbsModule$setOnClickAfterHideListener$1, View view2) {
                String simpleName;
                MutableLiveData<Boolean> mutableLiveData;
                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                    this.LJJII();
                    LongPressPanelViewModel longPressPanelViewModelLIZLLL = this.LJIJ().LIZLLL();
                    if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.d) != null) {
                        mutableLiveData.observe(this.LJIJ().LIZJ(), new C1319104zC(new ALambdaS474S0200000_1((Function1) block, (Function1<? super View, Unit>) view, (View) 18)));
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(longPressPanelAbsModule$setOnClickAfterHideListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.LongPressPanelAbsModule$setOnClickAfterHideListener$1", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_LongPressPanelAbsModule$setOnClickAfterHideListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void LJJIJL(View view, Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, this, block, 85));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewLJJIJ;
        Intrinsics.checkNotNullParameter(context, "context");
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (LJIL().H0.LIZ == LongPressPanelParams.Companion.StyleMode.StyleVersion.V2 && lPPModuleItemStruct != null) {
            if (LJIL().W.contains(lPPModuleItemStruct.getItemId())) {
                viewLJJIJ = LJJIIJZLJL(context);
            } else if (LJIL().f9891X.contains(lPPModuleItemStruct.getItemId())) {
                viewLJJIJ = LJJIIZI(context);
            } else {
                viewLJJIJ = LJJIJ(context, viewGroup);
            }
            if (viewLJJIJ == null) {
                return LJJIJ(context, viewGroup);
            }
            return viewLJJIJ;
        }
        return LJJIJ(context, viewGroup);
    }
}
