package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.antiaddictionavoidopt;

import X.C2399211IpI;
import X.C932603dx;
import X.InterfaceC1659530tB6;
import Y.AObjectS141S0100000_1;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.PendingVideoState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.antiaddictionavoidopt.AntiAddictionAvoidComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AntiAddictionAvoidComponent extends AbsFeedComponent {
    public static final long l = TimeUnit.MINUTES.toMillis(10);
    public final TransmitHandler j;
    public final AObjectS141S0100000_1 k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AntiAddictionAvoidComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        LJL("AntiAddictionAvoidComponent onDestroyView", false);
        C2399211IpI.LIZIZ.LJJJJI().removeObserver(this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AntiAddictionAvoidComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AntiAddictionAvoidComponent_<init>_handler");
        this.j = transmitHandler;
        this.k = new AObjectS141S0100000_1(this, 35);
    }

    public final void LJJZ(final String str) {
        if (str != null && str.length() != 0) {
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            int iLJJLIL = LJJLIL() + 1;
            if (iLJJLIL >= listV3.size()) {
                return;
            }
            try {
                int size = listV3.size();
                while (iLJJLIL < size) {
                    Aweme aweme = listV3.get(iLJJLIL);
                    if (aweme.isRelieve() && Intrinsics.areEqual(aweme.getAid(), str)) {
                        this.j.post(new Runnable() { // from class: X.039X
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Integer numValueOf;
                                C083V c083vLJIIJ = this.a.a.feedDataContext().LJIIJ(str, "none");
                                AntiAddictionAvoidComponent antiAddictionAvoidComponent = this.a;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("deleteResult: ");
                                if (c083vLJIIJ != null) {
                                    numValueOf = Integer.valueOf(c083vLJIIJ.LIZJ);
                                } else {
                                    numValueOf = null;
                                }
                                sb.append(numValueOf);
                                sb.append(" aid ");
                                sb.append(str);
                                antiAddictionAvoidComponent.LJL(StringBuilderCache.release(sb), true);
                            }
                        });
                        return;
                    }
                    iLJJLIL++;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.ant8.ant9", "delpen1antadd9vi", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException("AntiAddiction:", e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        PendingVideoState pendingVideoState;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        boolean z = true;
        if (currentAweme != null && currentAweme.isRelieve()) {
            this.j.post(new Runnable() { // from class: X.03DD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null && currentAweme2.isOnTimeVideo()) {
                        return;
                    }
                    C2399211IpI c2399211IpI = C2399211IpI.LIZIZ;
                    Aweme currentAweme3 = this.a.getCurrentAweme();
                    if (currentAweme3 == null || (aid = currentAweme3.getAid()) == null) {
                        aid = "";
                    }
                    c2399211IpI.LJIIL(aid);
                }
            });
            return;
        }
        C2399211IpI c2399211IpI = C2399211IpI.LIZIZ;
        C932603dx value = c2399211IpI.LJJJJI().getValue();
        if (value != null) {
            pendingVideoState = value.LIZJ;
        } else {
            pendingVideoState = null;
        }
        if (pendingVideoState != PendingVideoState.Pending || System.currentTimeMillis() - value.LIZLLL < l) {
            return;
        }
        try {
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            int iLJJLIL = LJJLIL() + 1;
            if (iLJJLIL >= listV3.size()) {
                c2399211IpI.LJIJJ(value.LIZ);
                LJL("提醒视频状态兜底校验 无更多视频", false);
                return;
            }
            int size = listV3.size();
            while (true) {
                if (iLJJLIL < size) {
                    Aweme aweme = listV3.get(iLJJLIL);
                    if (aweme.isRelieve() && !aweme.isOnTimeVideo() && Intrinsics.areEqual(aweme.getAid(), value.LIZ)) {
                        break;
                    } else {
                        iLJJLIL++;
                    }
                } else {
                    z = false;
                    C2399211IpI.LIZIZ.LJIJJ(value.LIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkPendingAntiAddictVideo error: aid ");
                    sb.append(value.LIZ);
                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
                    break;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("提醒视频状态兜底校验 状态是否正确 ");
            sb2.append(z);
            sb2.append(" aid ");
            sb2.append(value.LIZ);
            LJL(StringBuilderCache.release(sb2), false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.ant8.ant9", "chpen1antadd9vi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("AntiAddiction:", e);
        }
    }

    public final void LJL(String str, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AntiAddiction: ");
            sb.append(str);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LJL("AntiAddictionAvoidComponent onViewCreated", false);
        LiveData<C932603dx> liveDataLJJJJI = C2399211IpI.LIZIZ.LJJJJI();
        Activity activityP = this.a.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveDataLJJJJI.observe((ComponentActivity) activityP, this.k);
    }
}
