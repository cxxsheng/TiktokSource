package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1294130jfk;
import X.C783580Uhl;
import X.C937170aO0;
import Y.AObjectS35S0000000_27;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes21.dex */
public final class MACommonAbilityComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(9);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCrete"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(104, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(105, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChangedFirstVisible"));
        arrayList.add(new C0O4K(106, 0, State.ON_SET_STATUS_BAR_COLOR, false, "setStatusBarColor"));
        arrayList.add(new C0O4K(107, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(108, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(109, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MACommonAbilityComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            ALambdaS841S0100000_10 aLambdaS841S0100000_10 = new ALambdaS841S0100000_10(this, 117);
            tetrisExecutor.getClass();
            TetrisExecutor.LJ(aLambdaS841S0100000_10);
            return;
        }
        if (i == 102) {
            TetrisExecutor tetrisExecutor2 = TetrisExecutor.LIZ;
            AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(938);
            tetrisExecutor2.getClass();
            TetrisExecutor.LIZ("common_ability_component", aFLambdaS325S0000000_27);
            return;
        }
        if (i == 103) {
            return;
        }
        if (i == 104) {
            C937170aO0.LIZIZ().storeInt("turn_on_android_tracker_tracer", ABManager.getInstance().getIntValue(false, "turn_on_android_tracker_tracer", 31744, 0));
            C937170aO0.LIZIZ().storeBoolean("disable_app_log_frequency_control", ABManager.getInstance().getBooleanValue(false, "disable_app_log_frequency_control", 31744, false));
            C937170aO0.LIZIZ().storeInt("enable_app_log_event_filter", ABManager.getInstance().getIntValue(false, "enable_app_log_event_filter", 31744, 1));
            C937170aO0.LIZIZ().storeBoolean("enable_app_log_get_uid_from_event", ABManager.getInstance().getBooleanValue(true, "enable_app_log_get_uid_from_event", 31744, false));
            C937170aO0.LIZIZ().storeBoolean("enable_applog_event_sampling", ABManager.getInstance().getBooleanValue(true, "enable_applog_event_sampling", 31744, false));
            C937170aO0.LIZIZ().storeInt("enable_applog_pack_misc_cpu_exception_fix", C1294130jfk.LIZ);
            return;
        }
        if (i == 105) {
            C783580Uhl.LIZ.getClass();
            C783580Uhl.LIZIZ = true;
            return;
        }
        if (i == 106) {
            StatusBarUtils.setTransparent(getActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getActivity().getWindow(), 0, Integer.MIN_VALUE);
            return;
        }
        if (i == 107) {
            AhaUtil.Companion.getClass();
            new Object() { // from class: X.0jfj
                public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new AObjectS35S0000000_27(25));
            }.getClass();
            return;
        }
        if (i == 108) {
            IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
            if (iFileCacheManagerServiceLJIIJ != null) {
                iFileCacheManagerServiceLJIIJ.LJII(getActivity());
                return;
            }
            return;
        }
        if (i == 109) {
            TetrisExecutor tetrisExecutor3 = TetrisExecutor.LIZ;
            ALambdaS841S0100000_10 aLambdaS841S0100000_102 = new ALambdaS841S0100000_10(this, 118);
            tetrisExecutor3.getClass();
            TetrisExecutor.LJ(aLambdaS841S0100000_102);
        }
    }
}
