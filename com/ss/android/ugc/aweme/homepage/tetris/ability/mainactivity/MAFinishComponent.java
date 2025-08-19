package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.AbstractC21633419ej;
import X.C1303370jue;
import X.InterfaceC1303380juf;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MAFinishComponent extends BaseComponent<ViewModel> implements InterfaceC1303380juf {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 276));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFinishComponent";
    }

    @Override // X.InterfaceC1303380juf
    public final void LJJJJL(C1303370jue c1303370jue) {
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsActivity");
        if (!((AbsActivity) activity).isViewValid()) {
            return;
        }
        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
        if (orDefault$default != null && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault$default.recordPageFragmentService()) != null && iRecordPageFragmentServiceRecordPageFragmentService.interceptMainActivityFinishByVideoRecordFragment()) {
            return;
        }
        if (((AbstractC21633419ej) this.a.getValue()).isCurrentPager("page_record")) {
            ((AbstractC21633419ej) this.a.getValue()).Gl1("page_feed", new TabRouteConfig("finish", "finish", "MAFinishComponent_onFinish", 0));
        } else {
            if (c1303370jue == null) {
                return;
            }
            c1303370jue.LJJJJL(null);
        }
    }
}
