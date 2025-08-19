package com.bytedance.ies.ugc.aweme.learning.presenter;

import X.C10FX;
import X.C1AH4;
import X.C1AHP;
import X.C1AHQ;
import X.C1AHR;
import X.C291970BPs;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningStatusPresenter extends C10FX {
    public static final boolean f = TiktokSkinHelper.isNightMode();
    public DmtStatusView b;
    public LinearLayoutCompat c;
    public final Lazy d;
    public final Lazy e;

    public LearningStatusPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 89));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 88));
    }

    @Override // X.C10FX
    public final void X() {
        MutableLiveData<C1AH4> mutableLiveData = ((C1AHP) this.d.getValue()).b;
        Fragment fragment = getQContext().getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        mutableLiveData.observe(fragment, new C291970BPs(new ALambdaS930S0100000_46(this, 44)));
    }

    public final void Z() {
        ((C1AHQ) this.e.getValue()).k = true;
        ((LinkedHashMap) ((C1AHQ) this.e.getValue()).j).clear();
        C1AHQ c1ahq = (C1AHQ) this.e.getValue();
        c1ahq.getClass();
        c1ahq.l = "default";
    }

    @Override // X.C10FX
    public final void W() throws Resources.NotFoundException {
        Context context = getQContext().context();
        this.b = (DmtStatusView) getQuery().find(R.id.vt8).view();
        this.c = (LinearLayoutCompat) U(R.id.ol6);
        ACListenerS19S0200000_6 aCListenerS19S0200000_6 = new ACListenerS19S0200000_6(context, this, 67);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS19S0200000_6);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context);
        builder2.LIZLLL(R.drawable.__res_0x7f0840be);
        builder2.title(R.string.__res_0x7f115060);
        builder2.desc(R.string.__res_0x7f11504c);
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS19S0200000_6);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView dmtStatusView = this.b;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = this.b;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setForceDarkTheme(Boolean.valueOf(f));
        }
        DmtStatusView dmtStatusView3 = this.b;
        if (dmtStatusView3 != null) {
            dmtStatusView3.setForceLightTheme(Boolean.valueOf(!f));
        }
        int dimensionPixelSize = getQContext().context().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
        DmtStatusView dmtStatusView4 = this.b;
        if (dmtStatusView4 != null) {
            dmtStatusView4.setUseScreenHeight(dimensionPixelSize);
        }
    }

    public static void a0(LearningStatusPresenter learningStatusPresenter, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        learningStatusPresenter.getClass();
        LearningFeedFirstDataManager learningFeedFirstDataManager = LearningFeedFirstDataManager.LIZ;
        C1AHP viewModel = (C1AHP) learningStatusPresenter.d.getValue();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Task.callInBackground(new C1AHR(viewModel, z2, z));
    }
}
