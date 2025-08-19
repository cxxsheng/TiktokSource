package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C1389190m94;
import X.C1399990mQU;
import X.C635802Th;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PreviewRootPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    public final C1389190m94 LLJJL() {
        return (C1389190m94) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewRootPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 617));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 616));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (hasBind()) {
            return;
        }
        View viewViewNullable = getQuery().find(R.id.ujx).viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS42S0100000_4(this, 525));
        }
        if (PreviewTimeConfigStyle.LIZ()) {
            C635802Th.LIZ(((C1399990mQU) this.b.getValue()).g, Long.valueOf(LLJJL().x));
            C635802Th.LIZ(((C1399990mQU) this.b.getValue()).h, Long.valueOf(LLJJL().y));
            long j = LLJJL().y - LLJJL().x;
            C635802Th.LIZ(((C1399990mQU) this.b.getValue()).i, Long.valueOf(j));
            C635802Th.LIZ(LLJJL().p, Integer.valueOf((int) j));
            return;
        }
        LLJJL().p.postValue(Integer.valueOf(LLJJL().o));
    }
}
