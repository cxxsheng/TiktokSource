package com.ss.android.ugc.aweme.material.ui;

import X.C0XH9;
import X.C1324760kT9;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MaterialDetailPanel implements C0XH9<MaterialStruct> {
    public final FragmentManager a;
    public View b;
    public VerticalViewPager c;
    public C1324760kT9 d;
    public InterfaceC1512505pI e;
    public String f;
    public String g;
    public String h;
    public DmtStatusView i;
    public final Lazy j;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<MaterialStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
    }

    public MaterialDetailPanel(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.a = fragmentManager;
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 387));
    }

    public final void LIZ(Function0<Unit> onRefreshListener) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(onRefreshListener, "onRefreshListener");
        View view = this.b;
        if (view != null) {
            try {
                objCreateFailure = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pyt)).inflate();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.mat27", "instav", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
            }
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fzz);
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(view.getContext()));
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(view.getContext());
                builder.LIZLLL(R.drawable.__res_0x7f0840bf);
                builder.title(R.string.__res_0x7f116154);
                builder.desc(R.string.__res_0x7f11b489);
                builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(onRefreshListener, 3103));
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(view.getContext());
                builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            } else {
                dmtStatusView = null;
            }
            this.i = dmtStatusView;
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<MaterialStruct> list, boolean z) {
        ((PagerAdapter) this.j.getValue()).notifyDataSetChanged();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<MaterialStruct> list, boolean z) {
        ((PagerAdapter) this.j.getValue()).notifyDataSetChanged();
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.i;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setVisibility(8);
        }
    }
}
