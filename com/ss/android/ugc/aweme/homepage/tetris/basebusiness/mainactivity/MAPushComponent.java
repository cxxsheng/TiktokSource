package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1021900caf;
import X.C1270310j3K;
import X.C2397141Ilx;
import X.InterfaceC21634319es;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.main.landing.ILandingService;
import com.ss.android.ugc.aweme.main.landing.LandingType;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MAPushComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(563));

    static {
        ArrayList arrayList = new ArrayList(4);
        b = arrayList;
        arrayList.add(new C0O4K(101, 10, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onWindowFocusChangedFirstVisible"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPushComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1021900caf.LIZ(getActivity());
        ((ILandingService) this.a.getValue()).LIZJ().LIZIZ(getActivity());
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Bundle extras;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Intent intent = getActivity().getIntent();
            if (bundle != null && intent != null && (extras = intent.getExtras()) != null && bundle.getBoolean("savedInstanceState_exist", false) && C1270310j3K.LIZ(bundle, extras, "last_gd_label", "gd_label") && ((C1270310j3K.LIZ(bundle, extras, "last_extra_aweme_id", "id") || C1270310j3K.LIZ(bundle, extras, "last_extra_aweme_ids", "ids")) && ABManager.getInstance().getBooleanValue(true, "restore_aweme_id_problem_opt_ab", 31744, false))) {
                return;
            }
            C1021900caf.LIZ(getActivity());
            ((ILandingService) this.a.getValue()).LIZJ().LIZIZ(getActivity());
            return;
        }
        if (i == 102) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPushComponent$onCreate$1
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
                /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                    /*
                        r6 = this;
                        int r1 = android.os.Build.VERSION.SDK_INT
                        r0 = 28
                        r5 = 0
                        if (r1 < r0) goto L3d
                        org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L29
                        r3.<init>()     // Catch: java.lang.Exception -> L29
                        java.lang.String r2 = "background_restricted"
                        com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPushComponent r0 = r6.this$0     // Catch: java.lang.Exception -> L2b
                        androidx.fragment.app.FragmentActivity r1 = r0.getActivity()     // Catch: java.lang.Exception -> L2b
                        java.lang.String r0 = "activity"
                        java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L2b
                        java.lang.String r0 = "null cannot be cast to non-null type android.app.ActivityManager"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L2b
                        android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Exception -> L2b
                        boolean r0 = r1.isBackgroundRestricted()     // Catch: java.lang.Exception -> L2b
                        r3.put(r2, r0)     // Catch: java.lang.Exception -> L2b
                        goto L3c
                    L29:
                        r4 = move-exception
                        goto L2d
                    L2b:
                        r4 = move-exception
                        r5 = r3
                    L2d:
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.ho.tet.bas8.mai5.MAPushComponent$onCreate$1"
                        java.lang.String r0 = "inv1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                        goto L3d
                    L3c:
                        r5 = r3
                    L3d:
                        com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPushComponent r0 = r6.this$0
                        androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                        boolean r0 = X.C0HDD.LIZJ(r0)
                        java.lang.String r1 = "aweme_push_authority_rate"
                        if (r0 == 0) goto L52
                        r0 = 0
                        com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r1, r0, r5)
                    L4f:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L52:
                        r0 = 1
                        com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r1, r0, r5)
                        goto L4f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPushComponent$onCreate$1.invoke():java.lang.Object");
                }
            };
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("push_component", function0, true);
            TetrisExecutor.LIZ("push_component", AFLambdaS325S0000000_27.get$arr$(939));
            return;
        }
        if (i == 103) {
            C2397141Ilx.LIZIZ.LJJJIL();
        } else if (i == 104 && ((ILandingService) this.a.getValue()).LIZIZ() == LandingType.BOOT) {
            ((ILandingService) this.a.getValue()).LIZ().LIZJ(getActivity());
        }
    }
}
