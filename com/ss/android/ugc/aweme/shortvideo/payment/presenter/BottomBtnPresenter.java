package com.ss.android.ugc.aweme.shortvideo.payment.presenter;

import X.C1389190m94;
import X.C1399990mQU;
import X.C23588095z;
import Y.ACListenerS41S0200000_29;
import Y.AObserverS259S0100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes24.dex */
public final class BottomBtnPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    public final C1399990mQU LLJJL() {
        return (C1399990mQU) this.b.getValue();
    }

    public final C1389190m94 LLJL() {
        return (C1389190m94) this.a.getValue();
    }

    public final boolean LLJLIL() {
        boolean z;
        Integer value = LLJL().p.getValue();
        int i = LLJL().o;
        if (PreviewTimeConfigStyle.LIZ()) {
            LongRange longRangeZk1 = LLJL().Zk1();
            if (value != null) {
                Long lValueOf = Long.valueOf(value.intValue());
                if (lValueOf != null && longRangeZk1.contains(lValueOf.longValue())) {
                    z = true;
                } else {
                    z = false;
                }
                if (value != null && z && i != value.intValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (value != null && i != value.intValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBtnPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 680));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 679));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        View viewViewNullable;
        View viewViewNullable2 = getQuery().find(R.id.cne).viewNullable();
        if (viewViewNullable2 == null || (viewViewNullable = getQuery().find(R.id.yxz).viewNullable()) == null) {
            return;
        }
        viewViewNullable2.setEnabled(LLJLIL());
        LLJL().p.observe(getQContext().lifecycleOwner(), new C23588095z(new ALambdaS502S0200000_29(viewViewNullable2, this, 74)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable2, new ACListenerS41S0200000_29(viewViewNullable2, this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS41S0200000_29(viewViewNullable, this, 31));
        LLJJL().o.observe(getQContext().lifecycleOwner(), new AObserverS259S0100000_29(this, 123));
    }
}
