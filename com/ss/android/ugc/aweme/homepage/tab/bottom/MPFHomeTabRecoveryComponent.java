package com.ss.android.ugc.aweme.homepage.tab.bottom;

import O.O;
import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C2309461FLh;
import X.InterfaceC2209471BSs;
import Y.AObjectS185S0100000_50;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.tab.bottom.HomeTabRecoverySetting;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "请同步修改MPFHomeTabRecoveryComponentNew")
/* loaded from: classes47.dex */
public final class MPFHomeTabRecoveryComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection d;
    public final C2309461FLh a = new InterfaceC2209471BSs() { // from class: X.1FLh
        public final void LIZ(String str, String str2, boolean z, boolean z2) {
            if (Intrinsics.areEqual(str, "HOME")) {
                this.a.LLFZ(1L);
            }
        }

        @Override // X.InterfaceC2209471BSs
        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
            LIZ(str, str2, z, z2);
        }
    };
    public final AObjectS185S0100000_50 b = new AObjectS185S0100000_50(this, 16);
    public final AObjectS185S0100000_50 c = new AObjectS185S0100000_50(this, 15);

    static {
        ArrayList arrayList = new ArrayList(2);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomeTabRecoveryComponent";
    }

    public final void LLFZ(long j) {
        Object objCreateFailure;
        try {
            LLI(j);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.bot.mpf4", "chandrec20", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("HomeTabRecovery", O.C("checkAndRecover error. ", thM1869exceptionOrNullimpl.getMessage()));
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "checkAndRecover error.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLI(long r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFHomeTabRecoveryComponent.LLI(long):void");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (((Number) HomeTabRecoverySetting.LIZ.getValue()).longValue() > 0) {
                ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.1FLg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.getActivity() != null && !this.a.getActivity().isFinishing() && !this.a.getActivity().isDestroyed()) {
                            if (HomeTabRecoverySetting.LIZ(1L)) {
                                C0M1D.LIZ(this.a.getActivity()).x7(this.a.a);
                            }
                            C565630M0g c565630M0g = AbstractC21647719h2.w;
                            FragmentActivity activity = this.a.getActivity();
                            c565630M0g.getClass();
                            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                            if (HomeTabRecoverySetting.LIZ(2L)) {
                                abstractC21647719h2LIZ.vl1(this.a.getActivity(), this.a.b, "HOME", false);
                            }
                            if (HomeTabRecoverySetting.LIZ(4L)) {
                                abstractC21647719h2LIZ.vl1(this.a.getActivity(), this.a.c, "page_root", false);
                            }
                        }
                    }
                });
            }
        } else if (i == 102 && HomeTabRecoverySetting.LIZ(1L)) {
            C0M1D.LIZ(getActivity()).Wh(this.a);
        }
    }
}
